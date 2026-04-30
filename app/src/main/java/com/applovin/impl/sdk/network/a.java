package com.applovin.impl.sdk.network;

import com.applovin.impl.s4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.v4;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    private String a;
    private String b;
    private Map c;
    private Map d;
    private final JSONObject e;
    private String f;
    private final Object g;
    private final int h;
    private int i;
    private final int j;
    private final int k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final s4.a p;
    private final boolean q;
    private final boolean r;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.a$a, reason: collision with other inner class name */
    public static class C0161a {
        String a;
        String b;
        String c;
        Map e;
        JSONObject f;
        Object g;
        int i;
        int j;
        boolean k;
        boolean m;
        boolean n;
        boolean o;
        boolean p;
        s4.a q;
        int h = 1;
        boolean l = true;
        Map d = new HashMap();

        public C0161a a(Map map) {
            this.e = map;
            return this;
        }

        public C0161a b(String str) {
            this.b = str;
            return this;
        }

        public C0161a c(String str) {
            this.a = str;
            return this;
        }

        public C0161a a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public C0161a b(Map map) {
            this.d = map;
            return this;
        }

        public C0161a c(int i) {
            this.i = i;
            return this;
        }

        public C0161a d(boolean z) {
            this.l = z;
            return this;
        }

        public C0161a e(boolean z) {
            this.m = z;
            return this;
        }

        public C0161a f(boolean z) {
            this.o = z;
            return this;
        }

        public C0161a(k kVar) {
            this.i = ((Integer) kVar.a(v4.R2)).intValue();
            this.j = ((Integer) kVar.a(v4.Q2)).intValue();
            this.m = ((Boolean) kVar.a(v4.n3)).booleanValue();
            this.n = ((Boolean) kVar.a(v4.a5)).booleanValue();
            this.q = s4.a.a(((Integer) kVar.a(v4.b5)).intValue());
            this.p = ((Boolean) kVar.a(v4.z5)).booleanValue();
        }

        public C0161a a(String str) {
            this.c = str;
            return this;
        }

        public C0161a b(int i) {
            this.j = i;
            return this;
        }

        public C0161a c(boolean z) {
            this.k = z;
            return this;
        }

        public C0161a a(Object obj) {
            this.g = obj;
            return this;
        }

        public C0161a b(boolean z) {
            this.p = z;
            return this;
        }

        public C0161a a(int i) {
            this.h = i;
            return this;
        }

        public C0161a a(boolean z) {
            this.n = z;
            return this;
        }

        public C0161a a(s4.a aVar) {
            this.q = aVar;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.a;
        if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
            return false;
        }
        Map map = this.c;
        if (map == null ? aVar.c != null : !map.equals(aVar.c)) {
            return false;
        }
        Map map2 = this.d;
        if (map2 == null ? aVar.d != null : !map2.equals(aVar.d)) {
            return false;
        }
        String str2 = this.f;
        if (str2 == null ? aVar.f != null : !str2.equals(aVar.f)) {
            return false;
        }
        String str3 = this.b;
        if (str3 == null ? aVar.b != null : !str3.equals(aVar.b)) {
            return false;
        }
        JSONObject jSONObject = this.e;
        if (jSONObject == null ? aVar.e != null : !jSONObject.equals(aVar.e)) {
            return false;
        }
        Object obj2 = this.g;
        if (obj2 == null ? aVar.g == null : obj2.equals(aVar.g)) {
            return this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.l == aVar.l && this.m == aVar.m && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.q == aVar.q && this.r == aVar.r;
        }
        return false;
    }

    public String a() {
        return this.f;
    }

    public JSONObject b() {
        return this.e;
    }

    public int c() {
        return this.h - this.i;
    }

    public Object d() {
        return this.g;
    }

    public s4.a e() {
        return this.p;
    }

    public String f() {
        return this.a;
    }

    public Map g() {
        return this.d;
    }

    public String h() {
        return this.b;
    }

    public Map i() {
        return this.c;
    }

    public int j() {
        return this.i;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.j;
    }

    public boolean m() {
        return this.o;
    }

    public boolean n() {
        return this.l;
    }

    public boolean o() {
        return this.r;
    }

    public boolean p() {
        return this.m;
    }

    public boolean q() {
        return this.n;
    }

    public boolean r() {
        return this.q;
    }

    public String toString() {
        return "HttpRequest {endpoint=" + this.a + ", backupEndpoint=" + this.f + ", httpMethod=" + this.b + ", httpHeaders=" + this.d + ", body=" + this.e + ", emptyResponse=" + this.g + ", initialRetryAttempts=" + this.h + ", retryAttemptsLeft=" + this.i + ", timeoutMillis=" + this.j + ", retryDelayMillis=" + this.k + ", exponentialRetries=" + this.l + ", retryOnAllErrors=" + this.m + ", retryOnNoConnection=" + this.n + ", encodingEnabled=" + this.o + ", encodingType=" + this.p + ", trackConnectionSpeed=" + this.q + ", gzipBodyEncoding=" + this.r + AbstractJsonLexerKt.END_OBJ;
    }

    public a(C0161a c0161a) {
        this.a = c0161a.b;
        this.b = c0161a.a;
        this.c = c0161a.d;
        this.d = c0161a.e;
        this.e = c0161a.f;
        this.f = c0161a.c;
        this.g = c0161a.g;
        int i = c0161a.h;
        this.h = i;
        this.i = i;
        this.j = c0161a.i;
        this.k = c0161a.j;
        this.l = c0161a.k;
        this.m = c0161a.l;
        this.n = c0161a.m;
        this.o = c0161a.n;
        this.p = c0161a.q;
        this.q = c0161a.o;
        this.r = c0161a.p;
    }

    public void a(int i) {
        this.i = i;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4 = super.hashCode() * 31;
        String str = this.a;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode4 + iHashCode) * 31;
        String str2 = this.f;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.b;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Object obj = this.g;
        if (obj != null) {
            iHashCode5 = obj.hashCode();
        }
        int iB = ((((((((((((((((((((((i3 + iHashCode5) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + (this.l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + this.p.b()) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0);
        Map map = this.c;
        if (map != null) {
            iB = (iB * 31) + map.hashCode();
        }
        Map map2 = this.d;
        if (map2 != null) {
            iB = (iB * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.e;
        if (jSONObject != null) {
            char[] charArray = jSONObject.toString().toCharArray();
            Arrays.sort(charArray);
            return (iB * 31) + new String(charArray).hashCode();
        }
        return iB;
    }

    public static C0161a a(k kVar) {
        return new C0161a(kVar);
    }
}
