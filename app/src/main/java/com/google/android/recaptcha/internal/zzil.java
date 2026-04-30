package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzil {
    public static int zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int zzf(byte[] bArr, int i, zzkz zzkzVar, zzik zzikVar) throws IOException {
        zzkt zzktVar = (zzkt) zzkzVar;
        int iZzi = zzi(bArr, i, zzikVar);
        int i2 = zzikVar.zza + iZzi;
        while (iZzi < i2) {
            iZzi = zzi(bArr, iZzi, zzikVar);
            zzktVar.zzh(zzikVar.zza);
        }
        if (iZzi == i2) {
            return iZzi;
        }
        throw zzlc.zzi();
    }

    public static int zzh(int i, byte[] bArr, int i2, int i3, zznc zzncVar, zzik zzikVar) throws zzlc {
        if ((i >>> 3) == 0) {
            throw zzlc.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzl = zzl(bArr, i2, zzikVar);
            zzncVar.zzj(i, Long.valueOf(zzikVar.zzb));
            return iZzl;
        }
        if (i4 == 1) {
            zzncVar.zzj(i, Long.valueOf(zzp(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzi = zzi(bArr, i2, zzikVar);
            int i5 = zzikVar.zza;
            if (i5 < 0) {
                throw zzlc.zzf();
            }
            if (i5 > bArr.length - iZzi) {
                throw zzlc.zzi();
            }
            if (i5 == 0) {
                zzncVar.zzj(i, zziv.zzb);
            } else {
                zzncVar.zzj(i, zziv.zzk(bArr, iZzi, i5));
            }
            return iZzi + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzlc.zzc();
            }
            zzncVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zznc zzncVarZzf = zznc.zzf();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZzi2 = zzi(bArr, i2, zzikVar);
            i7 = zzikVar.zza;
            if (i7 == i6) {
                i2 = iZzi2;
                break;
            }
            i2 = zzh(i7, bArr, iZzi2, i3, zzncVarZzf, zzikVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzlc.zzg();
        }
        zzncVar.zzj(i, zzncVarZzf);
        return i2;
    }

    public static int zzi(byte[] bArr, int i, zzik zzikVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzj(b, bArr, i2, zzikVar);
        }
        zzikVar.zza = b;
        return i2;
    }

    public static int zzj(int i, byte[] bArr, int i2, zzik zzikVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzikVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzikVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzikVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzikVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzikVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zzk(int i, byte[] bArr, int i2, int i3, zzkz zzkzVar, zzik zzikVar) {
        zzkt zzktVar = (zzkt) zzkzVar;
        int iZzi = zzi(bArr, i2, zzikVar);
        zzktVar.zzh(zzikVar.zza);
        while (iZzi < i3) {
            int iZzi2 = zzi(bArr, iZzi, zzikVar);
            if (i != zzikVar.zza) {
                break;
            }
            iZzi = zzi(bArr, iZzi2, zzikVar);
            zzktVar.zzh(zzikVar.zza);
        }
        return iZzi;
    }

    public static int zzl(byte[] bArr, int i, zzik zzikVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzikVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzikVar.zzb = j2;
        return i3;
    }

    public static int zzm(Object obj, zzmk zzmkVar, byte[] bArr, int i, int i2, int i3, zzik zzikVar) throws IOException {
        int iZzc = ((zzma) zzmkVar).zzc(obj, bArr, i, i2, i3, zzikVar);
        zzikVar.zzc = obj;
        return iZzc;
    }

    public static int zzn(Object obj, zzmk zzmkVar, byte[] bArr, int i, int i2, zzik zzikVar) throws IOException {
        int iZzj = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzj = zzj(i3, bArr, iZzj, zzikVar);
            i3 = zzikVar.zza;
        }
        int i4 = iZzj;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzlc.zzi();
        }
        int i5 = i4 + i3;
        zzmkVar.zzi(obj, bArr, i4, i5, zzikVar);
        zzikVar.zzc = obj;
        return i5;
    }

    public static int zzo(int i, byte[] bArr, int i2, int i3, zzik zzikVar) throws zzlc {
        if ((i >>> 3) == 0) {
            throw zzlc.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzl(bArr, i2, zzikVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zzi(bArr, i2, zzikVar) + zzikVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzlc.zzc();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zzi(bArr, i2, zzikVar);
            i6 = zzikVar.zza;
            if (i6 == i5) {
                break;
            }
            i2 = zzo(i6, bArr, i2, i3, zzikVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzlc.zzg();
        }
        return i2;
    }

    public static long zzp(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public static int zza(byte[] bArr, int i, zzik zzikVar) throws zzlc {
        int iZzi = zzi(bArr, i, zzikVar);
        int i2 = zzikVar.zza;
        if (i2 >= 0) {
            if (i2 <= bArr.length - iZzi) {
                if (i2 == 0) {
                    zzikVar.zzc = zziv.zzb;
                    return iZzi;
                }
                zzikVar.zzc = zziv.zzk(bArr, iZzi, i2);
                return iZzi + i2;
            }
            throw zzlc.zzi();
        }
        throw zzlc.zzf();
    }

    public static int zzc(zzmk zzmkVar, byte[] bArr, int i, int i2, int i3, zzik zzikVar) throws IOException {
        Object objZze = zzmkVar.zze();
        int iZzm = zzm(objZze, zzmkVar, bArr, i, i2, i3, zzikVar);
        zzmkVar.zzf(objZze);
        zzikVar.zzc = objZze;
        return iZzm;
    }

    public static int zzd(zzmk zzmkVar, byte[] bArr, int i, int i2, zzik zzikVar) throws IOException {
        Object objZze = zzmkVar.zze();
        int iZzn = zzn(objZze, zzmkVar, bArr, i, i2, zzikVar);
        zzmkVar.zzf(objZze);
        zzikVar.zzc = objZze;
        return iZzn;
    }

    public static int zze(zzmk zzmkVar, int i, byte[] bArr, int i2, int i3, zzkz zzkzVar, zzik zzikVar) throws IOException {
        int iZzd = zzd(zzmkVar, bArr, i2, i3, zzikVar);
        zzkzVar.add(zzikVar.zzc);
        while (iZzd < i3) {
            int iZzi = zzi(bArr, iZzd, zzikVar);
            if (i != zzikVar.zza) {
                break;
            }
            iZzd = zzd(zzmkVar, bArr, iZzi, i3, zzikVar);
            zzkzVar.add(zzikVar.zzc);
        }
        return iZzd;
    }

    public static int zzg(byte[] bArr, int i, zzik zzikVar) throws zzlc {
        int iZzi = zzi(bArr, i, zzikVar);
        int i2 = zzikVar.zza;
        if (i2 >= 0) {
            if (i2 == 0) {
                zzikVar.zzc = "";
                return iZzi;
            }
            zzikVar.zzc = new String(bArr, iZzi, i2, zzla.zza);
            return iZzi + i2;
        }
        throw zzlc.zzf();
    }
}
