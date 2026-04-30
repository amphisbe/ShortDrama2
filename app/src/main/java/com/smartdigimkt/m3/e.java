package com.smartdigimkt.m3;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class e {
    private final int a;
    private final String b;

    public static class b {
        private int a;
        private String b;

        public b a(int i) {
            this.a = i;
            return this;
        }

        public b a(String str) {
            this.b = str;
            return this;
        }

        public e a() {
            return new e(this);
        }
    }

    private e(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }
}
