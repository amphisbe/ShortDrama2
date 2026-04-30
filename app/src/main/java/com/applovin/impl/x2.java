package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class x2 {
    private final String a;
    private final MaxAdFormat b;
    private final Map c;
    private final Map d;
    private final Map e;
    private final h f;

    public boolean a(Object obj) {
        return obj instanceof x2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x2)) {
            return false;
        }
        x2 x2Var = (x2) obj;
        if (!x2Var.a(this)) {
            return false;
        }
        String strB = b();
        String strB2 = x2Var.b();
        if (strB != null ? !strB.equals(strB2) : strB2 != null) {
            return false;
        }
        MaxAdFormat maxAdFormatA = a();
        MaxAdFormat maxAdFormatA2 = x2Var.a();
        if (maxAdFormatA != null ? !maxAdFormatA.equals(maxAdFormatA2) : maxAdFormatA2 != null) {
            return false;
        }
        Map mapE = e();
        Map mapE2 = x2Var.e();
        if (mapE != null ? !mapE.equals(mapE2) : mapE2 != null) {
            return false;
        }
        Map mapD = d();
        Map mapD2 = x2Var.d();
        if (mapD != null ? !mapD.equals(mapD2) : mapD2 != null) {
            return false;
        }
        Map mapC = c();
        Map mapC2 = x2Var.c();
        if (mapC != null ? !mapC.equals(mapC2) : mapC2 != null) {
            return false;
        }
        h hVarF = f();
        h hVarF2 = x2Var.f();
        return hVarF != null ? hVarF.equals(hVarF2) : hVarF2 == null;
    }

    public MaxAdFormat a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public Map c() {
        return this.e;
    }

    public Map d() {
        return this.d;
    }

    public Map e() {
        return this.c;
    }

    public h f() {
        return this.f;
    }

    public String toString() {
        return "MediatedAdRequestParameters(adUnitId=" + b() + ", adFormat=" + a() + ")";
    }

    public x2(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, h hVar) {
        this.a = str;
        this.b = maxAdFormat;
        this.c = map;
        this.d = map2;
        this.e = map3;
        this.f = hVar;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        String strB = b();
        int iHashCode6 = 43;
        if (strB == null) {
            iHashCode = 43;
        } else {
            iHashCode = strB.hashCode();
        }
        MaxAdFormat maxAdFormatA = a();
        int i = (iHashCode + 59) * 59;
        if (maxAdFormatA == null) {
            iHashCode2 = 43;
        } else {
            iHashCode2 = maxAdFormatA.hashCode();
        }
        int i2 = i + iHashCode2;
        Map mapE = e();
        int i3 = i2 * 59;
        if (mapE == null) {
            iHashCode3 = 43;
        } else {
            iHashCode3 = mapE.hashCode();
        }
        int i4 = i3 + iHashCode3;
        Map mapD = d();
        int i5 = i4 * 59;
        if (mapD == null) {
            iHashCode4 = 43;
        } else {
            iHashCode4 = mapD.hashCode();
        }
        int i6 = i5 + iHashCode4;
        Map mapC = c();
        int i7 = i6 * 59;
        if (mapC == null) {
            iHashCode5 = 43;
        } else {
            iHashCode5 = mapC.hashCode();
        }
        int i8 = i7 + iHashCode5;
        h hVarF = f();
        int i9 = i8 * 59;
        if (hVarF != null) {
            iHashCode6 = hVarF.hashCode();
        }
        return i9 + iHashCode6;
    }
}
