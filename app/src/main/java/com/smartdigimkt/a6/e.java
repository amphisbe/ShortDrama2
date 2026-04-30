package com.smartdigimkt.a6;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class e {
    private static final String g = "TouchEventClickTrigger";
    private static final int h = -1;
    private static final int i = 10;
    private int b;
    private int c;
    private com.smartdigimkt.y5.a e;
    private boolean f;
    private int a = -1;
    private boolean d = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View X;

        /* JADX INFO: renamed from: com.smartdigimkt.a6.e$a$a, reason: collision with other inner class name */
        public class ViewOnTouchListenerC0706a implements View.OnTouchListener {
            final /* synthetic */ int[] a;
            final /* synthetic */ boolean[] b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;

            public ViewOnTouchListenerC0706a(int[] iArr, boolean[] zArr, int i, int i2) {
                this.a = iArr;
                this.b = zArr;
                this.c = i;
                this.d = i2;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int[] iArr = this.a;
                int i = iArr[0];
                int i2 = iArr[1];
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2 && rawX > i && rawX < i + this.c && rawY > i2 && rawY < i2 + this.d) {
                            this.b[0] = true;
                        }
                    } else if (this.b[0]) {
                        e.this.a(12);
                    }
                } else {
                    this.b[0] = false;
                }
                return false;
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                this.X.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                View view = this.X;
                while (view.getParent() != null) {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    } else {
                        view = (View) parent;
                    }
                }
                View view2 = this.X;
                if (view == view2) {
                    return;
                }
                int[] iArr = new int[2];
                view2.getLocationOnScreen(iArr);
                view.setOnTouchListener(new ViewOnTouchListenerC0706a(iArr, new boolean[]{false}, this.X.getWidth(), this.X.getHeight()));
            } catch (Exception e) {
                e.getMessage();
            }
        }

        public a(View view) {
            this.X = view;
        }
    }

    public e a(boolean z) {
        this.f = z;
        return this;
    }

    public e a(com.smartdigimkt.y5.a aVar) {
        this.e = aVar;
        return this;
    }

    public boolean b(View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (iFindPointerIndex = motionEvent.findPointerIndex(this.a)) != -1) {
                    int x = (int) motionEvent.getX(iFindPointerIndex);
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x - this.c);
                    if (Math.abs(y - this.b) > 10 || iAbs > 10) {
                        this.d = true;
                        ViewParent parent = view.getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            } else {
                if (this.d) {
                    a(13);
                }
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.a);
                this.c = (int) motionEvent.getX(iFindPointerIndex2);
                this.b = (int) motionEvent.getY(iFindPointerIndex2);
                this.d = false;
                this.a = -1;
            }
        } else {
            this.b = (int) motionEvent.getY();
            this.c = (int) motionEvent.getX();
            this.a = motionEvent.getPointerId(0);
            this.d = false;
        }
        return true;
    }

    public void a(View view) {
        if (this.f) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        com.smartdigimkt.y5.a aVar = this.e;
        if (aVar != null) {
            aVar.a(i2, 13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.view.View r5, android.view.MotionEvent r6) {
        /*
            r4 = this;
            int r5 = r6.getAction()
            r0 = 0
            if (r5 == 0) goto L61
            r1 = 1
            r2 = -1
            if (r5 == r1) goto L3f
            r3 = 2
            if (r5 == r3) goto L12
            r1 = 3
            if (r5 == r1) goto L3f
            goto L77
        L12:
            int r5 = r4.a
            if (r5 != r2) goto L17
            goto L77
        L17:
            int r5 = r6.findPointerIndex(r5)
            if (r5 != r2) goto L1e
            goto L77
        L1e:
            float r0 = r6.getY(r5)
            int r0 = (int) r0
            float r5 = r6.getX(r5)
            int r5 = (int) r5
            int r6 = r4.b
            int r0 = r0 - r6
            int r6 = java.lang.Math.abs(r0)
            int r0 = r4.c
            int r5 = r5 - r0
            int r5 = java.lang.Math.abs(r5)
            r0 = 10
            if (r6 > r0) goto L3c
            if (r5 <= r0) goto L77
        L3c:
            r4.d = r1
            goto L77
        L3f:
            boolean r5 = r4.d
            if (r5 == 0) goto L48
            r5 = 13
            r4.a(r5)
        L48:
            int r5 = r4.a
            int r5 = r6.findPointerIndex(r5)
            float r1 = r6.getX(r5)
            int r1 = (int) r1
            r4.c = r1
            float r5 = r6.getY(r5)
            int r5 = (int) r5
            r4.b = r5
            r4.d = r0
            r4.a = r2
            goto L77
        L61:
            float r5 = r6.getY()
            int r5 = (int) r5
            r4.b = r5
            float r5 = r6.getX()
            int r5 = (int) r5
            r4.c = r5
            int r5 = r6.getPointerId(r0)
            r4.a = r5
            r4.d = r0
        L77:
            boolean r5 = r4.d
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.a6.e.a(android.view.View, android.view.MotionEvent):boolean");
    }
}
