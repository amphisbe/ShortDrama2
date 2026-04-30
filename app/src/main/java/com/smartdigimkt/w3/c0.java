package com.smartdigimkt.w3;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class c0 {
    public static final c0 c;
    public static final c0 d;
    public static final c0 e;
    public static final c0 f;
    public static final c0 g;
    public final long a;
    public final long b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c0.class == obj.getClass()) {
            c0 c0Var = (c0) obj;
            if (this.a == c0Var.a && this.b == c0Var.b) {
                return true;
            }
        }
        return false;
    }

    static {
        c0 c0Var = new c0(0L, 0L);
        c = c0Var;
        d = new c0(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new c0(Long.MAX_VALUE, 0L);
        f = new c0(0L, Long.MAX_VALUE);
        g = c0Var;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public c0(long j, long j2) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        com.smartdigimkt.p4.a.a(z);
        com.smartdigimkt.p4.a.a(j2 >= 0);
        this.a = j;
        this.b = j2;
    }
}
