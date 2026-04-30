package com.thinkup.core.basead.o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class o {
    private final boolean m;
    private final String n;
    private final String o;

    /* JADX INFO: renamed from: com.thinkup.core.basead.o.o$o, reason: collision with other inner class name */
    public static class C0926o {
        private boolean m;
        private String n;
        private String o;

        public final C0926o m(String str) {
            this.n = str;
            return this;
        }

        public final C0926o o(String str) {
            this.o = str;
            return this;
        }

        public final C0926o o(boolean z) {
            this.m = z;
            return this;
        }

        public final o o() {
            return new o(this, (byte) 0);
        }
    }

    public /* synthetic */ o(C0926o c0926o, byte b) {
        this(c0926o);
    }

    private o(C0926o c0926o) {
        this.o = c0926o.o;
        this.m = c0926o.m;
        this.n = c0926o.n;
    }

    public final boolean m() {
        return this.m;
    }

    public final String n() {
        return this.n;
    }

    public final String o() {
        return this.o;
    }
}
