package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.webkit.WebView;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.RuleController;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.GoogleApiClient;
import com.iab.omid.library.inmobi.Omid;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.De;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class De {
    public static boolean b;
    public static final De a = new De();
    public static final Ce c = new Ce();

    public static final /* synthetic */ void a(De de) {
        de.getClass();
        b();
    }

    public static final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullExpressionValue("De", "TAG");
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            WebView webView = new WebView(context);
            webView.setWebViewClient(new wf());
            webView.clearCache(true);
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    @UiThread
    public final boolean c() {
        try {
            Reflection.getOrCreateKotlinClass(CustomTabsClient.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(Omid.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(OkHttpClient.class).getSimpleName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public static final void d(Context context) {
        C6 c6A;
        String string;
        Context contextD;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "$context");
        Vc vc = Vc.a;
        if (vc.b(context) && F4.a(context).isEmpty()) {
            vc.a(context, false);
        }
        C2224h3 c2224h3 = C2224h3.a;
        Intrinsics.checkNotNull("h3");
        LinkedList linkedList = new LinkedList(T1.a((C2159d3) Nc.d.getValue(), null, null, null, null, null, null, 63));
        C2224h3.b = linkedList;
        Object objClone = linkedList.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        C2224h3.c = (LinkedList) objClone;
        ScheduledExecutorService scheduledExecutorService = C2189f0.a;
        Intrinsics.checkNotNullParameter("AdQualityComponent", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("starting", "message");
        if (C2189f0.d == null) {
            C2189f0.d = new C2156d0(C2189f0.e);
        }
        C2156d0 c2156d0 = C2189f0.d;
        if (c2156d0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("executor");
            c2156d0 = null;
        }
        if (c2156d0.b.get()) {
            Intrinsics.checkNotNullParameter("AdQualityComponent", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("already started", "message");
        } else {
            C2156d0 c2156d02 = C2189f0.d;
            if (c2156d02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executor");
                c2156d02 = null;
            }
            c2156d02.a();
        }
        Q5.b();
        Q5.a();
        V3 v3 = U3.a;
        LinkedHashMap linkedHashMap = O2.a;
        AdConfig adConfig = (AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        C2365q0 adReqDeprecateChecker = adConfig.getAdReqDeprecateChecker();
        U3.e = adReqDeprecateChecker != null ? adReqDeprecateChecker.a(true) : true;
        U3.e();
        if (adConfig.getRendering().getEnableImmersive()) {
            if (U3.i && (contextD = Uc.d()) != null) {
                ConcurrentHashMap concurrentHashMap = C6.b;
                C6 c6A2 = B6.a(contextD, "display_info_store");
                Intrinsics.checkNotNullParameter("safe_area", "key");
                String string2 = c6A2.a.getString("safe_area", null);
                if (string2 != null) {
                    try {
                        jSONObject = new JSONObject(string2);
                    } catch (JSONException unused) {
                        Intrinsics.checkNotNullExpressionValue("U3", "TAG");
                        jSONObject = null;
                    }
                    U3.f = jSONObject;
                    Intrinsics.checkNotNullExpressionValue("U3", "TAG");
                    Objects.toString(U3.f);
                } else {
                    jSONObject = null;
                    U3.f = jSONObject;
                    Intrinsics.checkNotNullExpressionValue("U3", "TAG");
                    Objects.toString(U3.f);
                }
            }
            if (U3.i) {
                if (U3.f() != null) {
                    Intrinsics.checkNotNullExpressionValue("U3", "TAG");
                } else {
                    Context contextD2 = Uc.d();
                    if (contextD2 != null) {
                        ConcurrentHashMap concurrentHashMap2 = C6.b;
                        C6 c6A3 = B6.a(contextD2, "display_info_store");
                        Intrinsics.checkNotNullParameter("nav_bar_type", "key");
                        int i = c6A3.a.getInt("nav_bar_type", -1);
                        Integer numValueOf = Integer.valueOf(i);
                        U3.g = numValueOf;
                        if (i == -1) {
                            numValueOf = null;
                        }
                        U3.g = numValueOf;
                        Intrinsics.checkNotNullExpressionValue("U3", "TAG");
                    }
                }
            }
        }
        String str = C2167db.a;
        try {
            Context contextD3 = Uc.d();
            if (contextD3 != null && C2167db.c.getPurchases().getInapp()) {
                Context contextD4 = Uc.d();
                if (contextD4 != null) {
                    ConcurrentHashMap concurrentHashMap3 = C6.b;
                    c6A = B6.a(contextD4, "purchase_store");
                } else {
                    c6A = null;
                }
                if (c6A != null) {
                    Intrinsics.checkNotNullParameter("purchase_pref", "key");
                    string = c6A.a.getString("purchase_pref", null);
                } else {
                    string = null;
                }
                if (string != null) {
                    C2167db.a = string;
                }
                if (C2167db.a(contextD3)) {
                    C2167db.d = 1;
                    C2439ub c2439ub = new C2439ub();
                    C2167db.b = c2439ub;
                    c2439ub.a(contextD3, new C2133bb());
                }
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
        b();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Reflection.getOrCreateKotlinClass(ActivityFilter.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(ActivityRule.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(RuleController.class).getSimpleName();
            RuleController.Companion.getInstance(context).addRule(new ActivityRule.Builder(SetsKt.setOf(new ActivityFilter(new ComponentName(context, (Class<?>) InMobiAdActivity.class), (String) null))).setAlwaysExpand(true).build());
        } catch (NoClassDefFoundError unused2) {
        }
        try {
            C2413t1.a.c();
            C2413t1.a();
        } catch (Exception unused3) {
            Intrinsics.checkNotNullExpressionValue("De", "TAG");
        }
        Vc.a.a(context, "10.8.7");
        b = true;
    }

    @WorkerThread
    public final void a(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Vc vc = Vc.a;
            if (vc.a(context) != null && Intrinsics.areEqual(vc.a(context), "10.8.7")) {
                return;
            }
            ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
            Runnable runnable = new Runnable() { // from class: i丨l.Il丨iLL1i
                @Override // java.lang.Runnable
                public final void run() {
                    De.b(context);
                }
            };
            executorC2340o7.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            executorC2340o7.a.post(runnable);
            vc.a(context, F4.b(context));
            Uc uc = Uc.a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            uc.a(applicationContext);
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    @UiThread
    public final void e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2270k1.a.a(context, c);
    }

    @WorkerThread
    public final void c(@NotNull final Context context) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (b) {
            return;
        }
        LinkedHashMap linkedHashMap = O2.a;
        M2.a();
        Pd.c();
        C2426te.a.a();
        AppSetIdInfo appSetIdInfo = AbstractC2206g1.a;
        Lazy lazy = I5.a;
        L3.a.v();
        int i2 = AbstractC2116ab.a;
        Context contextD = Uc.d();
        int i3 = Integer.MIN_VALUE;
        if (i2 != Integer.MIN_VALUE) {
            AbstractC2116ab.a = i2;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = C6.b;
                C6.a(B6.a(contextD, "user_info_store"), "user_age", i2, false, 4, (Object) null);
            }
        }
        String str = AbstractC2116ab.c;
        Context contextD2 = Uc.d();
        if (str != null) {
            AbstractC2116ab.c = str;
            if (contextD2 != null) {
                ConcurrentHashMap concurrentHashMap2 = C6.b;
                C6.a(B6.a(contextD2, "user_info_store"), "user_age_group", str, false, 4, (Object) null);
            }
        }
        String str2 = AbstractC2116ab.d;
        Context contextD3 = Uc.d();
        AbstractC2116ab.d = str2;
        if (contextD3 != null && str2 != null) {
            ConcurrentHashMap concurrentHashMap3 = C6.b;
            C6.a(B6.a(contextD3, "user_info_store"), "user_area_code", str2, false, 4, (Object) null);
        }
        String str3 = AbstractC2116ab.e;
        Context contextD4 = Uc.d();
        if (str3 != null) {
            AbstractC2116ab.e = str3;
            if (contextD4 != null) {
                ConcurrentHashMap concurrentHashMap4 = C6.b;
                C6.a(B6.a(contextD4, "user_info_store"), "user_post_code", str3, false, 4, (Object) null);
            }
        }
        String str4 = AbstractC2116ab.f;
        Context contextD5 = Uc.d();
        if (str4 != null) {
            AbstractC2116ab.f = str4;
            if (contextD5 != null) {
                ConcurrentHashMap concurrentHashMap5 = C6.b;
                C6.a(B6.a(contextD5, "user_info_store"), "user_city_code", str4, false, 4, (Object) null);
            }
        }
        String str5 = AbstractC2116ab.g;
        Context contextD6 = Uc.d();
        if (str5 != null) {
            AbstractC2116ab.g = str5;
            if (contextD6 != null) {
                ConcurrentHashMap concurrentHashMap6 = C6.b;
                C6.a(B6.a(contextD6, "user_info_store"), "user_state_code", str5, false, 4, (Object) null);
            }
        }
        String str6 = AbstractC2116ab.h;
        Context contextD7 = Uc.d();
        if (str6 != null) {
            AbstractC2116ab.h = str6;
            if (contextD7 != null) {
                ConcurrentHashMap concurrentHashMap7 = C6.b;
                C6.a(B6.a(contextD7, "user_info_store"), "user_country_code", str6, false, 4, (Object) null);
            }
        }
        int i4 = AbstractC2116ab.i;
        Context contextD8 = Uc.d();
        if (i4 != Integer.MIN_VALUE) {
            AbstractC2116ab.i = i4;
            if (contextD8 != null) {
                ConcurrentHashMap concurrentHashMap8 = C6.b;
                C6.a(B6.a(contextD8, "user_info_store"), "user_yob", i4, false, 4, (Object) null);
            }
        }
        String str7 = AbstractC2116ab.j;
        Context contextD9 = Uc.d();
        if (str7 != null) {
            AbstractC2116ab.j = str7;
            if (contextD9 != null) {
                ConcurrentHashMap concurrentHashMap9 = C6.b;
                C6.a(B6.a(contextD9, "user_info_store"), AuthenticationTokenClaims.JSON_KEY_USER_GENDER, str7, false, 4, (Object) null);
            }
        }
        String str8 = AbstractC2116ab.k;
        Context contextD10 = Uc.d();
        if (str8 != null) {
            AbstractC2116ab.k = str8;
            if (contextD10 != null) {
                ConcurrentHashMap concurrentHashMap10 = C6.b;
                C6.a(B6.a(contextD10, "user_info_store"), "user_education", str8, false, 4, (Object) null);
            }
        }
        String str9 = AbstractC2116ab.l;
        Context contextD11 = Uc.d();
        if (str9 != null) {
            AbstractC2116ab.l = str9;
            if (contextD11 != null) {
                ConcurrentHashMap concurrentHashMap11 = C6.b;
                C6.a(B6.a(contextD11, "user_info_store"), "user_language", str9, false, 4, (Object) null);
            }
        }
        String str10 = AbstractC2116ab.m;
        Context contextD12 = Uc.d();
        if (str10 != null) {
            AbstractC2116ab.m = str10;
            if (contextD12 != null) {
                ConcurrentHashMap concurrentHashMap12 = C6.b;
                C6.a(B6.a(contextD12, "user_info_store"), "user_interest", str10, false, 4, (Object) null);
            }
        }
        Location location = AbstractC2116ab.n;
        Context contextD13 = Uc.d();
        if (location != null) {
            AbstractC2116ab.n = location;
            if (contextD13 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(location.getLatitude());
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(location.getLongitude());
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append((int) location.getAccuracy());
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(location.getTime());
                String string10 = sb.toString();
                ConcurrentHashMap concurrentHashMap13 = C6.b;
                C6.a(B6.a(contextD13, "user_info_store"), AuthenticationTokenClaims.JSON_KEY_USER_LOCATION, string10, false, 4, (Object) null);
            }
        }
        if (AbstractC2116ab.a == Integer.MIN_VALUE) {
            Context contextD14 = Uc.d();
            if (contextD14 == null) {
                i = Integer.MIN_VALUE;
            } else {
                ConcurrentHashMap concurrentHashMap14 = C6.b;
                C6 c6A = B6.a(contextD14, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age", "key");
                i = c6A.a.getInt("user_age", Integer.MIN_VALUE);
            }
            AbstractC2116ab.a = i;
        }
        String string11 = null;
        if (AbstractC2116ab.c == null) {
            Context contextD15 = Uc.d();
            if (contextD15 == null) {
                string9 = null;
            } else {
                ConcurrentHashMap concurrentHashMap15 = C6.b;
                C6 c6A2 = B6.a(contextD15, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age_group", "key");
                string9 = c6A2.a.getString("user_age_group", null);
            }
            AbstractC2116ab.c = string9;
        }
        if (AbstractC2116ab.d == null) {
            Context contextD16 = Uc.d();
            if (contextD16 == null) {
                string8 = null;
            } else {
                ConcurrentHashMap concurrentHashMap16 = C6.b;
                C6 c6A3 = B6.a(contextD16, "user_info_store");
                Intrinsics.checkNotNullParameter("user_area_code", "key");
                string8 = c6A3.a.getString("user_area_code", null);
            }
            AbstractC2116ab.d = string8;
        }
        if (AbstractC2116ab.e == null) {
            Context contextD17 = Uc.d();
            if (contextD17 == null) {
                string7 = null;
            } else {
                ConcurrentHashMap concurrentHashMap17 = C6.b;
                C6 c6A4 = B6.a(contextD17, "user_info_store");
                Intrinsics.checkNotNullParameter("user_post_code", "key");
                string7 = c6A4.a.getString("user_post_code", null);
            }
            AbstractC2116ab.e = string7;
        }
        if (AbstractC2116ab.f == null) {
            Context contextD18 = Uc.d();
            if (contextD18 == null) {
                string6 = null;
            } else {
                ConcurrentHashMap concurrentHashMap18 = C6.b;
                C6 c6A5 = B6.a(contextD18, "user_info_store");
                Intrinsics.checkNotNullParameter("user_city_code", "key");
                string6 = c6A5.a.getString("user_city_code", null);
            }
            AbstractC2116ab.f = string6;
        }
        if (AbstractC2116ab.g == null) {
            Context contextD19 = Uc.d();
            if (contextD19 == null) {
                string5 = null;
            } else {
                ConcurrentHashMap concurrentHashMap19 = C6.b;
                C6 c6A6 = B6.a(contextD19, "user_info_store");
                Intrinsics.checkNotNullParameter("user_state_code", "key");
                string5 = c6A6.a.getString("user_state_code", null);
            }
            AbstractC2116ab.g = string5;
        }
        if (AbstractC2116ab.h == null) {
            Context contextD20 = Uc.d();
            if (contextD20 == null) {
                string4 = null;
            } else {
                ConcurrentHashMap concurrentHashMap20 = C6.b;
                C6 c6A7 = B6.a(contextD20, "user_info_store");
                Intrinsics.checkNotNullParameter("user_country_code", "key");
                string4 = c6A7.a.getString("user_country_code", null);
            }
            AbstractC2116ab.h = string4;
        }
        if (AbstractC2116ab.i == Integer.MIN_VALUE) {
            Context contextD21 = Uc.d();
            if (contextD21 != null) {
                ConcurrentHashMap concurrentHashMap21 = C6.b;
                C6 c6A8 = B6.a(contextD21, "user_info_store");
                Intrinsics.checkNotNullParameter("user_yob", "key");
                i3 = c6A8.a.getInt("user_yob", Integer.MIN_VALUE);
            }
            AbstractC2116ab.i = i3;
        }
        if (AbstractC2116ab.j == null) {
            Context contextD22 = Uc.d();
            if (contextD22 == null) {
                string3 = null;
            } else {
                ConcurrentHashMap concurrentHashMap22 = C6.b;
                C6 c6A9 = B6.a(contextD22, "user_info_store");
                Intrinsics.checkNotNullParameter(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, "key");
                string3 = c6A9.a.getString(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, null);
            }
            AbstractC2116ab.j = string3;
        }
        if (AbstractC2116ab.k == null) {
            Context contextD23 = Uc.d();
            if (contextD23 == null) {
                string2 = null;
            } else {
                ConcurrentHashMap concurrentHashMap23 = C6.b;
                C6 c6A10 = B6.a(contextD23, "user_info_store");
                Intrinsics.checkNotNullParameter("user_education", "key");
                string2 = c6A10.a.getString("user_education", null);
            }
            AbstractC2116ab.k = string2;
        }
        if (AbstractC2116ab.l == null) {
            Context contextD24 = Uc.d();
            if (contextD24 == null) {
                string = null;
            } else {
                ConcurrentHashMap concurrentHashMap24 = C6.b;
                C6 c6A11 = B6.a(contextD24, "user_info_store");
                Intrinsics.checkNotNullParameter("user_language", "key");
                string = c6A11.a.getString("user_language", null);
            }
            AbstractC2116ab.l = string;
        }
        if (AbstractC2116ab.m == null) {
            Context contextD25 = Uc.d();
            if (contextD25 != null) {
                ConcurrentHashMap concurrentHashMap25 = C6.b;
                C6 c6A12 = B6.a(contextD25, "user_info_store");
                Intrinsics.checkNotNullParameter("user_interest", "key");
                string11 = c6A12.a.getString("user_interest", null);
            }
            AbstractC2116ab.m = string11;
        }
        AbstractC2116ab.b();
        AbstractC2116ab.c();
        Uc.a(new Runnable() { // from class: i丨l.丨L
            @Override // java.lang.Runnable
            public final void run() {
                De.d(context);
            }
        });
    }

    public static void b() {
        try {
            C2426te.a.a();
            AppSetIdInfo appSetIdInfo = AbstractC2206g1.a;
            LinkedHashMap linkedHashMap = O2.a;
            M2.a();
            C2478x2.a.h();
            Pd.c();
            C2152cd.a.a();
            sf sfVar = sf.a;
            C2413t1.a.c();
            Cb.c.set(true);
            Cb.b();
            Uc.f().a(new int[]{2, 1, 100, 151, 150, 152}, Cb.g);
            Aa.a();
            S5.a.a();
            Pd.b("SessionStarted", new HashMap(), Td.a);
            Jd.b();
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("De", "TAG");
            Intrinsics.checkNotNullExpressionValue("De", "TAG");
            AbstractC2228h7.a((byte) 2, "De", "SDK encountered unexpected error while starting internal components");
        }
    }

    @JvmStatic
    @WorkerThread
    public static final void a() {
        try {
            if (O2.c.getAndSet(false)) {
                Intrinsics.checkNotNullExpressionValue(O2.f(), "access$getTAG$cp(...)");
                ((I2) O2.b.getValue()).sendEmptyMessage(5);
            }
            Pd.d.set(false);
            C2416t4 c2416t4 = Pd.f;
            if (c2416t4 != null) {
                ScheduledExecutorService scheduledExecutorService = c2416t4.h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                c2416t4.h = null;
                c2416t4.e.set(false);
                c2416t4.f.set(true);
                c2416t4.g.clear();
                c2416t4.i = null;
            }
            Pd.f = null;
            Pd.i = null;
            Uc.f().a(Pd.h);
            synchronized (C2152cd.a) {
                try {
                    Intrinsics.checkNotNullExpressionValue("cd", "TAG");
                    X6 x6 = X6.a;
                    if (X6.c()) {
                        LocationManager locationManager = X6.b;
                        if (locationManager != null) {
                            locationManager.removeUpdates(x6);
                        }
                        GoogleApiClient googleApiClient = X6.d;
                        if (googleApiClient != null) {
                            googleApiClient.disconnect();
                        }
                    }
                    X6.d = null;
                } finally {
                }
            }
            C2413t1.j.set(true);
            C2413t1.d();
            Cb.c.set(false);
            Uc.f().a(Cb.g);
            Cb.b = null;
            if (Aa.c.compareAndSet(true, false)) {
                C2127b5 c2127b5 = Aa.a;
                if (c2127b5 != null) {
                    O4 o4 = c2127b5.e;
                    o4.getClass();
                    Ca ca = Ca.a;
                    if (o4.a(ca)) {
                        o4.d = ca;
                        o4.e();
                    }
                }
                F3 f3 = Aa.b;
                if (f3 != null) {
                    Intrinsics.checkNotNullExpressionValue("F3", "TAG");
                    W9 w9 = f3.e;
                    w9.getClass();
                    Ca ca2 = Ca.a;
                    if (w9.a(ca2)) {
                        w9.d = ca2;
                        w9.b();
                    }
                }
            }
            H3 h3 = S5.c;
            if (h3 != null) {
                Iterator it = h3.c.iterator();
                while (it.hasNext()) {
                    ((G3) it.next()).b();
                }
            }
            E6 e6 = S5.d;
            C2416t4 c2416t42 = e6.b;
            if (c2416t42 != null) {
                ScheduledExecutorService scheduledExecutorService2 = c2416t42.h;
                if (scheduledExecutorService2 != null) {
                    scheduledExecutorService2.shutdownNow();
                }
                c2416t42.h = null;
                c2416t42.e.set(false);
                c2416t42.f.set(true);
                c2416t42.g.clear();
                c2416t42.i = null;
            }
            e6.b = null;
            Uc.f().a(e6.d);
            Jd.a();
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("De", "TAG");
            Intrinsics.checkNotNullExpressionValue("De", "TAG");
            AbstractC2228h7.a((byte) 1, "De", "SDK encountered unexpected error while stopping internal components");
        }
    }
}
