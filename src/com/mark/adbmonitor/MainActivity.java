package com.mark.adbmonitor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class MainActivity extends Activity {

    private static final String TAG = "AdbMonitor";
    private static final int ADB_PORT = 5555;
    private static final String VPN_IP = "10.10.10.10";
    private static final long HEARTBEAT_FRESH_SECONDS = 15L;
    private static final long REFRESH_INTERVAL_SECONDS = 3L;

    private static final int COLOR_BG = Color.parseColor("#0D1117");
    private static final int COLOR_CARD = Color.parseColor("#161B22");
    private static final int COLOR_BORDER = Color.parseColor("#30363D");
    private static final int COLOR_TEXT = Color.parseColor("#F0F6FC");
    private static final int COLOR_MUTED = Color.parseColor("#8B949E");
    private static final int COLOR_GREEN = Color.parseColor("#2EA043");
    private static final int COLOR_AMBER = Color.parseColor("#D29922");
    private static final int COLOR_RED = Color.parseColor("#F85149");
    private static final int COLOR_BLUE = Color.parseColor("#1F6FEB");

    private Handler mainHandler;
    private ScheduledExecutorService executor;
    private ScheduledFuture<?> pollFuture;

    private TextView txtLastUpdate;
    private View dotAdbStatus;
    private TextView txtAdbBadge;
    private TextView txtAdbDetail;

    private View dotPortStatus;
    private TextView txtPortBadge;
    private TextView txtPortDetail;

    private TextView valAdbEnabled;
    private TextView valAdbdSvc;
    private TextView valTcpPortProp;
    private TextView valTcpLocal;
    private TextView valTcpVpn;
    private TextView valVpnIp;
    private TextView valNetwork;
    private TextView valHeartbeat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainHandler = new Handler(Looper.getMainLooper());
        executor = Executors.newSingleThreadScheduledExecutor();
        buildUi();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (pollFuture == null || pollFuture.isCancelled()) {
            pollFuture = executor.scheduleWithFixedDelay(
                    this::runDiagnostics,
                    0,
                    REFRESH_INTERVAL_SECONDS,
                    TimeUnit.SECONDS
            );
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (pollFuture != null) {
            pollFuture.cancel(false);
            pollFuture = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null) {
            executor.shutdownNow();
        }
    }

    private void buildUi() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(COLOR_BG);
        scroll.setFillViewport(true);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(18);
        root.setPadding(pad, dp(28), pad, pad);
        scroll.addView(root);

        // Header
        TextView title = new TextView(this);
        title.setText("ADB Monitor");
        title.setTextColor(COLOR_TEXT);
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(title);

        txtLastUpdate = new TextView(this);
        txtLastUpdate.setText("Verificando...");
        txtLastUpdate.setTextColor(COLOR_MUTED);
        txtLastUpdate.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        txtLastUpdate.setPadding(0, dp(4), 0, dp(16));
        root.addView(txtLastUpdate);

        // Card 1: Conexao ADB
        LinearLayout cardAdb = createCard();
        cardAdb.addView(createCardTitle("CONEXAO ADB"));
        LinearLayout adbRow = new LinearLayout(this);
        adbRow.setOrientation(LinearLayout.HORIZONTAL);
        adbRow.setGravity(Gravity.CENTER_VERTICAL);
        adbRow.setPadding(0, dp(10), 0, dp(6));

        dotAdbStatus = createDot(COLOR_AMBER);
        adbRow.addView(dotAdbStatus);

        txtAdbBadge = new TextView(this);
        txtAdbBadge.setText("VERIFICANDO...");
        txtAdbBadge.setTextColor(COLOR_TEXT);
        txtAdbBadge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        txtAdbBadge.setTypeface(Typeface.DEFAULT_BOLD);
        txtAdbBadge.setPadding(dp(10), 0, 0, 0);
        adbRow.addView(txtAdbBadge);
        cardAdb.addView(adbRow);

        txtAdbDetail = new TextView(this);
        txtAdbDetail.setText("Aguardando leitura do status...");
        txtAdbDetail.setTextColor(COLOR_MUTED);
        txtAdbDetail.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        cardAdb.addView(txtAdbDetail);
        root.addView(cardAdb);

        // Card 2: Porta 5555
        LinearLayout cardPort = createCard();
        cardPort.addView(createCardTitle("PORTA 5555 (TCP/IP)"));
        LinearLayout portRow = new LinearLayout(this);
        portRow.setOrientation(LinearLayout.HORIZONTAL);
        portRow.setGravity(Gravity.CENTER_VERTICAL);
        portRow.setPadding(0, dp(10), 0, dp(6));

        dotPortStatus = createDot(COLOR_AMBER);
        portRow.addView(dotPortStatus);

        txtPortBadge = new TextView(this);
        txtPortBadge.setText("VERIFICANDO...");
        txtPortBadge.setTextColor(COLOR_TEXT);
        txtPortBadge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        txtPortBadge.setTypeface(Typeface.DEFAULT_BOLD);
        txtPortBadge.setPadding(dp(10), 0, 0, 0);
        portRow.addView(txtPortBadge);
        cardPort.addView(portRow);

        txtPortDetail = new TextView(this);
        txtPortDetail.setText("Testando 127.0.0.1:5555 e 10.10.10.10:5555...");
        txtPortDetail.setTextColor(COLOR_MUTED);
        txtPortDetail.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        cardPort.addView(txtPortDetail);
        root.addView(cardPort);

        // Card 3: Diagnostico Detalhado
        LinearLayout cardDiag = createCard();
        cardDiag.addView(createCardTitle("DIAGNOSTICO DETALHADO"));

        valAdbEnabled = addDiagRow(cardDiag, "Depuracao ADB");
        valAdbdSvc = addDiagRow(cardDiag, "Servico adbd");
        valTcpPortProp = addDiagRow(cardDiag, "service.adb.tcp.port");
        valTcpLocal = addDiagRow(cardDiag, "TCP Local (127.0.0.1:5555)");
        valTcpVpn = addDiagRow(cardDiag, "TCP VPN (:5555)");
        valVpnIp = addDiagRow(cardDiag, "VPN / IP ativo");
        valNetwork = addDiagRow(cardDiag, "Rede atual");
        valHeartbeat = addDiagRow(cardDiag, "Heartbeat Notebook");
        root.addView(cardDiag);

        // Button
        Button btnRefresh = new Button(this);
        btnRefresh.setText("Verificar agora");
        btnRefresh.setTextColor(Color.WHITE);
        btnRefresh.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        btnRefresh.setTypeface(Typeface.DEFAULT_BOLD);
        GradientDrawable btnBg = new GradientDrawable();
        btnBg.setColor(COLOR_BLUE);
        btnBg.setCornerRadius(dp(10));
        btnRefresh.setBackground(btnBg);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(48)
        );
        btnParams.topMargin = dp(6);
        btnRefresh.setLayoutParams(btnParams);
        btnRefresh.setOnClickListener(v -> executor.execute(this::runDiagnostics));
        root.addView(btnRefresh);

        TextView note = new TextView(this);
        note.setText("Atualizacao automatica a cada 3s");
        note.setTextColor(COLOR_MUTED);
        note.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        note.setGravity(Gravity.CENTER);
        note.setPadding(0, dp(10), 0, dp(8));
        root.addView(note);

        setContentView(scroll);
    }

    private LinearLayout createCard() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(COLOR_CARD);
        bg.setCornerRadius(dp(14));
        bg.setStroke(dp(1), COLOR_BORDER);
        card.setBackground(bg);
        int p = dp(16);
        card.setPadding(p, p, p, p);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        lp.bottomMargin = dp(14);
        card.setLayoutParams(lp);
        return card;
    }

    private TextView createCardTitle(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(COLOR_MUTED);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setLetterSpacing(0.08f);
        return tv;
    }

    private View createDot(int color) {
        View dot = new View(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(14), dp(14));
        dot.setLayoutParams(lp);
        setDotColor(dot, color);
        return dot;
    }

    private void setDotColor(View dot, int color) {
        GradientDrawable gd = new GradientDrawable();
        gd.setShape(GradientDrawable.OVAL);
        gd.setColor(color);
        dot.setBackground(gd);
    }

    private TextView addDiagRow(LinearLayout parent, String label) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, dp(8), 0, dp(2));

        TextView lbl = new TextView(this);
        lbl.setText(label);
        lbl.setTextColor(COLOR_MUTED);
        lbl.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        LinearLayout.LayoutParams lp1 = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.1f);
        lbl.setLayoutParams(lp1);
        row.addView(lbl);

        TextView val = new TextView(this);
        val.setText("...");
        val.setTextColor(COLOR_TEXT);
        val.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        val.setTypeface(Typeface.MONOSPACE);
        val.setGravity(Gravity.END);
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        val.setLayoutParams(lp2);
        row.addView(val);

        parent.addView(row);
        return val;
    }

    private int dp(int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                getResources().getDisplayMetrics()
        );
    }

    private void runDiagnostics() {
        boolean adbEnabled = isAdbEnabled();
        String adbdSvc = getProp("init.svc.adbd");
        String tcpPortProp = getProp("service.adb.tcp.port");
        boolean localOpen = testTcpPort("127.0.0.1", ADB_PORT, 800);
        VpnInfo vpn = detectVpnInterface();
        String activeVpnIp = (vpn.ip != null) ? vpn.ip : VPN_IP;
        boolean vpnOpen = testTcpPort(activeVpnIp, ADB_PORT, 800);
        boolean portOpen = localOpen || vpnOpen;
        String vpnInfo = vpn.label;
        String netInfo = detectActiveNetwork();
        HeartbeatInfo hb = readHeartbeat();

        String nowStr = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());

        final int adbColor;
        final String adbBadge;
        final String adbDetail;

        if (portOpen && hb.isFresh) {
            adbColor = COLOR_GREEN;
            adbBadge = "ATIVA (Notebook conectado)";
            adbDetail = "Watchdog do notebook ativo via VPN (" + hb.label + ").";
        } else if (adbEnabled && portOpen) {
            adbColor = COLOR_AMBER;
            adbBadge = "AGUARDANDO CONEXAO";
            adbDetail = "ADB TCP/IP pronto na porta 5555, sem heartbeat recente do notebook.";
        } else {
            adbColor = COLOR_RED;
            adbBadge = "INATIVA";
            if (!adbEnabled) {
                adbDetail = "Depuracao USB/ADB esta desativada nas opcoes do desenvolvedor.";
            } else {
                adbDetail = "Porta 5555 fechada. Reconecte o cabo ou ative adb tcpip 5555.";
            }
        }

        final int portColor = portOpen ? COLOR_GREEN : COLOR_RED;
        final String portBadge = portOpen ? "ABERTA" : "FECHADA";
        final String portDetail = String.format(
                Locale.US,
                "Local 127.0.0.1:5555 = %s  |  VPN %s:5555 = %s",
                localOpen ? "OK" : "Fechada",
                activeVpnIp,
                vpnOpen ? "OK" : "Fechada"
        );

        Log.i(TAG, "ADB=" + adbBadge + " | PORT5555=" + portBadge
                + " | local=" + localOpen + " | vpn=" + vpnOpen
                + " | net=" + netInfo + " | hb=" + hb.label);

        mainHandler.post(() -> {
            txtLastUpdate.setText("Ultima verificacao: " + nowStr);

            setDotColor(dotAdbStatus, adbColor);
            txtAdbBadge.setText(adbBadge);
            txtAdbBadge.setTextColor(adbColor);
            txtAdbDetail.setText(adbDetail);

            setDotColor(dotPortStatus, portColor);
            txtPortBadge.setText(portBadge);
            txtPortBadge.setTextColor(portColor);
            txtPortDetail.setText(portDetail);

            valAdbEnabled.setText(adbEnabled ? "Ativada (1)" : "Desativada (0)");
            valAdbEnabled.setTextColor(adbEnabled ? COLOR_GREEN : COLOR_RED);

            valAdbdSvc.setText(adbdSvc.isEmpty() ? "desconhecido" : adbdSvc);
            valAdbdSvc.setTextColor("running".equalsIgnoreCase(adbdSvc) ? COLOR_GREEN : COLOR_AMBER);

            valTcpPortProp.setText(tcpPortProp.isEmpty() ? "(nao definida)" : tcpPortProp);
            valTcpPortProp.setTextColor("5555".equals(tcpPortProp) ? COLOR_GREEN : COLOR_AMBER);

            valTcpLocal.setText(localOpen ? "Aberta" : "Fechada");
            valTcpLocal.setTextColor(localOpen ? COLOR_GREEN : COLOR_RED);

            valTcpVpn.setText((vpnOpen ? "Aberta" : "Fechada") + " (" + activeVpnIp + ")");
            valTcpVpn.setTextColor(vpnOpen ? COLOR_GREEN : COLOR_RED);

            valVpnIp.setText(vpnInfo);
            valVpnIp.setTextColor(vpn.ip != null ? COLOR_GREEN : COLOR_AMBER);

            valNetwork.setText(netInfo);
            valNetwork.setTextColor(COLOR_TEXT);

            valHeartbeat.setText(hb.label);
            valHeartbeat.setTextColor(hb.isFresh ? COLOR_GREEN : COLOR_MUTED);
        });
    }

    private boolean isAdbEnabled() {
        try {
            return Settings.Global.getInt(getContentResolver(), Settings.Global.ADB_ENABLED, 0) == 1;
        } catch (Exception e) {
            return false;
        }
    }

    private String getProp(String name) {
        Process p = null;
        try {
            p = Runtime.getRuntime().exec(new String[]{"getprop", name});
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String line = br.readLine();
                return line != null ? line.trim() : "";
            }
        } catch (Exception e) {
            return "";
        } finally {
            if (p != null) {
                p.destroy();
            }
        }
    }

    private boolean testTcpPort(String host, int port, int timeoutMs) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), timeoutMs);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static final class VpnInfo {
        final String label;
        final String ip;

        VpnInfo(String label, String ip) {
            this.label = label;
            this.ip = ip;
        }
    }

    private VpnInfo detectVpnInterface() {
        try {
            Enumeration<NetworkInterface> ifaces = NetworkInterface.getNetworkInterfaces();
            while (ifaces != null && ifaces.hasMoreElements()) {
                NetworkInterface nif = ifaces.nextElement();
                if (!nif.isUp()) {
                    continue;
                }
                String name = nif.getName();
                Enumeration<InetAddress> addrs = nif.getInetAddresses();
                while (addrs.hasMoreElements()) {
                    InetAddress addr = addrs.nextElement();
                    if (addr instanceof Inet4Address) {
                        String ip = addr.getHostAddress();
                        if (ip != null && (ip.startsWith("10.10.10.")
                                || ip.startsWith("10.20.0.")
                                || name.startsWith("ipsec")
                                || name.startsWith("tun")
                                || name.startsWith("wg"))) {
                            return new VpnInfo(name + " (" + ip + ")", ip);
                        }
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return new VpnInfo("VPN desconectada", null);
    }

    private String detectActiveNetwork() {
        try {
            ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) {
                return "Indisponivel";
            }
            Network active = cm.getActiveNetwork();
            if (active == null) {
                return "Sem rede";
            }
            NetworkCapabilities caps = cm.getNetworkCapabilities(active);
            if (caps == null) {
                return "Desconhecida";
            }
            boolean hasWifi = caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI);
            boolean hasCell = caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR);
            boolean hasVpn = caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN);
            String base = hasWifi ? "Wi-Fi" : (hasCell ? "Dados Moveis" : "Outra");
            return hasVpn ? (base + " + VPN") : base;
        } catch (Exception e) {
            return "Erro";
        }
    }

    private static class HeartbeatInfo {
        final boolean isFresh;
        final String label;

        HeartbeatInfo(boolean isFresh, String label) {
            this.isFresh = isFresh;
            this.label = label;
        }
    }

    private HeartbeatInfo readHeartbeat() {
        try {
            File extDir = getExternalFilesDir(null);
            if (extDir == null) {
                return new HeartbeatInfo(false, "Nao recebido");
            }
            File hbFile = new File(extDir, "adb_heartbeat.txt");
            if (!hbFile.exists()) {
                return new HeartbeatInfo(false, "Nao recebido");
            }
            String content;
            try (BufferedReader br = new BufferedReader(new FileReader(hbFile))) {
                content = br.readLine();
            }
            if (content == null || content.trim().isEmpty()) {
                return new HeartbeatInfo(false, "Vazio");
            }
            long hbEpoch = Long.parseLong(content.trim());
            long nowEpoch = System.currentTimeMillis() / 1000L;
            long age = Math.max(0L, nowEpoch - hbEpoch);
            boolean fresh = age <= HEARTBEAT_FRESH_SECONDS;
            return new HeartbeatInfo(fresh, "ha " + age + "s");
        } catch (Exception e) {
            return new HeartbeatInfo(false, "Erro leitura");
        }
    }
}
