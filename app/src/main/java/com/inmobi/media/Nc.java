package com.inmobi.media;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Nc {
    public static final Lazy a;
    public static final Lazy b;
    public static final Lazy c;
    public static final Lazy d;
    public static final Lazy e;
    public static final Lazy f;
    public static final Lazy g;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Gc.a);
        b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Hc.a);
        c = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Ic.a);
        d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Jc.a);
        e = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Kc.a);
        f = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Mc.a);
        g = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Lc.a);
    }

    public static C2302m1 a() {
        return (C2302m1) b.getValue();
    }

    public static C2303m2 b() {
        return (C2303m2) c.getValue();
    }

    public static R5 c() {
        return (R5) e.getValue();
    }

    public static Z6 d() {
        return (Z6) g.getValue();
    }

    public static Vd e() {
        return (Vd) f.getValue();
    }
}
