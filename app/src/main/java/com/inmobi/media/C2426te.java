package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.inmobi.media.C2426te;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2426te {
    public static final C2426te a = new C2426te();
    public static V0 b;

    @WorkerThread
    public final void a() {
        try {
            e();
            d();
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("te", "TAG");
        }
    }

    public static void e() {
        boolean z;
        boolean zBooleanValue;
        V0 v0;
        try {
            Context contextD = Uc.d();
            if (contextD != null) {
                V0 v02 = new V0();
                try {
                    Reflection.getOrCreateKotlinClass(AdvertisingIdClient.class).getSimpleName();
                    try {
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(contextD);
                        Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
                        v02.a(advertisingIdInfo.getId());
                        v02.a(advertisingIdInfo.isLimitAdTrackingEnabled());
                        b = v02;
                        Boolean bool = AbstractC2116ab.b;
                        if (bool == null) {
                            Context contextD2 = Uc.d();
                            z = false;
                            if (contextD2 != null) {
                                ConcurrentHashMap concurrentHashMap = C6.b;
                                C6 c6A = B6.a(contextD2, "user_info_store");
                                Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                                AbstractC2116ab.b = Boolean.valueOf(c6A.a.getBoolean("user_age_restricted", false));
                            }
                            Boolean bool2 = AbstractC2116ab.b;
                            if (bool2 != null) {
                                zBooleanValue = bool2.booleanValue();
                            }
                            if (z && (v0 = b) != null) {
                                v0.a((String) null);
                            }
                            return;
                        }
                        zBooleanValue = bool.booleanValue();
                        z = zBooleanValue;
                        if (z) {
                            v0.a((String) null);
                        }
                    } catch (Exception unused) {
                        Intrinsics.checkNotNullExpressionValue("te", "TAG");
                    }
                } catch (NoClassDefFoundError unused2) {
                }
            }
        } catch (Exception unused3) {
            Intrinsics.checkNotNullExpressionValue("te", "TAG");
        }
    }

    @Nullable
    public final V0 b() {
        return b;
    }

    @Nullable
    public final Boolean c() {
        V0 v0 = b;
        if (v0 != null) {
            return v0.c();
        }
        return null;
    }

    public final void d() {
        String strA;
        try {
            V0 v0 = b;
            if (v0 == null || (strA = v0.a()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("te", "TAG");
            AbstractC2228h7.a((byte) 2, "te", "Publisher device Id is ".concat(strA));
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("te", "TAG");
        }
    }

    public static final void f() {
        e();
    }

    public final void a(boolean z) {
        V0 v0 = b;
        if (v0 == null) {
            return;
        }
        if (z) {
            v0.a((String) null);
        } else if (v0.a() == null) {
            Uc.a(new Runnable() { // from class: i丨l.丨iLL
                @Override // java.lang.Runnable
                public final void run() {
                    C2426te.f();
                }
            });
        }
    }
}
