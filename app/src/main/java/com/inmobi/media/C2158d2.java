package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2158d2 {
    public final int a;
    public final String b;
    public final Map c;

    public C2158d2(int i, int i2, String str) {
        str = (i2 & 2) != 0 ? null : str;
        this.a = i;
        this.b = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2158d2)) {
            return false;
        }
        C2158d2 c2158d2 = (C2158d2) obj;
        return this.a == c2158d2.a && Intrinsics.areEqual(this.b, c2158d2.b) && Intrinsics.areEqual(this.c, c2158d2.c);
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.c;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "BusEvent(eventId=" + this.a + ", eventMessage=" + this.b + ", eventData=" + this.c + ')';
    }

    public C2158d2(int i, String str, Map map) {
        this.a = i;
        this.b = str;
        this.c = map;
    }
}
