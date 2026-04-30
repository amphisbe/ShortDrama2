package com.inmobi.media;

import android.view.MotionEvent;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2515z7 {
    public final GestureDetectorOnGestureListenerC2185ec a;
    public final String b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public int h;
    public float i;
    public JSONArray j;
    public MotionEvent k;
    public int l;

    public C2515z7(GestureDetectorOnGestureListenerC2185ec mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.a = mListener;
        this.b = C2515z7.class.getSimpleName();
        this.l = Integer.MAX_VALUE;
        this.g = -1;
        this.h = -1;
    }

    public final void a(MotionEvent endEvent) {
        float y;
        float x;
        float f;
        Intrinsics.checkNotNullParameter(endEvent, "event");
        int actionMasked = endEvent.getActionMasked();
        if (actionMasked == 0) {
            String TAG = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            endEvent.toString();
            this.g = endEvent.getPointerId(endEvent.getActionIndex());
            this.j = new JSONArray();
            JSONArray jSONArray = new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(endEvent.getX())), Integer.valueOf(B2.c(endEvent.getY()))}));
            JSONArray jSONArray2 = this.j;
            if (jSONArray2 != null) {
                jSONArray2.put(jSONArray);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            String TAG2 = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            endEvent.toString();
            this.g = -1;
            JSONArray jSONArray3 = this.j;
            if (jSONArray3 == null || jSONArray3.length() <= 5) {
                return;
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
            Intrinsics.checkNotNullParameter(this, "movementGestureDetector");
            if (gestureDetectorOnGestureListenerC2185ec.e || !gestureDetectorOnGestureListenerC2185ec.getRenderingConfig().getSupportedGestures().contains(2)) {
                InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ec.i;
                if (interfaceC2513z5 != null) {
                    String TAG3 = GestureDetectorOnGestureListenerC2185ec.a1;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z5).c(TAG3, "Pan gesture is disabled from config");
                }
            } else {
                InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
                if (interfaceC2513z52 != null) {
                    String str = GestureDetectorOnGestureListenerC2185ec.a1;
                    StringBuilder sbA = H6.a(str, "TAG", "onPanDetected\n ");
                    JSONArray jSONArray4 = this.j;
                    sbA.append(jSONArray4 != null ? Integer.valueOf(jSONArray4.length()) : null);
                    sbA.append(" \n ");
                    sbA.append(this.j);
                    ((A5) interfaceC2513z52).a(str, StringsKt.trimIndent(sbA.toString()));
                }
                gestureDetectorOnGestureListenerC2185ec.c("window.imraidview.onGestureDetected('2', '" + this.j + "');");
            }
            this.j = new JSONArray();
            return;
        }
        if (actionMasked == 2) {
            float y2 = 0.0f;
            JSONArray jSONArray5 = this.j;
            int i = this.g;
            if (i == -1 || this.h == -1) {
                if (i == -1 || jSONArray5 == null || jSONArray5.length() <= 0 || jSONArray5.length() >= 50) {
                    return;
                }
                try {
                    int iC = B2.c(endEvent.getX());
                    int iC2 = B2.c(endEvent.getY());
                    JSONArray jSONArray6 = jSONArray5.getJSONArray(jSONArray5.length() - 1);
                    JSONArray jSONArray7 = new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iC), Integer.valueOf(iC2)}));
                    float f2 = jSONArray6.getInt(0) - jSONArray7.getInt(0);
                    float f3 = jSONArray6.getInt(1) - jSONArray7.getInt(1);
                    if (((int) Math.sqrt((f3 * f3) + (f2 * f2))) > 100) {
                        jSONArray5.put(jSONArray7);
                        return;
                    }
                    return;
                } catch (JSONException unused) {
                    return;
                }
            }
            int iFindPointerIndex = endEvent.findPointerIndex(i);
            int iFindPointerIndex2 = endEvent.findPointerIndex(this.h);
            if (iFindPointerIndex >= 0) {
                x = endEvent.getX(iFindPointerIndex);
                y = endEvent.getY(iFindPointerIndex);
            } else {
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex + " | Pointer count=" + endEvent.getPointerCount()));
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                y = 0.0f;
                x = 0.0f;
            }
            if (iFindPointerIndex2 >= 0) {
                float x2 = endEvent.getX(iFindPointerIndex2);
                y2 = endEvent.getY(iFindPointerIndex2);
                f = x2;
            } else {
                S5 s52 = S5.a;
                C2191f2 event2 = new C2191f2(new IllegalArgumentException("Index for mPtrID1=" + this.h + " is " + iFindPointerIndex2 + " | Pointer count=" + endEvent.getPointerCount()));
                Intrinsics.checkNotNullParameter(event2, "event");
                S5.d.a(event2);
                f = 0.0f;
            }
            float degrees = ((float) Math.toDegrees(((float) Math.atan2(this.d - this.f, this.c - this.e)) - ((float) Math.atan2(y2 - y, f - x)))) % 360;
            if (degrees < -180.0f) {
                degrees += 360.0f;
            }
            if (degrees > 180.0f) {
                degrees -= 360.0f;
            }
            this.i = Math.abs(degrees);
            return;
        }
        if (actionMasked == 3) {
            String TAG4 = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            endEvent.toString();
            this.g = -1;
            this.h = -1;
            return;
        }
        if (actionMasked == 5) {
            String TAG5 = this.b;
            Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
            endEvent.toString();
            this.h = endEvent.getPointerId(endEvent.getActionIndex());
            this.k = MotionEvent.obtain(endEvent);
            int iFindPointerIndex3 = endEvent.findPointerIndex(this.g);
            int iFindPointerIndex4 = endEvent.findPointerIndex(this.h);
            if (iFindPointerIndex3 >= 0) {
                this.e = endEvent.getX(iFindPointerIndex3);
                this.f = endEvent.getY(iFindPointerIndex3);
            } else {
                S5 s53 = S5.a;
                C2191f2 event3 = new C2191f2(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex3 + " | Pointer count=" + endEvent.getPointerCount()));
                Intrinsics.checkNotNullParameter(event3, "event");
                S5.d.a(event3);
            }
            if (iFindPointerIndex4 >= 0) {
                this.c = endEvent.getX(iFindPointerIndex4);
                this.d = endEvent.getY(iFindPointerIndex4);
            } else {
                S5 s54 = S5.a;
                C2191f2 event4 = new C2191f2(new IllegalArgumentException("Index for mPtrID2=" + this.h + " is " + iFindPointerIndex4 + " | Pointer count=" + endEvent.getPointerCount()));
                Intrinsics.checkNotNullParameter(event4, "event");
                S5.d.a(event4);
            }
            float f4 = this.e - this.c;
            float f5 = this.f - this.d;
            this.l = (int) Math.sqrt((f5 * f5) + (f4 * f4));
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        String TAG6 = this.b;
        Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
        endEvent.toString();
        this.h = -1;
        if (this.i > 30.0f) {
            MotionEvent initialEvent = this.k;
            if (initialEvent != null) {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
                Intrinsics.checkNotNullParameter(this, "movementGestureDetector");
                Intrinsics.checkNotNullParameter(initialEvent, "initialEvent");
                Intrinsics.checkNotNullParameter(endEvent, "endEvent");
                if (gestureDetectorOnGestureListenerC2185ec2.e || !gestureDetectorOnGestureListenerC2185ec2.getRenderingConfig().getSupportedGestures().contains(3)) {
                    InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec2.i;
                    if (interfaceC2513z53 != null) {
                        String TAG7 = GestureDetectorOnGestureListenerC2185ec.a1;
                        Intrinsics.checkNotNullExpressionValue(TAG7, "TAG");
                        ((A5) interfaceC2513z53).c(TAG7, "Rotation gesture is disabled from config");
                    }
                } else {
                    InterfaceC2513z5 interfaceC2513z54 = gestureDetectorOnGestureListenerC2185ec2.i;
                    if (interfaceC2513z54 != null) {
                        String str2 = GestureDetectorOnGestureListenerC2185ec.a1;
                        StringBuilder sbA2 = H6.a(str2, "TAG", " Rotation detected ");
                        sbA2.append(this.i);
                        sbA2.append(" \n ");
                        sbA2.append(initialEvent);
                        sbA2.append(" \n ");
                        sbA2.append(endEvent);
                        ((A5) interfaceC2513z54).a(str2, StringsKt.trimIndent(sbA2.toString()));
                    }
                    JSONArray jSONArray8 = new JSONArray();
                    jSONArray8.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(initialEvent.getX())), Integer.valueOf(B2.c(initialEvent.getY()))})));
                    jSONArray8.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(initialEvent.getX(1))), Integer.valueOf(B2.c(initialEvent.getY(1)))})));
                    jSONArray8.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(endEvent.getX())), Integer.valueOf(B2.c(endEvent.getY()))})));
                    jSONArray8.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(endEvent.getX(1))), Integer.valueOf(B2.c(endEvent.getY(1)))})));
                    gestureDetectorOnGestureListenerC2185ec2.c("window.imraidview.onGestureDetected('3', '" + jSONArray8 + "');");
                }
            }
            this.i = 0.0f;
        }
        float x3 = endEvent.getX() - endEvent.getX(1);
        float y3 = endEvent.getY() - endEvent.getY(1);
        if (Math.abs(((int) Math.sqrt((y3 * y3) + (x3 * x3))) - this.l) > 500) {
            MotionEvent initialEvent2 = this.k;
            if (initialEvent2 != null) {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec3 = this.a;
                Intrinsics.checkNotNullParameter(this, "movementGestureDetector");
                Intrinsics.checkNotNullParameter(initialEvent2, "initialEvent");
                Intrinsics.checkNotNullParameter(endEvent, "endEvent");
                if (gestureDetectorOnGestureListenerC2185ec3.e || !gestureDetectorOnGestureListenerC2185ec3.getRenderingConfig().getSupportedGestures().contains(4)) {
                    InterfaceC2513z5 interfaceC2513z55 = gestureDetectorOnGestureListenerC2185ec3.i;
                    if (interfaceC2513z55 != null) {
                        String TAG8 = GestureDetectorOnGestureListenerC2185ec.a1;
                        Intrinsics.checkNotNullExpressionValue(TAG8, "TAG");
                        ((A5) interfaceC2513z55).c(TAG8, "Pinch gesture is disabled from config");
                    }
                } else {
                    InterfaceC2513z5 interfaceC2513z56 = gestureDetectorOnGestureListenerC2185ec3.i;
                    if (interfaceC2513z56 != null) {
                        String TAG9 = GestureDetectorOnGestureListenerC2185ec.a1;
                        Intrinsics.checkNotNullExpressionValue(TAG9, "TAG");
                        ((A5) interfaceC2513z56).a(TAG9, StringsKt.trimIndent(" onScaleDetected\n " + initialEvent2 + " \n " + endEvent));
                    }
                    JSONArray jSONArray9 = new JSONArray();
                    float f6 = 2;
                    jSONArray9.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c((endEvent.getX(1) + endEvent.getX()) / f6)), Integer.valueOf(B2.c((endEvent.getY(1) + endEvent.getY()) / f6))})));
                    gestureDetectorOnGestureListenerC2185ec3.c("window.imraidview.onGestureDetected('4', '" + jSONArray9 + "');");
                }
            }
            this.l = Integer.MAX_VALUE;
        }
    }
}
