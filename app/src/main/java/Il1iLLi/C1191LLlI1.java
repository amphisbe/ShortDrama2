package Il1iLLi;

import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import p185lil.IIi;

/* JADX INFO: renamed from: Il1iLLi.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1191LLlI1 extends L111 {

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public AbstractC3741ILl f21706Ll;

    public C1191LLlI1(char[][] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i, AbstractC3741ILl abstractC3741ILl, IIi iIi) {
        super(cArr, false, i1i, iIi);
        this.f21706Ll = abstractC3741ILl;
    }

    @Override // Il1iLLi.L111, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return p046LIIi.ILil.Lil(this.f386lilIL, FilenameUtils.EXTENSION_SEPARATOR);
    }

    @Override // Il1iLLi.L111
    public String toString() {
        return "method import : " + new String(iIi1());
    }
}
