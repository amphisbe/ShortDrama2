package com.inmobi.media;

import com.inmobi.media.RunnableC2488xc;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class RunnableC2488xc implements Runnable {
    public final C2440uc a;
    public final C2456vc b;

    public RunnableC2488xc(C2440uc request, C2456vc c2456vc) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.a = request;
        this.b = c2456vc;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final void a(RunnableC2488xc this$0, C2504yc response) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        C2440uc request = this$0.a;
        request.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        M9 m9 = request.l;
        if (m9 != null) {
            Intrinsics.checkNotNullParameter(response, "response");
            P9 response2 = D4.a(response);
            N9 request2 = m9.a;
            Intrinsics.checkNotNullParameter(response2, "response");
            Intrinsics.checkNotNullParameter(request2, "request");
            m9.b.invoke(response2);
        }
        request.l = null;
        Set set = AbstractC2472wc.a;
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            AbstractC2472wc.a.remove(request);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getClass();
        int i = H9.a;
        final C2504yc c2504ycA = H9.a(this.a, this.b);
        I9 i9 = c2504ycA.a;
        if ((i9 != null ? i9.a : null) != EnumC2337o4.m) {
            ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
            Runnable runnable = new Runnable() { // from class: i丨l.L1丨
                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC2488xc.a(this.f16199ill, c2504ycA);
                }
            };
            executorC2340o7.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            executorC2340o7.a.post(runnable);
            this.a.getClass();
        }
    }
}
