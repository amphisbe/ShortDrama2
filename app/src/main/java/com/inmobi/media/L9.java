package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L9 {
    public final String a;
    public final Map b;
    public final Map c;
    public final boolean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L9)) {
            return false;
        }
        L9 l9 = (L9) obj;
        return Intrinsics.areEqual(this.a, l9.a) && Intrinsics.areEqual(this.b, l9.b) && Intrinsics.areEqual(this.c, l9.c) && Intrinsics.areEqual((Object) null, (Object) null) && this.d == l9.d;
    }

    public L9(String url, HashMap map, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = url;
        this.b = map;
        this.c = null;
        this.d = z;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(url, "<set-?>");
        this.a = url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.c;
        int iHashCode3 = (iHashCode2 + (map2 != null ? map2.hashCode() : 0)) * 961;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode3 + r1;
    }

    public final String toString() {
        return "GetRequest(url=" + this.a + ", headers=" + this.b + ", queryParams=" + this.c + ", retryPolicy=null, followRedirects=" + this.d + ')';
    }
}
