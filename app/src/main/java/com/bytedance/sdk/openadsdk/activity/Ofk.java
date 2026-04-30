package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.pFY;
import com.bytedance.sdk.openadsdk.component.reward.Is;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.bwT;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.safedk.android.analytics.events.a;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class Ofk {
    protected IListenerManager BPf;
    public boolean Db;
    public int Is;
    protected final pFY LQ;
    public int Rct;
    public String YM;
    public boolean fw;
    private boolean gb;
    protected final bwT id;
    public String kf;
    private boolean pFY;
    public boolean pn;
    public boolean ZMn = false;
    protected com.bytedance.sdk.openadsdk.Rct.cHk CJb = new com.bytedance.sdk.openadsdk.Rct.cHk() { // from class: com.bytedance.sdk.openadsdk.activity.Ofk.1
        @Override // com.bytedance.sdk.openadsdk.Rct.cHk
        public void gb() {
            Ofk.this.BPf();
        }
    };

    public void BPf() {
    }

    public void CJb() {
    }

    public void Db() {
    }

    public abstract void OR();

    public void Rct() {
    }

    public void UF() {
    }

    public abstract String Wm();

    public abstract boolean a_();

    public void ax() {
    }

    public abstract void ax(boolean z);

    public abstract String b_();

    public abstract boolean bwT();

    public abstract void c_();

    public abstract boolean d_();

    public void eo() {
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.view.id gb();

    public void gb(Activity activity) {
    }

    public abstract void gb(Activity activity, pFY.jK jKVar);

    public abstract void gb(String str);

    public void gq() {
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.gb.gb lK();

    public void oD() {
    }

    public final void pFY(Activity activity, pFY.jK jKVar) {
        if (this.gb) {
            return;
        }
        this.gb = true;
        gb(activity, jKVar);
    }

    public boolean rpe() {
        return false;
    }

    public void we() {
        gq(0);
    }

    private void ax(final String str) {
        UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.Ofk.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Ofk.this.ax(1).executeFullVideoCallback(Ofk.this.Wm(), str);
                } catch (Throwable th) {
                    CJb.ax("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void Bn() {
        CJb.gb("Scene", "tryPreloadVideo scene = " + this + ",index =" + this.Is);
        com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(CacheDirFactory.getICacheDir(this.id.Wa()).gb(), this.id);
        pfyGb.gb("material_meta", this.id);
        pfyGb.gb("ad_slot", this.id.MIe());
        com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, new com.bykv.vk.openvk.gb.gb.gb.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.Ofk.5
            @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i, String str) {
            }
        });
    }

    public boolean ChH() {
        return this.pFY;
    }

    public void Dy() {
        if (this.id != null) {
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("videoForceBreak", this.id);
        }
        this.LQ.gq();
    }

    public Activity Lb() {
        return this.LQ.jK();
    }

    public boolean Xia() {
        pFY pfy = this.LQ;
        return pfy != null && pfy.gb(this, this.Is);
    }

    public void gb(Activity activity, Bundle bundle) {
    }

    public void gq(final int i) {
        if (!this.LQ.id().getBoolean("reward_verify", false) && !this.LQ.Db() && !this.LQ.id().getBoolean("user_has_give_up_reward", false)) {
            this.LQ.id().putBoolean("reward_verify", true);
            if (lK() != null) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVarLK = lK();
                if (ZMn.gq().kf(String.valueOf(gbVarLK.cHk))) {
                    gb(true, gbVarLK.pFY.Ah(), gbVarLK.pFY.sNp(), 0, "", i);
                } else {
                    ZMn.ax().gb(td(), new ED.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.Ofk.4
                        @Override // com.bytedance.sdk.openadsdk.core.ED.pFY
                        public void gb(int i2, String str) {
                            Ofk.this.gb(false, 0, "", i2, str, i);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.ED.pFY
                        public void gb(bwT.pFY pfy) {
                            Ofk.this.gb(pfy.pFY, pfy.ax.gb(), pfy.ax.pFY(), 0, "", i);
                        }
                    });
                }
            }
        }
    }

    public pFY iwK() {
        return this.LQ;
    }

    public void jK(boolean z) {
        this.pFY = z;
    }

    public void jnv() {
        if (this.LQ.kf()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            pFY("onAdShow");
        } else {
            this.LQ.Rct();
        }
        this.LQ.YM();
    }

    public JSONObject td() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("media_extra", this.YM);
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put("user_id", this.kf);
            jSONObject.put("trans_id", lw.gb().replace("-", ""));
            if (lK() != null) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVarLK = lK();
                jSONObject.put("duration", (int) gbVarLK.bwT.lK());
                jSONObject.put("reward_name", gbVarLK.pFY.sNp());
                jSONObject.put("reward_amount", gbVarLK.pFY.Ah());
                jSONObject.put(a.d, fw.ax(gbVarLK.HzY));
                JSONObject jSONObjectSSB = gbVarLK.pFY.SSB();
                jSONObjectSSB.put("gaid", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
                jSONObject.put("extra", jSONObjectSSB);
                jSONObject.put("video_duration", gbVarLK.pFY.hZZ().cHk());
                String strGq = "unKnow";
                int iSJ = gbVarLK.pFY.SJ();
                if (iSJ == 2) {
                    strGq = iwK.pFY();
                } else if (iSJ == 1) {
                    strGq = iwK.gq();
                }
                jSONObject.put("user_agent", strGq);
            }
            return jSONObject;
        } catch (Throwable th) {
            CJb.gb("Scene", "", th);
            return null;
        }
    }

    public Ofk(pFY pfy, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, int i2, boolean z) {
        this.fw = false;
        this.LQ = pfy;
        this.id = bwt;
        this.Is = i;
        this.Rct = i2;
        this.fw = z;
    }

    public void HzY() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            pFY("onAdClose");
        } else {
            this.LQ.Is();
        }
    }

    public final void QLD() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            pFY("onAdVideoBarClick");
        } else {
            this.LQ.LQ();
        }
    }

    public final IListenerManager ax(int i) {
        if (this.BPf == null) {
            this.BPf = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb().gb(i));
        }
        return this.BPf;
    }

    public void gb(Ofk ofk, Ofk ofk2, pFY.jK jKVar) {
    }

    public void gb(Map<String, Object> map, float f, float f2) {
    }

    public void pFY(String str) {
        if (a_()) {
            gb(str, false, 0, "", 0, "");
        } else {
            ax(str);
        }
    }

    public void gb(boolean z, boolean z2, boolean z3, int i) {
        this.LQ.gb(this, z, z2, z3, i);
    }

    private void gb(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.Ofk.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Ofk.this.ax(0).executeRewardVideoCallback(Ofk.this.Wm(), str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    CJb.ax("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public final void gb(boolean z, int i, String str, int i2, String str2, int i3) {
        if (this.LQ.Db()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onRewardVerify", z, i, str, i2, str2);
        } else {
            this.LQ.gb(this, z, i, str, i2, str2);
        }
        Is.gb(this.id, z, i3);
    }
}
