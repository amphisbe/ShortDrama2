package Il1iLLi;

import LlIII.L111;
import java.util.Arrays;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: Il1iLLi.il丨iiL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class iliiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static int f21635I1I = 10;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f21636IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public char[][][] f21637ILil = new char[f21635I1I][][];

    public boolean IL1Iii(char[][] cArr) {
        int iBinarySearch = Arrays.binarySearch(this.f21637ILil, 0, this.f21636IL1Iii, cArr, L111.f23146ILil);
        if (iBinarySearch >= 0) {
            return false;
        }
        char[][][] cArr2 = this.f21637ILil;
        int i = this.f21636IL1Iii;
        char[][][] cArr3 = i < cArr2.length ? cArr2 : new char[cArr2.length * 2][][];
        this.f21636IL1Iii = i + 1;
        this.f21637ILil = (char[][][]) L111.I1I(cArr2, cArr3, cArr, -(iBinarySearch + 1), i);
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f21636IL1Iii; i++) {
            sb.append(p046LIIi.ILil.m1960iILilI(this.f21637ILil[i]));
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }
}
