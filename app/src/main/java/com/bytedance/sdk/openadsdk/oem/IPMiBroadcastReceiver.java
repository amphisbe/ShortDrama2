package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.rpe;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.gq.ax;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver gb;
    private gb ax;
    private int gq = 0;
    private final LruCache<String, bwT> pFY;

    private IPMiBroadcastReceiver() {
        int i = 10;
        int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("ip_data_config", "ip_ad_cache_count", 10);
        if (iGb > 0 && iGb <= 200) {
            i = iGb;
        }
        this.pFY = new LruCache<>(i);
    }

    public void gb(String str, bwT bwt) {
        if (TextUtils.isEmpty(str) || bwt == null || this.pFY.get(str) != null) {
            return;
        }
        this.pFY.put(str, bwt);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            UF.ax(new Ofk("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    final int i;
                    final int i2;
                    final int i3;
                    try {
                        int intExtra = 0;
                        final int intExtra2 = intent.getIntExtra("errorCode", 0);
                        if (intExtra2 < 0) {
                            int intExtra3 = intent.getIntExtra("reason", 0);
                            if (intExtra2 == -4 && intExtra3 == -1) {
                                return;
                            } else {
                                i = intExtra3;
                            }
                        } else {
                            i = 0;
                        }
                        if (intExtra2 == 5) {
                            int intExtra4 = intent.getIntExtra("status", 0);
                            if (intExtra4 == -2) {
                                try {
                                    intExtra = intent.getIntExtra("progress", 0);
                                } catch (Throwable unused) {
                                    IPMiBroadcastReceiver.this.gq = 1;
                                }
                                if (intExtra < 100) {
                                    return;
                                }
                            }
                            i2 = intExtra4;
                            i3 = intExtra;
                        } else {
                            i2 = 0;
                            i3 = 0;
                        }
                        String stringExtra = intent.getStringExtra("packageName");
                        gb gbVar = IPMiBroadcastReceiver.this.ax;
                        if (intExtra2 > 0 && gbVar != null) {
                            gbVar.gb(stringExtra, intExtra2);
                        }
                        final bwT bwtGb = IPMiBroadcastReceiver.this.gb(stringExtra);
                        if (bwtGb != null) {
                            ax.gb(System.currentTimeMillis(), bwtGb, iwK.gb(bwtGb), "ip_listener_log", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                                public JSONObject gb() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject();
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("ip_error_code", intExtra2);
                                        bwT bwt = bwtGb;
                                        if (bwt != null) {
                                            jSONObject3.put("ip_is_w2a", bwt.Db());
                                        }
                                        int i4 = intExtra2;
                                        if (i4 > 0) {
                                            if (i4 == 5) {
                                                jSONObject3.put("ip_status", i2);
                                                jSONObject3.put("ip_exec_type", IPMiBroadcastReceiver.this.gq);
                                            }
                                            if (i2 == -2) {
                                                jSONObject3.put("ip_progress", i3);
                                            }
                                        }
                                        if (intExtra2 < 0) {
                                            jSONObject3.put("ip_reason", i);
                                        }
                                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                                        jSONObject.put("ad_extra_data", jSONObject2);
                                        return jSONObject;
                                    } catch (Throwable th) {
                                        CJb.ax("IPMiBroadcastReceiver", th.getMessage());
                                        return jSONObject;
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        CJb.ax("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }

    public bwT gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.pFY.get(str);
    }

    public void gb(gb gbVar) {
        this.ax = gbVar;
    }

    public void gb() {
        this.ax = null;
    }

    public static IPMiBroadcastReceiver gb(Context context) {
        if (com.bytedance.sdk.openadsdk.eo.gb.gb("ip_data_config", "ip_link_listener", 0) == 0) {
            return null;
        }
        if (gb == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                try {
                    if (gb == null) {
                        gb = new IPMiBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        if (Build.VERSION.SDK_INT >= 34 && iwK.cHk(context) >= 34) {
                            context.registerReceiver(gb, intentFilter, 2);
                        } else {
                            context.registerReceiver(gb, intentFilter);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public static void gb(final Context context, bwT bwt) {
        rpe rpeVarRN;
        if (gb == null && bwt != null && (rpeVarRN = bwt.rN()) != null && rpeVarRN.Czi()) {
            pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPMiBroadcastReceiver.gb(ZMn.gb(context));
                    } catch (Throwable th) {
                        CJb.ax("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }
}
