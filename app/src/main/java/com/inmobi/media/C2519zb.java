package com.inmobi.media;

import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.io.File;
import java.util.Calendar;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2519zb extends Lambda implements Function0 {
    public final /* synthetic */ Ab a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2519zb(Ab ab, boolean z) {
        super(0);
        this.a = ab;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ab ab = this.a;
        if (!ab.g.isEmpty() && !ab.h.isEmpty()) {
            String strC = ab.c();
            Intrinsics.checkNotNullParameter(strC, "<this>");
            if (!Intrinsics.areEqual(strC, JsonUtils.EMPTY_JSON)) {
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                if (this.a.j.length() == 0) {
                    Ab ab2 = this.a;
                    ScheduledExecutorService scheduledExecutorService = AbstractC2292l7.a;
                    Context context = ab2.a;
                    Intrinsics.checkNotNullParameter(context, "context");
                    File file = new File(context.getFilesDir() + "/logging");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    ab2.j = context.getFilesDir() + "/logging/" + timeInMillis + ".txt";
                }
                Ab ab3 = this.a;
                if (AbstractC2308m7.a("RemoteLogger", ab3.c(), ab3.j)) {
                    Ab ab4 = this.a;
                    boolean z = this.b;
                    String str = ab4.j;
                    Y6 data = new Y6(str, timeInMillis, 0, 0L, z, ab4.k.get(), 12);
                    Z6 z6D = Nc.d();
                    z6D.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (T1.a(z6D, "filename=\"" + str + '\"', null, null, null, null, null, 62).isEmpty()) {
                        int i = this.a.c;
                        z6D.a((Object) data);
                        if (z6D.b != null) {
                            C5.a();
                        }
                        ScheduledExecutorService scheduledExecutorService2 = AbstractC2292l7.a;
                        Ab ab5 = this.a;
                        AbstractC2276k7.a(z6D, timeInMillis - ab5.b, ab5.c);
                    } else {
                        z6D.b(data);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
