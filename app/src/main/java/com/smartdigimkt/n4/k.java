package com.smartdigimkt.n4;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class k {
    public static final int h = 1;
    public static final int i = 2;
    public final Uri a;

    @Nullable
    public final byte[] b;
    public final long c;
    public final long d;
    public final long e;

    @Nullable
    public final String f;
    public final int g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public k(Uri uri) {
        this(uri, 0);
    }

    public boolean a(int i2) {
        return (this.g & i2) == i2;
    }

    public k(Uri uri, int i2) {
        this(uri, 0L, -1L, null, i2);
    }

    public k a(long j) {
        long j2 = this.e;
        return a(j, j2 != -1 ? j2 - j : -1L);
    }

    public String toString() {
        return "DataSpec[" + this.a + ", " + Arrays.toString(this.b) + ", " + this.c + ", " + this.d + ", " + this.e + ", " + this.f + ", " + this.g + "]";
    }

    public k(Uri uri, long j, long j2, @Nullable String str) {
        this(uri, j, j, j2, str, 0);
    }

    public k a(long j, long j2) {
        return (j == 0 && this.e == j2) ? this : new k(this.a, this.b, this.c + j, this.d + j, j2, this.f, this.g);
    }

    public k(Uri uri, long j, long j2, @Nullable String str, int i2) {
        this(uri, j, j, j2, str, i2);
    }

    public k(Uri uri, long j, long j2, long j3, @Nullable String str, int i2) {
        this(uri, null, j, j2, j3, str, i2);
    }

    public k a(Uri uri) {
        return new k(uri, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public k(Uri uri, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i2) {
        com.smartdigimkt.p4.a.a(j >= 0);
        com.smartdigimkt.p4.a.a(j2 >= 0);
        com.smartdigimkt.p4.a.a(j3 > 0 || j3 == -1);
        this.a = uri;
        this.b = bArr;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = str;
        this.g = i2;
    }
}
