package org.greenrobot.osgi.framework;

import com.thinkup.core.common.n.mo;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: org.greenrobot.osgi.framework.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lIiI implements Comparable {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final lIiI f32843LLL = new lIiI(0, 0, 0);

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public transient String f18906IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f18907L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String f18908LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f18909ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public transient int f18910lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f18911;

    public lIiI(int i, int i2, int i3) {
        this(i, i2, i3, null);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lIiI)) {
            return false;
        }
        lIiI liii = (lIiI) obj;
        return this.f18909ill == liii.f18909ill && this.f18911 == liii.f18911 && this.f18907L11 == liii.f18907L11 && this.f18908LlIl.equals(liii.f18908LlIl);
    }

    public lIiI(int i, int i2, int i3, String str) {
        str = str == null ? "" : str;
        this.f18909ill = i;
        this.f18911 = i2;
        this.f18907L11 = i3;
        this.f18908LlIl = str;
        m15326IL();
    }

    public String I1I() {
        String str = this.f18906IIiI;
        if (str != null) {
            return str;
        }
        int length = this.f18908LlIl.length();
        StringBuilder sb = new StringBuilder(length + 20);
        sb.append(this.f18909ill);
        sb.append(mo.ono);
        sb.append(this.f18911);
        sb.append(mo.ono);
        sb.append(this.f18907L11);
        if (length > 0) {
            sb.append(mo.ono);
            sb.append(this.f18908LlIl);
        }
        String string = sb.toString();
        this.f18906IIiI = string;
        return string;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public int compareTo(lIiI liii) {
        if (liii == this) {
            return 0;
        }
        int i = this.f18909ill - liii.f18909ill;
        if (i != 0) {
            return i;
        }
        int i2 = this.f18911 - liii.f18911;
        if (i2 != 0) {
            return i2;
        }
        int i3 = this.f18907L11 - liii.f18907L11;
        return i3 != 0 ? i3 : this.f18908LlIl.compareTo(liii.f18908LlIl);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15326IL() {
        if (this.f18909ill < 0) {
            throw new IllegalArgumentException("invalid version \"" + I1I() + "\": negative number \"" + this.f18909ill + "\"");
        }
        if (this.f18911 < 0) {
            throw new IllegalArgumentException("invalid version \"" + I1I() + "\": negative number \"" + this.f18911 + "\"");
        }
        if (this.f18907L11 < 0) {
            throw new IllegalArgumentException("invalid version \"" + I1I() + "\": negative number \"" + this.f18907L11 + "\"");
        }
        for (char c : this.f18908LlIl.toCharArray()) {
            if (('A' > c || c > 'Z') && (('a' > c || c > 'z') && !(('0' <= c && c <= '9') || c == '_' || c == '-'))) {
                throw new IllegalArgumentException("invalid version \"" + I1I() + "\": invalid qualifier \"" + this.f18908LlIl + "\"");
            }
        }
    }

    public int hashCode() {
        int i = this.f18910lliiI1;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((((16337 + this.f18909ill) * 31) + this.f18911) * 31) + this.f18907L11) * 31) + this.f18908LlIl.hashCode();
        this.f18910lliiI1 = iHashCode;
        return iHashCode;
    }

    public static int ILil(String str, String str2) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("invalid version \"" + str2 + "\": non-numeric \"" + str + "\"", e);
        }
    }

    public static lIiI Ilil(String str) {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return f32843LLL;
        }
        return new lIiI(strTrim);
    }

    public String toString() {
        return I1I();
    }

    public lIiI(String str) {
        int i;
        try {
            StringTokenizer stringTokenizer = new StringTokenizer(str, mo.ono, true);
            int iILil = ILil(stringTokenizer.nextToken(), str);
            int iILil2 = 0;
            String strNextToken = "";
            if (stringTokenizer.hasMoreTokens()) {
                stringTokenizer.nextToken();
                int iILil3 = ILil(stringTokenizer.nextToken(), str);
                if (stringTokenizer.hasMoreTokens()) {
                    stringTokenizer.nextToken();
                    iILil2 = ILil(stringTokenizer.nextToken(), str);
                    if (stringTokenizer.hasMoreTokens()) {
                        stringTokenizer.nextToken();
                        strNextToken = stringTokenizer.nextToken("");
                        if (stringTokenizer.hasMoreTokens()) {
                            throw new IllegalArgumentException("invalid version \"" + str + "\": invalid format");
                        }
                    }
                }
                i = iILil2;
                iILil2 = iILil3;
            } else {
                i = 0;
            }
            this.f18909ill = iILil;
            this.f18911 = iILil2;
            this.f18907L11 = i;
            this.f18908LlIl = strNextToken;
            m15326IL();
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("invalid version \"" + str + "\": invalid format", e);
        }
    }
}
