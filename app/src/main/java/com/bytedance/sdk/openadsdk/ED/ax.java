package com.bytedance.sdk.openadsdk.ED;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax {
    private gq ax;
    private gb gq;
    private pFY pFY;
    private final String gb = "StrategyCenter";
    private int jK = 0;
    private Runnable cHk = new Runnable() { // from class: com.bytedance.sdk.openadsdk.ED.ax.2
        @Override // java.lang.Runnable
        public void run() {
            ax.this.pFY();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY() {
        gq gqVar = this.ax;
        if (gqVar == null || gqVar.jK() == null || this.ax.cHk() == null) {
            return;
        }
        this.ax.gb().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ED.ax.1
            @Override // java.lang.Runnable
            public void run() {
                HttpURLConnection httpURLConnection;
                OutputStream outputStreamUrlConnectionGetOutputStream;
                ax.this.jK++;
                try {
                    if (ax.this.gq != null) {
                        ax.this.gq.gb();
                    }
                    httpURLConnection = (HttpURLConnection) new URL(ax.this.ax.jK()).openConnection();
                    if (ax.this.ax.Czi() != null && ax.this.ax.Czi().size() > 0) {
                        for (Map.Entry<String, String> entry : ax.this.ax.Czi().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    try {
                        outputStreamUrlConnectionGetOutputStream = PangleNetworkBridge.urlConnectionGetOutputStream(httpURLConnection);
                    } catch (Throwable th) {
                        th = th;
                        outputStreamUrlConnectionGetOutputStream = null;
                    }
                } catch (Throwable th2) {
                    if (th2.getMessage() != null) {
                        th2.getMessage();
                    }
                    if (ax.this.gq != null) {
                        ax.this.gq.gb(-1, th2.getMessage());
                    }
                }
                try {
                    outputStreamUrlConnectionGetOutputStream.write(ax.this.ax.cHk().toString().getBytes());
                    outputStreamUrlConnectionGetOutputStream.close();
                    int iHttpUrlConnectionGetResponseCode = PangleNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                    if (iHttpUrlConnectionGetResponseCode == 200) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(PangleNetworkBridge.urlConnectionGetInputStream(httpURLConnection)));
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                stringBuffer.append(line);
                            }
                        }
                        bufferedReader.close();
                        JSONObject jSONObjectGb = ax.this.ax.gb(PangleNetworkBridge.jsonObjectInit(stringBuffer.toString()));
                        ax.this.pFY.gb();
                        ax.this.pFY.gb(jSONObjectGb);
                        if (ax.this.gq != null) {
                            ax.this.gq.pFY();
                        }
                    } else if (ax.this.gq != null) {
                        ax.this.gq.gb(iHttpUrlConnectionGetResponseCode, httpURLConnection.getResponseMessage());
                    }
                    ax.this.pFY.gb("local_last_update_time", System.currentTimeMillis());
                    ax.this.gb();
                } catch (Throwable th3) {
                    th = th3;
                    if (outputStreamUrlConnectionGetOutputStream != null) {
                        outputStreamUrlConnectionGetOutputStream.close();
                    }
                    throw th;
                }
            }
        });
    }

    public ax(gq gqVar) {
        this.pFY = null;
        jK jKVar = new jK(gqVar);
        this.ax = jKVar;
        String strAx = jKVar.ax();
        if (!TextUtils.isEmpty(strAx) && !strAx.startsWith("pag")) {
            strAx = "pag_".concat(strAx);
        }
        this.pFY = new pFY(this.ax.pFY(), strAx);
    }

    public void gb(gb gbVar) {
        this.gq = gbVar;
    }

    public void gb() {
        if (this.ax != null) {
            int i = 3600000;
            int iGb = this.pFY.gb("req_interval", 3600000);
            long j = 0;
            long jPFY = this.pFY.pFY("local_last_update_time", 0L);
            if (iGb >= 600000 && iGb <= 86400000) {
                i = iGb;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jPFY;
            "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis));
            if (jCurrentTimeMillis >= 0) {
                long j2 = i;
                if (jCurrentTimeMillis <= j2) {
                    j = j2 - jCurrentTimeMillis;
                }
            }
            "after  realInterval=".concat(String.valueOf(j));
            this.ax.gq().removeCallbacks(this.cHk);
            if (this.jK > 24) {
                return;
            }
            this.ax.gq().postDelayed(this.cHk, j);
        }
    }

    public int gb(String str, int i) {
        pFY pfy = this.pFY;
        return pfy == null ? i : pfy.gb(str, i);
    }

    public String gb(String str, String str2) {
        pFY pfy = this.pFY;
        return pfy == null ? str2 : pfy.gb(str, str2);
    }

    public boolean gb(String str, boolean z) {
        pFY pfy = this.pFY;
        return pfy == null ? z : pfy.gb(str, z);
    }
}
