package com.inmobi.media;

import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.inmobi.commons.core.configs.SignalsConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2115aa {
    public final String a;
    public final String b;
    public final SignalsConfig.NovatiqConfig c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2115aa)) {
            return false;
        }
        C2115aa c2115aa = (C2115aa) obj;
        return Intrinsics.areEqual(this.a, c2115aa.a) && Intrinsics.areEqual("i6i", "i6i") && Intrinsics.areEqual(this.b, c2115aa.b) && Intrinsics.areEqual(PAGMConst.ADN_NAME_INMOBI, PAGMConst.ADN_NAME_INMOBI) && Intrinsics.areEqual(this.c, c2115aa.c);
    }

    public C2115aa(String hyperId, String spHost, SignalsConfig.NovatiqConfig novatiqConfig) {
        Intrinsics.checkNotNullParameter(hyperId, "hyperId");
        Intrinsics.checkNotNullParameter("i6i", "sspId");
        Intrinsics.checkNotNullParameter(spHost, "spHost");
        Intrinsics.checkNotNullParameter(PAGMConst.ADN_NAME_INMOBI, "pubId");
        Intrinsics.checkNotNullParameter(novatiqConfig, "novatiqConfig");
        this.a = hyperId;
        this.b = spHost;
        this.c = novatiqConfig;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.b.hashCode() + (((this.a.hashCode() * 31) + 102684) * 31)) * 31) - 1183962098) * 31);
    }

    public final String toString() {
        return "NovatiqData(hyperId=" + this.a + ", sspId=i6i, spHost=" + this.b + ", pubId=inmobi, novatiqConfig=" + this.c + ')';
    }
}
