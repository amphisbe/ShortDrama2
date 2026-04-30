package p2841;

import Il1iLLi.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class LlLI1 implements l1Lll {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final LlLI1[] f34232I1I = new LlLI1[0];

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil f34233IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public C38551 f34234ILil;

    public LiL1 I1I() {
        LiL1 liL1Ilil = this.f34234ILil.Ilil(this.f34233IL1Iii.mo568lLi1LL());
        if (liL1Ilil == null) {
            return null;
        }
        return liL1Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public i11LL[] m17423IL() {
        AbstractC3741ILl abstractC3741ILlMo568lLi1LL = this.f34233IL1Iii.mo568lLi1LL();
        if (abstractC3741ILlMo568lLi1LL == null || (abstractC3741ILlMo568lLi1LL.f18424ILlLl & 128) != 0) {
            return iIlL1.f20672IL;
        }
        iILLL1[] iilll1ArrMo567iILLL1 = this.f34233IL1Iii.mo567iILLL1();
        int length = iilll1ArrMo567iILLL1.length;
        i11LL[] i11llArr = length == 0 ? iIlL1.f20672IL : new iIlL1[length];
        int i = 0;
        for (iILLL1 iilll1 : iilll1ArrMo567iILLL1) {
            if (iilll1.f32580I1I != null) {
                i11llArr[i] = this.f34234ILil.I1I(iilll1);
                i++;
            }
        }
        if (i == 0) {
            return iIlL1.f20672IL;
        }
        if (i == length) {
            return i11llArr;
        }
        iIlL1[] iill1Arr = new iIlL1[i];
        System.arraycopy(i11llArr, 0, iill1Arr, 0, i);
        return iill1Arr;
    }

    public LlLI1(ILil iLil, C38551 c38551) {
        if (iLil != null) {
            this.f34233IL1Iii = iLil;
            this.f34234ILil = c38551;
            return;
        }
        throw new IllegalStateException();
    }

    public String toString() {
        LiL1 liL1I1I = I1I();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('@');
        if (liL1I1I != null) {
            stringBuffer.append(liL1I1I.getName());
        }
        stringBuffer.append('(');
        i11LL[] i11llArrM17423IL = m17423IL();
        int length = i11llArrM17423IL.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(i11llArrM17423IL[i].toString());
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }
}
