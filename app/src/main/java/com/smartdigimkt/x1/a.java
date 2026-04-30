package com.smartdigimkt.x1;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.smartdigimkt.g1.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    public static final int a = 1000;
    public static final int b = 2000;
    public static final int c = 3000;
    public static final int d = 3000;
    public static final int e = 5000;
    public static final int f = 6000;
    private static final int g = 600;
    private static final int h = 700;
    private static final int i = 800;
    private static final int j = 900;

    public static int a(int i2, String str) {
        int i3;
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith("errorCode: ") && str.length() > 16) {
                    return Integer.parseInt(str.substring(11, 15));
                }
                if (str.equals("do not have sorceList")) {
                    i3 = 601;
                } else if (str.equals("Network error,UnknownHostException")) {
                    i3 = TypedValues.MotionType.TYPE_QUANTIZE_MOTION_PHASE;
                } else if (str.equals("v3 is timeout")) {
                    i3 = TypedValues.MotionType.TYPE_EASING;
                } else if (str.equals("Current unit is loading!") || str.equals("current unit is loading")) {
                    i3 = TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR;
                } else if (str.equals("Network error,I/O exception response null")) {
                    i3 = TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO;
                } else if (str.equals("Network error,ConnectException")) {
                    i3 = TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO;
                } else if (str.equals("Network error,socket timeout exception")) {
                    i3 = TypedValues.MotionType.TYPE_PATHMOTION_ARC;
                } else if (str.equals("Network error,disconnected network exception")) {
                    i3 = TypedValues.MotionType.TYPE_DRAW_PATH;
                } else if (str.equals("Network error,timeout exception")) {
                    i3 = TypedValues.MotionType.TYPE_POLAR_RELATIVETO;
                } else if (str.startsWith("Network error,please check state code")) {
                    i3 = TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS;
                } else if (str.equals("Network error,I/O exception contents null")) {
                    i3 = TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE;
                } else if (str.equals("Network unknown error")) {
                    i3 = TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID;
                } else if (str.equals("Network error,I/O exception")) {
                    i3 = 613;
                } else if (str.equals("web env is not support")) {
                    i3 = 614;
                } else if (str.equals("Network error,unknown")) {
                    i3 = 615;
                } else if (str.equals("Network error，sslp exception")) {
                    i3 = 616;
                } else if (str.startsWith("Cast exception, return data")) {
                    i3 = 617;
                } else if (str.equals("REQUEST_TIMEOUT")) {
                    i3 = TypedValues.TransitionType.TYPE_FROM;
                } else if (str.startsWith("The server returns an exception")) {
                    i3 = TypedValues.TransitionType.TYPE_TO;
                } else if (str.equals(d.U) || str.equals("Need show campaign list is NULL!")) {
                    i3 = 703;
                } else if (str.startsWith("load no ad")) {
                    i3 = 704;
                } else if (str.equals("EXCEPTION_UNIT_NOT_FOUND_IN_APP")) {
                    i3 = TypedValues.TransitionType.TYPE_INTERPOLATOR;
                } else if (str.equals("EXCEPTION_UNIT_BIDDING_TYPE_ERROR")) {
                    i3 = TypedValues.TransitionType.TYPE_STAGGERED;
                } else if (str.equals("No video campaign")) {
                    i3 = TypedValues.TransitionType.TYPE_TRANSITION_FLAGS;
                } else if (str.equals("EXCEPTION_RETURN_EMPTY")) {
                    i3 = 708;
                } else if (str.equals("EXCEPTION_APP_PLATFORM_ERROR")) {
                    i3 = 709;
                } else if (str.equals("EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED")) {
                    i3 = 710;
                } else if (str.equals(com.smartdigimkt.x0.a.c)) {
                    i3 = 801;
                } else if (str.equals("resource load timeout is tpl: false")) {
                    i3 = com.smartdigimkt.d2.a.s;
                } else if (str.startsWith("resource download failed")) {
                    i3 = 803;
                } else if (str.equals("temp preload success but isReady false")) {
                    i3 = 804;
                } else if (str.equals("temp resource download failed")) {
                    i3 = 805;
                } else if (str.equals("tpl temp resource download failed")) {
                    i3 = 806;
                } else if (str.equals("resource load timeout is tpl: true")) {
                    i3 = 807;
                } else if (str.startsWith(com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u) || str.startsWith(com.safedk.android.analytics.brandsafety.creatives.discoveries.d.v)) {
                    i3 = 808;
                } else if (str.equals("mraid resource write fail")) {
                    i3 = 809;
                } else if (str.startsWith("data save failed:")) {
                    i3 = 810;
                } else if (str.equals("resource load timeout")) {
                    i3 = 811;
                } else if (str.startsWith("tpl temp preload failed")) {
                    i3 = 812;
                }
                return i2 + i3;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return i2;
    }

    public static int b(int i2, String str) {
        return i2 + 900;
    }
}
