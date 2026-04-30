package p178lLIL;

import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p185lil.llI11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LlLI1 extends ILL {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILL[] f17577IiL;

    @Override // p178lLIL.ILL
    public void I1I() {
        int length = this.f17577IiL.length;
        for (int i = 0; i < length; i++) {
            this.f17577IiL[i].I1I();
        }
    }

    @Override // p178lLIL.ILL
    public int IL1Iii() {
        int length = this.f17577IiL.length;
        int iIL1Iii = 0;
        for (int i = 0; i < length; i++) {
            iIL1Iii += this.f17577IiL[i].IL1Iii();
        }
        return iIL1Iii;
    }

    @Override // p178lLIL.ILL
    public void ILil() {
        int length = this.f17577IiL.length;
        for (int i = 0; i < length; i++) {
            this.f17577IiL[i].ILil();
        }
    }

    public void Ilil(llI11I lli11i, Annotation[] annotationArr) {
        TypeReference[] typeReferenceArr = lli11i.f32131LIL;
        int length = typeReferenceArr.length;
        this.f17577IiL = new ILL[length];
        int i = 0;
        while (i < length) {
            ILL[] illArr = this.f17577IiL;
            IiL iiL = this.f31759IL1Iii;
            TypeReference typeReference = typeReferenceArr[i];
            illArr[i] = new ILL(iiL, typeReference.f32223LlIILI, typeReference, i == 0 ? annotationArr : null);
            i++;
        }
    }

    @Override // p178lLIL.ILL
    /* JADX INFO: renamed from: I丨L */
    public void mo13699IL() {
        int length = this.f17577IiL.length;
        for (int i = 0; i < length; i++) {
            this.f17577IiL[i].mo13699IL();
        }
    }

    public LlLI1(IiL iiL, Lil lil) {
        super(iiL, lil);
    }
}
