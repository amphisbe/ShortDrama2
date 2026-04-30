package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class g3 {
    private final String a;
    private final MaxAdFormat b;

    public boolean a(Object obj) {
        return obj instanceof g3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        if (!g3Var.a(this)) {
            return false;
        }
        String strB = b();
        String strB2 = g3Var.b();
        if (strB != null ? !strB.equals(strB2) : strB2 != null) {
            return false;
        }
        MaxAdFormat maxAdFormatA = a();
        MaxAdFormat maxAdFormatA2 = g3Var.a();
        return maxAdFormatA != null ? maxAdFormatA.equals(maxAdFormatA2) : maxAdFormatA2 == null;
    }

    public MaxAdFormat a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return this.a + "-" + this.b.getLabel();
    }

    public g3(String str, MaxAdFormat maxAdFormat) {
        this.a = str;
        this.b = maxAdFormat;
    }

    public static g3 a(String str) {
        String[] strArrSplit = str.split("-");
        return new g3(strArrSplit[0], MaxAdFormat.formatFromString(strArrSplit[1]));
    }

    public int hashCode() {
        int iHashCode;
        String strB = b();
        int iHashCode2 = 43;
        if (strB == null) {
            iHashCode = 43;
        } else {
            iHashCode = strB.hashCode();
        }
        MaxAdFormat maxAdFormatA = a();
        int i = (iHashCode + 59) * 59;
        if (maxAdFormatA != null) {
            iHashCode2 = maxAdFormatA.hashCode();
        }
        return i + iHashCode2;
    }
}
