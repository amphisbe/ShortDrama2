package p259llii;

import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL;
import p185lil.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Lil extends llliI {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f33839ILL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IiL[] f20129IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I11li1 f20130Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f20131L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f20132lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20133il;

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo16541L111(int i, int i2) {
        I11li1 i11li1 = this.f20130Ll1;
        if (i11li1.f31997liliiL1 == 0) {
            i11li1.f31997liliiL1 = i2;
            i11li1.f31992I1LI11 = i2;
        }
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC3813il mo16543L11I(L111 l111, int i) {
        if (!this.f20132lIiI && (l111 instanceof ILL)) {
            ILL ill = (ILL) l111;
            if (ill.mo14528iLI()) {
                this.f20132lIiI = true;
                I11li1 i11li1 = this.f20130Ll1;
                i11li1.f31996ii1IlLLL = ill;
                int i2 = l111.f32218ILiL;
                i11li1.f31997liliiL1 = i2;
                i11li1.f31992I1LI11 = i2;
                return this;
            }
        }
        return super.mo16543L11I(l111, i);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨lLLL */
    public AbstractC3813il mo16544LlLLL(int i, int i2) {
        I11li1 i11li1 = this.f20130Ll1;
        if (i11li1.f31997liliiL1 == 0) {
            TypeReference typeReference = i11li1.f17850Ill;
            if (((typeReference instanceof lLi1LL) || (typeReference instanceof iILLL1)) && !this.f20132lIiI) {
                this.f33924ILil++;
                return null;
            }
        }
        mo16541L111(i - 1, i2 - 1);
        return this.f33923IL1Iii.mo16544LlLLL(i, i2);
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        mo16606LLlI1(0, new HashSet());
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return this.f20130Ll1;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        return String.valueOf(I11li1(i)) + "Recovered local variable:\n" + ((Object) this.f20130Ll1.LLL(i + 1, new StringBuffer(10)));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m16605(IiL[] iiLArr, int i, int i2, int i3) {
        if (i > 0) {
            Annotation[] annotationArr = this.f20130Ll1.f31994LIL;
            if (annotationArr != null) {
                this.f20129IiL = new IiL[i];
                this.f20131L11I = 0;
                for (int i4 = 0; i4 < i; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= annotationArr.length) {
                            IiL[] iiLArr2 = this.f20129IiL;
                            int i6 = this.f20131L11I;
                            this.f20131L11I = i6 + 1;
                            iiLArr2[i6] = iiLArr[i4];
                            break;
                        }
                        if (iiLArr[i4].f20047Ll1 == annotationArr[i5]) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            } else {
                this.f20129IiL = iiLArr;
                this.f20131L11I = i;
            }
        }
        if (i2 != 0) {
            this.f20133il = i2;
            this.f33839ILL = i3;
        }
    }

    @Override // p259llii.llliI
    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public L111 mo16606LLlI1(int i, Set set) {
        int i2 = this.f20133il;
        if (i2 != 0) {
            I11li1 i11li1 = this.f20130Ll1;
            i11li1.f17849I1l = i2 | i11li1.f17849I1l;
            int i3 = this.f33839ILL;
            if (i3 < i11li1.f31993LIIiL) {
                i11li1.f31993LIIiL = i3;
            }
        }
        int i4 = this.f20131L11I;
        if (i4 > 0) {
            Annotation[] annotationArr = this.f20130Ll1.f31994LIL;
            int length = annotationArr == null ? 0 : annotationArr.length;
            Annotation[] annotationArr2 = new Annotation[length + i4];
            if (length > 0) {
                System.arraycopy(annotationArr, 0, annotationArr2, i4, length);
            }
            for (int i5 = 0; i5 < this.f20131L11I; i5++) {
                annotationArr2[i5] = this.f20129IiL[i5].llI();
            }
            I11li1 i11li12 = this.f20130Ll1;
            i11li12.f31994LIL = annotationArr2;
            int i6 = this.f20129IiL[0].f20047Ll1.f32219ilIlIiI;
            if (i6 < i11li12.f31993LIIiL) {
                i11li12.f31993LIIiL = i6;
            }
        }
        return this.f20130Ll1;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f33924ILil = i4;
            if (i4 == 0) {
                this.f20132lIiI = true;
                return this;
            }
        } else {
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            if (abstractC3813il != null) {
                return abstractC3813il.mo165481(i, i2);
            }
        }
        return this;
    }

    public Lil(I11li1 i11li1, AbstractC3813il abstractC3813il, int i) {
        boolean z;
        super(i11li1, abstractC3813il, i);
        this.f20130Ll1 = i11li1;
        if (i11li1.f31996ii1IlLLL != null) {
            z = true;
        } else {
            z = false;
        }
        this.f20132lIiI = z;
    }
}
