package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.sdk.InMobiSdk;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class G4 {
    public static final G4 a = new G4();
    public static JSONObject b;
    public static JSONObject c;
    public static JSONObject d;
    public static RootConfig e;

    /* JADX WARN: Removed duplicated region for block: B:71:0x00df A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.WorkerThread
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final org.json.JSONObject c() {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.G4.c():org.json.JSONObject");
    }

    @JvmStatic
    public static /* synthetic */ void d() {
    }

    @JvmStatic
    public static /* synthetic */ void f() {
    }

    @JvmStatic
    public static final void i() {
        b = null;
        c = null;
        d = null;
        e = null;
    }

    public final void a(@Nullable JSONObject jSONObject) {
        d = jSONObject;
    }

    @Nullable
    public final JSONObject b() {
        return d;
    }

    public static /* synthetic */ boolean a(G4 g4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return g4.a(z);
    }

    public static final void b(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            b = jSONObject;
        }
    }

    @JvmStatic
    @VisibleForTesting
    public static final void h() {
        HashMap map = D3.a;
        Config configA = D3.a(Uc.b(), "root");
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
        e = (RootConfig) configA;
    }

    @Nullable
    public final JSONObject g() {
        return b;
    }

    public final void j() {
        LinkedHashMap linkedHashMap = O2.a;
        e = (RootConfig) AbstractC2354p5.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null);
    }

    @VisibleForTesting
    @WorkerThread
    public static final byte e() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return (byte) -1;
        }
        if (!jSONObjectC.has("gdpr_consent")) {
            if (!jSONObjectC.has(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE)) {
                return (byte) -1;
            }
            try {
                return jSONObjectC.getBoolean(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE) ? (byte) 1 : (byte) 0;
            } catch (JSONException unused) {
                return (byte) -1;
            }
        }
        return (byte) 1;
    }

    public final boolean a(boolean z) {
        if (e == null) {
            j();
        }
        byte bE = e();
        RootConfig rootConfig = e;
        return bE == 1 || Intrinsics.areEqual(rootConfig != null ? Boolean.valueOf(rootConfig.shouldTransmitRequest()) : null, Boolean.TRUE) || z;
    }

    public final boolean a() {
        return a(this, false, 1, null);
    }

    @JvmStatic
    public static final void c(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            c = jSONObject;
        }
    }
}
