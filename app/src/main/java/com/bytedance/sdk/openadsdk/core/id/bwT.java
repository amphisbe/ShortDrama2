package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.Rct;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class bwT extends GestureDetector {
    private final gb gb;
    private final com.bytedance.sdk.openadsdk.core.pFY.cHk pFY;

    public static class gb extends GestureDetector.SimpleOnGestureListener {
        boolean gb = false;

        public void gb() {
            this.gb = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.gb = true;
            return super.onSingleTapUp(motionEvent);
        }

        public boolean pFY() {
            return this.gb;
        }
    }

    public bwT(Context context) {
        this(context, new gb());
    }

    public void gb() {
        this.gb.gb();
    }

    public bwT(Context context, gb gbVar) {
        super(context, gbVar);
        this.gb = gbVar;
        this.pFY = new com.bytedance.sdk.openadsdk.core.pFY.cHk();
        setIsLongpressEnabled(false);
    }

    public com.bytedance.sdk.openadsdk.core.model.Rct gb(Context context, View view, View view2) {
        if (this.pFY == null) {
            return new Rct.gb().gb();
        }
        return new Rct.gb().cHk(this.pFY.gb).jK(this.pFY.pFY).gq(this.pFY.ax).ax(this.pFY.gq).pFY(this.pFY.jK).gb(this.pFY.cHk).pFY(Lb.gb(view)).gb(Lb.gb(view2)).ax(Lb.ax(view)).gq(Lb.ax(view2)).gq(this.pFY.Czi).jK(this.pFY.Ofk).cHk(this.pFY.id).gb(this.pFY.Rct).pFY(com.bytedance.sdk.openadsdk.core.id.pFY().gb() ? 1 : 2).gb("vessel").gb(Lb.Ofk(context)).ax(Lb.LQ(context)).pFY(Lb.id(context)).gb();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.pFY.gb(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public boolean pFY() {
        return this.gb.pFY();
    }
}
