package Il1iLLi;

import p18811.iILLL1;

/* JADX INFO: renamed from: Il1iLLi.丨IiIi, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC1185IiIi extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I {

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public iILLL1 f21671LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public int f21672Ll;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public int f472lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f473ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public char[] f474II;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public long f475i1iIiI;

    public iILLL1 I11L() {
        return this.f21671LLl;
    }

    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo774L111(iILLL1 iilll1) {
        this.f21671LLl = iilll1;
    }

    public boolean LL1IL() {
        if ((this.f475i1iIiI & 36028797018963968L) != 0) {
            return true;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f473ILlLl;
        return (lil == null || (lil.f18424ILlLl & 36028797018963968L) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final boolean m831LlLLL() {
        return (this.f472lilIL & 16) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return this.f474II;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean m832lIII() {
        if ((this.f475i1iIiI & 72057594037927936L) != 0) {
            return true;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f473ILlLl;
        return (lil == null || (lil.f18424ILlLl & 72057594037927936L) == 0) ? false : true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(10);
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14512ILLIi(this.f472lilIL, stringBuffer);
        if ((this.f472lilIL & 33554432) != 0) {
            stringBuffer.append("[unresolved] ");
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f473ILlLl;
        stringBuffer.append(lil != null ? lil.mo580ill() : "<no type>");
        stringBuffer.append(" ");
        char[] cArr = this.f474II;
        stringBuffer.append(cArr != null ? new String(cArr) : "<no name>");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m833l() {
        return (this.f472lilIL & 67108864) != 0;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final boolean m8341() {
        return (this.f475i1iIiI & 2048) != 0;
    }

    public AbstractC1185IiIi(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, iILLL1 iilll1) {
        this.f474II = cArr;
        this.f473ILlLl = lil;
        this.f472lilIL = i;
        this.f21671LLl = iilll1;
        if (lil != null) {
            this.f475i1iIiI = (lil.f18424ILlLl & 128) | this.f475i1iIiI;
        }
    }

    public iILLL1 llliI(AbstractC1188ili abstractC1188ili) {
        return I11L();
    }
}
