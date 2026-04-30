package p111iil1;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import com.applovin.mediation.AppLovinExtras;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.BuildConfig;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.out.MBConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class I1I {
    public static String I1I() {
        return BuildConfig.ADAPTER_VERSION;
    }

    public static boolean Ilil(Bundle bundle) {
        return bundle.getBoolean(AppLovinExtras.Keys.MUTE_AUDIO);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m10517IL() {
        return MBConfiguration.SDK_VERSION;
    }

    public static void IL1Iii(Context context, MBridgeSDK mBridgeSDK) {
        boolean z = true;
        if (MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment() != 1) {
            z = false;
        }
        mBridgeSDK.setCoppaStatus(context, z);
    }

    public static int ILil(Context context, float f) {
        Resources resources = context.getResources();
        if (resources == null) {
            return 0;
        }
        return (int) TypedValue.applyDimension(1, f + 0.5f, resources.getDisplayMetrics());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static AdError m10518iILLL1(String str, String str2, String str3) {
        AdError adErrorM10519lLi1LL = m10519lLi1LL(str, str2);
        if (adErrorM10519lLi1LL != null) {
            return adErrorM10519lLi1LL;
        }
        if (TextUtils.isEmpty(str3)) {
            AdError adErrorIL1Iii = IL1Iii.IL1Iii(103, "Missing or invalid Mintegral bidding signal in this ad request.");
            adErrorIL1Iii.toString();
            return adErrorIL1Iii;
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static AdError m10519lLi1LL(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorIL1Iii = IL1Iii.IL1Iii(101, "Missing or invalid ad Unit ID configured for this ad source instance in the AdMob or Ad Manager UI.");
            adErrorIL1Iii.toString();
            return adErrorIL1Iii;
        }
        if (TextUtils.isEmpty(str2)) {
            AdError adErrorIL1Iii2 = IL1Iii.IL1Iii(101, "Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.");
            adErrorIL1Iii2.toString();
            return adErrorIL1Iii2;
        }
        return null;
    }
}
