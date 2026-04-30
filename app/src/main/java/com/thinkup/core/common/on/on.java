package com.thinkup.core.common.on;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class on {
    private String m;
    private int n;
    private String o;

    public final String o() {
        return this.m;
    }

    private String m() {
        return this.o;
    }

    private int n() {
        return this.n;
    }

    public final boolean o(o0mm o0mmVar) {
        if (o0mmVar != null) {
            int i = o0mmVar.o;
            return i != 2 ? i == 3 && o0mmVar.nm() == this.n : o0mmVar.m0o().equals(this.o);
        }
        return false;
    }

    public on(String str, String str2, int i) {
        this.o = str;
        this.m = str2;
        this.n = i;
    }
}
