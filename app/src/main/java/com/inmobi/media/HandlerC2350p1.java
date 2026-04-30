package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class HandlerC2350p1 extends Handler {
    public final WeakReference a;
    public final C2334o1 b;

    public final void a() {
        try {
            sendEmptyMessage(1);
        } catch (Exception unused) {
            C2413t1 c2413t1 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2350p1(Looper looper, C2413t1 assetStore) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(assetStore, "assetStore");
        this.a = new WeakReference(assetStore);
        this.b = new C2334o1(this);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
        } catch (Exception e) {
            C2413t1 c2413t1 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
        if (C2413t1.m.get()) {
            C2413t1 c2413t12 = (C2413t1) this.a.get();
            int i = msg.what;
            if (i == 1) {
                if (c2413t12 != null) {
                    AdConfig.AssetCacheConfig assetCache = C2413t1.c;
                    if (assetCache == null) {
                        LinkedHashMap linkedHashMap = O2.a;
                        Config configA = M2.a("ads", Uc.b(), null);
                        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
                        assetCache = ((AdConfig) configA).getAssetCache();
                    }
                    ArrayList arrayListB = Nc.a().b();
                    if (arrayListB.isEmpty()) {
                        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                        C2413t1.d();
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                    C2252j c2252j = (C2252j) arrayListB.get(0);
                    Iterator it = arrayListB.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C2252j c2252j2 = (C2252j) it.next();
                        if (!C2413t1.k.containsKey(c2252j.b)) {
                            c2252j = c2252j2;
                            break;
                        }
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1;
                    long jCurrentTimeMillis = System.currentTimeMillis() - c2252j.e;
                    try {
                        if (jCurrentTimeMillis < assetCache.getRetryInterval() * 1000) {
                            sendMessageDelayed(messageObtain, ((long) (assetCache.getRetryInterval() * 1000)) - jCurrentTimeMillis);
                            return;
                        }
                        if (C2413t1.k.containsKey(c2252j.b)) {
                            sendMessageDelayed(messageObtain, assetCache.getRetryInterval() * 1000);
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.what = 2;
                        messageObtain2.obj = c2252j.b;
                        sendMessage(messageObtain2);
                        return;
                    } catch (Exception unused) {
                        C2413t1 c2413t13 = C2413t1.a;
                        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                        return;
                    }
                }
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    a();
                    return;
                }
                if (i != 4) {
                    return;
                }
                if (c2413t12 != null) {
                    Object obj = msg.obj;
                    C2252j asset = obj instanceof C2252j ? (C2252j) obj : null;
                    if (asset != null) {
                        C2302m1 c2302m1A = Nc.a();
                        c2302m1A.getClass();
                        Intrinsics.checkNotNullParameter(asset, "asset");
                        c2302m1A.a("id = ?", new String[]{String.valueOf(asset.a)});
                    }
                }
                a();
                return;
            }
            if (c2413t12 != null) {
                Object obj2 = msg.obj;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null) {
                    return;
                }
                C2252j c2252jB = Nc.a().b(str);
                if (c2252jB == null) {
                    a();
                    return;
                }
                if (c2252jB.a()) {
                    Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                    try {
                        sendEmptyMessage(3);
                    } catch (Exception unused2) {
                        C2413t1 c2413t14 = C2413t1.a;
                        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                    }
                    c2413t12.a(c2252jB, (byte) -1);
                    return;
                }
                AdConfig.AssetCacheConfig assetCacheConfig = C2413t1.c;
                if (assetCacheConfig != null) {
                    assetCacheConfig.getMaxRetries();
                }
                if (c2252jB.d <= 0) {
                    c2252jB.l = (byte) 6;
                    c2413t12.a(c2252jB, (byte) 6);
                    try {
                        Message messageObtain3 = Message.obtain();
                        messageObtain3.what = 4;
                        messageObtain3.obj = c2252jB;
                        sendMessage(messageObtain3);
                        return;
                    } catch (Exception unused3) {
                        C2413t1 c2413t15 = C2413t1.a;
                        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                        return;
                    }
                }
                if (T9.a(false) != null) {
                    c2413t12.a(c2252jB, c2252jB.l);
                    C2413t1.d();
                    return;
                } else if (C2413t1.a(c2252jB, this.b)) {
                    Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                    Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                    return;
                } else {
                    Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                    a();
                    return;
                }
            }
            return;
            C2413t1 c2413t16 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            S5 s52 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
