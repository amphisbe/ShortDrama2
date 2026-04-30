package com.inmobi.media;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.inmobi.media.D9;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class D9 {
    public static volatile WeakReference d;
    public int a;
    public final HashMap b;
    public static final HashMap c = MapsKt.hashMapOf(TuplesKt.to(J8.class, (byte) 0), TuplesKt.to(Sc.class, (byte) 1), TuplesKt.to(Rc.class, (byte) 2), TuplesKt.to(C2261j8.class, (byte) 3), TuplesKt.to(ImageView.class, (byte) 6), TuplesKt.to(C2310m9.class, (byte) 7), TuplesKt.to(C2358p9.class, (byte) 4), TuplesKt.to(Button.class, (byte) 5), TuplesKt.to(T8.class, (byte) 8), TuplesKt.to(GestureDetectorOnGestureListenerC2185ec.class, (byte) 9), TuplesKt.to(K4.class, (byte) 10));
    public static WeakReference e = new WeakReference(null);
    public static int f = 1;
    public static int g = 1;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View a(android.content.Context r9, com.inmobi.media.C2164d8 r10, com.inmobi.commons.core.configs.AdConfig r11) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.D9.a(android.content.Context, com.inmobi.media.d8, com.inmobi.commons.core.configs.AdConfig):android.view.View");
    }

    public D9(Context context) {
        e = new WeakReference(context);
        this.b = MapsKt.hashMapOf(TuplesKt.to((byte) 0, new C2469w9(this)), TuplesKt.to((byte) 3, new C2405s9(this)), TuplesKt.to((byte) 1, new B9(this)), TuplesKt.to((byte) 2, new C2485x9(this)), TuplesKt.to((byte) 6, new C2453v9(this)), TuplesKt.to((byte) 10, new C2437u9(this)), TuplesKt.to((byte) 7, new A9(this)), TuplesKt.to((byte) 4, new C2501y9(this)), TuplesKt.to((byte) 5, new C2421t9(this)), TuplesKt.to((byte) 8, new C2517z9(this)), TuplesKt.to((byte) 9, new C9(this)));
    }

    public final void b(View view) {
        Byte b = (Byte) c.get(view.getClass());
        byte bByteValue = b != null ? b.byteValue() : (byte) -1;
        if (-1 == bByteValue) {
            Intrinsics.checkNotNullExpressionValue("D9", "TAG");
            view.toString();
            return;
        }
        AbstractC2389r9 abstractC2389r9 = (AbstractC2389r9) this.b.get(Byte.valueOf(bByteValue));
        if (abstractC2389r9 == null) {
            Intrinsics.checkNotNullExpressionValue("D9", "TAG");
            return;
        }
        if (this.a >= 300) {
            Iterator it = this.b.entrySet().iterator();
            int size = 0;
            AbstractC2389r9 abstractC2389r92 = null;
            while (it.hasNext()) {
                AbstractC2389r9 abstractC2389r93 = (AbstractC2389r9) ((Map.Entry) it.next()).getValue();
                if (abstractC2389r93.a.size() > size) {
                    size = abstractC2389r93.a.size();
                    abstractC2389r92 = abstractC2389r93;
                }
            }
            if (abstractC2389r92 != null && abstractC2389r92.a.size() > 0) {
                CollectionsKt.removeFirst(abstractC2389r92.a);
            }
        }
        abstractC2389r9.a(view);
    }

    public static final void a(D9 d9, Button button, C2164d8 c2164d8) {
        d9.getClass();
        C2181e8 c2181e8 = c2164d8.d;
        Intrinsics.checkNotNull(c2181e8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeCtaAsset.NativeCtaAssetStyle");
        C2277k8 c2277k8 = (C2277k8) c2181e8;
        button.setLayoutParams(new ViewGroup.LayoutParams(C2326n9.a(c2277k8.a.x), C2326n9.a(c2277k8.a.y)));
        Object obj = c2164d8.e;
        button.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        button.setTextSize(1, C2326n9.a(c2277k8.l));
        int color = Color.parseColor("#ff000000");
        try {
            String str = c2277k8.n;
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            color = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e2) {
            Intrinsics.checkNotNullExpressionValue("D9", "TAG");
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e2);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
        button.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(c2277k8.a());
        } catch (IllegalArgumentException e3) {
            Intrinsics.checkNotNullExpressionValue("D9", "TAG");
            S5 s52 = S5.a;
            C2191f2 event2 = new C2191f2(e3);
            Intrinsics.checkNotNullParameter(event2, "event");
            S5.d.a(event2);
        }
        button.setBackgroundColor(color2);
        button.setTextAlignment(4);
        button.setGravity(17);
        C2326n9.a(button, c2277k8.o);
        C2326n9.a(button, c2277k8);
    }

    public static final void a(D9 d9, ImageView imageView, C2164d8 c2164d8) {
        int i;
        int i2;
        int i3;
        String str;
        d9.getClass();
        Object obj = c2164d8.e;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            int iA = C2326n9.a(c2164d8.d.a.x);
            int iA2 = C2326n9.a(c2164d8.d.a.y);
            String str3 = c2164d8.d.g;
            if (Intrinsics.areEqual(str3, "aspectFit")) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else if (Intrinsics.areEqual(str3, "aspectFill")) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            Context context = (Context) e.get();
            if (context != null && iA > 0 && iA2 > 0) {
                int length = str2.length() - 1;
                int i4 = 0;
                boolean z = false;
                while (i4 <= length) {
                    boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i4 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i4++;
                    } else {
                        z = true;
                    }
                }
                if (str2.subSequence(i4, length + 1).toString().length() > 0) {
                    C2502ya c2502ya = C2502ya.a;
                    RequestCreator requestCreatorLoad = c2502ya.a(context).load(str2);
                    Object objA = c2502ya.a(new C2374q9(context, imageView, c2164d8));
                    Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type com.squareup.picasso.Callback");
                    requestCreatorLoad.into(imageView, (Callback) objA);
                    if (StringsKt.equals("cross_button", c2164d8.b, true) && ((str = c2164d8.p) == null || str.length() == 0)) {
                        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC2342o9(context, imageView), 2000L);
                    }
                }
            }
            C2229h8 c2229h8 = c2164d8.r;
            if (c2229h8 == null || !Intrinsics.areEqual(PAGMConst.ADN_NAME_LINE, c2229h8.d.e)) {
                i = 0;
                i2 = 0;
                i3 = 0;
            } else {
                C2181e8 c2181e8 = c2229h8.d;
                int i5 = c2181e8.c.x == c2164d8.d.c.x ? 1 : 0;
                i2 = C2326n9.a(c2181e8.a.x) == C2326n9.a(c2164d8.d.a.x) + c2164d8.d.c.x ? 1 : 0;
                i3 = C2326n9.a(c2229h8.d.c.y) == C2326n9.a(c2164d8.d.c.y) ? 1 : 0;
                i = C2326n9.a(c2229h8.d.a.y) == C2326n9.a(c2164d8.d.c.y) + C2326n9.a(c2164d8.d.a.y) ? 1 : 0;
                if (C2326n9.a(c2229h8.d.a.x) == C2326n9.a(c2164d8.d.a.x)) {
                    i = i;
                    i2 = 1;
                    i = 1;
                } else {
                    i = i;
                    i = i5;
                }
            }
            imageView.setPaddingRelative(i, i3, i2, i);
            C2326n9.a(imageView, c2164d8.d);
        }
    }

    public static final void a(D9 d9, TextView textView, C2164d8 c2164d8) {
        d9.getClass();
        C2181e8 c2181e8 = c2164d8.d;
        Intrinsics.checkNotNull(c2181e8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTextAsset.NativeTextAssetStyle");
        M8 m8 = (M8) c2181e8;
        textView.setLayoutParams(new ViewGroup.LayoutParams(C2326n9.a(m8.a.x), C2326n9.a(m8.a.y)));
        Object obj = c2164d8.e;
        textView.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        textView.setTypeface(Typeface.DEFAULT);
        byte b = m8.m;
        if (b == 0) {
            textView.setGravity(8388627);
        } else if (b == 1) {
            textView.setGravity(8388629);
        } else if (b == 2) {
            textView.setGravity(17);
        } else {
            textView.setGravity(8388627);
        }
        textView.setTextSize(1, C2326n9.a(m8.l));
        int color = Color.parseColor("#ff000000");
        try {
            String str = m8.n;
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            color = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e2) {
            Intrinsics.checkNotNullExpressionValue("D9", "TAG");
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e2);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
        textView.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(m8.a());
        } catch (IllegalArgumentException e3) {
            Intrinsics.checkNotNullExpressionValue("D9", "TAG");
            S5 s52 = S5.a;
            C2191f2 event2 = new C2191f2(e3);
            Intrinsics.checkNotNullParameter(event2, "event");
            S5.d.a(event2);
        }
        textView.setBackgroundColor(color2);
        textView.setTextAlignment(1);
        C2326n9.a(textView, m8.o);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setHorizontallyScrolling(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        C2326n9.a(textView, m8);
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof J8) && !(view instanceof C2261j8)) {
            b(view);
            return;
        }
        C2261j8 c2261j8 = (C2261j8) view;
        if (c2261j8.getChildCount() == 0) {
            b(view);
            return;
        }
        Stack stack = new Stack();
        stack.push(c2261j8);
        while (!stack.isEmpty()) {
            C2261j8 c2261j82 = (C2261j8) stack.pop();
            int childCount = c2261j82.getChildCount();
            while (true) {
                childCount--;
                if (-1 < childCount) {
                    View childAt = c2261j82.getChildAt(childCount);
                    c2261j82.removeViewAt(childCount);
                    if (childAt instanceof C2261j8) {
                        stack.push(childAt);
                    } else {
                        Intrinsics.checkNotNull(childAt);
                        b(childAt);
                    }
                }
            }
            Intrinsics.checkNotNull(c2261j82);
            b(c2261j82);
        }
    }

    public static void a(final T8 t8, C2164d8 c2164d8) {
        long jA;
        t8.setVisibility(4);
        Intrinsics.checkNotNull(c2164d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTimerAsset");
        final Q8 q8 = (Q8) c2164d8;
        P8 p8 = q8.x;
        O8 o8 = p8.a;
        O8 o82 = p8.b;
        if (o8 != null) {
            try {
                jA = o8.a();
            } catch (Exception e2) {
                Intrinsics.checkNotNullExpressionValue("D9", "TAG");
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e2, "event"));
                return;
            }
        } else {
            jA = 0;
        }
        long jA2 = o82 != null ? o82.a() : 0L;
        if (jA2 >= 0) {
            t8.setTimerValue(jA2);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: i丨l.LIIl丨丨L
                @Override // java.lang.Runnable
                public final void run() {
                    D9.a(q8, t8);
                }
            }, jA * ((long) 1000));
        }
    }

    public static final void a(Q8 timerAsset, T8 timerView) {
        Intrinsics.checkNotNullParameter(timerAsset, "$timerAsset");
        Intrinsics.checkNotNullParameter(timerView, "$timerView");
        if (e.get() != null) {
            if (timerAsset.y) {
                timerView.setVisibility(0);
            }
            timerView.d();
        }
    }
}
