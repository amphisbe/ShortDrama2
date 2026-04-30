package com.bytedance.adsdk.ugeno.gb.pFY;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.gb.jK;
import java.util.TreeMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax extends gb {
    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public TypeEvaluator cHk() {
        return this.gq == jK.BACKGROUND_COLOR ? new ArgbEvaluator() : new IntEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public void gb(float f, String str) {
        this.jK.add(this.gq == jK.BACKGROUND_COLOR ? Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.Czi.gb.gb(str)) : Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.Czi.ax.gb(str, 0)));
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public void pFY() {
        if (this.gq == jK.BACKGROUND_COLOR) {
            this.jK.add(Keyframe.ofInt(0.0f, this.Czi.Lb()));
        }
    }

    public ax(Context context, com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, TreeMap<Float, String> treeMap) {
        super(context, axVar, str, treeMap);
    }
}
