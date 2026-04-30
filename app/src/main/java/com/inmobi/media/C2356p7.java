package com.inmobi.media;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: renamed from: com.inmobi.media.p7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2356p7 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        if (responseProceed.isRedirect()) {
            Intrinsics.checkNotNull(responseProceed);
            Intrinsics.checkNotNullParameter(responseProceed, "<this>");
            String strHeader = responseProceed.isRedirect() ? responseProceed.header(RtspHeaders.LOCATION) : null;
            if (strHeader != null) {
                Intrinsics.checkNotNullParameter(strHeader, "<this>");
                try {
                    new URL(strHeader);
                } catch (MalformedURLException unused) {
                }
            }
            chain.call().cancel();
            throw new MalformedURLException(AbstractC2221h0.a("Invalid URL in Location header: ", strHeader));
        }
        Intrinsics.checkNotNull(responseProceed);
        return responseProceed;
    }
}
