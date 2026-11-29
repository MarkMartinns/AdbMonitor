$ErrorActionPreference = 'Stop'

$ProjectDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$SdkRoot = "$env:LOCALAPPDATA\Android\Sdk"
$BuildTools = "$SdkRoot\build-tools\34.0.0"
$AndroidJar = "$SdkRoot\platforms\android-34\android.jar"
$JbrBin = "C:\Program Files\Android\Android Studio\jbr\bin"

$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"

$BuildDir = "$ProjectDir\build"
$CompiledRes = "$BuildDir\compiled-res"
$GenDir = "$BuildDir\gen"
$ClassesDir = "$BuildDir\classes"
$DexDir = "$BuildDir\dex"
$UnsignedApk = "$BuildDir\unsigned.apk"
$AlignedApk = "$BuildDir\aligned.apk"
$FinalApk = "$BuildDir\AdbMonitor.apk"
$Keystore = "$ProjectDir\debug.keystore"

if (Test-Path $BuildDir) { Remove-Item $BuildDir -Recurse -Force }
New-Item -ItemType Directory -Path $CompiledRes, $GenDir, $ClassesDir, $DexDir -Force | Out-Null

Write-Host "[1/6] Compiling resources with aapt2..."
& "$BuildTools\aapt2.exe" compile --dir "$ProjectDir\res" -o "$CompiledRes\res.zip"
if ($LASTEXITCODE -ne 0) { throw "aapt2 compile failed" }

Write-Host "[2/6] Linking resources with aapt2..."
& "$BuildTools\aapt2.exe" link `
    -o $UnsignedApk `
    -I $AndroidJar `
    --manifest "$ProjectDir\AndroidManifest.xml" `
    --java $GenDir `
    --auto-add-overlay `
    "$CompiledRes\res.zip"
if ($LASTEXITCODE -ne 0) { throw "aapt2 link failed" }

Write-Host "[3/6] Compiling Java sources..."
$javaFiles = @(Get-ChildItem -Path "$ProjectDir\src", $GenDir -Filter *.java -Recurse | ForEach-Object { $_.FullName })
& "$JbrBin\javac.exe" --release 11 -cp $AndroidJar -d $ClassesDir @javaFiles
if ($LASTEXITCODE -ne 0) { throw "javac failed" }

Write-Host "[4/6] Converting classes to DEX with d8..."
$classFiles = @(Get-ChildItem -Path $ClassesDir -Filter *.class -Recurse | ForEach-Object { $_.FullName })
& "$BuildTools\d8.bat" --min-api 26 --lib $AndroidJar --output $DexDir @classFiles
if ($LASTEXITCODE -ne 0) { throw "d8 failed" }

Write-Host "[5/6] Packaging classes.dex and aligning APK..."
Push-Location $DexDir
try {
    & "$JbrBin\jar.exe" -uf $UnsignedApk "classes.dex"
    if ($LASTEXITCODE -ne 0) { throw "jar -uf failed" }
} finally {
    Pop-Location
}

& "$BuildTools\zipalign.exe" -f 4 $UnsignedApk $AlignedApk
if ($LASTEXITCODE -ne 0) { throw "zipalign failed" }

if (-not (Test-Path $Keystore)) {
    Write-Host "Generating debug keystore..."
    & "$JbrBin\keytool.exe" -genkeypair -v `
        -keystore $Keystore `
        -alias androiddebugkey `
        -keyalg RSA `
        -keysize 2048 `
        -validity 10000 `
        -storepass android `
        -keypass android `
        -dname "CN=Android Debug,O=Android,C=US"
    if ($LASTEXITCODE -ne 0) { throw "keytool failed" }
}

Write-Host "[6/6] Signing APK with apksigner..."
& "$BuildTools\apksigner.bat" sign `
    --ks $Keystore `
    --ks-key-alias androiddebugkey `
    --ks-pass pass:android `
    --key-pass pass:android `
    --out $FinalApk `
    $AlignedApk
if ($LASTEXITCODE -ne 0) { throw "apksigner sign failed" }

& "$BuildTools\apksigner.bat" verify $FinalApk
if ($LASTEXITCODE -ne 0) { throw "apksigner verify failed" }

Write-Host "SUCCESS: $FinalApk"
