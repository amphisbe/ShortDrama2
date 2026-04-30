package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.WindowInsets;
import android.widget.RelativeLayout;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.bolts.AppLinks;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.AudioAdEventListener;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.A1;
import com.inmobi.media.A5;
import com.inmobi.media.AbstractC2228h7;
import com.inmobi.media.AbstractC2354p5;
import com.inmobi.media.B2;
import com.inmobi.media.C2509z1;
import com.inmobi.media.Cb;
import com.inmobi.media.E1;
import com.inmobi.media.F1;
import com.inmobi.media.InterfaceC2513z5;
import com.inmobi.media.L3;
import com.inmobi.media.M2;
import com.inmobi.media.Md;
import com.inmobi.media.O2;
import com.inmobi.media.U3;
import com.inmobi.media.Uc;
import com.inmobi.media.V3;
import com.inmobi.media.Vc;
import com.inmobi.media.ViewTreeObserverOnGlobalLayoutListenerC2370q5;
import com.inmobi.media.Wa;
import com.inmobi.media.X;
import com.inmobi.media.Z;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import com.smartdigimkt.m6.a;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001)B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001f\u0010\rJ!\u0010#\u001a\u00020\u000b2\b\b\u0001\u0010!\u001a\u00020 2\b\b\u0001\u0010\"\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0007¢\u0006\u0004\b%\u0010\rJ\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\rJ\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\rJ\u000f\u0010(\u001a\u00020\u000bH\u0007¢\u0006\u0004\b(\u0010\rR$\u0010.\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u001cR$\u00106\u001a\u0004\u0018\u00010/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/inmobi/ads/InMobiAudio;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", AdminPermission.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", com.smartdigimkt.f3.b.v, "(Landroid/content/Context;J)V", "", a.r.v, "()V", "show", "", "", AppLinks.KEY_NAME_EXTRAS, "setExtras", "(Ljava/util/Map;)V", "keywords", "setKeywords", "(Ljava/lang/String;)V", "contentUrl", "setContentUrl", "Lcom/inmobi/ads/listeners/AudioAdEventListener;", "listener", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lcom/inmobi/ads/listeners/AudioAdEventListener;)V", "disableHardwareAcceleration", "onAttachedToWindow", "onDetachedFromWindow", "", "widthInDp", "heightInDp", "setAudioSize", "(II)V", "setupViewSizeObserver", "resume", "pause", "destroy", "a", "Lcom/inmobi/ads/listeners/AudioAdEventListener;", "getMPubListener$media_release", "()Lcom/inmobi/ads/listeners/AudioAdEventListener;", "setMPubListener$media_release", "mPubListener", "Lcom/inmobi/media/E1;", "b", "Lcom/inmobi/media/E1;", "getMAdManager$media_release", "()Lcom/inmobi/media/E1;", "setMAdManager$media_release", "(Lcom/inmobi/media/E1;)V", "mAdManager", "getFrameSizeString", "()Ljava/lang/String;", "frameSizeString", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InMobiAudio extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public AudioAdEventListener mPubListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public E1 mAdManager;
    public final WeakReference c;
    public final Wa d;
    public long e;
    public int f;
    public int g;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/inmobi/ads/InMobiAudio$a;", "Lcom/inmobi/media/A1;", "Lcom/inmobi/ads/InMobiAudio;", "audio", "<init>", "(Lcom/inmobi/ads/InMobiAudio;)V", "Lcom/inmobi/ads/AdMetaInfo;", "info", "", "onAdFetchSuccessful", "(Lcom/inmobi/ads/AdMetaInfo;)V", "Lcom/inmobi/ads/InMobiAdRequestStatus;", "status", "onAdFetchFailed", "(Lcom/inmobi/ads/InMobiAdRequestStatus;)V", "", "getType", "()B", "type", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends A1 {
        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return (byte) 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiAudio audio) {
            super(audio);
            Intrinsics.checkNotNullParameter(audio, "audio");
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(InMobiAdRequestStatus status) {
            AudioAdEventListener mPubListener;
            Intrinsics.checkNotNullParameter(status, "status");
            InMobiAudio inMobiAudio = a().get();
            if (inMobiAudio == null || (mPubListener = inMobiAudio.getMPubListener()) == null) {
                return;
            }
            mPubListener.onAdLoadFailed(inMobiAudio, status);
        }

        @Override // com.inmobi.media.A1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(AdMetaInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            super.onAdFetchSuccessful(info);
            InMobiAudio inMobiAudio = a().get();
            if (inMobiAudio == null) {
                return;
            }
            try {
                E1 mAdManager = inMobiAudio.getMAdManager();
                if (mAdManager != null) {
                    mAdManager.y();
                }
            } catch (IllegalStateException e) {
                AbstractC2228h7.a((byte) 1, "InMobiAudio", e.getMessage());
                AudioAdEventListener mPubListener = inMobiAudio.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.onAdLoadFailed(inMobiAudio, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public InMobiAudio(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.InMobiAudio.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static final void a(InMobiAudio this$0) {
        E1 e1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (this$0.b()) {
                if (!this$0.a() || (e1 = this$0.mAdManager) == null) {
                    return;
                }
                e1.b(this$0.getFrameSizeString());
                return;
            }
            AbstractC2228h7.a((byte) 1, "InMobiAudio", "The height or width of the audio ad can not be determined");
            E1 e12 = this$0.mAdManager;
            if (e12 != null) {
                e12.a((short) 108);
            }
            E1 e13 = this$0.mAdManager;
            if (e13 != null) {
                e13.a(e13.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        } catch (Exception unused) {
            E1 e14 = this$0.mAdManager;
            if (e14 != null) {
                e14.a((short) 105);
            }
            AbstractC2228h7.a((byte) 1, "InMobiAudio", "SDK encountered unexpected error while loading an ad");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private final String getFrameSizeString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f);
        sb.append('x');
        sb.append(this.g);
        return sb.toString();
    }

    public final boolean b() {
        return this.f > 0 && this.g > 0;
    }

    public final void d() {
        E1 e1;
        try {
            LinkedHashMap linkedHashMap = O2.a;
            Config configA = M2.a("ads", Uc.b(), null);
            Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            if (!((AdConfig) configA).getAudio().getIsAudioEnabled()) {
                E1 e12 = this.mAdManager;
                if (e12 != null) {
                    e12.a((short) 107);
                }
                E1 e13 = this.mAdManager;
                if (e13 != null) {
                    e13.a(e13.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.FEATURE_DISABLED));
                }
                AbstractC2228h7.a((byte) 1, "InMobi", "");
                return;
            }
            this.d.e = "NonAB";
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            a(context);
            E1 e14 = this.mAdManager;
            if (e14 != null) {
                C2509z1 c2509z1 = e14.q;
                if (c2509z1 != null ? c2509z1.E0() : false) {
                    E1 e15 = this.mAdManager;
                    if (e15 != null) {
                        InterfaceC2513z5 interfaceC2513z5P = e15.p();
                        if (interfaceC2513z5P != null) {
                            String str = F1.a;
                            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                            ((A5) interfaceC2513z5P).b(str, "submitAdLoadFailed " + e15);
                        }
                        C2509z1 c2509z12 = e15.r;
                        if (c2509z12 != null) {
                            c2509z12.b((short) 15);
                        }
                    }
                    AudioAdEventListener audioAdEventListener = this.mPubListener;
                    if (audioAdEventListener != null) {
                        audioAdEventListener.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                    }
                    AbstractC2228h7.a((byte) 1, "InMobiAudio", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                    return;
                }
            }
            if (!c()) {
                E1 e16 = this.mAdManager;
                if (e16 != null) {
                    e16.a((short) 108);
                }
                E1 e17 = this.mAdManager;
                if (e17 != null) {
                    e17.a(e17.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID));
                    return;
                }
                return;
            }
            Config configA2 = M2.a("ads", Uc.b(), null);
            Intrinsics.checkNotNull(configA2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            if (((AdConfig) configA2).getAudio().getMinDeviceVolume() > L3.a.a(Uc.d(), Uc.o())) {
                E1 e18 = this.mAdManager;
                if (e18 != null) {
                    e18.a((short) 106);
                }
                E1 e19 = this.mAdManager;
                if (e19 != null) {
                    e19.a(e19.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.DEVICE_AUDIO_LEVEL_LOW));
                    return;
                }
                return;
            }
            if (!b()) {
                Md.a(new Runnable() { // from class: ilii.I丨L
                    @Override // java.lang.Runnable
                    public final void run() {
                        InMobiAudio.a(this.f15812ill);
                    }
                }, 200L);
            } else {
                if (!a() || (e1 = this.mAdManager) == null) {
                    return;
                }
                e1.b(getFrameSizeString());
            }
        } catch (Exception unused) {
            E1 e110 = this.mAdManager;
            if (e110 != null) {
                e110.a((short) 105);
            }
            AbstractC2228h7.a((byte) 1, "InMobiAudio", "Unable to load ad; SDK encountered an unexpected error");
        }
    }

    public final void disableHardwareAcceleration() {
        this.d.d = true;
    }

    /* JADX INFO: renamed from: getMAdManager$media_release, reason: from getter */
    public final E1 getMAdManager() {
        return this.mAdManager;
    }

    /* JADX INFO: renamed from: getMPubListener$media_release, reason: from getter */
    public final AudioAdEventListener getMPubListener() {
        return this.mPubListener;
    }

    public final void load() {
        E1 e1 = this.mAdManager;
        if (e1 != null) {
            e1.w();
        }
        d();
    }

    public final void pause() {
        E1 e1;
        try {
            if (this.c != null || (e1 = this.mAdManager) == null) {
                return;
            }
            InterfaceC2513z5 interfaceC2513z5P = e1.p();
            if (interfaceC2513z5P != null) {
                String str = F1.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P).a(str, "pause " + e1);
            }
            C2509z1 c2509z1 = e1.q;
            if (c2509z1 != null) {
                c2509z1.F0();
            }
        } catch (Exception unused) {
            AbstractC2228h7.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
        }
    }

    public final void resume() {
        E1 e1;
        try {
            if (this.c != null || (e1 = this.mAdManager) == null) {
                return;
            }
            InterfaceC2513z5 interfaceC2513z5P = e1.p();
            if (interfaceC2513z5P != null) {
                String str = F1.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P).a(str, "resume " + e1);
            }
            C2509z1 c2509z1 = e1.q;
            if (c2509z1 != null) {
                c2509z1.G0();
            }
        } catch (Exception unused) {
            AbstractC2228h7.a((byte) 1, "InMobi", "Could not resume ad; SDK encountered an unexpected error");
        }
    }

    public final void setAudioSize(int widthInDp, int heightInDp) {
        this.f = widthInDp;
        this.g = heightInDp;
    }

    public final void setContentUrl(String contentUrl) {
        Intrinsics.checkNotNullParameter(contentUrl, "contentUrl");
        this.d.f = contentUrl;
    }

    public final void setExtras(Map<String, String> extras) {
        if (extras != null) {
            String str = extras.get("tp");
            if (str != null) {
                Vc.a(str);
            }
            String str2 = extras.get("tp-v");
            if (str2 != null) {
                Vc.b(str2);
            }
        }
        this.d.c = extras;
    }

    public final void setKeywords(String keywords) {
        this.d.b = keywords;
    }

    public final void setListener(AudioAdEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mPubListener = listener;
    }

    public final void setMAdManager$media_release(E1 e1) {
        this.mAdManager = e1;
    }

    public final void setMPubListener$media_release(AudioAdEventListener audioAdEventListener) {
        this.mPubListener = audioAdEventListener;
    }

    public final void show() {
        E1 e1 = this.mAdManager;
        if (e1 != null) {
            InterfaceC2513z5 interfaceC2513z5P = e1.p();
            if (interfaceC2513z5P != null) {
                String str = F1.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P).a(str, "submitAdShowCalled " + e1);
            }
            C2509z1 c2509z1 = e1.r;
            if (c2509z1 != null) {
                c2509z1.w0();
            }
        }
        E1 e12 = this.mAdManager;
        if (e12 != null) {
            e12.a(this);
        }
    }

    public final boolean c() {
        if (!b()) {
            if (getLayoutParams() == null) {
                AbstractC2228h7.a((byte) 1, "InMobiAudio", "The layout params of the audio ad view must be set before calling load or call setAudioSize(int widthInDp, int heightInDp) before load");
                return false;
            }
            if (getLayoutParams().width != -2 && getLayoutParams().height != -2) {
                if (getLayoutParams() != null) {
                    this.f = B2.b(getLayoutParams().width / U3.b());
                    this.g = B2.b(getLayoutParams().height / U3.b());
                }
            } else {
                AbstractC2228h7.a((byte) 1, "InMobiAudio", "The height or width of a Audio ad can't be WRAP_CONTENT or call setAudioSize(int widthInDp, int heightInDp) before load");
                return false;
            }
        }
        return true;
    }

    public final void destroy() {
        removeAllViews();
        E1 e1 = this.mAdManager;
        if (e1 != null) {
            InterfaceC2513z5 interfaceC2513z5P = e1.p();
            if (interfaceC2513z5P != null) {
                String str = F1.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P).a(str, "clear " + e1);
            }
            InterfaceC2513z5 interfaceC2513z5P2 = e1.p();
            if (interfaceC2513z5P2 != null) {
                String str2 = F1.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P2).c(str2, "unregisterLifecycleCallbacks " + e1);
            }
            C2509z1 c2509z1 = e1.o;
            if (c2509z1 != null) {
                c2509z1.J0();
            }
            C2509z1 c2509z12 = e1.p;
            if (c2509z12 != null) {
                c2509z12.J0();
            }
            C2509z1 c2509z13 = e1.o;
            if (c2509z13 != null) {
                c2509z13.g();
            }
            e1.o = null;
            C2509z1 c2509z14 = e1.p;
            if (c2509z14 != null) {
                c2509z14.g();
            }
            e1.p = null;
            e1.q = null;
            e1.r = null;
            e1.a((Boolean) null);
        }
        this.mPubListener = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            E1 e1 = this.mAdManager;
            if (e1 != null) {
                e1.x();
            }
            if (getLayoutParams() != null) {
                this.f = B2.b(getLayoutParams().width / U3.b());
                this.g = B2.b(getLayoutParams().height / U3.b());
            }
            if (!b()) {
                setupViewSizeObserver();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                V3 v3 = U3.a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                Intrinsics.checkNotNullExpressionValue(rootWindowInsets, "getRootWindowInsets(...)");
                U3.a(rootWindowInsets, context);
            }
        } catch (Exception unused) {
            AbstractC2228h7.a((byte) 1, "InMobiAudio", "InMobiAudio#onAttachedToWindow() handler threw unexpected error");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            E1 e1 = this.mAdManager;
            if (e1 != null) {
                InterfaceC2513z5 interfaceC2513z5P = e1.p();
                if (interfaceC2513z5P != null) {
                    String str = F1.a;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z5P).c(str, "unregisterLifecycleCallbacks " + e1);
                }
                C2509z1 c2509z1 = e1.o;
                if (c2509z1 != null) {
                    c2509z1.J0();
                }
                C2509z1 c2509z12 = e1.p;
                if (c2509z12 != null) {
                    c2509z12.J0();
                }
            }
        } catch (Exception unused) {
            AbstractC2228h7.a((byte) 1, "InMobiAudio", "InMobiAudio.onDetachedFromWindow() handler threw unexpected error");
        }
    }

    public final void setupViewSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC2370q5(this));
    }

    public final boolean a() {
        E1 e1;
        long j = this.e;
        if (j != 0 && (e1 = this.mAdManager) != null) {
            InterfaceC2513z5 interfaceC2513z5P = e1.p();
            if (interfaceC2513z5P != null) {
                String str = F1.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P).c(str, "checkForRefreshRate " + e1);
            }
            if (e1.r == null) {
                return false;
            }
            LinkedHashMap linkedHashMap = O2.a;
            int minRefreshInterval = ((AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getAudio().getMinRefreshInterval();
            if (SystemClock.elapsedRealtime() - j < minRefreshInterval * 1000) {
                e1.a((short) 2175);
                e1.b(e1.r, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + minRefreshInterval + " seconds"));
                String str2 = F1.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                StringBuilder sb = new StringBuilder("Ad cannot be refreshed before ");
                sb.append(minRefreshInterval);
                sb.append(" seconds (AdPlacement Id = ");
                C2509z1 c2509z1 = e1.r;
                sb.append(c2509z1 != null ? c2509z1.I() : null);
                sb.append(')');
                AbstractC2228h7.a((byte) 1, str2, sb.toString());
                InterfaceC2513z5 interfaceC2513z5P2 = e1.p();
                if (interfaceC2513z5P2 == null) {
                    return false;
                }
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                StringBuilder sb2 = new StringBuilder("Ad cannot be refreshed before ");
                sb2.append(minRefreshInterval);
                sb2.append(" seconds (AdPlacement Id = ");
                C2509z1 c2509z12 = e1.r;
                sb2.append(c2509z12 != null ? c2509z12.I() : null);
                sb2.append(')');
                ((A5) interfaceC2513z5P2).b(str2, sb2.toString());
                return false;
            }
        }
        this.e = SystemClock.elapsedRealtime();
        return true;
    }

    public final void a(Context context) {
        String str;
        E1 e1 = this.mAdManager;
        if (e1 != null) {
            Wa pubSettings = this.d;
            String adSize = getFrameSizeString();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pubSettings, "pubSettings");
            Intrinsics.checkNotNullParameter(adSize, "adSize");
            String str2 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            X x = new X("audio");
            Intrinsics.checkNotNullParameter(context, "context");
            if (context instanceof Activity) {
                str = "activity";
            } else {
                str = "others";
            }
            Z zA = x.d(str).a(pubSettings.a).c(pubSettings.b).a(pubSettings.c).a(adSize).a(pubSettings.d).e(pubSettings.e).b(pubSettings.f).a();
            C2509z1 c2509z1 = e1.o;
            if (c2509z1 != null && e1.p != null) {
                c2509z1.a(context, zA, e1);
                C2509z1 c2509z12 = e1.p;
                if (c2509z12 != null) {
                    c2509z12.a(context, zA, e1);
                }
            } else {
                e1.o = new C2509z1(context, zA, e1);
                e1.p = new C2509z1(context, zA, e1);
                e1.r = e1.o;
            }
            String str3 = pubSettings.e;
            if (str3 != null) {
                InterfaceC2513z5 interfaceC2513z5P = e1.p();
                if (interfaceC2513z5P != null) {
                    ((A5) interfaceC2513z5P).a();
                }
                e1.a(Cb.a("audio", str3, false));
                InterfaceC2513z5 interfaceC2513z5P2 = e1.p();
                if (interfaceC2513z5P2 != null) {
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z5P2).a(str2, "adding audioAdUnit1 to reference tracker");
                }
                C2509z1 c2509z13 = e1.o;
                Intrinsics.checkNotNull(c2509z13);
                Cb.a(c2509z13, e1.p());
                InterfaceC2513z5 interfaceC2513z5P3 = e1.p();
                if (interfaceC2513z5P3 != null) {
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z5P3).a(str2, "adding audioAdUnit2 to reference tracker");
                }
                C2509z1 c2509z14 = e1.p;
                Intrinsics.checkNotNull(c2509z14);
                Cb.a(c2509z14, e1.p());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiAudio(Context context, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a(this);
        Wa wa = new Wa();
        this.d = wa;
        if (Uc.q()) {
            if (context instanceof Activity) {
                this.c = new WeakReference(context);
            }
            this.mAdManager = new E1(aVar);
            wa.a = j;
            a(context);
            return;
        }
        throw new SdkNotInitializedException("InMobiAudio");
    }
}
