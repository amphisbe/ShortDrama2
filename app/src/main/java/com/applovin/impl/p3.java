package com.applovin.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class p3 {
    private static final Set c = new HashSet();
    private static final Map d = new HashMap();
    public static final p3 e;
    public static final p3 f;
    public static final p3 g;
    private String a;
    private Set b;

    public enum a {
        SESSION("session"),
        INSTALL("install");

        private final String a;

        public String b() {
            return this.a;
        }

        a(String str) {
            this.a = str;
        }
    }

    public interface b {
        Object a(Object obj);
    }

    public boolean a(Object obj) {
        return obj instanceof p3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        if (!p3Var.a(this)) {
            return false;
        }
        String strA = a();
        String strA2 = p3Var.a();
        if (strA != null ? !strA.equals(strA2) : strA2 != null) {
            return false;
        }
        Set setB = b();
        Set setB2 = p3Var.b();
        return setB != null ? setB.equals(setB2) : setB2 == null;
    }

    static {
        a aVar = a.SESSION;
        e = a("ars", aVar, a.INSTALL);
        f = a(com.smartdigimkt.d2.a.X, aVar);
        g = a("ttdasi_ms", aVar);
    }

    public String a() {
        return this.a;
    }

    public Set b() {
        return this.b;
    }

    public String toString() {
        return this.a;
    }

    private p3(String str, Set set) {
        this.a = str;
        this.b = set;
    }

    private static p3 a(String str, a... aVarArr) {
        Set set = c;
        if (!set.contains(str)) {
            p3 p3Var = new p3(str, new HashSet(Arrays.asList(aVarArr)));
            set.add(str);
            d.put(str, p3Var);
            return p3Var;
        }
        throw new IllegalArgumentException("Key has already been used: " + str);
    }

    public int hashCode() {
        int iHashCode;
        String strA = a();
        int iHashCode2 = 43;
        if (strA == null) {
            iHashCode = 43;
        } else {
            iHashCode = strA.hashCode();
        }
        Set setB = b();
        int i = (iHashCode + 59) * 59;
        if (setB != null) {
            iHashCode2 = setB.hashCode();
        }
        return i + iHashCode2;
    }

    public boolean a(a aVar) {
        return this.b.contains(aVar);
    }

    public static p3 a(String str) {
        return (p3) d.get(str);
    }
}
