package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzrh implements zzqh {
    private static final Object zza = new Object();

    @Nullable
    @GuardedBy("releaseExecutorLock")
    private static ScheduledExecutorService zzb;

    @GuardedBy("releaseExecutorLock")
    private static int zzc;
    private zzqx zzA;
    private zzav zzB;
    private boolean zzC;
    private long zzD;
    private long zzE;
    private long zzF;
    private long zzG;
    private int zzH;
    private boolean zzI;
    private boolean zzJ;
    private long zzK;
    private float zzL;

    @Nullable
    private ByteBuffer zzM;
    private int zzN;

    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private int zzT;
    private boolean zzU;
    private zze zzV;

    @Nullable
    private AudioDeviceInfo zzW;
    private long zzX;
    private boolean zzY;
    private boolean zzZ;

    @Nullable
    private Looper zzaa;
    private long zzab;
    private long zzac;
    private Handler zzad;

    @Nullable
    private Context zzae;
    private boolean zzaf;
    private int zzag;
    private boolean zzah;
    private final zzqr zzai;
    private final zzqn zzaj;

    @Nullable
    private final Context zzd;
    private final zzqm zze;
    private final zzrp zzf;
    private final zzck zzg;
    private final zzro zzh;
    private final zzgpe zzi;
    private final zzql zzj;
    private final ArrayDeque zzk;
    private zzrg zzl;
    private final zzrc zzm;
    private final zzrc zzn;
    private final int zzo;

    @Nullable
    private zzpc zzp;

    @Nullable
    private zzqe zzq;

    @Nullable
    private zzqq zzr;
    private zzqq zzs;
    private zzcc zzt;

    @Nullable
    private AudioTrack zzu;
    private zzpe zzv;
    private zzpj zzw;

    @Nullable
    private zzrb zzx;
    private zzd zzy;

    @Nullable
    private zzqx zzz;

    public static /* synthetic */ void zzE(AudioTrack audioTrack, final zzqe zzqeVar, Handler handler, final zzqb zzqbVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (zzqeVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqu
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzqeVar.zzc(zzqbVar);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i = zzc - 1;
                    zzc = i;
                    if (i == 0) {
                        zzb.shutdown();
                        zzb = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            if (zzqeVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqv
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzqeVar.zzc(zzqbVar);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i2 = zzc - 1;
                    zzc = i2;
                    if (i2 == 0) {
                        zzb.shutdown();
                        zzb = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    private final void zzS() {
        if (this.zzs.zzc == 1) {
            this.zzY = true;
        }
    }

    private final void zzU(zzav zzavVar) {
        zzqx zzqxVar = new zzqx(zzavVar, -9223372036854775807L, -9223372036854775807L, null);
        if (zzX()) {
            this.zzz = zzqxVar;
        } else {
            this.zzA = zzqxVar;
        }
    }

    private final boolean zzX() {
        return this.zzu != null;
    }

    public final /* synthetic */ zzqe zzI() {
        return this.zzq;
    }

    public final /* synthetic */ AudioTrack zzJ() {
        return this.zzu;
    }

    public final /* synthetic */ void zzK(boolean z) {
        this.zzR = true;
    }

    public final /* synthetic */ boolean zzL() {
        return this.zzS;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zza(zzqe zzqeVar) {
        this.zzq = zzqeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzb(@Nullable zzpc zzpcVar) {
        this.zzp = zzpcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzi() {
        this.zzS = true;
        if (zzX()) {
            this.zzj.zzc();
            if (!this.zzQ || zzab(this.zzu)) {
                this.zzu.play();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzj() {
        this.zzI = true;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final zzav zzp() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzy() {
        this.zzS = false;
        if (zzX()) {
            this.zzj.zzg();
            if (!this.zzQ || zzab(this.zzu)) {
                this.zzu.pause();
            }
        }
    }

    public static /* synthetic */ boolean zzH() {
        boolean z;
        synchronized (zza) {
            z = zzc > 0;
        }
        return z;
    }

    private final void zzM() {
        zzcc zzccVar = this.zzs.zzi;
        this.zzt = zzccVar;
        zzccVar.zzb(zzce.zza);
    }

    private final AudioTrack zzN(zzqq zzqqVar) throws zzqd {
        Context context;
        try {
            int i = this.zzT;
            int i2 = this.zzo;
            Context context2 = null;
            if (i2 != -1 && (context = this.zzd) != null && Build.VERSION.SDK_INT >= 34) {
                if (this.zzae == null) {
                    this.zzae = context.createDeviceContext(i2);
                }
                context2 = this.zzae;
                i = 0;
            }
            return zzaf(zzqqVar.zza(), this.zzy, i, zzqqVar.zza, context2);
        } catch (zzqd e) {
            zzqe zzqeVar = this.zzq;
            if (zzqeVar != null) {
                zzqeVar.zzb(e);
            }
            throw e;
        }
    }

    private final boolean zzP() throws Exception {
        if (!this.zzt.zzc()) {
            zzR(Long.MIN_VALUE);
            return this.zzO == null;
        }
        this.zzt.zzf();
        zzO(Long.MIN_VALUE);
        if (!this.zzt.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer = this.zzO;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x004b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzQ(java.nio.ByteBuffer r19) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzrh.zzQ(java.nio.ByteBuffer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzR(long r8) throws java.lang.Exception {
        /*
            r7 = this;
            java.nio.ByteBuffer r8 = r7.zzO
            if (r8 != 0) goto L6
            goto Lbb
        L6:
            com.google.android.gms.internal.ads.zzrc r8 = r7.zzn
            boolean r9 = r8.zzb()
            if (r9 != 0) goto Lbb
            java.nio.ByteBuffer r9 = r7.zzO
            int r9 = r9.remaining()
            android.media.AudioTrack r0 = r7.zzu
            java.nio.ByteBuffer r1 = r7.zzO
            r2 = 1
            int r0 = r0.write(r1, r9, r2)
            long r3 = android.os.SystemClock.elapsedRealtime()
            r7.zzX = r3
            r3 = 0
            r1 = 0
            if (r0 >= 0) goto L72
            int r9 = android.os.Build.VERSION.SDK_INT
            r5 = 24
            if (r9 < r5) goto L31
            r9 = -6
            if (r0 == r9) goto L35
        L31:
            r9 = -32
            if (r0 != r9) goto L4a
        L35:
            long r5 = r7.zzG()
            int r9 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r9 <= 0) goto L3e
            goto L4b
        L3e:
            android.media.AudioTrack r9 = r7.zzu
            boolean r9 = zzab(r9)
            if (r9 == 0) goto L4a
            r7.zzS()
            goto L4b
        L4a:
            r2 = r1
        L4b:
            com.google.android.gms.internal.ads.zzqg r9 = new com.google.android.gms.internal.ads.zzqg
            com.google.android.gms.internal.ads.zzqq r1 = r7.zzs
            com.google.android.gms.internal.ads.zzv r1 = r1.zza
            r9.<init>(r0, r1, r2)
            com.google.android.gms.internal.ads.zzqe r0 = r7.zzq
            if (r0 == 0) goto L5b
            r0.zzb(r9)
        L5b:
            boolean r0 = r9.zzb
            if (r0 == 0) goto L6e
            android.content.Context r0 = r7.zzd
            if (r0 != 0) goto L64
            goto L6e
        L64:
            com.google.android.gms.internal.ads.zzpe r8 = com.google.android.gms.internal.ads.zzpe.zza
            r7.zzv = r8
            com.google.android.gms.internal.ads.zzpj r0 = r7.zzw
            r0.zza(r8)
            throw r9
        L6e:
            r8.zza(r9)
            return
        L72:
            r8.zzc()
            android.media.AudioTrack r8 = r7.zzu
            boolean r8 = zzab(r8)
            if (r8 == 0) goto L91
            long r5 = r7.zzG
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 <= 0) goto L85
            r7.zzZ = r1
        L85:
            boolean r8 = r7.zzS
            if (r8 == 0) goto L91
            com.google.android.gms.internal.ads.zzqe r8 = r7.zzq
            if (r8 == 0) goto L91
            if (r0 >= r9) goto L91
            com.google.android.gms.internal.ads.zzrk r8 = (com.google.android.gms.internal.ads.zzrk) r8
        L91:
            com.google.android.gms.internal.ads.zzqq r8 = r7.zzs
            int r8 = r8.zzc
            if (r8 != 0) goto L9d
            long r3 = r7.zzF
            long r5 = (long) r0
            long r3 = r3 + r5
            r7.zzF = r3
        L9d:
            if (r0 != r9) goto Lbb
            if (r8 == 0) goto Lb8
            java.nio.ByteBuffer r8 = r7.zzO
            java.nio.ByteBuffer r9 = r7.zzM
            if (r8 != r9) goto La8
            goto La9
        La8:
            r2 = r1
        La9:
            com.google.android.gms.internal.ads.zzgmd.zzh(r2)
            long r8 = r7.zzG
            int r0 = r7.zzH
            long r0 = (long) r0
            int r2 = r7.zzN
            long r2 = (long) r2
            long r0 = r0 * r2
            long r8 = r8 + r0
            r7.zzG = r8
        Lb8:
            r8 = 0
            r7.zzO = r8
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzrh.zzR(long):void");
    }

    private final boolean zzW() {
        zzqq zzqqVar = this.zzs;
        if (zzqqVar.zzc != 0) {
            return false;
        }
        int i = zzqqVar.zza.zzI;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzY, reason: merged with bridge method [inline-methods] */
    public final long zzF() {
        zzqq zzqqVar = this.zzs;
        return zzqqVar.zzc == 0 ? this.zzD / ((long) zzqqVar.zzb) : this.zzE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzZ, reason: merged with bridge method [inline-methods] */
    public final long zzG() {
        zzqq zzqqVar = this.zzs;
        if (zzqqVar.zzc != 0) {
            return this.zzG;
        }
        long j = this.zzF;
        long j2 = zzqqVar.zzd;
        String str = zzep.zza;
        return ((j + j2) - 1) / j2;
    }

    private static boolean zzab(AudioTrack audioTrack) {
        return Build.VERSION.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final void zzac() {
        if (this.zzQ) {
            return;
        }
        this.zzQ = true;
        this.zzj.zzf(zzG());
        if (zzab(this.zzu)) {
            this.zzR = false;
        }
        this.zzu.stop();
    }

    private final boolean zzad(long j) {
        long jZzb = this.zzj.zzb();
        AudioTrack audioTrack = this.zzu;
        audioTrack.getClass();
        return j > zzep.zzs(jZzb, audioTrack.getSampleRate());
    }

    private static String zzae(@Nullable Looper looper) {
        return looper == null ? AbstractJsonLexerKt.NULL : looper.getThread().getName();
    }

    private static final AudioTrack zzaf(zzqb zzqbVar, zzd zzdVar, int i, zzv zzvVar, @Nullable Context context) throws zzqd {
        zzv zzvVar2;
        Exception exc;
        try {
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(zzdVar.zza()).setAudioFormat(zzep.zzC(zzqbVar.zzb, zzqbVar.zzc, zzqbVar.zza)).setTransferMode(1).setBufferSizeInBytes(zzqbVar.zze).setSessionId(i);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                try {
                    sessionId.setOffloadedPlayback(zzqbVar.zzd);
                } catch (IllegalArgumentException e) {
                    e = e;
                    exc = e;
                    zzvVar2 = zzvVar;
                    throw new zzqd(0, zzqbVar.zzb, zzqbVar.zzc, zzqbVar.zza, zzqbVar.zze, zzvVar2, zzqbVar.zzd, exc);
                } catch (UnsupportedOperationException e2) {
                    e = e2;
                    exc = e;
                    zzvVar2 = zzvVar;
                    throw new zzqd(0, zzqbVar.zzb, zzqbVar.zzc, zzqbVar.zza, zzqbVar.zze, zzvVar2, zzqbVar.zzd, exc);
                }
            }
            if (i2 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            int state = audioTrackBuild.getState();
            if (state == 1) {
                return audioTrackBuild;
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new zzqd(state, zzqbVar.zzb, zzqbVar.zzc, zzqbVar.zza, zzqbVar.zze, zzvVar, zzqbVar.zzd, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e3) {
            zzvVar2 = zzvVar;
            exc = e3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzB() {
        zzpj zzpjVar = this.zzw;
        if (zzpjVar != null) {
            zzpjVar.zze();
        }
    }

    public final /* synthetic */ void zzD() {
        if (this.zzac >= 300000) {
            ((zzrk) this.zzq).zza.zzay(true);
            this.zzac = 0L;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzc(zzdc zzdcVar) {
        this.zzj.zzi(zzdcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final zzpl zzf(zzv zzvVar) {
        return this.zzY ? zzpl.zza : this.zzaj.zza(zzvVar, this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzh(zzv zzvVar, int i, @Nullable int[] iArr) throws zzqc {
        zzcc zzccVar;
        int i2;
        int i3;
        int iZzE;
        int iIntValue;
        int i4;
        int i5;
        zzaa();
        if ("audio/raw".equals(zzvVar.zzo)) {
            int i6 = zzvVar.zzI;
            zzgmd.zza(zzep.zzA(i6));
            int i7 = zzvVar.zzG;
            iZzE = zzep.zzE(i6) * i7;
            zzgpb zzgpbVar = new zzgpb();
            zzgpbVar.zzh(this.zzi);
            zzgpbVar.zzf(this.zzg);
            zzgpbVar.zzg(this.zzai.zza());
            zzccVar = new zzcc(zzgpbVar.zzi());
            if (zzccVar.equals(this.zzt)) {
                zzccVar = this.zzt;
            }
            this.zzf.zzq(zzvVar.zzJ, zzvVar.zzK);
            this.zze.zzq(iArr);
            try {
                zzcd zzcdVarZza = zzccVar.zza(new zzcd(zzvVar.zzH, i7, i6));
                int i8 = zzcdVarZza.zzd;
                i2 = zzcdVarZza.zzb;
                int i9 = zzcdVarZza.zzc;
                int iZzB = zzep.zzB(i9);
                int iZzE2 = zzep.zzE(i8) * i9;
                i3 = 0;
                iIntValue = iZzB;
                i4 = i8;
                i5 = iZzE2;
            } catch (zzcf e) {
                throw new zzqc(e, zzvVar);
            }
        } else {
            zzccVar = new zzcc(zzgpe.zzi());
            i2 = zzvVar.zzH;
            zzpl zzplVar = zzpl.zza;
            Pair pairZzd = this.zzv.zzd(zzvVar, this.zzy);
            if (pairZzd == null) {
                throw new zzqc("Unable to configure passthrough for: ".concat(String.valueOf(zzvVar)), zzvVar);
            }
            int iIntValue2 = ((Integer) pairZzd.first).intValue();
            i3 = 2;
            iZzE = -1;
            iIntValue = ((Integer) pairZzd.second).intValue();
            i4 = iIntValue2;
            i5 = -1;
        }
        int i10 = i2;
        if (i4 == 0) {
            String strValueOf = String.valueOf(zzvVar);
            StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 37 + strValueOf.length());
            sb.append("Invalid output encoding (mode=");
            sb.append(i3);
            sb.append(") for: ");
            sb.append(strValueOf);
            throw new zzqc(sb.toString(), zzvVar);
        }
        if (iIntValue == 0) {
            String strValueOf2 = String.valueOf(zzvVar);
            StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 43 + strValueOf2.length());
            sb2.append("Invalid output channel config (mode=");
            sb2.append(i3);
            sb2.append(") for: ");
            sb2.append(strValueOf2);
            throw new zzqc(sb2.toString(), zzvVar);
        }
        int i11 = zzvVar.zzj;
        if ("audio/vnd.dts.hd;profile=lbr".equals(zzvVar.zzo) && i11 == -1) {
            i11 = 768000;
        }
        int i12 = i11;
        int minBufferSize = AudioTrack.getMinBufferSize(i10, iIntValue, i4);
        zzgmd.zzh(minBufferSize != -2);
        int i13 = i5 != -1 ? i5 : 1;
        int i14 = i4;
        int iZzb = zzrj.zzb(minBufferSize, i14, i3, i13, i10, i12);
        int i15 = i13;
        this.zzY = false;
        zzqq zzqqVar = new zzqq(zzvVar, iZzE, i3, i5, i10, iIntValue, i14, (((Math.max(minBufferSize, iZzb) + i15) - 1) / i15) * i15, zzccVar, false, false, false);
        if (zzX()) {
            this.zzr = zzqqVar;
        } else {
            this.zzs = zzqqVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:155:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dc  */
    @Override // com.google.android.gms.internal.ads.zzqh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzk(java.nio.ByteBuffer r30, long r31, int r33) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzrh.zzk(java.nio.ByteBuffer, long, int):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzl() throws zzqg {
        if (!this.zzP && zzX() && zzP()) {
            zzac();
            this.zzP = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzo(zzav zzavVar) {
        float f = zzavVar.zzb;
        String str = zzep.zza;
        this.zzB = new zzav(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(zzavVar.zzc, 8.0f)));
        zzU(zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzq(boolean z) {
        this.zzC = z;
        zzU(this.zzB);
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzr(zzd zzdVar) {
        if (this.zzy.equals(zzdVar)) {
            return;
        }
        this.zzy = zzdVar;
        zzpj zzpjVar = this.zzw;
        if (zzpjVar != null) {
            zzpjVar.zzb(zzdVar);
        }
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzs(int i) {
        if (this.zzU) {
            if (this.zzT != i) {
                return;
            } else {
                this.zzU = false;
            }
        }
        if (this.zzT != i) {
            this.zzT = i;
            zzz();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzt(zze zzeVar) {
        if (this.zzV.equals(zzeVar)) {
            return;
        }
        if (this.zzu != null) {
            int i = this.zzV.zza;
        }
        this.zzV = zzeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzu(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.zzW = audioDeviceInfo;
        zzpj zzpjVar = this.zzw;
        if (zzpjVar != null) {
            zzpjVar.zzc(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            audioTrack.setPreferredDevice(this.zzW);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    @RequiresApi(29)
    public final void zzw(int i, int i2) {
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzab(audioTrack);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzx(float f) {
        if (this.zzL != f) {
            this.zzL = f;
            zzT();
        }
    }

    public /* synthetic */ zzrh(zzqp zzqpVar, byte[] bArr) {
        Context applicationContext;
        zzpe zzpeVarZzc;
        int deviceId;
        if (zzqpVar.zzb() == null) {
            applicationContext = null;
        } else {
            applicationContext = zzqpVar.zzb().getApplicationContext();
        }
        this.zzd = applicationContext;
        this.zzy = zzd.zza;
        if (applicationContext != null) {
            zzpeVarZzc = null;
        } else {
            zzpeVarZzc = zzqpVar.zzc();
        }
        this.zzv = zzpeVarZzc;
        this.zzai = zzqpVar.zzd();
        zzqn zzqnVarZze = zzqpVar.zze();
        zzqnVarZze.getClass();
        this.zzaj = zzqnVarZze;
        this.zzj = new zzql(new zzrd(this, null));
        zzqm zzqmVar = new zzqm();
        this.zze = zzqmVar;
        zzrp zzrpVar = new zzrp();
        this.zzf = zzrpVar;
        this.zzg = new zzck();
        this.zzh = new zzro();
        this.zzi = zzgpe.zzk(zzrpVar, zzqmVar);
        this.zzL = 1.0f;
        this.zzT = 0;
        this.zzV = new zze(0, 0.0f);
        zzav zzavVar = zzav.zza;
        this.zzA = new zzqx(zzavVar, 0L, 0L, null);
        this.zzB = zzavVar;
        this.zzC = false;
        this.zzk = new ArrayDeque();
        this.zzm = new zzrc();
        this.zzn = new zzrc();
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && zzqpVar.zzb() != null && (deviceId = zzqpVar.zzb().getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.zzo = i;
        this.zzaf = true;
    }

    private final void zzO(long j) throws Exception {
        zzR(j);
        if (this.zzO == null) {
            if (this.zzt.zzc()) {
                while (!this.zzt.zzg()) {
                    do {
                        ByteBuffer byteBufferZze = this.zzt.zze();
                        if (byteBufferZze.hasRemaining()) {
                            zzQ(byteBufferZze);
                            zzR(j);
                        } else {
                            ByteBuffer byteBuffer = this.zzM;
                            if (byteBuffer != null && byteBuffer.hasRemaining()) {
                                this.zzt.zzd(this.zzM);
                            } else {
                                return;
                            }
                        }
                    } while (this.zzO == null);
                    return;
                }
                return;
            }
            ByteBuffer byteBuffer2 = this.zzM;
            if (byteBuffer2 != null) {
                zzQ(byteBuffer2);
                zzR(j);
            }
        }
    }

    private final void zzT() {
        if (zzX()) {
            this.zzu.setVolume(this.zzL);
        }
    }

    private final void zzV(long j) {
        zzav zzavVar;
        boolean z;
        if (zzW()) {
            zzqr zzqrVar = this.zzai;
            zzavVar = this.zzB;
            zzqrVar.zzb(zzavVar);
        } else {
            zzavVar = zzav.zza;
        }
        zzav zzavVar2 = zzavVar;
        this.zzB = zzavVar2;
        if (zzW()) {
            zzqr zzqrVar2 = this.zzai;
            z = this.zzC;
            zzqrVar2.zzc(z);
        } else {
            z = false;
        }
        this.zzC = z;
        this.zzk.add(new zzqx(zzavVar2, Math.max(0L, j), zzep.zzr(zzG(), this.zzs.zze), null));
        zzM();
        zzqe zzqeVar = this.zzq;
        if (zzqeVar != null) {
            ((zzrk) zzqeVar).zza.zzaw().zzh(this.zzC);
        }
    }

    private final void zzaa() {
        Context context;
        Looper looperMyLooper = Looper.myLooper();
        boolean z = true;
        if (this.zzw != null && this.zzaa != looperMyLooper) {
            z = false;
        }
        zzgmd.zzj(z, "DefaultAudioSink accessed on multiple threads: %s and %s", zzae(this.zzaa), zzae(looperMyLooper));
        if (this.zzw == null && (context = this.zzd) != null) {
            this.zzaa = looperMyLooper;
            zzpj zzpjVar = new zzpj(context, new zzpi() { // from class: com.google.android.gms.internal.ads.zzqs
                @Override // com.google.android.gms.internal.ads.zzpi
                public final /* synthetic */ void zza(zzpe zzpeVar) {
                    this.zza.zzC(zzpeVar);
                }
            }, this.zzy, this.zzW);
            this.zzw = zzpjVar;
            this.zzv = zzpjVar.zzd();
        }
        this.zzv.getClass();
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzA() {
        zzz();
        zzgpe zzgpeVar = this.zzi;
        int size = zzgpeVar.size();
        for (int i = 0; i < size; i++) {
            ((zzcg) zzgpeVar.get(i)).zzj();
        }
        this.zzg.zzj();
        this.zzh.zzj();
        zzcc zzccVar = this.zzt;
        if (zzccVar != null) {
            zzccVar.zzh();
        }
        this.zzS = false;
        this.zzY = false;
    }

    public final void zzC(zzpe zzpeVar) {
        boolean z;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zzaa;
        String strZzae = zzae(looperMyLooper);
        String strZzae2 = zzae(this.zzaa);
        if (looper == looperMyLooper) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zzj(z, "Current looper (%s) is not the playback looper (%s)", strZzae, strZzae2);
        zzpe zzpeVar2 = this.zzv;
        if (zzpeVar2 != null && !zzpeVar.equals(zzpeVar2)) {
            this.zzv = zzpeVar;
            zzqe zzqeVar = this.zzq;
            if (zzqeVar != null) {
                ((zzrk) zzqeVar).zza.zzR();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final boolean zzd(zzv zzvVar) {
        if (zze(zzvVar) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final int zze(zzv zzvVar) {
        zzaa();
        if ("audio/raw".equals(zzvVar.zzo)) {
            int i = zzvVar.zzI;
            if (!zzep.zzA(i)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 22);
                sb.append("Invalid PCM encoding: ");
                sb.append(i);
                zzdt.zzc("DefaultAudioSink", sb.toString());
                return 0;
            }
            if (i == 2) {
                return 2;
            }
            return 1;
        }
        if (this.zzv.zzd(zzvVar, this.zzy) == null) {
            return 0;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final long zzg(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        if (zzX() && !this.zzJ) {
            long jMin = Math.min(this.zzj.zzb(), zzep.zzr(zzG(), this.zzs.zze));
            while (true) {
                arrayDeque = this.zzk;
                if (arrayDeque.isEmpty() || jMin < ((zzqx) arrayDeque.getFirst()).zzc) {
                    break;
                }
                this.zzA = (zzqx) arrayDeque.remove();
            }
            zzqx zzqxVar = this.zzA;
            long j2 = jMin - zzqxVar.zzc;
            long jZzv = zzep.zzv(j2, zzqxVar.zza.zzb);
            if (arrayDeque.isEmpty()) {
                long jZzd = this.zzai.zzd(j2);
                zzqx zzqxVar2 = this.zzA;
                j = zzqxVar2.zzb + jZzd;
                zzqxVar2.zzd = jZzd - jZzv;
            } else {
                zzqx zzqxVar3 = this.zzA;
                j = zzqxVar3.zzb + jZzv + zzqxVar3.zzd;
            }
            long jZze = this.zzai.zze();
            long jZzr = j + zzep.zzr(jZze, this.zzs.zze);
            long j3 = this.zzab;
            if (jZze > j3) {
                long jZzr2 = zzep.zzr(jZze - j3, this.zzs.zze);
                this.zzab = jZze;
                this.zzac += jZzr2;
                if (this.zzad == null) {
                    this.zzad = new Handler(Looper.myLooper());
                }
                this.zzad.removeCallbacksAndMessages(null);
                this.zzad.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqw
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzD();
                    }
                }, 100L);
            }
            return jZzr;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final boolean zzm() {
        if (!zzX()) {
            return true;
        }
        if (this.zzP && !zzn()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final boolean zzn() {
        if (zzX()) {
            if ((Build.VERSION.SDK_INT < 29 || !this.zzu.isOffloadedPlayback() || !this.zzR) && zzad(zzG())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final long zzv() {
        boolean z;
        if (!zzX()) {
            return -9223372036854775807L;
        }
        zzqq zzqqVar = this.zzs;
        if (zzqqVar.zzc == 0) {
            return zzep.zzr(this.zzu.getBufferSizeInFrames(), zzqqVar.zze);
        }
        long bufferSizeInFrames = this.zzu.getBufferSizeInFrames();
        int iZzf = zzade.zzf(this.zzs.zzg);
        if (iZzf != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zzh(z);
        return zzep.zzt(bufferSizeInFrames, 1000000L, iZzf, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzqh
    public final void zzz() {
        zzrb zzrbVar;
        if (zzX()) {
            this.zzD = 0L;
            this.zzE = 0L;
            this.zzF = 0L;
            this.zzG = 0L;
            this.zzZ = false;
            this.zzH = 0;
            this.zzA = new zzqx(this.zzB, 0L, 0L, null);
            this.zzK = 0L;
            this.zzz = null;
            this.zzk.clear();
            this.zzM = null;
            this.zzN = 0;
            this.zzO = null;
            this.zzQ = false;
            this.zzP = false;
            this.zzR = false;
            this.zzf.zzr();
            zzM();
            zzql zzqlVar = this.zzj;
            if (zzqlVar.zzd()) {
                this.zzu.pause();
            }
            if (zzab(this.zzu)) {
                zzrg zzrgVar = this.zzl;
                zzrgVar.getClass();
                zzrgVar.zzb(this.zzu);
            }
            final zzqb zzqbVarZza = this.zzs.zza();
            zzqq zzqqVar = this.zzr;
            if (zzqqVar != null) {
                this.zzs = zzqqVar;
                this.zzr = null;
            }
            zzqlVar.zzh();
            if (Build.VERSION.SDK_INT >= 24 && (zzrbVar = this.zzx) != null) {
                zzrbVar.zza();
                this.zzx = null;
            }
            final AudioTrack audioTrack = this.zzu;
            final zzqe zzqeVar = this.zzq;
            final Handler handler = new Handler(Looper.myLooper());
            synchronized (zza) {
                try {
                    if (zzb == null) {
                        zzb = zzep.zzg("ExoPlayer:AudioTrackReleaseThread");
                    }
                    zzc++;
                    zzb.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqt
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzrh.zzE(audioTrack, zzqeVar, handler, zzqbVarZza);
                        }
                    }, 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.zzu = null;
        }
        this.zzn.zzc();
        this.zzm.zzc();
        this.zzab = 0L;
        this.zzac = 0L;
        Handler handler2 = this.zzad;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }
}
