package freemarker.core;

import freemarker.template.Template;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import li1.IIi;
import org.apache.commons.io.IOUtils;
import p042L1ll.I;

/* JADX INFO: renamed from: freemarker.core.l丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3305ll {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final iL.I1I f14894IiL = iL.I1I.m10239il("freemarker.runtime");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ii111i f29684I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f29685IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object[] f29686ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Object f29687Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f14895IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Template f14896iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object[] f14897lLi1LL;

    /* JADX INFO: renamed from: freemarker.core.l丨l$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public ilI1ILI f29688IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public C3310ILlLl f29689ILil;

        public ILil() {
        }
    }

    public C3305ll(String str) {
        this.f29685IL1Iii = str;
        this.f29686ILil = null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m9793ILl(Object obj) {
        return m9795lIiI(obj, true);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m9794Ll1(Object obj) {
        return m9795lIiI(obj, false);
    }

    public final boolean I1I(ii111i ii111iVar, int i) {
        if (ii111iVar == null || i > 20) {
            return false;
        }
        if ((ii111iVar instanceof LLLlI11) && ((LLLlI11) ii111iVar).lI1I1()) {
            return true;
        }
        int iMo9440iILLl = ii111iVar.mo9440iILLl();
        for (int i2 = 0; i2 < iMo9440iILLl; i2++) {
            Object objMo9441 = ii111iVar.mo9441(i2);
            if ((objMo9441 instanceof ii111i) && I1I((ii111i) objMo9441, i + 1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final C3305ll m9799iILLL1(Object obj) {
        if (obj == null) {
            return this;
        }
        if (this.f29687Ilil == null) {
            this.f29687Ilil = obj;
            return this;
        }
        Object[] objArr = this.f14897lLi1LL;
        if (objArr == null) {
            this.f14897lLi1LL = new Object[]{obj};
            return this;
        }
        int length = objArr.length;
        Object[] objArr2 = new Object[length + 1];
        for (int i = 0; i < length; i++) {
            objArr2[i] = this.f14897lLi1LL[i];
        }
        objArr2[length] = obj;
        this.f14897lLi1LL = objArr2;
        return this;
    }

    public String toString() {
        return ILL(null, true);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m9795lIiI(Object obj, boolean z) {
        if (obj == null) {
            return null;
        }
        return obj instanceof Class ? li1.lL.m13074iILLL1((Class) obj) : ((obj instanceof Method) || (obj instanceof Constructor)) ? I.m1703ILl((Member) obj) : z ? IIi.m13043iiIIi11(obj) : obj.toString();
    }

    public final void IL1Iii(StringBuilder sb, Object[] objArr) {
        Template templateM9610iI1iI = this.f14896iILLL1;
        if (templateM9610iI1iI == null) {
            ii111i ii111iVar = this.f29684I1I;
            templateM9610iI1iI = ii111iVar != null ? ii111iVar.m9610iI1iI() : null;
        }
        for (Object obj : objArr) {
            if (obj instanceof Object[]) {
                IL1Iii(sb, (Object[]) obj);
            } else {
                String strM9793ILl = m9793ILl(obj);
                if (strM9793ILl == null) {
                    strM9793ILl = AbstractJsonLexerKt.NULL;
                }
                if (templateM9610iI1iI == null) {
                    sb.append(strM9793ILl);
                } else if (strM9793ILl.length() <= 4 || strM9793ILl.charAt(0) != '<' || ((strM9793ILl.charAt(1) != '#' && strM9793ILl.charAt(1) != '@' && (strM9793ILl.charAt(1) != '/' || (strM9793ILl.charAt(2) != '#' && strM9793ILl.charAt(2) != '@'))) || strM9793ILl.charAt(strM9793ILl.length() - 1) != '>')) {
                    sb.append(strM9793ILl);
                } else if (templateM9610iI1iI.m9953iIli1() == 2) {
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    sb.append(strM9793ILl.substring(1, strM9793ILl.length() - 1));
                    sb.append(AbstractJsonLexerKt.END_LIST);
                } else {
                    sb.append(strM9793ILl);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String ILL(freemarker.core.LLil1iI r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3305ll.ILL(freemarker.core.LL丨il1iI, boolean):java.lang.String");
    }

    public C3305ll ILil(ii111i ii111iVar) {
        this.f29684I1I = ii111iVar;
        return this;
    }

    public C3305ll Ilil(boolean z) {
        this.f14895IL = z;
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil m9796IL(ilI1ILI ili1ili, ii111i ii111iVar, int i) {
        ILil iLilM9796IL;
        if (i > 50) {
            return null;
        }
        int iMo9440iILLl = ili1ili.mo9440iILLl();
        for (int i2 = 0; i2 < iMo9440iILLl; i2++) {
            Object objMo9441 = ili1ili.mo9441(i2);
            if (objMo9441 == ii111iVar) {
                ILil iLil = new ILil();
                iLil.f29688IL1Iii = ili1ili;
                iLil.f29689ILil = ili1ili.mo9437IIi(i2);
                return iLil;
            }
            if ((objMo9441 instanceof ilI1ILI) && (iLilM9796IL = m9796IL((ilI1ILI) objMo9441, ii111iVar, i + 1)) != null) {
                return iLilM9796IL;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String[] m9800lLi1LL(String str) {
        return IIi.i1(IIi.m13052lliiI1(IIi.m13052lliiI1(str, IOUtils.LINE_SEPARATOR_WINDOWS, IOUtils.LINE_SEPARATOR_UNIX), "\r", IOUtils.LINE_SEPARATOR_UNIX), '\n');
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C3305ll m9801il(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            Object[] objArr2 = this.f14897lLi1LL;
            if (objArr2 == null) {
                this.f14897lLi1LL = objArr;
                return this;
            }
            int length = objArr2.length;
            int length2 = objArr.length;
            Object[] objArr3 = new Object[length + length2];
            for (int i = 0; i < length; i++) {
                objArr3[i] = this.f14897lLi1LL[i];
            }
            for (int i2 = 0; i2 < length2; i2++) {
                objArr3[length + i2] = objArr[i2];
            }
            this.f14897lLi1LL = objArr3;
        }
        return this;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public C3305ll m9797IiL(String str) {
        m9799iILLL1(str);
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public C3305ll m9798L11I(Object... objArr) {
        m9799iILLL1(objArr);
        return this;
    }

    public C3305ll(Object... objArr) {
        this.f29686ILil = objArr;
        this.f29685IL1Iii = null;
    }
}
