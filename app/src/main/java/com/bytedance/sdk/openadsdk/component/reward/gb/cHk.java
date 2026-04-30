package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.pFY.pFY;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class cHk {
    private final gb gb;

    public void gb(float[] fArr, final com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy, final com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy2) {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        com.bytedance.sdk.openadsdk.component.reward.view.LQ lq;
        Arrays.toString(fArr);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(String.valueOf(this.gb.pFY.ItR())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build();
        gb gbVar = this.gb;
        gbVar.lK.gb(adSlotBuild, gbVar.Xia.kf);
        gb gbVar2 = this.gb;
        Db db = gbVar2.vA;
        if (db != null && (lq = gbVar2.lK) != null) {
            db.gb(lq.gb());
        }
        this.gb.lK.gb(new com.bytedance.sdk.openadsdk.core.id.kf() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.cHk.1
            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void gb(boolean z, String str) {
                if (cHk.this.gb.td != z) {
                    cHk.this.gb.vA.gb(str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public boolean pFY(JSONObject jSONObject) {
                return com.bytedance.sdk.openadsdk.component.reward.gb.gb(cHk.this.gb);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public long ax() {
                return cHk.this.gb.bwT.Db();
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void cHk() {
                cHk.this.gb.pst.gb(pfy2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public long gq() {
                return cHk.this.gb.bwT.gb();
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public int jK() {
                if (cHk.this.gb.lK.ax()) {
                    return 4;
                }
                if (cHk.this.gb.lK.gq()) {
                    return 5;
                }
                if (cHk.this.gb.bwT.LQ()) {
                    return 1;
                }
                if (cHk.this.gb.bwT.cHk()) {
                    return 2;
                }
                cHk.this.gb.bwT.id();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void pFY() {
                if (cHk.this.gb.Xia == null || cHk.this.gb.Xia.LQ() == null) {
                    return;
                }
                cHk.this.gb.Xia.LQ().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void gb() {
                cHk.this.gb.vA.gq();
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void gb(String str, JSONObject jSONObject) {
                if (cHk.this.gb == null || cHk.this.gb.Dy == null) {
                    return;
                }
                cHk.this.gb.Dy.gb(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void pFY(int i) {
                cHk.this.gb.ChH = i;
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public boolean gb(JSONObject jSONObject) {
                if (cHk.this.gb == null || cHk.this.gb.bwT == null) {
                    return false;
                }
                return cHk.this.gb.bwT.gb(jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void gb(int i) {
                if (i != 1) {
                    if (i == 2) {
                        cHk.this.gb.bwT.nU();
                        return;
                    }
                    if (i == 3) {
                        cHk.this.gb.bwT.gb(pfy);
                        return;
                    } else if (i == 4) {
                        cHk.this.gb.bwT.fw();
                        return;
                    } else if (i != 5) {
                        return;
                    }
                }
                if (cHk.this.gb.bwT.cHk() || cHk.this.gb.bwT.id()) {
                    return;
                }
                pfy.gb(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void gb(int i, String str) {
                cHk.this.gb.bwT.gb(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.kf
            public void gb(int i, com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
                cHk.this.gb.Xia.gb(i, pnVar);
            }
        });
        this.gb.lK.gb(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.cHk.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (cHk.this.gb == null || cHk.this.gb.pFY == null || !cHk.this.gb.pFY.TTY()) {
                    return;
                }
                pfy.e_();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                if (!cHk.this.gb.pFY.uSv()) {
                    cHk.this.gb.MW.gb(true);
                    cHk.this.gb.MW.jK();
                }
                cHk.this.gb.lK.jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.cHk.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        pfy2.gb(false, false, false, 90);
                    }
                });
                cHk.this.gb.Xia.Db();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                CJb cJb;
                if (ixo.ZMn(cHk.this.gb.pFY)) {
                    return;
                }
                if (!cHk.this.gb.pFY.uSv()) {
                    if (cHk.this.gb.lK.id()) {
                        pfy2.gb(true);
                        cHk.this.gb.bwT.gq(false);
                    } else {
                        cHk.this.gb.bwT.gq(true);
                    }
                    cHk.this.gb.Xia.gb(8);
                    cHk.this.gb.MW.gb(true);
                    cHk.this.gb.MW.jK();
                    if (cHk.this.gb.lK.id()) {
                        cHk.this.gb.lK.pFY().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        pfy2.gb(cHk.this.gb.Xia.cHk());
                    } else if (cHk.this.gb.pFY.hZZ() != null && pfy2.gb()) {
                        cHk.this.gb.cP = true;
                    }
                }
                pfy2.lK();
                if (CJb.ax(cHk.this.gb.pFY) && (cJb = cHk.this.gb.Xia.kf) != null) {
                    cJb.ax();
                }
                cHk.this.gb.Xia.Db();
            }
        });
        gb gbVar3 = this.gb;
        Activity activity = gbVar3.Lb;
        bwT bwt = gbVar3.pFY;
        String str = gbVar3.jK;
        com.bytedance.sdk.openadsdk.core.id.id idVar = new com.bytedance.sdk.openadsdk.core.id.id(activity, bwt, str, iwK.gb(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.cHk.3
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
            public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                super.gb(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        idVar.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.cHk.4
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view, int i) {
                pfy.e_();
            }
        });
        HashMap map = new HashMap();
        if (ixo.ZMn(this.gb.pFY)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        gb gbVar4 = this.gb;
        if (gbVar4.KiD && (ofk = gbVar4.yF) != null) {
            int i = ofk.Rct + 1;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        idVar.gb(map);
        gb gbVar5 = this.gb;
        Activity activity2 = gbVar5.Lb;
        bwT bwt2 = gbVar5.pFY;
        String str2 = gbVar5.jK;
        com.bytedance.sdk.openadsdk.core.id.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.id.Ofk(activity2, bwt2, str2, iwK.gb(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.cHk.5
            @Override // com.bytedance.sdk.openadsdk.core.pFY.gb, com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
            public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                HashMap map2 = new HashMap();
                map2.put("duration", Long.valueOf(cHk.this.gb.bwT.Rct()));
                if (cHk.this.gb.yF != null) {
                    cHk.this.gb.yF.gb(map2, f, f2);
                }
                gb(map2);
                super.gb(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        ofk2.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.cHk.6
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view, int i2) {
                pfy.e_();
            }
        });
        HashMap map2 = new HashMap();
        if (ixo.ZMn(this.gb.pFY)) {
            map2.put("click_scence", 3);
        } else {
            map2.put("click_scence", 1);
        }
        ofk2.gb(map2);
        this.gb.lK.gb(idVar, ofk2);
        FrameLayout.LayoutParams layoutParams = (this.gb.pFY.uSv() || com.bytedance.sdk.openadsdk.core.Is.gq.gb(this.gb.pFY.KiD()) || CJb.ax(this.gb.pFY)) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.gb.Xia.cHk().addView(this.gb.lK.gb(), layoutParams);
        if (!this.gb.lK.id()) {
            pfy2.gb(false);
        }
        this.gb.lK.Db();
    }

    public cHk(gb gbVar) {
        this.gb = gbVar;
    }
}
