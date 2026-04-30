package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2204g extends Lambda implements Function0 {
    public final /* synthetic */ C2220h a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2204g(C2220h c2220h) {
        super(0);
        this.a = c2220h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new AdMetaInfo(this.a.o(), this.a.E());
    }
}
