package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2193f4 extends Lambda implements Function1 {
    public final /* synthetic */ C2225h4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193f4(C2225h4 c2225h4) {
        super(1);
        this.a = c2225h4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.f.invoke(it);
        return Unit.INSTANCE;
    }
}
