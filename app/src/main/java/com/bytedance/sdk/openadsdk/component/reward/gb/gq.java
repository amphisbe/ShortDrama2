package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq {
    private final String ax;
    com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk gb;
    private boolean gq;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb jK;
    private final bwT pFY;

    public interface gb {
        void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, int i, int i2, int i3);

        void gb(String str, JSONObject jSONObject);
    }

    public void gb() {
        if (this.gq) {
            return;
        }
        this.gq = true;
        gq();
    }

    public com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk ax() {
        return this.gb;
    }

    public void pFY() {
        com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk chk = this.gb;
        if (chk != null) {
            chk.ax(this.pFY);
        }
    }

    public gq(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.jK = gbVar;
        this.pFY = gbVar.pFY;
        this.ax = gbVar.jK;
    }

    private void gq() {
        if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax() && this.pFY.Kq() == 4) {
            this.gb = com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this.jK.HzY, this.ax);
        }
        if (this.gb == null) {
            this.gb = com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this.jK.Lb, this.ax);
        }
    }

    public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, int i, int i2, int i3, gb gbVar) {
        if (this.gb != null) {
            int id = view.getId();
            if (id == com.bytedance.sdk.openadsdk.utils.YM.jK) {
                gbVar.gb("click_play_star_level", null);
                return;
            }
            if (id == com.bytedance.sdk.openadsdk.utils.YM.gq) {
                gbVar.gb("click_play_star_nums", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.YM.ax) {
                gbVar.gb("click_play_source", null);
                return;
            } else {
                if (id == com.bytedance.sdk.openadsdk.utils.YM.pFY) {
                    gbVar.gb("click_play_logo", null);
                    return;
                }
                return;
            }
        }
        gbVar.gb(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }
}
