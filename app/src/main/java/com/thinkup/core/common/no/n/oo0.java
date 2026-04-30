package com.thinkup.core.common.no.n;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class oo0 {
    static o0n m = null;
    static long n = 0;
    static final long o = 65536;

    public static o0n o() {
        synchronized (oo0.class) {
            o0n o0nVar = m;
            if (o0nVar == null) {
                return new o0n();
            }
            m = o0nVar.m0;
            o0nVar.m0 = null;
            n -= 8192;
            return o0nVar;
        }
    }

    private oo0() {
    }

    public static void o(o0n o0nVar) {
        if (o0nVar.m0 == null && o0nVar.mo == null) {
            if (o0nVar.om) {
                return;
            }
            synchronized (oo0.class) {
                try {
                    long j = n;
                    if (j + 8192 > 65536) {
                        return;
                    }
                    n = j + 8192;
                    o0nVar.m0 = m;
                    o0nVar.oo = 0;
                    o0nVar.o0 = 0;
                    m = o0nVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
