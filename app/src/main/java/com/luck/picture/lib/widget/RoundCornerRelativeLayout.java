package com.luck.picture.lib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.luck.picture.lib.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class RoundCornerRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RectF f8020IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final boolean f8021L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean f8022LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Path f8023ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final float f8024;

    public RoundCornerRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8023ill.reset();
        RectF rectF = this.f8020IIiI;
        rectF.right = i;
        rectF.bottom = i2;
        boolean z = this.f8021L11;
        if (!z && !this.f8022LlIl) {
            Path path = this.f8023ill;
            float f = this.f8024;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
            return;
        }
        if (z) {
            float f2 = this.f8024;
            this.f8023ill.addRoundRect(rectF, new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, f2, f2, f2}, Path.Direction.CW);
        }
        if (this.f8022LlIl) {
            float f3 = this.f8024;
            this.f8023ill.addRoundRect(this.f8020IIiI, new float[]{f3, f3, f3, f3, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        }
    }

    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8020IIiI = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PictureRoundCornerRelativeLayout, i, 0);
        this.f8024 = typedArrayObtainStyledAttributes.getDimension(R$styleable.PictureRoundCornerRelativeLayout_psCorners, 0.0f);
        this.f8021L11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PictureRoundCornerRelativeLayout_psTopNormal, false);
        this.f8022LlIl = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PictureRoundCornerRelativeLayout_psBottomNormal, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f8023ill = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.f8023ill);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
