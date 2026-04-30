package p272IiI1l;

import ili.lLi1LL;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p165lil.LlLLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static int f34002Ilil = 0;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final int[][] f20357iILLL1 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 0);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int f20358lLi1LL = -1;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int[][] f34004IL1Iii = f20357iILLL1;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayList f34005ILil = new ArrayList();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ArrayList f34003I1I = new ArrayList();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f20359IL = false;

    public void I1I(Thread thread, lLi1LL lli1ll) {
        int iIL1Iii = IL1Iii(lli1ll, true);
        int iILil = ILil(thread, true);
        if (this.f20359IL) {
            m17060lLi1LL();
        }
        int[] iArr = this.f34004IL1Iii[iILil];
        if (iArr[iIL1Iii] == f20358lLi1LL) {
            iArr[iIL1Iii] = f34002Ilil;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(lli1ll);
        int[] iArr2 = this.f34004IL1Iii[iILil];
        iArr2[iIL1Iii] = iArr2[iIL1Iii] + 1;
        for (int i = 0; i < 2; i++) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                lLi1LL lli1ll2 = (lLi1LL) arrayList.get(i2);
                for (int i3 = 0; i3 < this.f34005ILil.size(); i3++) {
                    lLi1LL lli1ll3 = (lLi1LL) this.f34005ILil.get(i3);
                    if (lli1ll2.mo10695IiL(lli1ll3) && !arrayList.contains(lli1ll3)) {
                        arrayList.add(lli1ll3);
                        int[] iArr3 = this.f34004IL1Iii[iILil];
                        iArr3[i3] = iArr3[i3] + 1;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m17058IL(Thread thread, lLi1LL lli1ll) {
        int iIL1Iii = IL1Iii(lli1ll, false);
        int iILil = ILil(thread, false);
        if (iILil < 0) {
            if (llL1ii.f20385lIlii) {
                System.out.println("[lockReleasedCompletely] Lock " + lli1ll + " was already released by thread " + thread.getName());
                return;
            }
            return;
        }
        if (iIL1Iii < 0) {
            if (llL1ii.f20385lIlii) {
                System.out.println("[lockReleasedCompletely] Thread " + thread.getName() + " already released lock " + lli1ll);
                return;
            }
            return;
        }
        for (int i = 0; i < this.f34004IL1Iii[iILil].length; i++) {
            this.f34005ILil.get(i);
            int[] iArr = this.f34004IL1Iii[iILil];
            int i2 = iArr[i];
            int i3 = f34002Ilil;
            if (i2 > i3) {
                iArr[i] = i3;
            }
        }
        Ilil(iILil, lli1ll);
    }

    public final int IL1Iii(lLi1LL lli1ll, boolean z) {
        int iIndexOf = this.f34005ILil.indexOf(lli1ll);
        if (iIndexOf >= 0 || !z) {
            return iIndexOf;
        }
        this.f34005ILil.add(lli1ll);
        this.f20359IL = true;
        return this.f34005ILil.size() - 1;
    }

    public final int ILil(Thread thread, boolean z) {
        int iIndexOf = this.f34003I1I.indexOf(thread);
        if (iIndexOf >= 0 || !z) {
            return iIndexOf;
        }
        this.f34003I1I.add(thread);
        this.f20359IL = true;
        return this.f34003I1I.size() - 1;
    }

    public final void Ilil(int i, lLi1LL lli1ll) {
        boolean z;
        int size = this.f34005ILil.size();
        boolean[] zArr = new boolean[size];
        for (int i2 = 0; i2 < size; i2++) {
            if (!lli1ll.mo10695IiL((lLi1LL) this.f34005ILil.get(i2))) {
                this.f34005ILil.get(i2);
            }
            zArr[i2] = true;
        }
        int i3 = 0;
        while (true) {
            int[] iArr = this.f34004IL1Iii[i];
            if (i3 >= iArr.length) {
                z = true;
                break;
            } else {
                if (iArr[i3] != f34002Ilil) {
                    z = false;
                    break;
                }
                i3++;
            }
        }
        int i4 = 0;
        for (int i5 = size - 1; i5 >= 0; i5--) {
            int[][] iArr2 = this.f34004IL1Iii;
            int length = iArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                int[] iArr3 = iArr2[i6];
                if (zArr[i5] && iArr3[i5] != f34002Ilil) {
                    zArr[i5] = false;
                    break;
                }
                i6++;
            }
            if (zArr[i5]) {
                this.f34005ILil.remove(i5);
                i4++;
            }
        }
        if (i4 != 0 || z) {
            if (z) {
                this.f34003I1I.remove(i);
            }
            int size2 = this.f34003I1I.size();
            int size3 = this.f34005ILil.size();
            if (size2 == 0 && size3 == 0) {
                this.f34004IL1Iii = f20357iILLL1;
                return;
            }
            int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, size2, size3);
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int[][] iArr5 = this.f34004IL1Iii;
                if (i8 >= iArr5.length - i7) {
                    break;
                }
                if (i8 == i && z) {
                    i7++;
                    if (i8 >= iArr5.length - i7) {
                        break;
                    }
                }
                int i9 = i7;
                int i10 = 0;
                for (int i11 = 0; i11 < this.f34004IL1Iii[i8].length - i10; i11++) {
                    while (zArr[i11 + i10]) {
                        i10++;
                        if (i11 >= this.f34004IL1Iii[i8].length - i10) {
                            break;
                        }
                    }
                    int[][] iArr6 = this.f34004IL1Iii;
                    if (i11 >= iArr6[i8].length - i10) {
                        break;
                    }
                    iArr4[i8][i11] = iArr6[i8 + i9][i11 + i10];
                }
                i8++;
                i7 = i9;
            }
            this.f34004IL1Iii = iArr4;
            LlLLL.m13237lLi1LL(size2 == iArr4.length, "Rows and threads don't match.");
            int[][] iArr7 = this.f34004IL1Iii;
            LlLLL.m13237lLi1LL(size3 == (iArr7.length > 0 ? iArr7[0].length : 0), "Columns and locks don't match.");
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m17059iILLL1() {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
        printWriter.println(" :: ");
        Iterator it = this.f34005ILil.iterator();
        while (it.hasNext()) {
            printWriter.print(" " + ((lLi1LL) it.next()) + AbstractJsonLexerKt.COMMA);
        }
        printWriter.println();
        for (int i = 0; i < this.f34004IL1Iii.length; i++) {
            printWriter.print(" " + ((Thread) this.f34003I1I.get(i)).getName() + " : ");
            for (int i2 = 0; i2 < this.f34004IL1Iii[i].length; i2++) {
                printWriter.print(" " + this.f34004IL1Iii[i][i2] + AbstractJsonLexerKt.COMMA);
            }
            printWriter.println();
        }
        printWriter.println("-------");
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m17060lLi1LL() {
        int size = this.f34003I1I.size();
        int size2 = this.f34005ILil.size();
        if (size == 0 && size2 == 0) {
            this.f34004IL1Iii = f20357iILLL1;
            return;
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, size, size2);
        int i = 0;
        while (true) {
            int[][] iArr2 = this.f34004IL1Iii;
            if (i >= iArr2.length) {
                this.f34004IL1Iii = iArr;
                this.f20359IL = false;
                return;
            } else {
                int[] iArr3 = iArr2[i];
                System.arraycopy(iArr3, 0, iArr[i], 0, iArr3.length);
                i++;
            }
        }
    }
}
