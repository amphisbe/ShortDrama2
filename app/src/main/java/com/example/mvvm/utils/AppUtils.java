package com.example.mvvm.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.core.os.ConfigurationCompat;
import com.example.mvvm.R$string;
import com.example.mvvm.baseNet.NetHelper;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.d0.b;
import com.smartdigimkt.d2.a;
import com.snail.antifake.jni.EmulatorDetectUtil;
import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010\u0011\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u0016\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0005J\u0006\u0010\u001b\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0005J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u001f\u001a\u00020\u0005J\u001a\u0010 \u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0005J\u0016\u0010#\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0005J\u0006\u0010&\u001a\u00020\u0014J\u0018\u0010'\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0005J\u0006\u0010)\u001a\u00020$J\u0010\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/example/mvvm/utils/AppUtils;", "", "<init>", "()V", "getDeviceOperatorName", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "getDeviceTimeZone", "getDeviceTimeZoneShort", "appIsFromGooglePlay", "appVersionName", "getString", "strId", "", "getSystemRealLanguage", "getSystemRealLocaleLanguage", "appPackageName", "appVersionCode", "startBrowser", "", "url", "startBrowserGooglePlay", "getSystemLanguage", "getInstallerPackageName", "getAppLanguage", "getVideoLanguage", "getUserId", "getLocalIpAddress", "getApplicationMetadata", "isEmulator", "getIsEmulator", "setIsEmulator", "isEmulatorDetect", "checkIsRunningInEmulator", "isAvailable", "", "packageName", "clearWebCache", "copy2Clipboard", "content", "isHuawei", "getDefaultBrowser", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppUtils {

    @NotNull
    public static final AppUtils INSTANCE = new AppUtils();

    @NotNull
    private static String isEmulator = "";

    /* JADX INFO: renamed from: com.example.mvvm.utils.AppUtils$clearWebCache$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.example.mvvm.utils.AppUtils$clearWebCache$1", f = "AppUtils.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.example.mvvm.utils.AppUtils$clearWebCache$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.example.mvvm.utils.AppUtils$clearWebCache$1$1", f = "AppUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C03551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public C03551(Continuation<? super C03551> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03551(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Thread.currentThread().getName();
                    NetHelper netHelper = NetHelper.INSTANCE;
                    CookieSyncManager.createInstance(netHelper.getmContext());
                    CookieManager.getInstance().removeAllCookie();
                    CookieSyncManager.getInstance().sync();
                    netHelper.getmContext().deleteDatabase("webview.db");
                    netHelper.getmContext().deleteDatabase("webviewCache.db");
                    if (Build.VERSION.SDK_INT >= 24) {
                        File dataDir = netHelper.getmContext().getApplicationContext().getDataDir();
                        Intrinsics.checkNotNullExpressionValue(dataDir, "getDataDir(...)");
                        I1I.IL1Iii(dataDir.getAbsolutePath() + "/app_webview");
                    } else {
                        File dir = netHelper.getmContext().getApplicationContext().getDir("webview", 0);
                        Intrinsics.checkNotNullExpressionValue(dir, "getDir(...)");
                        I1I.IL1Iii(dir.getAbsolutePath());
                    }
                    String absolutePath = netHelper.getmContext().getApplicationContext().getCacheDir().getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    String str = ILil.f25041I1I + ILil.f25042IL1Iii;
                    String str2 = ILil.f25041I1I + ILil.f25043ILil;
                    String str3 = ILil.f25041I1I + ILil.f4746lLi1LL;
                    I1I.IL1Iii(absolutePath);
                    I1I.IL1Iii(str);
                    I1I.IL1Iii(str2);
                    I1I.IL1Iii(str3);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C03551 c03551 = new C03551(null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c03551, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @NotNull
    public final String appIsFromGooglePlay(@NotNull Context context) {
        MMKVUtils mMKVUtils;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            mMKVUtils = MMKVUtils.INSTANCE;
        } catch (Exception unused) {
        }
        if (mMKVUtils.getString(MainConstant.CHANNELCODE, "").length() > 0) {
            return mMKVUtils.getString(MainConstant.CHANNELCODE, "");
        }
        String installerPackageName = context.getPackageManager().getInstallerPackageName(INSTANCE.appPackageName(context));
        return (installerPackageName == null || !Intrinsics.areEqual(installerPackageName, "com.android.vending")) ? "AndroidOther" : "GooglePlay";
    }

    @NotNull
    public final String appPackageName(@Nullable Context context) {
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
                String packageName = packageInfo.packageName;
                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                return packageName == null ? "" : packageName;
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public final int appVersionCode(@Nullable Context context) {
        if (context == null) {
            return 1;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
            return packageInfo.versionCode;
        } catch (Exception unused) {
            return 1;
        }
    }

    @NotNull
    public final String appVersionName(@Nullable Context context) {
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
                String str = packageInfo.versionName;
                return str == null ? "" : str;
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public final void copy2Clipboard(@NotNull Context context, @Nullable String content) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(context.getString(R$string.app_name), content));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final String getAppLanguage() {
        String string = MMKVUtils.INSTANCE.getString("language", "");
        if (string == null || string.length() == 0) {
            string = getSystemLanguage();
        }
        if (string != null) {
            switch (string.hashCode()) {
                case 96646644:
                    string.equals(MainConstant.en_US);
                    break;
                case 96795103:
                    if (string.equals(MainConstant.es_ES)) {
                        return MainConstant.es_ES;
                    }
                    break;
                case 100042431:
                    if (string.equals(MainConstant.id_ID)) {
                        return MainConstant.id_ID;
                    }
                    break;
                case 100876622:
                    if (string.equals(MainConstant.ja_JP)) {
                        return MainConstant.ja_JP;
                    }
                    break;
                case 102217250:
                    if (string.equals(MainConstant.ko_KR)) {
                        return MainConstant.ko_KR;
                    }
                    break;
                case 106983967:
                    if (string.equals(MainConstant.pt_PT)) {
                        return MainConstant.pt_PT;
                    }
                    break;
                case 110320671:
                    if (string.equals(MainConstant.th_TH)) {
                        return MainConstant.th_TH;
                    }
                    break;
                case 112197572:
                    if (string.equals(MainConstant.vi_VN)) {
                        return MainConstant.vi_VN;
                    }
                    break;
                case 115861276:
                    if (string.equals(MainConstant.zh_CN)) {
                        return MainConstant.zh_CN;
                    }
                    break;
                case 115861812:
                    if (string.equals(MainConstant.zh_TW)) {
                        return MainConstant.zh_TW;
                    }
                    break;
            }
        }
        return MainConstant.en_US;
    }

    @Nullable
    public final String getApplicationMetadata(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            return String.valueOf(bundle != null ? bundle.getString("UMENG_CHANNEL") : null);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Nullable
    public final String getDefaultBrowser(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(d.u));
        ResolveInfo resolveInfoResolveActivity = applicationContext.getPackageManager().resolveActivity(intent, 65536);
        String str = null;
        String str2 = (resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo : null) != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
        if (str2 != null && !Intrinsics.areEqual(str2, "android")) {
            return str2;
        }
        List<ResolveInfo> listQueryIntentActivities = applicationContext.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        String str3 = null;
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if ((activityInfo.flags & 1) != 0) {
                str = activityInfo.packageName;
            } else {
                str3 = activityInfo.packageName;
                arrayList.add(str3);
            }
        }
        if (arrayList.contains("com.android.chrome")) {
            return "com.android.chrome";
        }
        if (str != null) {
            str2 = str;
        }
        return str3 != null ? str3 : str2;
    }

    @NotNull
    public final String getDeviceOperatorName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        if (networkOperatorName == null || networkOperatorName.length() == 0) {
            networkOperatorName = telephonyManager.getSimOperatorName();
        }
        return (networkOperatorName == null || networkOperatorName.length() == 0) ? "" : networkOperatorName;
    }

    @NotNull
    public final String getInstallerPackageName(@Nullable Context context) {
        if (context == null) {
            return b.a;
        }
        try {
            String installerPackageName = context.getPackageManager().getInstallerPackageName(appPackageName(context));
            return installerPackageName == null ? "get installer is null" : installerPackageName;
        } catch (Exception e) {
            return String.valueOf(e.getMessage());
        }
    }

    @NotNull
    public final String getIsEmulator() {
        if (TextUtils.isEmpty(isEmulator)) {
            StringBuilder sb = new StringBuilder();
            sb.append(EmulatorDetectUtil.IL1Iii() ? "1" : "0");
            sb.append("|");
            try {
                sb.append(MyEasyProtectorLib.INSTANCE.checkIsRunningInEmulator(false, NetHelper.INSTANCE.getmContext()).getIsEmu() ? "1" : "0");
            } catch (Exception unused) {
                sb.append("");
            }
            isEmulator = sb.toString();
        }
        return isEmulator;
    }

    @NotNull
    public final String getString(@NotNull Context context, int strId) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String string = context.getString(strId);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getUserId() {
        String string = MMKVUtils.INSTANCE.getString("useropenid", "");
        if (string != null) {
            try {
                if (string.length() != 0) {
                    String strIL1Iii = IlLlL.ILil.IL1Iii(string, "qwerasdf");
                    if (!Intrinsics.areEqual(strIL1Iii, "0") && strIL1Iii != null) {
                        if (!Intrinsics.areEqual(strIL1Iii, AbstractJsonLexerKt.NULL)) {
                            return strIL1Iii;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final String getVideoLanguage() {
        String string = MMKVUtils.INSTANCE.getString("language", "");
        if (string == null || string.length() == 0) {
            string = getSystemLanguage();
        }
        if (string == null) {
            return a.Z;
        }
        switch (string.hashCode()) {
            case 96646644:
                string.equals(MainConstant.en_US);
                return a.Z;
            case 96795103:
                return !string.equals(MainConstant.es_ES) ? a.Z : "es";
            case 100042431:
                return !string.equals(MainConstant.id_ID) ? a.Z : "in";
            case 100876622:
                return !string.equals(MainConstant.ja_JP) ? a.Z : a.T;
            case 102217250:
                return !string.equals(MainConstant.ko_KR) ? a.Z : a.V;
            case 106983967:
                return !string.equals(MainConstant.pt_PT) ? a.Z : "pt";
            case 110320671:
                return !string.equals(MainConstant.th_TH) ? a.Z : "th";
            case 112197572:
                return !string.equals(MainConstant.vi_VN) ? a.Z : "vi";
            case 115861276:
                return !string.equals(MainConstant.zh_CN) ? a.Z : "zh_hans";
            case 115861812:
                return !string.equals(MainConstant.zh_TW) ? a.Z : "zh_hant";
            default:
                return a.Z;
        }
    }

    public final boolean isAvailable(@NotNull Context context, @NotNull String packageName) {
        PackageInfo packageInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtil.INSTANCE.e("The package of " + packageName + " Not Found");
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public final boolean isHuawei() {
        return StringsKt.equals("huawei", Build.MANUFACTURER, true);
    }

    public final void setIsEmulator(@Nullable String isEmulatorDetect, @Nullable String checkIsRunningInEmulator) {
        isEmulator = isEmulatorDetect + "|" + checkIsRunningInEmulator;
    }

    public final void startBrowser(@Nullable String url, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(url));
                intent.setFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception unused) {
            PackageManager packageManager = context.getPackageManager();
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.addCategory("android.intent.category.BROWSABLE");
            intent2.setData(Uri.parse(url));
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent2, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            if (listQueryIntentActivities.size() > 0) {
                ResolveInfo resolveInfo = listQueryIntentActivities.get(0);
                for (ResolveInfo resolveInfo2 : listQueryIntentActivities) {
                    if (resolveInfo.priority != resolveInfo2.priority || resolveInfo.isDefault != resolveInfo2.isDefault) {
                        listQueryIntentActivities.remove(resolveInfo2);
                    }
                }
                if (listQueryIntentActivities.size() > 0) {
                    intent2.setClassName(listQueryIntentActivities.get(0).activityInfo.packageName, listQueryIntentActivities.get(0).activityInfo.name);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                }
            }
        }
    }

    public final void startBrowserGooglePlay(@Nullable String url, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (url != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.setClassName("com.android.vending", "com.android.vending.AssetBrowserActivity");
            intent.setFlags(268435456);
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            } catch (Exception unused) {
                INSTANCE.startBrowser(url, context);
            }
        }
    }

    private AppUtils() {
    }

    public final void clearWebCache() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
    }

    @NotNull
    public final String getDeviceTimeZone() {
        String id = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
        return id;
    }

    @NotNull
    public final String getDeviceTimeZoneShort() {
        String displayName = TimeZone.getDefault().getDisplayName(false, 0);
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        return displayName;
    }

    @NotNull
    public final String getLocalIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        String hostAddress = inetAddressNextElement.getHostAddress();
                        Intrinsics.checkNotNullExpressionValue(hostAddress, "getHostAddress(...)");
                        return hostAddress;
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getSystemLanguage() {
        Locale locale = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0);
        Intrinsics.checkNotNull(locale);
        String language = locale.getLanguage();
        if (language != null) {
            int iHashCode = language.hashCode();
            if (iHashCode != 3241) {
                if (iHashCode != 3246) {
                    if (iHashCode != 3365) {
                        if (iHashCode != 3383) {
                            if (iHashCode != 3428) {
                                if (iHashCode != 3588) {
                                    if (iHashCode != 3700) {
                                        if (iHashCode != 3763) {
                                            if (iHashCode == 3886 && language.equals(a.S)) {
                                                if (Intrinsics.areEqual(locale.getCountry(), "CN")) {
                                                    return MainConstant.zh_CN;
                                                }
                                                return MainConstant.zh_TW;
                                            }
                                            return MainConstant.en_US;
                                        }
                                        if (language.equals("vi")) {
                                            return MainConstant.vi_VN;
                                        }
                                        return MainConstant.en_US;
                                    }
                                    if (language.equals("th")) {
                                        return MainConstant.th_TH;
                                    }
                                    return MainConstant.en_US;
                                }
                                if (language.equals("pt")) {
                                    return MainConstant.pt_PT;
                                }
                                return MainConstant.en_US;
                            }
                            if (language.equals(a.V)) {
                                return MainConstant.ko_KR;
                            }
                            return MainConstant.en_US;
                        }
                        if (language.equals(a.T)) {
                            return MainConstant.ja_JP;
                        }
                        return MainConstant.en_US;
                    }
                    if (language.equals("in")) {
                        return MainConstant.id_ID;
                    }
                    return MainConstant.en_US;
                }
                if (language.equals("es")) {
                    return MainConstant.es_ES;
                }
                return MainConstant.en_US;
            }
            language.equals(a.Z);
            return MainConstant.en_US;
        }
        return MainConstant.en_US;
    }

    @NotNull
    public final String getSystemRealLanguage() {
        Locale locale = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0);
        Intrinsics.checkNotNull(locale);
        return locale.getLanguage() + "_" + locale.getCountry();
    }

    @NotNull
    public final String getSystemRealLocaleLanguage() {
        Locale locale = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0);
        Intrinsics.checkNotNull(locale);
        String language = locale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return language;
    }
}
