package androidx.mediarouter.app;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.os.Build;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.mediarouter.R;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class DeviceUtils {
    private static final String FEATURE_AUTO = "android.hardware.type.automotive";
    private static final String FEATURE_TV_1 = "com.google.android.tv";
    private static final String FEATURE_TV_2 = "android.hardware.type.television";
    private static final String FEATURE_TV_3 = "android.software.leanback";

    @Dimension(unit = 0)
    private static final int SEVEN_INCH_TABLET_MINIMUM_SCREEN_WIDTH_DP = 600;

    @Nullable
    private static Boolean sIsAuto;

    @Nullable
    private static Boolean sIsFoldable;

    @Nullable
    private static Boolean sIsPhone;

    @Nullable
    private static Boolean sIsSevenInchTablet;

    @Nullable
    private static Boolean sIsTablet;

    @Nullable
    private static Boolean sIsTv;

    @Nullable
    private static Boolean sIsWearable;

    private static boolean isAuto(@NonNull Context context) {
        return isAuto(context.getPackageManager());
    }

    private static boolean isSevenInchTablet(@NonNull Context context) {
        return isSevenInchTablet(context.getResources());
    }

    private static boolean isTablet(@NonNull Context context) {
        return isTablet(context.getResources());
    }

    private static boolean isTv(@NonNull Context context) {
        return isTv(context.getPackageManager());
    }

    private static boolean isWearable(@NonNull Context context) {
        return isWearable(context.getPackageManager());
    }

    private static boolean isAuto(@NonNull PackageManager packageManager) {
        if (sIsAuto == null) {
            sIsAuto = Boolean.valueOf(Build.VERSION.SDK_INT >= 26 && packageManager.hasSystemFeature(FEATURE_AUTO));
        }
        return sIsAuto.booleanValue();
    }

    private static boolean isFoldable(@NonNull Context context) {
        if (sIsFoldable == null) {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            sIsFoldable = Boolean.valueOf((Build.VERSION.SDK_INT < 30 || sensorManager == null || sensorManager.getDefaultSensor(36) == null) ? false : true);
        }
        return sIsFoldable.booleanValue();
    }

    private static boolean isPhone(@NonNull Context context) {
        if (sIsPhone == null) {
            sIsPhone = Boolean.valueOf((isTablet(context) || isWearable(context) || isAuto(context) || isTv(context)) ? false : true);
        }
        return sIsPhone.booleanValue();
    }

    private static boolean isSevenInchTablet(@NonNull Resources resources) {
        boolean z = false;
        if (resources == null) {
            return false;
        }
        if (sIsSevenInchTablet == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z = true;
            }
            sIsSevenInchTablet = Boolean.valueOf(z);
        }
        return sIsSevenInchTablet.booleanValue();
    }

    private static boolean isTablet(@NonNull Resources resources) {
        if (resources == null) {
            return false;
        }
        if (sIsTablet == null) {
            sIsTablet = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || isSevenInchTablet(resources));
        }
        return sIsTablet.booleanValue();
    }

    private static boolean isTv(@NonNull PackageManager packageManager) {
        if (sIsTv == null) {
            sIsTv = Boolean.valueOf(packageManager.hasSystemFeature(FEATURE_TV_1) || packageManager.hasSystemFeature(FEATURE_TV_2) || packageManager.hasSystemFeature(FEATURE_TV_3));
        }
        return sIsTv.booleanValue();
    }

    private static boolean isWearable(@NonNull PackageManager packageManager) {
        if (sIsWearable == null) {
            sIsWearable = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return sIsWearable.booleanValue();
    }

    private DeviceUtils() {
    }

    public static String getDialogChooserWifiWarningDescription(@NonNull Context context) {
        if (!isPhone(context) && !isFoldable(context)) {
            if (!isTablet(context) && !isSevenInchTablet(context)) {
                if (isTv(context)) {
                    return context.getString(R.string.mr_chooser_wifi_warning_description_tv);
                }
                if (isWearable(context)) {
                    return context.getString(R.string.mr_chooser_wifi_warning_description_watch);
                }
                if (isAuto(context)) {
                    return context.getString(R.string.mr_chooser_wifi_warning_description_car);
                }
                return context.getString(R.string.mr_chooser_wifi_warning_description_unknown);
            }
            return context.getString(R.string.mr_chooser_wifi_warning_description_tablet);
        }
        return context.getString(R.string.mr_chooser_wifi_warning_description_phone);
    }
}
