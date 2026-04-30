package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.video.spherical.OrientationListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, OrientationListener.Listener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final GestureDetector f6257IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Listener f6258L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final float f6259LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PointF f6260ill = new PointF();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PointF f6262 = new PointF();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public volatile float f6261lliiI1 = 3.1415927f;

    public interface Listener {
        void onScrollChange(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    @Override // com.google.android.exoplayer2.video.spherical.OrientationListener.Listener
    public void onOrientationChange(float[] fArr, float f) {
        this.f6261lliiI1 = -f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f6260ill.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f6258L11.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f6257IIiI.onTouchEvent(motionEvent);
    }

    public TouchTracker(Context context, Listener listener, float f) {
        this.f6258L11 = listener;
        this.f6259LlIl = f;
        this.f6257IIiI = new GestureDetector(context, this);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f6260ill.x) / this.f6259LlIl;
        float y = motionEvent2.getY();
        PointF pointF = this.f6260ill;
        float f3 = (y - pointF.y) / this.f6259LlIl;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f6261lliiI1;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        PointF pointF2 = this.f6262;
        pointF2.x -= (fCos * x) - (fSin * f3);
        float f4 = pointF2.y + (fSin * x) + (fCos * f3);
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        this.f6258L11.onScrollChange(this.f6262);
        return true;
    }
}
