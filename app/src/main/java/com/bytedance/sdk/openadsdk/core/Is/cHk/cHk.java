package com.bytedance.sdk.openadsdk.core.Is.cHk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.ts.TsExtractor;
import com.bytedance.adsdk.ugeno.core.Is;
import com.bytedance.adsdk.ugeno.core.Rct;
import com.bytedance.adsdk.ugeno.core.YM;
import com.bytedance.adsdk.ugeno.core.kf;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.oD;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk extends ax {
    private boolean OR;
    private com.bytedance.sdk.openadsdk.core.widget.jK ixo;
    private com.bytedance.adsdk.ugeno.pFY.ax lK;
    private com.bytedance.adsdk.ugeno.pFY.ax rpe;

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public JSONObject gb() {
        JSONObject jSONObjectAx = this.cHk.ax();
        if (jSONObjectAx != null) {
            return jSONObjectAx.optJSONObject("xTemplate");
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public com.bytedance.adsdk.ugeno.pFY.ax id() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public JSONObject pFY() {
        return this.cHk.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax, com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setSoundMute(boolean z) {
    }

    private void Db() {
        Is is = new Is();
        HashMap map = new HashMap();
        map.put("image_info", this.cHk.Is());
        map.put("cache_dir", this.cHk.pn());
        is.gb(map);
        is.gb(this.pFY);
        is.gb(this.gq);
        is.pFY(this.lw);
        this.gb.gb("ad", is);
    }

    private void Rct() {
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.lK;
        if (axVar != null) {
            axVar.ax(8);
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVar2 = this.rpe;
        if (axVar2 != null) {
            axVar2.ax(8);
        }
    }

    private void pFY(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.rpe;
        if (axVar != null && (axVar instanceof com.bytedance.sdk.openadsdk.core.Is.pFY.cHk)) {
            int i2 = 0;
            if (!z && !z2) {
                i2 = 8;
            }
            axVar.ax(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public com.bytedance.adsdk.ugeno.pFY.ax Czi() {
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null) {
            return null;
        }
        return axVar.jK("Playable");
    }

    public void Is() {
        Rct rct = this.gb;
        if (rct != null) {
            rct.gb(this.ax, "show", new Object[0]);
        }
    }

    public void LQ() {
        Rct rct = this.gb;
        if (rct != null) {
            rct.gb(this.ax, "videoFail", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public com.bytedance.adsdk.ugeno.pFY.ax Ofk() {
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = this.ax;
        if (axVar == null) {
            return null;
        }
        return axVar.jK("VideoV3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax, com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.ax == null) {
            return;
        }
        boolean z2 = i == 1;
        gb(charSequence, z2, i2, z);
        pFY(charSequence, z2, i2, z);
    }

    public cHk(Context context, bwT bwt, boolean z, gb gbVar, ViewGroup viewGroup) {
        super(context, bwt, z, gbVar, viewGroup);
        this.OR = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public void gb(com.bytedance.sdk.openadsdk.core.widget.jK jKVar) {
        this.ixo = jKVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public int gq() {
        Db();
        this.gb.gb((kf) this);
        this.gb.gb((YM) this);
        oD oDVarXw = this.jK.xw();
        try {
            if (oDVarXw != null) {
                this.ax = this.gb.gb(this.gq, this.lw, oDVarXw.jK());
            } else {
                this.ax = this.gb.gb(this.gq, this.lw, (JSONObject) null);
            }
            if (this.ax != null) {
                if (TextUtils.equals(this.bwT, "rewarded_video")) {
                    this.lK = this.ax.jK("RVCountdown");
                    this.rpe = this.ax.jK("RVSkipView");
                } else {
                    this.lK = this.ax.jK("FVCountdown");
                    this.rpe = this.ax.jK("FVSkipView");
                }
                Rct();
            }
            this.cHk.MW().pFY();
            this.cHk.MW().ax();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return TsExtractor.TS_STREAM_TYPE_DTS_UHD;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax, com.bytedance.adsdk.ugeno.core.kf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax r14, java.lang.String r15, com.bytedance.adsdk.ugeno.gq.cHk.gb r16) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Is.cHk.cHk.gb(com.bytedance.adsdk.ugeno.pFY.ax, java.lang.String, com.bytedance.adsdk.ugeno.gq.cHk$gb):void");
    }

    private void gb(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2;
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.lK;
        if (axVar != null && (axVar instanceof com.bytedance.sdk.openadsdk.core.Is.pFY.pFY)) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                CJb.ax("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (!z2 && i2 > 0 && !this.OR) {
                this.lK.ax(0);
                if (!z && this.cHk.gb() && com.bytedance.sdk.component.adexpress.gq.cHk.pFY(this.cHk.gq())) {
                    ((com.bytedance.sdk.openadsdk.core.Is.pFY.pFY) this.lK).Is(String.valueOf(i));
                    return;
                } else if (!"open_ad".equals(this.cHk.gq()) && this.cHk.gb()) {
                    this.OR = true;
                    this.lK.ax(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.Is.pFY.pFY) this.lK).Is(String.valueOf(charSequence));
                    return;
                }
            }
            this.lK.ax(8);
        }
    }

    private Context gb(View view) {
        Activity activityGb = view != null ? com.bytedance.sdk.component.utils.pFY.gb(view) : null;
        return activityGb == null ? this.pFY : activityGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.cHk.ax
    public void gb(long j, long j2) {
        super.gb(j, j2);
        Rct rct = this.gb;
        if (rct != null) {
            rct.gb(this.ax, "videoProgress", Long.valueOf(j), Long.valueOf(j2));
        }
    }
}
