package com.inmobi.media;

import androidx.collection.IL1Iii;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2518za {
    public final String a;
    public final String b;
    public final Map c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final int g;
    public final String h;
    public final long i;
    public final Long j;
    public final C2233hc k;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2518za)) {
            return false;
        }
        C2518za c2518za = (C2518za) obj;
        return Intrinsics.areEqual(this.a, c2518za.a) && Intrinsics.areEqual(this.b, c2518za.b) && Intrinsics.areEqual(this.c, c2518za.c) && this.d == c2518za.d && Intrinsics.areEqual(this.e, c2518za.e) && this.f == c2518za.f && this.g == c2518za.g && Intrinsics.areEqual(this.h, c2518za.h) && this.i == c2518za.i && Intrinsics.areEqual(this.j, c2518za.j) && Intrinsics.areEqual(this.k, c2518za.k);
    }

    public C2518za(String url, String id, Map headers, boolean z, String priority, boolean z2, int i, String ownerId, long j, Long l, C2233hc c2233hc) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        this.a = url;
        this.b = id;
        this.c = headers;
        this.d = z;
        this.e = priority;
        this.f = z2;
        this.g = i;
        this.h = ownerId;
        this.i = j;
        this.j = l;
        this.k = c2233hc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + r1) * 31)) * 31;
        boolean z2 = this.f;
        int iIL1Iii = (IL1Iii.IL1Iii(this.i) + ((this.h.hashCode() + ((this.g + ((iHashCode2 + (z2 ? 1 : z2)) * 31)) * 31)) * 31)) * 31;
        Long l = this.j;
        int iHashCode3 = (iIL1Iii + (l == null ? 0 : l.hashCode())) * 31;
        C2233hc c2233hc = this.k;
        return iHashCode3 + (c2233hc != null ? c2233hc.hashCode() : 0);
    }

    public final String toString() {
        return "Ping(url=" + this.a + ", id=" + this.b + ", headers=" + this.c + ", allowRedirects=" + this.d + ", priority=" + this.e + ", ackRequired=" + this.f + ", retryCount=" + this.g + ", ownerId=" + this.h + ", createdAt=" + this.i + ", retryAfterTimestamp=" + this.j + ", telemetryData=" + this.k + ')';
    }
}
