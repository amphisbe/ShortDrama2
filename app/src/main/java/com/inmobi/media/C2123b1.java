package com.inmobi.media;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.media.C2123b1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2123b1 {
    public final String a = C2123b1.class.getSimpleName();
    public final ArrayList b = new ArrayList();
    public boolean c;

    public static C2106a1 a(ValueAnimator valueAnimator, C2164d8 c2164d8) {
        valueAnimator.setDuration(0L);
        valueAnimator.setStartDelay(0L);
        P8 p8 = c2164d8.d.k;
        if (p8 != null) {
            O8 o8 = p8.a;
            O8 o82 = p8.b;
            if (o82 != null) {
                valueAnimator.setDuration(o82.a() * ((long) 1000));
            }
            if (o8 != null) {
                valueAnimator.setStartDelay(o8.a() * ((long) 1000));
            }
        }
        return new C2106a1(valueAnimator);
    }

    public static ValueAnimator b(final View view, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        final C2245i8 c2245i8 = layoutParams instanceof C2245i8 ? (C2245i8) layoutParams : null;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i丨l.LLI丨l11l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2123b1.b(c2245i8, view, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static final void b(C2245i8 c2245i8, View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        if (c2245i8 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            c2245i8.b = (int) ((Float) animatedValue).floatValue();
        }
        view.setLayoutParams(c2245i8);
        view.requestLayout();
    }

    public static ValueAnimator a(final View view, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        final C2245i8 c2245i8 = layoutParams instanceof C2245i8 ? (C2245i8) layoutParams : null;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i丨l.i丨丨L
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2123b1.a(c2245i8, view, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static final void a(C2245i8 c2245i8, View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        if (c2245i8 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            c2245i8.a = (int) ((Float) animatedValue).floatValue();
        }
        view.setLayoutParams(c2245i8);
        view.requestLayout();
    }

    public final void a(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2106a1 c2106a1 = (C2106a1) it.next();
            if (!c2106a1.c) {
                ValueAnimator valueAnimator = c2106a1.a;
                Intrinsics.checkNotNull(valueAnimator, "null cannot be cast to non-null type android.animation.ValueAnimator");
                valueAnimator.setCurrentPlayTime(c2106a1.b);
                valueAnimator.start();
            }
            if (!this.b.contains(c2106a1)) {
                this.b.add(c2106a1);
            }
        }
    }

    public final void a() {
        if (this.c) {
            this.c = false;
            for (C2106a1 c2106a1 : this.b) {
                ValueAnimator valueAnimator = c2106a1.a;
                Intrinsics.checkNotNull(valueAnimator, "null cannot be cast to non-null type android.animation.ValueAnimator");
                c2106a1.b = valueAnimator.getCurrentPlayTime();
                if (valueAnimator.getAnimatedFraction() == 1.0d) {
                    c2106a1.c = true;
                }
                valueAnimator.cancel();
            }
        }
    }
}
