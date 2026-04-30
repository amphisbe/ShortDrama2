package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TapjoyConnectCore;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class l0 {
    public volatile k0 a;

    public abstract TJPlacement a(Context context, k0 k0Var);

    public boolean a() {
        return !TapjoyConnectCore.getInstance().isViewOpen();
    }

    public abstract String b();

    public final void a(k0 k0Var) {
        synchronized (this) {
            try {
                if (this.a == k0Var) {
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        k0 k0Var;
        if (a()) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        k0Var = new k0(this);
                        this.a = k0Var;
                    } else {
                        k0Var = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (k0Var != null) {
                k0Var.a();
            }
        }
    }
}
