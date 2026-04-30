package com.inmobi.media;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.inmobi.ads.R;
import com.inmobi.media.C2495y3;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2495y3 extends ImageView {
    public final byte a;
    public final InterfaceC2513z5 b;

    public static Integer a(byte b) {
        if (b == 0) {
            return Integer.valueOf(R.drawable.im_close_button);
        }
        if (b == 1) {
            return Integer.valueOf(R.drawable.im_close_transparent);
        }
        if (b == 2) {
            return Integer.valueOf(R.drawable.im_close_icon);
        }
        if (b == 3) {
            return Integer.valueOf(R.drawable.im_refresh);
        }
        if (b == 4) {
            return Integer.valueOf(R.drawable.im_back);
        }
        if (b == 5) {
            return Integer.valueOf(R.drawable.im_forward_active);
        }
        if (b == 6) {
            return Integer.valueOf(R.drawable.im_forward_inactive);
        }
        if (b == 9) {
            return Integer.valueOf(R.drawable.im_mute);
        }
        if (b == 10) {
            return Integer.valueOf(R.drawable.im_unmute);
        }
        if (b == 7) {
            return Integer.valueOf(R.drawable.im_play);
        }
        if (b == 8) {
            return Integer.valueOf(R.drawable.im_pause);
        }
        return null;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C2495y3(android.content.Context r10, byte r11, com.inmobi.media.InterfaceC2513z5 r12) {
        /*
            r9 = this;
            java.lang.String r1 = "CustomView"
            java.lang.String r0 = "null drawable id while creating button - "
            java.lang.String r2 = "new customView - "
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            r9.<init>(r10)
            r9.a = r11
            r9.b = r12
            if (r11 != 0) goto L15
            goto L42
        L15:
            r10 = 1
            if (r11 != r10) goto L19
            goto L45
        L19:
            r10 = 2
            if (r11 != r10) goto L1d
            goto L2c
        L1d:
            r10 = 3
            if (r11 != r10) goto L21
            goto L2c
        L21:
            r10 = 4
            if (r11 != r10) goto L25
            goto L2c
        L25:
            r10 = 5
            if (r11 != r10) goto L29
            goto L2c
        L29:
            r10 = 6
            if (r11 != r10) goto L30
        L2c:
            r10 = 30
        L2e:
            r5 = r10
            goto L47
        L30:
            r10 = 9
            if (r11 != r10) goto L35
            goto L42
        L35:
            r10 = 10
            if (r11 != r10) goto L3a
            goto L42
        L3a:
            r10 = 7
            if (r11 != r10) goto L3e
            goto L42
        L3e:
            r10 = 8
            if (r11 != r10) goto L45
        L42:
            r10 = 15
            goto L2e
        L45:
            r10 = 0
            goto L2e
        L47:
            java.lang.Integer r10 = a(r11)     // Catch: java.lang.Exception -> L74
            if (r10 == 0) goto L77
            int r4 = r10.intValue()     // Catch: java.lang.Exception -> L74
            r6 = r5
            r7 = r5
            r8 = r5
            r3 = r9
            r3.a(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L71
            if (r12 == 0) goto La4
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L71
            r10.<init>(r2)     // Catch: java.lang.Exception -> L71
            r10.append(r11)     // Catch: java.lang.Exception -> L71
            java.lang.String r11 = " created"
            r10.append(r11)     // Catch: java.lang.Exception -> L71
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Exception -> L71
            com.inmobi.media.A5 r12 = (com.inmobi.media.A5) r12     // Catch: java.lang.Exception -> L71
            r12.c(r1, r10)     // Catch: java.lang.Exception -> L71
            return
        L71:
            r0 = move-exception
        L72:
            r10 = r0
            goto L8c
        L74:
            r0 = move-exception
            r3 = r9
            goto L72
        L77:
            r3 = r9
            if (r12 == 0) goto La4
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L71
            r10.<init>(r0)     // Catch: java.lang.Exception -> L71
            r10.append(r11)     // Catch: java.lang.Exception -> L71
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Exception -> L71
            com.inmobi.media.A5 r12 = (com.inmobi.media.A5) r12     // Catch: java.lang.Exception -> L71
            r12.b(r1, r10)     // Catch: java.lang.Exception -> L71
            return
        L8c:
            com.inmobi.media.z5 r11 = r3.b
            if (r11 == 0) goto L97
            com.inmobi.media.A5 r11 = (com.inmobi.media.A5) r11
            java.lang.String r12 = "exception while building customView"
            r11.a(r1, r12, r10)
        L97:
            com.inmobi.media.S5 r11 = com.inmobi.media.S5.a
            java.lang.String r11 = "event"
            com.inmobi.media.f2 r10 = com.inmobi.media.AbstractC2465w5.a(r10, r11)
            com.inmobi.media.E6 r11 = com.inmobi.media.S5.d
            r11.a(r10)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2495y3.<init>(android.content.Context, byte, com.inmobi.media.z5):void");
    }

    public final void a(final int i, final int i2, final int i3, final int i4, final int i5) {
        if (L3.a.H()) {
            Icon.createWithResource(getContext(), i).loadDrawableAsync(getContext(), new Icon.OnDrawableLoadedListener() { // from class: i丨l.iI1Lll
                @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
                public final void onDrawableLoaded(Drawable drawable) {
                    C2495y3.a(this.f30763IL1Iii, i2, i3, i4, i5, drawable);
                }
            }, ((ExecutorC2340o7) AbstractC2512z4.d.getValue()).a);
        } else {
            ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).execute(new Runnable() { // from class: i丨l.ii丨i
                @Override // java.lang.Runnable
                public final void run() {
                    C2495y3.a(this.f16346ill, i, i2, i3, i4, i5);
                }
            });
        }
    }

    public static final void a(C2495y3 this$0, int i, int i2, int i3, int i4, Drawable drawable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (drawable == null) {
            InterfaceC2513z5 interfaceC2513z5 = this$0.b;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("CustomView", "drawable for " + ((int) this$0.a) + " is null");
                return;
            }
            return;
        }
        this$0.setImageDrawable(drawable);
        this$0.setPadding(i, i2, i3, i4);
    }

    public static final void a(C2495y3 this$0, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Drawable drawable = ContextCompat.getDrawable(this$0.getContext(), i);
        if (drawable == null) {
            InterfaceC2513z5 interfaceC2513z5 = this$0.b;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("CustomView", "CustomView drawable for " + ((int) this$0.a) + " cannot be created");
                return;
            }
            return;
        }
        this$0.a(drawable, i2, i3, i4, i5);
    }

    public final void a(final Drawable drawable, final int i, final int i2, final int i3, final int i4) {
        post(new Runnable() { // from class: i丨l.LIiLLLiL
            @Override // java.lang.Runnable
            public final void run() {
                C2495y3.a(this.f16211ill, drawable, i, i2, i3, i4);
            }
        });
    }

    public static final void a(C2495y3 this$0, Drawable drawable, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(drawable, "$drawable");
        this$0.setImageDrawable(drawable);
        this$0.setPadding(i, i2, i3, i4);
    }
}
