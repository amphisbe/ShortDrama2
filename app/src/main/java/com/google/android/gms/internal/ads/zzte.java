package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class zzte extends zzhr {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    @Nullable
    private ArrayDeque zzA;

    @Nullable
    private zztb zzB;

    @Nullable
    private zzsy zzC;
    private int zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    private boolean zzI;
    private long zzJ;
    private boolean zzK;
    private long zzL;
    private int zzM;
    private int zzN;

    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private boolean zzT;
    private boolean zzU;
    private int zzV;
    private int zzW;
    private int zzX;
    private boolean zzY;
    private boolean zzZ;
    protected zzhs zza;
    private boolean zzaa;
    private long zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private zztd zzaf;
    private long zzag;
    private boolean zzah;
    private boolean zzai;
    private boolean zzaj;
    private long zzak;
    private final zzst zzc;
    private final zztg zzd;
    private final float zze;
    private final zzhh zzf;
    private final zzhh zzg;
    private final zzhh zzh;
    private final zzsm zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzrm zzl;

    @Nullable
    private zzv zzm;
    private zzv zzn;

    @Nullable
    private zzrs zzo;

    @Nullable
    private zzrs zzp;
    private zzlm zzq;

    @Nullable
    private MediaCrypto zzr;
    private long zzs;
    private float zzt;
    private float zzu;

    @Nullable
    private zzsv zzv;

    @Nullable
    private zzv zzw;

    @Nullable
    private MediaFormat zzx;
    private boolean zzy;
    private float zzz;

    private final void zzao() {
        this.zzR = false;
        zzat();
    }

    private final boolean zzbf() {
        return this.zzN >= 0;
    }

    private final void zzbg() {
        this.zzM = -1;
        this.zzg.zzc = null;
    }

    private final void zzbh() {
        this.zzN = -1;
        this.zzO = null;
    }

    private final void zzbm(zztd zztdVar) {
        this.zzaf = zztdVar;
        if (zztdVar.zzd != -9223372036854775807L) {
            this.zzah = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    public void zzD() {
        this.zzm = null;
        zzbm(zztd.zza);
        this.zzk.clear();
        if (this.zzR) {
            zzao();
        } else {
            zzau();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    public void zzE() {
        try {
            zzao();
            zzaI();
        } finally {
            this.zzp = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:128|129|(12:392|131|(2:133|(2:135|(6:137|(1:146)(1:143)|144|145|227|(2:402|229)(1:230))(2:396|147))(6:395|148|(1:154)|155|(1:159)|160))(2:162|(4:164|145|227|(0)(0))(2:167|(7:172|(1:174)|175|(1:181)|(1:183)(2:184|(0))|188|(1:190)(2:398|191))(2:397|171)))|358|(2:361|(1:379))|365|(1:370)(1:369)|(1:372)|373|(1:375)(1:376)|377|378)(1:192)|193|(1:197)(1:198)|199|(1:204)(1:203)|205|206|383|207|(3:209|210|(5:212|(1:214)(1:215)|(1:221)|222|(2:401|224)(3:226|227|(0)(0)))(1:400))(3:399|349|350)) */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x026a, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x035d, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0372, code lost:
    
        r4 = r22.zzv;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0374, code lost:
    
        if (r4 == null) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0379, code lost:
    
        if (r22.zzW == 2) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x037d, code lost:
    
        if (r22.zzac == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0385, code lost:
    
        if (r22.zzM >= 0) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0387, code lost:
    
        r0 = r4.zze();
        r22.zzM = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x038d, code lost:
    
        if (r0 < 0) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x038f, code lost:
    
        r5 = r22.zzg;
        r5.zzc = r4.zzh(r0);
        r5.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x039c, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x039d, code lost:
    
        if (r22.zzW != 1) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x03a1, code lost:
    
        if (r22.zzI != false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x03a3, code lost:
    
        r22.zzZ = true;
        r4.zza(r22.zzM, 0, 0, 0, 4);
        zzbg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x03b4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x03b7, code lost:
    
        r22.zzW = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x03be, code lost:
    
        if (r22.zzG == false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x03c1, code lost:
    
        r22.zzG = false;
        r0 = r22.zzg.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x03c7, code lost:
    
        if (r0 == null) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x03c9, code lost:
    
        r0.put(com.google.android.gms.internal.ads.zzte.zzb);
        r4.zza(r22.zzM, 0, 38, 0, 0);
        zzbg();
        r22.zzY = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x03e6, code lost:
    
        throw r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x03ea, code lost:
    
        if (r22.zzV != 1) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x03ec, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x03ed, code lost:
    
        r5 = r22.zzw;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x03ef, code lost:
    
        if (r5 == null) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x03f7, code lost:
    
        if (r0 >= r5.zzr.size()) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x03f9, code lost:
    
        r5 = (byte[]) r22.zzw.zzr.get(r0);
        r6 = r22.zzg.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0407, code lost:
    
        if (r6 == null) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0409, code lost:
    
        r6.put(r5);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x040f, code lost:
    
        throw r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0410, code lost:
    
        r22.zzV = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0413, code lost:
    
        throw r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0414, code lost:
    
        r0 = r22.zzg;
        r5 = r0.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0418, code lost:
    
        if (r5 == null) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x041a, code lost:
    
        r5 = r5.position();
        r6 = zzH();
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0422, code lost:
    
        r0 = zzO(r6, r0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0427, code lost:
    
        if (r0 != (-3)) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x042d, code lost:
    
        if (zzdb() == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x042f, code lost:
    
        zzbn().zzf = r22.zzab;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x043a, code lost:
    
        if (r0 != (-5)) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x043e, code lost:
    
        if (r22.zzV != 2) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0440, code lost:
    
        r22.zzg.zza();
        r22.zzV = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0447, code lost:
    
        zzam(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x044c, code lost:
    
        r0 = r22.zzg;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0452, code lost:
    
        if (r0.zzb() == false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0454, code lost:
    
        zzbn().zzf = r22.zzab;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x045e, code lost:
    
        if (r22.zzV != 2) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0460, code lost:
    
        r0.zza();
        r22.zzV = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0465, code lost:
    
        r22.zzac = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0469, code lost:
    
        if (r22.zzY != false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x046b, code lost:
    
        zzbl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0472, code lost:
    
        if (r22.zzI != false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0474, code lost:
    
        r22.zzZ = true;
        r4.zza(r22.zzM, 0, 0, 0, 4);
        zzbg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0488, code lost:
    
        if (r22.zzY != false) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x048e, code lost:
    
        if (r0.zzc() != false) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0490, code lost:
    
        r0.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0495, code lost:
    
        if (r22.zzV != 2) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0497, code lost:
    
        r22.zzV = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x049f, code lost:
    
        if (zzaT(r0) != false) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x04a1, code lost:
    
        r6 = r0.zzk();
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x04a5, code lost:
    
        if (r6 == false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x04a7, code lost:
    
        r0.zzb.zzc(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x04ac, code lost:
    
        r7 = r0.zze;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x04b0, code lost:
    
        if (r22.zzae == false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x04b2, code lost:
    
        r5 = zzbn().zze;
        r9 = r22.zzm;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x04ba, code lost:
    
        if (r9 == null) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x04bc, code lost:
    
        r5.zza(r7, r9);
        r22.zzae = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x04c2, code lost:
    
        throw r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x04c3, code lost:
    
        r22.zzab = java.lang.Math.max(r22.zzab, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x04cf, code lost:
    
        if (zzdb() != false) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x04d5, code lost:
    
        if (r0.zzd() == false) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x04d7, code lost:
    
        zzbn().zzf = r22.zzab;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x04df, code lost:
    
        r0.zzl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x04e6, code lost:
    
        if (r0.zze() == false) goto L328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x04e8, code lost:
    
        zzas(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x04ed, code lost:
    
        if (r22.zzaj == false) goto L334;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x04ef, code lost:
    
        r9 = r22.zzab;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x04f3, code lost:
    
        if (r7 > r9) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x04f5, code lost:
    
        r22.zzak += (r9 - r7) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x04ff, code lost:
    
        r22.zzab = r7;
        r22.zzaj = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0503, code lost:
    
        zzaR(r0);
        r10 = zzaS(r0);
        r7 = r7 + r22.zzak;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x050d, code lost:
    
        if (r6 == false) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x050f, code lost:
    
        r4.zzb(r22.zzM, 0, r0.zzb, r7, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0519, code lost:
    
        r5 = r22.zzM;
        r0 = r0.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x051e, code lost:
    
        if (r0 == null) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0520, code lost:
    
        r4.zza(r5, 0, r0.limit(), r7, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0528, code lost:
    
        zzbg();
        r22.zzY = true;
        r22.zzV = 0;
        r22.zza.zzc++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0537, code lost:
    
        throw r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0538, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0539, code lost:
    
        zzal(r0);
        zzax(0);
        zzav();
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x054a, code lost:
    
        throw r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0553, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0554, code lost:
    
        r12 = r5;
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000d, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0369 A[LOOP:0: B:126:0x01fa->B:230:0x0369, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0368 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.google.android.gms.internal.ads.zzhr, com.google.android.gms.internal.ads.zzte] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.MediaFormat, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.google.android.gms.internal.ads.zzln
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzX(long r23, long r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzte.zzX(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public boolean zzY() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public boolean zzZ() {
        return this.zzad;
    }

    public boolean zzaC(zzsy zzsyVar) {
        return true;
    }

    public final boolean zzaD() {
        return this.zzR;
    }

    @Nullable
    public final zzsv zzaE() {
        return this.zzv;
    }

    @Nullable
    public final zzv zzaF() {
        return this.zzw;
    }

    @Nullable
    public final MediaFormat zzaG() {
        return this.zzx;
    }

    @Nullable
    public final zzsy zzaH() {
        return this.zzC;
    }

    public final void zzaI() {
        try {
            zzsv zzsvVar = this.zzv;
            if (zzsvVar != null) {
                zzsvVar.zzk();
                this.zza.zzb++;
                zzsy zzsyVar = this.zzC;
                if (zzsyVar == null) {
                    throw null;
                }
                zzak(zzsyVar.zza);
            }
            this.zzv = null;
            this.zzr = null;
            this.zzo = null;
            zzaO();
        } catch (Throwable th) {
            this.zzv = null;
            this.zzr = null;
            this.zzo = null;
            zzaO();
            throw th;
        }
    }

    public boolean zzaL() {
        return true;
    }

    public final long zzaM() {
        return this.zzak;
    }

    public boolean zzaQ(zzv zzvVar) throws zzib {
        return true;
    }

    public void zzaR(zzhh zzhhVar) throws zzib {
    }

    public int zzaS(zzhh zzhhVar) {
        return 0;
    }

    public boolean zzaT(zzhh zzhhVar) {
        return false;
    }

    public final long zzaU() {
        return this.zzag;
    }

    public final float zzaX() {
        return this.zzt;
    }

    @Nullable
    public final zzlm zzaY() {
        return this.zzq;
    }

    public abstract int zzac(zztg zztgVar, zzv zzvVar) throws zzti;

    public abstract List zzad(zztg zztgVar, zzv zzvVar, boolean z) throws zzti;

    public boolean zzae(zzv zzvVar) {
        return false;
    }

    public abstract zzss zzaf(zzsy zzsyVar, zzv zzvVar, @Nullable MediaCrypto mediaCrypto, float f);

    public zzht zzag(zzsy zzsyVar, zzv zzvVar, zzv zzvVar2) {
        throw null;
    }

    public float zzai(float f, zzv zzvVar, zzv[] zzvVarArr) {
        throw null;
    }

    public void zzaj(String str, zzss zzssVar, long j, long j2) {
        throw null;
    }

    public void zzak(String str) {
        throw null;
    }

    public void zzal(Exception exc) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    @androidx.annotation.Nullable
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.gms.internal.ads.zzht zzam(com.google.android.gms.internal.ads.zzkj r14) throws com.google.android.gms.internal.ads.zzib {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzte.zzam(com.google.android.gms.internal.ads.zzkj):com.google.android.gms.internal.ads.zzht");
    }

    public void zzan(zzv zzvVar, @Nullable MediaFormat mediaFormat) throws zzib {
        throw null;
    }

    public void zzap() {
    }

    public abstract boolean zzaq(long j, long j2, @Nullable zzsv zzsvVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) throws zzib;

    public void zzar() throws zzib {
        throw null;
    }

    public void zzas(zzhh zzhhVar) throws zzib {
        throw null;
    }

    public final void zzaz() {
        this.zzai = true;
    }

    public final /* synthetic */ zzlm zzbe() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzhr, com.google.android.gms.internal.ads.zzlp
    public final int zzu() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    public void zzy(boolean z, boolean z2) throws zzib {
        this.zza = new zzhs();
    }

    private final boolean zzau() {
        if (this.zzv == null) {
            return false;
        }
        if (zzaK()) {
            zzaI();
            return true;
        }
        if (zzaL()) {
            zzav();
            return false;
        }
        this.zzaj = true;
        return false;
    }

    private final void zzav() {
        try {
            zzsv zzsvVar = this.zzv;
            if (zzsvVar == null) {
                throw null;
            }
            zzsvVar.zzj();
        } finally {
            zzaN();
        }
    }

    private final boolean zzay(long j) {
        return this.zzs == -9223372036854775807L || zzL().zzb() - j < this.zzs;
    }

    public static boolean zzbd(zzv zzvVar) {
        return zzvVar.zzN == 0;
    }

    private final boolean zzbi(@Nullable zzv zzvVar) throws zzib {
        if (this.zzv != null && this.zzX != 3 && zze() != 0) {
            float f = this.zzu;
            zzvVar.getClass();
            float fZzai = zzai(f, zzvVar, zzI());
            float f2 = this.zzz;
            if (f2 != fZzai) {
                if (fZzai == -1.0f) {
                    zzbk();
                    return false;
                }
                if (f2 != -1.0f || fZzai > this.zze) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fZzai);
                    zzsv zzsvVar = this.zzv;
                    zzsvVar.getClass();
                    zzsvVar.zzo(bundle);
                    this.zzz = fZzai;
                }
            }
        }
        return true;
    }

    private final boolean zzbj() throws zzib {
        if (this.zzY) {
            this.zzW = 1;
            if (this.zzF) {
                this.zzX = 3;
                return false;
            }
            this.zzX = 2;
        } else {
            zzbo();
        }
        return true;
    }

    private final void zzbk() throws zzib {
        if (this.zzY) {
            this.zzW = 1;
            this.zzX = 3;
        } else {
            zzaI();
            zzaA();
        }
    }

    private final void zzbl() throws zzib {
        int i = this.zzX;
        if (i == 1) {
            zzav();
            return;
        }
        if (i == 2) {
            zzav();
            zzbo();
        } else if (i != 3) {
            this.zzad = true;
            zzar();
        } else {
            zzaI();
            zzaA();
        }
    }

    private final zztd zzbn() {
        ArrayDeque arrayDeque = this.zzk;
        return !arrayDeque.isEmpty() ? (zztd) arrayDeque.getLast() : this.zzaf;
    }

    private final void zzbo() throws zzib {
        zzrs zzrsVar = this.zzp;
        zzrsVar.getClass();
        this.zzo = zzrsVar;
        this.zzW = 0;
        this.zzX = 0;
    }

    private final boolean zzbp(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zzv zzvVar = this.zzn;
        return (zzvVar != null && Objects.equals(zzvVar.zzo, "audio/opus") && zzadz.zzf(j, j2)) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    public void zzA(long j, boolean z, boolean z2) throws zzib {
        if (z2) {
            this.zzac = false;
            this.zzad = false;
            if (this.zzR) {
                zzat();
            } else {
                zzaJ();
            }
            zzel zzelVar = this.zzaf.zze;
            if (zzelVar.zzc() > 0) {
                this.zzae = true;
            }
            zzelVar.zzb();
            this.zzk.clear();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhr, com.google.android.gms.internal.ads.zzln
    public final long zzT(long j, long j2) {
        return zzah(j, j2, this.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzhr, com.google.android.gms.internal.ads.zzln
    public void zzV(float f, float f2) throws zzib {
        this.zzt = f;
        this.zzu = f2;
        zzbi(this.zzw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ea A[Catch: Exception -> 0x0169, TryCatch #3 {Exception -> 0x0169, blocks: (B:72:0x0157, B:78:0x0174, B:80:0x017c, B:82:0x0184, B:84:0x018e, B:86:0x0196, B:88:0x019e, B:108:0x01e4, B:110:0x01ea, B:114:0x01f7, B:116:0x01fd, B:120:0x020a, B:122:0x0210, B:147:0x0269, B:149:0x026f, B:127:0x021e, B:129:0x0226, B:131:0x022e, B:133:0x0236, B:135:0x023e, B:137:0x0246, B:139:0x024e, B:141:0x0258, B:143:0x0262, B:93:0x01ac, B:95:0x01b4, B:99:0x01c0, B:101:0x01ca, B:103:0x01d2, B:105:0x01da), top: B:202:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x026f A[Catch: Exception -> 0x0169, TRY_LEAVE, TryCatch #3 {Exception -> 0x0169, blocks: (B:72:0x0157, B:78:0x0174, B:80:0x017c, B:82:0x0184, B:84:0x018e, B:86:0x0196, B:88:0x019e, B:108:0x01e4, B:110:0x01ea, B:114:0x01f7, B:116:0x01fd, B:120:0x020a, B:122:0x0210, B:147:0x0269, B:149:0x026f, B:127:0x021e, B:129:0x0226, B:131:0x022e, B:133:0x0236, B:135:0x023e, B:137:0x0246, B:139:0x024e, B:141:0x0258, B:143:0x0262, B:93:0x01ac, B:95:0x01b4, B:99:0x01c0, B:101:0x01ca, B:103:0x01d2, B:105:0x01da), top: B:202:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ed A[Catch: zztb -> 0x0084, TryCatch #7 {zztb -> 0x0084, blocks: (B:24:0x0057, B:26:0x005e, B:28:0x0062, B:30:0x0078, B:35:0x0089, B:39:0x0095, B:41:0x009d, B:43:0x00a1, B:45:0x00a5, B:47:0x00ae, B:175:0x02d3, B:177:0x02ed, B:179:0x02f6, B:182:0x0302, B:183:0x0304, B:178:0x02f0, B:185:0x0306, B:186:0x0307, B:188:0x030c, B:189:0x030d, B:190:0x0317, B:37:0x008c, B:38:0x0094, B:192:0x031a), top: B:210:0x0057, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02f0 A[Catch: zztb -> 0x0084, TryCatch #7 {zztb -> 0x0084, blocks: (B:24:0x0057, B:26:0x005e, B:28:0x0062, B:30:0x0078, B:35:0x0089, B:39:0x0095, B:41:0x009d, B:43:0x00a1, B:45:0x00a5, B:47:0x00ae, B:175:0x02d3, B:177:0x02ed, B:179:0x02f6, B:182:0x0302, B:183:0x0304, B:178:0x02f0, B:185:0x0306, B:186:0x0307, B:188:0x030c, B:189:0x030d, B:190:0x0317, B:37:0x008c, B:38:0x0094, B:192:0x031a), top: B:210:0x0057, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bd  */
    /* JADX WARN: Type inference failed for: r0v34, types: [com.google.android.gms.internal.ads.zzsv] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v62, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.google.android.gms.internal.ads.zzhr, com.google.android.gms.internal.ads.zzte] */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18, types: [com.google.android.gms.internal.ads.zzsu, com.google.android.gms.internal.ads.zztc] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzaA() throws com.google.android.gms.internal.ads.zzib {
        /*
            Method dump skipped, instruction units count: 804
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzte.zzaA():void");
    }

    public final boolean zzaB(zzv zzvVar) {
        return this.zzp == null && zzae(zzvVar);
    }

    public boolean zzaK() {
        int i = this.zzX;
        if (i == 3 || ((this.zzE && !this.zzaa) || (this.zzF && this.zzZ))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            zzbo();
            return false;
        } catch (zzib e) {
            zzdt.zzd("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public zzsx zzaP(Throwable th, @Nullable zzsy zzsyVar) {
        return new zzsx(th, zzsyVar);
    }

    @CallSuper
    public void zzaV(long j) {
        this.zzag = j;
        while (true) {
            ArrayDeque arrayDeque = this.zzk;
            if (arrayDeque.isEmpty() || j < ((zztd) arrayDeque.peek()).zzb) {
                return;
            }
            zztd zztdVar = (zztd) arrayDeque.poll();
            zztdVar.getClass();
            zzbm(zztdVar);
            zzap();
        }
    }

    public final boolean zzaW() {
        if (this.zzm == null) {
            return false;
        }
        if (zzQ() || zzbf()) {
            return true;
        }
        return this.zzL != -9223372036854775807L && zzL().zzb() < this.zzL;
    }

    public final boolean zzaZ() throws zzib {
        return zzbi(this.zzw);
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final int zzab(zzv zzvVar) throws zzib {
        try {
            return zzac(this.zzd, zzvVar);
        } catch (zzti e) {
            throw zzN(e, zzvVar, false, 4002);
        }
    }

    public final long zzba() {
        return this.zzaf.zzf;
    }

    public final long zzbb() {
        return this.zzaf.zzd;
    }

    public final long zzbc() {
        return this.zzaf.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhr, com.google.android.gms.internal.ads.zzli
    public void zzx(int i, @Nullable Object obj) throws zzib {
        if (i == 11) {
            zzlm zzlmVar = (zzlm) obj;
            zzlmVar.getClass();
            this.zzq = zzlmVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // com.google.android.gms.internal.ads.zzhr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzz(com.google.android.gms.internal.ads.zzv[] r12, long r13, long r15, com.google.android.gms.internal.ads.zzuu r17) throws com.google.android.gms.internal.ads.zzib {
        /*
            r11 = this;
            com.google.android.gms.internal.ads.zztd r12 = r11.zzaf
            long r0 = r12.zzd
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 != 0) goto L24
            com.google.android.gms.internal.ads.zztd r4 = new com.google.android.gms.internal.ads.zztd
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.zzbm(r4)
            boolean r12 = r11.zzai
            if (r12 == 0) goto L56
            r11.zzap()
            return
        L24:
            java.util.ArrayDeque r12 = r11.zzk
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L57
            long r0 = r11.zzab
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3c
            long r4 = r11.zzag
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L57
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L57
        L3c:
            com.google.android.gms.internal.ads.zztd r4 = new com.google.android.gms.internal.ads.zztd
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.zzbm(r4)
            com.google.android.gms.internal.ads.zztd r12 = r11.zzaf
            long r12 = r12.zzd
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L56
            r11.zzap()
        L56:
            return
        L57:
            com.google.android.gms.internal.ads.zztd r0 = new com.google.android.gms.internal.ads.zztd
            long r1 = r11.zzab
            r3 = r13
            r5 = r15
            r0.<init>(r1, r3, r5)
            r12.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzte.zzz(com.google.android.gms.internal.ads.zzv[], long, long, com.google.android.gms.internal.ads.zzuu):void");
    }

    public zzte(int i, zzst zzstVar, zztg zztgVar, boolean z, float f) {
        super(i);
        this.zzc = zzstVar;
        zztgVar.getClass();
        this.zzd = zztgVar;
        this.zze = f;
        this.zzf = new zzhh(0, 0);
        this.zzg = new zzhh(0, 0);
        this.zzh = new zzhh(2, 0);
        zzsm zzsmVar = new zzsm();
        this.zzi = zzsmVar;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzt = 1.0f;
        this.zzu = 1.0f;
        this.zzs = -9223372036854775807L;
        this.zzk = new ArrayDeque();
        this.zzaf = zztd.zza;
        zzsmVar.zzj(0);
        zzsmVar.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzrm();
        this.zzz = -1.0f;
        this.zzD = 0;
        this.zzV = 0;
        this.zzM = -1;
        this.zzN = -1;
        this.zzL = -9223372036854775807L;
        this.zzab = -9223372036854775807L;
        this.zzag = -9223372036854775807L;
        this.zzJ = -9223372036854775807L;
        this.zzW = 0;
        this.zzX = 0;
        this.zza = new zzhs();
        this.zzaj = false;
        this.zzak = 0L;
    }

    private final void zzat() {
        zzaw();
        this.zzT = false;
        this.zzi.zza();
        this.zzh.zza();
        this.zzS = false;
        this.zzl.zzb();
    }

    private final boolean zzax(int i) throws zzib {
        zzkj zzkjVarZzH = zzH();
        zzhh zzhhVar = this.zzf;
        zzhhVar.zza();
        int iZzO = zzO(zzkjVarZzH, zzhhVar, i | 4);
        if (iZzO == -5) {
            zzam(zzkjVarZzH);
            return true;
        }
        if (iZzO == -4 && zzhhVar.zzb()) {
            this.zzac = true;
            zzbl();
            return false;
        }
        return false;
    }

    public final boolean zzaJ() throws zzib {
        boolean zZzau = zzau();
        if (zZzau) {
            zzaA();
        }
        return zZzau;
    }

    @CallSuper
    public void zzaN() {
        zzbg();
        zzbh();
        zzaw();
        this.zzL = -9223372036854775807L;
        this.zzZ = false;
        this.zzJ = -9223372036854775807L;
        this.zzY = false;
        this.zzG = false;
        this.zzH = false;
        this.zzP = false;
        this.zzQ = false;
        this.zzW = 0;
        this.zzX = 0;
        this.zzV = this.zzU ? 1 : 0;
        this.zzaj = false;
        this.zzak = 0L;
    }

    @CallSuper
    public final void zzaO() {
        zzaN();
        this.zzA = null;
        this.zzC = null;
        this.zzw = null;
        this.zzx = null;
        this.zzy = false;
        this.zzaa = false;
        this.zzz = -1.0f;
        this.zzD = 0;
        this.zzE = false;
        this.zzF = false;
        this.zzI = false;
        this.zzK = false;
        this.zzU = false;
        this.zzV = 0;
    }

    public long zzah(long j, long j2, boolean z) {
        return super.zzT(j, j2);
    }

    private final void zzaw() {
        this.zzab = -9223372036854775807L;
        this.zzaf.zzf = -9223372036854775807L;
        this.zzag = -9223372036854775807L;
    }
}
