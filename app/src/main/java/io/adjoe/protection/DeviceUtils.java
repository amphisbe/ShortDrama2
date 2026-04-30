package io.adjoe.protection;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.telephony.emergency.EmergencyNumber;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.core.content.ContextCompat;
import com.applovin.impl.AbstractC1805ILI;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.smartdigimkt.o1.b;
import com.tapjoy.TJDeviceNetworkKt;
import iLiIi.C1;
import io.adjoe.protection.lIlii;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
abstract class DeviceUtils {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Throwable f30471IL1Iii;

    public static class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f30473IL1Iii = "errorReading";

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f30474ILil = "errorReading";

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f30472I1I = "errorReading";

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f15843IL = "errorReading";

        public final String I1I() {
            return this.f30474ILil;
        }

        public final String IL1Iii() {
            return this.f30473IL1Iii;
        }

        public final void ILil(String str) {
            this.f30473IL1Iii = str;
        }

        public final String Ilil() {
            return this.f30472I1I;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m10735IL(String str) {
            this.f30474ILil = str;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m10736IiL(String str) {
            this.f15843IL = str;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final String m10737iILLL1() {
            return this.f15843IL;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m10738lLi1LL(String str) {
            this.f30472I1I = str;
        }
    }

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f15844ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ILil f15845;

        public IL1Iii(Context context, ILil iLil) {
            this.f15844ill = context;
            this.f15845 = iLil;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f15844ill);
                if (advertisingIdInfo.getId() != null) {
                    this.f15845.a(advertisingIdInfo.getId());
                } else {
                    this.f15845.a("errorReading");
                }
            } catch (Exception unused) {
                this.f15845.a("errorReading");
            }
        }
    }

    public interface ILil {
        void a(String str);
    }

    /* JADX INFO: renamed from: io.adjoe.protection.DeviceUtils$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f30475I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f30476IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f30477ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final String f15846IL;

        public final String IL1Iii(EmergencyNumber emergencyNumber) {
            return emergencyNumber.isFromSources(1) ? "network signaling" : emergencyNumber.isFromSources(2) ? "sim" : emergencyNumber.isFromSources(16) ? "platform-maintained database" : emergencyNumber.isFromSources(8) ? "default" : emergencyNumber.isFromSources(4) ? "modem config" : "unknown";
        }

        public final JSONObject ILil() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("number", this.f30476IL1Iii);
            jSONObject.put(ShareConstants.FEED_SOURCE_PARAM, this.f15846IL);
            String str = this.f30477ILil;
            if (str != null && !str.isEmpty()) {
                jSONObject.put("countryIso", this.f30477ILil);
            }
            String str2 = this.f30475I1I;
            if (str2 != null && !str2.isEmpty()) {
                jSONObject.put("mnc", this.f30475I1I);
            }
            return jSONObject;
        }

        public IL(EmergencyNumber emergencyNumber) {
            this.f30476IL1Iii = emergencyNumber.getNumber();
            this.f30477ILil = emergencyNumber.getCountryIso();
            this.f30475I1I = emergencyNumber.getMnc();
            this.f15846IL = IL1Iii(emergencyNumber);
        }
    }

    /* JADX INFO: renamed from: io.adjoe.protection.DeviceUtils$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f30478IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f30479ILil;

        public iILLL1() {
            this.f30478IL1Iii = "errorReading";
            this.f30479ILil = "errorReading";
        }

        public final String IL1Iii() {
            return this.f30478IL1Iii;
        }

        public final String ILil() {
            return this.f30479ILil;
        }

        public iILLL1(String str, String str2) {
            this.f30478IL1Iii = str;
            this.f30479ILil = str2;
        }
    }

    /* JADX INFO: renamed from: io.adjoe.protection.DeviceUtils$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f30480IL1Iii = "errorReading";

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public JSONObject f30481ILil;

        public final void I1I(JSONObject jSONObject) {
            this.f30481ILil = jSONObject;
        }

        public final JSONObject IL1Iii() {
            return this.f30481ILil;
        }

        public final void ILil(String str) {
            this.f30480IL1Iii = str;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final String m10739IL() {
            return this.f30480IL1Iii;
        }
    }

    private static native String drmInfo();

    public static native String[] isEmulator(Context context);

    private static native String registerToken(Context context, String str, RegisterTokenExtra registerTokenExtra, String str2, boolean z);

    private static native String socName();

    static {
        try {
            System.loadLibrary(b.F2);
        } catch (Throwable th) {
            f30471IL1Iii = th;
        }
    }

    public static Throwable I1I() {
        Throwable th = f30471IL1Iii;
        f30471IL1Iii = null;
        return th;
    }

    public static iILLL1 IL1Iii(Context context, String str, RegisterTokenExtra registerTokenExtra, boolean z) {
        String[] strArrSplit = registerToken(context, str, registerTokenExtra, RegisterTokenExtra.class.getDeclaredFields()[0].getName(), z).split(";", -1);
        return strArrSplit.length != 2 ? new iILLL1() : new iILLL1(strArrSplit[0], strArrSplit[1]);
    }

    public static String ILil(String str) {
        try {
            byte[] bArrIL1Iii = iIi1.IL1Iii(str);
            if (bArrIL1Iii == null) {
                return "";
            }
            try {
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrIL1Iii) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (Exception unused) {
                return "error_hashing";
            }
        } catch (NoSuchAlgorithmException unused2) {
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    public static JSONObject Ilil(Context context, C1 c1) throws JSONException {
        boolean z;
        String strSocName;
        String defaultUserAgent;
        String ssid;
        String str;
        ?? arrayList;
        String strReplaceAll = "errorReading";
        JSONObject jSONObject = new JSONObject();
        Point point = new Point(0, 0);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealSize(point);
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        lLi1LL lli1ll = new lLi1LL();
        try {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            String installerPackageName = packageManager.getInstallerPackageName(packageName);
            if (installerPackageName == null) {
                lli1ll.ILil(AbstractJsonLexerKt.NULL);
            } else {
                lli1ll.ILil(installerPackageName);
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(packageName);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("initiatingPackageName", installSourceInfo.getInitiatingPackageName());
                jSONObject2.put("installingPackageName", installSourceInfo.getInstallingPackageName());
                jSONObject2.put("originatingPackageName", installSourceInfo.getOriginatingPackageName());
                if (i >= 33) {
                    jSONObject2.put("packageSource", installSourceInfo.getPackageSource());
                }
                lli1ll.I1I(jSONObject2);
            }
        } catch (Throwable unused) {
        }
        int i2 = Build.VERSION.SDK_INT;
        jSONObject.put("abis", TextUtils.join(",", Build.SUPPORTED_ABIS));
        jSONObject.put("androidVersion", Build.VERSION.RELEASE);
        jSONObject.put("appVersion", 114);
        jSONObject.put("architecture", System.getProperty("os.arch"));
        jSONObject.put("buildNumber", Build.DISPLAY);
        jSONObject.put("dataDir", context.getApplicationInfo().dataDir);
        jSONObject.put("deviceName", Build.DEVICE);
        jSONObject.put("displayHeight", point.y);
        jSONObject.put("displayWidth", point.x);
        jSONObject.put("installerPackageName", lli1ll.m10739IL());
        jSONObject.put("installSourceInfo", lli1ll.IL1Iii());
        jSONObject.put("locale", Locale.getDefault().toString());
        jSONObject.put("modelName", Build.MODEL);
        jSONObject.put("osApiLevel", i2);
        jSONObject.put("osVersion", System.getProperty("os.version"));
        jSONObject.put("productName", Build.PRODUCT);
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        int i3 = 0;
        while (true) {
            if (i3 >= 9) {
                z = false;
                break;
            }
            if (new File(strArr[i3]).exists()) {
                z = true;
                break;
            }
            i3++;
        }
        jSONObject.put("rooted", z);
        jSONObject.put("timeZone", new SimpleDateFormat("ZZZZZ", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
        jSONObject.put("deviceType", context.getResources().getBoolean(R$bool.isTablet) ? "tablet" : "phone");
        try {
            strSocName = socName();
        } catch (Throwable unused2) {
            strSocName = "errorReading";
        }
        jSONObject.put("socName", strSocName);
        jSONObject.put("userAgentSystem", System.getProperty("http.agent"));
        if (telephonyManager != null) {
            String str2 = "UNDEFINED";
            switch (telephonyManager.getSimState()) {
                case 0:
                    str = "UNKNOWN";
                    break;
                case 1:
                    str = "STATE_ABSENT";
                    break;
                case 2:
                    str = "PIN_REQUIRED";
                    break;
                case 3:
                    str = "PUK_REQUIRED";
                    break;
                case 4:
                    str = "NETWORK_LOCKED";
                    break;
                case 5:
                    str = "READY";
                    break;
                case 6:
                    str = "NOT_READY";
                    break;
                case 7:
                    str = "PERM_DISABLED";
                    break;
                case 8:
                    str = "CARD_IO_ERROR";
                    break;
                case 9:
                    str = "CARD_RESTRICTED";
                    break;
                default:
                    str = "UNDEFINED";
                    break;
            }
            jSONObject.put("simState", str);
            jSONObject.put("networkOperatorName", telephonyManager.getNetworkOperatorName());
            jSONObject.put("simOperatorName", telephonyManager.getSimOperatorName());
            jSONObject.put("networkCountryIso", telephonyManager.getNetworkCountryIso());
            jSONObject.put("simCountryIso", telephonyManager.getSimCountryIso());
            jSONObject.put("networkOperator", telephonyManager.getNetworkOperator());
            jSONObject.put("simOperator", telephonyManager.getSimOperator());
            int phoneType = telephonyManager.getPhoneType();
            if (phoneType == 0) {
                str2 = "NONE";
            } else if (phoneType == 1) {
                str2 = "GSM";
            } else if (phoneType == 2) {
                str2 = "CDMA";
            } else if (phoneType == 3) {
                str2 = "SIP";
            }
            jSONObject.put("phoneType", str2);
            jSONObject.put("emergencyNumbers", JSONObject.NULL);
            if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                Map emergencyNumberList = telephonyManager.getEmergencyNumberList();
                JSONArray jSONArray = new JSONArray();
                Iterator it = emergencyNumberList.entrySet().iterator();
                while (it.hasNext()) {
                    List list = (List) ((Map.Entry) it.next()).getValue();
                    if (list == null || list.isEmpty()) {
                        arrayList = Collections.EMPTY_LIST;
                    } else {
                        arrayList = new ArrayList(list.size());
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new IL(L11I.IL1Iii(it2.next())));
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        jSONArray.put(((IL) it3.next()).ILil());
                    }
                }
                jSONObject.put("emergencyNumbers", jSONArray);
            }
        }
        try {
            defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        } catch (AndroidRuntimeException unused3) {
            defaultUserAgent = "errorReading";
        }
        jSONObject.put("userAgentWebView", defaultUserAgent);
        if (c1 != null) {
            jSONObject.put("libraryVersion", c1.I1I());
            jSONObject.put("externalVersion", c1.ILil());
            jSONObject.put("clientAppVersion", c1.IL1Iii());
        }
        String[] strArrIsEmulator = new String[1];
        try {
            strArrIsEmulator = isEmulator(context);
        } catch (Throwable unused4) {
            strArrIsEmulator[0] = "EXCEPTION_JAVA";
        }
        jSONObject.put("emulatorFlags", AbstractC1805ILI.IL1Iii(", ", strArrIsEmulator));
        jSONObject.put("buildNumber", Build.VERSION.INCREMENTAL);
        int i4 = Build.VERSION.SDK_INT;
        String str3 = "";
        if (i4 < 27) {
            strReplaceAll = "apiVersionTooLow";
        } else if ((i4 < 29 || ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != -1) && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != -1) {
            WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo != null && (ssid = connectionInfo.getSSID()) != null && !ssid.isEmpty() && !"<unknown ssid>".equals(ssid)) {
                strReplaceAll = ssid.replaceAll("\"", "");
            }
        } else {
            strReplaceAll = "permissionDenied";
        }
        if (!strReplaceAll.isEmpty()) {
            jSONObject.put("wifiName", strReplaceAll);
        }
        List<Sensor> sensorList = ((SensorManager) context.getSystemService("sensor")).getSensorList(-1);
        ArrayList arrayList2 = new ArrayList(sensorList.size());
        Iterator<Sensor> it4 = sensorList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(it4.next().getName());
        }
        jSONObject.put("sensors", new JSONArray((Collection) arrayList2));
        jSONObject.put("isScreenActive", ((PowerManager) context.getSystemService("power")).isInteractive());
        int i5 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        if (i5 >= 0) {
            jSONObject.put("screenBrightness", i5);
        }
        int i6 = Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode", -1);
        if (i6 == 0) {
            str3 = "manual";
        } else if (i6 == 1) {
            str3 = AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_AUTOMATIC;
        }
        if (!str3.isEmpty()) {
            jSONObject.put("screenBrightnessMode", str3);
        }
        jSONObject.put("isUSBDebuggingEnabled", Settings.System.getInt(context.getContentResolver(), "adb_enabled", -1) > 0);
        jSONObject.put("batteryInfo", lIlii.ILil.m10758IiL(lIlii.ILil.m10759iILLL1(lIlii.ILil.m10760lLi1LL(lIlii.ILil.Ilil(lIlii.ILil.m10757IL(lIlii.ILil.I1I(lIlii.ILil.ILil(lIlii.ILil.IL1Iii(new lIlii.ILil((BatteryManager) context.getSystemService("batterymanager"), context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))))))))))).IL1Iii());
        return jSONObject;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static JSONArray m10732IL(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Collection collectionI1I = iLiIi.LlLI1.I1I(iLiIi.llliI.IL1Iii(context).iterator());
        JSONArray jSONArray = new JSONArray();
        Iterator it = collectionI1I.iterator();
        while (it.hasNext()) {
            jSONArray.put(((iLiIi.LL1IL) it.next()).IL1Iii());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m10733iILLL1(Context context, ILil iLil) {
        AsyncTask.execute(new IL1Iii(context, iLil));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static JSONObject m10734lLi1LL(Context context, String str, String str2, String str3, boolean z) throws JSONException {
        boolean z2 = context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        JSONObject jSONObject = new JSONObject();
        if (z2) {
            jSONObject.put("advertisingId", str3);
        }
        jSONObject.put("advertisingIdHashed", ILil(str3));
        jSONObject.put("androidId", string);
        jSONObject.put("client", context.getPackageName());
        jSONObject.put("externalUserId", str);
        jSONObject.put("clientUserId", str2);
        I1I i1i = new I1I();
        if (!z) {
            try {
                String strDrmInfo = drmInfo();
                if (!strDrmInfo.equals("")) {
                    String[] strArrSplit = strDrmInfo.split(";", -1);
                    if (strArrSplit.length == 4) {
                        i1i.ILil(strArrSplit[0]);
                        i1i.m10735IL(strArrSplit[1]);
                        i1i.m10738lLi1LL(strArrSplit[2]);
                        i1i.m10736IiL(strArrSplit[3]);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("deviceId", i1i.IL1Iii());
        jSONObject2.put("provisioningId", i1i.I1I());
        jSONObject2.put("securityLevel", i1i.Ilil());
        jSONObject2.put("systemId", i1i.m10737iILLL1());
        jSONObject.put("widevine", jSONObject2);
        return jSONObject;
    }
}
