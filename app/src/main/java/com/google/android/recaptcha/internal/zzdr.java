package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdr {
    @NotNull
    public static final zzbj zzb(int i) {
        return i != 403 ? i != 404 ? i != 503 ? new zzbj(zzbh.zzb, zzbg.zzK, null) : new zzbj(zzbh.zzi, zzbg.zzJ, null) : new zzbj(zzbh.zzc, zzbg.zzi, null) : new zzbj(zzbh.zzi, zzbg.zzJ, null);
    }

    public static final void zza(@NotNull HttpURLConnection httpURLConnection) throws zzbj {
        try {
            httpURLConnection.connect();
        } catch (SocketTimeoutException e) {
            throw new zzbj(zzbh.zzc, zzbg.zzad, e.getMessage());
        } catch (IOException e2) {
            throw new zzbj(zzbh.zzc, zzbg.zzae, e2.getMessage());
        } catch (Exception e3) {
            throw new zzbj(zzbh.zzc, zzbg.zzak, e3.getMessage());
        }
    }

    @NotNull
    public static final InputStream zzc(@NotNull HttpURLConnection httpURLConnection) throws zzbj {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException e) {
            throw new zzbj(zzbh.zzc, zzbg.zzaf, e.getMessage());
        } catch (Exception e2) {
            throw new zzbj(zzbh.zzc, zzbg.zzal, e2.getMessage());
        }
    }

    @NotNull
    public static final OutputStream zzd(@NotNull HttpURLConnection httpURLConnection) throws zzbj {
        try {
            return httpURLConnection.getOutputStream();
        } catch (IOException e) {
            throw new zzbj(zzbh.zzc, zzbg.zzaf, e.getMessage());
        } catch (Exception e2) {
            throw new zzbj(zzbh.zzc, zzbg.zzal, e2.getMessage());
        }
    }
}
