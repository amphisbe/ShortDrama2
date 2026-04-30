package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2184eb {
    public int a = 0;
    public int b = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2184eb)) {
            return false;
        }
        C2184eb c2184eb = (C2184eb) obj;
        return this.a == c2184eb.a && this.b == c2184eb.b;
    }

    public final int hashCode() {
        return this.b + (this.a * 31);
    }

    public final String toString() {
        return "PurchaseData(noOfInAppPurchases=" + this.a + ", noOfSubscriptions=" + this.b + ')';
    }
}
