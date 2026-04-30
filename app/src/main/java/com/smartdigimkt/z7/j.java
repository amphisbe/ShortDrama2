package com.smartdigimkt.z7;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class j {
    public i a;
    public int b;
    public String c;
    public Throwable d;
    public k e;
    public Map<String, List<String>> f;

    public static class b {
        private i a;
        private int b;
        private String c;
        private Throwable d;
        private k e;
        private Map<String, List<String>> f;

        public b a(i iVar) {
            this.a = iVar;
            return this;
        }

        public b a(int i) {
            this.b = i;
            return this;
        }

        public b a(String str) {
            this.c = str;
            return this;
        }

        public b a(Throwable th) {
            this.d = th;
            return this;
        }

        public b a(k kVar) {
            this.e = kVar;
            return this;
        }

        public b a(Map<String, List<String>> map) {
            this.f = map;
            return this;
        }

        public j a() {
            j jVar = new j();
            jVar.a = this.a;
            jVar.b = this.b;
            jVar.c = this.c;
            jVar.d = this.d;
            jVar.e = this.e;
            jVar.f = this.f;
            return jVar;
        }
    }

    private j() {
    }

    public boolean a() {
        int i = this.b;
        return i == 200 || i == 201 || i == 204;
    }

    public String toString() {
        return "NetBridgeResponse{request=" + this.a + ", code=" + this.b + ", errorMsg='" + this.c + "', exception=" + this.d + ", responseBody=" + this.e + ", responseHeader=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
