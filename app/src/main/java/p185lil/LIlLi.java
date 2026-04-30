package p185lil;

import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LIlLi extends I1I {

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public I1IILIIL f17879Lii;

    public LIlLi(char[] cArr, long j, TypeReference typeReference, I1IILIIL i1iiliil, int i) {
        super(cArr, j, typeReference, i);
        this.f17879Lii = i1iiliil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1
    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public boolean mo14123ILI() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        IL1Iii.m14512ILLIi(this.f17849I1l, stringBuffer);
        TypeReference typeReference = this.f17850Ill;
        if (typeReference == null) {
            stringBuffer.append("<no type> ");
        } else {
            typeReference.LLL(0, stringBuffer).append(' ');
        }
        I1IILIIL i1iiliil = this.f17879Lii;
        if (i1iiliil != null) {
            i1iiliil.LLL(i, stringBuffer);
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        stringBuffer.append(this.f17851i1i);
        return stringBuffer;
    }
}
