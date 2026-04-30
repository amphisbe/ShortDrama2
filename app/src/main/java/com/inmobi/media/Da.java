package com.inmobi.media;

import androidx.collection.IL1Iii;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Da {
    public final C2518za a;
    public final int b;
    public final String c;
    public final long d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Da)) {
            return false;
        }
        Da da = (Da) obj;
        return Intrinsics.areEqual(this.a, da.a) && this.b == da.b && Intrinsics.areEqual(this.c, da.c) && this.d == da.d;
    }

    public final int hashCode() {
        int iHashCode = (this.b + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return IL1Iii.IL1Iii(this.d) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PingResult(ping=" + this.a + ", statusCode=" + this.b + ", error=" + this.c + ", timestamp=" + this.d + ')';
    }

    public Da(C2518za ping, int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(ping, "ping");
        this.a = ping;
        this.b = i;
        this.c = str;
        this.d = jCurrentTimeMillis;
    }
}
