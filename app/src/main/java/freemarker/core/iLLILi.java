package freemarker.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.thinkup.core.common.n.mo;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.iL丨LILi丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class iLLILi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Object f29587I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final iL.I1I f29588IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile boolean f29589ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final IllIli1.Ll1 f29590Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int f14733IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final long f14734IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final long f14735L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final long f14736iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final long f14737lLi1LL;

    /* JADX INFO: renamed from: freemarker.core.iL丨LILi丨$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f29591I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f29592IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f29593ILil;

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (iL1Iii.f29593ILil == this.f29593ILil && iL1Iii.f29592IL1Iii.equals(this.f29592IL1Iii)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f29591I1I;
        }

        public IL1Iii(String str, int i) {
            this.f29592IL1Iii = str;
            this.f29593ILil = i;
            this.f29591I1I = str.hashCode() + (i * 31);
        }
    }

    public static void IL1Iii(String str, long j) throws _TemplateModelException {
        ILil(str, j, false);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long m9575IL(int i) {
        return ((long) i) & 65535;
    }

    static {
        iL.I1I i1iM10239il = iL.I1I.m10239il("freemarker.runtime");
        f29588IL1Iii = i1iM10239il;
        f29589ILil = i1iM10239il.iIi1();
        f29587I1I = new Object();
        f29590Ilil = new IllIli1.Ll1(50, 150);
        f14737lLi1LL = m9575IL(2);
        f14736iILLL1 = m9575IL(8);
        f14734IiL = m9575IL(4);
        f14735L11I = m9575IL(32);
    }

    public static Pattern I1I(String str, int i) throws _TemplateModelException {
        Pattern pattern;
        IL1Iii iL1Iii = new IL1Iii(str, i);
        IllIli1.Ll1 ll1 = f29590Ilil;
        synchronized (ll1) {
            pattern = (Pattern) ll1.get(iL1Iii);
        }
        if (pattern != null) {
            return pattern;
        }
        try {
            Pattern patternCompile = Pattern.compile(str, i);
            synchronized (ll1) {
                ll1.put(iL1Iii, patternCompile);
            }
            return patternCompile;
        } catch (PatternSyntaxException e) {
            throw new _TemplateModelException(e, "Malformed regular expression: ", new Li(e));
        }
    }

    public static void ILil(String str, long j, boolean z) throws _TemplateModelException {
        String str2;
        if (z || f29589ILil) {
            if ((f14736iILLL1 & j) != 0) {
                str2 = "m";
            } else if ((f14735L11I & j) != 0) {
                str2 = CmcdData.STREAMING_FORMAT_SS;
            } else if ((j & f14734IiL) == 0) {
                return;
            } else {
                str2 = "c";
            }
            Object[] objArr = {"?", str, " doesn't support the \"", str2, "\" flag without the \"r\" flag."};
            if (z) {
                throw new _TemplateModelException(objArr);
            }
            Ilil(new C3305ll(objArr).toString());
        }
    }

    public static void Ilil(String str) {
        if (f29589ILil) {
            synchronized (f29587I1I) {
                int i = f14733IL;
                if (i >= 25) {
                    f29589ILil = false;
                    return;
                }
                f14733IL = i + 1;
                String str2 = str + " This will be an error in some later FreeMarker version!";
                if (i + 1 == 25) {
                    str2 = str2 + " [Will not log more regular expression flag problems until restart!]";
                }
                f29588IL1Iii.mo10248l(str2);
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long m9576lLi1LL(String str) {
        long j;
        long j2 = 0;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == 'c') {
                j = f14734IiL;
            } else if (cCharAt == 'f') {
                j = 8589934592L;
            } else if (cCharAt == 'i') {
                j = f14737lLi1LL;
            } else if (cCharAt == 'm') {
                j = f14736iILLL1;
            } else if (cCharAt == 'r') {
                j = 4294967296L;
            } else if (cCharAt != 's') {
                if (f29589ILil) {
                    Ilil("Unrecognized regular expression flag: " + IIi.llI(String.valueOf(cCharAt)) + mo.ono);
                }
            } else {
                j = f14735L11I;
            }
            j2 |= j;
        }
        return j2;
    }
}
