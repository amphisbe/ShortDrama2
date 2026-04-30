package p178lLIL;

import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILL extends AbstractC3702ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int[] f31744I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Lil f31745Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17535IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Annotation[] f17536iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public TypeReference f17537lLi1LL;

    public ILL(IiL iiL, Lil lil, TypeReference typeReference, Annotation[] annotationArr) {
        super(iiL);
        this.f31744I1I = new int[]{-1, -1};
        this.f17535IL = 0;
        this.f31745Ilil = lil;
        this.f17537lLi1LL = typeReference;
        this.f17536iILLL1 = annotationArr;
    }

    public void I1I() {
        int i = this.f31759IL1Iii.f31764I11L;
        int[] iArr = this.f31744I1I;
        int i2 = this.f17535IL;
        if (iArr[i2 - 1] == i) {
            this.f17535IL = i2 - 1;
        } else {
            this.f17535IL = i2 + 1;
            iArr[i2] = i;
        }
    }

    public int IL1Iii() {
        return this.f17535IL;
    }

    public void ILil() {
        this.f31759IL1Iii.m13844LLi1(this);
        this.f31760ILil = this.f31759IL1Iii.l11();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo13699IL() {
        int i = this.f31759IL1Iii.f31764I11L;
        int i2 = this.f17535IL;
        if (i2 > 0 && this.f31744I1I[i2 - 1] == i) {
            this.f17535IL = i2 - 1;
            return;
        }
        int[] iArr = this.f31744I1I;
        int length = iArr.length;
        if (i2 == length) {
            int[] iArr2 = new int[length * 2];
            this.f31744I1I = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, length);
        }
        int[] iArr3 = this.f31744I1I;
        int i3 = this.f17535IL;
        this.f17535IL = i3 + 1;
        iArr3[i3] = i;
    }

    public String toString() {
        char[] cArrIIi1;
        int i;
        String name = getClass().getName();
        StringBuffer stringBuffer = new StringBuffer(name.substring(name.lastIndexOf(46) + 1));
        stringBuffer.append('@');
        stringBuffer.append(Integer.toHexString(hashCode()));
        stringBuffer.append("(type=");
        Lil lil = this.f31745Ilil;
        if (lil == null) {
            cArrIIi1 = ILil.f22451IL1Iii;
        } else {
            cArrIIi1 = lil.iIi1();
        }
        stringBuffer.append(cArrIIi1);
        stringBuffer.append(", position=");
        stringBuffer.append(this.f31760ILil);
        stringBuffer.append(", ranges = ");
        if (this.f17535IL == 0) {
            stringBuffer.append("[]");
        } else {
            int i2 = 0;
            while (true) {
                i = this.f17535IL;
                if (i2 >= i) {
                    break;
                }
                if ((i2 & 1) == 0) {
                    stringBuffer.append("[");
                    stringBuffer.append(this.f31744I1I[i2]);
                } else {
                    stringBuffer.append(",");
                    stringBuffer.append(this.f31744I1I[i2]);
                    stringBuffer.append("]");
                }
                i2++;
            }
            if ((i & 1) == 1) {
                stringBuffer.append(",?]");
            }
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public ILL(IiL iiL, Lil lil) {
        super(iiL);
        this.f31744I1I = new int[]{-1, -1};
        this.f17535IL = 0;
        this.f31745Ilil = lil;
    }
}
