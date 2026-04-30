package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class zzair implements zzada {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzv zzb;
    private long zzA;
    private long zzB;

    @Nullable
    private zzaiq zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzadd zzI;
    private zzaem[] zzJ;
    private zzaem[] zzK;
    private boolean zzL;
    private long zzM;
    private final zzakg zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzeg zzg;
    private final zzeg zzh;
    private final zzeg zzi;
    private final byte[] zzj;
    private final zzeg zzk;
    private final zzagc zzl;
    private final zzeg zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzfq zzp;
    private final zzacp zzq;
    private zzgpe zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;

    @Nullable
    private zzeg zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    @Deprecated
    public zzair() {
        this(zzakg.zza, 32, null, null, zzgpe.zzi(), null);
    }

    private final void zzh() {
        this.zzs = 0;
        this.zzv = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:309:0x07b3, code lost:
    
        zzh();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x07b6, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzi(long r59) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instruction units count: 1975
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzair.zzi(long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final /* synthetic */ List zzb() {
        return this.zzr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ed, code lost:
    
        r21 = r7;
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f2, code lost:
    
        r21 = r7;
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f8, code lost:
    
        if ((r17 & 31) == r7) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01fe, code lost:
    
        if (java.util.Objects.equals(r10, "video/hevc") != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0206, code lost:
    
        if (com.google.android.gms.internal.ads.zzas.zze(r12.zzk, "video/hevc") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0209, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0211, code lost:
    
        if (((r17 & 126) >> 1) != 39) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0213, code lost:
    
        r5 = r29 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0216, code lost:
    
        r33 = r5;
        r21 = r7;
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x021d, code lost:
    
        r31.zzH = r5;
        r8.zzz(r11, r4);
        r31.zzE += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0227, code lost:
    
        if (r4 <= 0) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x022b, code lost:
    
        if (r31.zzG != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0234, code lost:
    
        if (com.google.android.gms.internal.ads.zzfm.zzc(r15, 4, r4, r2.zzg) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0236, code lost:
    
        r4 = r29 ? 1 : 0;
        r31.zzG = r4;
        r5 = r33;
        r18 = r7;
        r7 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0240, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0243, code lost:
    
        r5 = r33;
        r18 = r7;
        r7 = r21;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0252, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzb("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0253, code lost:
    
        r33 = r5;
        r21 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x025b, code lost:
    
        if (r31.zzH == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x025d, code lost:
    
        r5 = r31.zzi;
        r5.zza(r4);
        r32.zzc(r5.zzi(), 0, r31.zzF);
        r8.zzz(r5, r31.zzF);
        r4 = r31.zzF;
        r7 = com.google.android.gms.internal.ads.zzfm.zza(r5.zzi(), r5.zze());
        r5.zzh(0);
        r5.zzf(r7);
        r7 = r2.zzg.zzq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x028a, code lost:
    
        if (r7 != (-1)) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x028c, code lost:
    
        r7 = r31.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0292, code lost:
    
        if (r7.zzb() == 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0294, code lost:
    
        r7.zza(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0298, code lost:
    
        r10 = r31.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x029e, code lost:
    
        if (r10.zzb() == r7) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02a0, code lost:
    
        r10.zza(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02a3, code lost:
    
        r7 = r31.zzp;
        r7.zzc(r13, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02b0, code lost:
    
        if ((r33.zzg() & 4) == 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02b2, code lost:
    
        r7.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b6, code lost:
    
        r4 = r8.zzy(r32, r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02bd, code lost:
    
        r31.zzE += r4;
        r31.zzF -= r4;
        r5 = r33;
        r7 = r21;
        r4 = true;
        r12 = 0;
        r18 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02d1, code lost:
    
        r1 = r33.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02d7, code lost:
    
        if (r31.zzG != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02d9, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02dc, code lost:
    
        r24 = r1;
        r1 = r33.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02e2, code lost:
    
        if (r1 == null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02e4, code lost:
    
        r27 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02e9, code lost:
    
        r27 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02eb, code lost:
    
        r8.zzx(r13, r24, r31.zzD, 0, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02f8, code lost:
    
        r1 = r31.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02fe, code lost:
    
        if (r1.isEmpty() != false) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0300, code lost:
    
        r1 = (com.google.android.gms.internal.ads.zzaip) r1.removeFirst();
        r2 = r31.zzy;
        r7 = r1.zzc;
        r31.zzy = r2 - r7;
        r2 = r1.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0311, code lost:
    
        if (r1.zzb == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0313, code lost:
    
        r2 = r2 + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0315, code lost:
    
        r4 = r2;
        r1 = r31.zzJ;
        r2 = r1.length;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x031a, code lost:
    
        if (r10 >= r2) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x031c, code lost:
    
        r1[r10].zzx(r4, 1, r7, r31.zzy, null);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x032e, code lost:
    
        if (r33.zzh() != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0330, code lost:
    
        r31.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0333, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0334, code lost:
    
        r31.zzs = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0338, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x05e5, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzc("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a6, code lost:
    
        if (r31.zzs != 3) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        r31.zzD = r5.zzf();
        r2 = r5.zzd.zza.zzg.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ba, code lost:
    
        if (java.util.Objects.equals(r2, "video/avc") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bc, code lost:
    
        java.util.Objects.equals(r2, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bf, code lost:
    
        r31.zzG = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c5, code lost:
    
        if (r5.zzf >= r5.zzi) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
    
        r32.zzf(r31.zzD);
        r1 = r5.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d0, code lost:
    
        if (r1 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d3, code lost:
    
        r2 = r5.zzb;
        r3 = r2.zzn;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d9, code lost:
    
        if (r1 == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00db, code lost:
    
        r3.zzk(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e4, code lost:
    
        if (r2.zzb(r5.zzf) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e6, code lost:
    
        r3.zzk(r3.zzt() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:
    
        if (r5.zzh() != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f5, code lost:
    
        r31.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f7, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0100, code lost:
    
        if (r5.zzd.zza.zzh != r4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0102, code lost:
    
        r31.zzD -= 8;
        r32.zzf(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0119, code lost:
    
        if ("audio/ac4".equals(r5.zzd.zza.zzg.zzo) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011b, code lost:
    
        r31.zzE = r5.zzi(r31.zzD, 7);
        r2 = r31.zzD;
        r9 = r31.zzk;
        com.google.android.gms.internal.ads.zzace.zzc(r2, r9);
        r5.zza.zzz(r9, 7);
        r2 = r31.zzE + 7;
        r31.zzE = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0136, code lost:
    
        r2 = r5.zzi(r31.zzD, 0);
        r31.zzE = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013e, code lost:
    
        r31.zzD += r2;
        r31.zzs = 4;
        r31.zzF = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0148, code lost:
    
        r2 = r5.zzd.zza;
        r8 = r5.zza;
        r13 = r5.zzd();
        r9 = r2.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0154, code lost:
    
        if (r9 != 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0156, code lost:
    
        r2 = r31.zzE;
        r3 = r31.zzD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015a, code lost:
    
        if (r2 >= r3) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015c, code lost:
    
        r31.zzE += r8.zzy(r32, r3 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0167, code lost:
    
        r33 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016b, code lost:
    
        r11 = r31.zzh;
        r15 = r11.zzi();
        r15[0] = 0;
        r15[r4 ? 1 : 0] = 0;
        r15[r17] = 0;
        r7 = 4 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017b, code lost:
    
        r29 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0181, code lost:
    
        if (r31.zzE >= r31.zzD) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0183, code lost:
    
        r4 = r31.zzF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0185, code lost:
    
        if (r4 != 0) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018a, code lost:
    
        if (r31.zzK.length > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018e, code lost:
    
        if (r31.zzG != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0191, code lost:
    
        r4 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0193, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzfm.zzb(r2.zzg);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a2, code lost:
    
        if ((r9 + r4) <= (r31.zzD - r31.zzE)) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a4, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a6, code lost:
    
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a8, code lost:
    
        r32.zzc(r15, r7, r9 + r4);
        r11.zzh(0);
        r12 = r11.zzB();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b5, code lost:
    
        if (r12 < 0) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b7, code lost:
    
        r31.zzF = r12 - r4;
        r12 = r31.zzg;
        r12.zzh(0);
        r8.zzz(r12, 4);
        r31.zzE += 4;
        r31.zzD += r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d0, code lost:
    
        if (r31.zzK.length <= 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d2, code lost:
    
        if (r4 <= 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d4, code lost:
    
        r12 = r2.zzg;
        r17 = r15[4];
        r10 = com.google.android.gms.internal.ads.zzfm.zza;
        r10 = r12.zzo;
        r33 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e2, code lost:
    
        if (java.util.Objects.equals(r10, "video/avc") != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ea, code lost:
    
        if (com.google.android.gms.internal.ads.zzas.zze(r12.zzk, "video/avc") == false) goto L100;
     */
    @Override // com.google.android.gms.internal.ads.zzada
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzd(com.google.android.gms.internal.ads.zzadb r32, com.google.android.gms.internal.ads.zzaea r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2027
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzair.zzd(com.google.android.gms.internal.ads.zzadb, com.google.android.gms.internal.ads.zzaea):int");
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public /* synthetic */ zzada zzf() {
        return IL.ILil(this);
    }

    static {
        zzt zztVar = new zzt();
        zztVar.zzm("application/x-emsg");
        zzb = zztVar.zzM();
    }

    private static int zzj(int i) throws zzat {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw zzat.zzb(sb.toString(), null);
    }

    private static void zzk(zzeg zzegVar, int i, zzajh zzajhVar) throws zzat {
        zzegVar.zzh(i + 8);
        int iZzB = zzegVar.zzB();
        int i2 = zzaik.zza;
        if ((iZzB & 1) != 0) {
            throw zzat.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzB & 2) != 0;
        int iZzH = zzegVar.zzH();
        if (iZzH == 0) {
            Arrays.fill(zzajhVar.zzl, 0, zzajhVar.zze, false);
            return;
        }
        int i3 = zzajhVar.zze;
        if (iZzH != i3) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzH).length() + 58 + String.valueOf(i3).length());
            sb.append("Senc sample count ");
            sb.append(iZzH);
            sb.append(" is different from fragment sample count");
            sb.append(i3);
            throw zzat.zzb(sb.toString(), null);
        }
        Arrays.fill(zzajhVar.zzl, 0, iZzH, z);
        zzajhVar.zza(zzegVar.zzd());
        zzeg zzegVar2 = zzajhVar.zzn;
        zzegVar.zzm(zzegVar2.zzi(), 0, zzegVar2.zze());
        zzegVar2.zzh(0);
        zzajhVar.zzo = false;
    }

    private static Pair zzl(zzeg zzegVar, long j) throws zzat {
        long jZzJ;
        long jZzJ2;
        zzeg zzegVar2 = zzegVar;
        zzegVar2.zzh(8);
        int iZza = zzaik.zza(zzegVar2.zzB());
        zzegVar2.zzk(4);
        long jZzz = zzegVar2.zzz();
        if (iZza == 0) {
            jZzJ = zzegVar2.zzz();
            jZzJ2 = zzegVar2.zzz();
        } else {
            jZzJ = zzegVar2.zzJ();
            jZzJ2 = zzegVar2.zzJ();
        }
        long j2 = j + jZzJ2;
        long jZzt = zzep.zzt(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
        zzegVar2.zzk(2);
        int iZzt = zzegVar2.zzt();
        int[] iArr = new int[iZzt];
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        long[] jArr3 = new long[iZzt];
        long j3 = j2;
        long j4 = jZzt;
        int i = 0;
        while (i < iZzt) {
            int iZzB = zzegVar2.zzB();
            if ((Integer.MIN_VALUE & iZzB) != 0) {
                throw zzat.zzb("Unhandled indirect reference", null);
            }
            long jZzz2 = zzegVar2.zzz();
            iArr[i] = iZzB & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            jZzJ += jZzz2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jZzt2 = zzep.zzt(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
            jArr4[i] = jZzt2 - jArr5[i];
            zzegVar2.zzk(4);
            j3 += (long) iArr[i];
            i++;
            zzegVar2 = zzegVar;
            iZzt = iZzt;
            j4 = jZzt2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jZzt), new zzaco(iArr, jArr, jArr2, jArr3));
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zzc(zzadd zzaddVar) {
        int i;
        int i2 = this.zzd;
        if ((i2 & 32) == 0) {
            zzaddVar = new zzakj(zzaddVar, this.zzc);
        }
        this.zzI = zzaddVar;
        zzh();
        zzaem[] zzaemVarArr = new zzaem[2];
        this.zzJ = zzaemVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            zzaemVarArr[0] = this.zzI.zzu(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        zzaem[] zzaemVarArr2 = (zzaem[]) zzep.zzb(this.zzJ, i);
        this.zzJ = zzaemVarArr2;
        for (zzaem zzaemVar : zzaemVarArr2) {
            zzaemVar.zzu(zzb);
        }
        List list = this.zze;
        this.zzK = new zzaem[list.size()];
        while (i4 < this.zzK.length) {
            zzaem zzaemVarZzu = this.zzI.zzu(i3, 3);
            zzaemVarZzu.zzu((zzv) list.get(i4));
            this.zzK[i4] = zzaemVarZzu;
            i4++;
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zze(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((zzaiq) sparseArray.valueAt(i)).zzc();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzd();
        this.zzz = j2;
        this.zzn.clear();
        zzh();
    }

    public final /* synthetic */ void zzg(long j, zzeg zzegVar) {
        zzacn.zza(j, zzegVar, this.zzK);
    }

    public zzair(zzakg zzakgVar, int i, @Nullable zzem zzemVar, @Nullable zzajf zzajfVar, List list, @Nullable zzaem zzaemVar) {
        this.zzc = zzakgVar;
        this.zzd = i;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzagc();
        this.zzm = new zzeg(16);
        this.zzg = new zzeg(zzfm.zza);
        this.zzh = new zzeg(6);
        this.zzi = new zzeg();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzeg(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzgpe.zzi();
        this.zzA = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzI = zzadd.zza;
        this.zzJ = new zzaem[0];
        this.zzK = new zzaem[0];
        this.zzp = new zzfq(new zzfp() { // from class: com.google.android.gms.internal.ads.zzaio
            @Override // com.google.android.gms.internal.ads.zzfp
            public final /* synthetic */ void zza(long j, zzeg zzegVar) {
                this.zza.zzg(j, zzegVar);
            }
        });
        this.zzq = new zzacp();
        this.zzM = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0156  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.ads.zzq zzm(java.util.List r19) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzair.zzm(java.util.List):com.google.android.gms.internal.ads.zzq");
    }

    private static final zzail zzn(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzail) sparseArray.valueAt(0);
        }
        zzail zzailVar = (zzail) sparseArray.get(i);
        zzailVar.getClass();
        return zzailVar;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final boolean zza(zzadb zzadbVar) throws IOException {
        zzgpe zzgpeVarZzi;
        zzaeh zzaehVarZza = zzaje.zza(zzadbVar);
        if (zzaehVarZza != null) {
            zzgpeVarZzi = zzgpe.zzj(zzaehVarZza);
        } else {
            zzgpeVarZzi = zzgpe.zzi();
        }
        this.zzr = zzgpeVarZzi;
        if (zzaehVarZza == null) {
            return true;
        }
        return false;
    }
}
