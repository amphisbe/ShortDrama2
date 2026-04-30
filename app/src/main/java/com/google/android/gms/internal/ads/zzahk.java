package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzahk implements zzada {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final byte[] zze;
    private static final UUID zzf;
    private static final Map zzg;
    private long zzA;
    private long zzB;
    private boolean zzC;
    private boolean zzD;

    @Nullable
    private zzahj zzE;
    private boolean zzF;
    private int zzG;
    private long zzH;
    private final SparseArray zzI;
    private boolean zzJ;
    private long zzK;
    private int zzL;
    private long zzM;
    private int zzN;
    private boolean zzO;
    private long zzP;
    private long zzQ;
    private long zzR;
    private boolean zzS;
    private int zzT;
    private long zzU;
    private long zzV;
    private int zzW;
    private int zzX;
    private int[] zzY;
    private int zzZ;
    private int zzaa;
    private int zzab;
    private int zzac;
    private boolean zzad;
    private long zzae;
    private int zzaf;
    private int zzag;
    private int zzah;
    private boolean zzai;
    private boolean zzaj;
    private boolean zzak;
    private int zzal;
    private byte zzam;
    private boolean zzan;
    private zzadd zzao;
    private final zzahd zzap;
    private final zzahm zzh;
    private final SparseArray zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final zzakg zzl;
    private final zzeg zzm;
    private final zzeg zzn;
    private final zzeg zzo;
    private final zzeg zzp;
    private final zzeg zzq;
    private final zzeg zzr;
    private final zzeg zzs;
    private final zzeg zzt;
    private final zzeg zzu;
    private final zzeg zzv;
    private ByteBuffer zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    @Deprecated
    public zzahk() {
        this(new zzahd(), 2, zzakg.zza);
    }

    private final void zzu() {
        this.zzaf = 0;
        this.zzag = 0;
        this.zzah = 0;
        this.zzai = false;
        this.zzaj = false;
        this.zzak = false;
        this.zzal = 0;
        this.zzam = (byte) 0;
        this.zzan = false;
        this.zzr.zza(0);
    }

    private final void zzv(zzadb zzadbVar, byte[] bArr, int i) throws IOException {
        int length = bArr.length;
        int i2 = length + i;
        zzeg zzegVar = this.zzs;
        if (zzegVar.zzj() < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2 + i);
            zzegVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, zzegVar.zzi(), 0, length);
        }
        zzadbVar.zzc(zzegVar.zzi(), length, i);
        zzegVar.zzh(0);
        zzegVar.zzf(i2);
    }

    private static byte[] zzw(long j, String str, long j2) {
        zzgmd.zza(j != -9223372036854775807L);
        Locale locale = Locale.US;
        int i = (int) (j / 3600000000L);
        Integer numValueOf = Integer.valueOf(i);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i2);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2)));
        String str3 = zzep.zza;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public /* synthetic */ List zzb() {
        return IL.IL1Iii(this);
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final int zzd(zzadb zzadbVar, zzaea zzaeaVar) throws IOException {
        int i = 0;
        this.zzS = false;
        while (!this.zzS) {
            if (this.zzap.zzc(zzadbVar)) {
                long jZzn = zzadbVar.zzn();
                if (this.zzO) {
                    this.zzQ = jZzn;
                    zzaeaVar.zza = this.zzP;
                    this.zzO = false;
                    return 1;
                }
                if (this.zzF) {
                    long j = this.zzQ;
                    if (j != -1) {
                        zzaeaVar.zza = j;
                        this.zzQ = -1L;
                        return 1;
                    }
                }
            } else {
                while (true) {
                    SparseArray sparseArray = this.zzi;
                    if (i >= sparseArray.size()) {
                        return -1;
                    }
                    zzahj zzahjVar = (zzahj) sparseArray.valueAt(i);
                    zzahjVar.zzb();
                    zzaen zzaenVar = zzahjVar.zzU;
                    if (zzaenVar != null) {
                        zzaenVar.zzd(zzahjVar.zzY, zzahjVar.zzj);
                    }
                    i++;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public /* synthetic */ zzada zzf() {
        return IL.ILil(this);
    }

    static {
        String str = zzep.zza;
        zzc = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        zzd = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zze = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zzf = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", Integer.valueOf(SubsamplingScaleImageView.ORIENTATION_180));
        map.put("htc_video_rotA-270", Integer.valueOf(SubsamplingScaleImageView.ORIENTATION_270));
        zzg = Collections.unmodifiableMap(map);
    }

    public zzahk(zzahd zzahdVar, int i, zzakg zzakgVar) {
        this.zzy = -1L;
        this.zzz = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzK = -9223372036854775807L;
        this.zzL = -1;
        this.zzM = -1L;
        this.zzN = -1;
        this.zzP = -1L;
        this.zzQ = -1L;
        this.zzR = -9223372036854775807L;
        this.zzap = zzahdVar;
        zzahdVar.zza(new zzahf(this, null));
        this.zzl = zzakgVar;
        this.zzI = new SparseArray();
        this.zzj = 1 == ((i & 1) ^ 1);
        this.zzk = (i & 2) == 0;
        this.zzh = new zzahm();
        this.zzi = new SparseArray();
        this.zzo = new zzeg(4);
        this.zzp = new zzeg(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzq = new zzeg(4);
        this.zzm = new zzeg(zzfm.zza);
        this.zzn = new zzeg(4);
        this.zzr = new zzeg();
        this.zzs = new zzeg();
        this.zzt = new zzeg(8);
        this.zzu = new zzeg();
        this.zzv = new zzeg();
        this.zzY = new int[1];
        this.zzD = true;
    }

    private final void zzA() {
        if (!this.zzD) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i >= sparseArray.size()) {
                zzadd zzaddVar = this.zzao;
                zzaddVar.getClass();
                zzaddVar.zzv();
                this.zzD = false;
                return;
            }
            if (((zzahj) sparseArray.valueAt(i)).zzV) {
                return;
            } else {
                i++;
            }
        }
    }

    private final void zzp(int i) throws zzat {
        if (this.zzE != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw zzat.zzb(sb.toString(), null);
    }

    private final void zzq(int i) throws zzat {
        if (this.zzJ) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a Cues");
        throw zzat.zzb(sb.toString(), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzr(com.google.android.gms.internal.ads.zzahj r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahk.zzr(com.google.android.gms.internal.ads.zzahj, long, int, int, int):void");
    }

    private final void zzs(zzadb zzadbVar, int i) throws IOException {
        zzeg zzegVar = this.zzo;
        if (zzegVar.zze() >= i) {
            return;
        }
        if (zzegVar.zzj() < i) {
            int iZzj = zzegVar.zzj();
            zzegVar.zzc(Math.max(iZzj + iZzj, i));
        }
        zzadbVar.zzc(zzegVar.zzi(), zzegVar.zze(), i - zzegVar.zze());
        zzegVar.zzf(i);
    }

    private final int zzt(zzadb zzadbVar, zzahj zzahjVar, int i, boolean z) throws IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(zzahjVar.zzc)) {
            zzv(zzadbVar, zzb, i);
            int i3 = this.zzag;
            zzu();
            return i3;
        }
        if ("S_TEXT/ASS".equals(zzahjVar.zzc) || "S_TEXT/SSA".equals(zzahjVar.zzc)) {
            zzv(zzadbVar, zzd, i);
            int i4 = this.zzag;
            zzu();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(zzahjVar.zzc)) {
            zzv(zzadbVar, zze, i);
            int i5 = this.zzag;
            zzu();
            return i5;
        }
        if (zzahjVar.zzV) {
            zzahjVar.zzZ.getClass();
            int i6 = zzacz.zza;
            zzeg zzegVar = new zzeg(i);
            if (zzadbVar.zzh(zzegVar.zzi(), 0, i, true)) {
                zzadbVar.zzl();
                if (zzacz.zza(zzegVar.zzr()) == 1 && zzegVar.zzd() >= 10) {
                    byte[] bArr = new byte[10];
                    zzegVar.zzm(bArr, 0, 10);
                    zzegVar.zzh(0);
                    int iZzc = zzacz.zzc(bArr);
                    if (zzegVar.zzd() >= iZzc + 4) {
                        zzegVar.zzk(iZzc);
                        if (zzacz.zza(zzegVar.zzB()) == 2) {
                            zzt zztVarZza = zzahjVar.zzZ.zza();
                            zztVarZza.zzm("audio/vnd.dts.hd");
                            zzahjVar.zzZ = zztVarZza.zzM();
                        }
                    }
                }
            }
            zzahjVar.zzY.zzu(zzahjVar.zzZ);
            zzahjVar.zzV = false;
            zzA();
        }
        zzaem zzaemVar = zzahjVar.zzY;
        if (!this.zzai) {
            if (zzahjVar.zzh) {
                this.zzab &= -1073741825;
                if (!this.zzaj) {
                    zzeg zzegVar2 = this.zzo;
                    zzadbVar.zzc(zzegVar2.zzi(), 0, 1);
                    this.zzaf++;
                    if ((zzegVar2.zzi()[0] & 128) == 128) {
                        throw zzat.zzb("Extension bit is set in signal byte", null);
                    }
                    this.zzam = zzegVar2.zzi()[0];
                    this.zzaj = true;
                }
                byte b = this.zzam;
                if ((b & 1) == 1) {
                    int i7 = b & 2;
                    this.zzab |= 1073741824;
                    if (!this.zzan) {
                        zzeg zzegVar3 = this.zzt;
                        zzadbVar.zzc(zzegVar3.zzi(), 0, 8);
                        this.zzaf += 8;
                        this.zzan = true;
                        zzeg zzegVar4 = this.zzo;
                        zzegVar4.zzi()[0] = (byte) ((i7 != 2 ? 0 : 128) | 8);
                        zzegVar4.zzh(0);
                        zzaemVar.zzw(zzegVar4, 1, 1);
                        this.zzag++;
                        zzegVar3.zzh(0);
                        zzaemVar.zzw(zzegVar3, 8, 1);
                        this.zzag += 8;
                    }
                    if (i7 == 2) {
                        if (!this.zzak) {
                            zzeg zzegVar5 = this.zzo;
                            zzadbVar.zzc(zzegVar5.zzi(), 0, 1);
                            this.zzaf++;
                            zzegVar5.zzh(0);
                            this.zzal = zzegVar5.zzs();
                            this.zzak = true;
                        }
                        int i8 = this.zzal * 4;
                        zzeg zzegVar6 = this.zzo;
                        zzegVar6.zza(i8);
                        zzadbVar.zzc(zzegVar6.zzi(), 0, i8);
                        this.zzaf += i8;
                        int i9 = (this.zzal >> 1) + 1;
                        int i10 = (i9 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzw;
                        if (byteBuffer == null || byteBuffer.capacity() < i10) {
                            this.zzw = ByteBuffer.allocate(i10);
                        }
                        this.zzw.position(0);
                        this.zzw.putShort((short) i9);
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            i2 = this.zzal;
                            if (i11 >= i2) {
                                break;
                            }
                            int iZzH = zzegVar6.zzH();
                            int i13 = iZzH - i12;
                            if (i11 % 2 == 0) {
                                this.zzw.putShort((short) i13);
                            } else {
                                this.zzw.putInt(i13);
                            }
                            i11++;
                            i12 = iZzH;
                        }
                        int i14 = (i - this.zzaf) - i12;
                        if ((i2 & 1) == 1) {
                            this.zzw.putInt(i14);
                        } else {
                            this.zzw.putShort((short) i14);
                            this.zzw.putInt(0);
                        }
                        zzeg zzegVar7 = this.zzu;
                        zzegVar7.zzb(this.zzw.array(), i10);
                        zzaemVar.zzw(zzegVar7, i10, 1);
                        this.zzag += i10;
                    }
                }
            } else {
                byte[] bArr2 = zzahjVar.zzi;
                if (bArr2 != null) {
                    this.zzr.zzb(bArr2, bArr2.length);
                }
            }
            if (!"A_OPUS".equals(zzahjVar.zzc) ? zzahjVar.zzg > 0 : z) {
                this.zzab |= 268435456;
                this.zzv.zza(0);
                int iZze = (this.zzr.zze() + i) - this.zzaf;
                zzeg zzegVar8 = this.zzo;
                zzegVar8.zza(4);
                zzegVar8.zzi()[0] = (byte) ((iZze >> 24) & 255);
                zzegVar8.zzi()[1] = (byte) ((iZze >> 16) & 255);
                zzegVar8.zzi()[2] = (byte) ((iZze >> 8) & 255);
                zzegVar8.zzi()[3] = (byte) (iZze & 255);
                zzaemVar.zzw(zzegVar8, 4, 2);
                this.zzag += 4;
            }
            this.zzai = true;
        }
        zzeg zzegVar9 = this.zzr;
        int iZze2 = i + zzegVar9.zze();
        if (!"V_MPEG4/ISO/AVC".equals(zzahjVar.zzc) && !"V_MPEGH/ISO/HEVC".equals(zzahjVar.zzc)) {
            if (zzahjVar.zzU != null) {
                zzgmd.zzh(zzegVar9.zze() == 0);
                zzahjVar.zzU.zzb(zzadbVar);
            }
            while (true) {
                int i15 = this.zzaf;
                if (i15 >= iZze2) {
                    break;
                }
                int iZzx = zzx(zzadbVar, zzaemVar, iZze2 - i15);
                this.zzaf += iZzx;
                this.zzag += iZzx;
            }
        } else {
            zzeg zzegVar10 = this.zzn;
            byte[] bArrZzi = zzegVar10.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 0;
            bArrZzi[2] = 0;
            int i16 = zzahjVar.zzaa;
            int i17 = 4 - i16;
            while (this.zzaf < iZze2) {
                int i18 = this.zzah;
                if (i18 == 0) {
                    int iMin = Math.min(i16, zzegVar9.zzd());
                    zzadbVar.zzc(bArrZzi, i17 + iMin, i16 - iMin);
                    if (iMin > 0) {
                        zzegVar9.zzm(bArrZzi, i17, iMin);
                    }
                    this.zzaf += i16;
                    zzegVar10.zzh(0);
                    this.zzah = zzegVar10.zzH();
                    zzeg zzegVar11 = this.zzm;
                    zzegVar11.zzh(0);
                    zzaemVar.zzz(zzegVar11, 4);
                    this.zzag += 4;
                } else {
                    int iZzx2 = zzx(zzadbVar, zzaemVar, i18);
                    this.zzaf += iZzx2;
                    this.zzag += iZzx2;
                    this.zzah -= iZzx2;
                }
            }
        }
        if ("A_VORBIS".equals(zzahjVar.zzc)) {
            zzeg zzegVar12 = this.zzp;
            zzegVar12.zzh(0);
            zzaemVar.zzz(zzegVar12, 4);
            this.zzag += 4;
        }
        int i19 = this.zzag;
        zzu();
        return i19;
    }

    private final int zzx(zzadb zzadbVar, zzaem zzaemVar, int i) throws IOException {
        zzeg zzegVar = this.zzr;
        int iZzd = zzegVar.zzd();
        if (iZzd <= 0) {
            return zzaemVar.zzy(zzadbVar, i, false);
        }
        int iMin = Math.min(i, iZzd);
        zzaemVar.zzz(zzegVar, iMin);
        return iMin;
    }

    private final long zzy(long j) throws zzat {
        long j2 = this.zzz;
        if (j2 != -9223372036854775807L) {
            return zzep.zzt(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw zzat.zzb("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static int[] zzz(@Nullable int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final boolean zza(zzadb zzadbVar) throws IOException {
        return new zzahl().zza(zzadbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zzc(zzadd zzaddVar) {
        if (this.zzk) {
            zzaddVar = new zzakj(zzaddVar, this.zzl);
        }
        this.zzao = zzaddVar;
    }

    @CallSuper
    public final void zzg(int i, long j, long j2) throws zzat {
        zzadd zzaddVar = this.zzao;
        zzaddVar.getClass();
        if (i == 160) {
            this.zzad = false;
            this.zzae = 0L;
            return;
        }
        if (i == 174) {
            zzahj zzahjVar = new zzahj();
            this.zzE = zzahjVar;
            zzahjVar.zza = this.zzC;
            return;
        }
        if (i == 183) {
            zzq(i);
            this.zzL = -1;
            this.zzM = -1L;
            return;
        }
        if (i == 187) {
            zzq(i);
            this.zzK = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            this.zzG = -1;
            this.zzH = -1L;
            return;
        }
        if (i == 20533) {
            zzp(i);
            this.zzE.zzh = true;
            return;
        }
        if (i == 21968) {
            zzp(i);
            this.zzE.zzy = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.zzy;
            if (j3 != -1 && j3 != j) {
                throw zzat.zzb("Multiple Segment elements not supported", null);
            }
            this.zzy = j;
            this.zzx = j2;
            return;
        }
        if (i == 475249515) {
            this.zzJ = true;
            return;
        }
        if (i == 524531317 && !this.zzF) {
            if (this.zzj && this.zzP != -1) {
                this.zzO = true;
            } else {
                zzaddVar.zzw(new zzaec(this.zzB, 0L));
                this.zzF = true;
            }
        }
    }

    @CallSuper
    public final void zzh(int i) throws zzat {
        int i2;
        int i3;
        zzadd zzaddVar = this.zzao;
        zzaddVar.getClass();
        if (i == 160) {
            if (this.zzT == 2) {
                zzahj zzahjVar = (zzahj) this.zzi.get(this.zzZ);
                zzahjVar.zzb();
                if (this.zzae > 0 && "A_OPUS".equals(zzahjVar.zzc)) {
                    zzeg zzegVar = this.zzv;
                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzae).array();
                    zzegVar.zzb(bArrArray, bArrArray.length);
                }
                int i4 = 0;
                for (int i5 = 0; i5 < this.zzX; i5++) {
                    i4 += this.zzY[i5];
                }
                int i6 = 0;
                while (i6 < this.zzX) {
                    long j = this.zzU + ((long) ((zzahjVar.zzf * i6) / 1000));
                    int i7 = this.zzab;
                    if (i6 == 0) {
                        if (!this.zzad) {
                            i7 |= 1;
                        }
                        i2 = 0;
                    } else {
                        i2 = i6;
                    }
                    int i8 = this.zzY[i2];
                    int i9 = i4 - i8;
                    zzr(zzahjVar, j, i7, i8, i9);
                    i6 = i2 + 1;
                    i4 = i9;
                }
                this.zzT = 0;
                return;
            }
            return;
        }
        if (i != 174) {
            if (i == 183) {
                zzq(i);
                if (this.zzK == -9223372036854775807L || (i3 = this.zzL) == -1 || this.zzM == -1) {
                    return;
                }
                SparseArray sparseArray = this.zzI;
                List arrayList = (List) sparseArray.get(i3);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    sparseArray.put(this.zzL, arrayList);
                }
                arrayList.add(new zzahh(this.zzK, this.zzy + this.zzM));
                return;
            }
            if (i == 19899) {
                int i10 = this.zzG;
                if (i10 != -1) {
                    long j2 = this.zzH;
                    if (j2 != -1) {
                        if (i10 == 475249515) {
                            this.zzP = j2;
                            return;
                        }
                        return;
                    }
                }
                throw zzat.zzb("Mandatory element SeekID or SeekPosition not found", null);
            }
            if (i == 25152) {
                zzp(i);
                zzahj zzahjVar2 = this.zzE;
                if (zzahjVar2.zzh) {
                    if (zzahjVar2.zzj == null) {
                        throw zzat.zzb("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    zzahjVar2.zzl = new zzq(null, new zzp(zzg.zza, null, "video/webm", this.zzE.zzj.zzb));
                    return;
                }
                return;
            }
            if (i == 28032) {
                zzp(i);
                zzahj zzahjVar3 = this.zzE;
                if (zzahjVar3.zzh && zzahjVar3.zzi != null) {
                    throw zzat.zzb("Combining encryption and compression is not supported", null);
                }
                return;
            }
            if (i == 357149030) {
                if (this.zzz == -9223372036854775807L) {
                    this.zzz = 1000000L;
                }
                long j3 = this.zzA;
                if (j3 != -9223372036854775807L) {
                    this.zzB = zzy(j3);
                    return;
                }
                return;
            }
            if (i != 374648427) {
                if (i != 475249515) {
                    return;
                }
                if (!this.zzF) {
                    int i11 = 0;
                    while (true) {
                        SparseArray sparseArray2 = this.zzI;
                        if (i11 >= sparseArray2.size()) {
                            break;
                        }
                        if (((List) sparseArray2.valueAt(i11)).isEmpty()) {
                            i11++;
                        } else {
                            if (this.zzB == -9223372036854775807L) {
                                break;
                            }
                            for (int i12 = 0; i12 < sparseArray2.size(); i12++) {
                                Collections.sort((List) sparseArray2.valueAt(i12));
                            }
                            this.zzao.zzw(new zzahi(sparseArray2, this.zzB, this.zzN, this.zzy, this.zzx));
                        }
                    }
                    this.zzao.zzw(new zzaec(this.zzB, 0L));
                    this.zzF = true;
                }
                this.zzJ = false;
                return;
            }
            SparseArray sparseArray3 = this.zzi;
            if (sparseArray3.size() == 0) {
                throw zzat.zzb("No valid tracks were found", null);
            }
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            for (int i17 = 0; i17 < sparseArray3.size(); i17++) {
                zzahj zzahjVar4 = (zzahj) sparseArray3.valueAt(i17);
                int i18 = zzahjVar4.zze;
                if (i18 == 2) {
                    if (zzahjVar4.zzX) {
                        i13 = zzahjVar4.zzd;
                    }
                    if (i14 == -1) {
                        i14 = zzahjVar4.zzd;
                    }
                } else if (i18 == 1) {
                    if (zzahjVar4.zzX) {
                        i15 = zzahjVar4.zzd;
                    }
                    if (i16 == -1) {
                        i16 = zzahjVar4.zzd;
                    }
                }
            }
            if (i13 != -1) {
                this.zzN = i13;
            } else if (i14 != -1) {
                this.zzN = i14;
            } else if (i15 != -1) {
                this.zzN = i15;
            } else if (i16 != -1) {
                this.zzN = i16;
            } else {
                this.zzN = sparseArray3.size() > 0 ? ((zzahj) sparseArray3.valueAt(0)).zzd : -1;
            }
            zzA();
            return;
        }
        zzahj zzahjVar5 = this.zzE;
        zzahjVar5.getClass();
        String str = zzahjVar5.zzc;
        if (str == null) {
            throw zzat.zzb("CodecId is missing in TrackEntry element", null);
        }
        switch (str) {
            case "V_VP8":
            case "V_VP9":
            case "V_AV1":
            case "V_MPEG2":
            case "V_MPEG4/ISO/SP":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/AVC":
            case "V_MPEGH/ISO/HEVC":
            case "V_MS/VFW/FOURCC":
            case "V_THEORA":
            case "A_OPUS":
            case "A_VORBIS":
            case "A_AAC":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "A_AC3":
            case "A_EAC3":
            case "A_TRUEHD":
            case "A_DTS":
            case "A_DTS/EXPRESS":
            case "A_DTS/LOSSLESS":
            case "A_FLAC":
            case "A_MS/ACM":
            case "A_PCM/INT/LIT":
            case "A_PCM/INT/BIG":
            case "A_PCM/FLOAT/IEEE":
            case "S_TEXT/UTF8":
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
            case "S_TEXT/WEBVTT":
            case "S_VOBSUB":
            case "S_HDMV/PGS":
            case "S_DVBSUB":
                zzahjVar5.zza(zzaddVar, zzahjVar5.zzd);
                this.zzi.put(zzahjVar5.zzd, zzahjVar5);
                break;
        }
        this.zzE = null;
    }

    @CallSuper
    public final void zzi(int i, long j) throws zzat {
        boolean z;
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw zzat.zzb(sb.toString(), null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 35);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw zzat.zzb(sb2.toString(), null);
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    zzp(i);
                    this.zzE.zze = 2;
                    return;
                }
                if (i2 == 2) {
                    zzp(i);
                    this.zzE.zze = 1;
                    return;
                } else if (i2 == 17) {
                    zzp(i);
                    this.zzE.zze = 3;
                    return;
                } else if (i2 != 33) {
                    zzp(i);
                    this.zzE.zze = -1;
                    return;
                } else {
                    zzp(i);
                    this.zzE.zze = 5;
                    return;
                }
            case 136:
                z = j == 1;
                zzp(i);
                this.zzE.zzX = z;
                return;
            case 155:
                this.zzV = zzy(j);
                return;
            case 159:
                zzp(i);
                this.zzE.zzP = (int) j;
                return;
            case 176:
                zzp(i);
                this.zzE.zzm = (int) j;
                return;
            case 179:
                zzq(i);
                this.zzK = zzy(j);
                return;
            case 186:
                zzp(i);
                this.zzE.zzn = (int) j;
                return;
            case AD_RESPONSE_EMPTY_VALUE:
                zzp(i);
                this.zzE.zzd = (int) j;
                return;
            case 231:
                this.zzR = zzy(j);
                return;
            case 238:
                this.zzac = (int) j;
                return;
            case 241:
                zzq(i);
                if (this.zzM == -1) {
                    this.zzM = j;
                    return;
                }
                return;
            case 247:
                zzq(i);
                this.zzL = (int) j;
                return;
            case 251:
                this.zzad = true;
                return;
            case 16871:
                zzp(i);
                this.zzE.zzd((int) j);
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 30);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw zzat.zzb(sb3.toString(), null);
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 33);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw zzat.zzb(sb4.toString(), null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(String.valueOf(j).length() + 30);
                sb5.append("EBMLReadVersion ");
                sb5.append(j);
                sb5.append(" not supported");
                throw zzat.zzb(sb5.toString(), null);
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(j).length() + 29);
                sb6.append("ContentEncAlgo ");
                sb6.append(j);
                sb6.append(" not supported");
                throw zzat.zzb(sb6.toString(), null);
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(String.valueOf(j).length() + 36);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j);
                sb7.append(" not supported");
                throw zzat.zzb(sb7.toString(), null);
            case 21420:
                this.zzH = j + this.zzy;
                return;
            case 21432:
                int i3 = (int) j;
                zzp(i);
                if (i3 == 0) {
                    this.zzE.zzx = 0;
                    return;
                }
                if (i3 == 1) {
                    this.zzE.zzx = 2;
                    return;
                } else if (i3 == 3) {
                    this.zzE.zzx = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.zzE.zzx = 3;
                    return;
                }
            case 21680:
                zzp(i);
                this.zzE.zzp = (int) j;
                return;
            case 21682:
                zzp(i);
                this.zzE.zzr = (int) j;
                return;
            case 21690:
                zzp(i);
                this.zzE.zzq = (int) j;
                return;
            case 21930:
                z = j == 1;
                zzp(i);
                this.zzE.zzW = z;
                return;
            case 21938:
                zzp(i);
                zzahj zzahjVar = this.zzE;
                zzahjVar.zzy = true;
                zzahjVar.zzo = (int) j;
                return;
            case 21998:
                zzp(i);
                this.zzE.zzg = (int) j;
                return;
            case 22186:
                zzp(i);
                this.zzE.zzS = j;
                return;
            case 22203:
                zzp(i);
                this.zzE.zzT = j;
                return;
            case 25188:
                zzp(i);
                this.zzE.zzQ = (int) j;
                return;
            case 30114:
                this.zzae = j;
                return;
            case 30321:
                int i4 = (int) j;
                zzp(i);
                if (i4 == 0) {
                    this.zzE.zzs = 0;
                    return;
                }
                if (i4 == 1) {
                    this.zzE.zzs = 1;
                    return;
                } else if (i4 == 2) {
                    this.zzE.zzs = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.zzE.zzs = 3;
                    return;
                }
            case 2352003:
                zzp(i);
                this.zzE.zzf = (int) j;
                return;
            case 2807729:
                this.zzz = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i5 = (int) j;
                        zzp(i);
                        if (i5 == 1) {
                            this.zzE.zzB = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.zzE.zzB = 1;
                            return;
                        }
                    case 21946:
                        zzp(i);
                        int iZzc = zzi.zzc((int) j);
                        if (iZzc != -1) {
                            this.zzE.zzA = iZzc;
                            return;
                        }
                        return;
                    case 21947:
                        zzp(i);
                        this.zzE.zzy = true;
                        int iZzb = zzi.zzb((int) j);
                        if (iZzb != -1) {
                            this.zzE.zzz = iZzb;
                            return;
                        }
                        return;
                    case 21948:
                        zzp(i);
                        this.zzE.zzC = (int) j;
                        return;
                    case 21949:
                        zzp(i);
                        this.zzE.zzD = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @CallSuper
    public final void zzj(int i, double d) throws zzat {
        if (i == 181) {
            zzp(i);
            this.zzE.zzR = (int) d;
            return;
        }
        if (i == 17545) {
            this.zzA = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                zzp(i);
                this.zzE.zzE = (float) d;
                break;
            case 21970:
                zzp(i);
                this.zzE.zzF = (float) d;
                break;
            case 21971:
                zzp(i);
                this.zzE.zzG = (float) d;
                break;
            case 21972:
                zzp(i);
                this.zzE.zzH = (float) d;
                break;
            case 21973:
                zzp(i);
                this.zzE.zzI = (float) d;
                break;
            case 21974:
                zzp(i);
                this.zzE.zzJ = (float) d;
                break;
            case 21975:
                zzp(i);
                this.zzE.zzK = (float) d;
                break;
            case 21976:
                zzp(i);
                this.zzE.zzL = (float) d;
                break;
            case 21977:
                zzp(i);
                this.zzE.zzM = (float) d;
                break;
            case 21978:
                zzp(i);
                this.zzE.zzN = (float) d;
                break;
            default:
                switch (i) {
                    case 30323:
                        zzp(i);
                        this.zzE.zzt = (float) d;
                        break;
                    case 30324:
                        zzp(i);
                        this.zzE.zzu = (float) d;
                        break;
                    case 30325:
                        zzp(i);
                        this.zzE.zzv = (float) d;
                        break;
                }
                break;
        }
    }

    @CallSuper
    public final void zzk(int i, String str) throws zzat {
        if (i == 134) {
            zzp(i);
            this.zzE.zzc = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                zzp(i);
                this.zzE.zzb = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                zzp(i);
                this.zzE.zze(str);
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.zzC = Objects.equals(str, "webm");
            return;
        }
        StringBuilder sb = new StringBuilder(str.length() + 22);
        sb.append("DocType ");
        sb.append(str);
        sb.append(" not supported");
        throw zzat.zzb(sb.toString(), null);
    }

    @CallSuper
    public final void zzl(int i, int i2, zzadb zzadbVar) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = i;
        int i15 = 2;
        int i16 = 1;
        int i17 = 0;
        if (i14 != 161 && i14 != 163) {
            if (i14 == 165) {
                if (this.zzT != 2) {
                    return;
                }
                zzahj zzahjVar = (zzahj) this.zzi.get(this.zzZ);
                if (this.zzac != 4 || !"V_VP9".equals(zzahjVar.zzc)) {
                    zzadbVar.zzf(i2);
                    return;
                }
                zzeg zzegVar = this.zzv;
                zzegVar.zza(i2);
                zzadbVar.zzc(zzegVar.zzi(), 0, i2);
                return;
            }
            if (i14 == 16877) {
                zzp(i);
                zzahj zzahjVar2 = this.zzE;
                if (zzahjVar2.zzc() != 1685485123 && zzahjVar2.zzc() != 1685480259) {
                    zzadbVar.zzf(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                zzahjVar2.zzO = bArr;
                zzadbVar.zzc(bArr, 0, i2);
                return;
            }
            if (i14 == 16981) {
                zzp(i);
                byte[] bArr2 = new byte[i2];
                this.zzE.zzi = bArr2;
                zzadbVar.zzc(bArr2, 0, i2);
                return;
            }
            if (i14 == 18402) {
                byte[] bArr3 = new byte[i2];
                zzadbVar.zzc(bArr3, 0, i2);
                zzp(i);
                this.zzE.zzj = new zzael(1, bArr3, 0, 0);
                return;
            }
            if (i14 == 21419) {
                zzeg zzegVar2 = this.zzq;
                Arrays.fill(zzegVar2.zzi(), (byte) 0);
                zzadbVar.zzc(zzegVar2.zzi(), 4 - i2, i2);
                zzegVar2.zzh(0);
                this.zzG = (int) zzegVar2.zzz();
                return;
            }
            if (i14 == 25506) {
                zzp(i);
                byte[] bArr4 = new byte[i2];
                this.zzE.zzk = bArr4;
                zzadbVar.zzc(bArr4, 0, i2);
                return;
            }
            if (i14 != 30322) {
                StringBuilder sb = new StringBuilder(String.valueOf(i14).length() + 15);
                sb.append("Unexpected id: ");
                sb.append(i14);
                throw zzat.zzb(sb.toString(), null);
            }
            zzp(i);
            byte[] bArr5 = new byte[i2];
            this.zzE.zzw = bArr5;
            zzadbVar.zzc(bArr5, 0, i2);
            return;
        }
        int i18 = 8;
        if (this.zzT == 0) {
            zzahm zzahmVar = this.zzh;
            this.zzZ = (int) zzahmVar.zzb(zzadbVar, false, true, 8);
            this.zzaa = zzahmVar.zzc();
            this.zzV = -9223372036854775807L;
            this.zzT = 1;
            this.zzo.zza(0);
        }
        zzahj zzahjVar3 = (zzahj) this.zzi.get(this.zzZ);
        if (zzahjVar3 == null) {
            zzadbVar.zzf(i2 - this.zzaa);
            this.zzT = 0;
            return;
        }
        zzahjVar3.zzb();
        if (this.zzT == 1) {
            zzs(zzadbVar, 3);
            zzeg zzegVar3 = this.zzo;
            int i19 = (zzegVar3.zzi()[2] & 6) >> 1;
            if (i19 == 0) {
                this.zzX = 1;
                int[] iArrZzz = zzz(this.zzY, 1);
                this.zzY = iArrZzz;
                iArrZzz[0] = (i2 - this.zzaa) - 3;
            } else {
                zzs(zzadbVar, 4);
                int i20 = (zzegVar3.zzi()[3] & 255) + 1;
                this.zzX = i20;
                int[] iArrZzz2 = zzz(this.zzY, i20);
                this.zzY = iArrZzz2;
                if (i19 == 2) {
                    int i21 = (i2 - this.zzaa) - 4;
                    int i22 = this.zzX;
                    Arrays.fill(iArrZzz2, 0, i22, i21 / i22);
                } else {
                    if (i19 != 1) {
                        if (i19 != 3) {
                            throw zzat.zzb("Unexpected lacing value: 2", null);
                        }
                        int i23 = 0;
                        int i24 = 0;
                        int i25 = 4;
                        while (true) {
                            int i26 = this.zzX - 1;
                            if (i23 >= i26) {
                                i4 = i15;
                                i5 = i16;
                                i6 = i17;
                                this.zzY[i26] = ((i2 - this.zzaa) - i25) - i24;
                                break;
                            }
                            this.zzY[i23] = i17;
                            int i27 = i25 + 1;
                            zzs(zzadbVar, i27);
                            if (zzegVar3.zzi()[i25] == 0) {
                                throw zzat.zzb("No valid varint length mask found", null);
                            }
                            int i28 = i17;
                            while (true) {
                                if (i17 >= i18) {
                                    i7 = i15;
                                    i8 = i16;
                                    i9 = i18;
                                    j = 0;
                                    break;
                                }
                                i9 = i18;
                                int i29 = i16 << (7 - i17);
                                if ((zzegVar3.zzi()[i25] & i29) != 0) {
                                    i27 += i17;
                                    zzs(zzadbVar, i27);
                                    int i30 = i25 + 1;
                                    int i31 = zzegVar3.zzi()[i25] & 255 & (~i29);
                                    int i32 = i15;
                                    j = i31;
                                    i7 = i32;
                                    int i33 = i30;
                                    while (i33 < i27) {
                                        j = (j << i9) | ((long) (zzegVar3.zzi()[i33] & 255));
                                        i16 = i16;
                                        i33++;
                                        i17 = i17;
                                    }
                                    i8 = i16;
                                    int i34 = i17;
                                    if (i23 > 0) {
                                        j -= (1 << ((i34 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i17++;
                                    i18 = i9;
                                }
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                break;
                            }
                            int[] iArr = this.zzY;
                            int i35 = (int) j;
                            if (i23 != 0) {
                                i35 += iArr[i23 - 1];
                            }
                            iArr[i23] = i35;
                            i24 += i35;
                            i23++;
                            i25 = i27;
                            i17 = i28;
                            i15 = i7;
                            i18 = i9;
                            i16 = i8;
                        }
                        throw zzat.zzb("EBML lacing sample size out of range.", null);
                    }
                    int i36 = 0;
                    int i37 = 0;
                    int i38 = 4;
                    while (true) {
                        i10 = this.zzX - 1;
                        if (i36 >= i10) {
                            break;
                        }
                        this.zzY[i36] = 0;
                        while (true) {
                            i11 = i38 + 1;
                            zzs(zzadbVar, i11);
                            int i39 = zzegVar3.zzi()[i38] & 255;
                            int[] iArr2 = this.zzY;
                            i12 = iArr2[i36] + i39;
                            iArr2[i36] = i12;
                            if (i39 != 255) {
                                break;
                            } else {
                                i38 = i11;
                            }
                        }
                        i37 += i12;
                        i36++;
                        i38 = i11;
                    }
                    this.zzY[i10] = ((i2 - this.zzaa) - i38) - i37;
                }
            }
            i4 = 2;
            i5 = 1;
            i6 = 0;
            this.zzU = this.zzR + zzy((zzegVar3.zzi()[i6] << 8) | (zzegVar3.zzi()[i5] & 255));
            if (zzahjVar3.zze == i5) {
                i13 = 1;
                this.zzab = i13;
                this.zzT = i4;
                this.zzW = i6;
                i3 = 163;
            } else {
                if (i14 != 163) {
                    i13 = i6;
                } else if ((zzegVar3.zzi()[i4] & 128) == 128) {
                    i14 = 163;
                    i13 = 1;
                } else {
                    i13 = i6;
                    i14 = 163;
                }
                this.zzab = i13;
                this.zzT = i4;
                this.zzW = i6;
                i3 = 163;
            }
        } else {
            i3 = 163;
        }
        if (i14 == i3) {
            while (true) {
                int i40 = this.zzW;
                if (i40 >= this.zzX) {
                    this.zzT = 0;
                    return;
                }
                int iZzt = zzt(zzadbVar, zzahjVar3, this.zzY[i40], false);
                zzahj zzahjVar4 = zzahjVar3;
                zzr(zzahjVar4, this.zzU + ((long) ((this.zzW * zzahjVar3.zzf) / 1000)), this.zzab, iZzt, 0);
                this.zzW++;
                zzahjVar3 = zzahjVar4;
            }
        } else {
            while (true) {
                int i41 = this.zzW;
                if (i41 >= this.zzX) {
                    return;
                }
                int[] iArr3 = this.zzY;
                iArr3[i41] = zzt(zzadbVar, zzahjVar3, iArr3[i41], true);
                this.zzW++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzada
    @CallSuper
    public final void zze(long j, long j2) {
        this.zzR = -9223372036854775807L;
        int i = 0;
        this.zzT = 0;
        this.zzap.zzb();
        this.zzh.zza();
        zzu();
        this.zzJ = false;
        this.zzK = -9223372036854775807L;
        this.zzL = -1;
        this.zzM = -1L;
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i < sparseArray.size()) {
                zzaen zzaenVar = ((zzahj) sparseArray.valueAt(i)).zzU;
                if (zzaenVar != null) {
                    zzaenVar.zza();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public zzahk(zzakg zzakgVar, int i) {
        this(new zzahd(), 0, zzakgVar);
    }
}
