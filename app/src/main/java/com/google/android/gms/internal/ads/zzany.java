package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.media3.extractor.ts.TsExtractor;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class zzany implements zzanq {
    final /* synthetic */ zzaoa zza;
    private final zzef zzb;
    private final SparseArray zzc;
    private final SparseIntArray zzd;
    private final int zze;

    @Override // com.google.android.gms.internal.ads.zzanq
    public final void zza(zzem zzemVar, zzadd zzaddVar, zzaoe zzaoeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzanq
    public final void zzb(zzeg zzegVar) {
        zzaoa zzaoaVar;
        int i;
        zzef zzefVar;
        int i2;
        int i3;
        if (zzegVar.zzs() != 2) {
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzem zzemVar = (zzem) zzaoaVar2.zzg().get(0);
        if ((zzegVar.zzs() & 128) != 0) {
            zzegVar.zzk(1);
            int iZzt = zzegVar.zzt();
            int i4 = 3;
            zzegVar.zzk(3);
            zzef zzefVar2 = this.zzb;
            zzegVar.zzl(zzefVar2, 2);
            zzefVar2.zzh(3);
            int i5 = 13;
            zzaoaVar2.zzp(zzefVar2.zzj(13));
            zzegVar.zzl(zzefVar2, 2);
            int i6 = 4;
            zzefVar2.zzh(4);
            int i7 = 12;
            zzegVar.zzk(zzefVar2.zzj(12));
            SparseArray sparseArray = this.zzc;
            sparseArray.clear();
            SparseIntArray sparseIntArray = this.zzd;
            sparseIntArray.clear();
            int iZzd = zzegVar.zzd();
            while (iZzd > 0) {
                int i8 = 5;
                zzegVar.zzl(zzefVar2, 5);
                int iZzj = zzefVar2.zzj(8);
                zzefVar2.zzh(i4);
                int iZzj2 = zzefVar2.zzj(i5);
                zzefVar2.zzh(i6);
                int iZzj3 = zzefVar2.zzj(i7);
                int iZzg = zzegVar.zzg();
                int i9 = iZzg + iZzj3;
                String str = null;
                ArrayList arrayList = null;
                int i10 = -1;
                int iZzs = 0;
                while (zzegVar.zzg() < i9) {
                    int iZzs2 = zzegVar.zzs();
                    int iZzg2 = zzegVar.zzg() + zzegVar.zzs();
                    if (iZzg2 > i9) {
                        break;
                    }
                    if (iZzs2 == i8) {
                        long jZzz = zzegVar.zzz();
                        if (jZzz != 1094921523) {
                            if (jZzz != 1161904947) {
                                if (jZzz != 1094921524) {
                                    if (jZzz == 1212503619) {
                                        i3 = 36;
                                        zzaoaVar = zzaoaVar2;
                                        i10 = i3;
                                        i = iZzg2;
                                        zzefVar = zzefVar2;
                                        i2 = iZzd;
                                    }
                                    zzaoaVar = zzaoaVar2;
                                    i = iZzg2;
                                    zzefVar = zzefVar2;
                                    i2 = iZzd;
                                }
                                zzaoaVar = zzaoaVar2;
                                i = iZzg2;
                                zzefVar = zzefVar2;
                                i2 = iZzd;
                                i10 = 172;
                            }
                            zzaoaVar = zzaoaVar2;
                            zzefVar = zzefVar2;
                            i2 = iZzd;
                            i10 = 135;
                            i = iZzg2;
                        }
                        zzaoaVar = zzaoaVar2;
                        i = iZzg2;
                        zzefVar = zzefVar2;
                        i2 = iZzd;
                        i10 = 129;
                    } else {
                        if (iZzs2 != 106) {
                            if (iZzs2 == 122) {
                                zzaoaVar = zzaoaVar2;
                                zzefVar = zzefVar2;
                                i2 = iZzd;
                                i10 = 135;
                                i = iZzg2;
                            } else {
                                if (iZzs2 == 127) {
                                    int iZzs3 = zzegVar.zzs();
                                    if (iZzs3 != 21) {
                                        if (iZzs3 == 14) {
                                            i3 = 136;
                                        } else {
                                            if (iZzs3 == 33) {
                                                i3 = TsExtractor.TS_STREAM_TYPE_DTS_UHD;
                                            }
                                            zzaoaVar = zzaoaVar2;
                                            i = iZzg2;
                                            zzefVar = zzefVar2;
                                            i2 = iZzd;
                                        }
                                    }
                                    zzaoaVar = zzaoaVar2;
                                    i = iZzg2;
                                    zzefVar = zzefVar2;
                                    i2 = iZzd;
                                    i10 = 172;
                                } else if (iZzs2 == 123) {
                                    i3 = 138;
                                } else if (iZzs2 == 10) {
                                    String strTrim = zzegVar.zzK(3, StandardCharsets.UTF_8).trim();
                                    iZzs = zzegVar.zzs();
                                    zzaoaVar = zzaoaVar2;
                                    str = strTrim;
                                    i = iZzg2;
                                    zzefVar = zzefVar2;
                                    i2 = iZzd;
                                } else if (iZzs2 == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (zzegVar.zzg() < iZzg2) {
                                        int i11 = iZzg2;
                                        String strTrim2 = zzegVar.zzK(3, StandardCharsets.UTF_8).trim();
                                        int iZzs4 = zzegVar.zzs();
                                        int i12 = iZzd;
                                        byte[] bArr = new byte[4];
                                        zzegVar.zzm(bArr, 0, 4);
                                        arrayList2.add(new zzaob(strTrim2, iZzs4, bArr));
                                        iZzd = i12;
                                        iZzg2 = i11;
                                        zzefVar2 = zzefVar2;
                                        zzaoaVar2 = zzaoaVar2;
                                    }
                                    zzaoaVar = zzaoaVar2;
                                    i = iZzg2;
                                    zzefVar = zzefVar2;
                                    i2 = iZzd;
                                    arrayList = arrayList2;
                                    i10 = 89;
                                } else {
                                    zzaoaVar = zzaoaVar2;
                                    i = iZzg2;
                                    zzefVar = zzefVar2;
                                    i2 = iZzd;
                                    if (iZzs2 == 111) {
                                        i10 = 257;
                                    }
                                }
                                zzaoaVar = zzaoaVar2;
                                i10 = i3;
                                i = iZzg2;
                                zzefVar = zzefVar2;
                                i2 = iZzd;
                            }
                        }
                        zzaoaVar = zzaoaVar2;
                        i = iZzg2;
                        zzefVar = zzefVar2;
                        i2 = iZzd;
                        i10 = 129;
                    }
                    zzegVar.zzk(i - zzegVar.zzg());
                    iZzd = i2;
                    zzefVar2 = zzefVar;
                    zzaoaVar2 = zzaoaVar;
                    i8 = 5;
                }
                zzaoa zzaoaVar3 = zzaoaVar2;
                zzef zzefVar3 = zzefVar2;
                int i13 = iZzd;
                zzegVar.zzh(i9);
                zzaoc zzaocVar = new zzaoc(i10, str, iZzs, arrayList, Arrays.copyOfRange(zzegVar.zzi(), iZzg, i9));
                if (iZzj == 6 || iZzj == 5) {
                    iZzj = zzaocVar.zza;
                }
                iZzd = i13 - (iZzj3 + 5);
                if (!zzaoaVar3.zzj().get(iZzj2)) {
                    zzaof zzaofVarZzb = zzaoaVar3.zzh().zzb(iZzj, zzaocVar);
                    sparseIntArray.put(iZzj2, iZzj2);
                    sparseArray.put(iZzj2, zzaofVarZzb);
                }
                i6 = 4;
                zzefVar2 = zzefVar3;
                zzaoaVar2 = zzaoaVar3;
                i4 = 3;
                i5 = 13;
                i7 = 12;
            }
            zzaoa zzaoaVar4 = zzaoaVar2;
            int size = sparseIntArray.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = sparseIntArray.keyAt(i14);
                int iValueAt = sparseIntArray.valueAt(i14);
                zzaoaVar4.zzj().put(iKeyAt, true);
                zzaoaVar4.zzk().put(iValueAt, true);
                zzaof zzaofVar = (zzaof) sparseArray.valueAt(i14);
                if (zzaofVar != null) {
                    zzaofVar.zza(zzemVar, zzaoaVar4.zzl(), new zzaoe(iZzt, iKeyAt, 8192));
                    zzaoaVar4.zzi().put(iValueAt, zzaofVar);
                }
            }
            zzaoaVar4.zzi().remove(this.zze);
            zzaoaVar4.zzn(0);
            if (zzaoaVar4.zzm() == 0) {
                zzaoaVar4.zzl().zzv();
                zzaoaVar4.zzo(true);
            }
        }
    }

    public zzany(zzaoa zzaoaVar, int i) {
        Objects.requireNonNull(zzaoaVar);
        this.zza = zzaoaVar;
        this.zzb = new zzef(new byte[5], 5);
        this.zzc = new SparseArray();
        this.zzd = new SparseIntArray();
        this.zze = i;
    }
}
