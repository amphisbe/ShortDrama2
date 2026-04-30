package com.bytedance.sdk.openadsdk.core.Is.jK.gb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.gq.cHk;
import com.bytedance.adsdk.ugeno.pFY.ax;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb extends com.bytedance.adsdk.ugeno.gq.pFY.gb {
    @Override // com.bytedance.adsdk.ugeno.gq.pFY.gb
    public void pFY() {
    }

    @Override // com.bytedance.adsdk.ugeno.gq.pFY.gb
    public void gb() {
        ax axVar;
        ax axVarPFY;
        Map<String, String> map = this.cHk;
        if (map == null || map.isEmpty()) {
            return;
        }
        String str = this.cHk.get("id");
        if (TextUtils.isEmpty(str) || (axVarPFY = (axVar = this.ax).pFY(axVar)) == null) {
            return;
        }
        ax axVarGq = axVarPFY.gq(str);
        if (axVarGq instanceof com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb) {
            com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb gbVar = (com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb) axVarGq;
            gbVar.gq();
            gbVar.gb(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.Is.jK.gb.gb.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    gb.this.ax();
                }
            });
        }
    }

    public gb(ax axVar, String str, cHk.gb gbVar) {
        super(axVar, str, gbVar);
    }
}
