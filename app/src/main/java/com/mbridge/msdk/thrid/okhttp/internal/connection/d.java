package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.a0;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class d {
    private final Set<a0> a = new LinkedHashSet();

    public synchronized void a(a0 a0Var) {
        this.a.remove(a0Var);
    }

    public synchronized void b(a0 a0Var) {
        this.a.add(a0Var);
    }

    public synchronized boolean c(a0 a0Var) {
        return this.a.contains(a0Var);
    }
}
