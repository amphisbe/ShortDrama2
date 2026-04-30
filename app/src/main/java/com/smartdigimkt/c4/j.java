package com.smartdigimkt.c4;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class j {
    public static final int l = 0;
    public static final int m = 1;
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final com.smartdigimkt.w3.m f;
    public final int g;

    @Nullable
    public final long[] h;

    @Nullable
    public final long[] i;
    public final int j;

    @Nullable
    private final k[] k;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public k a(int i) {
        k[] kVarArr = this.k;
        if (kVarArr == null) {
            return null;
        }
        return kVarArr[i];
    }

    public j(int i, int i2, long j, long j2, long j3, com.smartdigimkt.w3.m mVar, int i3, @Nullable k[] kVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = mVar;
        this.g = i3;
        this.k = kVarArr;
        this.j = i4;
        this.h = jArr;
        this.i = jArr2;
    }
}
