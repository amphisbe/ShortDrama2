package LlIII;

import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;

/* JADX INFO: renamed from: LlIII.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f23147I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[][] f23148IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public AbstractC3741ILl[] f23149ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f2038IL;

    public Ll1() {
        this(3);
    }

    public Ll1(int i) {
        this.f23147I1I = 0;
        this.f2038IL = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f23148IL1Iii = new char[i2][];
        this.f23149ILil = new AbstractC3741ILl[i2];
    }

    public AbstractC3741ILl I1I(char[] cArr, AbstractC3741ILl abstractC3741ILl) {
        int length = this.f23148IL1Iii.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[][] cArr2 = this.f23148IL1Iii;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f23149ILil[iM1966lIII] = abstractC3741ILl;
                int i = this.f23147I1I + 1;
                this.f23147I1I = i;
                if (i > this.f2038IL) {
                    m2487IL();
                }
                return abstractC3741ILl;
            }
            if (cArr3.length == length2 && p046LIIi.ILil.I11li1(cArr3, cArr)) {
                this.f23149ILil[iM1966lIII] = abstractC3741ILl;
                return abstractC3741ILl;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public AbstractC3741ILl IL1Iii(char[] cArr) {
        int length = this.f23148IL1Iii.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[] cArr2 = this.f23148IL1Iii[iM1966lIII];
            if (cArr2 == null) {
                return null;
            }
            if (cArr2.length == length2 && p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return this.f23149ILil[iM1966lIII];
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public AbstractC3741ILl ILil(char[] cArr, AbstractC3741ILl abstractC3741ILl) {
        int length = this.f23148IL1Iii.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[][] cArr2 = this.f23148IL1Iii;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f23149ILil[iM1966lIII] = abstractC3741ILl;
                int i = this.f23147I1I + 1;
                this.f23147I1I = i;
                if (i > this.f2038IL) {
                    m2487IL();
                }
                return null;
            }
            if (cArr3.length == length2 && p046LIIi.ILil.I11li1(cArr3, cArr)) {
                AbstractC3741ILl[] abstractC3741ILlArr = this.f23149ILil;
                AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArr[iM1966lIII];
                abstractC3741ILlArr[iM1966lIII] = abstractC3741ILl;
                return abstractC3741ILl2;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m2487IL() {
        int i = this.f23147I1I;
        Ll1 ll1 = new Ll1(i >= 100 ? i * 2 : 100);
        int length = this.f23148IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f23148IL1Iii = ll1.f23148IL1Iii;
                this.f23149ILil = ll1.f23149ILil;
                this.f2038IL = ll1.f2038IL;
                return;
            } else {
                char[] cArr = this.f23148IL1Iii[length];
                if (cArr != null) {
                    ll1.I1I(cArr, this.f23149ILil[length]);
                }
            }
        }
    }

    public String toString() {
        int length = this.f23149ILil.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            AbstractC3741ILl abstractC3741ILl = this.f23149ILil[i];
            if (abstractC3741ILl != null) {
                str = String.valueOf(str) + abstractC3741ILl.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }
}
