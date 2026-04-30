package lLL;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.IIiI;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p185lil.lI1I1;

/* JADX INFO: renamed from: lLL.lIIiIlL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lIIiIlL extends AbstractC36581 {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public IIiI[] f16971Ill;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public AbstractC1185IiIi[] f31145LIL;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public i11LL f31146Ll11LL11;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f16972i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public lI1I1[] f16973iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int[] f31147l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public IL1Iii[] f16974I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public int f16975Lii;

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public void mo12987LIll(AbstractC1188ili abstractC1188ili, ILL ill, int i, iIl1il iil1il) {
        if (i == 2) {
            super.mo12987LIll(abstractC1188ili, ill, i, iil1il);
        } else {
            m13000IIiI(null, ill, 16, iil1il);
        }
    }

    @Override // lLL.i11LL
    public boolean iIi1(ILL ill, Lil lil, iIl1il iil1il, int i, Lil lil2, int i2) {
        if (i != 1 && ((this.f31150I1LI11 & 1) == 0 || i == 2)) {
            return false;
        }
        m13009L1l(lil, lil2, this.f16975Lii);
        m13000IIiI(ill.IL1(), ill, i2, iil1il);
        return true;
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public void mo12995(lI1I1 li1i1) {
        for (int i = 0; i < this.f16972i1i; i++) {
            lI1I1[] li1i1Arr = this.f16973iI1II;
            if (li1i1Arr[i] == li1i1) {
                li1i1Arr[i] = null;
                this.f31145LIL[i] = null;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m13000IIiI(IIiI iIiI, IL1Iii iL1Iii, int i, iIl1il iil1il) {
        int i2 = this.f16975Lii;
        if (i2 == 0) {
            this.f16971Ill = new IIiI[5];
            this.f16974I1IlL = new IL1Iii[5];
            this.f31147l11IL = new int[5];
        } else {
            IIiI[] iIiIArr = this.f16971Ill;
            if (i2 == iIiIArr.length) {
                int i3 = i2 * 2;
                IIiI[] iIiIArr2 = new IIiI[i3];
                this.f16971Ill = iIiIArr2;
                System.arraycopy(iIiIArr, 0, iIiIArr2, 0, i2);
                IL1Iii[] iL1IiiArr = this.f16974I1IlL;
                IL1Iii[] iL1IiiArr2 = new IL1Iii[i3];
                this.f16974I1IlL = iL1IiiArr2;
                System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, this.f16975Lii);
                int[] iArr = this.f31147l11IL;
                int[] iArr2 = new int[i3];
                this.f31147l11IL = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, this.f16975Lii);
            }
        }
        IIiI[] iIiIArr3 = this.f16971Ill;
        int i4 = this.f16975Lii;
        iIiIArr3[i4] = iIiI;
        this.f16974I1IlL[i4] = iL1Iii;
        int[] iArr3 = this.f31147l11IL;
        this.f16975Lii = i4 + 1;
        iArr3[i4] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x020e A[LOOP:1: B:114:0x020b->B:116:0x020e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13001LlIl(lLL.iIl1il r25, Il1iLLi.C1187il r26) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lLL.lIIiIlL.m13001LlIl(lLL.iIl1il丨, Il1iLLi.丨il):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0135  */
    @Override // lLL.i11LL
    /* JADX INFO: renamed from: il丨l丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo12990ill(Il1iLLi.AbstractC1188ili r17, Il1iLLi.IIiI r18, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii r19, int r20, lLL.iIl1il r21) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lLL.lIIiIlL.mo12990ill(Il1iLLi.丨ili丨, Il1iLLi.IIi丨丨I, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, int, lLL.iIl1il丨):void");
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: lI丨lii */
    public String mo12941lIlii() {
        StringBuffer stringBuffer = new StringBuffer("Finally flow context");
        stringBuffer.append("[finalAssignments count - ");
        stringBuffer.append(this.f16972i1i);
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        stringBuffer.append("[nullReferences count - ");
        stringBuffer.append(this.f16975Lii);
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        return stringBuffer.toString();
    }

    @Override // lLL.i11LL
    /* JADX INFO: renamed from: 丨丨 */
    public boolean mo12993(AbstractC1185IiIi abstractC1185IiIi, lI1I1 li1i1) {
        int i = this.f16972i1i;
        if (i == 0) {
            this.f16973iI1II = new lI1I1[5];
            this.f31145LIL = new AbstractC1185IiIi[5];
        } else {
            lI1I1[] li1i1Arr = this.f16973iI1II;
            if (i == li1i1Arr.length) {
                lI1I1[] li1i1Arr2 = new lI1I1[i * 2];
                this.f16973iI1II = li1i1Arr2;
                System.arraycopy(li1i1Arr, 0, li1i1Arr2, 0, i);
            }
            AbstractC1185IiIi[] abstractC1185IiIiArr = this.f31145LIL;
            int i2 = this.f16972i1i;
            AbstractC1185IiIi[] abstractC1185IiIiArr2 = new AbstractC1185IiIi[i2 * 2];
            this.f31145LIL = abstractC1185IiIiArr2;
            System.arraycopy(abstractC1185IiIiArr, 0, abstractC1185IiIiArr2, 0, i2);
        }
        lI1I1[] li1i1Arr3 = this.f16973iI1II;
        int i3 = this.f16972i1i;
        li1i1Arr3[i3] = li1i1;
        AbstractC1185IiIi[] abstractC1185IiIiArr3 = this.f31145LIL;
        this.f16972i1i = i3 + 1;
        abstractC1185IiIiArr3[i3] = abstractC1185IiIi;
        return true;
    }

    public lIIiIlL(i11LL i11ll, IL1Iii iL1Iii, l1Lll l1lll) {
        super(i11ll, iL1Iii);
        this.f31146Ll11LL11 = l1lll;
    }
}
