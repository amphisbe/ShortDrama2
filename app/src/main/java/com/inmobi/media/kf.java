package com.inmobi.media;

import com.inmobi.media.kf;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class kf extends Lambda implements Function0 {
    public final /* synthetic */ lf a;

    public static final void a(lf this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.c.post((gf) this$0.k.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf(lf lfVar) {
        super(0);
        this.a = lfVar;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Runnable invoke() {
        final lf lfVar = this.a;
        return new Runnable() { // from class: i丨l.Il1丨Ll丨1
            @Override // java.lang.Runnable
            public final void run() {
                kf.a(lfVar);
            }
        };
    }
}
