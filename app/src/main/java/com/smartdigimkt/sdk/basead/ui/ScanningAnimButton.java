package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.smartdigimkt.m5.b;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ScanningAnimButton extends Button {
    private b e0;
    private volatile boolean f0;
    private int g0;

    public ScanningAnimButton(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        setGravity(17);
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        b bVar = this.e0;
        if (bVar != null) {
            bVar.pause();
        }
    }

    private void b() {
        b bVar = this.e0;
        if (bVar != null) {
            bVar.resume();
        }
    }

    public void startAnimation(int i) {
        this.g0 = i;
        if (this.f0) {
            return;
        }
        this.f0 = true;
        b bVar = this.e0;
        if (bVar != null) {
            bVar.stop();
        }
        b bVarA = com.smartdigimkt.m5.a.a(i, this);
        this.e0 = bVarA;
        bVarA.start();
    }

    public void stopAnimation() {
        b bVar = this.e0;
        if (bVar != null) {
            bVar.stop();
        }
        this.f0 = false;
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g0 = 0;
        a(context);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.g0;
        if (i != 0) {
            startAnimation(i);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b bVar = this.e0;
        if (bVar != null) {
            bVar.a(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b bVar = this.e0;
        if (bVar != null) {
            bVar.a(getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b bVar = this.e0;
        if (bVar != null) {
            bVar.a(i, i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            b();
        } else {
            a();
        }
    }
}
