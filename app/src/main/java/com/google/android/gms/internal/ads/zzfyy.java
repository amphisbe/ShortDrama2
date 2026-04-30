package com.google.android.gms.internal.ads;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzfyy implements zzfys {
    private final ExecutorService zza;
    private final String zzb;
    private final long zzc;

    public zzfyy(ExecutorService executorService, String str, long j) {
        this.zza = executorService;
        this.zzb = str;
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzfys
    public final com.google.common.util.concurrent.lL zza(String str) {
        return zze(str, false, new byte[0], null);
    }

    @Override // com.google.android.gms.internal.ads.zzfys
    public final com.google.common.util.concurrent.lL zzb(String str, byte[] bArr, String str2) {
        return zze(str, true, bArr, "application/x-protobuf");
    }

    private final com.google.common.util.concurrent.lL zze(final String str, final boolean z, final byte[] bArr, final String str2) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: com.google.android.gms.internal.ads.zzfyv
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final /* synthetic */ Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return this.zza.zzc(str, z, str2, bArr, completer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzd(String str, CallbackToFutureAdapter.Completer completer, boolean z, String str2, byte[] bArr) {
        Throwable th;
        SocketTimeoutException e;
        final HttpURLConnection httpURLConnection;
        int iHttpUrlConnectionGetResponseCode;
        InputStream inputStreamUrlConnectionGetInputStream;
        byte[] byteArray;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
            } catch (SocketTimeoutException e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                Objects.requireNonNull(httpURLConnection);
                completer.addCancellationListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfyw
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    }
                }, this.zza);
                httpURLConnection.setRequestProperty("User-Agent", this.zzb);
                int i = (int) this.zzc;
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
                if (z) {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    if (str2 != null) {
                        httpURLConnection.setRequestProperty("Content-Type", str2);
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(AdMobNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
                    try {
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.close();
                    } finally {
                    }
                }
                iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                inputStreamUrlConnectionGetInputStream = iHttpUrlConnectionGetResponseCode < 400 ? AdMobNetworkBridge.urlConnectionGetInputStream(httpURLConnection) : httpURLConnection.getErrorStream();
            } catch (SocketTimeoutException e3) {
                e = e3;
                httpURLConnection2 = httpURLConnection;
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 9);
                sb.append("Timeout: ");
                sb.append(message);
                completer.setException(new TimeoutException(sb.toString()));
                httpURLConnection = httpURLConnection2;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection2 = httpURLConnection;
                completer.setException(th);
                httpURLConnection = httpURLConnection2;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    if (inputStreamUrlConnectionGetInputStream == null) {
                        byteArray = new byte[0];
                        byteArrayOutputStream.close();
                    } else {
                        byte[] bArr2 = new byte[4096];
                        while (true) {
                            int i2 = inputStreamUrlConnectionGetInputStream.read(bArr2);
                            if (i2 == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr2, 0, i2);
                            }
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        inputStreamUrlConnectionGetInputStream.close();
                    }
                    completer.set(new zzfyx(iHttpUrlConnectionGetResponseCode, byteArray));
                    if (httpURLConnection != null) {
                        AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    }
                } finally {
                }
            } finally {
            }
        } finally {
            if (httpURLConnection2 != null) {
                AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
            }
        }
    }

    public final /* synthetic */ Object zzc(final String str, final boolean z, final String str2, final byte[] bArr, final CallbackToFutureAdapter.Completer completer) {
        this.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfyu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzd(str, completer, z, str2, bArr);
            }
        });
        return "";
    }
}
