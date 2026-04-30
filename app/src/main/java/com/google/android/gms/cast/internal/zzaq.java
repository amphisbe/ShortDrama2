package com.google.android.gms.cast.internal;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.cast.AdBreakStatus;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaLiveSeekableRange;
import com.google.android.gms.cast.MediaLoadRequestData;
import com.google.android.gms.cast.MediaQueueItem;
import com.google.android.gms.cast.MediaSeekOptions;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.TextTrackStyle;
import com.google.android.gms.cast.internal.media.MediaCommon;
import com.google.android.gms.common.internal.Preconditions;
import com.inmobi.media.C2492y0;
import com.lzx.starrysky.manager.PlaybackStage;
import com.smartdigimkt.m6.a;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzaq extends zzd {
    public static final String zzb;

    @VisibleForTesting
    final zzau zzc;

    @VisibleForTesting
    final zzau zzd;

    @VisibleForTesting
    final zzau zze;

    @VisibleForTesting
    final zzau zzf;

    @VisibleForTesting
    final zzau zzg;

    @VisibleForTesting
    final zzau zzh;

    @VisibleForTesting
    final zzau zzi;

    @VisibleForTesting
    final zzau zzj;

    @VisibleForTesting
    final zzau zzk;

    @VisibleForTesting
    final zzau zzl;

    @VisibleForTesting
    final zzau zzm;

    @VisibleForTesting
    final zzau zzn;

    @VisibleForTesting
    final zzau zzo;

    @VisibleForTesting
    final zzau zzp;

    @VisibleForTesting
    final zzau zzq;

    @VisibleForTesting
    final zzau zzr;

    @VisibleForTesting
    final zzau zzs;

    @VisibleForTesting
    final zzau zzt;

    @VisibleForTesting
    final zzau zzu;
    private long zzv;

    @Nullable
    private MediaStatus zzw;

    @Nullable
    private Long zzx;
    private zzan zzy;
    private int zzz;

    private final boolean zzZ() {
        return this.zzz != -1;
    }

    public final long zzI(zzas zzasVar) throws IllegalStateException, zzao {
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "SKIP_AD");
            jSONObject.put("mediaSessionId", zzn());
        } catch (JSONException e) {
            this.zza.w(String.format(Locale.ROOT, "Error creating SkipAd message: %s", e.getMessage()), new Object[0]);
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzu.zzb(jZzd, zzasVar);
        return jZzd;
    }

    @Nullable
    public final MediaInfo zzK() {
        MediaStatus mediaStatus = this.zzw;
        if (mediaStatus == null) {
            return null;
        }
        return mediaStatus.getMediaInfo();
    }

    @Nullable
    public final MediaStatus zzL() {
        return this.zzw;
    }

    public final void zzQ(zzan zzanVar) {
        this.zzy = zzanVar;
    }

    static {
        int i = CastUtils.zza;
        zzb = "urn:x-cast:com.google.cast.media";
    }

    public zzaq(@Nullable String str) {
        super(zzb, "MediaControlChannel", null);
        this.zzz = -1;
        zzau zzauVar = new zzau(86400000L, a.r.v);
        this.zzc = zzauVar;
        zzau zzauVar2 = new zzau(86400000L, "pause");
        this.zzd = zzauVar2;
        zzau zzauVar3 = new zzau(86400000L, "play");
        this.zze = zzauVar3;
        zzau zzauVar4 = new zzau(86400000L, "stop");
        this.zzf = zzauVar4;
        zzau zzauVar5 = new zzau(10000L, "seek");
        this.zzg = zzauVar5;
        zzau zzauVar6 = new zzau(86400000L, MediaRouteProviderProtocol.CLIENT_DATA_VOLUME);
        this.zzh = zzauVar6;
        zzau zzauVar7 = new zzau(86400000L, "mute");
        this.zzi = zzauVar7;
        zzau zzauVar8 = new zzau(86400000L, "status");
        this.zzj = zzauVar8;
        zzau zzauVar9 = new zzau(86400000L, "activeTracks");
        this.zzk = zzauVar9;
        zzau zzauVar10 = new zzau(86400000L, "trackStyle");
        this.zzl = zzauVar10;
        zzau zzauVar11 = new zzau(86400000L, "queueInsert");
        this.zzm = zzauVar11;
        zzau zzauVar12 = new zzau(86400000L, "queueUpdate");
        this.zzn = zzauVar12;
        zzau zzauVar13 = new zzau(86400000L, "queueRemove");
        this.zzo = zzauVar13;
        zzau zzauVar14 = new zzau(86400000L, "queueReorder");
        this.zzp = zzauVar14;
        zzau zzauVar15 = new zzau(86400000L, "queueFetchItemIds");
        this.zzq = zzauVar15;
        zzau zzauVar16 = new zzau(86400000L, "queueFetchItemRange");
        this.zzs = zzauVar16;
        this.zzr = new zzau(86400000L, "queueFetchItems");
        zzau zzauVar17 = new zzau(86400000L, "setPlaybackRate");
        this.zzt = zzauVar17;
        zzau zzauVar18 = new zzau(86400000L, "skipAd");
        this.zzu = zzauVar18;
        zzc(zzauVar);
        zzc(zzauVar2);
        zzc(zzauVar3);
        zzc(zzauVar4);
        zzc(zzauVar5);
        zzc(zzauVar6);
        zzc(zzauVar7);
        zzc(zzauVar8);
        zzc(zzauVar9);
        zzc(zzauVar10);
        zzc(zzauVar11);
        zzc(zzauVar12);
        zzc(zzauVar13);
        zzc(zzauVar14);
        zzc(zzauVar15);
        zzc(zzauVar16);
        zzc(zzauVar16);
        zzc(zzauVar17);
        zzc(zzauVar18);
        zzT();
    }

    private final void zzT() {
        this.zzv = 0L;
        this.zzw = null;
        Iterator it = zza().iterator();
        while (it.hasNext()) {
            ((zzau) it.next()).zzc(2002);
        }
    }

    private final void zzU(JSONObject jSONObject, String str) {
        if (jSONObject.has("sequenceNumber")) {
            this.zzz = jSONObject.optInt("sequenceNumber", -1);
        } else {
            this.zza.w(str.concat(" message is missing a sequence number."), new Object[0]);
        }
    }

    private final void zzV() {
        zzan zzanVar = this.zzy;
        if (zzanVar != null) {
            zzanVar.zzc();
        }
    }

    private final void zzW() {
        zzan zzanVar = this.zzy;
        if (zzanVar != null) {
            zzanVar.zzd();
        }
    }

    private final void zzX() {
        zzan zzanVar = this.zzy;
        if (zzanVar != null) {
            zzanVar.zzk();
        }
    }

    private final void zzY() {
        zzan zzanVar = this.zzy;
        if (zzanVar != null) {
            zzanVar.zzm();
        }
    }

    @Nullable
    private static int[] zzaa(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.getInt(i);
        }
        return iArr;
    }

    public final long zzA(zzas zzasVar, int i, long j, @Nullable MediaQueueItem[] mediaQueueItemArr, int i2, @Nullable Boolean bool, @Nullable Integer num, @Nullable JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException, zzao {
        if (j != -1 && j < 0) {
            throw new IllegalArgumentException("playPosition cannot be negative: " + j);
        }
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "QUEUE_UPDATE");
            jSONObject2.put("mediaSessionId", zzn());
            if (i != 0) {
                jSONObject2.put("currentItemId", i);
            }
            if (i2 != 0) {
                jSONObject2.put("jump", i2);
            }
            if (mediaQueueItemArr != null && mediaQueueItemArr.length > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < mediaQueueItemArr.length; i3++) {
                    jSONArray.put(i3, mediaQueueItemArr[i3].toJson());
                }
                jSONObject2.put("items", jSONArray);
            }
            if (bool != null) {
                jSONObject2.put("shuffle", bool);
            }
            String strZza = MediaCommon.zza(num);
            if (strZza != null) {
                jSONObject2.put("repeatMode", strZza);
            }
            if (j != -1) {
                jSONObject2.put("currentTime", CastUtils.millisecToSec(j));
            }
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
            if (zzZ()) {
                jSONObject2.put("sequenceNumber", this.zzz);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzn.zzb(jZzd, new zzam(this, zzasVar));
        return jZzd;
    }

    public final long zzB(zzas zzasVar) throws IllegalStateException {
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "GET_STATUS");
            MediaStatus mediaStatus = this.zzw;
            if (mediaStatus != null) {
                jSONObject.put("mediaSessionId", mediaStatus.zzb());
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzj.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzC(zzas zzasVar, MediaSeekOptions mediaSeekOptions) throws IllegalStateException, zzao {
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        long position = mediaSeekOptions.isSeekToInfinite() ? 4294967296000L : mediaSeekOptions.getPosition();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "SEEK");
            jSONObject.put("mediaSessionId", zzn());
            jSONObject.put("currentTime", CastUtils.millisecToSec(position));
            if (mediaSeekOptions.getResumeState() == 1) {
                jSONObject.put("resumeState", "PLAYBACK_START");
            } else if (mediaSeekOptions.getResumeState() == 2) {
                jSONObject.put("resumeState", "PLAYBACK_PAUSE");
            }
            if (mediaSeekOptions.getCustomData() != null) {
                jSONObject.put("customData", mediaSeekOptions.getCustomData());
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzx = Long.valueOf(position);
        this.zzg.zzb(jZzd, new zzal(this, zzasVar));
        return jZzd;
    }

    public final long zzD(zzas zzasVar, long[] jArr) throws IllegalStateException, zzao {
        if (jArr == null) {
            throw new IllegalArgumentException("trackIds cannot be null");
        }
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "EDIT_TRACKS_INFO");
            jSONObject.put("mediaSessionId", zzn());
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < jArr.length; i++) {
                jSONArray.put(i, jArr[i]);
            }
            jSONObject.put("activeTrackIds", jSONArray);
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzk.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzE(zzas zzasVar, double d, @Nullable JSONObject jSONObject) throws IllegalStateException, zzao {
        if (this.zzw == null) {
            throw new zzao();
        }
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "SET_PLAYBACK_RATE");
            jSONObject2.put("playbackRate", d);
            Preconditions.checkNotNull(this.zzw, "mediaStatus should not be null");
            jSONObject2.put("mediaSessionId", this.zzw.zzb());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzt.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzF(zzas zzasVar, boolean z, @Nullable JSONObject jSONObject) throws IllegalStateException, zzao {
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "SET_VOLUME");
            jSONObject2.put("mediaSessionId", zzn());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("muted", z);
            jSONObject2.put(MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, jSONObject3);
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzi.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzH(zzas zzasVar, TextTrackStyle textTrackStyle) throws IllegalStateException, zzao {
        if (textTrackStyle == null) {
            throw new IllegalArgumentException("trackStyle cannot be null");
        }
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "EDIT_TRACKS_INFO");
            jSONObject.put("textTrackStyle", textTrackStyle.zza());
            jSONObject.put("mediaSessionId", zzn());
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzl.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzJ(zzas zzasVar, @Nullable JSONObject jSONObject) throws IllegalStateException, zzao {
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "STOP");
            jSONObject2.put("mediaSessionId", zzn());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzf.zzb(jZzd, zzasVar);
        return jZzd;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0263 A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026d A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0280 A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0290 A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x029d A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a7 A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ae A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b5 A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02bc A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02cd A[Catch: JSONException -> 0x00c9, TryCatch #0 {JSONException -> 0x00c9, blocks: (B:3:0x0014, B:38:0x0099, B:40:0x00a5, B:41:0x00b2, B:43:0x00b8, B:46:0x00cc, B:48:0x00d2, B:50:0x00de, B:52:0x00f2, B:73:0x012d, B:75:0x0142, B:77:0x015e, B:79:0x0164, B:81:0x016a, B:83:0x0170, B:85:0x0176, B:87:0x0182, B:89:0x018c, B:91:0x0192, B:92:0x019a, B:94:0x01a0, B:95:0x01b0, B:98:0x01b6, B:100:0x01c0, B:101:0x01d1, B:103:0x01d7, B:104:0x01e7, B:106:0x01f3, B:108:0x01ff, B:109:0x0210, B:111:0x0216, B:112:0x0226, B:114:0x0232, B:116:0x0244, B:127:0x0263, B:130:0x0268, B:132:0x027c, B:134:0x0280, B:135:0x028c, B:137:0x0290, B:138:0x0299, B:140:0x029d, B:141:0x02a3, B:143:0x02a7, B:144:0x02aa, B:146:0x02ae, B:147:0x02b1, B:149:0x02b5, B:150:0x02b8, B:152:0x02bc, B:154:0x02c6, B:155:0x02c9, B:157:0x02cd, B:159:0x02e5, B:160:0x02ed, B:162:0x02f3, B:131:0x026d, B:120:0x024f, B:122:0x0257, B:158:0x02d7), top: B:167:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzO(java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.internal.zzaq.zzO(java.lang.String):void");
    }

    public final long zzj() {
        MediaStatus mediaStatus;
        AdBreakStatus adBreakStatus;
        if (this.zzv == 0 || (mediaStatus = this.zzw) == null || (adBreakStatus = mediaStatus.getAdBreakStatus()) == null) {
            return 0L;
        }
        double playbackRate = mediaStatus.getPlaybackRate();
        if (playbackRate == 0.0d) {
            playbackRate = 1.0d;
        }
        return zzR(mediaStatus.getPlayerState() != 2 ? 0.0d : playbackRate, adBreakStatus.getCurrentBreakClipTimeInMs(), 0L);
    }

    public final long zzk() {
        MediaLiveSeekableRange liveSeekableRange;
        MediaStatus mediaStatus = this.zzw;
        if (mediaStatus == null || (liveSeekableRange = mediaStatus.getLiveSeekableRange()) == null) {
            return 0L;
        }
        long endTime = liveSeekableRange.getEndTime();
        return !liveSeekableRange.isLiveDone() ? zzR(1.0d, endTime, -1L) : endTime;
    }

    public final long zzl() {
        MediaLiveSeekableRange liveSeekableRange;
        MediaStatus mediaStatus = this.zzw;
        if (mediaStatus == null || (liveSeekableRange = mediaStatus.getLiveSeekableRange()) == null) {
            return 0L;
        }
        long startTime = liveSeekableRange.getStartTime();
        if (liveSeekableRange.isMovingWindow()) {
            startTime = zzR(1.0d, startTime, -1L);
        }
        return liveSeekableRange.isLiveDone() ? Math.min(startTime, liveSeekableRange.getEndTime()) : startTime;
    }

    public final long zzn() throws zzao {
        MediaStatus mediaStatus = this.zzw;
        if (mediaStatus != null) {
            return mediaStatus.zzb();
        }
        throw new zzao();
    }

    public final long zzq(zzas zzasVar, @Nullable JSONObject jSONObject) throws IllegalStateException, zzao {
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", PlaybackStage.PAUSE);
            jSONObject2.put("mediaSessionId", zzn());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzd.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzr(zzas zzasVar, @Nullable JSONObject jSONObject) throws IllegalStateException, zzao {
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "PLAY");
            jSONObject2.put("mediaSessionId", zzn());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zze.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzt(zzas zzasVar, int i, int i2, int i3) throws IllegalArgumentException, zzao {
        if (i2 > 0 && i3 == 0) {
            i3 = 0;
        } else if (i2 != 0 || i3 <= 0) {
            throw new IllegalArgumentException("Exactly one of nextCount and prevCount must be positive and the other must be zero");
        }
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "QUEUE_GET_ITEM_RANGE");
            jSONObject.put("mediaSessionId", zzn());
            jSONObject.put("itemId", i);
            if (i2 > 0) {
                jSONObject.put("nextCount", i2);
            }
            if (i3 > 0) {
                jSONObject.put("prevCount", i3);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzs.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzu(zzas zzasVar) throws IllegalStateException, zzao {
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "QUEUE_GET_ITEM_IDS");
            jSONObject.put("mediaSessionId", zzn());
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzq.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzv(zzas zzasVar, int[] iArr) throws IllegalArgumentException, zzao {
        JSONObject jSONObject = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "QUEUE_GET_ITEMS");
            jSONObject.put("mediaSessionId", zzn());
            JSONArray jSONArray = new JSONArray();
            for (int i : iArr) {
                jSONArray.put(i);
            }
            jSONObject.put("itemIds", jSONArray);
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        this.zzr.zzb(jZzd, zzasVar);
        return jZzd;
    }

    public final long zzw(zzas zzasVar, MediaQueueItem[] mediaQueueItemArr, int i, int i2, int i3, long j, @Nullable JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException, zzao {
        if (mediaQueueItemArr == null || mediaQueueItemArr.length == 0) {
            throw new IllegalArgumentException("itemsToInsert must not be null or empty.");
        }
        if (j != -1 && j < 0) {
            throw new IllegalArgumentException("playPosition can not be negative: " + j);
        }
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "QUEUE_INSERT");
            jSONObject2.put("mediaSessionId", zzn());
            JSONArray jSONArray = new JSONArray();
            for (int i4 = 0; i4 < mediaQueueItemArr.length; i4++) {
                jSONArray.put(i4, mediaQueueItemArr[i4].toJson());
            }
            jSONObject2.put("items", jSONArray);
            if (i != 0) {
                jSONObject2.put("insertBefore", i);
            }
            if (i3 != -1) {
                jSONObject2.put("currentItemIndex", 0);
            }
            if (j != -1) {
                jSONObject2.put("currentTime", CastUtils.millisecToSec(j));
            }
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
            if (zzZ()) {
                jSONObject2.put("sequenceNumber", this.zzz);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzm.zzb(jZzd, new zzam(this, zzasVar));
        return jZzd;
    }

    public final long zzx(zzas zzasVar, MediaQueueItem[] mediaQueueItemArr, int i, int i2, long j, @Nullable JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        int length;
        String strZza;
        if (mediaQueueItemArr == null || (length = mediaQueueItemArr.length) == 0) {
            throw new IllegalArgumentException("items must not be null or empty.");
        }
        if (i < 0 || i >= length) {
            throw new IllegalArgumentException("Invalid startIndex: " + i);
        }
        if (j != -1 && j < 0) {
            throw new IllegalArgumentException("playPosition can not be negative: " + j);
        }
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        this.zzc.zzb(jZzd, zzasVar);
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "QUEUE_LOAD");
            JSONArray jSONArray = new JSONArray();
            for (int i3 = 0; i3 < mediaQueueItemArr.length; i3++) {
                jSONArray.put(i3, mediaQueueItemArr[i3].toJson());
            }
            jSONObject2.put("items", jSONArray);
            strZza = MediaCommon.zza(Integer.valueOf(i2));
        } catch (JSONException unused) {
        }
        if (strZza == null) {
            throw new IllegalArgumentException("Invalid repeat mode: " + i2);
        }
        jSONObject2.put("repeatMode", strZza);
        jSONObject2.put("startIndex", i);
        if (j != -1) {
            jSONObject2.put("currentTime", CastUtils.millisecToSec(j));
        }
        if (jSONObject != null) {
            jSONObject2.put("customData", jSONObject);
        }
        if (zzZ()) {
            jSONObject2.put("sequenceNumber", this.zzz);
        }
        zzg(jSONObject2.toString(), jZzd, null);
        return jZzd;
    }

    public final long zzy(zzas zzasVar, int[] iArr, @Nullable JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException, zzao {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("itemIdsToRemove must not be null or empty.");
        }
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "QUEUE_REMOVE");
            jSONObject2.put("mediaSessionId", zzn());
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < iArr.length; i++) {
                jSONArray.put(i, iArr[i]);
            }
            jSONObject2.put("itemIds", jSONArray);
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
            if (zzZ()) {
                jSONObject2.put("sequenceNumber", this.zzz);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzo.zzb(jZzd, new zzam(this, zzasVar));
        return jZzd;
    }

    public final long zzz(zzas zzasVar, int[] iArr, int i, @Nullable JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException, zzao {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("itemIdsToReorder must not be null or empty.");
        }
        JSONObject jSONObject2 = new JSONObject();
        long jZzd = zzd();
        try {
            jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject2.put("type", "QUEUE_REORDER");
            jSONObject2.put("mediaSessionId", zzn());
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                jSONArray.put(i2, iArr[i2]);
            }
            jSONObject2.put("itemIds", jSONArray);
            if (i != 0) {
                jSONObject2.put("insertBefore", i);
            }
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
            if (zzZ()) {
                jSONObject2.put("sequenceNumber", this.zzz);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), jZzd, null);
        this.zzp.zzb(jZzd, new zzam(this, zzasVar));
        return jZzd;
    }

    private final long zzR(double d, long j, long j2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.zzv;
        if (jElapsedRealtime < 0) {
            jElapsedRealtime = 0;
        }
        if (jElapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (jElapsedRealtime * d));
        if (j2 > 0 && j3 > j2) {
            return j2;
        }
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    private static zzap zzS(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        MediaError mediaErrorZza = MediaError.zza(jSONObject);
        zzap zzapVar = new zzap();
        int i = CastUtils.zza;
        if (jSONObject.has("customData")) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("customData");
        } else {
            jSONObjectOptJSONObject = null;
        }
        zzapVar.zza = jSONObjectOptJSONObject;
        zzapVar.zzb = mediaErrorZza;
        return zzapVar;
    }

    public final long zzG(zzas zzasVar, double d, @Nullable JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException, zzao {
        if (!Double.isInfinite(d) && !Double.isNaN(d)) {
            JSONObject jSONObject2 = new JSONObject();
            long jZzd = zzd();
            try {
                jSONObject2.put(C2492y0.KEY_REQUEST_ID, jZzd);
                jSONObject2.put("type", "SET_VOLUME");
                jSONObject2.put("mediaSessionId", zzn());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, d);
                jSONObject2.put(MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, jSONObject3);
                if (jSONObject != null) {
                    jSONObject2.put("customData", jSONObject);
                }
            } catch (JSONException unused) {
            }
            zzg(jSONObject2.toString(), jZzd, null);
            this.zzh.zzb(jZzd, zzasVar);
            return jZzd;
        }
        throw new IllegalArgumentException("Volume cannot be " + d);
    }

    public final void zzP(long j, int i) {
        Iterator it = zza().iterator();
        while (it.hasNext()) {
            ((zzau) it.next()).zzd(j, i, null);
        }
    }

    @Override // com.google.android.gms.cast.internal.zzp
    public final void zzf() {
        zzb();
        zzT();
    }

    public final long zzm() {
        MediaStatus mediaStatus;
        MediaInfo mediaInfoZzK = zzK();
        if (mediaInfoZzK == null || (mediaStatus = this.zzw) == null) {
            return 0L;
        }
        Long l = this.zzx;
        if (l != null) {
            if (l.equals(4294967296000L)) {
                if (this.zzw.getLiveSeekableRange() != null) {
                    return Math.min(l.longValue(), zzk());
                }
                if (zzo() >= 0) {
                    return Math.min(l.longValue(), zzo());
                }
            }
            return l.longValue();
        }
        if (this.zzv == 0) {
            return 0L;
        }
        double playbackRate = mediaStatus.getPlaybackRate();
        long streamPosition = mediaStatus.getStreamPosition();
        int playerState = mediaStatus.getPlayerState();
        if (playbackRate != 0.0d && playerState == 2) {
            return zzR(playbackRate, streamPosition, mediaInfoZzK.getStreamDuration());
        }
        return streamPosition;
    }

    public final long zzo() {
        MediaInfo mediaInfoZzK = zzK();
        if (mediaInfoZzK != null) {
            return mediaInfoZzK.getStreamDuration();
        }
        return 0L;
    }

    public final long zzp(zzas zzasVar, MediaLoadRequestData mediaLoadRequestData) throws IllegalStateException, IllegalArgumentException {
        if (mediaLoadRequestData.getMediaInfo() == null && mediaLoadRequestData.getQueueData() == null) {
            throw new IllegalArgumentException("MediaInfo and MediaQueueData should not be both null");
        }
        JSONObject json = mediaLoadRequestData.toJson();
        if (json != null) {
            long jZzd = zzd();
            try {
                json.put(C2492y0.KEY_REQUEST_ID, jZzd);
                json.put("type", "LOAD");
            } catch (JSONException unused) {
            }
            zzg(json.toString(), jZzd, null);
            this.zzc.zzb(jZzd, zzasVar);
            return jZzd;
        }
        throw new IllegalArgumentException("Failed to jsonify the load request due to malformed request");
    }

    public final long zzs(@Nullable String str, @Nullable List list) throws IllegalStateException {
        long jZzd = zzd();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C2492y0.KEY_REQUEST_ID, jZzd);
            jSONObject.put("type", "PRECACHE");
            jSONObject.put("precacheData", str);
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), jZzd, null);
        return jZzd;
    }
}
