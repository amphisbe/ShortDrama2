package com.smartdigimkt.z7;

import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class i {
    public String a;
    public String b;
    public byte[] c;
    public String d;
    public Map<String, String> e;

    public static class b {
        private String a;
        private String b;
        private byte[] c;
        private String d;
        private Map<String, String> e;

        public b a(byte[] bArr) {
            this.c = bArr;
            return this;
        }

        public b b(String str) {
            this.b = str;
            return this;
        }

        public b c(String str) {
            this.a = str;
            return this;
        }

        public b a(String str) {
            this.d = str;
            return this;
        }

        public b a(Map<String, String> map) {
            this.e = map;
            return this;
        }

        public i a() {
            return new i(this);
        }
    }

    private i(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
    }
}
