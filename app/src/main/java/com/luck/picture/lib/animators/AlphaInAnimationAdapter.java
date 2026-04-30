package com.luck.picture.lib.animators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class AlphaInAnimationAdapter extends BaseAnimationAdapter {

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final float f7910lliiI1;

    public AlphaInAnimationAdapter(RecyclerView.Adapter adapter) {
        this(adapter, 0.0f);
    }

    public AlphaInAnimationAdapter(RecyclerView.Adapter adapter, float f) {
        super(adapter);
        this.f7910lliiI1 = f;
    }

    @Override // com.luck.picture.lib.animators.BaseAnimationAdapter
    public Animator[] ILil(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "alpha", this.f7910lliiI1, 1.0f)};
    }
}
