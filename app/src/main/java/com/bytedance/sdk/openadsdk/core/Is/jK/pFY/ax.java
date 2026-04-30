package com.bytedance.sdk.openadsdk.core.Is.jK.pFY;

import android.content.Context;
import com.bytedance.adsdk.ugeno.gq.Is;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax extends com.bytedance.adsdk.ugeno.gq.gq.ax {
    private boolean Is;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        Map<String, String> map = this.jK;
        if (map == null || map.isEmpty()) {
            return false;
        }
        long jLongValue = ((Long) objArr[0]).longValue() / 1000;
        long jLongValue2 = ((Long) objArr[1]).longValue() / 1000;
        if (jLongValue <= 0) {
            this.Is = false;
        }
        if (this.jK.containsKey("percent")) {
            float fGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("percent"), -1.0f);
            if (fGb >= 0.0f && jLongValue >= (fGb / 100.0f) * jLongValue2 && !this.Is) {
                this.Is = true;
                Is is = this.gb;
                if (is != null) {
                    is.gb(this.pFY, this.cHk, this.ax.pFY());
                }
            }
        } else if (jLongValue >= com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("interval"), -1) && !this.Is) {
            this.Is = true;
            Is is2 = this.gb;
            if (is2 != null) {
                is2.gb(this.pFY, this.cHk, this.ax.pFY());
            }
        }
        return true;
    }

    public ax(Context context) {
        super(context);
    }
}
