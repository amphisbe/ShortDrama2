package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.activity.Ll1;
import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.V8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u0016J\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0016J\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u001eJ\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0016J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\"R\u0014\u0010%\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010(\u001a\n &*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0011\u0010/\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u00103\u001a\u0004\u0018\u0001008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010.R\u0013\u00109\u001a\u0004\u0018\u0001068F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0013\u0010<\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0013\u0010>\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b=\u0010;R\u0013\u0010@\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b?\u0010;R\u0013\u0010B\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\bA\u0010;R\u0013\u0010D\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\bC\u0010;R\u0011\u0010H\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0011\u0010J\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bI\u0010.R\u0013\u0010M\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lcom/inmobi/media/V8;", "Lcom/inmobi/media/we;", "Lcom/inmobi/ads/controllers/PublisherCallbacks;", "callbacks", "<init>", "(Lcom/inmobi/ads/controllers/PublisherCallbacks;)V", "Lcom/inmobi/media/Wa;", "pubSettings", "Landroid/content/Context;", AdminPermission.CONTEXT, "", "sendAdLoadTelemetry", "", "logType", "", "a", "(Lcom/inmobi/media/Wa;Landroid/content/Context;ZLjava/lang/String;)V", "Lcom/inmobi/ads/AdMetaInfo;", "info", "b", "(Lcom/inmobi/ads/AdMetaInfo;)V", "J", "()V", "c", "d", "x", "N", "K", "M", "L", "(Lcom/inmobi/media/Wa;Landroid/content/Context;)V", "i", "f", "isMuted", "(Z)V", "o", "Ljava/lang/String;", "DEBUG_LOG_TAG", "kotlin.jvm.PlatformType", "p", "TAG", "Lcom/inmobi/media/c8;", "q", "Lcom/inmobi/media/c8;", "mNativeAdUnit", "F", "()Z", "isAdInReadyState", "Lcom/inmobi/media/S0;", "j", "()Lcom/inmobi/media/S0;", OutOfContextTestingActivity.AD_UNIT_KEY, "H", "isInitialised", "Lorg/json/JSONObject;", ExifInterface.LONGITUDE_EAST, "()Lorg/json/JSONObject;", "publisherJson", "D", "()Ljava/lang/String;", "adTitle", "z", "adDescription", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "adIconUrl", "B", "adLandingPageUrl", "y", "adCtaText", "", "C", "()F", "adRating", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "isAppDownload", "I", "()Ljava/lang/Boolean;", "isVideo", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNativeUnifiedAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeUnifiedAdManager.kt\ncom/inmobi/ads/controllers/NativeUnifiedAdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public final class V8 extends AbstractC2474we {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final String DEBUG_LOG_TAG;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private C2147c8 mNativeAdUnit;

    public static /* synthetic */ void a(V8 v8, Wa wa, Context context, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            str = "native";
        }
        v8.a(wa, context, z, str);
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void b(@NotNull final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).c(TAG, "onAdFetchSuccess");
        }
        d(info);
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 == null) {
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                String TAG2 = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z5P2).b(TAG2, "adunit is null. load failed.");
            }
            a((S0) null, inMobiAdRequestStatus);
            return;
        }
        if (c2147c8.m() == null) {
            InterfaceC2513z5 interfaceC2513z5P3 = p();
            if (interfaceC2513z5P3 != null) {
                String TAG3 = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                ((A5) interfaceC2513z5P3).b(TAG3, "adObject is null. load failed");
            }
            a((S0) null, inMobiAdRequestStatus);
            return;
        }
        super.b(info);
        s().post(new Runnable() { // from class: i丨l.IlLLII1I
            @Override // java.lang.Runnable
            public final void run() {
                V8.a(this.f16175ill, info);
            }
        });
        if (F()) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z5P4 = p();
        if (interfaceC2513z5P4 != null) {
            String TAG4 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            ((A5) interfaceC2513z5P4).a(TAG4, "ad is ready. start ad render");
        }
        C2147c8 c2147c82 = this.mNativeAdUnit;
        if (c2147c82 != null) {
            c2147c82.j0();
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void c(@NotNull final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).b(TAG, "onAdLoadSucceeded");
        }
        super.c(info);
        a((byte) 2);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String TAG2 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z5P2).d(TAG2, "AdManager state - LOADED");
        }
        s().post(new Runnable() { // from class: i丨l.I丨ILLI
            @Override // java.lang.Runnable
            public final void run() {
                V8.b(this.f16187ill, info);
            }
        });
    }

    public V8(@NotNull PublisherCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.DEBUG_LOG_TAG = "InMobi";
        this.TAG = V8.class.getSimpleName();
        b(callbacks);
    }

    @Nullable
    public final String A() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2325n8 c2325n8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null && (interfaceC2475xK = c2147c8.k()) != null) {
            Object dataModel = interfaceC2475xK.getDataModel();
            C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
            if (c2357p8 != null && (c2341o8 = c2357p8.p) != null && (c2325n8 = c2341o8.b) != null) {
                return c2325n8.c;
            }
        }
        return null;
    }

    @Nullable
    public final String B() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2325n8 c2325n8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null && (interfaceC2475xK = c2147c8.k()) != null) {
            Object dataModel = interfaceC2475xK.getDataModel();
            C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
            if (c2357p8 != null && (c2341o8 = c2357p8.p) != null && (c2325n8 = c2341o8.b) != null) {
                return c2325n8.f;
            }
        }
        return null;
    }

    public final float C() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2325n8 c2325n8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 == null || (interfaceC2475xK = c2147c8.k()) == null) {
            return 0.0f;
        }
        Object dataModel = interfaceC2475xK.getDataModel();
        C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
        if (c2357p8 == null || (c2341o8 = c2357p8.p) == null || (c2325n8 = c2341o8.b) == null) {
            return 0.0f;
        }
        return c2325n8.e;
    }

    @Nullable
    public final String D() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2325n8 c2325n8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null && (interfaceC2475xK = c2147c8.k()) != null) {
            Object dataModel = interfaceC2475xK.getDataModel();
            C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
            if (c2357p8 != null && (c2341o8 = c2357p8.p) != null && (c2325n8 = c2341o8.b) != null) {
                return c2325n8.a;
            }
        }
        return null;
    }

    @Nullable
    public final JSONObject E() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null && (interfaceC2475xK = c2147c8.k()) != null) {
            Object dataModel = interfaceC2475xK.getDataModel();
            C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
            if (c2357p8 != null && (c2341o8 = c2357p8.p) != null) {
                return c2341o8.a;
            }
        }
        return null;
    }

    public final boolean F() {
        C2147c8 c2147c8 = this.mNativeAdUnit;
        return c2147c8 != null && c2147c8.Q() == 4;
    }

    public final boolean G() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2325n8 c2325n8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 == null || (interfaceC2475xK = c2147c8.k()) == null) {
            return false;
        }
        Object dataModel = interfaceC2475xK.getDataModel();
        C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
        if (c2357p8 == null || (c2341o8 = c2357p8.p) == null || (c2325n8 = c2341o8.b) == null) {
            return false;
        }
        return c2325n8.g;
    }

    public boolean H() {
        return this.mNativeAdUnit != null;
    }

    @Nullable
    public final Boolean I() {
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null) {
            return Boolean.valueOf(c2147c8.k() instanceof C2114a9);
        }
        return null;
    }

    public final void a(@NotNull Wa pubSettings, @NotNull Context context, boolean sendAdLoadTelemetry, @NotNull String logType) {
        C2147c8 c2147c8;
        Intrinsics.checkNotNullParameter(pubSettings, "pubSettings");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logType, "logType");
        C2147c8 c2147c82 = this.mNativeAdUnit;
        if (c2147c82 == null) {
            X xA = new X("native").a(pubSettings.a);
            Intrinsics.checkNotNullParameter(context, "context");
            this.mNativeAdUnit = new C2147c8(context, xA.d(context instanceof Activity ? "activity" : "others").c(pubSettings.b).a(pubSettings.c).a(pubSettings.d).e(pubSettings.e).b(pubSettings.f).a(), this);
        } else {
            c2147c82.a(context);
            C2147c8 c2147c83 = this.mNativeAdUnit;
            if (c2147c83 != null) {
                Intrinsics.checkNotNullParameter(context, "context");
                c2147c83.c(context instanceof Activity ? "activity" : "others");
            }
        }
        if (sendAdLoadTelemetry) {
            w();
        }
        String str = pubSettings.e;
        if (str != null) {
            InterfaceC2513z5 interfaceC2513z5P = p();
            if (interfaceC2513z5P != null) {
                ((A5) interfaceC2513z5P).a();
            }
            a(Cb.a(logType, str, false));
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null && (c2147c8 = this.mNativeAdUnit) != null) {
                c2147c8.a(interfaceC2513z5P2);
            }
            InterfaceC2513z5 interfaceC2513z5P3 = p();
            if (interfaceC2513z5P3 != null) {
                String TAG = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5P3).a(TAG, "adding mNativeAdUnit to referenceTracker");
            }
            C2147c8 c2147c84 = this.mNativeAdUnit;
            Intrinsics.checkNotNull(c2147c84);
            Cb.a(c2147c84, p());
        }
        InterfaceC2513z5 interfaceC2513z5P4 = p();
        if (interfaceC2513z5P4 != null) {
            String TAG2 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z5P4).a(TAG2, "load called");
        }
        C2147c8 c2147c85 = this.mNativeAdUnit;
        if (c2147c85 != null) {
            c2147c85.a(pubSettings.c);
        }
    }

    @Override // com.inmobi.media.AbstractC2474we
    @Nullable
    public S0 j() {
        return this.mNativeAdUnit;
    }

    @Nullable
    public final String y() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2325n8 c2325n8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null && (interfaceC2475xK = c2147c8.k()) != null) {
            Object dataModel = interfaceC2475xK.getDataModel();
            C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
            if (c2357p8 != null && (c2341o8 = c2357p8.p) != null && (c2325n8 = c2341o8.b) != null) {
                return c2325n8.d;
            }
        }
        return null;
    }

    @Nullable
    public final String z() {
        InterfaceC2475x interfaceC2475xK;
        C2341o8 c2341o8;
        C2325n8 c2325n8;
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null && (interfaceC2475xK = c2147c8.k()) != null) {
            Object dataModel = interfaceC2475xK.getDataModel();
            C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
            if (c2357p8 != null && (c2341o8 = c2357p8.p) != null && (c2325n8 = c2341o8.b) != null) {
                return c2325n8.b;
            }
        }
        return null;
    }

    @UiThread
    public final void J() {
        C2147c8 c2147c8;
        if (Intrinsics.areEqual(u(), Boolean.FALSE)) {
            InterfaceC2513z5 interfaceC2513z5P = p();
            if (interfaceC2513z5P != null) {
                ((A5) interfaceC2513z5P).b(this.DEBUG_LOG_TAG, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        a(Boolean.TRUE);
        C2147c8 c2147c82 = this.mNativeAdUnit;
        if (c2147c82 != null && a(this.DEBUG_LOG_TAG, String.valueOf(c2147c82.I()), l()) && (c2147c8 = this.mNativeAdUnit) != null && c2147c8.e((byte) 1)) {
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                String TAG = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5P2).a(TAG, "internal load timer started");
            }
            a((byte) 1);
            C2147c8 c2147c83 = this.mNativeAdUnit;
            if (c2147c83 != null) {
                c2147c83.c0();
            }
        }
    }

    public final void K() {
        T7 t7;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "pause called");
        }
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null) {
            InterfaceC2513z5 interfaceC2513z5 = c2147c8.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z5).c("c8", "onPause");
            }
            if (c2147c8.Q() == 4 && !(c2147c8.t() instanceof Activity)) {
                InterfaceC2475x interfaceC2475xK = c2147c8.k();
                if (interfaceC2475xK instanceof T7) {
                    t7 = (T7) interfaceC2475xK;
                } else {
                    t7 = null;
                }
                if (t7 != null) {
                    t7.l();
                }
            }
        }
    }

    public final void L() {
        T7 t7;
        C2357p8 c2357p8;
        C2164d8 c2164d8;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).c(TAG, "reportAdClickAndOpenLandingPage");
        }
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null) {
            InterfaceC2513z5 interfaceC2513z5 = c2147c8.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z5).c("c8", "reportAdClickAndOpenLandingPage");
            }
            InterfaceC2475x interfaceC2475xK = c2147c8.k();
            if (interfaceC2475xK != null) {
                if (interfaceC2475xK instanceof T7) {
                    t7 = (T7) interfaceC2475xK;
                } else {
                    t7 = null;
                }
                if (t7 != null) {
                    c2357p8 = t7.b;
                } else {
                    c2357p8 = null;
                }
                if (Ll1.IL1Iii(c2357p8)) {
                    C2341o8 c2341o8 = c2357p8.p;
                    if (c2341o8 != null) {
                        c2164d8 = c2341o8.c;
                    } else {
                        c2164d8 = null;
                    }
                    if (c2164d8 != null) {
                        InterfaceC2513z5 interfaceC2513z52 = c2147c8.j;
                        if (interfaceC2513z52 != null) {
                            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                            ((A5) interfaceC2513z52).a("c8", "reporting ad click and opening landing page");
                        }
                        t7.a((View) null, c2164d8);
                        t7.a(c2164d8, true);
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC2513z5 interfaceC2513z53 = c2147c8.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z53).b("c8", "container is null. ignoring");
            }
        }
    }

    public final void M() {
        T7 t7;
        We we;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "resume called");
        }
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null) {
            InterfaceC2513z5 interfaceC2513z5 = c2147c8.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z5).c("c8", "onResume");
            }
            if (c2147c8.Q() == 4 && !(c2147c8.t() instanceof Activity)) {
                InterfaceC2475x interfaceC2475xK = c2147c8.k();
                if (interfaceC2475xK instanceof T7) {
                    t7 = (T7) interfaceC2475xK;
                } else {
                    t7 = null;
                }
                if (t7 != null) {
                    InterfaceC2513z5 interfaceC2513z52 = t7.j;
                    if (interfaceC2513z52 != null) {
                        String TAG2 = t7.m;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        ((A5) interfaceC2513z52).c(TAG2, "onResume");
                    }
                    t7.u = false;
                    T8 t8A = T7.a(t7.g());
                    if (t8A != null) {
                        t8A.c();
                    }
                    t7.p();
                    Context contextD = t7.d();
                    if (contextD != null && (we = t7.p) != null) {
                        we.a(contextD, (byte) 0);
                    }
                }
            }
        }
    }

    public final void N() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).c(TAG, "takeAction");
        }
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null) {
            T7 t7G = c2147c8.G();
            if (t7G != null) {
                InterfaceC2513z5 interfaceC2513z5 = t7G.j;
                if (interfaceC2513z5 != null) {
                    String TAG2 = t7G.m;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z5).c(TAG2, "takeAction");
                }
                C2164d8 c2164d8 = t7G.E;
                String str = t7G.F;
                Intent intent = t7G.G;
                Context context = (Context) t7G.x.get();
                if (c2164d8 != null && str != null) {
                    t7G.a(c2164d8, c2164d8.g, str, null);
                    return;
                } else {
                    if (intent != null && context != null) {
                        Uc.a.a(context, intent);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String TAG3 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            ((A5) interfaceC2513z5P2).b(TAG3, "InMobiNative is not initialized. Ignoring takeAction");
        }
    }

    @Override // com.inmobi.media.F0
    public void d() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).b(TAG, "onAdShowFailed");
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).a();
        }
    }

    @Override // com.inmobi.media.F0
    public void f() {
        s().post(new Runnable() { // from class: i丨l.Ii1I1LlI
            @Override // java.lang.Runnable
            public final void run() {
                V8.b(this.f16163ill);
            }
        });
    }

    @Override // com.inmobi.media.F0
    public void i() {
        s().post(new Runnable() { // from class: i丨l.I1Iili1
            @Override // java.lang.Runnable
            public final void run() {
                V8.c(this.f16127ill);
            }
        });
    }

    public final void x() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "destroy called");
        }
        C2147c8 c2147c8 = this.mNativeAdUnit;
        if (c2147c8 != null) {
            c2147c8.D0();
        }
        this.mNativeAdUnit = null;
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).a();
        }
    }

    @Override // com.inmobi.media.F0
    public void c() {
        s().post(new Runnable() { // from class: i丨l.iiLIL
            @Override // java.lang.Runnable
            public final void run() {
                V8.a(this.f16338ill);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(V8 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            String TAG = this$0.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "callback - onVideoSkipped");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onVideoSkipped();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(V8 this$0, AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            String TAG = this$0.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdLoadSucceeded(info);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(V8 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            String TAG = this$0.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "callback - onVideoCompleted");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onVideoCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(V8 this$0, AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            String TAG = this$0.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdFetchSuccessful(info);
        }
    }

    public final void a(@NotNull Wa pubSettings, @NotNull Context context) {
        V8 v8;
        Intrinsics.checkNotNullParameter(pubSettings, "pubSettings");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.mNativeAdUnit == null) {
            v8 = this;
            a(v8, pubSettings, context, false, null, 8, null);
        } else {
            v8 = this;
        }
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = v8.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).c(TAG, "showOnLockScreen");
        }
        C2147c8 c2147c8 = v8.mNativeAdUnit;
        if (c2147c8 != null) {
            c2147c8.O = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(V8 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            String TAG = this$0.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "callback - onAdImpressed");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdImpressed();
        }
    }

    @Override // com.inmobi.media.F0
    public void a(final boolean isMuted) {
        s().post(new Runnable() { // from class: i丨l.Ii11i
            @Override // java.lang.Runnable
            public final void run() {
                V8.a(this.f16158ill, isMuted);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(V8 this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            String TAG = this$0.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).a(TAG, "callback -onAudioStateChanged - " + z);
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAudioStateChanged(z);
        }
    }
}
