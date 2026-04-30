package Il1iLLi;

import org.apache.commons.io.FilenameUtils;
import p185lil.IIi;

/* JADX INFO: renamed from: Il1iLLi.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L111 extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I {

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I f21574LLl;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public char[][] f386lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public boolean f387ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public IIi f388II;

    public boolean I11L() {
        IIi iIi = this.f388II;
        return iIi != null && iIi.m14099iiIIi11();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return this.f387ILlLl ? p046LIIi.ILil.m1954Ll1(p046LIIi.ILil.Lil(this.f386lilIL, FilenameUtils.EXTENSION_SEPARATOR), ".*".toCharArray()) : p046LIIi.ILil.Lil(this.f386lilIL, FilenameUtils.EXTENSION_SEPARATOR);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo507llL1ii() {
        return 32;
    }

    public String toString() {
        return "import : " + new String(iIi1());
    }

    public L111(char[][] cArr, boolean z, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i, IIi iIi) {
        this.f386lilIL = cArr;
        this.f387ILlLl = z;
        this.f21574LLl = i1i;
        this.f388II = iIi;
    }
}
