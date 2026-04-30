package com.thinkup.network.admob;

import android.content.Context;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.thinkup.core.api.TUInitMediation;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class AdmobTUConst {
    public static final int ADAPTIVE_ANCHORED = 0;
    public static final int ADAPTIVE_INLINE = 1;
    public static final String ADAPTIVE_ORIENTATION = "adaptive_orientation";
    public static final String ADAPTIVE_TYPE = "adaptive_type";
    public static final String ADAPTIVE_WIDTH = "adaptive_width";
    public static final String ADMOB_IS_COLLAPSIBLE = "admob_is_collapsible";
    public static final String CONTENT_KEYWORDS = "admob_keywords";
    public static final String CONTENT_URLS = "admob_content_urls";
    public static final long IMPRESSION_DEALY = 500;
    public static final int NETWORK_FIRM_ID = 2;
    public static final int ORIENTATION_CURRENT = 0;
    public static final int ORIENTATION_LANDSCAPE = 2;
    public static final int ORIENTATION_PORTRAIT = 1;
    public static String TAG = "AdmobTUConst";
    private static boolean m;
    private static String o;

    public static class DEBUGGER_CONFIG {
        public static final int Admob_INTERSTITIAL_IMAGE = 1;
        public static final int Admob_INTERSTITIAL_VIDEO = 2;
        public static final int Admob_NATIVE_IMAGE = 1;
        public static final int Admob_NATIVE_VIDEO = 2;
        public static final int Admob_NETWORK = 2;
    }

    public static class ORIENTATION {
        public static final int LANDSCAPE = 2;
        public static final int PORTRAIT = 1;
    }

    public static class REWARD_EXTRA {
        public static final String REWARD_EXTRA_KEY_REWARD_AMOUNT = "admob_reward_amount";
        public static final String REWARD_EXTRA_KEY_REWARD_TYPE = "admob_reward_type";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:3:0x0002, B:6:0x000f, B:8:0x0015, B:10:0x0027, B:11:0x002d, B:14:0x0037, B:17:0x0050, B:52:0x00dc, B:54:0x00e6, B:18:0x0056, B:19:0x005c, B:20:0x0064, B:46:0x00ac, B:47:0x00af, B:48:0x00d1, B:49:0x00d4, B:50:0x00d7, B:51:0x00da, B:22:0x0068, B:25:0x0072, B:28:0x007c, B:31:0x0086, B:34:0x008f, B:37:0x0097), top: B:59:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.ads.AdSize o(android.content.Context r6, java.util.Map<java.lang.String, java.lang.Object> r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.AdmobTUConst.o(android.content.Context, java.util.Map, java.util.Map):com.google.android.gms.ads.AdSize");
    }

    public static String getNetworkVersion() {
        String str = o;
        if (str != null) {
            return str;
        }
        try {
            String string = MobileAds.getVersion().toString();
            o = string;
            return string;
        } catch (Throwable unused) {
            o = "";
            return "";
        }
    }

    public static void setDisableAutoUseAdaptiveBanner(boolean z) {
        "setDisableAutoUseAdaptiveBanner: ".concat(String.valueOf(z));
        m = z;
    }

    private static AdSize o(Context context, Map<String, Object> map, int i) {
        int intFromMap = TUInitMediation.getIntFromMap(map, ADAPTIVE_TYPE, 0);
        int intFromMap2 = TUInitMediation.getIntFromMap(map, ADAPTIVE_ORIENTATION, 0);
        int iO = o(context, i);
        if (intFromMap2 == 1) {
            if (intFromMap == 1) {
                return AdSize.getPortraitInlineAdaptiveBannerAdSize(context, iO);
            }
            return AdSize.getPortraitAnchoredAdaptiveBannerAdSize(context, iO);
        }
        if (intFromMap2 != 2) {
            if (intFromMap == 1) {
                return AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(context, iO);
            }
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, iO);
        }
        if (intFromMap == 1) {
            return AdSize.getLandscapeInlineAdaptiveBannerAdSize(context, iO);
        }
        return AdSize.getLandscapeAnchoredAdaptiveBannerAdSize(context, iO);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.ads.AdSize o(android.content.Context r5, java.lang.String r6) {
        /*
            int r0 = r6.hashCode()
            r1 = 4
            r2 = 1
            r3 = 2
            r4 = 3
            switch(r0) {
                case -1306012042: goto L3e;
                case -559799608: goto L34;
                case -502542422: goto L2a;
                case 1507809730: goto L20;
                case 1540371324: goto L16;
                case 1622564786: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L48
        Lc:
            java.lang.String r0 = "728x90"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L48
            r6 = r4
            goto L49
        L16:
            java.lang.String r0 = "468x60"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L48
            r6 = r3
            goto L49
        L20:
            java.lang.String r0 = "320x50"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L48
            r6 = 5
            goto L49
        L2a:
            java.lang.String r0 = "320x100"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L48
            r6 = 0
            goto L49
        L34:
            java.lang.String r0 = "300x250"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L48
            r6 = r2
            goto L49
        L3e:
            java.lang.String r0 = "adaptive"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L48
            r6 = r1
            goto L49
        L48:
            r6 = -1
        L49:
            if (r6 == 0) goto L81
            if (r6 == r2) goto L7e
            if (r6 == r3) goto L7b
            if (r6 == r4) goto L78
            if (r6 == r1) goto L56
            com.google.android.gms.ads.AdSize r5 = com.google.android.gms.ads.AdSize.BANNER
            return r5
        L56:
            android.content.res.Resources r6 = r5.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            int r6 = r6.widthPixels
            android.content.res.Resources r0 = r5.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.heightPixels
            int r6 = java.lang.Math.min(r6, r0)
            float r6 = (float) r6
            int r6 = o(r5, r6)
            com.google.android.gms.ads.AdSize r5 = com.google.android.gms.ads.AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(r5, r6)
            return r5
        L78:
            com.google.android.gms.ads.AdSize r5 = com.google.android.gms.ads.AdSize.LEADERBOARD
            return r5
        L7b:
            com.google.android.gms.ads.AdSize r5 = com.google.android.gms.ads.AdSize.FULL_BANNER
            return r5
        L7e:
            com.google.android.gms.ads.AdSize r5 = com.google.android.gms.ads.AdSize.MEDIUM_RECTANGLE
            return r5
        L81:
            com.google.android.gms.ads.AdSize r5 = com.google.android.gms.ads.AdSize.LARGE_BANNER
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.AdmobTUConst.o(android.content.Context, java.lang.String):com.google.android.gms.ads.AdSize");
    }

    private static int o(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    private static int o(Context context) {
        return (int) ((context.getResources().getDisplayMetrics().density * 300.0f) + 0.5f);
    }
}
