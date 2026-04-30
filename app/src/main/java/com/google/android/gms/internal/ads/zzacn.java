package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzacn {
    private static int zzc(zzeg zzegVar) {
        int i = 0;
        while (zzegVar.zzd() != 0) {
            int iZzs = zzegVar.zzs();
            i += iZzs;
            if (iZzs != 255) {
                return i;
            }
        }
        return -1;
    }

    public static void zzb(long j, zzeg zzegVar, zzaem[] zzaemVarArr) {
        int iZzs = zzegVar.zzs();
        if ((iZzs & 64) != 0) {
            int i = iZzs & 31;
            zzegVar.zzk(1);
            int iZzg = zzegVar.zzg();
            for (zzaem zzaemVar : zzaemVarArr) {
                int i2 = i * 3;
                zzegVar.zzh(iZzg);
                zzaemVar.zzz(zzegVar, i2);
                zzgmd.zzh(j != -9223372036854775807L);
                zzaemVar.zzx(j, 1, i2, 0, null);
            }
        }
    }

    public static void zza(long j, zzeg zzegVar, zzaem[] zzaemVarArr) {
        int iZzB;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (zzegVar.zzd() > 1) {
                int iZzc = zzc(zzegVar);
                int iZzc2 = zzc(zzegVar);
                int iZzg = zzegVar.zzg() + iZzc2;
                if (iZzc2 != -1 && iZzc2 <= zzegVar.zzd()) {
                    if (iZzc == 4 && iZzc2 >= 8) {
                        int iZzs = zzegVar.zzs();
                        int iZzt = zzegVar.zzt();
                        if (iZzt == 49) {
                            iZzB = zzegVar.zzB();
                            iZzt = 49;
                        } else {
                            iZzB = 0;
                        }
                        int iZzs2 = zzegVar.zzs();
                        if (iZzt == 47) {
                            zzegVar.zzk(1);
                            iZzt = 47;
                        }
                        if (iZzs != 181 || ((iZzt != 49 && iZzt != 47) || iZzs2 != 3)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (iZzt == 49) {
                            if (iZzB != 1195456820) {
                                z2 = false;
                            }
                            z &= z2;
                        }
                        if (z) {
                            zzb(j, zzegVar, zzaemVarArr);
                        }
                    }
                } else {
                    zzdt.zzc("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    iZzg = zzegVar.zze();
                }
                zzegVar.zzh(iZzg);
            } else {
                return;
            }
        }
    }
}
