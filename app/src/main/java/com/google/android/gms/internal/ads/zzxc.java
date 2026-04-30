package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzxc extends zzxe {
    public zzxc(zzbg zzbgVar, int[] iArr, int i, zzza zzzaVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List list, zzdc zzdcVar) {
        super(zzbgVar, iArr, 0);
        zzgpe.zzq(list);
    }

    public static /* synthetic */ zzgpe zzd(zzyj[] zzyjVarArr) {
        int i;
        long[][] jArr;
        int i2 = 1;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (int i4 = 0; i4 < 2; i4++) {
            zzyj zzyjVar = zzyjVarArr[i4];
            if (zzyjVar == null || zzyjVar.zzb.length <= 1) {
                arrayList.add(null);
            } else {
                int i5 = zzgpe.zzd;
                zzgpb zzgpbVar = new zzgpb();
                zzgpbVar.zzf(new zzxa(0L, 0L));
                arrayList.add(zzgpbVar);
            }
        }
        long[][] jArr2 = new long[2][];
        for (int i6 = 0; i6 < 2; i6++) {
            zzyj zzyjVar2 = zzyjVarArr[i6];
            if (zzyjVar2 == null) {
                jArr2[i6] = new long[0];
            } else {
                int[] iArr = zzyjVar2.zzb;
                jArr2[i6] = new long[iArr.length];
                for (int i7 = 0; i7 < iArr.length; i7++) {
                    long j = zzyjVar2.zza.zza(iArr[i7]).zzj;
                    long[] jArr3 = jArr2[i6];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i7] = j;
                }
                Arrays.sort(jArr2[i6]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr4 = new long[2];
        for (int i8 = 0; i8 < 2; i8++) {
            long[] jArr5 = jArr2[i8];
            jArr4[i8] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        zzi(arrayList, jArr4);
        zzgpz zzgpzVarZza = zzgqt.zzc(zzgqy.zzb()).zzb(2).zza();
        int i9 = 0;
        while (i9 < 2) {
            int length = jArr2[i9].length;
            if (length <= i2) {
                i = i3;
                jArr = jArr2;
            } else {
                double[] dArr = new double[length];
                int i10 = i3;
                while (true) {
                    long[] jArr6 = jArr2[i9];
                    double dLog = 0.0d;
                    if (i10 >= jArr6.length) {
                        break;
                    }
                    int i11 = i3;
                    long[][] jArr7 = jArr2;
                    long j2 = jArr6[i10];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i10] = dLog;
                    i10 += i2;
                    i3 = i11;
                    jArr2 = jArr7;
                }
                i = i3;
                jArr = jArr2;
                int i12 = length - 1;
                double d = dArr[i12] - dArr[i];
                int i13 = i;
                while (i13 < i12) {
                    double d2 = dArr[i13];
                    i13 += i2;
                    zzgpzVarZza.zze(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i13]) * 0.5d) - dArr[i]) / d), Integer.valueOf(i9));
                    i2 = i2;
                }
            }
            i9++;
            i3 = i;
            jArr2 = jArr;
            i2 = i2;
        }
        int i14 = i3;
        long[][] jArr8 = jArr2;
        zzgpe zzgpeVarZzq = zzgpe.zzq(zzgpzVarZza.zzt());
        while (i3 < zzgpeVarZzq.size()) {
            int iIntValue = ((Integer) zzgpeVarZzq.get(i3)).intValue();
            int i15 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i15;
            jArr4[iIntValue] = jArr8[iIntValue][i15];
            zzi(arrayList, jArr4);
            i3++;
        }
        for (int i16 = i14; i16 < 2; i16++) {
            if (arrayList.get(i16) != null) {
                long j3 = jArr4[i16];
                jArr4[i16] = j3 + j3;
            }
        }
        zzi(arrayList, jArr4);
        zzgpb zzgpbVar2 = new zzgpb();
        for (int i17 = i14; i17 < arrayList.size(); i17++) {
            zzgpb zzgpbVar3 = (zzgpb) arrayList.get(i17);
            zzgpbVar2.zzf(zzgpbVar3 == null ? zzgpe.zzi() : zzgpbVar3.zzi());
        }
        return zzgpbVar2.zzi();
    }

    private static void zzi(List list, long[] jArr) {
        long j = 0;
        for (int i = 0; i < 2; i++) {
            j += jArr[i];
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzgpb zzgpbVar = (zzgpb) list.get(i2);
            if (zzgpbVar != null) {
                zzgpbVar.zzf(new zzxa(j, jArr[i2]));
            }
        }
    }
}
