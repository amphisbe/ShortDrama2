package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: renamed from: com.inmobi.media.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2353p4 implements O9 {
    public final EnumC2305m4 a;

    public C2353p4(String url, EnumC2305m4 errorCode) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.a = errorCode;
        ByteString.Companion companion = ByteString.INSTANCE;
    }

    @Override // com.inmobi.media.O9
    public final int a() {
        return this.a.a;
    }

    @Override // com.inmobi.media.O9
    public final String b() {
        return this.a.name();
    }
}
