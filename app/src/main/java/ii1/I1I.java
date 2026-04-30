package II1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f21187IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f21188ILil;

    public final ILil IL1Iii(int i) {
        if (i >= this.f21188ILil.size()) {
            List list = this.f21188ILil;
            ILil iLilM218iILLL1 = (ILil) list.get(list.size() - 1);
            for (int size = this.f21188ILil.size(); size <= i; size++) {
                IL1Iii iL1Iii = this.f21187IL1Iii;
                iLilM218iILLL1 = iLilM218iILLL1.m218iILLL1(new ILil(iL1Iii, new int[]{1, iL1Iii.I1I((size - 1) + iL1Iii.m212IL())}));
                this.f21188ILil.add(iLilM218iILLL1);
            }
        }
        return (ILil) this.f21188ILil.get(i);
    }

    public void ILil(int[] iArr, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        ILil iLilIL1Iii = IL1Iii(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM216IL = new ILil(this.f21187IL1Iii, iArr2).m217IiL(i, 1).ILil(iLilIL1Iii)[1].m216IL();
        int length2 = i - iArrM216IL.length;
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[length + i2] = 0;
        }
        System.arraycopy(iArrM216IL, 0, iArr, length + length2, iArrM216IL.length);
    }

    public I1I(IL1Iii iL1Iii) {
        this.f21187IL1Iii = iL1Iii;
        ArrayList arrayList = new ArrayList();
        this.f21188ILil = arrayList;
        arrayList.add(new ILil(iL1Iii, new int[]{1}));
    }
}
