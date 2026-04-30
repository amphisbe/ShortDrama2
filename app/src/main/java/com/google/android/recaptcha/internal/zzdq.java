package com.google.android.recaptcha.internal;

import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.recaptcha.RecaptchaException;
import com.smartdigimkt.o0.b;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import kotlin.coroutines.Continuation;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdq {

    @Nullable
    private final zzav zza;

    public zzdq(@Nullable zzav zzavVar, @NotNull zzdo zzdoVar) {
        this.zza = zzavVar;
    }

    @Nullable
    public final Object zza(@NotNull String str, @NotNull zzqt zzqtVar, @NotNull zzdc zzdcVar, @NotNull Continuation continuation) throws RecaptchaException {
        return CoroutineScopeKt.coroutineScope(new zzdp(this, str, zzqtVar, zzdcVar, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    @NotNull
    public final String zzb(@NotNull zzpq zzpqVar, @NotNull zzdc zzdcVar) throws Exception {
        String text;
        zzdf zzdfVar;
        try {
            String strZzJ = zzpqVar.zzJ();
            String strZzK = zzpqVar.zzK();
            boolean zZzd = this.zza.zzd(strZzK);
            ?? r4 = zZzd;
            if (zZzd) {
                zzdf zzdfVarZzf = zzdcVar.zzf(25);
                try {
                    text = this.zza.zza(strZzK);
                    if (text != null) {
                        zzdfVarZzf.zza();
                        zzdfVar = zzdfVarZzf;
                    }
                } catch (Exception unused) {
                    zzdfVarZzf.zzb(new zzbj(zzbh.zzk, zzbg.zzR, null));
                }
                zzdfVarZzf.zzb(new zzbj(zzbh.zzk, zzbg.zzS, null));
                r4 = zzdfVarZzf;
                text = null;
                zzdfVar = r4;
            } else {
                text = null;
                zzdfVar = r4;
            }
            if (text == null) {
                try {
                    this.zza.zzb();
                    zzdf zzdfVarZzf2 = zzdcVar.zzf(23);
                    try {
                        try {
                            URLConnection uRLConnectionOpenConnection = new URL(strZzJ).openConnection();
                            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                            httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.setRequestProperty("Accept", "application/x-protobuffer");
                            httpURLConnection.setRequestProperty("Accept-Encoding", b.d);
                            httpURLConnection.connect();
                            if (httpURLConnection.getResponseCode() != 200) {
                                throw new zzbj(zzbh.zzc, new zzbg(httpURLConnection.getResponseCode()), null);
                            }
                            try {
                                text = TextStreamsKt.readText(Intrinsics.areEqual(b.d, httpURLConnection.getContentEncoding()) ? new InputStreamReader(new GZIPInputStream(httpURLConnection.getInputStream())) : new InputStreamReader(httpURLConnection.getInputStream()));
                                zzdfVarZzf2.zza();
                                zzdf zzdfVarZzf3 = zzdcVar.zzf(24);
                                try {
                                    this.zza.zzc(strZzK, text);
                                    zzdfVarZzf3.zza();
                                } catch (Exception unused2) {
                                    zzdfVarZzf3.zzb(new zzbj(zzbh.zzk, zzbg.zzT, null));
                                }
                            } catch (Exception unused3) {
                                throw new zzbj(zzbh.zzc, zzbg.zzP, null);
                            }
                        } catch (Exception unused4) {
                            throw new zzbj(zzbh.zzc, zzbg.zzO, null);
                        }
                    } catch (Exception unused5) {
                        throw new zzbj(zzbh.zzb, zzbg.zzN, null);
                    }
                } catch (zzbj e) {
                    zzdfVar.zzb(e);
                    throw e;
                }
            }
            return StringsKt.replace$default(zzpqVar.zzk(), "JAVASCRIPT_TAG", text, false, 4, (Object) null);
        } catch (Exception e2) {
            if (e2 instanceof zzbj) {
                throw e2;
            }
            throw new zzbj(zzbh.zzb, zzbg.zzL, null);
        }
    }
}
