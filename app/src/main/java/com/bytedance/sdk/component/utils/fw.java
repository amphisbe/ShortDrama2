package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class fw {
    public static boolean Ofk(Context context) {
        if (context == null) {
            return false;
        }
        int iAx = ax(context);
        return iAx == 2 || iAx == 3 || iAx == 4 || iAx == 5 || iAx == 6;
    }

    public static boolean gb(Context context) {
        return ax(context) != 0;
    }

    public static boolean gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(d.v) || str.startsWith(d.u);
    }

    public static String Czi(Context context) {
        int iAx = ax(context);
        if (iAx != 2) {
            if (iAx != 3) {
                if (iAx != 4) {
                    if (iAx != 5) {
                        if (iAx != 6) {
                            return TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE;
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI;
            }
            return "3g";
        }
        return "2g";
    }

    public static int ax(Context context) {
        return lK.gb(context, 60000L);
    }

    public static boolean cHk(Context context) {
        if (ax(context) == 6) {
            return true;
        }
        return false;
    }

    public static boolean gq(Context context) {
        if (ax(context) == 4) {
            return true;
        }
        return false;
    }

    public static boolean jK(Context context) {
        if (ax(context) == 5) {
            return true;
        }
        return false;
    }

    public static int pFY(Context context) {
        int iAx = ax(context);
        if (iAx != 1) {
            if (iAx == 4) {
                return 1;
            }
            if (iAx == 5) {
                return 4;
            }
            if (iAx == 6) {
                return 6;
            }
            return iAx;
        }
        return 0;
    }
}
