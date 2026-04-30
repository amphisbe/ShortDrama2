package p209IlL1ll1;

import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long[] f33144I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Track f33145IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f33146ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f33147Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int[] f19279IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final long f19280IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int[] f19281iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long[] f19282lLi1LL;

    public int IL1Iii(long j) {
        for (int iBinarySearchFloor = Util.binarySearchFloor(this.f19282lLi1LL, j, true, false); iBinarySearchFloor >= 0; iBinarySearchFloor--) {
            if ((this.f19281iILLL1[iBinarySearchFloor] & 1) != 0) {
                return iBinarySearchFloor;
            }
        }
        return -1;
    }

    public int ILil(long j) {
        for (int iBinarySearchCeil = Util.binarySearchCeil(this.f19282lLi1LL, j, true, false); iBinarySearchCeil < this.f19282lLi1LL.length; iBinarySearchCeil++) {
            if ((this.f19281iILLL1[iBinarySearchCeil] & 1) != 0) {
                return iBinarySearchCeil;
            }
        }
        return -1;
    }

    public ILL(Track track, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z;
        boolean z2;
        if (iArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        if (jArr.length == jArr2.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        Assertions.checkArgument(z2);
        Assertions.checkArgument(iArr2.length == jArr2.length);
        this.f33145IL1Iii = track;
        this.f33144I1I = jArr;
        this.f19279IL = iArr;
        this.f33147Ilil = i;
        this.f19282lLi1LL = jArr2;
        this.f19281iILLL1 = iArr2;
        this.f19280IiL = j;
        this.f33146ILil = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }
}
