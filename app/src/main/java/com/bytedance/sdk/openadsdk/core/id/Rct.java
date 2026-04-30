package com.bytedance.sdk.openadsdk.core.id;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.smartdigimkt.b0.a;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Rct {
    private static String gb;
    private static String pFY;

    public static String ax() {
        Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb;
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar;
        String strAx;
        if (pFY == null) {
            pFY = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarPFY = com.bytedance.sdk.component.adexpress.gb.pFY.Ofk.pFY();
        if (gbVarPFY != null && (mapGb = gbVarPFY.gb()) != null && (gbVar = mapGb.get(a.k)) != null && (strAx = gbVar.ax()) != null && !strAx.equals(pFY)) {
            pFY = strAx;
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_sp", "js_render_v3_ver", strAx);
        }
        return pFY;
    }

    public static String pFY() {
        String strAx;
        if (gb == null) {
            gb = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarPFY = com.bytedance.sdk.component.adexpress.gb.pFY.Ofk.pFY();
        if (gbVarPFY != null && (strAx = gbVarPFY.ax()) != null && !strAx.equals(gb)) {
            gb = strAx;
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_sp", "js_render_ver", strAx);
        }
        return gb;
    }

    public static void gb() {
        com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().gb(new com.bytedance.sdk.component.adexpress.gb.gb.pFY() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.1
            @Override // com.bytedance.sdk.component.adexpress.gb.gb.pFY
            public int gb(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.pFY
            public Cursor gb(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new com.bytedance.sdk.openadsdk.multipro.aidl.ax(com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.pFY
            public int gb(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.pFY
            public void gb(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().gb(new com.bytedance.sdk.component.adexpress.gb.gb.ax() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.2

            /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.id.Rct$2$1, reason: invalid class name */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ int ax;
                final /* synthetic */ MessageQueue[] gb;
                final /* synthetic */ int pFY;

                public AnonymousClass1(MessageQueue[] messageQueueArr, int i, int i2) {
                    this.gb = messageQueueArr;
                    this.pFY = i;
                    this.ax = i2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.gb[0] = Looper.myQueue();
                    gb(this.gb[0], this.pFY, this.ax);
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int Rct() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int id() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public boolean ZMn() {
                return com.bytedance.sdk.openadsdk.eo.gb.gb("destroy_render_script", true);
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int fw() {
                return com.bytedance.sdk.openadsdk.eo.gb.gb("gaussian_blur_type", 0);
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public Context pFY() {
                return com.bytedance.sdk.openadsdk.core.ZMn.gb();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void pFY(final MessageQueue messageQueue, final int i) {
                if (messageQueue == null || i <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.2.4
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.gb.pFY(i, false, messageQueue).pFY();
                        return false;
                    }
                });
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public com.bytedance.sdk.component.Czi.pFY.pFY Czi() {
                com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
                pfyAx.gb(8);
                pfyAx.gb("express_get");
                return pfyAx;
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public ExecutorService Db() {
                if (UF.Rct()) {
                    return UF.jK();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int Is() {
                return com.bytedance.sdk.openadsdk.core.ZMn.gq().cP();
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int LQ() {
                return com.bytedance.sdk.openadsdk.core.ZMn.gq().ChH();
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public String Ofk() {
                return com.bytedance.sdk.openadsdk.core.id.pFY().gq();
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int YM() {
                return Lb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb());
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public Handler ax() {
                return com.bytedance.sdk.openadsdk.core.pn.ax();
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public com.bytedance.sdk.component.Czi.pFY.gb cHk() {
                com.bytedance.sdk.component.Czi.pFY.gb gbVarGq = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().gq();
                gbVarGq.gb(8);
                gbVarGq.gb("express_down");
                return gbVarGq;
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int gb() {
                if (com.bytedance.sdk.openadsdk.core.ZMn.gq() == null) {
                    return 0;
                }
                return com.bytedance.sdk.openadsdk.core.ZMn.gq().gq();
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public void gq() {
                int iChH = com.bytedance.sdk.openadsdk.core.ZMn.gq().ChH();
                int iCP = com.bytedance.sdk.openadsdk.core.ZMn.gq().cP();
                if (iChH != 0 || iCP != 0) {
                    com.bytedance.sdk.component.adexpress.jK.jK.gb().gb(iChH);
                    com.bytedance.sdk.component.adexpress.jK.jK.gb().pFY(iCP);
                    int iCHk = com.bytedance.sdk.openadsdk.eo.gb.cHk();
                    int iJK = com.bytedance.sdk.openadsdk.eo.gb.jK();
                    if (iCHk == 0 && iJK == 0) {
                        return;
                    }
                    gb(com.bytedance.sdk.openadsdk.core.pn.ax().getLooper().getQueue(), iJK, iCHk);
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public com.bytedance.sdk.component.adexpress.gb.ax.gb jK() {
                return com.bytedance.sdk.openadsdk.core.ZMn.ax().gb();
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public int kf() {
                return Lb.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb());
            }

            @Override // com.bytedance.sdk.component.adexpress.gb.gb.ax
            public ExecutorService pn() {
                if (UF.Rct()) {
                    return UF.LQ();
                }
                return null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void gb(final MessageQueue messageQueue, final int i, final int i2) {
                if (messageQueue != null) {
                    final int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("ad_load_and_render_opt", "w_p_delay", 500);
                    Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            pFY(messageQueue, i);
                            gb(messageQueue, i2);
                        }
                    };
                    if (iGb > 0) {
                        com.bytedance.sdk.openadsdk.core.pn.ax().postDelayed(runnable, iGb);
                    } else {
                        runnable.run();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void gb(final MessageQueue messageQueue, final int i) {
                if (messageQueue == null || i <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.2.3
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.gb.pFY(i, true, messageQueue).pFY();
                        return false;
                    }
                });
            }
        });
        com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().gb(new com.bytedance.sdk.component.adexpress.gb.gb.gq() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.3
            @Override // com.bytedance.sdk.component.adexpress.gb.gb.gq
            public void gb(int i) {
                com.bytedance.sdk.openadsdk.kf.ax.gb().gb(com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().pFY(i).cHk(com.bytedance.sdk.openadsdk.core.Ofk.gb(i)));
            }
        });
        com.bytedance.sdk.component.id.gb.gb.gb().gb(new com.bytedance.sdk.component.id.gb.pFY() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.4
            @Override // com.bytedance.sdk.component.id.gb.pFY
            public void gb(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.gq.ax.ax(com.bytedance.sdk.openadsdk.utils.pFY.pFY(), str, str2, jSONObject);
            }

            @Override // com.bytedance.sdk.component.id.gb.pFY
            public void gb(com.bytedance.sdk.component.id.pFY.gb gbVar, String str, String str2, JSONObject jSONObject, long j) {
                com.bytedance.sdk.openadsdk.core.model.bwT bwt = new com.bytedance.sdk.openadsdk.core.model.bwT();
                bwt.Wm(gbVar.gb());
                bwt.lK(gbVar.pFY());
                bwt.bwT(gbVar.ax());
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, str, str2, jSONObject, j);
            }

            @Override // com.bytedance.sdk.component.id.gb.pFY
            public void gb(com.bytedance.sdk.component.id.pFY.gb gbVar, String str, final String str2, final JSONObject jSONObject) {
                if (gbVar != null) {
                    com.bytedance.sdk.openadsdk.core.model.bwT bwt = new com.bytedance.sdk.openadsdk.core.model.bwT();
                    bwt.Wm(gbVar.gb());
                    bwt.lK(gbVar.pFY());
                    bwt.bwT(gbVar.ax());
                    com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.core.id.Rct.4.1
                        @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                        public JSONObject gb() {
                            return jSONObject;
                        }
                    });
                }
            }
        });
    }
}
