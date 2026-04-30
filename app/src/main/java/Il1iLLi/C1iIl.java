package Il1iLLi;

import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;

/* JADX INFO: renamed from: Il1iLLi.丨1丨iIl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C1iIl extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I {

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public char[] f468lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public AbstractC3741ILl f469ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public int f470II;

    public C1iIl(char[][] cArr, int i) {
        this(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR), i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo507llL1ii() {
        return 7;
    }

    public C1iIl(char[][] cArr, AbstractC3741ILl abstractC3741ILl, int i) {
        this(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR), abstractC3741ILl, i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return this.f468lilIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public final int mo605lIlii() {
        return this.f470II;
    }

    public C1iIl(char[] cArr, int i) {
        this.f468lilIL = cArr;
        this.f470II = i;
    }

    public C1iIl(char[] cArr, AbstractC3741ILl abstractC3741ILl, int i) {
        this(cArr, i);
        this.f469ILlLl = abstractC3741ILl;
    }
}
