package p165lil;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p041L1.I1I;
import p041L1.iILLL1;

/* JADX INFO: renamed from: li丨l.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IIiI {

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final boolean f17194lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final boolean f17195il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f31334I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f31335IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f31336ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f31337Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f17196IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long f17197IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f17198iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f17199lLi1LL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IIiI f17193L11I = new IIiI("", "");

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Map f31333ILL = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final Map f17192Ll1 = Collections.synchronizedMap(new HashMap());

    public IIiI(String str, Object obj) {
        this(str, obj, null);
    }

    static {
        boolean zIL1Iii = I1I.Ilil().IL1Iii("org.eclipse.core.runtime/perf", false);
        f17195il = zIL1Iii;
        f17194lIiI = I1I.Ilil().IL1Iii("org.eclipse.core.runtime/perf/success", zIL1Iii);
    }

    public IIiI(String str, Object obj, String str2) {
        this.f17196IL = -1L;
        this.f17198iILLL1 = 0;
        this.f17197IiL = 0L;
        this.f31337Ilil = str;
        this.f31335IL1Iii = obj instanceof String ? (String) obj : obj.getClass().getName();
        this.f31336ILil = I1I.Ilil().ILil(obj);
        this.f31334I1I = str2;
    }

    public static IIiI Ilil(String str, Object obj) {
        if (!f17195il || str == null || obj == null) {
            return f17193L11I;
        }
        IIiI iIiI = new IIiI(str, obj);
        if (!f17194lIiI) {
            return iIiI;
        }
        Map map = f31333ILL;
        IIiI iIiI2 = (IIiI) map.get(iIiI);
        if (iIiI2 != null) {
            return iIiI2;
        }
        map.put(iIiI, iIiI);
        return iIiI;
    }

    public void I1I() {
        if (!f17195il || this.f17196IL == -1) {
            return;
        }
        IL1Iii(System.currentTimeMillis() - this.f17196IL, this.f31334I1I);
        this.f17196IL = -1L;
    }

    public void IL1Iii(long j, String str) {
        if (f17195il) {
            this.f17198iILLL1++;
            this.f17197IiL += j;
            if (j > m13210lLi1LL(this.f31337Ilil)) {
                iILLL1.i1iL1(ILil(str, j), this.f31336ILil, j);
            }
            if (f17194lIiI) {
                iILLL1.IlILI(this);
            }
        }
    }

    public final IIiI ILil(String str, long j) {
        IIiI iIiI = new IIiI(this.f31337Ilil, this.f31335IL1Iii, str);
        Map map = f31333ILL;
        IIiI iIiI2 = (IIiI) map.get(iIiI);
        if (iIiI2 == null) {
            map.put(iIiI, iIiI);
        } else {
            iIiI = iIiI2;
        }
        iIiI.f17199lLi1LL = true;
        iIiI.f17198iILLL1++;
        iIiI.f17197IiL += j;
        return iIiI;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m13207IL() {
        return this.f31335IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m13208IiL(String str) {
        if (f17195il) {
            this.f31334I1I = str;
            this.f17196IL = System.currentTimeMillis();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IIiI)) {
            return false;
        }
        IIiI iIiI = (IIiI) obj;
        return this.f31337Ilil.equals(iIiI.f31337Ilil) && m13207IL().equals(iIiI.m13207IL()) && Objects.equals(this.f31334I1I, iIiI.f31334I1I);
    }

    public int hashCode() {
        int iHashCode = (this.f31337Ilil.hashCode() * 37) + m13207IL().hashCode();
        String str = this.f31334I1I;
        return str != null ? (iHashCode * 37) + str.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13209iILLL1() {
        if (f17195il) {
            m13208IiL(null);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long m13210lLi1LL(String str) {
        Long lValueOf = (Long) f17192Ll1.get(str);
        if (lValueOf == null) {
            String strM1680iILLL1 = I1I.Ilil().m1680iILLL1(str);
            if (strM1680iILLL1 != null) {
                try {
                    lValueOf = Long.valueOf(strM1680iILLL1);
                } catch (NumberFormatException unused) {
                }
            }
            if (lValueOf == null) {
                lValueOf = Long.MAX_VALUE;
            }
            f17192Ll1.put(str, lValueOf);
        }
        return lValueOf.longValue();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PerformanceStats(");
        sb.append(this.f31337Ilil);
        sb.append(AbstractJsonLexerKt.COMMA);
        sb.append(this.f31335IL1Iii);
        if (this.f31334I1I != null) {
            sb.append(AbstractJsonLexerKt.COMMA);
            sb.append(this.f31334I1I);
        }
        sb.append(')');
        return sb.toString();
    }
}
