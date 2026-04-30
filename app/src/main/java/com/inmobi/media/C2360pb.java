package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2360pb extends Lambda implements Function1 {
    public final /* synthetic */ C2439ub a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2360pb(C2439ub c2439ub) {
        super(1);
        this.a = c2439ub;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2184eb data = (C2184eb) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        int iIncrementAndGet = this.a.c.incrementAndGet();
        C2439ub c2439ub = this.a;
        if (iIncrementAndGet == c2439ub.e) {
            if (data.a == 0 && data.b == 0) {
                c2439ub.a(new C2216gb((short) 2234), (C2184eb) null);
            } else {
                StringsKt.trimMargin$default("No of In-App Purchases: " + data.a + "\n                                    | and No of Subscriptions: " + data.b, null, 1, null);
                this.a.a(C2232hb.a, data);
            }
        }
        return Unit.INSTANCE;
    }
}
