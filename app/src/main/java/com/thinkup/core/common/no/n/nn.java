package com.thinkup.core.common.no.n;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class nn extends AbstractList<om> implements RandomAccess {
    final int[] m;
    final om[] o;

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.core.common.no.n.nn o(com.thinkup.core.common.no.n.om... r10) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.n.nn.o(com.thinkup.core.common.no.n.om[]):com.thinkup.core.common.no.n.nn");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.o[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o.length;
    }

    private nn(om[] omVarArr, int[] iArr) {
        this.o = omVarArr;
        this.m = iArr;
    }

    private static void o(long j, n nVar, int i, List<om> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        long j2;
        int i6;
        List<Integer> list3;
        long j3;
        int i7;
        List<om> list4 = list;
        List<Integer> list5 = list2;
        if (i2 < i3) {
            for (int i8 = i2; i8 < i3; i8++) {
                if (list4.get(i8).mm() < i) {
                    throw new AssertionError();
                }
            }
            om omVar = list.get(i2);
            om omVar2 = list4.get(i3 - 1);
            if (i == omVar.mm()) {
                int iIntValue = list5.get(i2).intValue();
                int i9 = i2 + 1;
                om omVar3 = list4.get(i9);
                i4 = i9;
                i5 = iIntValue;
                omVar = omVar3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            long j4 = 2;
            if (omVar.m(i) != omVar2.m(i)) {
                int i10 = 1;
                for (int i11 = i4 + 1; i11 < i3; i11++) {
                    if (list4.get(i11 - 1).m(i) != list4.get(i11).m(i)) {
                        i10++;
                    }
                }
                long jO = j + ((long) o(nVar)) + 2 + ((long) (i10 * 2));
                nVar.mo(i10);
                nVar.mo(i5);
                for (int i12 = i4; i12 < i3; i12++) {
                    byte bM = list4.get(i12).m(i);
                    if (i12 == i4 || bM != list4.get(i12 - 1).m(i)) {
                        nVar.mo(bM & 255);
                    }
                }
                n nVar2 = new n();
                int i13 = i4;
                while (i13 < i3) {
                    byte bM2 = list4.get(i13).m(i);
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        if (i15 >= i3) {
                            i15 = i3;
                            break;
                        } else if (bM2 != list4.get(i15).m(i)) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                    if (i14 == i15 && i + 1 == list4.get(i13).mm()) {
                        nVar.mo(list5.get(i13).intValue());
                        list3 = list5;
                        j3 = jO;
                        i7 = i15;
                    } else {
                        nVar.mo((int) ((((long) o(nVar2)) + jO) * (-1)));
                        list3 = list5;
                        j3 = jO;
                        i7 = i15;
                        o(j3, nVar2, i + 1, list, i13, i7, list3);
                        list4 = list;
                    }
                    jO = j3;
                    i13 = i7;
                    list5 = list3;
                }
                nVar.o(nVar2, nVar2.n);
                return;
            }
            int iMin = Math.min(omVar.mm(), omVar2.mm());
            int i16 = 0;
            int i17 = i;
            while (true) {
                if (i17 >= iMin) {
                    j2 = j4;
                    break;
                }
                j2 = j4;
                if (omVar.m(i17) != omVar2.m(i17)) {
                    break;
                }
                i16++;
                i17++;
                j4 = j2;
            }
            long jO2 = j + ((long) o(nVar)) + j2 + ((long) i16) + 1;
            nVar.mo(-i16);
            nVar.mo(i5);
            int i18 = i;
            while (true) {
                i6 = i + i16;
                if (i18 >= i6) {
                    break;
                }
                nVar.mo(omVar.m(i18) & 255);
                i18++;
            }
            if (i4 + 1 == i3) {
                if (i6 == list4.get(i4).mm()) {
                    nVar.mo(list5.get(i4).intValue());
                    return;
                }
                throw new AssertionError();
            }
            n nVar3 = new n();
            nVar.mo((int) ((((long) o(nVar3)) + jO2) * (-1)));
            o(jO2, nVar3, i6, list4, i4, i3, list5);
            nVar.o(nVar3, nVar3.n);
            return;
        }
        throw new AssertionError();
    }

    private om o(int i) {
        return this.o[i];
    }

    private static int o(n nVar) {
        return (int) (nVar.n / 4);
    }
}
