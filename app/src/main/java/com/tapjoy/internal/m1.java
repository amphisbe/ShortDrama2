package com.tapjoy.internal;

import com.tapjoy.TJUser;
import com.tapjoy.TapjoyUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class m1 {
    public String a;
    public final Integer b;
    public final Integer c;
    public final List d;
    public final m0 e;

    public final void a(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "publisher_user_id", this.a, true);
        TapjoyUtil.safePut(params, "user_segment", TJUser.INSTANCE.getUserSegmentString(), true);
        TapjoyUtil.safePut(params, "user_level", this.b);
        int i = 0;
        for (Object obj : this.d) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TapjoyUtil.safePut(params, "user_tags[" + i + "]", (String) obj, true);
            i = i2;
        }
        m0 m0Var = this.e;
        m0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "uptime", m0Var.a);
        f1 f1Var = m0Var.b;
        f1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "purchase_currency", f1Var.a, true);
        TapjoyUtil.safePut(params, "purchase_total_price", f1Var.b);
        TapjoyUtil.safePut(params, "purchase_last_price", f1Var.d);
        TapjoyUtil.safePut(params, "purchase_last_at", f1Var.c);
        TapjoyUtil.safePut(params, "purchase_total_count", f1Var.e);
    }

    public m1() {
        List tags = CollectionsKt.emptyList();
        m0 analytics = new m0();
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = tags;
        this.e = analytics;
        TJUser tJUser = TJUser.INSTANCE;
        this.a = tJUser.getUserIdIfNotEmpty();
        this.b = tJUser.getUserLevelIfNeeded();
        this.c = tJUser.getUserSegmentInt();
        this.d = CollectionsKt.toList(tJUser.getUserTags());
    }
}
