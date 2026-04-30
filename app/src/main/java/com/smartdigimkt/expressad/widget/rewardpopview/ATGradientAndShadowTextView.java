package com.smartdigimkt.expressad.widget.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ATGradientAndShadowTextView extends TextView {
    private int e0;
    private int f0;
    private int g0;
    private int h0;
    private LinearGradient i0;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    public static class a {
        public int a;
        public int b;
        public int c;
        public int d = 40;
        public float e = 3.0f;
        public float f = 1.5f;
        public float g = 1.8f;
    }

    public ATGradientAndShadowTextView(Context context) {
        super(context);
        this.e0 = -1043;
        this.f0 = -17041;
        this.g0 = -1280767;
        this.h0 = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        a();
    }

    private void a() {
        setTextSize(this.h0);
        setTypeface(Typeface.defaultFromStyle(3));
        this.i0 = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.e0, this.f0, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.g0);
        super.onDraw(canvas);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.i0);
        super.onDraw(canvas);
    }

    public ATGradientAndShadowTextView(Context context, a aVar) {
        super(context);
        this.e0 = -1043;
        this.f0 = -17041;
        this.g0 = -1280767;
        this.h0 = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (aVar != null) {
            this.e0 = aVar.a;
            this.f0 = aVar.b;
            this.g0 = aVar.c;
            this.h0 = aVar.d;
            this.mShadowRadius = aVar.e;
            this.mShadowDx = aVar.f;
            this.mShadowDy = aVar.g;
        }
        a();
    }

    public ATGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e0 = -1043;
        this.f0 = -17041;
        this.g0 = -1280767;
        this.h0 = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public ATGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e0 = -1043;
        this.f0 = -17041;
        this.g0 = -1280767;
        this.h0 = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    @RequiresApi(api = 21)
    public ATGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.e0 = -1043;
        this.f0 = -17041;
        this.g0 = -1280767;
        this.h0 = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }
}
