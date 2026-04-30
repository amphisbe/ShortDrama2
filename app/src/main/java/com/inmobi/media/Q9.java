package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Q9 implements O9 {
    public final int a;

    @Override // com.inmobi.media.O9
    public final String b() {
        return null;
    }

    public Q9(String resolvedUrl, int i, ByteString bodyBytes, K9 responseMetaData) {
        Intrinsics.checkNotNullParameter(resolvedUrl, "resolvedUrl");
        Intrinsics.checkNotNullParameter(bodyBytes, "bodyBytes");
        Intrinsics.checkNotNullParameter(responseMetaData, "responseMetaData");
        this.a = i;
    }

    @Override // com.inmobi.media.O9
    public final int a() {
        return this.a;
    }
}
