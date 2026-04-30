package p008II1LL;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final DynamicLinkData f21240IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Bundle f21241ILil;

    public static Bundle ILil(DynamicLinkData dynamicLinkData) {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = new Bundle();
        if (dynamicLinkData != null && dynamicLinkData.m6671I() != null && (bundle = dynamicLinkData.m6671I().getBundle("scionData")) != null && (bundle2 = bundle.getBundle("_cmp")) != null) {
            IL1Iii("medium", "utm_medium", bundle2, bundle3);
            IL1Iii(ShareConstants.FEED_SOURCE_PARAM, "utm_source", bundle2, bundle3);
            IL1Iii(MBInterstitialActivity.INTENT_CAMAPIGN, "utm_campaign", bundle2, bundle3);
        }
        return bundle3;
    }

    public ILil(DynamicLinkData dynamicLinkData) {
        this.f21240IL1Iii = dynamicLinkData;
        this.f21241ILil = ILil(dynamicLinkData);
    }

    public static void IL1Iii(String str, String str2, Bundle bundle, Bundle bundle2) {
        String string = bundle.getString(str);
        if (!TextUtils.isEmpty(string)) {
            bundle2.putString(str2, string);
        }
    }
}
