package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzdp extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdq zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzqt zzc;
    final /* synthetic */ zzdc zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdp(zzdq zzdqVar, String str, zzqt zzqtVar, zzdc zzdcVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdqVar;
        this.zzb = str;
        this.zzc = zzqtVar;
        this.zzd = zzdcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation create(@Nullable Object obj, @NotNull Continuation continuation) {
        return new zzdp(this.zza, this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws zzbj {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzdf zzdfVarZzf = this.zzd.zzf(22);
        zzqt zzqtVar = this.zzc;
        String str = this.zzb;
        try {
            if (!zzdt.zzb(str)) {
                throw new zzbj(zzbh.zzc, zzbg.zzQ, null);
            }
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty("Accept", "application/x-protobuffer");
                String strEncode = URLEncoder.encode(zzqtVar.zzL(), "UTF-8");
                String strEncode2 = URLEncoder.encode(zzqtVar.zzk(), "UTF-8");
                int iZzS = zzqtVar.zzS();
                byte[] bytes = ("k=" + strEncode + "&pk=" + strEncode2 + "&mst=" + URLEncoder.encode(iZzS != 2 ? iZzS != 3 ? iZzS != 4 ? iZzS != 5 ? "UNRECOGNIZED" : "IOS" : "ANDROID_OFFPLAY" : "ANDROID_ONPLAY" : "UNSPECIFIED", "UTF-8") + "&msv=" + URLEncoder.encode(zzqtVar.zzJ(), "UTF-8") + "&msi=" + URLEncoder.encode(zzqtVar.zzK(), "UTF-8") + "&mov=" + zzqtVar.zzj() + "&mkc=" + zzqtVar.zzi()).getBytes(Charset.forName("UTF-8"));
                try {
                    try {
                        zzdr.zza(httpURLConnection);
                        try {
                            zzdr.zzd(httpURLConnection).write(bytes);
                            if (httpURLConnection.getResponseCode() == 200) {
                                try {
                                    zzpq zzpqVarZzi = zzpq.zzi(zzdr.zzc(httpURLConnection));
                                    httpURLConnection.disconnect();
                                    zzdfVarZzf.zza();
                                    return zzpqVarZzi;
                                } catch (Exception unused) {
                                    throw new zzbj(zzbh.zzb, zzbg.zzG, null);
                                }
                            }
                            try {
                                int responseCode = httpURLConnection.getResponseCode();
                                byte[] bytes2 = ByteStreamsKt.readBytes(httpURLConnection.getErrorStream());
                                if (responseCode != 400) {
                                    throw zzdr.zzb(responseCode);
                                }
                                zzrb zzrbVarZzg = zzrb.zzg(bytes2);
                                int i = zzbj.zza;
                                throw zzbi.zza(zzrbVarZzg.zzi());
                            } catch (Exception unused2) {
                                throw new zzbj(zzbh.zzc, zzbg.zzai, null);
                            }
                        } catch (IOException e) {
                            throw new zzbj(zzbh.zzc, zzbg.zzah, e.getMessage());
                        } catch (Exception e2) {
                            throw new zzbj(zzbh.zzc, zzbg.zzam, e2.getMessage());
                        }
                    } catch (Exception e3) {
                        if (e3 instanceof zzbj) {
                            throw ((zzbj) e3);
                        }
                        throw new zzbj(zzbh.zzc, zzbg.zzF, e3.getMessage());
                    }
                } catch (Throwable th) {
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (Exception e4) {
                throw new zzbj(zzbh.zzc, zzbg.zzaj, e4.getMessage());
            }
        } catch (zzbj e5) {
            zzdfVarZzf.zzb(e5);
            throw e5;
        } catch (Exception e6) {
            zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zza, e6.getMessage());
            zzdfVarZzf.zzb(zzbjVar);
            throw zzbjVar;
        }
    }
}
