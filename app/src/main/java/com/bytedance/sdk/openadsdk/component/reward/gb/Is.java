package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.R;
import android.app.Activity;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.component.reward.gb.gq;
import com.bytedance.sdk.openadsdk.core.model.Rct;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.pFY.gb;
import com.bytedance.sdk.openadsdk.utils.Lb;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Is {
    private final com.bytedance.sdk.openadsdk.core.pFY.jK ax;
    private final gb gb;
    private final com.bytedance.sdk.openadsdk.core.pFY.pFY pFY;

    public com.bytedance.sdk.openadsdk.core.pFY.jK ax() {
        this.ax.gb(this.gb.Lb.findViewById(R.id.content));
        this.ax.pFY(this.gb.iwK.findViewById(520093713));
        if (this.gb.Wm.ax() != null) {
            this.ax.gb(this.gb.Wm.ax());
        }
        this.gb.lw.gb(this.ax);
        this.ax.gb(new gb.InterfaceC0274gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Is.3
            @Override // com.bytedance.sdk.openadsdk.core.pFY.gb.InterfaceC0274gb
            public long getVideoProgress() {
                return Is.this.gb.bwT.Rct();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.Rct rct = this.gb.Xia;
        com.bytedance.sdk.openadsdk.core.pFY.jK jKVar = this.ax;
        rct.gb(jKVar, jKVar, this.pFY);
        this.gb.UF.gb(this.ax);
        return this.ax;
    }

    public void pFY() {
        boolean z;
        com.bytedance.sdk.openadsdk.component.reward.view.LQ lq;
        if (this.gb.Db.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.gb.yF;
        if (ofk != null && ofk.iwK().eo()) {
            gb gbVar = this.gb;
            if (!gbVar.Bn && !gbVar.yF.ChH()) {
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.gb.pFY.jK() || (lq = this.gb.lK) == null) {
                z = false;
            } else {
                jSONObject.put("dynamic_show_type", lq.LQ());
                this.gb.lK.gb(jSONObject);
                z = true;
            }
            bwT bwt = this.gb.pFY;
            gb(jSONObject);
            View viewFindViewById = this.gb.Lb.findViewById(R.id.content);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", viewFindViewById.getWidth());
                jSONObject2.put("height", viewFindViewById.getHeight());
                jSONObject2.put("alpha", viewFindViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            if (this.gb.Db.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.gb.jK, jSONObject);
                this.gb.Dy.id();
                jK.gb gbVar2 = new jK.gb(z ? this.gb.lK.LQ() : -1);
                gb(gbVar2);
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.gb.Lb.findViewById(R.id.content), bwt, gbVar2);
                com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(bwt);
            }
        } catch (JSONException e) {
            CJb.gb("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e);
        }
    }

    private boolean Ofk() {
        bwT bwt = this.gb.pFY;
        return bwt != null && bwt.xz() == 1;
    }

    private JSONObject id() {
        try {
            long jED = this.gb.bwT.ED();
            int iBwT = this.gb.bwT.bwT();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", jED);
                jSONObject.put("percent", iBwT);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public void Czi() {
        JSONObject jSONObject = new JSONObject();
        gb(jSONObject);
        gb gbVar = this.gb;
        com.bytedance.sdk.openadsdk.gq.ax.jK(gbVar.pFY, gbVar.jK, jSONObject);
    }

    public void cHk() {
        JSONObject jSONObject = new JSONObject();
        if (ixo.ZMn(this.gb.pFY)) {
            this.gb.lw.gb(jSONObject);
        }
        try {
            if (this.gb.LQ.get()) {
                jSONObject.put("endcard_content", this.gb.MW.ax() ? 1 : this.gb.nU.gq() ? 3 : this.gb.MW.gq() ? 2 : 0);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        gb gbVar = this.gb;
        com.bytedance.sdk.openadsdk.gq.ax.pFY(gbVar.pFY, gbVar.jK, "click_close", jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.pFY.pFY gq() {
        return this.pFY;
    }

    public com.bytedance.sdk.openadsdk.core.pFY.jK jK() {
        return this.ax;
    }

    public Is(gb gbVar) {
        int i;
        this.gb = gbVar;
        this.ax = gb(gbVar, gbVar.pFY);
        Activity activity = gbVar.Lb;
        bwT bwt = gbVar.pFY;
        String str = gbVar.jK;
        if (gbVar.gq) {
            i = 7;
        } else {
            i = 5;
        }
        this.pFY = new com.bytedance.sdk.openadsdk.core.pFY.pFY(activity, bwt, str, i) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Is.1
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
            public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                try {
                    Is.this.gb(view, f, f2, f3, f4, sparseArray, this.OR, this.rpe, this.ixo);
                } catch (Exception e) {
                    CJb.ax("TTAD.RFReportManager", "onClickReport error :" + e.getMessage());
                }
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(Is.this.gb.pFY, 9);
                Is.this.gb.bwT.Dy();
            }
        };
    }

    public void gb() {
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        if (this.gb.Db.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.gb.yF;
        if (ofk != null && ofk.iwK().eo()) {
            gb gbVar = this.gb;
            if (!gbVar.Bn && !gbVar.yF.ChH()) {
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        bwT bwt = this.gb.pFY;
        gb(jSONObject);
        if (this.gb.Db.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.gb.jK, jSONObject);
            this.gb.Dy.id();
            jK.gb gbVar2 = new jK.gb(-1);
            gb(gbVar2);
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.gb.Lb.findViewById(R.id.content), bwt, gbVar2);
            com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(bwt);
            com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = bwt.BuU();
            if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
                return;
            }
            gqVarGb.gb(0L);
        }
    }

    public void ax(boolean z) {
        gb gbVar = this.gb;
        if (gbVar != null && z && gbVar.pFY.zDC() && !this.gb.pFY.ED()) {
            this.gb.pFY.cHk(true);
            gb gbVar2 = this.gb;
            bwT bwt = gbVar2.pFY;
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, gbVar2.jK, bwt.IrV());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        gb gbVar = this.gb;
        if (!gbVar.KiD || (ofk = gbVar.yF) == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.gq.ax.gb(ofk.Rct + 1, jSONObject);
        } catch (Throwable unused) {
        }
    }

    public void pFY(boolean z) {
        gb gbVar = this.gb;
        if (gbVar == null) {
            return;
        }
        if (!z && gbVar.Db.get() && this.gb.sF > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.gb.sF);
            gb gbVar2 = this.gb;
            com.bytedance.sdk.openadsdk.gq.ax.gb(strValueOf, gbVar2.pFY, gbVar2.jK, gbVar2.bwT.jK());
            this.gb.sF = 0L;
        } else {
            this.gb.sF = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.gb.pFY, z ? 4 : 8);
        com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(this.gb.pFY, z ? 4 : 8);
    }

    public void gb(final Map<String, Object> map) {
        if (this.gb.Db.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.gb.yF;
        if (ofk != null && ofk.iwK().eo()) {
            gb gbVar = this.gb;
            if (!gbVar.Bn && !gbVar.yF.ChH()) {
                return;
            }
        }
        this.gb.Db.set(true);
        final View viewFindViewById = this.gb.Lb.findViewById(R.id.content);
        if (viewFindViewById == null) {
            viewFindViewById = this.gb.Lb.getWindow().getDecorView();
        }
        viewFindViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Is.2
            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                bwT bwt = Is.this.gb.pFY;
                JSONObject jSONObject = null;
                try {
                    jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("width", viewFindViewById.getWidth());
                    jSONObject2.put("height", viewFindViewById.getHeight());
                    jSONObject2.put("alpha", viewFindViewById.getAlpha());
                    jSONObject.put("root_view", jSONObject2.toString());
                    Is.this.gb(jSONObject);
                } catch (Throwable th) {
                    CJb.gb("TTAD.RFReportManager", "run: ", th);
                }
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, Is.this.gb.jK, jSONObject);
                Is.this.gb.Dy.id();
                jK.gb gbVar2 = new jK.gb(Is.this.gb.lK != null && (map2 = map) != null && map2.containsKey("dynamic_show_type") ? Is.this.gb.lK.LQ() : -1);
                Is.this.gb(gbVar2);
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(Is.this.gb.Lb.findViewById(R.id.content), bwt, gbVar2);
                com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(bwt);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(jK.gb gbVar) {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        gb gbVar2 = this.gb;
        if (!gbVar2.KiD || (ofk = gbVar2.yF) == null) {
            return;
        }
        gbVar.pFY = ofk.Rct;
    }

    private void pFY(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, int i, int i2, int i3) {
        if (!Ofk() || this.gb.pFY == null || view == null) {
            return;
        }
        int id = view.getId();
        if (id == com.bytedance.sdk.openadsdk.utils.YM.jK || id == com.bytedance.sdk.openadsdk.utils.YM.gq || id == com.bytedance.sdk.openadsdk.utils.YM.ax || id == com.bytedance.sdk.openadsdk.utils.YM.pFY || id == com.bytedance.sdk.openadsdk.utils.YM.Rct || id == com.bytedance.sdk.openadsdk.utils.YM.ib || id == com.bytedance.sdk.openadsdk.utils.YM.ZMn || id == 520093705 || id == com.bytedance.sdk.openadsdk.utils.YM.Is || id == 520093707 || id == com.bytedance.sdk.openadsdk.utils.YM.Czi) {
            int iLQ = Lb.LQ(com.bytedance.sdk.openadsdk.core.ZMn.gb());
            com.bytedance.sdk.openadsdk.core.model.Rct rctGb = new Rct.gb().cHk(f).jK(f2).gq(f3).ax(f4).pFY(System.currentTimeMillis()).gb(0L).pFY(Lb.gb(this.gb.Xia.Is())).gb(Lb.gb((View) null)).ax(Lb.ax(this.gb.Xia.Is())).gq(Lb.ax((View) null)).gq(i2).jK(i3).cHk(i).gb(sparseArray).pFY(com.bytedance.sdk.openadsdk.core.id.pFY().gb() ? 1 : 2).ax(iLQ).gb(Lb.Ofk(com.bytedance.sdk.openadsdk.core.ZMn.gb())).pFY(Lb.id(com.bytedance.sdk.openadsdk.core.ZMn.gb())).gb();
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(this.gb.bwT.Rct()));
            gb gbVar = this.gb;
            com.bytedance.sdk.openadsdk.gq.ax.gb("click_other", gbVar.pFY, rctGb, gbVar.jK, true, (Map<String, Object>) map, -1);
        }
    }

    public void gb(boolean z) {
        bwT bwt = this.gb.pFY;
        if (bwt == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.kf.gb.gq gqVarJK = com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb(z ? 7 : 8).ax(String.valueOf(bwt.ItR())).jK(this.gb.pFY.fx());
        gqVarJK.pFY(this.gb.MW.bwT()).cHk(this.gb.MW.Wm());
        gqVarJK.Czi(this.gb.pFY.Ii()).gq(this.gb.pFY.yP());
        com.bytedance.sdk.openadsdk.kf.ax.gb().pFY(gqVarJK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, int i, int i2, int i3) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.YM.jK) {
            gb("click_play_star_level", (JSONObject) null);
        } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.YM.gq && view.getId() != com.bytedance.sdk.openadsdk.utils.YM.Czi) {
            if (view.getId() == com.bytedance.sdk.openadsdk.utils.YM.ax) {
                gb("click_play_source", (JSONObject) null);
            } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.YM.pFY) {
                gb("click_play_logo", (JSONObject) null);
            } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.YM.Rct && view.getId() != com.bytedance.sdk.openadsdk.utils.YM.ib && view.getId() != com.bytedance.sdk.openadsdk.utils.YM.ZMn) {
                if (view.getId() == 520093705) {
                    gb("click_start_play", id());
                } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.YM.Is) {
                    gb("click_video", id());
                } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.YM.Ofk) {
                    gb("fallback_endcard_click", id());
                }
            } else {
                gb("click_start_play_bar", id());
            }
        } else {
            gb("click_play_star_nums", (JSONObject) null);
        }
        pFY(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, JSONObject jSONObject) {
        gb gbVar = this.gb;
        bwT bwt = gbVar.pFY;
        String str2 = gbVar.jK;
        if (!gbVar.gq) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.pFY.jK gb(final gb gbVar, final bwT bwt) {
        return new com.bytedance.sdk.openadsdk.core.pFY.jK(gbVar.Lb, bwt, gbVar.jK, gbVar.gq ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Is.4
            @Override // com.bytedance.sdk.openadsdk.core.pFY.jK
            public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, int i, int i2, int i3, boolean z) {
                if (bwt.QU() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        gb((String) tag);
                    }
                }
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(gbVar.bwT.Rct()));
                if (gbVar.LQ.get()) {
                    map.put("click_scence", 2);
                } else if (ixo.ZMn(bwt)) {
                    map.put("click_scence", 3);
                } else {
                    map.put("click_scence", 1);
                }
                com.bytedance.sdk.openadsdk.activity.Ofk ofk = gbVar.yF;
                if (ofk != null) {
                    ofk.gb(map, f, f2);
                }
                gb(map);
                gbVar.Dy.e_();
                if (view.getId() == com.bytedance.sdk.openadsdk.utils.YM.vc && ixo.ZMn(bwt)) {
                    JSONObject jSONObject = new JSONObject();
                    if (bwt.hZZ() != null) {
                        try {
                            jSONObject.put("playable_url", bwt.hZZ().Rct());
                        } catch (JSONException e) {
                            CJb.gb("TTAD.RFReportManager", "onRewardBarClick json error", e);
                        }
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, gbVar.jK, "click_playable_download_button_loading", jSONObject);
                }
                gbVar.Wm.gb(view, f, f2, f3, f4, sparseArray, i, i2, i3, new gq.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Is.4.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.gq.gb
                    public void gb(String str, JSONObject jSONObject2) {
                        Is.this.gb(str, jSONObject2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.gq.gb
                    public void gb(View view2, float f5, float f6, float f7, float f8, SparseArray<ax.gb> sparseArray2, int i4, int i5, int i6) {
                        Is.this.gb(view2, f5, f6, f7, f8, sparseArray2, i4, i5, i6);
                    }
                });
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(bwt, 9);
                gbVar.bwT.Dy();
            }
        };
    }
}
