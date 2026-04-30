package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CallSuper;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.AbstractC2474we;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.we, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2474we extends F0 {

    @NotNull
    public static final C2458ve h = new C2458ve();
    private static final String i = "we";

    @NotNull
    public static final String j = "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ";

    @NotNull
    public static final String k = "Ad show is already called. Please wait for the the ad to be shown.";

    @NotNull
    public static final String l = "preload() and load() cannot be called on the same instance, please use a different instance.";

    @NotNull
    public static final String m = "Please make an ad request first in order to start loading the ad.";

    @NotNull
    public static final String n = "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ";
    private byte a;

    @Nullable
    private Boolean b;

    @Nullable
    private PublisherCallbacks c;

    @NotNull
    private final Handler d = new Handler(Looper.getMainLooper());

    @Nullable
    private AdMetaInfo e;

    @Nullable
    private InterfaceC2513z5 f;

    @Nullable
    private WatermarkData g;

    public static /* synthetic */ void r() {
    }

    public final void a(byte b) {
        this.a = b;
    }

    public final void b(@Nullable PublisherCallbacks publisherCallbacks) {
        this.c = publisherCallbacks;
    }

    @Override // com.inmobi.media.F0
    public void c(AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdLoadSucceeded " + this);
        }
        this.e = info;
        S0 s0J = j();
        if (s0J != null) {
            s0J.b((byte) 1);
        }
    }

    public abstract S0 j();

    public final void a(@Nullable Boolean bool) {
        this.b = bool;
    }

    public final void b(@Nullable WatermarkData watermarkData) {
        this.g = watermarkData;
    }

    public final void d(@Nullable AdMetaInfo adMetaInfo) {
        this.e = adMetaInfo;
    }

    @Override // com.inmobi.media.F0
    public void e() {
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdWillShow " + this);
        }
        byte b = this.a;
        if (b == 4 || b == 5) {
            return;
        }
        this.d.post(new Runnable() { // from class: i丨l.丨1丨LI
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.b(this.f16471ill);
            }
        });
        InterfaceC2513z5 interfaceC2513z52 = this.f;
        if (interfaceC2513z52 != null) {
            String TAG2 = i;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).d(TAG2, "AdManager state - WILL_DISPLAY");
        }
        this.a = (byte) 4;
    }

    @Override // com.inmobi.media.F0
    public void h() {
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onUserLeftApplication " + this);
        }
        this.d.post(new Runnable() { // from class: i丨l.LlLL
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.c(this.f16265ill);
            }
        });
    }

    @NotNull
    public final JSONObject k() {
        JSONObject bidInfo;
        AdMetaInfo adMetaInfo = this.e;
        return (adMetaInfo == null || (bidInfo = adMetaInfo.getBidInfo()) == null) ? new JSONObject() : bidInfo;
    }

    @Nullable
    public final PublisherCallbacks l() {
        return this.c;
    }

    @NotNull
    public final String m() {
        String creativeID;
        AdMetaInfo adMetaInfo = this.e;
        return (adMetaInfo == null || (creativeID = adMetaInfo.getCreativeID()) == null) ? "" : creativeID;
    }

    @Nullable
    public final AdMetaInfo n() {
        return this.e;
    }

    @Nullable
    public final InterfaceC2513z5 p() {
        return this.f;
    }

    public final byte q() {
        return this.a;
    }

    @NotNull
    public final Handler s() {
        return this.d;
    }

    @Nullable
    public final WatermarkData t() {
        return this.g;
    }

    @Nullable
    public final Boolean u() {
        return this.b;
    }

    public final boolean v() {
        PublisherCallbacks publisherCallbacks = this.c;
        return publisherCallbacks != null && publisherCallbacks.getType() == 1;
    }

    public void w() {
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "submitAdLoadCalled " + this);
        }
        S0 s0J = j();
        if (s0J != null) {
            s0J.t0();
        }
    }

    public final void a(@Nullable InterfaceC2513z5 interfaceC2513z5) {
        this.f = interfaceC2513z5;
    }

    public final void b(@Nullable final S0 s0, @NotNull final InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onLoadFailure " + this);
        }
        InterfaceC2513z5 interfaceC2513z52 = this.f;
        if (interfaceC2513z52 != null) {
            String TAG2 = i;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).d(TAG2, "AdManager state - LOAD_FAILED");
        }
        this.a = (byte) 3;
        this.d.post(new Runnable() { // from class: i丨l.LL1IL丨ll
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(s0, this, status);
            }
        });
    }

    public final byte o() {
        if (v()) {
            return (byte) 2;
        }
        return (byte) 1;
    }

    public static final void a(S0 s0, AbstractC2474we this$0, InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(status, "$status");
        if (s0 != null) {
            s0.b((byte) 1);
        }
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onAdLoadFailed");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadFailed(status);
        }
        InterfaceC2513z5 interfaceC2513z52 = this$0.f;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a();
        }
    }

    public static final void c(AbstractC2474we this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onUserLeftApplication");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onUserLeftApplication();
        }
    }

    @Override // com.inmobi.media.F0
    public void b(AdMetaInfo info) {
        S0 s0J;
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdFetchSuccess " + this);
        }
        InterfaceC2513z5 interfaceC2513z52 = this.f;
        if (interfaceC2513z52 != null) {
            String TAG2 = i;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).d(TAG2, "AdManager state - FETCHED");
        }
        this.a = (byte) 7;
        if (!v() || (s0J = j()) == null) {
            return;
        }
        s0J.b((byte) 2);
    }

    @Override // com.inmobi.media.F0
    public void a(@NotNull final InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdFetchFailed " + this);
        }
        this.a = (byte) 3;
        this.d.post(new Runnable() { // from class: i丨l.丨1II1L
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(this.f16459ill, status);
            }
        });
    }

    public static final void a(AbstractC2474we this$0, InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(status, "$status");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onAdFetchFailed");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchFailed(status);
        }
        InterfaceC2513z5 interfaceC2513z52 = this$0.f;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a();
        }
    }

    public static final void b(AbstractC2474we this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onAdWillShow");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdWillDisplay();
        }
    }

    @Override // com.inmobi.media.F0
    @CallSuper
    public void a(@NotNull final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdDisplayed " + this);
        }
        if (this.a != 5) {
            this.e = info;
            this.d.post(new Runnable() { // from class: i丨l.丨I1丨丨II1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC2474we.a(this.f16473ill, info);
                }
            });
            InterfaceC2513z5 interfaceC2513z52 = this.f;
            if (interfaceC2513z52 != null) {
                String TAG2 = i;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).d(TAG2, "AdManager state - DISPLAYED");
            }
            this.a = (byte) 5;
        }
    }

    @Override // com.inmobi.media.F0
    public void b(@NotNull final Map<Object, ? extends Object> rewards) {
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdRewardActionCompleted " + this);
        }
        this.d.post(new Runnable() { // from class: i丨l.丨lIL丨
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.b(this.f16515ill, rewards);
            }
        });
    }

    public static final void b(AbstractC2474we this$0, Map rewards) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(rewards, "$rewards");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onRewardsUnlocked");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRewardsUnlocked(rewards);
        }
    }

    @Override // com.inmobi.media.F0
    public void b(@NotNull final InMobiAdRequestStatus reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onRequestCreationFailed " + this);
        }
        this.d.post(new Runnable() { // from class: i丨l.i丨1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.b(this.f16366ill, reason);
            }
        });
    }

    public static final void a(AbstractC2474we this$0, AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onAdDisplayed");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayed(info);
        }
    }

    public static final void b(AbstractC2474we this$0, InMobiAdRequestStatus reason) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(reason, "$reason");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onRequestPayloadCreationFailed");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreationFailed(reason);
        }
        InterfaceC2513z5 interfaceC2513z52 = this$0.f;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a();
        }
    }

    @Override // com.inmobi.media.F0
    public void a(@Nullable S0 s0, @NotNull InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdLoadFailed " + this);
        }
        b(s0, status);
    }

    @Override // com.inmobi.media.F0
    public void b() {
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdDismissed " + this);
        }
        this.d.post(new Runnable() { // from class: i丨l.Lli1丨l
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(this.f16268ill);
            }
        });
        InterfaceC2513z5 interfaceC2513z52 = this.f;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a();
        }
    }

    @Override // com.inmobi.media.F0
    public void a(@NotNull final Map<Object, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdInteraction " + this);
        }
        this.d.post(new Runnable() { // from class: i丨l.L丨llI
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(this.f16273ill, params);
            }
        });
    }

    public static final void a(AbstractC2474we this$0, Map params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onAdClicked");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdClicked(params);
        }
    }

    public final void a(@NotNull PublisherCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "getSignals " + this);
        }
        if (j() != null) {
            S0 s0J = j();
            if (s0J != null) {
                s0J.y0();
            }
            this.c = callbacks;
            S0 s0J2 = j();
            if (s0J2 != null) {
                s0J2.P();
            }
        }
    }

    public void a(@Nullable byte[] bArr, @NotNull PublisherCallbacks callbacks) {
        S0 s0J;
        S0 s0J2;
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "load " + this);
        }
        if (Intrinsics.areEqual(this.b, Boolean.TRUE)) {
            AbstractC2228h7.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            InterfaceC2513z5 interfaceC2513z52 = this.f;
            if (interfaceC2513z52 != null) {
                String TAG2 = i;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "Cannot call load(byte[]) API after load() API is called");
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            S0 s0J3 = j();
            if (s0J3 != null) {
                s0J3.a((short) 2140);
                return;
            }
            return;
        }
        this.b = Boolean.FALSE;
        this.a = (byte) 1;
        InterfaceC2513z5 interfaceC2513z53 = this.f;
        if (interfaceC2513z53 != null && (s0J2 = j()) != null) {
            s0J2.a(interfaceC2513z53);
        }
        if (j() == null || (s0J = j()) == null || !s0J.e((byte) 1)) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.f;
        if (interfaceC2513z54 != null) {
            String TAG3 = i;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            ((A5) interfaceC2513z54).a(TAG3, "load starting. Started INTERNAL_LOAD_TIMER");
        }
        this.c = callbacks;
        S0 s0J4 = j();
        if (s0J4 != null) {
            s0J4.a(bArr);
        }
    }

    @Override // com.inmobi.media.F0
    public void a(@NotNull final byte[] request) {
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onRequestCreated " + this);
        }
        this.d.post(new Runnable() { // from class: i丨l.i11lLl
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(this.f16279ill, request);
            }
        });
    }

    public static final void a(AbstractC2474we this$0, byte[] request) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onRequestPayloadCreated");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreated(request);
        }
        InterfaceC2513z5 interfaceC2513z52 = this$0.f;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a();
        }
    }

    public void a(@NotNull WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String str = i;
            StringBuilder sbA = H6.a(str, "TAG", "setWatermark - ");
            sbA.append(watermarkData.getWatermarkBase64EncodedString());
            ((A5) interfaceC2513z5).c(str, sbA.toString());
        }
        this.g = watermarkData;
    }

    public final boolean a(@NotNull String tag, @NotNull String placementString, @Nullable PublisherCallbacks publisherCallbacks) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(placementString, "placementString");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c(tag, "canProceedToLoad " + this);
        }
        PublisherCallbacks publisherCallbacks2 = this.c;
        if (publisherCallbacks2 != null && publisherCallbacks != null && publisherCallbacks2.getType() != publisherCallbacks.getType()) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            AbstractC2228h7.a((byte) 1, TAG, l);
            InterfaceC2513z5 interfaceC2513z52 = this.f;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b(tag, l);
            }
            S0 s0J = j();
            if (s0J != null) {
                s0J.a((short) 2005);
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            return false;
        }
        byte b = this.a;
        if (b == 8) {
            AbstractC2228h7.a((byte) 1, tag, n + placementString);
            InterfaceC2513z5 interfaceC2513z53 = this.f;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).b(tag, AbstractC2221h0.a(n, placementString));
            }
            S0 s0J2 = j();
            if (s0J2 != null) {
                s0J2.a((short) 2002);
            }
        } else if (b == 1) {
            AbstractC2228h7.a((byte) 1, tag, n + placementString);
            InterfaceC2513z5 interfaceC2513z54 = this.f;
            if (interfaceC2513z54 != null) {
                ((A5) interfaceC2513z54).b(tag, AbstractC2221h0.a(n, placementString));
            }
            S0 s0J3 = j();
            if (s0J3 != null) {
                s0J3.a((short) 2001);
            }
        } else {
            if (b != 5) {
                return true;
            }
            AbstractC2228h7.a((byte) 1, tag, j + placementString);
            InterfaceC2513z5 interfaceC2513z55 = this.f;
            if (interfaceC2513z55 != null) {
                ((A5) interfaceC2513z55).b(tag, AbstractC2221h0.a(j, placementString));
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
            S0 s0J4 = j();
            if (s0J4 != null) {
                s0J4.b((short) 2003);
            }
        }
        return false;
    }

    public final boolean a(@NotNull String tag, @NotNull String placementString) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(placementString, "placementString");
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "canRender " + this);
        }
        byte b = this.a;
        if (b == 1) {
            AbstractC2228h7.a((byte) 1, tag, n + placementString);
            InterfaceC2513z5 interfaceC2513z52 = this.f;
            if (interfaceC2513z52 != null) {
                String TAG2 = i;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).b(TAG2, "adload in progress");
            }
            S0 s0J = j();
            if (s0J != null) {
                s0J.b((short) 2129);
            }
        } else {
            if (b != 8) {
                if (b != 5) {
                    if (b == 7) {
                        return true;
                    }
                    InterfaceC2513z5 interfaceC2513z53 = this.f;
                    if (interfaceC2513z53 != null) {
                        String TAG3 = i;
                        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                        ((A5) interfaceC2513z53).b(TAG3, "ad in illegal state");
                    }
                    S0 s0J2 = j();
                    if (s0J2 != null) {
                        s0J2.b((short) 2165);
                    }
                    S0 s0J3 = j();
                    if (s0J3 != null) {
                        s0J3.m0();
                    }
                    b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    throw new IllegalStateException(m);
                }
                AbstractC2228h7.a((byte) 1, tag, j + placementString);
                InterfaceC2513z5 interfaceC2513z54 = this.f;
                if (interfaceC2513z54 != null) {
                    String TAG4 = i;
                    Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                    ((A5) interfaceC2513z54).b(TAG4, "ad active before renderAd");
                }
                S0 s0J4 = j();
                if (s0J4 != null) {
                    s0J4.b((short) 2130);
                }
                S0 s0J5 = j();
                if (s0J5 != null) {
                    s0J5.m0();
                }
                b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                return false;
            }
            AbstractC2228h7.a((byte) 1, tag, n + placementString);
            InterfaceC2513z5 interfaceC2513z55 = this.f;
            if (interfaceC2513z55 != null) {
                String TAG5 = i;
                Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                ((A5) interfaceC2513z55).b(TAG5, "ad loading into view is in progress");
            }
            S0 s0J6 = j();
            if (s0J6 != null) {
                s0J6.b((short) 2164);
            }
        }
        return false;
    }

    public static final void a(AbstractC2474we this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this$0.f;
        if (interfaceC2513z52 != null) {
            String TAG2 = i;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).b(TAG2, "callback is null");
        }
    }

    @Override // com.inmobi.media.F0
    public void a(@Nullable final Yd yd) {
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onAdImpression " + this);
        }
        this.d.post(new Runnable() { // from class: i丨l.i1IL
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(this.f16281ill, yd);
            }
        });
    }

    public static final void a(AbstractC2474we this$0, Yd yd) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.c == null) {
            InterfaceC2513z5 interfaceC2513z5 = this$0.f;
            if (interfaceC2513z5 != null) {
                String TAG = i;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).b(TAG, "callback is null");
            }
            if (yd != null) {
                yd.c();
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this$0.f;
        if (interfaceC2513z52 != null) {
            String TAG2 = i;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "callback - onAdImpression");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdImpression(yd);
        }
    }

    @Override // com.inmobi.media.F0
    public void a(@NotNull final D1 audioStatusInternal) {
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        this.d.post(new Runnable() { // from class: i丨l.Li1丨11
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(this.f16249ill, audioStatusInternal);
            }
        });
    }

    public static final void a(AbstractC2474we this$0, D1 audioStatusInternal) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(audioStatusInternal, "$audioStatusInternal");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String str = i;
            StringBuilder sbA = H6.a(str, "TAG", "callback - onAudioStatusChanged - ");
            sbA.append(audioStatusInternal.a);
            ((A5) interfaceC2513z5).a(str, sbA.toString());
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAudioStatusChanged(audioStatusInternal);
        }
    }

    @Override // com.inmobi.media.F0
    public void a(@NotNull final String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.d.post(new Runnable() { // from class: i丨l.lILIiLL
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2474we.a(this.f16405ill, log);
            }
        });
    }

    public static final void a(AbstractC2474we this$0, String log) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(log, "$log");
        InterfaceC2513z5 interfaceC2513z5 = this$0.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "callback - onImraidLog");
        }
        PublisherCallbacks publisherCallbacks = this$0.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onImraidLog(log);
        }
    }

    public void a(short s) {
        InterfaceC2513z5 interfaceC2513z5 = this.f;
        if (interfaceC2513z5 != null) {
            String TAG = i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "submitAdLoadDroppedAtSDK " + this);
        }
        S0 s0J = j();
        if (s0J != null) {
            s0J.a(s);
        }
    }
}
