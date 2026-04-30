package p044LI1l;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import lILi1lLl.iILLL1;
import p116il1L.AbstractC3393il;

/* JADX INFO: renamed from: LI1丨l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f22395I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f22396IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22397ILil;

    public synchronized Map IL1Iii() {
        return Collections.unmodifiableMap(new HashMap(this.f22396IL1Iii));
    }

    public synchronized void Ilil(Map map) {
        try {
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strILil = ILil((String) entry.getKey());
                if (this.f22396IL1Iii.size() < this.f22397ILil || this.f22396IL1Iii.containsKey(strILil)) {
                    String str = (String) entry.getValue();
                    this.f22396IL1Iii.put(strILil, str == null ? "" : I1I(str, this.f22395I1I));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                iILLL1.m12885lLi1LL().ILL("Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.f22397ILil);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized boolean m1837IL(String str, String str2) {
        String strILil = ILil(str);
        if (this.f22396IL1Iii.size() >= this.f22397ILil && !this.f22396IL1Iii.containsKey(strILil)) {
            iILLL1.m12885lLi1LL().ILL("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f22397ILil);
            return false;
        }
        String strI1I = I1I(str2, this.f22395I1I);
        if (AbstractC3393il.m10666l((String) this.f22396IL1Iii.get(strILil), strI1I)) {
            return false;
        }
        Map map = this.f22396IL1Iii;
        if (str2 == null) {
            strI1I = "";
        }
        map.put(strILil, strI1I);
        return true;
    }

    public static String I1I(String str, int i) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i ? strTrim.substring(0, i) : strTrim;
    }

    public final String ILil(String str) {
        if (str != null) {
            return I1I(str, this.f22395I1I);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public IL(int i, int i2) {
        this.f22397ILil = i;
        this.f22395I1I = i2;
    }
}
