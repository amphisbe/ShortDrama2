package com.bytedance.sdk.openadsdk.core.Is.jK.pFY;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends com.bytedance.adsdk.ugeno.gq.gq.ax {
    private String Is;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        com.bytedance.adsdk.ugeno.pFY.ax axVar;
        com.bytedance.adsdk.ugeno.pFY.ax axVarPFY;
        Map<String, String> map = this.jK;
        if (map != null && map.size() > 0) {
            String str = this.jK.get("id");
            this.Is = this.jK.get("state");
            if (TextUtils.isEmpty(str) || (axVarPFY = (axVar = this.pFY).pFY(axVar)) == null) {
                return false;
            }
            com.bytedance.adsdk.ugeno.pFY.ax axVarGq = axVarPFY.gq(str);
            if (axVarGq instanceof com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb) {
                ((com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb) axVarGq).gb(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.Is.jK.pFY.gb.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (TextUtils.equals(gb.this.Is, "complete") && ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).gb != null) {
                            ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).gb.gb(((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).pFY, ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).cHk, ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).ax.pFY());
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        if (TextUtils.equals(gb.this.Is, "start") && ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).gb != null) {
                            ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).gb.gb(((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).pFY, ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).cHk, ((com.bytedance.adsdk.ugeno.gq.gq.ax) gb.this).ax.pFY());
                        }
                    }
                });
            }
        }
        return false;
    }

    public gb(Context context) {
        super(context);
    }
}
