package io.adjoe.sdk.internal;

import android.app.AppOpsManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.d2.a;
import com.smartdigimkt.y4.g;
import io.adjoe.core.net.e0;
import io.adjoe.core.net.x;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.protection.AdjoeProtectionNativeException;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.I11L;
import io.adjoe.sdk.internal.IL1Iii;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;
import p034Il.AbstractC1215lL;
import p034Il.AbstractC1217LLlI1;
import p034Il.C1214ili;
import p034Il.IIi;
import p034Il.L1li1;
import p034Il.LlIl;
import p034Il.iI1iI;
import p034Il.iILLl;
import p034Il.iIlL1;
import p034Il.iliiL;
import p139il1Li.L111;
import p139il1Li.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class I11L {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final DateTimeFormatter f30561IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String f30562ILil;

    public class I1I extends iliiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30563IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ llI f30564ILil;

        public I1I(Context context, llI lli2) {
            this.f30563IL1Iii = context;
            this.f30564ILil = lli2;
        }

        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
            if (xVar.a != 404) {
                super.IL1Iii(xVar);
                throw null;
            }
            iIlL1.m1231il(I11L.f30562ILil, "No usages for this user", xVar);
            this.f30564ILil.m10916lLi1LL("an", Boolean.TRUE);
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(JSONObject jSONObject) {
            iIlL1.I1I(I11L.f30562ILil, "JSONObject " + jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AppUsages");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            C3403lIII c3403lIIIIL1Iii = C3403lIII.f30629ILil.IL1Iii(this.f30563IL1Iii);
            ArrayList arrayList = new ArrayList(jSONObjectOptJSONObject.length());
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                long jOptLong = jSONObjectOptJSONObject.optLong(next);
                L1li1 l1li1M10900llL1ii = c3403lIIIIL1Iii.m10900llL1ii(next);
                if (l1li1M10900llL1ii != null) {
                    l1li1M10900llL1ii.m1187ILl(jOptLong);
                    arrayList.add(l1li1M10900llL1ii);
                }
            }
            c3403lIIIIL1Iii.LlLI1(arrayList);
            this.f30564ILil.m10916lLi1LL("an", Boolean.TRUE);
            iIlL1.I1I(I11L.f30562ILil, "Requested data for previously installed apps");
        }
    }

    public class ILil extends iliiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30565IL1Iii;

        public ILil(Context context) {
            this.f30565IL1Iii = context;
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(JSONObject jSONObject) {
            iIlL1.I1I(I11L.f30562ILil, "JSONObject " + jSONObject);
            HashSet hashSet = new HashSet();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Apps");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("RewardConfigs");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
                    return;
                }
                try {
                    C3403lIII c3403lIIIIL1Iii = C3403lIII.f30629ILil.IL1Iii(this.f30565IL1Iii);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(next);
                        L1li1 l1li1M10900llL1ii = c3403lIIIIL1Iii.m10900llL1ii(next);
                        if (l1li1M10900llL1ii == null) {
                            l1li1M10900llL1ii = new L1li1();
                            hashSet.add(next);
                            l1li1M10900llL1ii.m1188IL(jSONObject2.optString("CampaignType"));
                        }
                        l1li1M10900llL1ii.I11li1(next);
                        l1li1M10900llL1ii.iIi1(jSONObject2.getString("AppTitle"));
                        l1li1M10900llL1ii.m1192L11I(true);
                        l1li1M10900llL1ii.Ilil(jSONObject2.optBoolean("HideEngagementNotification"));
                        l1li1M10900llL1ii.m1194iILLL1(I11L.m10828li11(jSONObject2.getString("InstalledAt")).getTime());
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            int i = 0;
                            int iIlil = -1;
                            while (i < jSONArrayOptJSONArray.length()) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                                JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                                iI1iI ii1ii = new iI1iI();
                                ii1ii.m1222iILLL1(next);
                                HashSet hashSet2 = hashSet;
                                ii1ii.ILil(jSONObjectOptJSONObject3.optInt("Level"));
                                long j = jCurrentTimeMillis;
                                ii1ii.I1I(jSONObjectOptJSONObject3.optLong("Seconds"));
                                ii1ii.m1223lLi1LL(jSONObjectOptJSONObject3.optLong("Coins"));
                                ii1ii.m1219IL(jSONObjectOptJSONObject3.optString("Currency"));
                                if (ii1ii.Ilil() > iIlil) {
                                    iIlil = ii1ii.Ilil();
                                }
                                arrayList2.add(ii1ii);
                                i++;
                                jSONObjectOptJSONObject2 = jSONObject3;
                                hashSet = hashSet2;
                                jCurrentTimeMillis = j;
                            }
                            JSONObject jSONObject4 = jSONObjectOptJSONObject2;
                            HashSet hashSet3 = hashSet;
                            long j2 = jCurrentTimeMillis;
                            if (iIlil > -1) {
                                c3403lIIIIL1Iii.m10896iILLL1(next, iIlil);
                            }
                            arrayList.add(l1li1M10900llL1ii);
                            jSONObjectOptJSONObject2 = jSONObject4;
                            hashSet = hashSet3;
                            jCurrentTimeMillis = j2;
                        }
                    }
                    c3403lIIIIL1Iii.LlLI1(arrayList);
                    c3403lIIIIL1Iii.iIlLiL(arrayList2);
                    iIlL1.I1I(I11L.f30562ILil, "Created " + arrayList.size() + " previously installed campaigns with " + arrayList2.size() + " reward levels in " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                } catch (Exception e) {
                    e = e;
                    iIlL1.m1230lLi1LL(I11L.f30562ILil, e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.I11L$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {
        public static String IL1Iii(Context context) {
            return context.getFilesDir().getAbsolutePath() + "/adjoe/ow";
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static boolean m10796IIiI(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (str.length() < 24) {
                return false;
            }
            if (str.trim().matches("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}([+-]\\d{2}:\\d{2}|Z)$")) {
                return true;
            }
        } catch (Exception e) {
            iIlL1.m1231il(f30562ILil, "Date time format isn't valid.", e);
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m10802IiL(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static int m10804L111(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty() && !"error_reading".equals(str)) {
                    return (Integer.parseInt(str.substring(str.length() - 3), 16) % 3) + 1;
                }
            } catch (Exception e) {
                iIlL1.m1230lLi1LL(f30562ILil, e);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static boolean m10805LIl() {
        try {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
            for (int i = 0; i < 9; i++) {
                if (new File(strArr[i]).exists()) {
                    return true;
                }
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
        }
        return false;
    }

    public static String Lil(String str, int i) {
        if (str != null) {
            try {
                if (!str.trim().isEmpty()) {
                    return String.format(Locale.US, "%0" + i + "d", Integer.valueOf(Integer.parseInt(str)));
                }
            } catch (Exception e) {
                iIlL1.m1231il(f30562ILil, "Trying to add the missing zeros to the number failed.", e);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("0");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m10811L11I(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static int iIilII1(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static boolean m10823lIII(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() > 0;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue() > 0;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() > 0.0d;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue() > 0.0f;
        }
        if (obj instanceof String) {
            return !((String) obj).isEmpty();
        }
        return false;
    }

    public static String llI(PackageManager packageManager, String str) {
        Signature[] apkContentsSigners;
        StringBuilder sb = new StringBuilder();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageManager.getPackageInfo(str, C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
                if (signingInfo == null) {
                    return "error_reading";
                }
                apkContentsSigners = signingInfo.getApkContentsSigners();
            } else {
                apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
            }
            if (apkContentsSigners == null) {
                return "error_reading";
            }
            try {
                for (Signature signature : apkContentsSigners) {
                    for (byte b : MessageDigest.getInstance("SHA-256").digest(signature.toByteArray())) {
                        sb.append(String.format("%02x", Byte.valueOf(b)));
                    }
                    sb.append(";");
                }
                sb.setLength(sb.length() - 1);
                return sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                return "error_reading";
            }
        } catch (Exception e) {
            iIlL1.m1226IiL(f30562ILil, p139il1Li.I1I.IL1Iii("Error getting signature for package ", str), e);
            return "error_reading";
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public class IL1Iii implements AdjoeProtectionLibrary.IL1Iii {
        @Override // io.adjoe.protection.AdjoeProtectionLibrary.IL1Iii
        public final void onError(Exception exc) {
            String message = exc.getMessage();
            if (message != null && message.contains("already initializing")) {
                return;
            }
            iIlL1.m1231il(I11L.f30562ILil, "Error while initializing Adjoe protection library", exc);
            Intrinsics.checkNotNullParameter("protection-init", "category");
            new iIi1("protection-init", null).ILil("Error Callback on Protection Init").m10884iILLL1(exc).m10883IiL();
        }

        @Override // io.adjoe.protection.AdjoeProtectionLibrary.IL1Iii
        public final void onFinished() {
            iIlL1.m1228L11I(I11L.f30562ILil, "Successfully initialized Adjoe protection library");
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.I11L$I丨L, reason: invalid class name */
    public static /* synthetic */ class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30566IL1Iii;

        static {
            int[] iArr = new int[Playtime.CampaignType.values().length];
            f30566IL1Iii = iArr;
            try {
                iArr[Playtime.CampaignType.ORGANIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30566IL1Iii[Playtime.CampaignType.AFFILIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30566IL1Iii[Playtime.CampaignType.INCENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30566IL1Iii[Playtime.CampaignType.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30566IL1Iii[Playtime.CampaignType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        try {
        } catch (Exception e) {
            iIlL1.m1226IiL(f30562ILil, "Exception while constructing date formatter", e);
        }
        DateTimeFormatter dateTimeFormatterOfPattern = Build.VERSION.SDK_INT >= 26 ? DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ") : null;
        f30561IL1Iii = dateTimeFormatterOfPattern;
        f30562ILil = I11L.class.getSimpleName();
    }

    public static Point I1(Context context) {
        Point point = new Point();
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            point.x = displayMetrics.widthPixels;
            point.y = displayMetrics.heightPixels;
            windowManager.getDefaultDisplay().getRealSize(point);
            return point;
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return point;
        }
    }

    public static void I11L(Context context, llI lli2) {
        try {
            C3402ILl c3402ILl = C3402ILl.f30577IL1Iii;
            c3402ILl.m10856IL().m10929lLi1LL(context, new ILil(context));
            c3402ILl.m10856IL().I11L(context, new I1I(context, lli2));
        } catch (d1 e) {
            iIlL1.m1231il(f30562ILil, "PlaytimeClientException while retrieving data for previously installed apps", e);
        } catch (Exception e2) {
            iIlL1.m1226IiL(f30562ILil, "Exception while retrieving data for previously installed apps", e2);
        }
        iIlL1.I1I(f30562ILil, "Requested data for previously installed apps");
    }

    public static void I11li1(final Context context, final PlaytimeParams playtimeParams, final PlaytimeInitialisationListener playtimeInitialisationListener) {
        final llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
        if (((Boolean) lliIL1Iii.m10913IL("i", Boolean.class, Boolean.FALSE)).booleanValue()) {
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationFinished();
            }
        } else {
            lliIL1Iii.m10916lLi1LL("i", Boolean.TRUE);
            lliIL1Iii.m10916lLi1LL("j", m10822lIiI(System.currentTimeMillis()));
            lliIL1Iii.m10916lLi1LL("k", Integer.valueOf(Playtime.getVersion()));
            AdjoeProtectionLibrary.iIlLiL(context, true);
            p139il1Li.iIlLiL.f30838IL1Iii.IL1Iii().execute(new Runnable() { // from class: I丨l.lL
                @Override // java.lang.Runnable
                public final void run() {
                    I11L.m10833lL(context, playtimeParams, playtimeInitialisationListener, lliIL1Iii);
                }
            });
        }
    }

    public static AdjoeProtectionLibrary.CampaignType ILL(Playtime.CampaignType campaignType) {
        if (campaignType == null) {
            return AdjoeProtectionLibrary.CampaignType.NONE;
        }
        int i = IL.f30566IL1Iii[campaignType.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? AdjoeProtectionLibrary.CampaignType.NONE : AdjoeProtectionLibrary.CampaignType.NETWORK : AdjoeProtectionLibrary.CampaignType.INCENT : AdjoeProtectionLibrary.CampaignType.AFFILIATE : AdjoeProtectionLibrary.CampaignType.ORGANIC;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static String m10797ILLIi(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            double d = displayMetrics.widthPixels / displayMetrics.xdpi;
            double d2 = displayMetrics.heightPixels / displayMetrics.ydpi;
            return Math.sqrt((d2 * d2) + (d * d)) >= 6.7d ? "tablet" : "phone";
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return "error";
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m10798ILl(PackageManager packageManager, String str) {
        int i = Build.VERSION.SDK_INT;
        String originatingPackageName = "unknown";
        if (i >= 30) {
            try {
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(str);
                if (installSourceInfo.getInitiatingPackageName() != null) {
                    originatingPackageName = installSourceInfo.getInitiatingPackageName();
                } else if (installSourceInfo.getOriginatingPackageName() != null) {
                    originatingPackageName = installSourceInfo.getOriginatingPackageName();
                }
            } catch (PackageManager.NameNotFoundException e) {
                iIlL1.m1226IiL(f30562ILil, "Called get Installer. Package name \"" + str + "\" is unknown. It can not detect the install source", e);
                return "unknown";
            }
        } else if (packageManager.getInstallerPackageName(str) != null) {
            originatingPackageName = packageManager.getInstallerPackageName(str);
        }
        String str2 = f30562ILil;
        StringBuilder sb = new StringBuilder();
        sb.append("Called get Installer on \"");
        sb.append(str);
        sb.append("\" with SDK_INIT version = \"");
        sb.append(i);
        sb.append("\" and Installer: \"");
        iIlL1.m1228L11I(str2, p139il1Li.lLi1LL.IL1Iii(sb, originatingPackageName, "\""));
        return originatingPackageName;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static String m10799I(Context context) {
        int phoneType;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager == null || (phoneType = telephonyManager.getPhoneType()) == 0) ? "unknown" : phoneType != 1 ? phoneType != 2 ? phoneType != 3 ? String.valueOf(phoneType) : "SIP" : "CDMA" : "GSM";
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return "unknown";
        }
    }

    public static void LI11(Context context) throws Exception {
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context.getApplicationContext());
            String id = advertisingIdInfo.getId();
            boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            lliIL1Iii.m10916lLi1LL("ilate", Boolean.valueOf(zIsLimitAdTrackingEnabled));
            String str = (String) lliIL1Iii.m10913IL("c", String.class, null);
            if (str != null && !AbstractC1215lL.m1244IiL(str) && zIsLimitAdTrackingEnabled) {
                iIlL1.m1226IiL(f30562ILil, "OldGaid exist but AdTracking is limited", new PlaytimeException("Old Gaid exist"));
            }
            if (AbstractC1215lL.Ilil(id)) {
                lliIL1Iii.m10916lLi1LL("c", id);
                iIlL1.m1228L11I(f30562ILil, "GAID is valid and is saved");
            } else {
                lliIL1Iii.m10916lLi1LL("c", "00000000-0000-0000-0000-000000000000");
                iIlL1.m1228L11I(f30562ILil, "GAID is invalid. Setting it manually to all 0s");
            }
            if (zIsLimitAdTrackingEnabled || !AbstractC1215lL.m1244IiL(id)) {
                return;
            }
            m10812LlLLL(id);
        } catch (Exception e) {
            if (((String) lliIL1Iii.m10913IL("c", String.class, null)) != null) {
                iIlL1.m1231il(f30562ILil, "Unsuccessful refresh of GAID, while the shared-preferences contains value from previous calls", new IllegalStateException("Unsuccessful refresh of GAID"));
            }
            throw e;
        }
    }

    public static boolean LL1IL(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Locale LLL(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : context.getResources().getConfiguration().locale;
    }

    public static void LiL1(final Context context) {
        final llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
        Boolean bool = Boolean.FALSE;
        if (((Boolean) lliIL1Iii.m10913IL("am", Boolean.class, bool)).booleanValue() || ((Boolean) lliIL1Iii.m10913IL("an", Boolean.class, bool)).booleanValue()) {
            return;
        }
        iIlL1.I1I(f30562ILil, "Requesting data for previously installed apps");
        p139il1Li.iIlLiL.f30838IL1Iii.IL1Iii().execute(new Runnable() { // from class: I丨l.丨i1丨1i
            @Override // java.lang.Runnable
            public final void run() {
                I11L.I11L(context, lliIL1Iii);
            }
        });
    }

    public static String Liil1L1l(Context context) {
        if (context == null) {
            return "";
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                return bundle.getString("adjoe_integration_type", "basic");
            }
        } catch (Exception e) {
            Intrinsics.checkNotNullParameter("custom-integration", "category");
            iIi1 iii1ILil = new iIi1("custom-integration", null).ILil("unable to read manifest meta data");
            e0 e0Var = e0.a;
            iii1ILil.IL1Iii().m10884iILLL1(e).m10883IiL();
        }
        return "basic";
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static void m10807LlIl() {
        String str = Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static String m10808LlLiLL(Context context) {
        String networkOperator;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && (networkOperator = telephonyManager.getNetworkOperator()) != null) {
                if (!networkOperator.isEmpty()) {
                    return networkOperator;
                }
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static void m10810L1l(final Context context, final JSONArray jSONArray) {
        l.I1I(new Function0() { // from class: I丨l.iI丨Li丨lI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I11L.m10825llL1ii(context, jSONArray);
            }
        });
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m10812LlLLL(String str) {
        String str2 = f30562ILil;
        StringBuilder sbIL1Iii = L111.IL1Iii("Non opt-out device has zero/null Google advertising id with gaid ");
        sbIL1Iii.append(String.valueOf(str));
        iIlL1.m1226IiL(str2, sbIL1Iii.toString(), new IllegalStateException("Non opt-out device has zero/null Google advertising gaid"));
    }

    public static String i1() {
        try {
            return Build.VERSION.SDK_INT >= 26 ? ZoneId.systemDefault().getId() : TimeZone.getDefault().getID();
        } catch (Exception e) {
            iIlL1.m1226IiL(f30562ILil, "Exception while retrieving system default TZ identifier.", e);
            return null;
        }
    }

    public static String iI(Context context) {
        String networkCountryIso;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && (networkCountryIso = telephonyManager.getNetworkCountryIso()) != null) {
                if (!networkCountryIso.isEmpty()) {
                    return networkCountryIso;
                }
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static boolean m10813iI1iI(String str) {
        return str == null || str.isEmpty() || str.equals(AbstractJsonLexerKt.NULL) || str.equals(AdError.UNDEFINED_DOMAIN);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Context m10815iILLL1(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext();
        } catch (Exception e) {
            iIlL1.m1231il(f30562ILil, "Exception while retrieving App Context.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static String m10816iILilI(Context context) {
        String simCountryIso;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && (simCountryIso = telephonyManager.getSimCountryIso()) != null) {
                if (!simCountryIso.isEmpty()) {
                    return simCountryIso;
                }
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static long m10817iiIIi11(Context context) {
        try {
            return Build.VERSION.SDK_INT >= 28 ? context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode() : context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static String m10818ili11(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return connectivityManager == null ? "unknown" : iILLl.I1I(context, connectivityManager);
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return "unknown";
        }
    }

    public static boolean ill1LI1l(Context context) {
        if (Build.VERSION.SDK_INT <= 29) {
            return false;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion > 29;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static String m10819ill(String str) {
        if (str == null || str.isEmpty() || str.equals("error_reading")) {
            return "error_reading";
        }
        try {
            try {
                return AbstractC1217LLlI1.IL1Iii(MessageDigest.getInstance("SHA-256").digest(str.getBytes(AbstractC1215lL.f21980IL1Iii)));
            } catch (Exception e) {
                iIlL1.m1230lLi1LL(f30562ILil, e);
                return "error_hashing";
            }
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static void m10820l1IIi1(final Context context, final PlaytimeInitialisationListener playtimeInitialisationListener) {
        p139il1Li.iIlLiL.f30838IL1Iii.IL1Iii().execute(new Runnable() { // from class: I丨l.l1Lll
            @Override // java.lang.Runnable
            public final void run() {
                I11L.iIlLiL(context, playtimeInitialisationListener);
            }
        });
    }

    public static void l1Lll(Context context) throws AdjoeProtectionNativeException {
        Playtime.CampaignType campaignTypeValueOf;
        String str = "protection-init";
        Context applicationContext = context.getApplicationContext();
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(applicationContext);
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str2 = (String) lliIL1Iii.m10913IL("h", String.class, null);
        String str3 = (String) lliIL1Iii.m10913IL("f", String.class, null);
        String str4 = (String) lliIL1Iii.m10913IL(g.p, String.class, null);
        String str5 = (String) lliIL1Iii.m10913IL(CmcdData.STREAMING_FORMAT_SS, String.class, null);
        if (str5 != null) {
            try {
                campaignTypeValueOf = Playtime.CampaignType.valueOf(str5);
            } catch (Exception e) {
                iIlL1.m1231il(f30562ILil, "Unknown campaign type \"" + str5 + "\"", e);
                campaignTypeValueOf = null;
            }
        } else {
            campaignTypeValueOf = null;
        }
        AdjoeProtectionLibrary.iIi1(str4);
        try {
            AdjoeProtectionLibrary.m10728llL1ii(applicationContext, str2, str3, Playtime.getVersionName(), ILL(campaignTypeValueOf), Boolean.TRUE.equals(lliIL1Iii.m10913IL("config_DisableDrm", Boolean.class, Boolean.FALSE)), new IL1Iii());
        } catch (AdjoeProtectionNativeException e2) {
            Intrinsics.checkNotNullParameter("protection-init", "category");
            new iIi1(str, defaultConstructorMarker).ILil("Native Library Exception on Protection Init").m10884iILLL1(e2).m10883IiL();
            throw e2;
        } catch (Exception e3) {
            Intrinsics.checkNotNullParameter("protection-init", "category");
            new iIi1(str, defaultConstructorMarker).ILil("Exception on Protection Init").m10884iILLL1(e3).m10883IiL();
        }
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static boolean m10821lIIiIlL(Context context) {
        try {
            if (((KeyguardManager) context.getSystemService("keyguard")).isKeyguardLocked()) {
                return false;
            }
            return ((PowerManager) context.getSystemService("power")).isInteractive();
        } catch (Exception e) {
            iIlL1.m1231il(f30562ILil, "Exception while retrieving screen-on status", e);
            return true;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m10822lIiI(long j) {
        int i;
        String str;
        DateTimeFormatter dateTimeFormatter;
        String str2;
        String str3;
        Matcher matcher;
        char c;
        String strLil;
        char c2;
        String strLil2;
        char c3;
        String str4;
        String strM10836LLlI1;
        ZoneId zoneIdSystemDefault;
        DateTimeFormatter dateTimeFormatter2;
        if (j == 0 && Objects.equals(i1(), "Africa/Monrovia")) {
            return "1970-01-01T01:00:00.000+00:00";
        }
        Date date = new Date(j);
        try {
            try {
            } catch (Exception e) {
                iIlL1.m1226IiL(f30562ILil, "Exception while retrieving system default TZ.", e);
            }
            zoneIdSystemDefault = Build.VERSION.SDK_INT >= 26 ? ZoneId.systemDefault() : null;
        } catch (Exception e2) {
            iIlL1.m1231il(f30562ILil, "Error while formatting Date as ISO8601-Zone String", e2);
        }
        String str5 = (Build.VERSION.SDK_INT < 26 || (dateTimeFormatter2 = f30561IL1Iii) == null || zoneIdSystemDefault == null) ? null : dateTimeFormatter2.format(date.toInstant().atZone(zoneIdSystemDefault));
        if (str5 == null) {
            try {
            } catch (Exception e3) {
                iIlL1.m1231il(f30562ILil, "Error while formatting Date as ISO8601 UTC String", e3);
            }
            if (Build.VERSION.SDK_INT < 26 || (dateTimeFormatter = f30561IL1Iii) == null) {
                i = 2;
                str = null;
            } else {
                str = dateTimeFormatter.withZone(ZoneId.from(ZoneOffset.UTC)).format(date.toInstant());
                i = 2;
            }
        } else {
            str = str5;
            i = 1;
        }
        if (str == null) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ", Locale.US).format(new Date(j));
            } catch (Exception unused) {
                iIlL1.m1229iILLL1(f30562ILil, "Could not serialize using fallback zoned date formatter");
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    return simpleDateFormat.format(new Date(j));
                } catch (Exception unused2) {
                    iIlL1.m1229iILLL1(f30562ILil, "Could not serialize using fallback date formatter");
                    return null;
                }
            }
        }
        if (m10796IIiI(str)) {
            return str;
        }
        try {
            matcher = Pattern.compile("^(\\d{4})-*(\\d{1,2})-*(\\d{1,2})T+(\\d{1,2}):*(\\d{1,2}):*(\\d{1,2})\\.+(\\d{1,3})?([+-]*|Z)?(\\d{0,2})?[+-]*:?[+-]*(\\d{0,2})?$").matcher(str);
        } catch (Exception e4) {
            iIlL1.m1231il(f30562ILil, "The ISO 8601 Timestamp is wrong and couldn't be corrected.", e4);
        }
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            Charset charset = AbstractC1215lL.f21980IL1Iii;
            String strGroup2 = (strGroup != null ? strGroup.length() : 0) != 4 ? "1970" : matcher.group(1);
            String strLil3 = matcher.group(2) == null ? "01" : Lil(matcher.group(2), 2);
            String strLil4 = matcher.group(3) == null ? "01" : Lil(matcher.group(3), 2);
            String strLil5 = matcher.group(4) == null ? "00" : Lil(matcher.group(4), 2);
            if (matcher.group(5) == null) {
                c = 4;
                strLil = "00";
            } else {
                c = 4;
                strLil = Lil(matcher.group(5), 2);
            }
            if (matcher.group(6) == null) {
                c2 = 5;
                strLil2 = "00";
            } else {
                c2 = 5;
                strLil2 = Lil(matcher.group(6), 2);
            }
            String strLil6 = matcher.group(7) == null ? "000" : Lil(matcher.group(7), 3);
            if (matcher.group(8) != null) {
                c3 = 3;
                if ("Z".equals(matcher.group(8))) {
                    str4 = "Z";
                }
                strM10836LLlI1 = str4;
                if (!"Z".equals(strM10836LLlI1) && strM10836LLlI1.length() != 6) {
                    strM10836LLlI1 = m10836LLlI1();
                }
                Object[] objArr = new Object[8];
                objArr[0] = strGroup2;
                objArr[1] = strLil3;
                objArr[2] = strLil4;
                objArr[c3] = strLil5;
                objArr[c] = strLil;
                objArr[c2] = strLil2;
                objArr[6] = strLil6;
                objArr[7] = strM10836LLlI1;
                str2 = String.format("%s-%s-%sT%s:%s:%s.%s%s", objArr);
            } else {
                c3 = 3;
            }
            boolean z = AbstractC1215lL.I1I(matcher.group(8)) && AbstractC1215lL.I1I(matcher.group(9)) && AbstractC1215lL.I1I(matcher.group(10));
            str4 = "";
            String strGroup3 = !AbstractC1215lL.I1I(matcher.group(8)) ? matcher.group(8) : "";
            if (!z) {
                if ((strGroup3 != null ? strGroup3.length() : 0) >= 1 && ((strGroup3.matches("^\\++$") || strGroup3.matches("^-+$")) && !AbstractC1215lL.I1I(matcher.group(9)) && !AbstractC1215lL.I1I(matcher.group(10)))) {
                    str4 = strGroup3.substring(0, 1) + Lil(matcher.group(9), 2) + ":" + Lil(matcher.group(10), 2);
                }
            }
            strM10836LLlI1 = str4;
            if (!"Z".equals(strM10836LLlI1)) {
                strM10836LLlI1 = m10836LLlI1();
            }
            Object[] objArr2 = new Object[8];
            objArr2[0] = strGroup2;
            objArr2[1] = strLil3;
            objArr2[2] = strLil4;
            objArr2[c3] = strLil5;
            objArr2[c] = strLil;
            objArr2[c2] = strLil2;
            objArr2[6] = strLil6;
            objArr2[7] = strM10836LLlI1;
            str2 = String.format("%s-%s-%sT%s:%s:%s.%s%s", objArr2);
        } else {
            str2 = str;
        }
        if (!m10796IIiI(str2)) {
            i++;
        }
        PlaytimeException playtimeException = new PlaytimeException("Malformed Timestamp");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Timestamp.sectionerrorcode", i);
            jSONObject.put("Timestamp.malformed", str);
            jSONObject.put("Timestamp.fixed", str2);
            jSONObject.put("Timestamp.zoneid", i1());
            jSONObject.put("Timestamp.zoneoffset", m10836LLlI1());
            jSONObject.put("Timestamp.unix", j);
            jSONObject.put("Timestamp.sdkinit", Build.VERSION.SDK_INT);
            str3 = "Malformed Timestamp: " + jSONObject.toString();
        } catch (Exception e5) {
            iIlL1.m1231il(f30562ILil, "Json Object couldn't be finalized.", e5);
            str3 = "Malformed Timestamp: Timestamp.sectionerrorcode: " + i + "Timestamp.malformed: " + str + "Timestamp.fixed: " + str2 + "Timestamp.zoneid: " + i1() + "Timestamp.zoneoffset: " + m10836LLlI1() + "Timestamp.unix: " + j + "Timestamp.sdkinit: " + Build.VERSION.SDK_INT;
        }
        Intrinsics.checkNotNullParameter("usage-collection", "category");
        iIi1 iii1 = new iIi1("usage-collection", null);
        iii1.ILil(str3);
        iii1.m10884iILLL1(playtimeException);
        iii1.m10883IiL();
        return str2;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static void m10824lIlii(final Context context) {
        l.I1I(new Function0() { // from class: I丨l.iiIIi丨11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I11L.m10814iIl1il(context);
            }
        });
    }

    public static boolean lL(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            iIlL1.I1I(f30562ILil, "hasNetworkConnection: false due to null connectivityManager");
            return false;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            iIlL1.I1I(f30562ILil, "hasNetworkConnection: false due to null Network");
            return false;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(activeNetwork);
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        return networkInfo != null && networkCapabilities != null && networkInfo.isConnected() && (networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(2) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4));
    }

    public static void llliI(Context context, List list) {
        HashMap map = new HashMap();
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            io.adjoe.sdk.internal.IL1Iii iL1Iii = (io.adjoe.sdk.internal.IL1Iii) it.next();
            List listMo10853lLi1LL = iL1Iii.mo10853lLi1LL();
            map.put(iL1Iii.Ilil(), listMo10853lLi1LL);
            size += listMo10853lLi1LL.size();
        }
        try {
            C3403lIII c3403lIIIIL1Iii = C3403lIII.f30629ILil.IL1Iii(context);
            ArrayList arrayList = new ArrayList(size);
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                int i = -1;
                for (IL1Iii.C1068IL1Iii c1068IL1Iii : (List) entry.getValue()) {
                    iI1iI ii1ii = new iI1iI();
                    int iI1I = c1068IL1Iii.I1I();
                    ii1ii.ILil(iI1I);
                    ii1ii.m1222iILLL1(str);
                    ii1ii.I1I(c1068IL1Iii.m10854IL());
                    ii1ii.m1223lLi1LL(c1068IL1Iii.Ilil());
                    ii1ii.m1219IL(c1068IL1Iii.IL1Iii());
                    arrayList.add(ii1ii);
                    if (iI1I > i) {
                        i = iI1I;
                    }
                }
                if (i > -1) {
                    c3403lIIIIL1Iii.m10896iILLL1(str, i);
                }
            }
            c3403lIIIIL1Iii.iIlLiL(arrayList);
        } catch (Exception e) {
            iIlL1.m1226IiL(f30562ILil, "Error updating Reward Config", e);
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static Date m10828li11(String str) {
        Date date;
        if (AbstractC1215lL.I1I(str)) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return Date.from(ZonedDateTime.parse(str).toInstant());
            }
        } catch (Exception e) {
            iIlL1.m1226IiL(f30562ILil, "Could not parse ISO8601 date from string", e);
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return Date.from(Instant.from(DateTimeFormatter.ISO_DATE_TIME.parse(str)));
            }
        } catch (Exception e2) {
            iIlL1.m1231il(f30562ILil, "Could not parse ISO8601 date from string", e2);
        }
        if (AbstractC1215lL.I1I(str)) {
            return null;
        }
        try {
        } catch (Exception e3) {
            iIlL1.m1226IiL(f30562ILil, "Could not parse UTC ISO8601 Date", e3);
        }
        if (str.charAt(str.length() - 1) == 'Z') {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            date = simpleDateFormat.parse(str);
        } else {
            try {
                date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ", Locale.US).parse(str);
            } catch (Exception e4) {
                iIlL1.m1226IiL(f30562ILil, "Could not parse Zoned ISO8601 Date", e4);
                return null;
            }
        }
        return date;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static String m10829i11i(Context context) {
        String simOperator;
        if (context == null) {
            return "unknown";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && (simOperator = telephonyManager.getSimOperator()) != null) {
                if (!simOperator.isEmpty()) {
                    return simOperator;
                }
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static boolean m10830i11LL(Context context) {
        int i = Build.VERSION.SDK_INT;
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            return i >= 29 ? appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) == 0 : appOpsManager.checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) == 0;
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return false;
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static boolean m10831iILLl(Context context, String str) {
        if (context == null || str == null) {
            iIlL1.m1231il(f30562ILil, "Context or package name is null in Util.isPLaytimeApp", new Exception("Package Name null OR context is null"));
            return true;
        }
        L1li1 l1li1M10900llL1ii = C3403lIII.f30629ILil.IL1Iii(context).m10900llL1ii(str);
        if (l1li1M10900llL1ii != null) {
            return "offerwall".equals(l1li1M10900llL1ii.IL1Iii());
        }
        iIlL1.m1231il(f30562ILil, p139il1Li.I1I.IL1Iii("Partner App were Null, can't detect the campaign type for usage collection. Package name: ", str), new PlaytimeException("Partner App null"));
        return false;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m10833lL(Context context, PlaytimeParams playtimeParams, PlaytimeInitialisationListener playtimeInitialisationListener, llI lli2) {
        Context context2;
        try {
            try {
                llliI llliiM10856IL = C3402ILl.f30577IL1Iii.m10856IL();
                llliiM10856IL.getClass();
                context2 = context;
                try {
                    llliiM10856IL.m10925iILLL1(context2, new PlaytimeOptions().setUserId(null).setUserProfile(null).setParams(playtimeParams), true, null, false);
                    l1Lll(context2);
                    try {
                        if (!m10830i11LL(context2) && !((Boolean) lli2.m10913IL(CmcdConfiguration.KEY_BUFFER_LENGTH, Boolean.class, Boolean.FALSE)).booleanValue()) {
                            if (playtimeInitialisationListener != null) {
                                iIlL1.ILil("Successfully accepted the TOS");
                                playtimeInitialisationListener.onInitialisationFinished();
                                return;
                            }
                            return;
                        }
                        m10824lIlii(context2);
                        IIi.ILil(context2);
                        if (playtimeInitialisationListener != null) {
                            iIlL1.ILil("Successfully accepted the TOS");
                            playtimeInitialisationListener.onInitialisationFinished();
                        }
                    } catch (Exception e) {
                        if (playtimeInitialisationListener != null) {
                            iIlL1.ILil("An error occurred while accepting the TOS: " + e);
                            playtimeInitialisationListener.onInitialisationError(e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    Exception exc = e;
                    iIlL1.m1230lLi1LL(f30562ILil, exc);
                    lli2.m10916lLi1LL("i", Boolean.FALSE);
                    AdjoeProtectionLibrary.iIlLiL(context2, false);
                    if (playtimeInitialisationListener != null) {
                        iIlL1.ILil("An error occurred while accepting the TOS: " + exc);
                        playtimeInitialisationListener.onInitialisationError(exc);
                    }
                }
            } catch (C1214ili e3) {
                if (e3.IL1Iii() != 406) {
                    throw e3;
                }
                if (playtimeInitialisationListener != null) {
                    iIlL1.ILil("Successfully accepted the TOS");
                    playtimeInitialisationListener.onInitialisationFinished();
                }
            }
        } catch (Exception e4) {
            e = e4;
            context2 = context;
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static String m10835(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                LocaleList locales = context.getResources().getConfiguration().getLocales();
                int size = locales.size();
                for (int i = 0; i < size; i++) {
                    Locale locale = locales.get(i);
                    if (!locale.getLanguage().isEmpty() && !locale.getCountry().isEmpty()) {
                        return locale.getLanguage() + "_" + locale.getCountry();
                    }
                }
            } else {
                Locale locale2 = context.getResources().getConfiguration().locale;
                if (locale2 != null && !locale2.getLanguage().isEmpty() && !locale2.getCountry().isEmpty()) {
                    return locale2.getLanguage() + "_" + locale2.getCountry();
                }
            }
            String language = Locale.getDefault().getLanguage();
            String country = Locale.getDefault().getCountry();
            if (language.isEmpty() || country.isEmpty()) {
                return "xx_XX";
            }
            return language + "_" + country;
        } catch (Exception e) {
            iIlL1.m1231il(f30562ILil, "Exception while retrieving locale", e);
            return "xx_XX";
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static void m108371(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            iIlL1.m1231il("AdjoeBackend", "Unable to close the stream", e);
        }
    }

    public static boolean I1IILIIL(Context context) {
        return "custom".equalsIgnoreCase(Liil1L1l(context));
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static String m10795I1L11L() {
        String language = Locale.getDefault().getLanguage();
        if (language == null) {
            return a.Z;
        }
        switch (language) {
        }
        return a.Z;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static long m10800IIi() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static String m10803L11(Context context) {
        String strM10816iILilI = m10816iILilI(context);
        if (!"unknown".equals(strM10816iILilI)) {
            return strM10816iILilI;
        }
        return iI(context);
    }

    public static int L1iI1(Context context) {
        try {
            return context.getApplicationContext().getApplicationInfo().targetSdkVersion;
        } catch (Exception e) {
            iIlL1.m1231il(f30562ILil, "Exception while retrieving TargetSDKVersion", e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static String m10806LIll(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.chrome", 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return "unknown";
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return "unknown";
        }
    }

    public static String LlLI1(Locale locale, double d) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance(locale);
        DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
        decimalFormatSymbols.setCurrencySymbol("");
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        return decimalFormat.format(d);
    }

    public static void iIi1(Context context, final OnSuccessListener onSuccessListener) {
        AppSet.getClient(context).getAppSetIdInfo().addOnCompleteListener(new OnCompleteListener() { // from class: I丨l.L1iI1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                I11L.m10834l(onSuccessListener, task);
            }
        });
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static Unit m10814iIl1il(Context context) {
        try {
            LiL1(context);
            f.Ilil(context);
            boolean zBooleanValue = ((Boolean) llI.f30634ILil.IL1Iii(context).m10913IL("i", Boolean.class, Boolean.FALSE)).booleanValue();
            if (zBooleanValue && m10830i11LL(context)) {
                C3402ILl.f30577IL1Iii.m10856IL().LL1IL(context);
                iIlL1.I1I(f30562ILil, "Collect usage on init");
                new Ll1().m10865llL1ii(context);
            }
            if (zBooleanValue) {
                C3402ILl.f30577IL1Iii.m10856IL().m10931lL(context);
                return null;
            }
            return null;
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
            return null;
        }
    }

    public static void iIlLiL(Context context, PlaytimeInitialisationListener playtimeInitialisationListener) {
        if (!m10830i11LL(context)) {
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(new PlaytimeException("usage permission not given"));
                return;
            }
            return;
        }
        try {
            l1Lll(context);
            llliI llliiM10856IL = C3402ILl.f30577IL1Iii.m10856IL();
            PlaytimeParams playtimeParams = PlaytimeParams.EMPTY;
            llliiM10856IL.getClass();
            llliiM10856IL.m10925iILLL1(context, new PlaytimeOptions().setUserId(null).setUserProfile(null).setParams(playtimeParams), true, null, false);
            m10824lIlii(context);
            IIi.ILil(context);
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationFinished();
            }
        } catch (C1214ili e) {
            if (e.IL1Iii() == 406) {
                if (playtimeInitialisationListener != null) {
                    playtimeInitialisationListener.onInitialisationFinished();
                    return;
                }
                return;
            }
            throw e;
        } catch (Exception e2) {
            iIlL1.m1230lLi1LL(f30562ILil, e2);
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(new PlaytimeException("internal error", e2));
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Unit m10825llL1ii(Context context, JSONArray jSONArray) {
        int iIlil;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C3403lIII c3403lIIIIL1Iii = C3403lIII.f30629ILil.IL1Iii(context);
            iIlL1.I1I(f30562ILil, "Creating " + jSONArray.length() + " campaigns");
            ArrayList arrayList = new ArrayList(jSONArray.length());
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            int i2 = 0;
            while (i2 < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String string = jSONObject.getString("AppID");
                L1li1 l1li1M10900llL1ii = c3403lIIIIL1Iii.m10900llL1ii(string);
                if (l1li1M10900llL1ii == null) {
                    l1li1M10900llL1ii = new L1li1();
                }
                l1li1M10900llL1ii.I11li1(string);
                l1li1M10900llL1ii.iIi1(jSONObject.getString("Title"));
                l1li1M10900llL1ii.m1199llL1ii(jSONObject.getString("CreativeSetUUID"));
                l1li1M10900llL1ii.I11L(jSONObject.getString("TargetingGroupUUID"));
                l1li1M10900llL1ii.m1191Ll1(jSONObject.getString("ClickURL"));
                l1li1M10900llL1ii.m1203l(jSONObject.getString("ViewURL"));
                l1li1M10900llL1ii.m1189IiL(jSONObject.getString("CampaignUUID"));
                l1li1M10900llL1ii.ILil(jSONObject.optInt("PostInstallRewardCoins", i));
                l1li1M10900llL1ii.m1188IL(jSONObject.optString("CampaignType"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("RewardConfig");
                if (jSONArrayOptJSONArray != null) {
                    int i3 = i;
                    iIlil = -1;
                    while (i3 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                        iI1iI ii1ii = new iI1iI();
                        ii1ii.ILil(jSONObject2.getInt("Level"));
                        ii1ii.m1222iILLL1(string);
                        int i4 = i3;
                        ii1ii.I1I(jSONObject2.getLong("Seconds"));
                        ii1ii.m1223lLi1LL(jSONObject2.getLong("Coins"));
                        ii1ii.m1219IL(jSONObject2.getString("Currency"));
                        if (ii1ii.Ilil() > iIlil) {
                            iIlil = ii1ii.Ilil();
                        }
                        arrayList2.add(ii1ii);
                        i3 = i4 + 1;
                    }
                } else {
                    iIlil = -1;
                }
                if (iIlil > -1) {
                    c3403lIIIIL1Iii.m10896iILLL1(string, iIlil);
                }
                arrayList.add(l1li1M10900llL1ii);
                i2++;
                i = 0;
            }
            c3403lIIIIL1Iii.LlLI1(arrayList);
            c3403lIIIIL1Iii.iIlLiL(arrayList2);
            iIlL1.I1I(f30562ILil, "Created " + jSONArray.length() + " campaigns in " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            return null;
        } catch (Exception e) {
            iIlL1.m1230lLi1LL(f30562ILil, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static String m10827lliiI1() {
        return m10822lIiI(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static long m10832il(Set set, long j) {
        Iterator it = set.iterator();
        long jMax = 0;
        while (it.hasNext()) {
            LlIl llIl2 = (LlIl) it.next();
            long jILL = llIl2.ILL();
            long jM1211Ll1 = llIl2.m1211Ll1();
            if (jM1211Ll1 > jILL && jM1211Ll1 > j) {
                jMax += jM1211Ll1 - Math.max(jILL, j);
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static /* synthetic */ void m10834l(OnSuccessListener onSuccessListener, Task task) {
        if (task.isSuccessful()) {
            onSuccessListener.onSuccess((AppSetIdInfo) task.getResult());
        } else if (task.getException() != null) {
            iIlL1.m1229iILLL1(f30562ILil, task.getException().getMessage());
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static String m10836LLlI1() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 60000;
        return String.format(Locale.US, "%+03d:%02d", Integer.valueOf(rawOffset / 60), Integer.valueOf(Math.abs(rawOffset % 60)));
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static void m10838(Context context, String str) throws PlaytimeException {
        Context context2;
        if (!str.isEmpty()) {
            try {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
                if (launchIntentForPackage != null) {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, launchIntentForPackage);
                    return;
                }
            } catch (Exception e) {
                iIlL1.Ilil(f30562ILil, "Starting App Using Launch Intent Failed: ", e);
            }
            if (ill1LI1l(context) && Build.VERSION.SDK_INT >= 33) {
                try {
                    context2 = context;
                    try {
                        context.getPackageManager().getLaunchIntentSenderForPackage(str).sendIntent(context2, 0, null, null, null);
                        return;
                    } catch (IntentSender.SendIntentException e2) {
                        e = e2;
                        iIlL1.Ilil(f30562ILil, "Starting App Using IntentSender Failed: ", e);
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
                        intent.addFlags(872415232);
                        intent.setPackage("com.android.vending");
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, intent);
                    }
                } catch (IntentSender.SendIntentException e3) {
                    e = e3;
                    context2 = context;
                }
            } else {
                context2 = context;
            }
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
                intent2.addFlags(872415232);
                intent2.setPackage("com.android.vending");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, intent2);
            } catch (Exception e4) {
                iIlL1.m1226IiL(f30562ILil, "launchApp: App Market Launch Failed with Exception", e4);
                throw new PlaytimeException("launchApp: App Market Launch Failed with Exception", e4);
            }
        }
    }
}
