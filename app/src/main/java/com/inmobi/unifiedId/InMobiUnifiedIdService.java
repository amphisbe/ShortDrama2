package com.inmobi.unifiedId;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.AbstractC2116ab;
import com.inmobi.media.AbstractC2354p5;
import com.inmobi.media.AbstractC2490xe;
import com.inmobi.media.AbstractC2522ze;
import com.inmobi.media.B6;
import com.inmobi.media.C2426te;
import com.inmobi.media.C6;
import com.inmobi.media.L4;
import com.inmobi.media.O2;
import com.inmobi.media.Pd;
import com.inmobi.media.Q5;
import com.inmobi.media.Td;
import com.inmobi.media.Uc;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/inmobi/unifiedId/InMobiUnifiedIdService;", "", "Lcom/inmobi/unifiedId/InMobiUserDataModel;", "inMobiUserDataModel", "", "push", "(Lcom/inmobi/unifiedId/InMobiUserDataModel;)V", "Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;", "inMobiUnifiedIdInterface", "fetchUnifiedIds", "(Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;)V", "fetchUnifiedIdsInternal$media_release", "fetchUnifiedIdsInternal", "reset", "()V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPushCalled", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isPushCalled$annotations", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InMobiUnifiedIdService {

    @NotNull
    public static final InMobiUnifiedIdService INSTANCE = new InMobiUnifiedIdService();
    public static final AtomicBoolean a = new AtomicBoolean();

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.inmobi.unifiedId.InMobiUnifiedIdInterface r14) {
        /*
            java.lang.String r0 = "InMobiUnifiedIdService"
            java.lang.String r1 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            org.json.JSONObject r0 = com.inmobi.media.Q5.b()
            r1 = 0
            r2 = 1
            r3 = 0
            java.lang.String r4 = "ufids"
            if (r0 != 0) goto L14
            goto L75
        L14:
            boolean r5 = r0.has(r4)     // Catch: org.json.JSONException -> L75
            if (r5 == 0) goto L1f
            org.json.JSONArray r5 = r0.getJSONArray(r4)     // Catch: org.json.JSONException -> L75
            goto L20
        L1f:
            r5 = r3
        L20:
            if (r5 == 0) goto L75
            int r5 = r5.length()
            if (r5 != 0) goto L29
            goto L75
        L29:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            boolean r5 = r0.has(r4)     // Catch: org.json.JSONException -> L58
            if (r5 == 0) goto L56
            org.json.JSONArray r5 = r0.getJSONArray(r4)     // Catch: org.json.JSONException -> L58
            int r6 = r5.length()     // Catch: org.json.JSONException -> L58
            r7 = r1
            r8 = r2
        L3c:
            if (r7 >= r6) goto L5c
            org.json.JSONObject r9 = r5.getJSONObject(r7)     // Catch: org.json.JSONException -> L59
            long r10 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> L59
            java.lang.String r12 = "expiry"
            long r12 = r9.getLong(r12)     // Catch: org.json.JSONException -> L59
            int r9 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r9 > 0) goto L52
            r9 = r2
            goto L53
        L52:
            r9 = r1
        L53:
            r8 = r8 & r9
            int r7 = r7 + r2
            goto L3c
        L56:
            r8 = r2
            goto L5c
        L58:
            r8 = r2
        L59:
            java.util.Objects.toString(r0)
        L5c:
            if (r8 != 0) goto L75
            org.json.JSONObject r0 = com.inmobi.media.AbstractC2490xe.a
            if (r14 == 0) goto L67
            java.util.LinkedHashSet r0 = com.inmobi.media.AbstractC2490xe.b
            r0.add(r14)
        L67:
            boolean r0 = com.inmobi.media.AbstractC2490xe.b()
            if (r0 == 0) goto L71
            java.util.Objects.toString(r14)
            goto Lba
        L71:
            com.inmobi.media.AbstractC2490xe.d()
            goto Lba
        L75:
            if (r14 == 0) goto Lba
            if (r0 != 0) goto L7a
            goto L8e
        L7a:
            boolean r5 = r0.has(r4)     // Catch: org.json.JSONException -> L8e
            if (r5 == 0) goto L85
            org.json.JSONArray r4 = r0.getJSONArray(r4)     // Catch: org.json.JSONException -> L8e
            goto L86
        L85:
            r4 = r3
        L86:
            if (r4 == 0) goto L8e
            int r4 = r4.length()
            if (r4 != 0) goto L8f
        L8e:
            r1 = r2
        L8f:
            if (r1 == 0) goto Lb7
            java.util.concurrent.atomic.AtomicBoolean r0 = com.inmobi.unifiedId.InMobiUnifiedIdService.a
            boolean r0 = r0.get()
            if (r0 == 0) goto Lac
            java.util.LinkedHashSet r0 = com.inmobi.media.AbstractC2490xe.b
            r0.add(r14)
            boolean r0 = com.inmobi.media.AbstractC2490xe.b()
            if (r0 == 0) goto La8
            java.util.Objects.toString(r14)
            goto Lba
        La8:
            com.inmobi.media.AbstractC2490xe.d()
            goto Lba
        Lac:
            java.lang.Error r0 = new java.lang.Error
            java.lang.String r1 = "Push api needs to called prior to fetch"
            r0.<init>(r1)
            com.inmobi.media.AbstractC2522ze.a(r14, r3, r0)
            goto Lba
        Lb7:
            com.inmobi.media.AbstractC2522ze.a(r14, r0, r3)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.unifiedId.InMobiUnifiedIdService.a(com.inmobi.unifiedId.InMobiUnifiedIdInterface):void");
    }

    @VisibleForTesting(otherwise = 5)
    public static /* synthetic */ void isPushCalled$annotations() {
    }

    @JvmStatic
    public static final void fetchUnifiedIds(@Nullable final InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        if (Uc.q()) {
            Uc.a(new Runnable() { // from class: LIii.I1I
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiUnifiedIdService.b(inMobiUnifiedIdInterface);
                }
            });
        } else {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    @JvmStatic
    @WorkerThread
    public static final void fetchUnifiedIdsInternal$media_release(@Nullable InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        HashMap map = new HashMap();
        Pd pd = Pd.a;
        Pd.b("FetchApiInvoked", map, Td.a);
        LinkedHashMap linkedHashMap = O2.a;
        boolean enabled = ((SignalsConfig) AbstractC2354p5.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig().getEnabled();
        if (!enabled) {
            reset();
        }
        if (!enabled) {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            AbstractC2522ze.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.UNIFIED_SERVICE_IS_NOT_ENABLED));
            return;
        }
        Boolean boolC = C2426te.a.c();
        boolean zBooleanValue2 = boolC != null ? boolC.booleanValue() : true;
        if (zBooleanValue2) {
            reset();
        }
        if (zBooleanValue2) {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            AbstractC2522ze.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_OPTED_OUT));
            return;
        }
        Boolean bool = AbstractC2116ab.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context contextD = Uc.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = C6.b;
                C6 c6A = B6.a(contextD, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                AbstractC2116ab.b = Boolean.valueOf(c6A.a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC2116ab.b;
            zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (zBooleanValue) {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            AbstractC2522ze.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_AGE_RESTRICTION));
            return;
        }
        synchronized (AbstractC2490xe.class) {
            try {
                if (AbstractC2490xe.b()) {
                    if (inMobiUnifiedIdInterface != null) {
                        AbstractC2490xe.b.add(inMobiUnifiedIdInterface);
                    }
                    if (AbstractC2490xe.b()) {
                        Objects.toString(inMobiUnifiedIdInterface);
                    } else {
                        AbstractC2490xe.d();
                    }
                } else {
                    a(inMobiUnifiedIdInterface);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JvmStatic
    public static final void push(@Nullable final InMobiUserDataModel inMobiUserDataModel) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        Objects.toString(inMobiUserDataModel);
        if (Uc.q()) {
            Uc.a(new Runnable() { // from class: LIii.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiUnifiedIdService.a(inMobiUserDataModel);
                }
            });
        } else {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    @JvmStatic
    public static final void reset() {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        if (Uc.q()) {
            Uc.a(new Runnable() { // from class: LIii.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiUnifiedIdService.a();
                }
            });
        } else {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    @NotNull
    public final AtomicBoolean isPushCalled() {
        return a;
    }

    public static final void b(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        fetchUnifiedIdsInternal$media_release(inMobiUnifiedIdInterface);
    }

    public static final void a(InMobiUserDataModel inMobiUserDataModel) {
        boolean zBooleanValue;
        InMobiUserDataModel inMobiUserDataModel2;
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        Objects.toString(inMobiUserDataModel);
        LinkedHashMap linkedHashMap = O2.a;
        boolean enabled = ((SignalsConfig) AbstractC2354p5.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig().getEnabled();
        if (!enabled) {
            reset();
        }
        if (!enabled) {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            return;
        }
        Boolean boolC = C2426te.a.c();
        boolean zBooleanValue2 = boolC != null ? boolC.booleanValue() : true;
        if (zBooleanValue2) {
            reset();
        }
        if (zBooleanValue2) {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            return;
        }
        Boolean bool = AbstractC2116ab.b;
        boolean zAreEqual = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context contextD = Uc.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = C6.b;
                C6 c6A = B6.a(contextD, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                AbstractC2116ab.b = Boolean.valueOf(c6A.a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC2116ab.b;
            zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (zBooleanValue) {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            return;
        }
        InMobiUserDataModel inMobiUserDataModel3 = L4.a;
        if (inMobiUserDataModel == null && L4.a == null) {
            zAreEqual = true;
        } else if (inMobiUserDataModel != null && (inMobiUserDataModel2 = L4.a) != null) {
            zAreEqual = Intrinsics.areEqual(inMobiUserDataModel, inMobiUserDataModel2);
        }
        if (zAreEqual && a.get()) {
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
            return;
        }
        synchronized (L4.class) {
            Objects.toString(L4.a);
            Objects.toString(inMobiUserDataModel);
            L4.a = inMobiUserDataModel;
        }
        a.set(true);
        AbstractC2490xe.c();
    }

    public static final void a() {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        a.set(false);
        synchronized (L4.class) {
            Objects.toString(L4.a);
            L4.a = null;
        }
        AbstractC2490xe.e();
        Q5.b(null);
        Q5.a(null);
        Q5.d = false;
        Q5.c = false;
    }
}
