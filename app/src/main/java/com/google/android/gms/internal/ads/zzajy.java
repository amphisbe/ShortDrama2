package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzajy extends zzajw {

    @Nullable
    private zzajx zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzaer zzd;

    @Nullable
    private zzaep zze;

    @Override // com.google.android.gms.internal.ads.zzajw
    public final boolean zzc(zzeg zzegVar, long j, zzaju zzajuVar) throws IOException {
        zzajx zzajxVar;
        int i;
        int iZzb;
        int i2;
        int[] iArr;
        int i3;
        long jFloor;
        if (this.zza != null) {
            zzajuVar.zza.getClass();
            return false;
        }
        zzaer zzaerVar = this.zzd;
        int i4 = 1;
        if (zzaerVar == null) {
            zzaes.zzd(1, zzegVar, false);
            int iZzI = zzegVar.zzI();
            int iZzs = zzegVar.zzs();
            int iZzI2 = zzegVar.zzI();
            int iZzC = zzegVar.zzC();
            int i5 = iZzC <= 0 ? -1 : iZzC;
            int iZzC2 = zzegVar.zzC();
            int i6 = iZzC2 <= 0 ? -1 : iZzC2;
            int iZzC3 = zzegVar.zzC();
            int i7 = iZzC3 <= 0 ? -1 : iZzC3;
            int iZzs2 = zzegVar.zzs();
            this.zzd = new zzaer(iZzI, iZzs, iZzI2, i5, i6, i7, (int) Math.pow(2.0d, iZzs2 & 15), (int) Math.pow(2.0d, (iZzs2 & 240) >> 4), 1 == (zzegVar.zzs() & 1), Arrays.copyOf(zzegVar.zzi(), zzegVar.zze()));
        } else {
            int i8 = 4;
            zzaep zzaepVar = this.zze;
            if (zzaepVar == null) {
                this.zze = zzaes.zzb(zzegVar, true, true);
            } else {
                byte[] bArr = new byte[zzegVar.zze()];
                System.arraycopy(zzegVar.zzi(), 0, bArr, 0, zzegVar.zze());
                int i9 = zzaerVar.zza;
                int i10 = 5;
                zzaes.zzd(5, zzegVar, false);
                int iZzs3 = zzegVar.zzs() + 1;
                zzaeo zzaeoVar = new zzaeo(zzegVar.zzi());
                zzaeoVar.zzc(zzegVar.zzg() * 8);
                int i11 = 0;
                while (true) {
                    int i12 = 2;
                    int i13 = 16;
                    if (i11 >= iZzs3) {
                        int i14 = i4;
                        int i15 = 6;
                        int iZzb2 = zzaeoVar.zzb(6) + i14;
                        for (int i16 = 0; i16 < iZzb2; i16++) {
                            if (zzaeoVar.zzb(16) != 0) {
                                throw zzat.zzb("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int iZzb3 = zzaeoVar.zzb(6) + i14;
                        int i17 = 0;
                        while (true) {
                            int i18 = 3;
                            if (i17 < iZzb3) {
                                int iZzb4 = zzaeoVar.zzb(i13);
                                if (iZzb4 == 0) {
                                    int i19 = 8;
                                    zzaeoVar.zzc(8);
                                    zzaeoVar.zzc(16);
                                    zzaeoVar.zzc(16);
                                    zzaeoVar.zzc(6);
                                    zzaeoVar.zzc(8);
                                    int iZzb5 = zzaeoVar.zzb(4) + 1;
                                    int i20 = 0;
                                    while (i20 < iZzb5) {
                                        zzaeoVar.zzc(i19);
                                        i20++;
                                        i19 = 8;
                                    }
                                } else {
                                    if (iZzb4 != i14) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(iZzb4).length() + 41);
                                        sb.append("floor type greater than 1 not decodable: ");
                                        sb.append(iZzb4);
                                        throw zzat.zzb(sb.toString(), null);
                                    }
                                    int iZzb6 = zzaeoVar.zzb(5);
                                    int[] iArr2 = new int[iZzb6];
                                    int i21 = -1;
                                    for (int i22 = 0; i22 < iZzb6; i22++) {
                                        int iZzb7 = zzaeoVar.zzb(4);
                                        iArr2[i22] = iZzb7;
                                        if (iZzb7 > i21) {
                                            i21 = iZzb7;
                                        }
                                    }
                                    int i23 = i21 + 1;
                                    int[] iArr3 = new int[i23];
                                    int i24 = 0;
                                    while (i24 < i23) {
                                        int i25 = 1;
                                        iArr3[i24] = zzaeoVar.zzb(i18) + 1;
                                        int iZzb8 = zzaeoVar.zzb(2);
                                        if (iZzb8 > 0) {
                                            i2 = 8;
                                            zzaeoVar.zzc(8);
                                        } else {
                                            i2 = 8;
                                        }
                                        int i26 = i23;
                                        int i27 = 0;
                                        while (true) {
                                            int i28 = i25 << iZzb8;
                                            iArr = iArr2;
                                            if (i27 < i28) {
                                                zzaeoVar.zzc(i2);
                                                i27++;
                                                iArr2 = iArr;
                                                i2 = 8;
                                                i25 = 1;
                                            }
                                        }
                                        i24++;
                                        iArr2 = iArr;
                                        i23 = i26;
                                        i18 = 3;
                                    }
                                    int[] iArr4 = iArr2;
                                    zzaeoVar.zzc(2);
                                    int iZzb9 = zzaeoVar.zzb(4);
                                    int i29 = 0;
                                    int i30 = 0;
                                    for (int i31 = 0; i31 < iZzb6; i31++) {
                                        i29 += iArr3[iArr4[i31]];
                                        while (i30 < i29) {
                                            zzaeoVar.zzc(iZzb9);
                                            i30++;
                                        }
                                    }
                                }
                                i17++;
                                i15 = 6;
                                i13 = 16;
                                i14 = 1;
                            } else {
                                int i32 = 1;
                                int iZzb10 = zzaeoVar.zzb(i15) + 1;
                                int i33 = 0;
                                while (i33 < iZzb10) {
                                    if (zzaeoVar.zzb(16) > 2) {
                                        throw zzat.zzb("residueType greater than 2 is not decodable", null);
                                    }
                                    zzaeoVar.zzc(24);
                                    zzaeoVar.zzc(24);
                                    zzaeoVar.zzc(24);
                                    int iZzb11 = zzaeoVar.zzb(i15) + i32;
                                    int i34 = 8;
                                    zzaeoVar.zzc(8);
                                    int[] iArr5 = new int[iZzb11];
                                    for (int i35 = 0; i35 < iZzb11; i35++) {
                                        iArr5[i35] = ((zzaeoVar.zza() ? zzaeoVar.zzb(5) : 0) * 8) + zzaeoVar.zzb(3);
                                    }
                                    int i36 = 0;
                                    while (i36 < iZzb11) {
                                        int i37 = 0;
                                        while (i37 < i34) {
                                            if ((iArr5[i36] & (1 << i37)) != 0) {
                                                zzaeoVar.zzc(i34);
                                            }
                                            i37++;
                                            i34 = 8;
                                        }
                                        i36++;
                                        i34 = 8;
                                    }
                                    i33++;
                                    i15 = 6;
                                    i32 = 1;
                                }
                                int iZzb12 = zzaeoVar.zzb(i15) + 1;
                                for (int i38 = 0; i38 < iZzb12; i38++) {
                                    int iZzb13 = zzaeoVar.zzb(16);
                                    if (iZzb13 != 0) {
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzb13).length() + 41);
                                        sb2.append("mapping type other than 0 not supported: ");
                                        sb2.append(iZzb13);
                                        zzdt.zze("VorbisUtil", sb2.toString());
                                    } else {
                                        if (zzaeoVar.zza()) {
                                            i = 1;
                                            iZzb = zzaeoVar.zzb(4) + 1;
                                        } else {
                                            i = 1;
                                            iZzb = 1;
                                        }
                                        if (zzaeoVar.zza()) {
                                            int iZzb14 = zzaeoVar.zzb(8) + i;
                                            for (int i39 = 0; i39 < iZzb14; i39++) {
                                                int i40 = i9 - 1;
                                                zzaeoVar.zzc(zzaes.zza(i40));
                                                zzaeoVar.zzc(zzaes.zza(i40));
                                            }
                                        }
                                        if (zzaeoVar.zzb(2) != 0) {
                                            throw zzat.zzb("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i41 = 0; i41 < i9; i41++) {
                                                zzaeoVar.zzc(4);
                                            }
                                        }
                                        for (int i42 = 0; i42 < iZzb; i42++) {
                                            zzaeoVar.zzc(8);
                                            zzaeoVar.zzc(8);
                                            zzaeoVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb15 = zzaeoVar.zzb(6);
                                int i43 = iZzb15 + 1;
                                zzaeq[] zzaeqVarArr = new zzaeq[i43];
                                for (int i44 = 0; i44 < i43; i44++) {
                                    zzaeqVarArr[i44] = new zzaeq(zzaeoVar.zza(), zzaeoVar.zzb(16), zzaeoVar.zzb(16), zzaeoVar.zzb(8));
                                }
                                if (!zzaeoVar.zza()) {
                                    throw zzat.zzb("framing bit after modes not set as expected", null);
                                }
                                zzajxVar = new zzajx(zzaerVar, zzaepVar, bArr, zzaeqVarArr, zzaes.zza(iZzb15));
                            }
                        }
                    } else {
                        if (zzaeoVar.zzb(24) != 5653314) {
                            int iZzd = zzaeoVar.zzd();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(iZzd).length() + 55);
                            sb3.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb3.append(iZzd);
                            throw zzat.zzb(sb3.toString(), null);
                        }
                        int iZzb16 = zzaeoVar.zzb(16);
                        int iZzb17 = zzaeoVar.zzb(24);
                        if (zzaeoVar.zza()) {
                            zzaeoVar.zzc(i10);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzaeoVar.zzb(zzaes.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZza = zzaeoVar.zza();
                            for (int i45 = 0; i45 < iZzb17; i45++) {
                                if (!zZza) {
                                    zzaeoVar.zzc(i10);
                                } else if (zzaeoVar.zza()) {
                                    zzaeoVar.zzc(i10);
                                }
                            }
                        }
                        int i46 = i8;
                        int iZzb19 = zzaeoVar.zzb(i46);
                        if (iZzb19 > 2) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(iZzb19).length() + 42);
                            sb4.append("lookup type greater than 2 not decodable: ");
                            sb4.append(iZzb19);
                            throw zzat.zzb(sb4.toString(), null);
                        }
                        if (iZzb19 != i4) {
                            if (iZzb19 != 2) {
                                i3 = i4;
                            }
                            i11++;
                            i4 = i3;
                            i8 = 4;
                            i10 = 5;
                        } else {
                            i12 = iZzb19;
                        }
                        zzaeoVar.zzc(32);
                        zzaeoVar.zzc(32);
                        int iZzb20 = zzaeoVar.zzb(i46) + i4;
                        zzaeoVar.zzc(i4);
                        if (i12 != i4) {
                            i3 = i4;
                            jFloor = ((long) iZzb16) * ((long) iZzb17);
                        } else if (iZzb16 != 0) {
                            i3 = i4;
                            jFloor = (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16)));
                        } else {
                            i3 = i4;
                            jFloor = 0;
                        }
                        zzaeoVar.zzc((int) (jFloor * ((long) iZzb20)));
                        i11++;
                        i4 = i3;
                        i8 = 4;
                        i10 = 5;
                    }
                }
            }
        }
        zzajxVar = null;
        this.zza = zzajxVar;
        if (zzajxVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        zzaer zzaerVar2 = zzajxVar.zza;
        arrayList.add(zzaerVar2.zzg);
        arrayList.add(zzajxVar.zzc);
        zzap zzapVarZzc = zzaes.zzc(zzgpe.zzr(zzajxVar.zzb.zza));
        zzt zztVar = new zzt();
        zztVar.zzl("audio/ogg");
        zztVar.zzm("audio/vorbis");
        zztVar.zzh(zzaerVar2.zzd);
        zztVar.zzi(zzaerVar2.zzc);
        zztVar.zzE(zzaerVar2.zza);
        zztVar.zzF(zzaerVar2.zzb);
        zztVar.zzp(arrayList);
        zztVar.zzk(zzapVarZzc);
        zzajuVar.zza = zztVar.zzM();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    public final long zzb(zzeg zzegVar) {
        int i;
        int i2 = 0;
        if ((zzegVar.zzi()[0] & 1) == 1) {
            return -1L;
        }
        byte b = zzegVar.zzi()[0];
        zzajx zzajxVar = this.zza;
        zzajxVar.getClass();
        if (!zzajxVar.zzd[(b >> 1) & (255 >>> (8 - zzajxVar.zze))].zza) {
            i = zzajxVar.zza.zze;
        } else {
            i = zzajxVar.zza.zzf;
        }
        if (this.zzc) {
            i2 = (this.zzb + i) / 4;
        }
        if (zzegVar.zzj() < zzegVar.zze() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzegVar.zzi(), zzegVar.zze() + 4);
            zzegVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzegVar.zzf(zzegVar.zze() + 4);
        }
        long j = i2;
        byte[] bArrZzi = zzegVar.zzi();
        bArrZzi[zzegVar.zze() - 4] = (byte) (j & 255);
        bArrZzi[zzegVar.zze() - 3] = (byte) ((j >>> 8) & 255);
        bArrZzi[zzegVar.zze() - 2] = (byte) ((j >>> 16) & 255);
        bArrZzi[zzegVar.zze() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    public final void zzj(long j) {
        boolean z;
        super.zzj(j);
        int i = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        this.zzc = z;
        zzaer zzaerVar = this.zzd;
        if (zzaerVar != null) {
            i = zzaerVar.zze;
        }
        this.zzb = i;
    }
}
