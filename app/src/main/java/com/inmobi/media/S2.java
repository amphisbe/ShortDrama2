package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class S2 {
    public final Config a;
    public final N2 b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S2)) {
            return false;
        }
        S2 s2 = (S2) obj;
        return Intrinsics.areEqual(this.a, s2.a) && Intrinsics.areEqual(this.b, s2.b);
    }

    public S2(Config config, N2 n2) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = n2;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        N2 n2 = this.b;
        return iHashCode + (n2 == null ? 0 : n2.hashCode());
    }

    public final String toString() {
        return "ConfigFetchInputs(config=" + this.a + ", listener=" + this.b + ')';
    }
}
