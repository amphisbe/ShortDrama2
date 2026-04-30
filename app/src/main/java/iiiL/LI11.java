package iiiL;

import java.util.Arrays;
import org.greenrobot.eclipse.jdt.internal.core.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class LI11 extends llL1ii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Object[] f15568IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.llI f15569L11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public volatile org.greenrobot.eclipse.jdt.core.I11L[] f15571 = org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f15570LlIl = false;

    public void LiL1(org.greenrobot.eclipse.jdt.core.I11L[] i11lArr) {
        if (i11lArr.length <= 0) {
            i11lArr = org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
        }
        this.f15571 = i11lArr;
    }

    public void ill1LI1l(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArr = this.f15571;
        int length = i11lArr.length;
        if (length == 0) {
            this.f15571 = new org.greenrobot.eclipse.jdt.core.I11L[]{i11l};
            return;
        }
        for (org.greenrobot.eclipse.jdt.core.I11L i11l2 : i11lArr) {
            if (i11l2.equals(i11l)) {
                return;
            }
        }
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArr2 = new org.greenrobot.eclipse.jdt.core.I11L[1 + length];
        System.arraycopy(i11lArr, 0, i11lArr2, 0, length);
        i11lArr2[length] = i11l;
        this.f15571 = i11lArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.llL1ii
    public org.greenrobot.eclipse.jdt.core.I11L[] I1IILIIL() {
        return this.f15571;
    }

    public void LL(org.greenrobot.eclipse.jdt.core.llI lli2) {
        this.f15569L11 = lli2;
    }

    public void Liil1L1l(boolean z) {
        this.f15570LlIl = z;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m10365iIl1il(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArr = this.f15571;
        int length = i11lArr.length;
        for (int i = 0; i < length; i++) {
            if (i11lArr[i].equals(i11l)) {
                if (length == 1) {
                    this.f15571 = org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
                    return;
                }
                int i2 = length - 1;
                org.greenrobot.eclipse.jdt.core.I11L[] i11lArr2 = new org.greenrobot.eclipse.jdt.core.I11L[i2];
                System.arraycopy(i11lArr, 0, i11lArr2, 0, i);
                if (i < i2) {
                    System.arraycopy(i11lArr, i + 1, i11lArr2, i, i2 - i);
                }
                this.f15571 = i11lArr2;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m10366i1I1I1l(Object[] objArr) {
        this.f15568IIiI = objArr;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.llI m10367lIIiIlL() {
        return this.f15569L11;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("isStructureKnown=");
        sb.append(this.f15570LlIl);
        sb.append(", ");
        if (this.f15569L11 != null) {
            sb.append("module=");
            sb.append(this.f15569L11);
            sb.append(", ");
        }
        if (this.f15571 != null) {
            sb.append("children=");
            sb.append(Arrays.toString(this.f15571));
            sb.append(", ");
        }
        if (this.f15568IIiI != null) {
            sb.append("nonJavaResources=");
            sb.append(Arrays.toString(this.f15568IIiI));
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean m10368i11LL() {
        return this.f15570LlIl;
    }
}
