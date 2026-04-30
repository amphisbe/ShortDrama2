package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.annotation.IntRange;
import androidx.annotation.UiThread;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.bolts.AppLinks;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.media.A5;
import com.inmobi.media.AbstractC2228h7;
import com.inmobi.media.B2;
import com.inmobi.media.C2401s5;
import com.inmobi.media.C2417t5;
import com.inmobi.media.D1;
import com.inmobi.media.H1;
import com.inmobi.media.I1;
import com.inmobi.media.InterfaceC2513z5;
import com.inmobi.media.Md;
import com.inmobi.media.O1;
import com.inmobi.media.P1;
import com.inmobi.media.R1;
import com.inmobi.media.U3;
import com.inmobi.media.Uc;
import com.inmobi.media.V3;
import com.inmobi.media.Vc;
import com.inmobi.media.ViewTreeObserverOnGlobalLayoutListenerC2433u5;
import com.inmobi.media.Wa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import com.smartdigimkt.m6.a;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u007f2\u00020\u0001:\u0005\u0080\u0001R\u0081\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0014J#\u0010\u0018\u001a\u00020\u000b2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u000b¢\u0006\u0004\b/\u0010\rJ\u000f\u00100\u001a\u00020\u000bH\u0014¢\u0006\u0004\b0\u0010\rJ\u000f\u00101\u001a\u00020\u000bH\u0014¢\u0006\u0004\b1\u0010\rJ\u0015\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\u000b2\b\b\u0001\u00106\u001a\u00020'2\b\b\u0001\u00107\u001a\u00020'¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000bH\u0007¢\u0006\u0004\b:\u0010\rJ\u001f\u0010>\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020'H\u0014¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020#H\u0016¢\u0006\u0004\bA\u0010&J\u000f\u0010C\u001a\u00020\u000bH\u0000¢\u0006\u0004\bB\u0010\rJ\u000f\u0010E\u001a\u00020\u000bH\u0001¢\u0006\u0004\bD\u0010\rJ\r\u0010F\u001a\u00020\u000b¢\u0006\u0004\bF\u0010\rJ\r\u0010G\u001a\u00020\u000b¢\u0006\u0004\bG\u0010\rJ\r\u0010H\u001a\u00020\b¢\u0006\u0004\bH\u0010IJ\u0015\u0010L\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020#¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u000bH\u0007¢\u0006\u0004\bP\u0010\rR$\u0010X\u001a\u0004\u0018\u00010Q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010^\u001a\u0004\u0018\u00010J8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010MR\"\u0010f\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010n\u001a\u0004\u0018\u00010g8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010t\u001a\u00020o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR \u0010{\u001a\u00020u8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bv\u0010w\u0012\u0004\bz\u0010\r\u001a\u0004\bx\u0010yR\u0014\u0010~\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u0082\u0001"}, d2 = {"Lcom/inmobi/ads/InMobiBanner;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", AdminPermission.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", com.smartdigimkt.f3.b.v, "(Landroid/content/Context;J)V", "", "getSignals", "()V", "", "response", a.r.v, "([B)V", "refreshBanner$media_release", "refreshBanner", "(Landroid/content/Context;)V", "", "", AppLinks.KEY_NAME_EXTRAS, "setExtras", "(Ljava/util/Map;)V", "keywords", "setKeywords", "(Ljava/lang/String;)V", "contentUrl", "setContentUrl", "Lcom/inmobi/ads/listeners/BannerAdEventListener;", "listener", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lcom/inmobi/ads/listeners/BannerAdEventListener;)V", "", TJAdUnitConstants.String.ENABLED, "setEnableAutoRefresh", "(Z)V", "", "refreshInterval", "setRefreshInterval", "(I)V", "Lcom/inmobi/ads/InMobiBanner$AnimationType;", "animationType", "setAnimationType", "(Lcom/inmobi/ads/InMobiBanner$AnimationType;)V", "disableHardwareAcceleration", "onAttachedToWindow", "onDetachedFromWindow", "Lcom/inmobi/ads/WatermarkData;", "watermarkData", "setWatermarkData", "(Lcom/inmobi/ads/WatermarkData;)V", "widthInDp", "heightInDp", "setBannerSize", "(II)V", "setupBannerSizeObserver", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "hasWindowFocus", "onWindowFocusChanged", "scheduleRefresh$media_release", "scheduleRefresh", "swapAdUnitsAndDisplayAd$media_release", "swapAdUnitsAndDisplayAd", "resume", "pause", "getPlacementId", "()J", "Lcom/inmobi/ads/banner/AudioListener;", "audioListener", "setAudioListener", "(Lcom/inmobi/ads/banner/AudioListener;)V", "isAudioAd", "()Z", "destroy", "Lcom/inmobi/media/H1;", "a", "Lcom/inmobi/media/H1;", "getMPubListener$media_release", "()Lcom/inmobi/media/H1;", "setMPubListener$media_release", "(Lcom/inmobi/media/H1;)V", "mPubListener", "b", "Lcom/inmobi/ads/banner/AudioListener;", "getMAudioListener$media_release", "()Lcom/inmobi/ads/banner/AudioListener;", "setMAudioListener$media_release", "mAudioListener", "Lcom/inmobi/media/D1;", "c", "Lcom/inmobi/media/D1;", "getAudioStatusInternal$media_release", "()Lcom/inmobi/media/D1;", "setAudioStatusInternal$media_release", "(Lcom/inmobi/media/D1;)V", "audioStatusInternal", "Lcom/inmobi/media/R1;", "d", "Lcom/inmobi/media/R1;", "getMAdManager$media_release", "()Lcom/inmobi/media/R1;", "setMAdManager$media_release", "(Lcom/inmobi/media/R1;)V", "mAdManager", "Lcom/inmobi/media/Wa;", "n", "Lcom/inmobi/media/Wa;", "getMPubSettings$media_release", "()Lcom/inmobi/media/Wa;", "mPubSettings", "Lcom/inmobi/ads/PreloadManager;", "o", "Lcom/inmobi/ads/PreloadManager;", "getPreloadManager", "()Lcom/inmobi/ads/PreloadManager;", "getPreloadManager$annotations", "preloadManager", "getFrameSizeString", "()Ljava/lang/String;", "frameSizeString", "Companion", "AnimationType", "com/inmobi/media/s5", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInMobiBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobiBanner.kt\ncom/inmobi/ads/InMobiBanner\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,777:1\n107#2:778\n79#2,22:779\n107#2:801\n79#2,22:802\n107#2:824\n79#2,22:825\n1#3:847\n*S KotlinDebug\n*F\n+ 1 InMobiBanner.kt\ncom/inmobi/ads/InMobiBanner\n*L\n140#1:778\n140#1:779,22\n157#1:801\n157#1:802,22\n162#1:824\n162#1:825,22\n*E\n"})
public final class InMobiBanner extends RelativeLayout {

    @NotNull
    public static final C2401s5 Companion = new C2401s5();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public H1 mPubListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AudioListener mAudioListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public D1 audioStatusInternal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public R1 mAdManager;
    public final a e;
    public int f;
    public boolean g;
    public final P1 h;
    public int i;
    public int j;
    public AnimationType k;
    public long l;
    public WeakReference m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Wa mPubSettings;
    public final e o;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobi/ads/InMobiBanner$AnimationType;", "", "(Ljava/lang/String;I)V", "ANIMATION_OFF", "ROTATE_HORIZONTAL_AXIS", "ANIMATION_ALPHA", "ROTATE_VERTICAL_AXIS", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnimationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimationType[] $VALUES;
        public static final AnimationType ANIMATION_OFF = new AnimationType("ANIMATION_OFF", 0);
        public static final AnimationType ROTATE_HORIZONTAL_AXIS = new AnimationType("ROTATE_HORIZONTAL_AXIS", 1);
        public static final AnimationType ANIMATION_ALPHA = new AnimationType("ANIMATION_ALPHA", 2);
        public static final AnimationType ROTATE_VERTICAL_AXIS = new AnimationType("ROTATE_VERTICAL_AXIS", 3);

        private static final /* synthetic */ AnimationType[] $values() {
            return new AnimationType[]{ANIMATION_OFF, ROTATE_HORIZONTAL_AXIS, ANIMATION_ALPHA, ROTATE_VERTICAL_AXIS};
        }

        @NotNull
        public static EnumEntries<AnimationType> getEntries() {
            return $ENTRIES;
        }

        public static AnimationType valueOf(String str) {
            return (AnimationType) Enum.valueOf(AnimationType.class, str);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }

        static {
            AnimationType[] animationTypeArr$values = $values();
            $VALUES = animationTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(animationTypeArr$values);
        }

        private AnimationType(String str, int i) {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/inmobi/ads/InMobiBanner$a;", "Lcom/inmobi/media/O1;", "Lcom/inmobi/ads/InMobiBanner;", "banner", "<init>", "(Lcom/inmobi/ads/InMobiBanner;)V", "Lcom/inmobi/ads/AdMetaInfo;", "info", "", "onAdFetchSuccessful", "(Lcom/inmobi/ads/AdMetaInfo;)V", "Lcom/inmobi/ads/InMobiAdRequestStatus;", "status", "onAdFetchFailed", "(Lcom/inmobi/ads/InMobiAdRequestStatus;)V", "", "getType", "()B", "type", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends O1 {
        @Override // com.inmobi.media.O1, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return (byte) 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InMobiBanner banner) {
            super(banner);
            Intrinsics.checkNotNullParameter(banner, "banner");
        }

        @Override // com.inmobi.media.O1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner == null) {
                return;
            }
            H1 mPubListener = inMobiBanner.getMPubListener();
            if (mPubListener != null) {
                mPubListener.a(inMobiBanner, status);
            }
            inMobiBanner.scheduleRefresh$media_release();
        }

        @Override // com.inmobi.media.O1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(@NotNull AdMetaInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            super.onAdFetchSuccessful(info);
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner != null) {
                try {
                    R1 mAdManager = inMobiBanner.getMAdManager();
                    if (mAdManager != null) {
                        mAdManager.G();
                    }
                } catch (IllegalStateException e) {
                    String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
                    Intrinsics.checkNotNullExpressionValue(strAccess$getTAG$cp, "access$getTAG$cp(...)");
                    AbstractC2228h7.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
                    H1 mPubListener = inMobiBanner.getMPubListener();
                    if (mPubListener != null) {
                        mPubListener.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public InMobiBanner(@org.jetbrains.annotations.NotNull android.content.Context r14, @org.jetbrains.annotations.NotNull android.util.AttributeSet r15) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.InMobiBanner.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Deprecated(message = "Preload Flow is deprecated. Use load() instead")
    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final boolean a(boolean z) {
        InterfaceC2513z5 interfaceC2513z5P;
        InterfaceC2513z5 interfaceC2513z5P2;
        R1 r1 = this.mAdManager;
        if (r1 != null && (interfaceC2513z5P2 = r1.p()) != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P2).c("InMobiBanner", "checkStateAndLogError");
        }
        if (!z || this.mPubListener != null) {
            return true;
        }
        R1 r12 = this.mAdManager;
        if (r12 == null || (interfaceC2513z5P = r12.p()) == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        ((A5) interfaceC2513z5P).b("InMobiBanner", "Listener supplied is null, Ignoring your call.");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Deprecated(message = "Use [InMobiSdk.getToken] instead")
    public final void getSignals() {
        InterfaceC2513z5 interfaceC2513z5P;
        if (a(true)) {
            if (!a("getSignals()")) {
                this.e.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
                return;
            }
            R1 r1 = this.mAdManager;
            if (r1 == null || !r1.D()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                a(context, "getToken");
            }
            R1 r12 = this.mAdManager;
            if (r12 != null && (interfaceC2513z5P = r12.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P).a("InMobiBanner", "getSignals");
            }
            setEnableAutoRefresh(false);
            R1 r13 = this.mAdManager;
            if (r13 != null) {
                r13.a(this.e);
            }
        }
    }

    public final void load(@Nullable byte[] response) {
        R1 r1;
        R1 r12;
        if (a(false)) {
            this.mPubSettings.e = "AB";
            if (getLayoutParams() != null) {
                this.i = B2.b(getLayoutParams().width / U3.b());
                this.j = B2.b(getLayoutParams().height / U3.b());
            }
            R1 r13 = this.mAdManager;
            if (r13 == null || !r13.D() || ((r1 = this.mAdManager) != null && r1.D() && (r12 = this.mAdManager) != null && r12.q() == 0)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                a(context, "banner");
            }
            R1 r14 = this.mAdManager;
            if (r14 != null) {
                r14.w();
            }
            a("load(byte[])", new d(this, response));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public static final boolean access$checkForRefreshRate(InMobiBanner inMobiBanner) {
        R1 r1;
        long j = inMobiBanner.l;
        if (j != 0 && (r1 = inMobiBanner.mAdManager) != null && !r1.a(j)) {
            return false;
        }
        inMobiBanner.l = SystemClock.elapsedRealtime();
        return true;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiBanner";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFrameSizeString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append('x');
        sb.append(this.j);
        return sb.toString();
    }

    public final boolean b() {
        return this.i > 0 && this.j > 0;
    }

    public final void disableHardwareAcceleration() {
        this.mPubSettings.d = true;
    }

    @NotNull
    /* JADX INFO: renamed from: getAudioStatusInternal$media_release, reason: from getter */
    public final D1 getAudioStatusInternal() {
        return this.audioStatusInternal;
    }

    @Nullable
    /* JADX INFO: renamed from: getMAdManager$media_release, reason: from getter */
    public final R1 getMAdManager() {
        return this.mAdManager;
    }

    @Nullable
    /* JADX INFO: renamed from: getMAudioListener$media_release, reason: from getter */
    public final AudioListener getMAudioListener() {
        return this.mAudioListener;
    }

    @Nullable
    /* JADX INFO: renamed from: getMPubListener$media_release, reason: from getter */
    public final H1 getMPubListener() {
        return this.mPubListener;
    }

    @NotNull
    /* JADX INFO: renamed from: getMPubSettings$media_release, reason: from getter */
    public final Wa getMPubSettings() {
        return this.mPubSettings;
    }

    public final long getPlacementId() {
        return this.mPubSettings.a;
    }

    @NotNull
    public final PreloadManager getPreloadManager() {
        return this.o;
    }

    public final boolean isAudioAd() {
        R1 r1 = this.mAdManager;
        if (r1 != null) {
            return r1.C();
        }
        return false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        InterfaceC2513z5 interfaceC2513z5P;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        try {
            super.onVisibilityChanged(changedView, visibility);
            if (visibility == 0) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            R1 r1 = this.mAdManager;
            if (r1 == null || (interfaceC2513z5P = r1.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "InMobiBanner$1.onVisibilityChanged() handler threw unexpected error: ", e);
        }
    }

    public final void pause() {
        InterfaceC2513z5 interfaceC2513z5P;
        R1 r1;
        try {
            if (this.m != null || (r1 = this.mAdManager) == null) {
                return;
            }
            r1.E();
        } catch (Exception e) {
            R1 r12 = this.mAdManager;
            if (r12 == null || (interfaceC2513z5P = r12.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "SDK encountered unexpected error in pausing ad; ", e);
        }
    }

    public final void refreshBanner$media_release() {
        a(this.e, "NonAB", true);
    }

    public final void resume() {
        InterfaceC2513z5 interfaceC2513z5P;
        R1 r1;
        try {
            if (this.m != null || (r1 = this.mAdManager) == null) {
                return;
            }
            r1.H();
        } catch (Exception e) {
            R1 r12 = this.mAdManager;
            if (r12 == null || (interfaceC2513z5P = r12.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "SDK encountered unexpected error in resuming ad; ", e);
        }
    }

    public final void setAnimationType(@NotNull AnimationType animationType) {
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        this.k = animationType;
    }

    public final void setAudioListener(@NotNull AudioListener audioListener) {
        Intrinsics.checkNotNullParameter(audioListener, "audioListener");
        this.mAudioListener = audioListener;
        D1 item = this.audioStatusInternal;
        if (item == D1.d || audioListener == null) {
            return;
        }
        D1.b.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        int iOrdinal = item.ordinal();
        audioListener.onAudioStatusChanged(this, iOrdinal != 1 ? iOrdinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED : AudioStatus.PLAYING);
    }

    public final void setAudioStatusInternal$media_release(@NotNull D1 d1) {
        Intrinsics.checkNotNullParameter(d1, "<set-?>");
        this.audioStatusInternal = d1;
    }

    public final void setBannerSize(@IntRange(from = 1) int widthInDp, @IntRange(from = 1) int heightInDp) {
        this.i = widthInDp;
        this.j = heightInDp;
    }

    public final void setContentUrl(@NotNull String contentUrl) {
        Intrinsics.checkNotNullParameter(contentUrl, "contentUrl");
        this.mPubSettings.f = contentUrl;
    }

    public final void setEnableAutoRefresh(boolean enabled) {
        InterfaceC2513z5 interfaceC2513z5P;
        try {
            if (this.g == enabled) {
                return;
            }
            this.g = enabled;
            if (enabled) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            R1 r1 = this.mAdManager;
            if (r1 == null || (interfaceC2513z5P = r1.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "Setting up auto-refresh failed with unexpected error: ", e);
        }
    }

    public final void setExtras(@Nullable Map<String, String> extras) {
        if (extras != null) {
            Vc.a(extras.get("tp"));
            Vc.b(extras.get("tp-v"));
        }
        this.mPubSettings.c = extras;
    }

    public final void setKeywords(@Nullable String keywords) {
        this.mPubSettings.b = keywords;
    }

    public final void setListener(@NotNull BannerAdEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mPubListener = new I1(listener);
    }

    public final void setMAdManager$media_release(@Nullable R1 r1) {
        this.mAdManager = r1;
    }

    public final void setMAudioListener$media_release(@Nullable AudioListener audioListener) {
        this.mAudioListener = audioListener;
    }

    public final void setMPubListener$media_release(@Nullable H1 h1) {
        this.mPubListener = h1;
    }

    public final void setRefreshInterval(int refreshInterval) {
        InterfaceC2513z5 interfaceC2513z5P;
        try {
            this.mPubSettings.e = "NonAB";
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            a(context, "banner");
            R1 r1 = this.mAdManager;
            this.f = r1 != null ? r1.a(refreshInterval, this.f) : 0;
        } catch (Exception e) {
            R1 r12 = this.mAdManager;
            if (r12 == null || (interfaceC2513z5P = r12.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "Setting refresh interval failed with unexpected error: ", e);
        }
    }

    public final void setWatermarkData(@NotNull WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        R1 r1 = this.mAdManager;
        if (r1 != null) {
            r1.a(watermarkData);
        }
    }

    @UiThread
    public final void swapAdUnitsAndDisplayAd$media_release() {
        InterfaceC2513z5 interfaceC2513z5P;
        R1 r1 = this.mAdManager;
        if (r1 != null) {
            r1.K();
        }
        try {
            Animation animationA = b.a(this.k, getWidth(), getHeight());
            R1 r12 = this.mAdManager;
            if (r12 != null) {
                r12.a(this);
            }
            if (animationA != null) {
                startAnimation(animationA);
            }
        } catch (Exception e) {
            R1 r13 = this.mAdManager;
            if (r13 == null || (interfaceC2513z5P = r13.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "Unexpected error while displaying Banner Ad : ", e);
        }
    }

    @UiThread
    public final void destroy() {
        a();
        removeAllViews();
        R1 r1 = this.mAdManager;
        if (r1 != null) {
            r1.z();
        }
        this.mPubListener = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        InterfaceC2513z5 interfaceC2513z5P;
        try {
            super.onAttachedToWindow();
            R1 r1 = this.mAdManager;
            if (r1 != null) {
                r1.F();
            }
            if (getLayoutParams() != null) {
                this.i = B2.b(getLayoutParams().width / U3.b());
                this.j = B2.b(getLayoutParams().height / U3.b());
            }
            if (!b()) {
                setupBannerSizeObserver();
            }
            scheduleRefresh$media_release();
            if (Build.VERSION.SDK_INT >= 29) {
                V3 v3 = U3.a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                Intrinsics.checkNotNullExpressionValue(rootWindowInsets, "getRootWindowInsets(...)");
                U3.a(rootWindowInsets, context);
            }
        } catch (Exception e) {
            R1 r12 = this.mAdManager;
            if (r12 != null && (interfaceC2513z5P = r12.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P).a("InMobiBanner", "InMobiBanner#onAttachedToWindow() handler threw unexpected error: ", e);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        InterfaceC2513z5 interfaceC2513z5P;
        try {
            super.onDetachedFromWindow();
            a();
            R1 r1 = this.mAdManager;
            if (r1 != null) {
                r1.L();
            }
        } catch (Exception e) {
            R1 r12 = this.mAdManager;
            if (r12 != null && (interfaceC2513z5P = r12.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P).a("InMobiBanner", "InMobiBanner.onDetachedFromWindow() handler threw unexpected error: ", e);
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        InterfaceC2513z5 interfaceC2513z5P;
        try {
            super.onWindowFocusChanged(hasWindowFocus);
            if (hasWindowFocus) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            R1 r1 = this.mAdManager;
            if (r1 != null && (interfaceC2513z5P = r1.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P).a("InMobiBanner", "InMobiBanner$1.onWindowFocusChanged() handler threw unexpected error: ", e);
            }
        }
    }

    public final void scheduleRefresh$media_release() {
        P1 p1;
        if (isShown() && hasWindowFocus()) {
            P1 p12 = this.h;
            if (p12 != null) {
                p12.removeMessages(1);
            }
            R1 r1 = this.mAdManager;
            if (r1 != null && r1.y() && this.g && (p1 = this.h) != null) {
                p1.sendEmptyMessageDelayed(1, this.f * 1000);
            }
        }
    }

    public final void setupBannerSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC2433u5(this));
    }

    public final void a(PublisherCallbacks publisherCallbacks, String str, boolean z) {
        InterfaceC2513z5 interfaceC2513z5P;
        InterfaceC2513z5 interfaceC2513z5P2;
        InterfaceC2513z5 interfaceC2513z5P3;
        InterfaceC2513z5 interfaceC2513z5P4;
        InterfaceC2513z5 interfaceC2513z5P5;
        try {
            this.mPubSettings.e = str;
            R1 r1 = this.mAdManager;
            if (r1 != null && r1.B()) {
                R1 r12 = this.mAdManager;
                if (r12 != null) {
                    r12.w();
                }
                R1 r13 = this.mAdManager;
                if (r13 != null && (interfaceC2513z5P5 = r13.p()) != null) {
                    Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                    ((A5) interfaceC2513z5P5).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
                }
                R1 r14 = this.mAdManager;
                if (r14 != null && (interfaceC2513z5P4 = r14.p()) != null) {
                    Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                    ((A5) interfaceC2513z5P4).b("InMobiBanner", "load already in progress");
                }
                R1 r15 = this.mAdManager;
                if (r15 != null) {
                    r15.b((short) 2169);
                }
                H1 h1 = this.mPubListener;
                if (h1 != null) {
                    h1.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                }
                R1 r16 = this.mAdManager;
                if (r16 != null && (interfaceC2513z5P3 = r16.p()) != null) {
                    Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                    ((A5) interfaceC2513z5P3).b("InMobiBanner", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                }
                AbstractC2228h7.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            a(context, "banner");
            R1 r17 = this.mAdManager;
            if (r17 != null) {
                r17.w();
            }
            R1 r18 = this.mAdManager;
            if (r18 != null && (interfaceC2513z5P2 = r18.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P2).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
            }
            a(a.r.v, new C2417t5(this, publisherCallbacks, z));
        } catch (Exception e) {
            R1 r19 = this.mAdManager;
            if (r19 != null) {
                r19.a((short) 2172);
            }
            H1 h12 = this.mPubListener;
            if (h12 != null) {
                h12.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            R1 r110 = this.mAdManager;
            if (r110 == null || (interfaceC2513z5P = r110.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "Load failed with unexpected error: ", e);
        }
    }

    @UiThread
    public final void load() {
        if (a(false)) {
            a(this.e, "NonAB", false);
        }
    }

    @UiThread
    public final void load(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (a(false)) {
            this.m = context instanceof Activity ? new WeakReference(context) : null;
            a(this.e, "NonAB", false);
        }
    }

    public final void a(String str, final Function0 function0) {
        InterfaceC2513z5 interfaceC2513z5P;
        InterfaceC2513z5 interfaceC2513z5P2;
        R1 r1 = this.mAdManager;
        if (r1 != null && (interfaceC2513z5P2 = r1.p()) != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P2).c("InMobiBanner", "validateSizeAndLoad");
        }
        if (!a(str)) {
            R1 r12 = this.mAdManager;
            if (r12 != null && (interfaceC2513z5P = r12.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P).b("InMobiBanner", "invalid banner size. fail.");
            }
            R1 r13 = this.mAdManager;
            if (r13 != null) {
                r13.a((short) 2170);
            }
            H1 h1 = this.mPubListener;
            if (h1 != null) {
                h1.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
                return;
            }
            return;
        }
        if (!b()) {
            Md.a(new Runnable() { // from class: ilii.l丨Li1LL
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiBanner.a(this.f15813ill, function0);
                }
            }, 200L);
        } else {
            function0.invoke();
        }
    }

    public static final void a(InMobiBanner this$0, Function0 onSuccess) {
        InterfaceC2513z5 interfaceC2513z5P;
        InterfaceC2513z5 interfaceC2513z5P2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onSuccess, "$onSuccess");
        try {
            if (this$0.b()) {
                onSuccess.invoke();
                return;
            }
            R1 r1 = this$0.mAdManager;
            if (r1 != null && (interfaceC2513z5P2 = r1.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P2).b("InMobiBanner", "The height or width of the banner can not be determined");
            }
            R1 r12 = this$0.mAdManager;
            if (r12 != null) {
                r12.a((short) 2171);
            }
            H1 h1 = this$0.mPubListener;
            if (h1 != null) {
                h1.a(this$0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        } catch (Exception e) {
            R1 r13 = this$0.mAdManager;
            if (r13 != null) {
                r13.a((short) 2172);
            }
            H1 h12 = this$0.mPubListener;
            if (h12 != null) {
                h12.a(this$0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            R1 r14 = this$0.mAdManager;
            if (r14 == null || (interfaceC2513z5P = r14.p()) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).a("InMobiBanner", "InMobiBanner$4.run() threw unexpected error: ", e);
        }
    }

    public final boolean a(String str) {
        InterfaceC2513z5 interfaceC2513z5P;
        InterfaceC2513z5 interfaceC2513z5P2;
        if (b()) {
            return true;
        }
        if (getLayoutParams() == null) {
            R1 r1 = this.mAdManager;
            if (r1 != null && (interfaceC2513z5P2 = r1.p()) != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
                ((A5) interfaceC2513z5P2).b("InMobiBanner", "The layout params of the banner must be set before calling " + str + " or call setBannerSize(int widthInDp, int heightInDp) before " + str);
            }
            return false;
        }
        if (getLayoutParams().width != -2 && getLayoutParams().height != -2) {
            if (getLayoutParams() == null) {
                return true;
            }
            this.i = B2.b(getLayoutParams().width / U3.b());
            this.j = B2.b(getLayoutParams().height / U3.b());
            return true;
        }
        R1 r12 = this.mAdManager;
        if (r12 != null && (interfaceC2513z5P = r12.p()) != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
            ((A5) interfaceC2513z5P).b("InMobiBanner", "The height or width of a Banner ad can't be WRAP_CONTENT or call setBannerSize(int widthInDp, int heightInDp) before ".concat(str));
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiBanner(@NotNull Context context, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.audioStatusInternal = D1.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        Wa wa = new Wa();
        this.mPubSettings = wa;
        this.o = new e(this);
        if (Uc.q()) {
            if (context instanceof Activity) {
                this.m = new WeakReference(context);
            }
            this.mAdManager = new R1();
            wa.a = j;
            a(context, "banner");
            R1 r1 = this.mAdManager;
            this.f = r1 != null ? r1.A() : 0;
            this.h = new P1(this);
            return;
        }
        Intrinsics.checkNotNullExpressionValue("InMobiBanner", "TAG");
        throw new SdkNotInitializedException("InMobiBanner");
    }

    public final void a(Context context, String str) {
        int iA;
        R1 r1 = this.mAdManager;
        if (r1 != null) {
            r1.a(context, this.mPubSettings, getFrameSizeString(), str);
        }
        R1 r12 = this.mAdManager;
        if (r12 != null) {
            int i = this.f;
            iA = r12.a(i, i);
        } else {
            iA = 0;
        }
        this.f = iA;
    }

    public final void a() {
        P1 p1 = this.h;
        if (p1 != null) {
            p1.removeMessages(1);
        }
    }
}
