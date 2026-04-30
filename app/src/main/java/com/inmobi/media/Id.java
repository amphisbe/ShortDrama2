package com.inmobi.media;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Id extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        ConcurrentHashMap concurrentHashMap = Jd.a;
        Intrinsics.checkNotNullExpressionValue("Jd", "access$getTAG$p(...)");
        super.onAvailable(network);
        Intrinsics.checkNotNullExpressionValue("Jd", "access$getTAG$p(...)");
        Uc.f().b(new C2158d2(10, 4, "available"));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        ConcurrentHashMap concurrentHashMap = Jd.a;
        Intrinsics.checkNotNullExpressionValue("Jd", "access$getTAG$p(...)");
        super.onLost(network);
        Uc.f().b(new C2158d2(10, 4, "lost"));
    }
}
