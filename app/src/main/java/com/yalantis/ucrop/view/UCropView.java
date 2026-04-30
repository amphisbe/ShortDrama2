package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.R$id;
import com.yalantis.ucrop.R$layout;
import com.yalantis.ucrop.R$styleable;
import iLLlI.I1I;
import iLLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class UCropView extends FrameLayout {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public GestureCropImageView f14423ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final OverlayView f14424;

    public class IL1Iii implements I1I {
        public IL1Iii() {
        }

        @Override // iLLlI.I1I
        public void IL1Iii(float f) {
            UCropView.this.f14424.setTargetAspectRatio(f);
        }
    }

    public class ILil implements IL {
        public ILil() {
        }

        @Override // iLLlI.IL
        public void IL1Iii(float f, float f2) {
            UCropView.this.f14423ill.m9273IiL(f, f2);
        }

        @Override // iLLlI.IL
        public void ILil(RectF rectF) {
            UCropView.this.f14423ill.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R$layout.ucrop_view, (ViewGroup) this, true);
        this.f14423ill = (GestureCropImageView) findViewById(R$id.image_view_crop);
        OverlayView overlayView = (OverlayView) findViewById(R$id.view_overlay);
        this.f14424 = overlayView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_UCropView);
        overlayView.m9271il(typedArrayObtainStyledAttributes);
        this.f14423ill.I11L(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        I1I();
    }

    public final void I1I() {
        this.f14423ill.setCropBoundsChangeListener(new IL1Iii());
        this.f14424.setOverlayViewChangeListener(new ILil());
    }

    public GestureCropImageView getCropImageView() {
        return this.f14423ill;
    }

    public OverlayView getOverlayView() {
        return this.f14424;
    }
}
