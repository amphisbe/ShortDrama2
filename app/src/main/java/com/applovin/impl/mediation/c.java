package com.applovin.impl.mediation;

import com.applovin.impl.g0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.z2;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c {
    private final k a;
    private final o b;
    private final a c;
    private g0 d;

    public interface a {
        void a(z2 z2Var);
    }

    public void a(final z2 z2Var, long j) {
        if (o.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Scheduling in " + j + "ms...");
        }
        this.d = g0.a(j, this.a, new Runnable() { // from class: com.applovin.impl.mediation.Ll丨1
            @Override // java.lang.Runnable
            public final void run() {
                this.f4099ill.a(z2Var);
            }
        });
    }

    public c(k kVar, a aVar) {
        this.a = kVar;
        this.b = kVar.O();
        this.c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(z2 z2Var) {
        if (o.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.c.a(z2Var);
    }

    public void a() {
        if (o.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        g0 g0Var = this.d;
        if (g0Var != null) {
            g0Var.a();
            this.d = null;
        }
    }
}
