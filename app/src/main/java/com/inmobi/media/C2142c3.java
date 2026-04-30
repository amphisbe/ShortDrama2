package com.inmobi.media;

import com.inmobi.media.C2142c3;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.ByteString;

/* JADX INFO: renamed from: com.inmobi.media.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2142c3 {
    public final OkHttpClient a;
    public final long b;

    public C2142c3(Interceptor[] interceptorArr, Dispatcher dispatcher, C2235he timeoutConfig) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(timeoutConfig, "timeoutConfig");
        this.b = timeoutConfig.c;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (interceptorArr != null) {
            for (Interceptor interceptor : interceptorArr) {
                builder.addInterceptor(interceptor);
            }
        }
        builder.addInterceptor(new C2520zc());
        builder.addNetworkInterceptor(new C2356p7());
        builder.protocols(CollectionsKt.mutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1));
        builder.retryOnConnectionFailure(false);
        builder.dispatcher(dispatcher);
        long j = timeoutConfig.a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(j, timeUnit);
        builder.readTimeout(timeoutConfig.b, timeUnit);
        builder.callTimeout(timeoutConfig.c, timeUnit);
        OkHttpClient okHttpClientBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "build(...)");
        this.a = okHttpClientBuild;
    }

    public final O9 a(final OkHttpClient okHttpClient, final Request request, String str) throws Throwable {
        ByteString byteStringOf;
        O9 c2353p4;
        MediaType mediaType;
        Response response = null;
        mediaType = null;
        String mediaType2 = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        Response response2 = null;
        Response response3 = null;
        Response response4 = null;
        Response response5 = null;
        try {
            try {
                ExecutorService executorService = okHttpClient.dispatcher().executorService();
                Intrinsics.checkNotNullExpressionValue(executorService, "executorService(...)");
                try {
                    Response response6 = (Response) He.a(executorService, this.b, TimeUnit.SECONDS, new Callable() { // from class: i丨l.丨l丨ILiL
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return C2142c3.a(okHttpClient, request);
                        }
                    });
                    try {
                        int iCode = response6.code();
                        ResponseBody responseBodyOkhttp3Response_body = InMobiNetworkBridge.okhttp3Response_body(response6);
                        if (responseBodyOkhttp3Response_body != null) {
                            byte[] bArrBytes = responseBodyOkhttp3Response_body.bytes();
                            byteStringOf = ByteString.of(Arrays.copyOf(bArrBytes, bArrBytes.length));
                            if (byteStringOf == null) {
                                byteStringOf = ByteString.EMPTY;
                            }
                        } else {
                            byteStringOf = ByteString.EMPTY;
                        }
                        Map<String, List<String>> multimap = response6.headers().toMultimap();
                        ResponseBody responseBodyOkhttp3Response_body2 = InMobiNetworkBridge.okhttp3Response_body(response6);
                        long j = responseBodyOkhttp3Response_body2 != null ? responseBodyOkhttp3Response_body2.get$contentLength() : 0L;
                        ResponseBody responseBodyOkhttp3Response_body3 = InMobiNetworkBridge.okhttp3Response_body(response6);
                        if (responseBodyOkhttp3Response_body3 != null && (mediaType = responseBodyOkhttp3Response_body3.get$contentType()) != null) {
                            mediaType2 = mediaType.getMediaType();
                        }
                        long jReceivedResponseAtMillis = response6.receivedResponseAtMillis() - response6.sentRequestAtMillis();
                        long j2 = 0;
                        if (jReceivedResponseAtMillis >= 0) {
                            j2 = jReceivedResponseAtMillis;
                        }
                        Intrinsics.checkNotNull(multimap);
                        K9 k9 = new K9(j2, multimap, (int) j, mediaType2);
                        if (He.a(response6)) {
                            Intrinsics.checkNotNull(byteStringOf);
                            c2353p4 = new Q9(str, iCode, byteStringOf, k9);
                        } else {
                            EnumC2305m4.b.getClass();
                            c2353p4 = new C2353p4(str, C2273k4.a(iCode));
                        }
                        response6.close();
                        return c2353p4;
                    } catch (MalformedURLException unused) {
                        response2 = response6;
                        C2353p4 c2353p42 = new C2353p4(str, EnumC2305m4.h);
                        if (response2 != null) {
                            response2.close();
                        }
                        return c2353p42;
                    } catch (SocketTimeoutException unused2) {
                        response3 = response6;
                        C2353p4 c2353p43 = new C2353p4(str, EnumC2305m4.i);
                        if (response3 != null) {
                            response3.close();
                        }
                        return c2353p43;
                    } catch (IOException unused3) {
                        response4 = response6;
                        C2353p4 c2353p44 = new C2353p4(str, EnumC2305m4.e);
                        if (response4 != null) {
                            response4.close();
                        }
                        return c2353p44;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception unused4) {
                        response5 = response6;
                        C2353p4 c2353p45 = new C2353p4(str, EnumC2305m4.d);
                        if (response5 != null) {
                            response5.close();
                        }
                        return c2353p45;
                    } catch (Throwable th) {
                        th = th;
                        response = response6;
                        if (response != null) {
                            response.close();
                        }
                        throw th;
                    }
                } catch (MalformedURLException unused5) {
                } catch (SocketTimeoutException unused6) {
                } catch (IOException unused7) {
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused8) {
                }
            } catch (MalformedURLException unused9) {
            } catch (SocketTimeoutException unused10) {
            } catch (IOException unused11) {
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception unused12) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final Response a(OkHttpClient client, Request okHttpRequest) {
        Intrinsics.checkNotNullParameter(client, "$client");
        Intrinsics.checkNotNullParameter(okHttpRequest, "$okHttpRequest");
        return InMobiNetworkBridge.okhttp3CallExecute(client.newCall(okHttpRequest));
    }
}
