package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.container.Mp4Box;
import androidx.media3.extractor.mp4.Sniffer;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class zzaje {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Mp4Box.TYPE_avc1, Mp4Box.TYPE_hvc1, Mp4Box.TYPE_hev1, Mp4Box.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    @Nullable
    public static zzaeh zza(zzadb zzadbVar) throws IOException {
        return zzc(zzadbVar, true, false);
    }

    @Nullable
    public static zzaeh zzb(zzadb zzadbVar, boolean z) throws IOException {
        return zzc(zzadbVar, false, z);
    }

    @Nullable
    private static zzaeh zzc(zzadb zzadbVar, boolean z, boolean z2) throws IOException {
        zzaeh zzaehVar;
        long j;
        zzeg zzegVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        int[] iArr;
        long jZzo = zzadbVar.zzo();
        long j3 = -1;
        long j4 = 4096;
        if (jZzo != -1 && jZzo <= 4096) {
            j4 = jZzo;
        }
        zzeg zzegVar2 = new zzeg(64);
        int i5 = (int) j4;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            zzegVar2.zza(8);
            if (!zzadbVar.zzh(zzegVar2.zzi(), i6, 8, true)) {
                break;
            }
            long jZzz = zzegVar2.zzz();
            int iZzB = zzegVar2.zzB();
            if (jZzz == 1) {
                j = j3;
                zzadbVar.zzi(zzegVar2.zzi(), 8, 8);
                i = 16;
                zzegVar2.zzf(16);
                jZzz = zzegVar2.zzD();
                zzegVar = zzegVar2;
            } else {
                j = j3;
                if (jZzz == 0) {
                    long jZzo2 = zzadbVar.zzo();
                    if (jZzo2 != j) {
                        jZzz = (jZzo2 - zzadbVar.zzm()) + 8;
                    }
                }
                zzegVar = zzegVar2;
                i = 8;
            }
            long j5 = jZzz;
            zzaehVar = null;
            long j6 = i;
            if (j5 < j6) {
                i2 = 1;
                if (iZzB == 1718773093) {
                    if (i == 8) {
                        j5 = 8;
                        iZzB = 1718773093;
                    } else {
                        iZzB = 1718773093;
                    }
                }
                return new zzahy(iZzB, j5, i);
            }
            i2 = 1;
            i7 += i;
            if (iZzB == 1836019574) {
                i5 += (int) j5;
                if (jZzo != -1 && i5 > jZzo) {
                    i5 = (int) jZzo;
                }
                zzegVar2 = zzegVar;
                j3 = j;
                i6 = 0;
            } else {
                if (iZzB == 1953653099 || iZzB == 1835297121 || iZzB == 1835626086) {
                    j2 = jZzo;
                    i3 = 0;
                } else {
                    if (iZzB == 1836019558 || iZzB == 1836475768) {
                        i6 = i2;
                        break;
                    }
                    i8 |= (iZzB == 1835295092 ? 0 : i2) ^ 1;
                    if (iZzB == 1937007212) {
                        if (j5 > 1000000) {
                            i6 = 0;
                            break;
                        }
                        iZzB = 1937007212;
                    }
                    j2 = jZzo;
                    if ((((long) i7) + j5) - j6 >= i5) {
                        i6 = 0;
                        break;
                    }
                    int i9 = (int) (j5 - j6);
                    i7 += i9;
                    if (iZzB != 1718909296) {
                        i3 = 0;
                        if (i9 != 0) {
                            zzadbVar.zzk(i9);
                        }
                    } else {
                        if (i9 < 8) {
                            return new zzahy(Mp4Box.TYPE_ftyp, i9, 8);
                        }
                        zzegVar.zza(i9);
                        i3 = 0;
                        zzadbVar.zzi(zzegVar.zzi(), 0, i9);
                        int iZzB2 = zzegVar.zzB();
                        int i10 = (zzd(iZzB2, z2) ? 1 : 0) | i8;
                        zzegVar.zzk(4);
                        int iZzd = zzegVar.zzd() / 4;
                        if (i10 == 0 && iZzd > 0) {
                            iArr = new int[iZzd];
                            int i11 = 0;
                            while (true) {
                                if (i11 >= iZzd) {
                                    i4 = i10;
                                    break;
                                }
                                int iZzB3 = zzegVar.zzB();
                                iArr[i11] = iZzB3;
                                if (zzd(iZzB3, z2)) {
                                    i4 = i2;
                                    break;
                                }
                                i11++;
                            }
                        } else {
                            i4 = i10;
                            iArr = null;
                        }
                        if (i4 == 0) {
                            return new zzajj(iZzB2, iArr);
                        }
                        i8 = i4;
                    }
                }
                i6 = i3;
                zzegVar2 = zzegVar;
                jZzo = j2;
                j3 = j;
            }
        }
        zzaehVar = null;
        return i8 == 0 ? zzaja.zza : z != i6 ? i6 != 0 ? zzais.zza : zzais.zzb : zzaehVar;
    }

    private static boolean zzd(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579) {
            if (z) {
                return true;
            }
            i = 1751476579;
        }
        int[] iArr = zza;
        for (int i2 = 0; i2 < 29; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        return false;
    }
}
