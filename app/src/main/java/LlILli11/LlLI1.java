package LlILli11;

import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3737ILl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LlLI1 extends L11I implements InterfaceC3737ILl {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public char[] f2121I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f2122IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f2123ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public char[] f23198LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2124LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f23199i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public char[] f2125iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f23200iIilII1;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f2126lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f2127li11;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3737ILl
    public int getModifiers() {
        if (this.f2123ILLIi == -1) {
            this.f2123ILLIi = m2601ill(6);
        }
        return this.f2123ILLIi;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3737ILl
    public char[] getName() {
        if (!this.f2127li11) {
            int i = this.f2124LlIl;
            if (i != 0) {
                int[] iArr = this.f2150;
                int i2 = iArr[m2601ill((iArr[i] - this.f2148L11) + 1)] - this.f2148L11;
                this.f23198LLL = m2599LlIl(i2 + 3, m2601ill(i2 + 1));
            }
            this.f2127li11 = true;
        }
        return this.f23198LLL;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public char[] m2588l1IIi1() {
        if (!this.f23200iIilII1) {
            int i = this.f2122IIiI;
            if (i != 0) {
                int[] iArr = this.f2150;
                int i2 = iArr[m2601ill((iArr[i] - this.f2148L11) + 1)] - this.f2148L11;
                this.f2125iI1iI = m2599LlIl(i2 + 3, m2601ill(i2 + 1));
            }
            this.f23200iIilII1 = true;
        }
        return this.f2125iI1iI;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (getName() != null) {
            stringBuffer.append(getName());
        }
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (m2588l1IIi1() != null) {
            stringBuffer.append(m2588l1IIi1());
        }
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (m2589() != null) {
            stringBuffer.append(m2589());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public char[] m2589() {
        if (!this.f23199i1) {
            int i = this.f2126lliiI1;
            if (i != 0) {
                int i2 = this.f2150[i] - this.f2148L11;
                this.f2121I1L11L = m2599LlIl(i2 + 3, m2601ill(i2 + 1));
            }
            this.f23199i1 = true;
        }
        return this.f2121I1L11L;
    }

    public LlLI1(byte[] bArr, int[] iArr, int i) {
        super(bArr, iArr, i);
        this.f2124LlIl = -1;
        this.f2122IIiI = -1;
        this.f2126lliiI1 = -1;
        this.f2123ILLIi = -1;
        this.f2124LlIl = m2601ill(0);
        this.f2122IIiI = m2601ill(2);
        this.f2126lliiI1 = m2601ill(4);
    }

    public void LLL() {
        getModifiers();
        getName();
        m2589();
        m2588l1IIi1();
        mo2557IIi();
    }
}
