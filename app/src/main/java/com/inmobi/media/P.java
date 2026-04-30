package com.inmobi.media;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.widget.RelativeLayout;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class P {
    public final RelativeLayout a;
    public EnumC2359pa b;
    public float c;
    public boolean d;

    public abstract void a();

    public void a(EnumC2359pa orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.b = orientation;
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract void f();

    public abstract void g();

    public P(RelativeLayout adBackgroundView) {
        Intrinsics.checkNotNullParameter(adBackgroundView, "adBackgroundView");
        this.a = adBackgroundView;
        this.b = AbstractC2375qa.a(U3.g());
        this.c = 1.0f;
    }

    public final void e() {
        T3 t3;
        T3 t32;
        RelativeLayout.LayoutParams layoutParams;
        if (this.c == 1.0f) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(10);
            this.a.setLayoutParams(layoutParams2);
            return;
        }
        if (this.d) {
            V3 v3 = U3.a;
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Display displayA = U3.a(context);
            if (displayA == null) {
                t32 = U3.b;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                displayA.getRealMetrics(displayMetrics);
                t3 = new T3(displayMetrics.widthPixels, displayMetrics.heightPixels);
                t32 = t3;
            }
        } else {
            V3 v32 = U3.a;
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Intrinsics.checkNotNullParameter(context2, "context");
            Display displayA2 = U3.a(context2);
            if (displayA2 == null) {
                t32 = U3.b;
            } else {
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                displayA2.getMetrics(displayMetrics2);
                t3 = new T3(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
                t32 = t3;
            }
        }
        Objects.toString(this.b);
        if (AbstractC2375qa.b(this.b)) {
            layoutParams = new RelativeLayout.LayoutParams(MathKt.roundToInt(t32.a * this.c), -1);
            layoutParams.addRule(9);
        } else {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, MathKt.roundToInt(t32.b * this.c));
            layoutParams3.addRule(10);
            layoutParams = layoutParams3;
        }
        this.a.setLayoutParams(layoutParams);
    }
}
