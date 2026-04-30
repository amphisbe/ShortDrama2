package com.inmobi.media;

import androidx.collection.IL1Iii;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class K9 {
    public final long a;
    public final Map b;
    public final int c;
    public final String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K9)) {
            return false;
        }
        K9 k9 = (K9) obj;
        return this.a == k9.a && Intrinsics.areEqual(this.b, k9.b) && this.c == k9.c && Intrinsics.areEqual(this.d, k9.d);
    }

    public K9(long j, Map headers, int i, String str) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.a = j;
        this.b = headers;
        this.c = i;
        this.d = str;
    }

    public final int hashCode() {
        int iHashCode = (this.c + ((this.b.hashCode() + (IL1Iii.IL1Iii(this.a) * 31)) * 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "NetworkMetaData(timeTaken=" + this.a + ", headers=" + this.b + ", contentLength=" + this.c + ", contentType=" + this.d + ')';
    }
}
