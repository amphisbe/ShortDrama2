package com.applovin.impl.sdk;

import com.applovin.impl.d7;
import com.applovin.impl.s1;
import com.applovin.impl.sdk.a;
import com.applovin.impl.v4;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class b {
    private final k a;
    private final WeakReference b;
    private final WeakReference c;
    private d7 d;

    public static b a(s1 s1Var, a.InterfaceC0157a interfaceC0157a, k kVar) {
        b bVar = new b(s1Var, interfaceC0157a, kVar);
        bVar.a(s1Var.getTimeToLiveMillis());
        return bVar;
    }

    public s1 b() {
        return (s1) this.b.get();
    }

    private b(s1 s1Var, a.InterfaceC0157a interfaceC0157a, k kVar) {
        this.b = new WeakReference(s1Var);
        this.c = new WeakReference(interfaceC0157a);
        this.a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public void a(long j) {
        a();
        if (((Boolean) this.a.a(v4.a1)).booleanValue() || !this.a.n0().isApplicationPaused()) {
            this.d = d7.a(j, this.a, new Runnable() { // from class: com.applovin.impl.sdk.丨il
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4331ill.c();
                }
            });
        }
    }

    public void d() {
        a();
        s1 s1VarB = b();
        if (s1VarB != null) {
            s1VarB.setExpired();
            a.InterfaceC0157a interfaceC0157a = (a.InterfaceC0157a) this.c.get();
            if (interfaceC0157a == null) {
                return;
            }
            interfaceC0157a.onAdExpired(s1VarB);
        }
    }

    public void a() {
        d7 d7Var = this.d;
        if (d7Var != null) {
            d7Var.a();
            this.d = null;
        }
    }
}
