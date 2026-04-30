package com.thinkup.core.common.o0o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class om implements Runnable {
    private final m0 m;
    private final o n;
    private final int o = 16;

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.n;
        if (oVar != null) {
            oVar.o(this.o, this.m);
        }
    }

    public om(m0 m0Var, o oVar) {
        this.m = m0Var;
        this.n = oVar;
    }
}
