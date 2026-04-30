package p249ili;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.ads.mediation.vungle.IL1Iii;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.ui.view.MediaView;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I1I extends UnifiedNativeAdMapper implements NativeAdListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f19859IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public NativeAd f19860L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public MediaView f19861LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f19862ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final VungleFactory f19863lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public MediationNativeAdCallback f19864;

    public class IL1Iii implements IL1Iii.InterfaceC0361IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f33632I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f33633IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f33634ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ String f19865IL;

        public IL1Iii(Context context, String str, int i, String str2) {
            this.f33633IL1Iii = context;
            this.f33634ILil = str;
            this.f33632I1I = i;
            this.f19865IL = str2;
        }

        @Override // com.google.ads.mediation.vungle.IL1Iii.InterfaceC0361IL1Iii
        public void onInitializeError(AdError adError) {
            String str = VungleMediationAdapter.TAG;
            adError.toString();
            I1I.this.f19862ill.onFailure(adError);
        }

        @Override // com.google.ads.mediation.vungle.IL1Iii.InterfaceC0361IL1Iii
        public void onInitializeSuccess() throws Throwable {
            I1I i1i = I1I.this;
            i1i.f19860L11 = i1i.f19863lliiI1.createNativeAd(this.f33633IL1Iii, this.f33634ILil);
            I1I.this.f19860L11.setAdOptionsPosition(this.f33632I1I);
            I1I.this.f19860L11.setAdListener(I1I.this);
            I1I.this.f19861LlIl = new MediaView(this.f33633IL1Iii);
            if (!TextUtils.isEmpty(this.f19865IL)) {
                I1I.this.f19860L11.getAdConfig().setWatermark(this.f19865IL);
            }
            I1I.this.f19860L11.load(I1I.this.f19859IIiI);
        }
    }

    public static class ILil extends NativeAd.Image {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Uri f33636IL1Iii;

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Drawable getDrawable() {
            return null;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return 1.0d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Uri getUri() {
            return this.f33636IL1Iii;
        }

        public ILil(Uri uri) {
            this.f33636IL1Iii = uri;
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m16424iILLL1() {
        setHeadline(this.f19860L11.getAdTitle());
        setBody(this.f19860L11.getAdBodyText());
        setCallToAction(this.f19860L11.getAdCallToActionText());
        Double adStarRating = this.f19860L11.getAdStarRating();
        if (adStarRating != null) {
            setStarRating(adStarRating);
        }
        setAdvertiser(this.f19860L11.getAdSponsoredText());
        setMediaView(this.f19861LlIl);
        String appIcon = this.f19860L11.getAppIcon();
        if (!TextUtils.isEmpty(appIcon) && appIcon.startsWith(AdPayload.FILE_SCHEME)) {
            setIcon(new ILil(Uri.parse(appIcon)));
        }
        setMediaContentAspectRatio(this.f19860L11.getAspectRatio());
        if (VungleMediationAdapter.runtimeGmaSdkListensToAdapterReportedImpressions()) {
            setOverrideImpressionRecording(true);
        }
        setOverrideClickHandling(true);
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f19864;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.f19864.onAdOpened();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f19864;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f19864;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdLeftApplication();
        }
    }

    public I1I(MediationAdLoadCallback mediationAdLoadCallback, VungleFactory vungleFactory) {
        this.f19862ill = mediationAdLoadCallback;
        this.f19863lliiI1 = vungleFactory;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m16423IiL(MediationNativeAdConfiguration mediationNativeAdConfiguration) {
        int i;
        int i2;
        Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
        NativeAdOptions nativeAdOptions = mediationNativeAdConfiguration.getNativeAdOptions();
        Context context = mediationNativeAdConfiguration.getContext();
        String string = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            String str = VungleMediationAdapter.TAG;
            adError.toString();
            this.f19862ill.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            String str2 = VungleMediationAdapter.TAG;
            adError2.toString();
            this.f19862ill.onFailure(adError2);
            return;
        }
        this.f19859IIiI = mediationNativeAdConfiguration.getBidResponse();
        int adChoicesPlacement = nativeAdOptions.getAdChoicesPlacement();
        if (adChoicesPlacement != 0) {
            i = 3;
            if (adChoicesPlacement != 2) {
                if (adChoicesPlacement != 3) {
                    i = 1;
                } else {
                    i2 = 2;
                }
            }
            com.google.ads.mediation.vungle.IL1Iii.IL1Iii().ILil(string, context, new IL1Iii(context, string2, i2, mediationNativeAdConfiguration.getWatermark()));
        }
        i = 0;
        i2 = i;
        com.google.ads.mediation.vungle.IL1Iii.IL1Iii().ILil(string, context, new IL1Iii(context, string2, i2, mediationNativeAdConfiguration.getWatermark()));
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        this.f19862ill.onFailure(VungleMediationAdapter.getAdError(vungleError));
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        String str = VungleMediationAdapter.TAG;
        adError.toString();
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        m16424iILLL1();
        this.f19864 = (MediationNativeAdCallback) this.f19862ill.onSuccess(this);
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(View view, Map map, Map map2) {
        super.trackViews(view, map, map2);
        String str = VungleMediationAdapter.TAG;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            com.vungle.ads.NativeAd nativeAd = this.f19860L11;
            if (nativeAd != null && nativeAd.canPlayAd().booleanValue()) {
                View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
                if (!(childAt instanceof FrameLayout)) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ImageView imageView = null;
                View view2 = null;
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add((View) entry.getValue());
                    if (((String) entry.getKey()).equals("3003")) {
                        view2 = (View) entry.getValue();
                    }
                }
                if (view2 instanceof ImageView) {
                    imageView = (ImageView) view2;
                } else {
                    String str2 = VungleMediationAdapter.TAG;
                }
                this.f19860L11.registerViewForInteraction((FrameLayout) childAt, this.f19861LlIl, imageView, arrayList);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void untrackView(View view) {
        super.untrackView(view);
        String str = VungleMediationAdapter.TAG;
        com.vungle.ads.NativeAd nativeAd = this.f19860L11;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
    }
}
