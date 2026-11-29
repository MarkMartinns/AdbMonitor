<div align="center">
  <img src="docs/images/banner.svg" alt="ADB Monitor — Diagnóstico ADB TCP/IP, Porta 5555, VPN e Watchdog em Tempo Real" width="100%" />

  <br /><br />

  <p>
    <a href="https://github.com/MarkMartinns/AdbMonitor/releases/download/v1.1/AdbMonitor-v1.1.apk">
      <img src="https://img.shields.io/badge/Baixar%20APK-AdbMonitor--v1.1.apk%20(~21%20KB)-2EA043?style=for-the-badge&logo=android&logoColor=white" alt="Baixar AdbMonitor-v1.1.apk" height="36" />
    </a>
    &nbsp;
    <a href="https://github.com/MarkMartinns/AdbMonitor/releases/tag/v1.1">
      <img src="https://img.shields.io/badge/GitHub%20Release-v1.1%20(Est%C3%A1vel)-1F6FEB?style=for-the-badge&logo=github&logoColor=white" alt="Release v1.1" height="36" />
    </a>
  </p>

  <p>
    <img src="https://img.shields.io/badge/Vers%C3%A3o-1.1-2EA043?style=for-the-badge&logo=android&logoColor=white" alt="Versão 1.1" />
    <img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026%E2%80%9334)-3FB950?style=for-the-badge&logo=android&logoColor=0D1117" alt="Android 8.0+" />
    <img src="https://img.shields.io/badge/Porta%20TCP-5555%20Local%20%2B%20VPN-1F6FEB?style=for-the-badge&logo=wireguard&logoColor=white" alt="Porta 5555 Local e VPN" />
    <img src="https://img.shields.io/badge/Java%20Puro-Zero%20Depend%C3%AAncias-D29922?style=for-the-badge&logo=openjdk&logoColor=0D1117" alt="Java Puro" />
    <img src="https://img.shields.io/badge/APK-~21%20KB-A855F7?style=for-the-badge&logo=files&logoColor=white" alt="APK ~21 KB" />
    <img src="https://img.shields.io/badge/Sem%20Root-100%25%20Nativo-06B6D4?style=for-the-badge&logo=shield&logoColor=0D1117" alt="Sem Root" />
    <img src="https://img.shields.io/badge/Autor-%40MarkMartinns-161B22?style=for-the-badge&logo=github&logoColor=white&labelColor=2EA043" alt="Autor MarkMartinns" />
  </p>

  <br />

  <img src="docs/images/hero-pills.svg" alt="Destaques: Polling 3s, Porta 5555 TCP/IP, Detecção Automática VPN e Heartbeat Watchdog 15s" width="100%" />

  <br /><br />

  <p>
    <a href="#download"><img src="https://img.shields.io/badge/Download%20APK-2EA043?style=flat-square&logo=android&logoColor=white" alt="Download APK" /></a>
    <a href="#visao-geral"><img src="https://img.shields.io/badge/Vis%C3%A3o%20Geral-161B22?style=flat-square&logo=android&logoColor=3FB950" alt="Visão Geral" /></a>
    <a href="#destaques"><img src="https://img.shields.io/badge/Destaques-161B22?style=flat-square&logo=sparkles&logoColor=F0B429" alt="Destaques" /></a>
    <a href="#interface"><img src="https://img.shields.io/badge/Interface%20(3%20Estados)-161B22?style=flat-square&logo=googlechrome&logoColor=58A6FF" alt="Interface" /></a>
    <a href="#metricas"><img src="https://img.shields.io/badge/8%20M%C3%A9tricas-161B22?style=flat-square&logo=speedtest&logoColor=06B6D4" alt="8 Métricas" /></a>
    <a href="#arquitetura"><img src="https://img.shields.io/badge/Arquitetura-161B22?style=flat-square&logo=diagramsdotnet&logoColor=A855F7" alt="Arquitetura" /></a>
    <a href="#heartbeat-watchdog"><img src="https://img.shields.io/badge/Watchdog%20VPN-161B22?style=flat-square&logo=wireguard&logoColor=EC4899" alt="Watchdog VPN" /></a>
    <a href="#compilacao"><img src="https://img.shields.io/badge/Compilar%20%26%20Instalar-161B22?style=flat-square&logo=powershell&logoColor=58A6FF" alt="Compilar e Instalar" /></a>
    <a href="#changelog"><img src="https://img.shields.io/badge/Changelog-161B22?style=flat-square&logo=git&logoColor=3FB950" alt="Changelog" /></a>
  </p>
</div>

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="download"></a>
## 📥 Download do APK (v1.1)

Baixe o APK pronto para instalação direta no seu Android (sem precisar compilar):

<div align="center">
  <br />
  <a href="https://github.com/MarkMartinns/AdbMonitor/releases/download/v1.1/AdbMonitor-v1.1.apk">
    <img src="https://img.shields.io/badge/%E2%AC%87%EF%B8%8F%20Download%20Direto-AdbMonitor--v1.1.apk%20(21%20KB)-2EA043?style=for-the-badge&logo=android&logoColor=white" alt="Download Direto AdbMonitor-v1.1.apk" height="40" />
  </a>
  &nbsp;&nbsp;
  <a href="https://github.com/MarkMartinns/AdbMonitor/releases/tag/v1.1">
    <img src="https://img.shields.io/badge/Ver%20Notas%20da%20Vers%C3%A3o-Release%20v1.1-1F6FEB?style=for-the-badge&logo=github&logoColor=white" alt="Ver Release v1.1" height="40" />
  </a>
  <br /><br />
</div>

| Informação | Detalhe |
| :--- | :--- |
| **Arquivo APK** | [`AdbMonitor-v1.1.apk`](https://github.com/MarkMartinns/AdbMonitor/releases/download/v1.1/AdbMonitor-v1.1.apk) |
| **Versão / Build** | `v1.1` (`versionCode 2`) |
| **Pacote** | `com.mark.adbmonitor` |
| **Compatibilidade** | Android 8.0+ (`minSdk 26` / `targetSdk 34`) — **Universal (sem libs nativas)** |
| **Tamanho** | `20.961 bytes` (~21 KB) |
| **SHA-256** | `1C041694BD53190B7B6EAFCAF383DCC0F1C48A75E82F05245ED4B3AC3F2DC974` |

```powershell
# Instalação rápida via ADB após baixar o APK
adb install -r AdbMonitor-v1.1.apk
```

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="visao-geral"></a>
## 🚀 Visão Geral

O **ADB Monitor** é um aplicativo Android ultraleve (~21 KB), escrito em **Java puro sobre o Android SDK nativo** (sem root, sem Gradle e sem bibliotecas externas), criado por **Mark ([@MarkMartinns](https://github.com/MarkMartinns))** para oferecer **visibilidade instantânea e contínua** da saúde da depuração **ADB sobre TCP/IP (porta `5555`)**, túneis **VPN** (`WireGuard`, `TUN`, `IPSec`) e conexão ativa com o **watchdog do notebook/servidor**.

> [!IMPORTANT]
> **Diagnóstico real, sem achismos:** em vez de apenas checar se a opção de depuração USB está marcada, o **ADB Monitor** testa ativamente sockets TCP reais em `127.0.0.1:5555` e no **IP dinâmico da interface VPN ativa**, lê propriedades reais do sistema (`init.svc.adbd`, `service.adb.tcp.port`), identifica o transporte de rede atual e valida o *heartbeat* recente enviado pelo computador — distinguindo com precisão se o ADB está **ativo com notebook conectado**, **pronto aguardando conexão** ou **inativo/fechado**.

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="destaques"></a>
## ✨ Destaques

<table>
  <tr>
    <td width="50%" valign="top">
      <h3>🟢 Máquina de Estados Inteligente (3 Níveis)</h3>
      Classifica a sessão em tempo real com indicadores luminosos coloridos: <code>ATIVA (Notebook conectado)</code>, <code>AGUARDANDO CONEXAO</code> ou <code>INATIVA</code>, explicando exatamente qual ação tomar em cada cenário.
    </td>
    <td width="50%" valign="top">
      <h3>🔵 Sondagem TCP Dupla na Porta 5555</h3>
      Executa conexões TCP reais com timeout rápido de <code>800 ms</code> tanto em <code>127.0.0.1:5555</code> (loopback local) quanto no <b>IP ativo da VPN</b> (com fallback em <code>10.10.10.10:5555</code>).
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <h3>🟣 Detecção Dinâmica de VPN &amp; Rede</h3>
      Varre todas as interfaces IPv4 ativas via <code>NetworkInterface</code>, reconhecendo automaticamente túneis <code>wg*</code>, <code>tun*</code>, <code>ipsec*</code> e sub-redes <code>10.10.10.x</code> / <code>10.20.0.x</code>, além de exibir <code>Wi-Fi</code>, <code>Dados Moveis</code> e overlay <code>+ VPN</code>.
    </td>
    <td width="50%" valign="top">
      <h3>🟡 Validação de Heartbeat do Watchdog</h3>
      Lê o timestamp Unix gravado pelo notebook em <code>adb_heartbeat.txt</code> e considera a sessão fresca quando a idade é <code>≤ 15 segundos</code> — confirmando que o túnel ADB remoto está vivo de ponta a ponta.
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <h3>⚡ Auto-Refresh 3s &amp; Economia de Bateria</h3>
      Executa o diagnóstico a cada <b>3 segundos</b> em thread dedicada (<code>ScheduledExecutorService</code>) enquanto o app está visível, pausando automaticamente em <code>onPause()</code> e oferecendo disparo manual instantâneo no botão <b>Verificar agora</b>.
    </td>
    <td width="50%" valign="top">
      <h3>🪶 Java Puro, Zero Root &amp; ~21 KB</h3>
      Compilado diretamente com <code>aapt2</code>, <code>javac</code> e <code>d8</code> sobre o Android SDK. Zero dependências externas, zero anúncios, <code>allowBackup="false"</code>, permissões mínimas e emissão de telemetria estruturada no <b>Logcat</b> (<code>TAG="AdbMonitor"</code>).
    </td>
  </tr>
</table>

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="interface"></a>
## 📱 Interface Nativa Dark (Todos os 3 Estados Reais)

Inspirada na paleta escura do GitHub (`#0D1117` / `#161B22` / `#30363D`), toda a interface é construída nativamente sem sobrecarga de XMLs pesados, apresentando **3 cartões de telemetria** e contraste otimizado para leitura imediata:

<div align="center">
  <img src="docs/images/ui-showcase.svg" alt="Interface do ADB Monitor v1.1 nos 3 estados: Ativa, Aguardando Conexão e Inativa" width="100%" />
  <br />
  <sub><b>Leitura instantânea do estado completo da conexão:</b> cartão superior para status da sessão ADB, cartão central para a porta <code>5555</code> (Local + VPN) e painel detalhado com 8 métricas em tempo real.</sub>
</div>

<br />

### 🚦 Regras da Máquina de Estados

| Estado | Indicador | Condição Avaliada | Mensagem Exibida na UI |
| :--- | :---: | :--- | :--- |
| **ATIVA (Notebook conectado)** | ![Verde](https://img.shields.io/badge/%E2%97%8F%20ATIVA-2EA043?style=flat-square) | `portOpen && hb.isFresh` *(porta 5555 aberta + heartbeat ≤ 15s)* | `Watchdog do notebook ativo via VPN (ha Xs).` |
| **AGUARDANDO CONEXAO** | ![Âmbar](https://img.shields.io/badge/%E2%97%8F%20AGUARDANDO-D29922?style=flat-square) | `adbEnabled && portOpen` *(sem heartbeat recente)* | `ADB TCP/IP pronto na porta 5555, sem heartbeat recente do notebook.` |
| **INATIVA (ADB desligado)** | ![Vermelho](https://img.shields.io/badge/%E2%97%8F%20INATIVA-F85149?style=flat-square) | `!adbEnabled` | `Depuracao USB/ADB esta desativada nas opcoes do desenvolvedor.` |
| **INATIVA (Porta fechada)** | ![Vermelho](https://img.shields.io/badge/%E2%97%8F%20INATIVA-F85149?style=flat-square) | `adbEnabled && !portOpen` | `Porta 5555 fechada. Reconecte o cabo ou ative adb tcpip 5555.` |

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="metricas"></a>
## 🔬 As 8 Métricas do Diagnóstico Detalhado

Cada ciclo de verificação (a cada `3s` ou ao tocar em **Verificar agora**) coleta e colore dinamicamente as 8 métricas abaixo:

| # | Campo na UI | Origem / Mecanismo Técnico | Valores Esperados &amp; Cores |
| :---: | :--- | :--- | :--- |
| **1** | **Depuracao ADB** | `Settings.Global.getInt(ADB_ENABLED, 0)` | 🟢 `Ativada (1)` · 🔴 `Desativada (0)` |
| **2** | **Servico adbd** | `getprop init.svc.adbd` | 🟢 `running` · 🟡 `stopped` / `desconhecido` |
| **3** | **service.adb.tcp.port** | `getprop service.adb.tcp.port` | 🟢 `5555` · 🟡 `(nao definida)` ou outra porta |
| **4** | **TCP Local (127.0.0.1:5555)** | `Socket.connect(127.0.0.1:5555, 800 ms)` | 🟢 `Aberta` · 🔴 `Fechada` |
| **5** | **TCP VPN (:5555)** | `Socket.connect(<IP_VPN_ATIVO>:5555, 800 ms)` | 🟢 `Aberta (<ip>)` · 🔴 `Fechada (<ip>)` |
| **6** | **VPN / IP ativo** | `NetworkInterface` (`10.10.10.*`, `10.20.0.*`, `wg*`, `tun*`, `ipsec*`) | 🟢 `wg0 (10.10.10.10)` · 🟡 `VPN desconectada` |
| **7** | **Rede atual** | `ConnectivityManager` + `NetworkCapabilities` | ⚪ `Wi-Fi`, `Dados Moveis`, `Wi-Fi + VPN`, `Dados Moveis + VPN`, `Sem rede` |
| **8** | **Heartbeat Notebook** | Arquivo `adb_heartbeat.txt` (Unix epoch em segundos) | 🟢 `ha 0s..15s` · ⚪ `ha >15s`, `Nao recebido`, `Vazio` |

> [!TIP]
> **Fallback inteligente de IP VPN:** quando nenhuma interface VPN ativa é detectada no aparelho, o aplicativo ainda testa o endereço padrão `10.10.10.10:5555` para confirmar rapidamente se o túnel caiu ou se o daemon `adbd` continua escutando localmente.

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="arquitetura"></a>
## 🧠 Arquitetura &amp; Estrutura do Projeto

<div align="center">
  <img src="docs/images/architecture.svg" alt="Arquitetura e Pipeline de Telemetria do ADB Monitor v1.1" width="100%" />
</div>

<br />

### 📂 Estrutura de Diretórios

```text
AdbMonitor/
├── AndroidManifest.xml                  # v1.1 (versionCode 2, minSdk 26 / targetSdk 34, INTERNET + ACCESS_NETWORK_STATE)
├── build.ps1                            # Pipeline standalone: aapt2 → javac → d8 → zipalign → keytool → apksigner
├── .gitignore                           # Ignora build/, APKs, keystores, logs e arquivos de IDE
├── docs/
│   └── images/                          # Artes vetoriais SVG, mockups de interface e diagrama de arquitetura
├── res/
│   ├── drawable/
│   │   └── ic_launcher.xml              # Ícone vetorial estilo terminal dark (>_ em verde #3FB950 e azul #58A6FF)
│   └── values/
│       └── styles.xml                   # Tema Material NoActionBar com statusBar e navigationBar em #0D1117
└── src/com/mark/adbmonitor/
    └── MainActivity.java                # UI nativa, motor ScheduledExecutorService, sondas TCP/VPN/getprop e Heartbeat
```

<details>
<summary><b>⚙️ Detalhes técnicos de implementação &amp; ciclo de vida</b></summary>

<br />

1. **Thread-safety e UI sempre responsiva:** todas as sondas de rede (`Socket.connect`), processos (`getprop`) e leitura de arquivo rodam fora da Main Thread via `Executors.newSingleThreadScheduledExecutor()`, atualizando as `TextView`s e indicadores por `Handler(Looper.getMainLooper())`.
2. **Gestão limpa do ciclo de vida:** o agendamento de `3s` inicia em `onResume()`, é cancelado em `onPause()` (`pollFuture.cancel(false)`) e o executor é encerrado em `onDestroy()` (`executor.shutdownNow()`), evitando consumo desnecessário de CPU ou bateria em segundo plano.
3. **Permissões mínimas e privacidade:** declara apenas `android.permission.INTERNET` e `android.permission.ACCESS_NETWORK_STATE`, com `android:allowBackup="false"`, zero coleta de dados externos e zero acesso root.
4. **Telemetria pronta para Logcat:** cada ciclo registra uma linha estruturada com `TAG = "AdbMonitor"`, permitindo acompanhamento remoto diretamente do terminal do PC:
   ```bash
   adb logcat -s AdbMonitor:I
   # Exemplo de saída:
   # I/AdbMonitor: ADB=ATIVA (Notebook conectado) | PORT5555=ABERTA | local=true | vpn=true | net=Wi-Fi + VPN | hb=ha 2s
   ```

</details>

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="heartbeat-watchdog"></a>
## 💓 Integração com Watchdog do Notebook (Heartbeat via VPN)

Para que o **ADB Monitor** mude automaticamente do estado 🟡 **AGUARDANDO CONEXAO** para 🟢 **ATIVA (Notebook conectado)**, basta que o script/watchdog do seu computador grave periodicamente o timestamp Unix atual (em segundos) no diretório externo privado do aplicativo:

```text
/sdcard/Android/data/com.mark.adbmonitor/files/adb_heartbeat.txt
```

### Exemplos prontos de envio do Heartbeat

<table>
  <tr>
    <td width="50%" valign="top">
      <h4>🪟 Windows (PowerShell)</h4>

```powershell
$ts = [DateTimeOffset]::UtcNow.ToUnixTimeSeconds()
adb -s 10.10.10.10:5555 shell "mkdir -p /sdcard/Android/data/com.mark.adbmonitor/files && echo $ts > /sdcard/Android/data/com.mark.adbmonitor/files/adb_heartbeat.txt"
```

    </td>
    <td width="50%" valign="top">
      <h4>🐧 Linux / macOS (Bash)</h4>

```bash
adb -s 10.10.10.10:5555 shell \
  'mkdir -p /sdcard/Android/data/com.mark.adbmonitor/files && date +%s > /sdcard/Android/data/com.mark.adbmonitor/files/adb_heartbeat.txt'
```

    </td>
  </tr>
</table>

> [!NOTE]
> **Janela de frescor (`HEARTBEAT_FRESH_SECONDS = 15L`):** se o seu watchdog enviar o heartbeat a cada `5–10 segundos`, o **ADB Monitor** manterá o status verde **ATIVA** continuamente. Caso o túnel VPN caia ou o PC pare de responder por mais de `15s`, o status alterna automaticamente para **AGUARDANDO CONEXAO** (ou **INATIVA** se a porta `5555` também fechar).

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="compilacao"></a>
## 🛠️ Compilação e Instalação

### Pré-requisitos
- **Android SDK** com `platforms/android-34` e `build-tools/34.0.0` (instalado em `%LOCALAPPDATA%\Android\Sdk`)
- **JDK 11+** (por padrão o [`build.ps1`](build.ps1) utiliza o JBR embutido do **Android Studio**)
- **ADB (`platform-tools`)** para instalação via USB ou TCP/IP

### 1. Compilar e assinar o APK (sem Gradle!)

```powershell
powershell -ExecutionPolicy Bypass -File .\build.ps1
```

> [!NOTE]
> O APK final assinado e verificado será gerado em **`build\AdbMonitor.apk`** (~21 KB). Caso `debug.keystore` não exista na raiz do projeto, o próprio [`build.ps1`](build.ps1) gera uma chave de desenvolvimento local automaticamente via `keytool`.

### 2. Instalar ou atualizar no dispositivo via ADB

```powershell
# Instalar ou atualizar preservando dados
adb install -r .\build\AdbMonitor.apk

# Abrir o ADB Monitor imediatamente
adb shell am start -n com.mark.adbmonitor/.MainActivity

# Acompanhar o diagnóstico ao vivo pelo Logcat
adb logcat -s AdbMonitor:I
```

<details>
<summary><b>🧱 Etapas executadas pelo <code>build.ps1</code> (Pipeline 6 passos)</b></summary>

1. **`[1/6] aapt2 compile`** — compila os recursos vetoriais e temas de `res/` em `build/compiled-res/res.zip`.
2. **`[2/6] aapt2 link`** — vincula o `AndroidManifest.xml` contra `android-34/android.jar` e gera `R.java`.
3. **`[3/6] javac --release 11`** — compila `MainActivity.java` e `R.java` em bytecode Java 11.
4. **`[4/6] d8 --min-api 26`** — converte os `.class` para `classes.dex`.
5. **`[5/6] jar -uf` + `zipalign -f 4`** — empacota `classes.dex` e alinha o APK em 4 bytes.
6. **`[6/6] keytool` + `apksigner sign & verify`** — gera `debug.keystore` (se ausente), assina e valida o APK final `build/AdbMonitor.apk`.

</details>

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<a id="changelog"></a>
## 📜 Histórico de Versões

| Versão | Status | `versionCode` | Principais Entregas |
| :--- | :---: | :---: | :--- |
| **`v1.1`** | ![Atual](https://img.shields.io/badge/ATUAL-2EA043?style=flat-square) | `2` | Detecção dinâmica do IP ativo da VPN (`VpnInfo`), suporte à faixa `10.20.0.x` (além de `10.10.10.x` e interfaces `wg*`/`tun*`/`ipsec*`), sondagem TCP da porta `5555` diretamente no IP VPN detectado em tempo real e exibição explícita do IP testado na linha `TCP VPN (:5555)` |
| **`v1.0`** | ![Inicial](https://img.shields.io/badge/INICIAL-1F6FEB?style=flat-square) | `1` | Lançamento inicial em Java puro (~21 KB): interface Dark estilo GitHub com 3 cards, máquina de estados de 3 níveis, 8 métricas de diagnóstico, sondagem TCP `127.0.0.1:5555` e `10.10.10.10:5555`, leitura de heartbeat (15s), auto-refresh 3s e logs estruturados no Logcat |

<p align="center"><img src="docs/images/divider-neon.svg" width="100%" alt="" /></p>

<div align="center">
  <img src="docs/images/footer.svg" alt="ADB Monitor — Desenvolvido e mantido por MarkMartinns" width="100%" />
</div>
