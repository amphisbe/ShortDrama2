package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.Fa;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class Fa {
    public final Pa a;
    public final Ba b;
    public final Ka c;
    public volatile Ca d;
    public final ConcurrentHashMap e;
    public AdConfig.PingsV2Config f;

    public final void a(final C2518za ping, ExecutorService executorService, final Function1 onPingResponse) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        Intrinsics.checkNotNullParameter(onPingResponse, "onPingResponse");
        if (this.d == Ca.a || this.e.containsKey(ping.b)) {
            return;
        }
        this.e.put(ping.b, ping.a);
        if (executorService != null) {
            executorService.execute(new Runnable() { // from class: i丨l.IlILI
                @Override // java.lang.Runnable
                public final void run() {
                    Fa.a(onPingResponse, this, ping);
                }
            });
        }
    }

    public Fa(Pa dao, Ba ba, Ka networkHandler) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(networkHandler, "networkHandler");
        this.a = dao;
        this.b = ba;
        this.c = networkHandler;
        this.d = Ca.a;
        this.e = new ConcurrentHashMap();
        Ea ea = new Ea(this);
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("ads", Uc.b(), ea);
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        this.f = ((AdConfig) configA).getPingV2();
    }

    public static final void a(Function1 onPingResponse, Fa this$0, C2518za ping) {
        Intrinsics.checkNotNullParameter(onPingResponse, "$onPingResponse");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ping, "$ping");
        onPingResponse.invoke(this$0.c.a(ping));
        this$0.e.remove(ping.b);
    }

    public final boolean a(Ca ca) {
        int iOrdinal = ca.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    if (this.d.compareTo(Ca.c) >= 0) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (this.d != Ca.c) {
                return false;
            }
        } else if (this.d == Ca.a) {
            return false;
        }
        return true;
    }
}
