package com.thinkup.core.oo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class o {
    private final int o;

    public final void o(com.thinkup.core.common.n0.o0o o0oVar) {
        int i = this.o;
        if (i == 1) {
            new com.thinkup.core.common.n0.mn().o(0, o0oVar);
        } else {
            if (i == 2) {
                new com.thinkup.core.common.n0.o0.m().o(o0oVar);
                return;
            }
            com.thinkup.core.common.n0.nm nmVar = new com.thinkup.core.common.n0.nm(o0oVar);
            new com.thinkup.core.common.n0.mn().o(0, (com.thinkup.core.common.n0.o0o) nmVar);
            new com.thinkup.core.common.n0.o0.m().o(nmVar);
        }
    }

    public o(m mVar) {
        int iOoom;
        if (mVar != null) {
            iOoom = mVar.ooom();
        } else {
            iOoom = 2;
        }
        this.o = iOoom;
    }

    public final int o() {
        return this.o;
    }
}
