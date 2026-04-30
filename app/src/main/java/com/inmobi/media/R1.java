package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.R1;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\n\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b\f\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u0015J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\f\u0010 J\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u0003J!\u0010\f\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\f\u0010$J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010\u0003J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b\f\u0010(J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b\f\u0010+J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0003J\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\u0003J\u001d\u0010\f\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0016¢\u0006\u0004\b\f\u00100J\u0015\u0010\f\u001a\u00020\u00132\u0006\u00102\u001a\u000201¢\u0006\u0004\b\f\u00103J\r\u00104\u001a\u00020\u000b¢\u0006\u0004\b4\u0010\u0003J\r\u00105\u001a\u00020\u0013¢\u0006\u0004\b5\u0010\u0015J\r\u00106\u001a\u00020\u000b¢\u0006\u0004\b6\u0010\u0003J\r\u00107\u001a\u00020\u000b¢\u0006\u0004\b7\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u00109\u001a\u000208¢\u0006\u0004\b\u0010\u0010:J\u000f\u0010;\u001a\u00020\u0013H\u0002¢\u0006\u0004\b;\u0010\u0015J\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020&H\u0002¢\u0006\u0004\b\u0010\u0010(J\u000f\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010\u0003R\u0014\u0010@\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u0010?R\u001c\u0010C\u001a\n A*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010?R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0018\u0010M\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010Q\u001a\u0004\u0018\u00010N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0015R\u0011\u0010V\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0011\u0010X\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bW\u0010\u0015¨\u0006Y"}, d2 = {"Lcom/inmobi/media/R1;", "Lcom/inmobi/media/we;", "<init>", "()V", "Landroid/content/Context;", AdminPermission.CONTEXT, "Lcom/inmobi/media/Wa;", "pubSettings", "", "adSize", "logType", "", "a", "(Landroid/content/Context;Lcom/inmobi/media/Wa;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/inmobi/ads/AdMetaInfo;", "info", "b", "(Lcom/inmobi/ads/AdMetaInfo;)V", "c", "", "C", "()Z", "", "next", "callerIndex", "Lcom/inmobi/media/ec;", "renderView", "(IILcom/inmobi/media/ec;)V", "y", "Lcom/inmobi/ads/controllers/PublisherCallbacks;", "callbacks", "isRefreshRequest", "(Lcom/inmobi/ads/controllers/PublisherCallbacks;Ljava/lang/String;Z)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "", "response", "([BLcom/inmobi/ads/controllers/PublisherCallbacks;)V", "K", "Landroid/widget/RelativeLayout;", "banner", "(Landroid/widget/RelativeLayout;)V", "Lcom/inmobi/ads/WatermarkData;", "watermarkData", "(Lcom/inmobi/ads/WatermarkData;)V", "H", ExifInterface.LONGITUDE_EAST, "_refreshInterval", "previousInterval", "(II)I", "", "adLoadCalledTimestamp", "(J)Z", "L", "x", "F", "z", "", "errorCode", "(S)V", "I", "inMobiBanner", "J", "o", "Ljava/lang/String;", "DEBUG_LOG_TAG", "kotlin.jvm.PlatformType", "p", "TAG", "Lcom/inmobi/media/M1;", "q", "Lcom/inmobi/media/M1;", "mBannerAdUnit1", "r", "mBannerAdUnit2", CmcdData.STREAMING_FORMAT_SS, "mForegroundBannerAdUnit", "t", "mBackgroundBannerAdUnit", "Lcom/inmobi/media/S0;", "j", "()Lcom/inmobi/media/S0;", OutOfContextTestingActivity.AD_UNIT_KEY, "D", "isInitialised", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()I", "defaultRefreshInterval", "B", "isActive", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBannerUnifiedAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerUnifiedAdManager.kt\ncom/inmobi/ads/controllers/BannerUnifiedAdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,442:1\n1#2:443\n*E\n"})
public final class R1 extends AbstractC2474we {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final String DEBUG_LOG_TAG = "InMobi";

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String TAG = R1.class.getSimpleName();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private M1 mBannerAdUnit1;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private M1 mBannerAdUnit2;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    private M1 mForegroundBannerAdUnit;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    private M1 mBackgroundBannerAdUnit;

    public final void a(@NotNull Context context, @NotNull Wa pubSettings, @NotNull String adSize, @NotNull String logType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pubSettings, "pubSettings");
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        Intrinsics.checkNotNullParameter(logType, "logType");
        Intrinsics.checkNotNullExpressionValue(this.TAG, "TAG");
        X x = new X("banner");
        Intrinsics.checkNotNullParameter(context, "context");
        Z zA = x.d(context instanceof Activity ? "activity" : "others").a(pubSettings.a).c(pubSettings.b).a(pubSettings.c).a(adSize).a(pubSettings.d).e(pubSettings.e).b(pubSettings.f).a();
        String str = pubSettings.e;
        if (str != null) {
            InterfaceC2513z5 interfaceC2513z5P = p();
            if (interfaceC2513z5P != null) {
                ((A5) interfaceC2513z5P).a();
            }
            a(Cb.a(logType, str, false));
        }
        M1 m1 = this.mBannerAdUnit1;
        if (m1 == null || this.mBannerAdUnit2 == null) {
            this.mBannerAdUnit1 = new M1(context, zA, this);
            M1 m12 = new M1(context, zA, this);
            this.mBannerAdUnit2 = m12;
            this.mBackgroundBannerAdUnit = this.mBannerAdUnit1;
            this.mForegroundBannerAdUnit = m12;
        } else {
            m1.a(context, zA, this);
            M1 m13 = this.mBannerAdUnit2;
            if (m13 != null) {
                m13.a(context, zA, this);
            }
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            M1 m14 = this.mBannerAdUnit1;
            if (m14 != null) {
                m14.a(interfaceC2513z5P2);
            }
            M1 m15 = this.mBannerAdUnit2;
            if (m15 != null) {
                m15.a(interfaceC2513z5P2);
            }
            InterfaceC2513z5 interfaceC2513z5P3 = p();
            if (interfaceC2513z5P3 != null) {
                String TAG = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5P3).a(TAG, "adding mBannerAdUnit1 to reference tracker");
            }
            EnumC2112a7 enumC2112a7 = Cb.a;
            M1 m16 = this.mBannerAdUnit1;
            Intrinsics.checkNotNull(m16);
            Cb.a(m16, p());
            InterfaceC2513z5 interfaceC2513z5P4 = p();
            if (interfaceC2513z5P4 != null) {
                String TAG2 = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z5P4).a(TAG2, "adding mBannerAdUnit2 to reference tracker");
            }
            M1 m17 = this.mBannerAdUnit2;
            Intrinsics.checkNotNull(m17);
            Cb.a(m17, p());
        }
        WatermarkData watermarkDataT = t();
        if (watermarkDataT != null) {
            M1 m18 = this.mBannerAdUnit1;
            if (m18 != null) {
                m18.a(watermarkDataT);
            }
            M1 m19 = this.mBannerAdUnit2;
            if (m19 != null) {
                m19.a(watermarkDataT);
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void b(@NotNull final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "onAdFetchSuccess ", this));
        }
        d(info);
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        M1 m1 = this.mBackgroundBannerAdUnit;
        if ((m1 != null ? m1.m() : null) == null) {
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                String TAG = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5P2).b(TAG, "backgroundAdUnit ad object is null");
            }
            a((S0) null, inMobiAdRequestStatus);
            b((short) 2189);
            return;
        }
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            String TAG2 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z5P3).a(TAG2, "Ad fetch successful, calling loadAd()");
        }
        super.b(info);
        s().post(new Runnable() { // from class: i丨l.LlLl111l
            @Override // java.lang.Runnable
            public final void run() {
                R1.a(this.f16266ill, info);
            }
        });
    }

    private final boolean I() {
        M1 m1 = this.mForegroundBannerAdUnit;
        Byte bValueOf = m1 != null ? Byte.valueOf(m1.Q()) : null;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P).c(TAG, "shouldUseForegroundUnit " + this + " state - " + bValueOf);
        }
        if (bValueOf != null && bValueOf.byteValue() == 4) {
            return true;
        }
        if (bValueOf == null || bValueOf.byteValue() != 7) {
            return bValueOf != null && bValueOf.byteValue() == 6;
        }
        return true;
    }

    public final boolean B() {
        String TAG = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        Intrinsics.areEqual(this.mForegroundBannerAdUnit, this.mBannerAdUnit1);
        String TAG2 = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Intrinsics.areEqual(this.mBackgroundBannerAdUnit, this.mBannerAdUnit1);
        String TAG3 = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        Intrinsics.areEqual(this.mForegroundBannerAdUnit, this.mBannerAdUnit2);
        String TAG4 = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
        Intrinsics.areEqual(this.mBackgroundBannerAdUnit, this.mBannerAdUnit2);
        String TAG5 = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
        M1 m1 = this.mBannerAdUnit1;
        if (m1 != null) {
            m1.E0();
        }
        M1 m12 = this.mBannerAdUnit1;
        if (m12 != null) {
            m12.Q();
        }
        Objects.toString(this.mBannerAdUnit1);
        String TAG6 = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
        M1 m13 = this.mBannerAdUnit2;
        if (m13 != null) {
            m13.E0();
        }
        M1 m14 = this.mBannerAdUnit2;
        if (m14 != null) {
            m14.Q();
        }
        Objects.toString(this.mBannerAdUnit2);
        M1 m15 = this.mForegroundBannerAdUnit;
        if (m15 != null) {
            return m15.E0();
        }
        return false;
    }

    public final boolean C() {
        C2220h c2220hM;
        M1 m1 = this.mForegroundBannerAdUnit;
        if (m1 == null || (c2220hM = m1.m()) == null) {
            return false;
        }
        return Intrinsics.areEqual(c2220hM.p(), "audio");
    }

    public boolean D() {
        return (this.mBannerAdUnit1 == null || this.mBannerAdUnit2 == null) ? false : true;
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void c(@NotNull final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "onAdLoadSucceeded ", this));
        }
        super.c(info);
        a((byte) 0);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P2).a(TAG, "Ad load successful, providing callback");
        }
        s().post(new Runnable() { // from class: i丨l.LiiLI
            @Override // java.lang.Runnable
            public final void run() {
                R1.b(this.f16253ill, info);
            }
        });
    }

    private final void J() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "submitAdShowFail ", this));
        }
        S0 s0J = j();
        if (s0J != null) {
            s0J.c((short) 2239);
        }
    }

    public final int A() {
        AdConfig adConfigJ;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "defaultRefreshInterval ", this));
        }
        S0 s0J = j();
        if (s0J != null && (adConfigJ = s0J.j()) != null) {
            return adConfigJ.getDefaultRefreshInterval();
        }
        return -1;
    }

    public final void E() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).a(str, Q1.a(str, "TAG", "pause ", this));
        }
        M1 m1 = this.mForegroundBannerAdUnit;
        if (m1 != null) {
            m1.F0();
        }
    }

    public final void F() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "registerLifeCycleCallbacks ", this));
        }
        M1 m1 = this.mBannerAdUnit1;
        if (m1 != null) {
            m1.H0();
        }
        M1 m12 = this.mBannerAdUnit2;
        if (m12 != null) {
            m12.H0();
        }
    }

    public final void G() throws IllegalStateException {
        M1 m1;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).a(str, Q1.a(str, "TAG", "render ", this));
        }
        M1 m12 = this.mBackgroundBannerAdUnit;
        if (m12 != null) {
            if (a(this.DEBUG_LOG_TAG, m12.I().toString())) {
                if (v() && (m1 = this.mBackgroundBannerAdUnit) != null) {
                    m1.e((byte) 1);
                }
                a((byte) 8);
                m12.j0();
                return;
            }
            return;
        }
        throw new IllegalStateException(AbstractC2474we.m);
    }

    public final void H() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).a(str, Q1.a(str, "TAG", "resume ", this));
        }
        M1 m1 = this.mForegroundBannerAdUnit;
        if (m1 != null) {
            m1.G0();
        }
    }

    public final void K() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "swapAdUnits ", this));
        }
        M1 m1 = this.mForegroundBannerAdUnit;
        if (m1 == null) {
            this.mForegroundBannerAdUnit = this.mBannerAdUnit1;
            this.mBackgroundBannerAdUnit = this.mBannerAdUnit2;
        } else if (Intrinsics.areEqual(m1, this.mBannerAdUnit1)) {
            this.mForegroundBannerAdUnit = this.mBannerAdUnit2;
            this.mBackgroundBannerAdUnit = this.mBannerAdUnit1;
        } else if (Intrinsics.areEqual(m1, this.mBannerAdUnit2)) {
            this.mForegroundBannerAdUnit = this.mBannerAdUnit1;
            this.mBackgroundBannerAdUnit = this.mBannerAdUnit2;
        }
    }

    public final void L() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "unregisterLifeCycleCallbacks ", this));
        }
        M1 m1 = this.mBannerAdUnit1;
        if (m1 != null) {
            m1.J0();
        }
        M1 m12 = this.mBannerAdUnit2;
        if (m12 != null) {
            m12.J0();
        }
    }

    @Override // com.inmobi.media.AbstractC2474we
    @Nullable
    public S0 j() {
        if (I()) {
            return this.mForegroundBannerAdUnit;
        }
        return this.mBackgroundBannerAdUnit;
    }

    public final boolean x() {
        M1 m1;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "canProceedForSuccess ", this));
        }
        if (this.mForegroundBannerAdUnit != null && (m1 = this.mBackgroundBannerAdUnit) != null) {
            m1.Q();
        }
        return true;
    }

    public final boolean y() {
        M1 m1;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "canScheduleRefresh ", this));
        }
        M1 m12 = this.mBackgroundBannerAdUnit;
        if (m12 == null) {
            return false;
        }
        Byte bValueOf = Byte.valueOf(m12.Q());
        if (bValueOf.byteValue() != 4 && bValueOf.byteValue() != 1 && bValueOf.byteValue() != 2 && ((m1 = this.mForegroundBannerAdUnit) == null || m1.Q() != 7)) {
            return true;
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P2).a(TAG, "Ignoring an attempt to schedule refresh when an ad is already loading or active.");
        }
        return false;
    }

    public final void z() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).a(str, Q1.a(str, "TAG", "clear ", this));
        }
        L();
        M1 m1 = this.mBannerAdUnit1;
        if (m1 != null) {
            m1.g();
        }
        this.mBannerAdUnit1 = null;
        M1 m12 = this.mBannerAdUnit2;
        if (m12 != null) {
            m12.g();
        }
        this.mBannerAdUnit2 = null;
        a((InterfaceC2513z5) null);
        this.mForegroundBannerAdUnit = null;
        this.mBackgroundBannerAdUnit = null;
        a((Boolean) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(R1 this$0, AdMetaInfo info) {
        Unit unit;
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
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this$0.b((short) 2184);
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void b() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "onAdDismissed ", this));
        }
        a((byte) 0);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P2).d(TAG, "AdManager state - CREATED");
        }
        super.b();
    }

    private final void b(RelativeLayout inMobiBanner) {
        Z zI;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).a(str, Q1.a(str, "TAG", "displayInternal ", this));
        }
        M1 m1 = this.mForegroundBannerAdUnit;
        if (m1 == null) {
            return;
        }
        InterfaceC2475x interfaceC2475xK = m1.k();
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = interfaceC2475xK instanceof GestureDetectorOnGestureListenerC2185ec ? (GestureDetectorOnGestureListenerC2185ec) interfaceC2475xK : null;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            return;
        }
        Xe viewableAd = gestureDetectorOnGestureListenerC2185ec.getViewableAd();
        M1 m12 = this.mForegroundBannerAdUnit;
        if (m12 != null && (zI = m12.I()) != null && zI.p()) {
            gestureDetectorOnGestureListenerC2185ec.e();
        }
        View viewD = viewableAd.d();
        viewableAd.a(new HashMap());
        ViewParent parent = gestureDetectorOnGestureListenerC2185ec.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (viewGroup == null) {
            inMobiBanner.addView(viewD, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewD, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(R1 this$0, AdMetaInfo info) {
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
            return;
        }
        InterfaceC2513z5 interfaceC2513z5P2 = this$0.p();
        if (interfaceC2513z5P2 != null) {
            String TAG2 = this$0.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z5P2).b(TAG2, "callback null");
        }
    }

    public final void b(short errorCode) {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "submitAdLoadFailed ", this));
        }
        S0 s0J = j();
        if (s0J != null) {
            s0J.b(errorCode);
        }
    }

    @Override // com.inmobi.media.F0
    @UiThread
    public void a(int next, final int callerIndex, @Nullable GestureDetectorOnGestureListenerC2185ec renderView) {
        ViewParent parent;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "onShowNextPodAd ", this));
        }
        super.a(next, callerIndex, renderView);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String str2 = this.TAG;
            ((A5) interfaceC2513z5P2).a(str2, X8.a(str2, "TAG", "on Show next pod ad index: ", next));
        }
        if (renderView != null) {
            try {
                parent = renderView.getParent();
            } catch (Exception unused) {
                M1 m1 = this.mForegroundBannerAdUnit;
                if (m1 != null) {
                    m1.g(callerIndex);
                }
                M1 m12 = this.mForegroundBannerAdUnit;
                if (m12 != null) {
                    m12.b(callerIndex, false);
                    return;
                }
                return;
            }
        } else {
            parent = null;
        }
        InMobiBanner inMobiBanner = parent instanceof InMobiBanner ? (InMobiBanner) parent : null;
        if (inMobiBanner != null) {
            M1 m13 = this.mForegroundBannerAdUnit;
            if (m13 != null) {
                m13.b(callerIndex, true);
            }
            b(inMobiBanner);
            s().post(new Runnable() { // from class: i丨l.iIi丨
                @Override // java.lang.Runnable
                public final void run() {
                    R1.a(this.f16307ill, callerIndex);
                }
            });
            return;
        }
        M1 m14 = this.mForegroundBannerAdUnit;
        if (m14 != null) {
            m14.g(callerIndex);
        }
        M1 m15 = this.mForegroundBannerAdUnit;
        if (m15 != null) {
            m15.b(callerIndex, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(R1 this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        M1 m1 = this$0.mForegroundBannerAdUnit;
        if (m1 != null) {
            m1.a(i, false);
        }
    }

    @UiThread
    public final void a(@NotNull PublisherCallbacks callbacks, @NotNull String adSize, boolean isRefreshRequest) {
        M1 m1;
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "load 1 ", this));
        }
        if (Intrinsics.areEqual(u(), Boolean.FALSE)) {
            b(this.mBackgroundBannerAdUnit, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            M1 m12 = this.mBackgroundBannerAdUnit;
            if (m12 != null) {
                m12.a((short) 2006);
            }
            AbstractC2228h7.a((byte) 1, this.DEBUG_LOG_TAG, "Cannot call load() API after calling load(byte[])");
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                String TAG = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5P2).b(TAG, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        a(Boolean.TRUE);
        if (l() == null) {
            b(callbacks);
        }
        M1 m13 = this.mBackgroundBannerAdUnit;
        if (m13 == null || !a(this.DEBUG_LOG_TAG, String.valueOf(m13.I()), callbacks) || (m1 = this.mBackgroundBannerAdUnit) == null || !m1.e(o())) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            String TAG2 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z5P3).d(TAG2, "AdManager state - LOADING");
        }
        a((byte) 1);
        d(null);
        M1 m14 = this.mBackgroundBannerAdUnit;
        Intrinsics.checkNotNull(m14);
        m14.e(adSize);
        M1 m15 = this.mBackgroundBannerAdUnit;
        Intrinsics.checkNotNull(m15);
        m15.e(isRefreshRequest);
    }

    @Override // com.inmobi.media.AbstractC2474we
    public void a(@Nullable byte[] response, @NotNull PublisherCallbacks callbacks) {
        M1 m1;
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).a(str, Q1.a(str, "TAG", "load 2 ", this));
        }
        if (Intrinsics.areEqual(u(), Boolean.TRUE)) {
            AbstractC2228h7.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                String TAG = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5P2).b(TAG, "Cannot call load(byte[]) API after load() API is called");
                return;
            }
            return;
        }
        a(Boolean.FALSE);
        a((byte) 1);
        b(callbacks);
        if (this.mBackgroundBannerAdUnit != null) {
            M1 m12 = this.mForegroundBannerAdUnit;
            if ((m12 == null || !m12.Y()) && (m1 = this.mBackgroundBannerAdUnit) != null && m1.e((byte) 1)) {
                InterfaceC2513z5 interfaceC2513z5P3 = p();
                if (interfaceC2513z5P3 != null) {
                    String TAG2 = this.TAG;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z5P3).a(TAG2, "timer started - load banner");
                }
                M1 m13 = this.mBackgroundBannerAdUnit;
                if (m13 != null) {
                    m13.e0();
                }
                M1 m14 = this.mBackgroundBannerAdUnit;
                if (m14 != null) {
                    m14.a(response);
                }
            }
        }
    }

    public final void a(@NotNull RelativeLayout banner) {
        Z zI;
        Intrinsics.checkNotNullParameter(banner, "banner");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).a(str, Q1.a(str, "TAG", "displayAd ", this));
        }
        M1 m1 = this.mForegroundBannerAdUnit;
        InterfaceC2475x interfaceC2475xK = m1 != null ? m1.k() : null;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = interfaceC2475xK instanceof GestureDetectorOnGestureListenerC2185ec ? (GestureDetectorOnGestureListenerC2185ec) interfaceC2475xK : null;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            return;
        }
        Xe viewableAd = gestureDetectorOnGestureListenerC2185ec.getViewableAd();
        M1 m12 = this.mForegroundBannerAdUnit;
        if (m12 != null && (zI = m12.I()) != null && zI.p()) {
            gestureDetectorOnGestureListenerC2185ec.e();
        }
        ViewParent parent = gestureDetectorOnGestureListenerC2185ec.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View viewD = viewableAd.d();
        viewableAd.a(new HashMap());
        M1 m13 = this.mBackgroundBannerAdUnit;
        if (m13 != null) {
            m13.F0();
        }
        M1 m14 = this.mForegroundBannerAdUnit;
        if (m14 != null && m14.Q() == 8) {
            View view = new View(banner.getContext());
            view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            a(viewGroup, banner, layoutParams, view);
            J();
        } else {
            a(viewGroup, banner, layoutParams, viewD);
        }
        M1 m15 = this.mBackgroundBannerAdUnit;
        if (m15 != null) {
            m15.g();
        }
    }

    private static final void a(ViewGroup viewGroup, RelativeLayout relativeLayout, RelativeLayout.LayoutParams layoutParams, View view) {
        if (viewGroup == null) {
            relativeLayout.addView(view, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(view, layoutParams);
        }
    }

    @Override // com.inmobi.media.AbstractC2474we
    public void a(@NotNull WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        super.a(watermarkData);
        M1 m1 = this.mBannerAdUnit1;
        if (m1 != null) {
            m1.a(watermarkData);
        }
        M1 m12 = this.mBannerAdUnit2;
        if (m12 != null) {
            m12.a(watermarkData);
        }
    }

    public final int a(int _refreshInterval, int previousInterval) {
        AdConfig adConfigJ;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "getRefreshInterval ", this));
        }
        M1 m1 = this.mBackgroundBannerAdUnit;
        return (m1 == null || (adConfigJ = m1.j()) == null) ? previousInterval : _refreshInterval < adConfigJ.getMinimumRefreshInterval() ? adConfigJ.getMinimumRefreshInterval() : _refreshInterval;
    }

    public final boolean a(long adLoadCalledTimestamp) {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = this.TAG;
            ((A5) interfaceC2513z5P).c(str, Q1.a(str, "TAG", "checkForRefreshRate ", this));
        }
        M1 m1 = this.mBackgroundBannerAdUnit;
        if (m1 == null) {
            return false;
        }
        AdConfig adConfigJ = m1.j();
        Intrinsics.checkNotNull(adConfigJ);
        int minimumRefreshInterval = adConfigJ.getMinimumRefreshInterval();
        if (SystemClock.elapsedRealtime() - adLoadCalledTimestamp >= minimumRefreshInterval * 1000) {
            return true;
        }
        a((short) 2175);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5P2).b(TAG, "Early refresh request");
        }
        b(this.mBackgroundBannerAdUnit, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + minimumRefreshInterval + " seconds"));
        String TAG2 = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        StringBuilder sb = new StringBuilder("Ad cannot be refreshed before ");
        sb.append(minimumRefreshInterval);
        sb.append(" seconds (AdPlacement Id = ");
        M1 m12 = this.mBackgroundBannerAdUnit;
        sb.append(m12 != null ? m12.I() : null);
        sb.append(')');
        AbstractC2228h7.a((byte) 1, TAG2, sb.toString());
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            String TAG3 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            StringBuilder sb2 = new StringBuilder("Ad cannot be refreshed before ");
            sb2.append(minimumRefreshInterval);
            sb2.append(" seconds (AdPlacement Id = ");
            M1 m13 = this.mBackgroundBannerAdUnit;
            sb2.append(m13 != null ? m13.I() : null);
            sb2.append(')');
            ((A5) interfaceC2513z5P3).b(TAG3, sb2.toString());
        }
        return false;
    }
}
