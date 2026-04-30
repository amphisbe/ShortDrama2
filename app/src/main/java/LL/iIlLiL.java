package ll;

import LlIII.llI;
import java.util.Arrays;
import java.util.List;
import p186ll.I1I;
import p2841.lI1I1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iIlLiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int[] f31421IL1Iii = null;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f31422ILil;

    public boolean I1I(int i, char[] cArr) {
        return i >= 0 && (i >= cArr.length || I1I.m14213il(cArr[i])) && Arrays.binarySearch(IL1Iii(), i) >= 0;
    }

    public final int[] IL1Iii() {
        if (this.f31421IL1Iii == null) {
            List list = this.f31422ILil;
            if (list != null) {
                int size = list.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    if (this.f31422ILil.get(i2) instanceof lI1I1) {
                        i++;
                    }
                }
                this.f31421IL1Iii = new int[i];
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj = this.f31422ILil.get(i4);
                    if (obj instanceof lI1I1) {
                        lI1I1 li1i1 = (lI1I1) obj;
                        this.f31421IL1Iii[i3] = li1i1.I11li1() + li1i1.m17302ILl();
                        i3++;
                    }
                }
            } else {
                this.f31421IL1Iii = llI.f2055LlIl;
            }
        }
        return this.f31421IL1Iii;
    }

    public boolean ILil(int i) {
        return i >= 0 && Arrays.binarySearch(IL1Iii(), i) >= 0;
    }

    public iIlLiL(List list) {
        this.f31422ILil = list;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m13315IL(int i) {
        int[] iArrIL1Iii = IL1Iii();
        int iBinarySearch = Arrays.binarySearch(iArrIL1Iii, i);
        if (iBinarySearch < 0) {
            return false;
        }
        if (iBinarySearch > 0) {
            System.arraycopy(iArrIL1Iii, 0, iArrIL1Iii, 1, iBinarySearch);
        }
        iArrIL1Iii[0] = -1;
        return true;
    }
}
