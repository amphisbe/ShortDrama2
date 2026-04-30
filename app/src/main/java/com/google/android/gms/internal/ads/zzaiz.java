package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.container.Mp4Box;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzaiz implements zzada {
    public static final /* synthetic */ int zza = 0;
    private int zzA;

    @Nullable
    private zzafz zzB;
    private final zzakg zzb;
    private final int zzc;
    private final zzeg zzd;
    private final zzeg zze;
    private final zzeg zzf;
    private final zzeg zzg;
    private final ArrayDeque zzh;
    private final zzajd zzi;
    private final List zzj;
    private zzgpe zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzo;

    @Nullable
    private zzeg zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private boolean zzv;
    private long zzw;
    private zzadd zzx;
    private zzaiy[] zzy;

    @Nullable
    private long[][] zzz;

    @Deprecated
    public zzaiz() {
        this(zzakg.zza, 16);
    }

    private final void zzi() {
        this.zzl = 0;
        this.zzo = 0;
    }

    private static int zzl(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final /* synthetic */ List zzb() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public /* synthetic */ zzada zzf() {
        return IL.ILil(this);
    }

    public zzaiz(zzakg zzakgVar, int i) {
        this.zzb = zzakgVar;
        this.zzc = i;
        this.zzk = zzgpe.zzi();
        this.zzl = (i & 4) != 0 ? 3 : 0;
        this.zzi = new zzajd();
        this.zzj = new ArrayList();
        this.zzg = new zzeg(16);
        this.zzh = new ArrayDeque();
        this.zzd = new zzeg(zzfm.zza);
        this.zze = new zzeg(6);
        this.zzf = new zzeg();
        this.zzq = -1;
        this.zzx = zzadd.zza;
        this.zzy = new zzaiy[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    private final void zzj(long j) throws zzat {
        int i;
        boolean z;
        zzap zzapVar;
        int i2;
        int i3;
        int i4;
        ArrayDeque arrayDeque;
        List list;
        zzap zzapVar2;
        ArrayList arrayList;
        int i5 = 0;
        int i6 = 1;
        while (true) {
            ArrayDeque arrayDeque2 = this.zzh;
            if (arrayDeque2.isEmpty() || ((zzeu) arrayDeque2.peek()).zza != j) {
                break;
            }
            zzeu zzeuVar = (zzeu) arrayDeque2.pop();
            if (zzeuVar.zzd == 1836019574) {
                zzeu zzeuVarZzd = zzeuVar.zzd(Mp4Box.TYPE_meta);
                new ArrayList();
                zzap zzapVarZze = zzeuVarZzd != null ? zzaik.zze(zzeuVarZzd) : null;
                ArrayList arrayList2 = new ArrayList();
                ?? r12 = this.zzA == i6 ? i6 : i5;
                zzads zzadsVar = new zzads();
                zzev zzevVarZzc = zzeuVar.zzc(Mp4Box.TYPE_udta);
                if (zzevVarZzc != null) {
                    zzap zzapVarZzc = zzaik.zzc(zzevVarZzc);
                    zzadsVar.zza(zzapVarZzc);
                    zzapVar = zzapVarZzc;
                } else {
                    zzapVar = null;
                }
                zzev zzevVarZzc2 = zzeuVar.zzc(Mp4Box.TYPE_mvhd);
                zzevVarZzc2.getClass();
                zzao[] zzaoVarArr = new zzao[i6];
                zzaoVarArr[i5] = zzaik.zzd(zzevVarZzc2.zza);
                zzap zzapVar3 = new zzap(-9223372036854775807L, zzaoVarArr);
                int i7 = this.zzc;
                ArrayList arrayList3 = arrayList2;
                List listZzb = zzaik.zzb(zzeuVar, zzadsVar, -9223372036854775807L, null, i6 != (i7 & 1) ? i5 : i6, r12, zzaiw.zza, false);
                String strZza = zzaiu.zza(listZzb);
                int i8 = i5;
                int i9 = i8;
                z = i6;
                long j2 = -9223372036854775807L;
                int size = -1;
                while (i8 < listZzb.size()) {
                    zzaji zzajiVar = (zzaji) listZzb.get(i8);
                    if (zzajiVar.zzb == 0) {
                        i2 = i5;
                        arrayDeque = arrayDeque2;
                        list = listZzb;
                        i3 = i9;
                        arrayList = arrayList3;
                        i4 = i8;
                    } else {
                        zzajf zzajfVar = zzajiVar.zza;
                        i2 = i5;
                        zzadd zzaddVar = this.zzx;
                        i3 = i9 + 1;
                        int i10 = zzajfVar.zzb;
                        zzaiy zzaiyVar = new zzaiy(zzajfVar, zzajiVar, zzaddVar.zzu(i9, i10));
                        i4 = i8;
                        long j3 = zzajfVar.zze;
                        if (j3 == -9223372036854775807L) {
                            j3 = zzajiVar.zzh;
                        }
                        arrayDeque = arrayDeque2;
                        zzaem zzaemVar = zzaiyVar.zzc;
                        long jMax = Math.max(j2, j3);
                        zzv zzvVar = zzajfVar.zzg;
                        String str = zzvVar.zzo;
                        int i11 = "audio/true-hd".equals(str) ? zzajiVar.zze * 16 : zzajiVar.zze + 30;
                        zzt zztVarZza = zzvVar.zza();
                        zztVarZza.zzn(i11);
                        if (i10 == 2) {
                            int i12 = zzvVar.zzf;
                            if ((i7 & 8) != 0) {
                                i12 |= size == -1 ? z ? 1 : 0 : 2;
                            }
                            zztVarZza.zzg(i12);
                            i10 = 2;
                        }
                        zzait.zzb(i10, zzadsVar, zztVarZza);
                        zzap zzapVar4 = zzvVar.zzl;
                        List list2 = this.zzj;
                        if (list2.isEmpty()) {
                            list = listZzb;
                            zzapVar2 = null;
                        } else {
                            list = listZzb;
                            zzapVar2 = new zzap(list2);
                        }
                        zzap[] zzapVarArr = new zzap[3];
                        zzapVarArr[i2] = zzapVar2;
                        zzapVarArr[z ? 1 : 0] = zzapVar;
                        zzapVarArr[2] = zzapVar3;
                        zzait.zza(i10, zzapVarZze, zztVarZza, zzapVar4, zzapVarArr);
                        zztVarZza.zzl(strZza);
                        if (Objects.equals(str, "audio/mpeg")) {
                            zzaiyVar.zzf = zztVarZza.zzM();
                        } else {
                            zzaemVar.zzu(zztVarZza.zzM());
                        }
                        if (i10 == 2 && size == -1) {
                            size = arrayList3.size();
                        }
                        arrayList = arrayList3;
                        arrayList.add(zzaiyVar);
                        j2 = jMax;
                    }
                    i8 = i4 + 1;
                    arrayList3 = arrayList;
                    i5 = i2;
                    i9 = i3;
                    arrayDeque2 = arrayDeque;
                    listZzb = list;
                }
                ArrayDeque arrayDeque3 = arrayDeque2;
                int i13 = -1;
                zzaiy[] zzaiyVarArr = (zzaiy[]) arrayList3.toArray(new zzaiy[i5]);
                this.zzy = zzaiyVarArr;
                int length = zzaiyVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i14 = 0; i14 < zzaiyVarArr.length; i14++) {
                    jArr[i14] = new long[zzaiyVarArr[i14].zzb.zzb];
                    jArr2[i14] = zzaiyVarArr[i14].zzb.zzf[0];
                }
                i = 0;
                long j4 = 0;
                int i15 = 0;
                while (i15 < zzaiyVarArr.length) {
                    long j5 = Long.MAX_VALUE;
                    int i16 = i13;
                    for (int i17 = 0; i17 < zzaiyVarArr.length; i17++) {
                        if (!zArr[i17]) {
                            long j6 = jArr2[i17];
                            if (j6 <= j5) {
                                i16 = i17;
                                j5 = j6;
                            }
                        }
                    }
                    int i18 = iArr[i16];
                    long[] jArr3 = jArr[i16];
                    jArr3[i18] = j4;
                    zzaji zzajiVar2 = zzaiyVarArr[i16].zzb;
                    zzaiy[] zzaiyVarArr2 = zzaiyVarArr;
                    boolean[] zArr2 = zArr;
                    j4 += (long) zzajiVar2.zzd[i18];
                    int i19 = i18 + 1;
                    iArr[i16] = i19;
                    if (i19 < jArr3.length) {
                        jArr2[i16] = zzajiVar2.zzf[i19];
                    } else {
                        zArr2[i16] = z;
                        i15++;
                    }
                    zzaiyVarArr = zzaiyVarArr2;
                    zArr = zArr2;
                    i13 = -1;
                }
                this.zzz = jArr;
                this.zzx.zzv();
                this.zzx.zzw(new zzaix(j2, this.zzy, size));
                arrayDeque3.clear();
                this.zzl = 2;
            } else {
                i = i5;
                z = i6;
                if (!arrayDeque2.isEmpty()) {
                    ((zzeu) arrayDeque2.peek()).zzb(zzeuVar);
                }
            }
            i6 = z;
            i5 = i;
        }
        if (this.zzl != 2) {
            zzi();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final boolean zza(zzadb zzadbVar) throws IOException {
        zzaeh zzaehVarZzb = zzaje.zzb(zzadbVar, (this.zzc & 2) != 0);
        this.zzk = zzaehVarZzb != null ? zzgpe.zzj(zzaehVarZzb) : zzgpe.zzi();
        return zzaehVarZzb == null;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zzc(zzadd zzaddVar) {
        if ((this.zzc & 16) == 0) {
            zzaddVar = new zzakj(zzaddVar, this.zzb);
        }
        this.zzx = zzaddVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e4, code lost:
    
        if (java.util.Objects.equals(r5, "audio/mpeg") == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e6, code lost:
    
        r2 = r10.zzf;
        r4 = r37.zzf;
        r4.zza(4);
        r38.zzi(r4.zzi(), 0, 4);
        r38.zzl();
        r5 = new com.google.android.gms.internal.ads.zzadw();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0206, code lost:
    
        if (r5.zza(r4.zzB()) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0210, code lost:
    
        if (java.util.Objects.equals(r2.zzo, r5.zzb) != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0212, code lost:
    
        r2 = r2.zza();
        r4 = r5.zzb;
        r4.getClass();
        r2.zzm(r4);
        r2 = r2.zzM();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0222, code lost:
    
        r9.zzu(r2);
        r10.zzf = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0229, code lost:
    
        if (r14 == null) goto L328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x022b, code lost:
    
        r14.zzb(r38);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x022e, code lost:
    
        r2 = r37.zzs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0230, code lost:
    
        if (r2 >= r3) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0232, code lost:
    
        r2 = r9.zzy(r38, r3 - r2, false);
        r37.zzr += r2;
        r37.zzs += r2;
        r37.zzt -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0249, code lost:
    
        r16 = r15.zzf[r11];
        r1 = r15.zzg[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0253, code lost:
    
        if (r37.zzu != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0255, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0258, code lost:
    
        if (r14 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x025a, code lost:
    
        r15 = r9;
        r14.zzc(r15, r16, r1, r18, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x026f, code lost:
    
        if ((r11 + 1) != r15.zzb) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0271, code lost:
    
        r14.zzd(r15, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0276, code lost:
    
        r9.zzx(r16, r1, r18, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0284, code lost:
    
        r10.zze++;
        r37.zzq = -1;
        r37.zzr = 0;
        r37.zzs = 0;
        r37.zzt = 0;
        r37.zzu = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0296, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0297, code lost:
    
        r39.zza = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0299, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x029a, code lost:
    
        r3 = r37.zzn - ((long) r37.zzo);
        r5 = r38.zzn() + r3;
        r7 = r37.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02ad, code lost:
    
        if (r7 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02af, code lost:
    
        r38.zzc(r7.zzi(), r37.zzo, (int) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02bb, code lost:
    
        if (r37.zzm != 1718909296) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02bd, code lost:
    
        r37.zzv = true;
        r7.zzh(8);
        r3 = zzl(r7.zzB());
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02cb, code lost:
    
        if (r3 == 0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        r7 = r38.zzn();
        r14 = r37.zzq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02ce, code lost:
    
        r7.zzk(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02d6, code lost:
    
        if (r7.zzd() <= 0) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02d8, code lost:
    
        r3 = zzl(r7.zzB());
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02e0, code lost:
    
        if (r3 == 0) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02e3, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02e4, code lost:
    
        r37.zzA = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02e6, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r14 != (-1)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02e8, code lost:
    
        r3 = r37.zzh;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02ee, code lost:
    
        if (r3.isEmpty() != false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02f0, code lost:
    
        ((com.google.android.gms.internal.ads.zzeu) r3.peek()).zza(new com.google.android.gms.internal.ads.zzev(r37.zzm, r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0303, code lost:
    
        if (r37.zzv != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x030a, code lost:
    
        if (r37.zzm != 1835295092) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x030c, code lost:
    
        r37.zzA = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0311, code lost:
    
        if (r3 >= 262144) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        r21 = r6;
        r28 = r21 == true ? 1 : 0;
        r26 = -1;
        r27 = -1;
        r19 = Long.MAX_VALUE;
        r22 = Long.MAX_VALUE;
        r24 = Long.MAX_VALUE;
        r14 = 0;
        r29 = 262144;
        r21 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0313, code lost:
    
        r38.zzf((int) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0318, code lost:
    
        r39.zza = r38.zzn() + r3;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0320, code lost:
    
        zzj(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0323, code lost:
    
        if (r3 == false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0329, code lost:
    
        if (r37.zzl == 2) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x032b, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        r15 = r37.zzy;
        r31 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r14 >= r15.length) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        r10 = r15[r14];
        r11 = r10.zze;
        r10 = r10.zzb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r11 != r10.zzb) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r15 = r10.zzc[r11];
        r10 = r37.zzz;
        r10.getClass();
        r33 = r10[r14][r11];
        r15 = r15 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r15 < r31) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (r15 < 262144) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        r10 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r10 != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r28 != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        r11 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        if (r10 != r11) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        if (r15 >= r24) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r28 = r10;
        r27 = r14;
        r24 = r15;
        r22 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        r28 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008e, code lost:
    
        if (r33 >= r19) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        r21 = r10;
        r26 = r14;
        r19 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0096, code lost:
    
        r14 = r14 + r6;
        r10 = r31;
        r21 = r21;
        r28 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
    
        if (r19 == Long.MAX_VALUE) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009e, code lost:
    
        if (r21 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a7, code lost:
    
        if (r22 < (r19 + 10485760)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        r14 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        r14 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        r37.zzq = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b0, code lost:
    
        if (r14 != (-1)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b2, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b3, code lost:
    
        r31 = 0;
        r29 = 262144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
    
        r10 = r37.zzy[r14];
        r14 = r10.zzc;
        r11 = r10.zze;
        r15 = r10.zzb;
        r19 = r14;
        r13 = r15.zzc[r11] + r37.zzw;
        r12 = r15.zzd;
        r17 = r12[r11];
        r23 = false;
        r14 = r10.zzd;
        r20 = 4;
        r7 = (r13 - r7) + ((long) r37.zzr);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e1, code lost:
    
        if (r7 < r31) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e5, code lost:
    
        if (r7 < r29) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00eb, code lost:
    
        r2 = r10.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f0, code lost:
    
        if (r2.zzh != 1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f2, code lost:
    
        r7 = r7 + 8;
        r17 = r17 - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f7, code lost:
    
        r3 = r17;
        r38.zzf((int) r7);
        r4 = r2.zzg;
        r5 = r4.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0107, code lost:
    
        if (java.util.Objects.equals(r5, "video/avc") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0109, code lost:
    
        java.util.Objects.equals(r5, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010e, code lost:
    
        r37.zzu = true;
        r2 = r2.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0113, code lost:
    
        if (r2 == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0115, code lost:
    
        r5 = r37.zze;
        r7 = r5.zzi();
        r7[0] = 0;
        r7[1] = 0;
        r7[2] = 0;
        r6 = 4 - r2;
        r3 = r3 + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0126, code lost:
    
        if (r37.zzs >= r3) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0128, code lost:
    
        r8 = r37.zzt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012a, code lost:
    
        if (r8 != 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012e, code lost:
    
        if (r37.zzu != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r7 == r6) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x013a, code lost:
    
        if ((com.google.android.gms.internal.ads.zzfm.zzb(r4) + r2) > (r12[r11] - r37.zzr)) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013c, code lost:
    
        r8 = com.google.android.gms.internal.ads.zzfm.zzb(r4);
        r9 = r2 + r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0143, code lost:
    
        r9 = r2;
        r8 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0146, code lost:
    
        r38.zzc(r7, r6, r9);
        r37.zzr += r9;
        r9 = r23;
        r5.zzh(r9);
        r13 = r5.zzB();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0157, code lost:
    
        if (r13 < 0) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0159, code lost:
    
        r37.zzt = r13 - r8;
        r13 = r37.zzd;
        r13.zzh(r9);
        r17 = r2;
        r9 = r19;
        r2 = r20;
        r9.zzz(r13, r2);
        r37.zzs += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016f, code lost:
    
        if (r8 <= 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0171, code lost:
    
        r9.zzz(r5, r8);
        r37.zzs += r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017d, code lost:
    
        if (com.google.android.gms.internal.ads.zzfm.zzc(r7, r2, r8, r4) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == 2) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017f, code lost:
    
        r37.zzu = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0182, code lost:
    
        r19 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0184, code lost:
    
        r2 = r17;
        r20 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0188, code lost:
    
        r23 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x018b, code lost:
    
        r20 = r2;
        r19 = r9;
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0199, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzb("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019a, code lost:
    
        r17 = r2;
        r8 = r19.zzy(r38, r8, r23);
        r37.zzr += r8;
        r37.zzs += r8;
        r37.zzt -= r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01b4, code lost:
    
        r9 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b6, code lost:
    
        r18 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r37.zzi.zzb(r38, r39, r37.zzj);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ba, code lost:
    
        r9 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c2, code lost:
    
        if ("audio/ac4".equals(r5) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01c6, code lost:
    
        if (r37.zzs != 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c8, code lost:
    
        r2 = r37.zzf;
        com.google.android.gms.internal.ads.zzace.zzc(r3, r2);
        r13 = 7;
        r9.zzz(r2, 7);
        r37.zzs += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d7, code lost:
    
        r13 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d8, code lost:
    
        r3 = r3 + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01dc, code lost:
    
        if (r10.zzf == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r39.zza != 0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r38v0, types: [com.google.android.gms.internal.ads.zzadb, com.google.android.gms.internal.ads.zzj] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v31 */
    @Override // com.google.android.gms.internal.ads.zzada
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzd(com.google.android.gms.internal.ads.zzadb r38, com.google.android.gms.internal.ads.zzaea r39) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaiz.zzd(com.google.android.gms.internal.ads.zzadb, com.google.android.gms.internal.ads.zzaea):int");
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zze(long j, long j2) {
        this.zzh.clear();
        this.zzo = 0;
        this.zzq = -1;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        this.zzu = false;
        if (j == 0) {
            if (this.zzl != 3) {
                zzi();
                return;
            } else {
                this.zzi.zza();
                this.zzj.clear();
                return;
            }
        }
        for (zzaiy zzaiyVar : this.zzy) {
            zzaji zzajiVar = zzaiyVar.zzb;
            int iZza = zzajiVar.zza(j2);
            if (iZza == -1) {
                iZza = zzajiVar.zzb(j2);
            }
            zzaiyVar.zze = iZza;
            zzaen zzaenVar = zzaiyVar.zzd;
            if (zzaenVar != null) {
                zzaenVar.zza();
            }
        }
    }

    public static /* synthetic */ long zzg(zzaji zzajiVar, long j, long j2) {
        int iZzk = zzk(zzajiVar, j);
        if (iZzk == -1) {
            return j2;
        }
        return Math.min(zzajiVar.zzc[iZzk], j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzk(zzaji zzajiVar, long j) {
        int iZza = zzajiVar.zza(j);
        if (iZza == -1) {
            return zzajiVar.zzb(j);
        }
        return iZza;
    }
}
