package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2376qb extends Lambda implements Function1 {
    public final /* synthetic */ C2439ub a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2376qb(C2439ub c2439ub) {
        super(1);
        this.a = c2439ub;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC2328nb result = (AbstractC2328nb) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof C2296lb) {
            this.a.a(new C2200fb(String.valueOf(((C2296lb) result).a)), (C2184eb) null);
        } else {
            C2439ub c2439ub = this.a;
            c2439ub.a(new C2360pb(c2439ub));
        }
        return Unit.INSTANCE;
    }
}
