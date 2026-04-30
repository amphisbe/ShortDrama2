package com.smartdigimkt.y;

import android.text.TextUtils;
import com.smartdigimkt.x.d;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c implements Serializable {
    private static final String s = "FailureReason";
    private int a;
    private int b;
    private String c;
    private Throwable d;
    private d e;
    private String f;
    private String g;
    private boolean h;
    private int i = -1;
    private String j;
    private HashMap<Object, Object> k;
    private int l;
    private String m;
    private String n;
    private String o;
    private boolean p;
    private String q;
    private String r;

    public c(int i) {
        this.a = i;
        this.b = b.b(i);
    }

    public void a(int i) {
        this.a = i;
    }

    public String b(String str) {
        String strA = d() + " # ";
        int i = this.a;
        if (i != -1) {
            strA = b.a(i);
        }
        if (!TextUtils.isEmpty(this.c)) {
            strA = strA + " # " + this.c;
        }
        Throwable th = this.d;
        if (th != null) {
            String message = th.getMessage();
            if (!TextUtils.isEmpty(message)) {
                strA = strA + " # " + message;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return strA;
        }
        return strA + " # " + str;
    }

    public Throwable c() {
        return this.d;
    }

    public int d() {
        return this.a;
    }

    public int e() {
        return this.b;
    }

    public void f(String str) {
        this.c = str;
    }

    public String g() {
        return this.o;
    }

    public String h() {
        if (this.k == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<Object, Object> entry : this.k.entrySet()) {
                jSONObject.put(entry.getKey().toString(), entry.getValue());
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return "";
    }

    public void i(String str) {
        this.f = str;
    }

    public String j() {
        int i;
        String strA = !TextUtils.isEmpty(this.c) ? this.c : "";
        if (TextUtils.isEmpty(strA) && (i = this.a) != -1) {
            strA = b.a(i);
        }
        Throwable th = this.d;
        if (th == null) {
            return strA;
        }
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return strA;
        }
        return strA + " # " + message;
    }

    public void k(String str) {
        this.q = str;
    }

    public void a(Throwable th) {
        this.d = th;
    }

    public void c(int i) {
        this.l = i;
    }

    public void d(int i) {
        this.i = i;
    }

    public void e(String str) {
        this.g = str;
    }

    public String f() {
        return this.m;
    }

    public void g(String str) {
        this.r = str;
    }

    public String i() {
        return this.g;
    }

    public String k() {
        return this.r;
    }

    public String l() {
        return this.j;
    }

    public String m() {
        return TextUtils.isEmpty(this.f) ? "" : this.f;
    }

    public int n() {
        return this.l;
    }

    public String o() {
        return this.n;
    }

    public int p() {
        return this.i;
    }

    public String q() {
        return this.q;
    }

    public boolean r() {
        return this.p;
    }

    public boolean s() {
        return this.h;
    }

    public String toString() {
        return "MBFailureReason{errorCode=" + this.a + ", errorSubType=" + this.b + ", message='" + this.c + "', cause=" + this.d + ", campaign=" + this.e + ", requestId='" + this.f + "', localRequestId='" + this.g + "', isHeaderBidding=" + this.h + ", typeD=" + this.i + ", reasonD='" + this.j + "', extraMap=" + this.k + ", serverErrorCode=" + this.l + ", errorUrl='" + this.m + "', serverErrorResponse='" + this.n + "', unitId='" + this.q + "', placementId='" + this.r + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void a(d dVar) {
        this.e = dVar;
    }

    public void c(String str) {
        this.m = str;
    }

    public void d(String str) {
        this.o = str;
    }

    public void a(Object obj, Object obj2) {
        if (this.k == null) {
            this.k = new HashMap<>();
        }
        this.k.put(obj, obj2);
    }

    public c(int i, String str) {
        this.a = i;
        if (!TextUtils.isEmpty(str)) {
            a(com.smartdigimkt.q0.b.M, str);
        }
        this.c = str;
        this.b = b.b(i);
    }

    public void h(String str) {
        this.j = str;
    }

    public Object a(Object obj) {
        HashMap<Object, Object> map = this.k;
        if (map != null && map.containsKey(obj)) {
            return this.k.get(obj);
        }
        return null;
    }

    public void a(boolean z) {
        this.p = z;
    }

    public void j(String str) {
        this.n = str;
    }

    public c(int i, int i2, String str) {
        if (!TextUtils.isEmpty(str)) {
            a(com.smartdigimkt.q0.b.M, str);
            this.c = str;
        } else {
            this.c = b.a(i2);
        }
        this.l = i;
        this.b = b.b(i2);
    }

    public d b() {
        return this.e;
    }

    public void b(boolean z) {
        this.h = z;
    }

    public void b(int i) {
        this.b = i;
    }

    public c(int i, Throwable th, d dVar) {
        this.a = i;
        this.d = th;
        this.e = dVar;
        this.b = b.b(i);
    }

    public c(int i, String str, Throwable th, d dVar) {
        this.a = i;
        this.c = str;
        this.d = th;
        this.e = dVar;
        this.b = b.b(i);
    }
}
