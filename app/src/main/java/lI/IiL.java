package lI;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: lI.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IiL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final int[][] f31018Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int[][] f16862IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f31019IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String[] f31017ILil = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int[][] f31016I1I = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: lI.I丨iL$IL1Iii */
    public class IL1Iii implements Comparator {
        public IL1Iii() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(C3648il c3648il, C3648il c3648il2) {
            return c3648il.m12855IL() - c3648il2.m12855IL();
        }
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        f16862IL = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            f16862IL[0][i] = i - 63;
        }
        f16862IL[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            f16862IL[1][i2] = i2 - 95;
        }
        f16862IL[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            f16862IL[2][i3] = i3 - 46;
        }
        int[] iArr2 = f16862IL[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i4 = 0; i4 < 28; i4++) {
            f16862IL[3][iArr3[i4]] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < 31; i5++) {
            int i6 = iArr4[i5];
            if (i6 > 0) {
                f16862IL[4][i6] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f31018Ilil = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f31018Ilil;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public static Collection ILil(Iterable iterable) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C3648il c3648il = (C3648il) it.next();
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    linkedList.add(c3648il);
                    break;
                }
                C3648il c3648il2 = (C3648il) it2.next();
                if (c3648il2.m12859lLi1LL(c3648il)) {
                    break;
                }
                if (c3648il.m12859lLi1LL(c3648il2)) {
                    it2.remove();
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Collection m12849lLi1LL(Iterable iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m12848IL((C3648il) it.next(), i, i2, linkedList);
        }
        return ILil(linkedList);
    }

    public final void I1I(C3648il c3648il, int i, Collection collection) {
        char c = (char) (this.f31019IL1Iii[i] & 255);
        boolean z = f16862IL[c3648il.Ilil()][c] > 0;
        C3648il c3648ilILil = null;
        for (int i2 = 0; i2 <= 4; i2++) {
            int i3 = f16862IL[i2][c];
            if (i3 > 0) {
                if (c3648ilILil == null) {
                    c3648ilILil = c3648il.ILil(i);
                }
                if (!z || i2 == c3648il.Ilil() || i2 == 2) {
                    collection.add(c3648ilILil.m12858iILLL1(i2, i3));
                }
                if (!z && f31018Ilil[c3648il.Ilil()][i2] >= 0) {
                    collection.add(c3648ilILil.m12856IiL(i2, i3));
                }
            }
        }
        if (c3648il.I1I() > 0 || f16862IL[c3648il.Ilil()][c] == 0) {
            collection.add(c3648il.IL1Iii(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public IIllLll1.IL1Iii IL1Iii() {
        /*
            r8 = this;
            lI.丨il r0 = lI.C3648il.f31023Ilil
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r1
        L8:
            byte[] r3 = r8.f31019IL1Iii
            int r4 = r3.length
            if (r2 >= r4) goto L4c
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L15
            r5 = r3[r4]
            goto L16
        L15:
            r5 = r1
        L16:
            r3 = r3[r2]
            r6 = 13
            if (r3 == r6) goto L38
            r6 = 44
            r7 = 32
            if (r3 == r6) goto L34
            r6 = 46
            if (r3 == r6) goto L30
            r6 = 58
            if (r3 == r6) goto L2c
        L2a:
            r3 = r1
            goto L3d
        L2c:
            if (r5 != r7) goto L2a
            r3 = 5
            goto L3d
        L30:
            if (r5 != r7) goto L2a
            r3 = 3
            goto L3d
        L34:
            if (r5 != r7) goto L2a
            r3 = 4
            goto L3d
        L38:
            r3 = 10
            if (r5 != r3) goto L2a
            r3 = 2
        L3d:
            if (r3 <= 0) goto L45
            java.util.Collection r0 = m12849lLi1LL(r0, r2, r3)
            r2 = r4
            goto L49
        L45:
            java.util.Collection r0 = r8.Ilil(r0, r2)
        L49:
            int r2 = r2 + 1
            goto L8
        L4c:
            lI.I丨iL$IL1Iii r1 = new lI.I丨iL$IL1Iii
            r1.<init>()
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            lI.丨il r0 = (lI.C3648il) r0
            byte[] r1 = r8.f31019IL1Iii
            IIllLll1.IL1Iii r0 = r0.m12857L11I(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: lI.IiL.IL1Iii():IIllLll1.IL1Iii");
    }

    public final Collection Ilil(Iterable iterable, int i) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            I1I((C3648il) it.next(), i, linkedList);
        }
        return ILil(linkedList);
    }

    public IiL(byte[] bArr) {
        this.f31019IL1Iii = bArr;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m12848IL(C3648il c3648il, int i, int i2, Collection collection) {
        C3648il c3648ilILil = c3648il.ILil(i);
        collection.add(c3648ilILil.m12858iILLL1(4, i2));
        if (c3648il.Ilil() != 4) {
            collection.add(c3648ilILil.m12856IiL(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(c3648ilILil.m12858iILLL1(2, 16 - i2).m12858iILLL1(2, 1));
        }
        if (c3648il.I1I() > 0) {
            collection.add(c3648il.IL1Iii(i).IL1Iii(i + 1));
        }
    }
}
