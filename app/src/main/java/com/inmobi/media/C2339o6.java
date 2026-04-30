package com.inmobi.media;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.C2339o6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J1\u0010\r\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\r\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\bJ\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b\u0013\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b\r\u0010*J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0003R*\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b2\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b\r\u00101R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010:\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0016R\u0011\u0010<\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b;\u0010\u0016¨\u0006="}, d2 = {"Lcom/inmobi/media/o6;", "Lcom/inmobi/media/we;", "<init>", "()V", "Lcom/inmobi/ads/AdMetaInfo;", "info", "", "e", "(Lcom/inmobi/ads/AdMetaInfo;)V", "", "shouldResetPubState", "", "errorCode", "a", "(ZS)V", "Lcom/inmobi/media/S0;", OutOfContextTestingActivity.AD_UNIT_KEY, "Lcom/inmobi/ads/InMobiAdRequestStatus;", "status", "c", "(Lcom/inmobi/media/S0;Lcom/inmobi/ads/InMobiAdRequestStatus;)V", "x", "()Z", "y", "Lcom/inmobi/media/Wa;", "pubSettings", "Landroid/content/Context;", AdminPermission.CONTEXT, "sendLoadCalledTelemetry", "", "logType", "(Lcom/inmobi/media/Wa;Landroid/content/Context;ZLjava/lang/String;)V", "b", "D", "d", "Lcom/inmobi/ads/controllers/PublisherCallbacks;", "callbacks", "(Lcom/inmobi/ads/controllers/PublisherCallbacks;)V", "F", com.smartdigimkt.y4.g.p, "Lcom/inmobi/ads/WatermarkData;", "watermarkData", "(Lcom/inmobi/ads/WatermarkData;)V", ExifInterface.LONGITUDE_EAST, "Lcom/inmobi/media/m6;", "o", "Lcom/inmobi/media/m6;", "z", "()Lcom/inmobi/media/m6;", "(Lcom/inmobi/media/m6;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "interstitialAdUnit", "p", "Z", "showRequested", "j", "()Lcom/inmobi/media/S0;", "C", "isInitialised", "B", "isAdInReadyState", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterstitialUnifiedAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterstitialUnifiedAdManager.kt\ncom/inmobi/ads/controllers/InterstitialUnifiedAdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
public final class C2339o6 extends AbstractC2474we {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private C2307m6 interstitialAdUnit;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean showRequested;

    @VisibleForTesting
    public static /* synthetic */ void A() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C2339o6 this$0, AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdLoadSucceeded(info);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C2339o6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDisplayFailed();
        }
        InterfaceC2513z5 interfaceC2513z5P2 = this$0.p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).a();
        }
        this$0.y();
    }

    public final void a(@Nullable C2307m6 c2307m6) {
        this.interstitialAdUnit = c2307m6;
    }

    private final void a(boolean shouldResetPubState, short errorCode) {
        C2307m6 c2307m6;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).c("InterstitialUnifiedAdManager", "onShowFailure");
        }
        if (errorCode != 0 && (c2307m6 = this.interstitialAdUnit) != null) {
            c2307m6.c(errorCode);
        }
        s().post(new Runnable() { // from class: i丨l.I丨ilL丨丨
            @Override // java.lang.Runnable
            public final void run() {
                C2339o6.c(this.f16190ill);
            }
        });
        if (shouldResetPubState) {
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).d("InterstitialUnifiedAdManager", "AdManager state - FAILED");
            }
            a((byte) 6);
            C2307m6 c2307m62 = this.interstitialAdUnit;
            if (c2307m62 != null) {
                c2307m62.g();
            }
        }
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            ((A5) interfaceC2513z5P3).a();
        }
    }

    private final void y() {
        C2307m6 c2307m6 = this.interstitialAdUnit;
        if (c2307m6 != null) {
            c2307m6.b((byte) 4);
        }
    }

    public final boolean B() {
        C2307m6 c2307m6 = this.interstitialAdUnit;
        if (c2307m6 != null && 2 == q()) {
            return c2307m6.H0();
        }
        return false;
    }

    public boolean C() {
        return this.interstitialAdUnit != null;
    }

    public final void E() {
        C2307m6 c2307m6;
        Nd ndG0;
        C2307m6 c2307m62 = this.interstitialAdUnit;
        if ((c2307m62 == null || (ndG0 = c2307m62.G0()) == null || !ndG0.b) && (c2307m6 = this.interstitialAdUnit) != null) {
            c2307m6.K0();
        }
    }

    @Override // com.inmobi.media.AbstractC2474we
    @Nullable
    public S0 j() {
        return this.interstitialAdUnit;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final C2307m6 getInterstitialAdUnit() {
        return this.interstitialAdUnit;
    }

    private final void e(final AdMetaInfo info) {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).c("InterstitialUnifiedAdManager", "onLoadSuccess");
        }
        super.c(info);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).d("InterstitialUnifiedAdManager", "AdManager state - LOADED");
        }
        a((byte) 2);
        s().post(new Runnable() { // from class: i丨l.LIii1II
            @Override // java.lang.Runnable
            public final void run() {
                C2339o6.b(this.f16214ill, info);
            }
        });
    }

    private final boolean x() {
        Z zI;
        byte bQ = q();
        if (bQ == 1) {
            InterfaceC2513z5 interfaceC2513z5P = p();
            if (interfaceC2513z5P != null) {
                ((A5) interfaceC2513z5P).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            AbstractC2228h7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(false, (short) 2147);
            return false;
        }
        if (bQ == 7) {
            AbstractC2228h7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            a(false, (short) 2168);
            return false;
        }
        if (bQ == 5) {
            if (this.interstitialAdUnit != null) {
                StringBuilder sb = new StringBuilder(AbstractC2474we.j);
                C2307m6 c2307m6 = this.interstitialAdUnit;
                Z zI2 = null;
                if (c2307m6 != null) {
                    zI = c2307m6.I();
                } else {
                    zI = null;
                }
                sb.append(zI);
                AbstractC2228h7.a((byte) 1, "InMobi", sb.toString());
                InterfaceC2513z5 interfaceC2513z5P3 = p();
                if (interfaceC2513z5P3 != null) {
                    StringBuilder sb2 = new StringBuilder(AbstractC2474we.j);
                    C2307m6 c2307m62 = this.interstitialAdUnit;
                    if (c2307m62 != null) {
                        zI2 = c2307m62.I();
                    }
                    sb2.append(zI2);
                    ((A5) interfaceC2513z5P3).b("InMobi", sb2.toString());
                }
                a(false, (short) 2148);
            }
            return false;
        }
        if (!this.showRequested) {
            return true;
        }
        C2307m6 c2307m63 = this.interstitialAdUnit;
        if (c2307m63 != null) {
            c2307m63.c((short) 2149);
        }
        AbstractC2228h7.a((byte) 1, "InMobi", AbstractC2474we.k);
        InterfaceC2513z5 interfaceC2513z5P4 = p();
        if (interfaceC2513z5P4 != null) {
            ((A5) interfaceC2513z5P4).b("InMobi", AbstractC2474we.k);
        }
        return false;
    }

    public final void D() throws IllegalStateException {
        C2220h c2220hM;
        S0 s0J;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "render");
        }
        C2307m6 c2307m6 = this.interstitialAdUnit;
        if (c2307m6 != null) {
            if (c2307m6.H0() && n() != null) {
                InterfaceC2513z5 interfaceC2513z5P2 = p();
                if (interfaceC2513z5P2 != null) {
                    ((A5) interfaceC2513z5P2).c("InterstitialUnifiedAdManager", "already in ready state");
                }
                AdMetaInfo adMetaInfoN = n();
                Intrinsics.checkNotNull(adMetaInfoN);
                e(adMetaInfoN);
                return;
            }
            if (this.showRequested) {
                InterfaceC2513z5 interfaceC2513z5P3 = p();
                if (interfaceC2513z5P3 != null) {
                    ((A5) interfaceC2513z5P3).b("InMobi", AbstractC2474we.k);
                }
                AbstractC2228h7.a((byte) 1, "InMobi", AbstractC2474we.k);
                b(this.interstitialAdUnit, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                C2307m6 c2307m62 = this.interstitialAdUnit;
                if (c2307m62 != null) {
                    c2307m62.b((short) 2128);
                    return;
                }
                return;
            }
            C2307m6 c2307m63 = this.interstitialAdUnit;
            Z zI = null;
            if (c2307m63 != null) {
                c2220hM = c2307m63.m();
            } else {
                c2220hM = null;
            }
            C2307m6 c2307m64 = this.interstitialAdUnit;
            if (c2307m64 != null) {
                zI = c2307m64.I();
            }
            boolean zA = a("InMobi", String.valueOf(zI));
            if (c2220hM == null) {
                InterfaceC2513z5 interfaceC2513z5P4 = p();
                if (interfaceC2513z5P4 != null) {
                    ((A5) interfaceC2513z5P4).b("InterstitialUnifiedAdManager", "ad is null. failure");
                }
                b(this.interstitialAdUnit, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                C2307m6 c2307m65 = this.interstitialAdUnit;
                if (c2307m65 != null) {
                    c2307m65.a((short) 2166);
                }
            }
            if (n() == null) {
                InterfaceC2513z5 interfaceC2513z5P5 = p();
                if (interfaceC2513z5P5 != null) {
                    ((A5) interfaceC2513z5P5).b("InterstitialUnifiedAdManager", "ad meta info is null. failure");
                }
                b(this.interstitialAdUnit, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                C2307m6 c2307m66 = this.interstitialAdUnit;
                if (c2307m66 != null) {
                    c2307m66.a((short) 2167);
                }
            }
            if (c2220hM != null && zA) {
                if (v() && (s0J = j()) != null) {
                    s0J.e((byte) 1);
                }
                InterfaceC2513z5 interfaceC2513z5P6 = p();
                if (interfaceC2513z5P6 != null) {
                    ((A5) interfaceC2513z5P6).d("InterstitialUnifiedAdManager", "AdManager state - LOADING_INTO_VIEW");
                }
                a((byte) 8);
                C2307m6 c2307m67 = this.interstitialAdUnit;
                if (c2307m67 != null) {
                    c2307m67.j0();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException(AbstractC2474we.m);
    }

    public final void F() {
        Nd ndG0;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "show");
        }
        C2307m6 c2307m6 = this.interstitialAdUnit;
        if (c2307m6 != null) {
            ndG0 = c2307m6.G0();
        } else {
            ndG0 = null;
        }
        if (ndG0 != null) {
            ndG0.b = true;
        }
        C2307m6 c2307m62 = this.interstitialAdUnit;
        if (c2307m62 != null) {
            c2307m62.w0();
        }
        if (x()) {
            if (!G4.a.a()) {
                if (this.interstitialAdUnit != null) {
                    a(true, (short) 2141);
                    return;
                }
                return;
            }
            C2307m6 c2307m63 = this.interstitialAdUnit;
            if (c2307m63 != null && c2307m63.e((byte) 4)) {
                this.showRequested = true;
                C2307m6 c2307m64 = this.interstitialAdUnit;
                if (c2307m64 != null) {
                    c2307m64.j(this);
                }
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void b(@NotNull final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).c("InterstitialUnifiedAdManager", "onAdFetchSuccess");
        }
        d(info);
        if (this.interstitialAdUnit == null) {
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).b("InterstitialUnifiedAdManager", "onAdFetchSuccess - adUnit is null - fail");
            }
            a((S0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            a((short) 2190);
            return;
        }
        super.b(info);
        s().post(new Runnable() { // from class: i丨l.丨LL1L11丨
            @Override // java.lang.Runnable
            public final void run() {
                C2339o6.a(this.f16492ill, info);
            }
        });
    }

    @Override // com.inmobi.media.F0
    public void d() {
        s().post(new Runnable() { // from class: i丨l.I1IL丨II1
            @Override // java.lang.Runnable
            public final void run() {
                C2339o6.b(this.f16126ill);
            }
        });
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).d("InterstitialUnifiedAdManager", "AdManager state - DISPLAY_FAILED");
        }
        a((byte) 6);
        C2307m6 c2307m6 = this.interstitialAdUnit;
        if (c2307m6 != null) {
            c2307m6.g();
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).a();
        }
    }

    @Override // com.inmobi.media.F0
    public void g() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "showTimeOut");
        }
        S0 s0J = j();
        if (s0J != null) {
            if (s0J.Q() != 6 && s0J.Q() != 7) {
                a(true, (short) 2159);
            } else {
                s0J.a(this);
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void c(@NotNull AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).c("InterstitialUnifiedAdManager", "onAdLoadSucceeded");
        }
        if (this.interstitialAdUnit == null) {
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).b("InterstitialUnifiedAdManager", "adUnit is null");
            }
            c(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        e(info);
    }

    public static /* synthetic */ void a(C2339o6 c2339o6, Wa wa, Context context, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            str = "intHtml";
        }
        c2339o6.a(wa, context, z, str);
    }

    public final void a(@NotNull Wa pubSettings, @NotNull Context context, boolean sendLoadCalledTelemetry, @NotNull String logType) {
        C2307m6 c2307m6;
        C2307m6 c2307m62;
        Intrinsics.checkNotNullParameter(pubSettings, "pubSettings");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logType, "logType");
        if (this.interstitialAdUnit == null) {
            this.interstitialAdUnit = new C2307m6(context, new X(com.safedk.android.analytics.brandsafety.m.w).a(pubSettings.a).c(pubSettings.b).a(pubSettings.c).e(pubSettings.e).b(pubSettings.f).a(), this);
        }
        if (sendLoadCalledTelemetry) {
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
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).a("InterstitialUnifiedAdManager", "Ad Unit initialised");
            }
            InterfaceC2513z5 interfaceC2513z5P3 = p();
            if (interfaceC2513z5P3 != null && (c2307m62 = this.interstitialAdUnit) != null) {
                c2307m62.a(interfaceC2513z5P3);
            }
            InterfaceC2513z5 interfaceC2513z5P4 = p();
            if (interfaceC2513z5P4 != null) {
                ((A5) interfaceC2513z5P4).a("InterstitialUnifiedAdManager", "adding interstitialAdUnit in referenceTracker");
            }
            C2307m6 c2307m63 = this.interstitialAdUnit;
            Intrinsics.checkNotNull(c2307m63);
            Cb.a(c2307m63, p());
        }
        C2307m6 c2307m64 = this.interstitialAdUnit;
        if (c2307m64 != null) {
            c2307m64.a(context);
        }
        C2307m6 c2307m65 = this.interstitialAdUnit;
        if (c2307m65 != null) {
            c2307m65.a(pubSettings.c);
        }
        C2307m6 c2307m66 = this.interstitialAdUnit;
        if (c2307m66 != null) {
            c2307m66.c("activity");
        }
        if (pubSettings.d && (c2307m6 = this.interstitialAdUnit) != null) {
            c2307m6.F0();
        }
        WatermarkData watermarkDataT = t();
        if (watermarkDataT != null) {
            C2307m6 c2307m67 = this.interstitialAdUnit;
            if (c2307m67 != null) {
                c2307m67.a(watermarkDataT);
            }
            InterfaceC2513z5 interfaceC2513z5P5 = p();
            if (interfaceC2513z5P5 != null) {
                ((A5) interfaceC2513z5P5).c("InterstitialUnifiedAdManager", "setting up watermark");
            }
        }
    }

    public final void c(@NotNull PublisherCallbacks callbacks) {
        C2307m6 c2307m6;
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (l() == null) {
            b(callbacks);
        }
        if (Intrinsics.areEqual(u(), Boolean.FALSE)) {
            C2307m6 c2307m62 = this.interstitialAdUnit;
            if (c2307m62 != null) {
                c2307m62.a((short) 2006);
            }
            callbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            InterfaceC2513z5 interfaceC2513z5P = p();
            if (interfaceC2513z5P != null) {
                ((A5) interfaceC2513z5P).b("InMobi", "Cannot call load() API after calling load(byte[])");
            }
            AbstractC2228h7.a((byte) 1, "InMobi", "Cannot call load() API after calling load(byte[])");
            return;
        }
        if (this.showRequested) {
            C2307m6 c2307m63 = this.interstitialAdUnit;
            if (c2307m63 != null) {
                c2307m63.a((short) 2004);
            }
            callbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).b("InMobi", AbstractC2474we.k);
            }
            AbstractC2228h7.a((byte) 1, "InMobi", AbstractC2474we.k);
            return;
        }
        a(Boolean.TRUE);
        C2307m6 c2307m64 = this.interstitialAdUnit;
        if (c2307m64 == null || !a("InMobi", String.valueOf(c2307m64.I()), callbacks) || (c2307m6 = this.interstitialAdUnit) == null || !c2307m6.e(o())) {
            return;
        }
        a((byte) 1);
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            StringBuilder sb = new StringBuilder("Fetching an Interstitial ad for placement id: ");
            C2307m6 c2307m65 = this.interstitialAdUnit;
            sb.append(c2307m65 != null ? c2307m65.I() : null);
            ((A5) interfaceC2513z5P3).c("InterstitialUnifiedAdManager", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder("Fetching an Interstitial ad for placement id: ");
        C2307m6 c2307m66 = this.interstitialAdUnit;
        sb2.append(c2307m66 != null ? c2307m66.I() : null);
        AbstractC2228h7.a((byte) 2, "InterstitialUnifiedAdManager", sb2.toString());
        C2307m6 c2307m67 = this.interstitialAdUnit;
        if (c2307m67 != null) {
            c2307m67.g(this);
        }
        C2307m6 c2307m68 = this.interstitialAdUnit;
        if (c2307m68 != null) {
            c2307m68.c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C2339o6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDisplayFailed();
        }
        this$0.y();
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void b() {
        s().post(new Runnable() { // from class: i丨l.I1丨IL
            @Override // java.lang.Runnable
            public final void run() {
                C2339o6.a(this.f16134ill);
            }
        });
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).d("InterstitialUnifiedAdManager", "AdManager state - CREATED");
        }
        a((byte) 0);
        a((Boolean) null);
        C2307m6 c2307m6 = this.interstitialAdUnit;
        if (c2307m6 != null) {
            c2307m6.g();
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).a();
        }
    }

    private final void c(S0 adUnit, InMobiAdRequestStatus status) {
        byte bQ = q();
        if (bQ == 8 || bQ == 1) {
            b(adUnit, status);
            return;
        }
        if (bQ == 2) {
            AbstractC2228h7.a((byte) 1, "InMobi", "Unable to Show Ad, canShowAd Failed");
            InterfaceC2513z5 interfaceC2513z5P = p();
            if (interfaceC2513z5P != null) {
                ((A5) interfaceC2513z5P).b("InMobi", "Unable to Show Ad, canShowAd Failed");
            }
            a(true, (short) 0);
            return;
        }
        if (bQ == 5) {
            AbstractC2228h7.a((byte) 1, "InMobi", "Ad will be dismissed, Internal error");
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).b("InMobi", "Ad will be dismissed, Internal error");
            }
            y();
            b();
            return;
        }
        AbstractC2228h7.a((byte) 1, "InMobi", "Invalid state passed in fireErrorScenarioCallback");
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            ((A5) interfaceC2513z5P3).b("InMobi", "Invalid state passed in fireErrorScenarioCallback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C2339o6 this$0, AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdFetchSuccessful(info);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C2339o6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            ((A5) interfaceC2513z5P).a("InterstitialUnifiedAdManager", "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDismissed();
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public void a(@NotNull AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.a(info);
        S0 s0J = j();
        if (s0J != null) {
            s0J.x0();
        }
        this.showRequested = false;
    }

    @Override // com.inmobi.media.AbstractC2474we
    public void a(@NotNull WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        super.a(watermarkData);
        C2307m6 c2307m6 = this.interstitialAdUnit;
        if (c2307m6 != null) {
            c2307m6.a(watermarkData);
        }
    }
}
