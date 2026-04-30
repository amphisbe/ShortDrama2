package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.smartdigimkt.x.g;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Is {
    private static final AtomicInteger gb = new AtomicInteger(0);
    private static final AtomicBoolean pFY = new AtomicBoolean(false);

    public static class gb implements lK.gb {
        private static final AtomicBoolean gb = new AtomicBoolean(false);
        private static volatile long pFY = -1;

        private gb() {
        }

        public static void gb() {
            if (gb.compareAndSet(false, true)) {
                pFY = System.currentTimeMillis();
                com.bytedance.sdk.component.utils.lK.gb(new gb(), ZMn.gb());
            }
        }

        public void pFY() {
            com.bytedance.sdk.component.utils.lK.gb(this);
        }

        @Override // com.bytedance.sdk.component.utils.lK.gb
        public void gb(Context context, Intent intent, boolean z, int i) {
            if (System.currentTimeMillis() - pFY >= 2000 && i != 0) {
                Is.ax();
                Is.pFY(Rct.gb(ZMn.gb()));
                pFY();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ax() {
        gb.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gq() {
        if (gb.getAndIncrement() <= 0) {
            com.bytedance.sdk.openadsdk.utils.UF.gb().schedule(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Is.2
                @Override // java.lang.Runnable
                public void run() {
                    Is.pFY(Rct.gb(ZMn.gb()));
                }
            }, 10000L, TimeUnit.MILLISECONDS);
        }
    }

    public static void pFY(final String str) {
        com.bytedance.sdk.openadsdk.utils.UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("ipv6") { // from class: com.bytedance.sdk.openadsdk.core.Is.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectGb;
                final String strBPf = iwK.BPf();
                com.bytedance.sdk.openadsdk.kf.ax.gb(0, strBPf);
                com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Is.1.1
                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                        gbVar.pFY("ipv6");
                        return gbVar;
                    }
                });
                if (TextUtils.isEmpty(strBPf)) {
                    com.bytedance.sdk.openadsdk.kf.ax.gb(-1, strBPf, -1, "url is null");
                    com.bytedance.sdk.openadsdk.kf.gb.jK.gb("ipv6", "", -2, "url is null");
                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Is.1.2
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar.pFY("ipv6");
                            return gbVar;
                        }
                    });
                    return;
                }
                com.bytedance.sdk.component.Czi.pFY.gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
                try {
                    gqVarPFY.pFY(strBPf);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("connect_type", com.bytedance.sdk.component.utils.lK.gb(ZMn.gb(), 0L));
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("device_id", Long.parseLong(str));
                    }
                    jSONObject.put(g.B, com.bytedance.sdk.openadsdk.gq.gb.ax.gb().pFY());
                    if (com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gb(PangleEncryptConstant.CryptDataScene.APP_LOG)) {
                        jSONObjectGb = PangleEncryptManager.encryptType4(jSONObject, new Wm(PangleEncryptConstant.CryptDataScene.DUAL_EVENT));
                        if (jSONObjectGb != null && jSONObjectGb.optInt("cypher") == 4) {
                            lw.pFY(true);
                            gqVarPFY.pFY("x-pgli18n", "4");
                            gqVarPFY.pFY("Content-Type", "application/json; charset=utf-8");
                        } else {
                            lw.pFY(false);
                        }
                    } else {
                        jSONObjectGb = com.bytedance.sdk.component.utils.gb.gb(jSONObject);
                        if (Is.pFY(jSONObjectGb)) {
                            gqVarPFY.pFY(RtspHeaders.CONTENT_ENCODING, "union_sdk_encode");
                        }
                    }
                    if (Is.pFY(jSONObjectGb)) {
                        jSONObject = jSONObjectGb;
                    }
                    gqVarPFY.pFY("Content-Type", "application/json; charset=utf-8");
                    gqVarPFY.pFY("User-Agent", iwK.gq());
                    gqVarPFY.gb(jSONObject);
                    gqVarPFY.gb(6);
                    gqVarPFY.gb("send_i_p_v6");
                    gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.Is.1.3
                        @Override // com.bytedance.sdk.component.Czi.gb.gb
                        public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                            if (pfy.cHk()) {
                                Is.pFY(pfy.gq(), strBPf);
                                return;
                            }
                            com.bytedance.sdk.openadsdk.kf.ax.gb(-1, strBPf, pfy.gb(), pfy.pFY());
                            com.bytedance.sdk.openadsdk.kf.gb.jK.gb("ipv6", strBPf, pfy.gb(), pfy.pFY());
                            com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Is.1.3.1
                                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                    gbVar.pFY("ipv6");
                                    return gbVar;
                                }
                            });
                            Is.gq();
                        }

                        @Override // com.bytedance.sdk.component.Czi.gb.gb
                        public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                            if (iOException != null) {
                                com.bytedance.sdk.openadsdk.kf.ax.gb(-1, strBPf, 1, iOException.getMessage());
                                com.bytedance.sdk.openadsdk.kf.gb.jK.gb("ipv6", strBPf, -1, iOException.getMessage());
                                com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Is.1.3.2
                                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                        gbVar.pFY("ipv6");
                                        return gbVar;
                                    }
                                });
                            }
                            Is.gq();
                        }
                    });
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.kf.ax.gb(-1, strBPf, -2, e.getMessage());
                    com.bytedance.sdk.openadsdk.kf.gb.jK.gb("ipv6", strBPf, -3, e.getMessage());
                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Is.1.4
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar.pFY("ipv6");
                            return gbVar;
                        }
                    });
                    com.bytedance.sdk.component.utils.CJb.ax("build ipv6 request failed:" + e.getMessage(), new Object[0]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void pFY(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Is.pFY(java.lang.String, java.lang.String):void");
    }

    public static void gb(String str) {
        AtomicBoolean atomicBoolean = pFY;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!com.bytedance.sdk.component.utils.fw.Ofk(ZMn.gb())) {
                atomicBoolean.set(false);
            } else {
                gb.gb();
                pFY(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean pFY(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }
}
