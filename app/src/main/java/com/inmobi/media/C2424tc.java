package com.inmobi.media;

import com.facebook.appevents.iap.IL1Iii;

/* JADX INFO: renamed from: com.inmobi.media.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2424tc {
    public final int a;
    public final int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2424tc)) {
            return false;
        }
        C2424tc c2424tc = (C2424tc) obj;
        return this.a == c2424tc.a && this.b == c2424tc.b && Double.compare(1.0d, 1.0d) == 0;
    }

    public final int hashCode() {
        return IL1Iii.IL1Iii(1.0d) + ((this.b + (this.a * 31)) * 31);
    }

    public final String toString() {
        return "RetryPolicy(maxNoOfRetries=" + this.a + ", delayInMillis=" + this.b + ", delayFactor=1.0)";
    }

    public C2424tc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
