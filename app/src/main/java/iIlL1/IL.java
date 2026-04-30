package iIlL1;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.MediaView;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.widget.MBAdChoice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: iIlL1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL extends UnifiedNativeAdMapper implements OnMBMediaViewListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f15252L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lLi1LL f15253LlIl = new lLi1LL(this);

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Campaign f15254ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationNativeAdConfiguration f15255;

    /* JADX INFO: renamed from: iIlL1.I丨L$IL1Iii */
    public class IL1Iii extends NativeAd.Image {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final double f30001I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Drawable f30002IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Uri f30003ILil;

        public IL1Iii(Drawable drawable, Uri uri, double d) {
            this.f30002IL1Iii = drawable;
            this.f30003ILil = uri;
            this.f30001I1I = d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Drawable getDrawable() {
            return this.f30002IL1Iii;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return this.f30001I1I;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Uri getUri() {
            return this.f30003ILil;
        }
    }

    @Override // com.mbridge.msdk.out.OnMBMediaViewListener
    public void onFinishRedirection(Campaign campaign, String str) {
    }

    @Override // com.mbridge.msdk.out.OnMBMediaViewListener
    public void onRedirectionFailed(Campaign campaign, String str) {
    }

    @Override // com.mbridge.msdk.out.OnMBMediaViewListener
    public void onStartRedirection(Campaign campaign, String str) {
    }

    public void IL1Iii(Campaign campaign) {
        IL il2;
        this.f15254ill = campaign;
        if (campaign.getAppName() != null) {
            setHeadline(this.f15254ill.getAppName());
        }
        if (this.f15254ill.getAppDesc() != null) {
            setBody(this.f15254ill.getAppDesc());
        }
        if (this.f15254ill.getAdCall() != null) {
            setCallToAction(this.f15254ill.getAdCall());
        }
        setStarRating(Double.valueOf(this.f15254ill.getRating()));
        if (TextUtils.isEmpty(this.f15254ill.getIconUrl())) {
            il2 = this;
        } else {
            il2 = this;
            setIcon(il2.new IL1Iii(null, Uri.parse(this.f15254ill.getIconUrl()), 1.0d));
        }
        MBMediaView mBMediaView = new MBMediaView(il2.f15255.getContext());
        mBMediaView.setVideoSoundOnOff(!p111iil1.I1I.Ilil(il2.f15255.getMediationExtras()));
        mBMediaView.setNativeAd(il2.f15254ill);
        setMediaView(mBMediaView);
        MBAdChoice mBAdChoice = new MBAdChoice(il2.f15255.getContext());
        mBAdChoice.setCampaign(il2.f15254ill);
        setAdChoicesContent(mBAdChoice);
        setOverrideClickHandling(true);
    }

    public List ILil(View view) {
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            if (view instanceof MediaView) {
                arrayList.add(view);
                return arrayList;
            }
            if (!(view instanceof ViewGroup)) {
                arrayList.add(view);
                return arrayList;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (viewGroup.getChildAt(i) instanceof ViewGroup) {
                    arrayList.addAll(ILil(viewGroup.getChildAt(i)));
                } else {
                    arrayList.add(viewGroup.getChildAt(i));
                }
            }
        }
        return arrayList;
    }

    @Override // com.mbridge.msdk.out.OnMBMediaViewListener
    public void onEnterFullscreen() {
        MediationNativeAdCallback mediationNativeAdCallback = this.f15253LlIl.f15262;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdOpened();
        }
    }

    @Override // com.mbridge.msdk.out.OnMBMediaViewListener
    public void onExitFullscreen() {
        MediationNativeAdCallback mediationNativeAdCallback = this.f15253LlIl.f15262;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdClosed();
        }
    }

    @Override // com.mbridge.msdk.out.OnMBMediaViewListener
    public void onVideoAdClicked(Campaign campaign) {
        MediationNativeAdCallback mediationNativeAdCallback = this.f15253LlIl.f15262;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
        }
    }

    @Override // com.mbridge.msdk.out.OnMBMediaViewListener
    public void onVideoStart() {
        MediationNativeAdCallback mediationNativeAdCallback = this.f15253LlIl.f15262;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onVideoPlay();
        }
    }

    public IL(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        this.f15255 = mediationNativeAdConfiguration;
        this.f15252L11 = mediationAdLoadCallback;
    }
}
