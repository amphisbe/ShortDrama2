package p103iLiLI;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.google.ads.mediation.pangle.IL1Iii;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: iLiLI丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL extends UnifiedNativeAdMapper {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final p089iI1L1Ll.ILil f15438IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final com.google.ads.mediation.pangle.IL1Iii f15439L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public PAGNativeAd f30122LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final p089iI1L1Ll.IL f15440LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MediationNativeAdConfiguration f15441ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public MediationNativeAdCallback f15442lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f15443;

    /* JADX INFO: renamed from: iLiLI丨.I丨L$I1I */
    public class I1I implements View.OnClickListener {
        public I1I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IL.this.f30122LLL.showPrivacyActivity();
        }
    }

    /* JADX INFO: renamed from: iLiLI丨.I丨L$IL1Iii */
    public class IL1Iii implements IL1Iii.InterfaceC0360IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f30124IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f30125ILil;

        /* JADX INFO: renamed from: iLiLI丨.I丨L$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1050IL1Iii implements PAGNativeAdLoadListener {
            public C1050IL1Iii() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                IL.this.m10279L11I(pAGNativeAd);
                IL il2 = IL.this;
                il2.f15442lliiI1 = (MediationNativeAdCallback) il2.f15443.onSuccess(IL.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
            public void onError(int i, String str) {
                AdError adErrorI1I = p089iI1L1Ll.IL1Iii.I1I(i, str);
                String str2 = PangleMediationAdapter.TAG;
                adErrorI1I.toString();
                IL.this.f15443.onFailure(adErrorI1I);
            }
        }

        public IL1Iii(String str, String str2) {
            this.f30124IL1Iii = str;
            this.f30125ILil = str2;
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeError(AdError adError) {
            String str = PangleMediationAdapter.TAG;
            adError.toString();
            IL.this.f15443.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeSuccess() {
            PAGNativeRequest pAGNativeRequestIlil = IL.this.f15438IIiI.Ilil();
            pAGNativeRequestIlil.setAdString(this.f30124IL1Iii);
            p089iI1L1Ll.I1I.IL1Iii(pAGNativeRequestIlil, this.f30124IL1Iii, IL.this.f15441ill);
            IL.this.f15440LlIl.m10078IiL(this.f30125ILil, pAGNativeRequestIlil, new C1050IL1Iii());
        }
    }

    /* JADX INFO: renamed from: iLiLI丨.I丨L$ILil */
    public class ILil implements PAGNativeAdInteractionListener {
        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
        }

        public ILil() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (IL.this.f15442lliiI1 != null) {
                IL.this.f15442lliiI1.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (IL.this.f15442lliiI1 != null) {
                IL.this.f15442lliiI1.reportAdImpression();
            }
        }
    }

    /* JADX INFO: renamed from: iLiLI丨.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public class C1051IL extends NativeAd.Image {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final double f30126I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Drawable f30127IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Uri f30128ILil;

        public C1051IL(Drawable drawable, Uri uri, double d) {
            this.f30127IL1Iii = drawable;
            this.f30128ILil = uri;
            this.f30126I1I = d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Drawable getDrawable() {
            return this.f30127IL1Iii;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return this.f30126I1I;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Uri getUri() {
            return this.f30128ILil;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m10279L11I(PAGNativeAd pAGNativeAd) {
        this.f30122LLL = pAGNativeAd;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        setHeadline(nativeAdData.getTitle());
        setBody(nativeAdData.getDescription());
        setCallToAction(nativeAdData.getButtonText());
        if (nativeAdData.getIcon() != null) {
            setIcon(new C1051IL(null, Uri.parse(nativeAdData.getIcon().getImageUrl()), 1.0d));
        }
        setOverrideClickHandling(true);
        setMediaView(nativeAdData.getMediaView());
        setAdChoicesContent(nativeAdData.getAdLogoView());
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(View view, Map map, Map map2) {
        HashMap map3 = new HashMap(map);
        map3.remove("3011");
        map3.remove("3012");
        View view2 = (View) map3.get("3002");
        ArrayList arrayList = new ArrayList();
        if (view2 != null) {
            arrayList.add(view2);
        }
        this.f30122LLL.registerViewForInteraction((ViewGroup) view, new ArrayList(map3.values()), arrayList, null, new ILil());
        getAdChoicesContent().setOnClickListener(new I1I());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m10280il() {
        Bundle serverParameters = this.f15441ill.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(101, "Failed to load native ad from Pangle. Missing or invalid Placement ID.");
            String str = PangleMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15443.onFailure(adErrorIL1Iii);
            return;
        }
        String bidResponse = this.f15441ill.getBidResponse();
        this.f15439L11.ILil(this.f15441ill.getContext(), serverParameters.getString("appid"), new IL1Iii(bidResponse, string));
    }

    public IL(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, com.google.ads.mediation.pangle.IL1Iii iL1Iii, p089iI1L1Ll.IL il2, p089iI1L1Ll.ILil iLil) {
        this.f15441ill = mediationNativeAdConfiguration;
        this.f15443 = mediationAdLoadCallback;
        this.f15439L11 = iL1Iii;
        this.f15440LlIl = il2;
        this.f15438IIiI = iLil;
    }
}
