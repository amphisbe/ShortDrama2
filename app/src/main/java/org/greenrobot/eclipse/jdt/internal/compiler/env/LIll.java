package org.greenrobot.eclipse.jdt.internal.compiler.env;

import java.util.Arrays;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LIll {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public iILLl[] f32385I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Lil f32386IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lIlii f32387ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public IL1Iii f32388Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public AbstractC3741ILl f18331IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f18332IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL f18333iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public char[] f18334lLi1LL;

    public LIll(Lil lil, IL1Iii iL1Iii, char[] cArr) {
        this.f32386IL1Iii = lil;
        this.f32388Ilil = iL1Iii;
        this.f18334lLi1LL = cArr;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m14696IiL(LIll lIll) {
        IL1Iii iL1Iii;
        if (lIll == null || (iL1Iii = this.f32388Ilil) == null) {
            return true;
        }
        return lIll.f32388Ilil != null && iL1Iii.IL1Iii() < lIll.f32388Ilil.IL1Iii();
    }

    public lIlii I1I() {
        return this.f32387ILil;
    }

    public IL1Iii IL1Iii() {
        return this.f32388Ilil;
    }

    public boolean ILL() {
        return this.f18331IL != null;
    }

    public Lil ILil() {
        return this.f32386IL1Iii;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m14694ILl(Lil lil) {
        this.f32386IL1Iii = lil;
    }

    public AbstractC3741ILl Ilil() {
        return this.f18331IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m14695IL() {
        return this.f18332IiL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m14697Ll1() {
        return this.f32385I1I != null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m14698L11I() {
        return this.f32386IL1Iii != null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m14699iILLL1() {
        IL1Iii iL1Iii = this.f32388Ilil;
        return iL1Iii != null && iL1Iii.ILil();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public char[] m14700lIiI() {
        return this.f18334lLi1LL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLl[] m14701lLi1LL() {
        return this.f32385I1I;
    }

    public String toString() {
        String string;
        Lil lil = this.f32386IL1Iii;
        string = "";
        if (lil != null) {
            char[] fileName = lil.getFileName();
            string = "IBinaryType " + (fileName != null ? new String(fileName) : "");
        }
        if (this.f32387ILil != null) {
            string = "ICompilationUnit " + this.f32387ILil.toString();
        }
        iILLl[] iilllArr = this.f32385I1I;
        if (iilllArr != null) {
            string = Arrays.toString(iilllArr);
        }
        if (this.f32388Ilil != null) {
            string = String.valueOf(string) + " " + this.f32388Ilil.toString();
        }
        if (this.f18332IiL != null) {
            string = String.valueOf(string) + " extPath=" + this.f18332IiL.toString();
        }
        if (this.f18334lLi1LL == null) {
            return string;
        }
        return String.valueOf(string) + " module=" + String.valueOf(this.f18334lLi1LL);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m14702il() {
        return this.f32387ILil != null;
    }

    public LIll(lIlii lilii, IL1Iii iL1Iii) {
        this(lilii, iL1Iii, lilii.mo2805l());
    }

    public LIll(lIlii lilii, IL1Iii iL1Iii, char[] cArr) {
        this.f32387ILil = lilii;
        this.f32388Ilil = iL1Iii;
        this.f18334lLi1LL = cArr;
    }

    public LIll(iILLl[] iilllArr, IL1Iii iL1Iii, String str, char[] cArr) {
        this.f32385I1I = iilllArr;
        this.f32388Ilil = iL1Iii;
        this.f18332IiL = str;
        this.f18334lLi1LL = cArr;
    }

    public LIll(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        this.f18331IL = abstractC3741ILl;
        this.f18333iILLL1 = ill;
    }
}
