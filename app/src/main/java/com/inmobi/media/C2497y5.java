package com.inmobi.media;

import com.facebook.appevents.iap.IL1Iii;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.y5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2497y5 {
    public final EnumC2112a7 a;
    public final double b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2497y5)) {
            return false;
        }
        C2497y5 c2497y5 = (C2497y5) obj;
        return this.a == c2497y5.a && Double.compare(this.b, c2497y5.b) == 0;
    }

    public C2497y5(EnumC2112a7 logLevel, double d) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        this.a = logLevel;
        this.b = d;
    }

    public final int hashCode() {
        return IL1Iii.IL1Iii(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LoggerConfiguration(logLevel=" + this.a + ", samplingFactor=" + this.b + ')';
    }
}
