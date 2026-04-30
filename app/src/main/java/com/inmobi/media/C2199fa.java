package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: renamed from: com.inmobi.media.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2199fa implements Ja {
    public final G5 a;

    public C2199fa(AdConfig.PingsV2Config pingsConfig) {
        Intrinsics.checkNotNullParameter(pingsConfig, "pingsConfig");
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequests(pingsConfig.getMaxBatchSize().getHigh());
        Unit unit = Unit.INSTANCE;
        C2235he timeoutConfig = new C2235he(pingsConfig.getConnectTimeout(), pingsConfig.getReadTimeout(), pingsConfig.getCallTimeout());
        Interceptor[] interceptors = new Interceptor[0];
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(timeoutConfig, "timeoutConfig");
        this.a = new G5(interceptors, dispatcher, timeoutConfig);
    }

    @Override // com.inmobi.media.Ja
    public final Object a(C2518za ping) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        HashMap map = new HashMap(ping.c);
        map.put("user-agent", Uc.k());
        L9 request = new L9(ping.a, map, ping.d);
        G5 g5 = this.a;
        g5.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        C2142c3 c2142c3 = g5.a;
        c2142c3.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        OkHttpClient okHttpClient = c2142c3.a;
        Request.Builder builderUrl = new Request.Builder().url(request.a);
        for (Map.Entry entry : map.entrySet()) {
            builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        builderUrl.get();
        Pair pair = new Pair(builderUrl.build(), null);
        Request request2 = (Request) pair.component1();
        C2353p4 c2353p4 = (C2353p4) pair.component2();
        return c2353p4 != null ? c2353p4 : c2142c3.a(okHttpClient, request2, request.a);
    }
}
