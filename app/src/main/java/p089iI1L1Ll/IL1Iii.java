package p089iI1L1Ll;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IL1Iii {
    public static AdError I1I(int i, String str) {
        return new AdError(i, str, "com.pangle.ads");
    }

    public static AdError IL1Iii(int i, String str) {
        return new AdError(i, str, "com.google.ads.mediation.pangle");
    }

    public static AdError ILil() {
        return new AdError(103, "MobileAds.getRequestConfiguration() indicates the user is a child. Pangle SDK V71 or higher does not support child users.", "com.google.ads.mediation.pangle");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m10070IL() {
        RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration();
        if (requestConfiguration.getTagForChildDirectedTreatment() == 1 || requestConfiguration.getTagForUnderAgeOfConsent() == 1) {
            return true;
        }
        return false;
    }
}
