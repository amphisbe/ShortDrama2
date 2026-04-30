package com.inmobi.media;

import androidx.collection.IL1Iii;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.WatermarkData;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Q {
    public final String a;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final InterfaceC2105a0 i;
    public final String j;
    public final Map k;
    public final Boolean l;
    public final WatermarkData m;
    public final AdQualityControl n;
    public final byte o;
    public final Set p;
    public final String q;
    public final boolean r;
    public final String s;
    public final C2233hc t;
    public final InterfaceC2513z5 u;
    public final long v;

    public Q(String str, boolean z, long j, boolean z2, String str2, String str3, String str4, String str5, InterfaceC2105a0 interfaceC2105a0, String str6, Map map, Boolean bool, WatermarkData watermarkData, AdQualityControl adQualityControl, byte b, Set set, String str7, boolean z3, String landingScheme, C2233hc c2233hc, InterfaceC2513z5 interfaceC2513z5, long j2) {
        Intrinsics.checkNotNullParameter(landingScheme, "landingScheme");
        this.a = str;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = interfaceC2105a0;
        this.j = str6;
        this.k = map;
        this.l = bool;
        this.m = watermarkData;
        this.n = adQualityControl;
        this.o = b;
        this.p = set;
        this.q = str7;
        this.r = z3;
        this.s = landingScheme;
        this.t = c2233hc;
        this.u = interfaceC2513z5;
        this.v = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q = (Q) obj;
        return Intrinsics.areEqual(this.a, q.a) && this.b == q.b && this.c == q.c && this.d == q.d && Intrinsics.areEqual(this.e, q.e) && Intrinsics.areEqual(this.f, q.f) && Intrinsics.areEqual(this.g, q.g) && Intrinsics.areEqual(this.h, q.h) && Intrinsics.areEqual(this.i, q.i) && Intrinsics.areEqual(this.j, q.j) && Intrinsics.areEqual(this.k, q.k) && Intrinsics.areEqual(this.l, q.l) && Intrinsics.areEqual(this.m, q.m) && Intrinsics.areEqual(this.n, q.n) && this.o == q.o && Intrinsics.areEqual(this.p, q.p) && Intrinsics.areEqual(this.q, q.q) && this.r == q.r && Intrinsics.areEqual(this.s, q.s) && Intrinsics.areEqual(this.t, q.t) && Intrinsics.areEqual(this.u, q.u) && this.v == q.v;
    }

    public static Q a(Q q, C2233hc c2233hc, int i) {
        boolean z;
        C2233hc c2233hc2;
        String str = q.a;
        boolean z2 = q.b;
        long j = q.c;
        boolean z3 = q.d;
        String str2 = q.e;
        String str3 = q.f;
        String str4 = q.g;
        String str5 = q.h;
        String str6 = q.j;
        Map map = q.k;
        Boolean bool = q.l;
        WatermarkData watermarkData = (i & 4096) != 0 ? q.m : null;
        AdQualityControl adQualityControl = q.n;
        byte b = q.o;
        Set set = q.p;
        String str7 = q.q;
        boolean z4 = q.r;
        String landingScheme = q.s;
        if ((i & 524288) != 0) {
            z = z2;
            c2233hc2 = q.t;
        } else {
            z = z2;
            c2233hc2 = c2233hc;
        }
        InterfaceC2513z5 interfaceC2513z5 = q.u;
        long j2 = q.v;
        Intrinsics.checkNotNullParameter(landingScheme, "landingScheme");
        return new Q(str, z, j, z3, str2, str3, str4, str5, null, str6, map, bool, watermarkData, adQualityControl, b, set, str7, z4, landingScheme, c2233hc2, interfaceC2513z5, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.b;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iIL1Iii = (IL1Iii.IL1Iii(this.c) + ((iHashCode + r2) * 31)) * 31;
        boolean z2 = this.d;
        ?? r0 = z2;
        if (z2) {
            r0 = 1;
        }
        int i = (iIL1Iii + r0) * 31;
        String str2 = this.e;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        InterfaceC2105a0 interfaceC2105a0 = this.i;
        int iHashCode6 = (iHashCode5 + (interfaceC2105a0 == null ? 0 : interfaceC2105a0.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map map = this.k;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.l;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        WatermarkData watermarkData = this.m;
        int iHashCode10 = (iHashCode9 + (watermarkData == null ? 0 : watermarkData.hashCode())) * 31;
        AdQualityControl adQualityControl = this.n;
        int iHashCode11 = (this.o + ((iHashCode10 + (adQualityControl == null ? 0 : adQualityControl.hashCode())) * 31)) * 31;
        Set set = this.p;
        int iHashCode12 = (iHashCode11 + (set == null ? 0 : set.hashCode())) * 31;
        String str7 = this.q;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        boolean z3 = this.r;
        int iHashCode14 = (this.s.hashCode() + ((iHashCode13 + (z3 ? 1 : z3)) * 31)) * 31;
        C2233hc c2233hc = this.t;
        int iHashCode15 = (iHashCode14 + (c2233hc == null ? 0 : c2233hc.hashCode())) * 31;
        InterfaceC2513z5 interfaceC2513z5 = this.u;
        return IL1Iii.IL1Iii(this.v) + ((iHashCode15 + (interfaceC2513z5 != null ? interfaceC2513z5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AdMetaData(adType=" + this.a + ", isImmersiveMode=" + this.b + ", placementId=" + this.c + ", allowAutoRedirection=" + this.d + ", creativeId=" + this.e + ", creativeType=" + this.f + ", markupTypeAdUnit=" + this.g + ", adSize=" + this.h + ", adPodHandler=" + this.i + ", contentURL=" + this.j + ", telemetryManagerMap=" + this.k + ", isHardwareAccelerationDisabled=" + this.l + ", watermarkData=" + this.m + ", adQualityControl=" + this.n + ", placementType=" + ((int) this.o) + ", viewabilityTrackers=" + this.p + ", impressionId=" + this.q + ", isInAppBrowser=" + this.r + ", landingScheme=" + this.s + ", renderViewMetaData=" + this.t + ", logger=" + this.u + ", viewTouchTimestamp=" + this.v + ')';
    }

    public /* synthetic */ Q(String str, boolean z, long j, boolean z2, String str2, String str3, String str4, String str5, S0 s0, String str6, LinkedHashMap linkedHashMap, Boolean bool, WatermarkData watermarkData, AdQualityControl adQualityControl, byte b, Set set, String str7, String str8, C2233hc c2233hc, InterfaceC2513z5 interfaceC2513z5, int i) {
        this(str, z, j, z2, str2, (i & 32) != 0 ? null : str3, str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : s0, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : linkedHashMap, bool, (i & 4096) != 0 ? null : watermarkData, adQualityControl, b, set, str7, false, (262144 & i) != 0 ? "DEFAULT" : str8, (i & 524288) != 0 ? null : c2233hc, interfaceC2513z5, -1L);
    }
}
