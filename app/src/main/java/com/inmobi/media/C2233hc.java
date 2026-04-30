package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2233hc {
    public final Z a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final boolean g;
    public final int h;
    public final T0 i;
    public final C2313mc j;
    public final String k;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2233hc)) {
            return false;
        }
        C2233hc c2233hc = (C2233hc) obj;
        return Intrinsics.areEqual(this.a, c2233hc.a) && Intrinsics.areEqual(this.b, c2233hc.b) && Intrinsics.areEqual(this.c, c2233hc.c) && this.d == c2233hc.d && Intrinsics.areEqual(this.e, c2233hc.e) && Intrinsics.areEqual(this.f, c2233hc.f) && this.g == c2233hc.g && this.h == c2233hc.h && Intrinsics.areEqual(this.i, c2233hc.i) && Intrinsics.areEqual(this.j, c2233hc.j) && Intrinsics.areEqual(this.k, c2233hc.k);
    }

    public C2233hc(Z placement, String markupType, String telemetryMetadataBlob, int i, String creativeType, String creativeId, boolean z, int i2, T0 t0, C2313mc c2313mc, String str) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(markupType, "markupType");
        Intrinsics.checkNotNullParameter(telemetryMetadataBlob, "telemetryMetadataBlob");
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.a = placement;
        this.b = markupType;
        this.c = telemetryMetadataBlob;
        this.d = i;
        this.e = creativeType;
        this.f = creativeId;
        this.g = z;
        this.h = i2;
        this.i = t0;
        this.j = c2313mc;
        this.k = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z = this.g;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (this.h + ((iHashCode + r0) * 31)) * 31;
        T0 t0 = this.i;
        int iHashCode2 = (i + (t0 == null ? 0 : t0.hashCode())) * 31;
        C2313mc c2313mc = this.j;
        int i2 = (iHashCode2 + (c2313mc == null ? 0 : c2313mc.a)) * 31;
        String str = this.k;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "RenderViewMetaData(placement=" + this.a + ", markupType=" + this.b + ", telemetryMetadataBlob=" + this.c + ", internetAvailabilityAdRetryCount=" + this.d + ", creativeType=" + this.e + ", creativeId=" + this.f + ", isRewarded=" + this.g + ", adIndex=" + this.h + ", adUnitTelemetryData=" + this.i + ", renderViewTelemetryData=" + this.j + ", renderViewId=" + this.k + ')';
    }
}
