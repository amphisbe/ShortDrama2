package com.novelah.page.h5;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.http.SslError;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.drake.brv.PageRefreshLayout;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.IiL;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.busEvent.PayEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.h5.llL1ii;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$raw;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityH5Binding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3166Lil;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.util.iI1iI;
import com.novelah.util.lLi1LL;
import com.novelah.widget.dialog.AdNotAvailableDialog;
import com.novelah.widget.dialog.ContinueOrderDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.banner.BannerADUtil;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002RQB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0019\u0010\u0004J)\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0014¢\u0006\u0004\b \u0010\u0004R\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010#R\"\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\nR\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\"R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u00109\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\"\u001a\u0004\b:\u0010.\"\u0004\b;\u0010\nR\u0016\u0010<\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010\"R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/novelah/page/h5/H5Activity;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/ActivityH5Binding;", "<init>", "()V", "", "initUrl", "", "adPositionCode", "initBannerAd", "(Ljava/lang/String;)V", "initTitle", "initProgressBar", "initWebView", "initObserver", "", "getLayoutRes", "()I", "initView", "initData", "onBackPressed", "", "noParameter", "loadUrl", "(Z)V", "onResume", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "fromType", "Ljava/lang/String;", "Z", "originalUrl", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "taskContreJavascriptInterface", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "titleName", "Lcom/novelah/util/iI1i丨I;", "title", "Lcom/novelah/util/iI1i丨I;", "isCanClick", "isBackground", "()Ljava/lang/String;", "setBackground", "Lcom/novelah/util/LL1IL;", "timeCount", "Lcom/novelah/util/LL1IL;", "showRewardDialog", "I", "classUrl", "Lcom/example/mvvm/baseNet/UserInfo;", "mUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "restrict_token", "getRestrict_token", "setRestrict_token", "articlegold", "Lcom/novelah/page/h5/ll丨L1ii;", "myWebChromeClient", "Lcom/novelah/page/h5/ll丨L1ii;", "getMyWebChromeClient", "()Lcom/novelah/page/h5/ll丨L1ii;", "setMyWebChromeClient", "(Lcom/novelah/page/h5/ll丨L1ii;)V", "Lcom/ruite/ad/banner/BannerADUtil;", "bannerADUtil", "Lcom/ruite/ad/banner/BannerADUtil;", "getBannerADUtil", "()Lcom/ruite/ad/banner/BannerADUtil;", "setBannerADUtil", "(Lcom/ruite/ad/banner/BannerADUtil;)V", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "taskStateResponse", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "Companion", "TaskContreJavascriptInterface", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nH5Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H5Activity.kt\ncom/novelah/page/h5/H5Activity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,737:1\n19#2,4:738\n19#2,4:742\n19#2,4:746\n19#2,4:750\n*S KotlinDebug\n*F\n+ 1 H5Activity.kt\ncom/novelah/page/h5/H5Activity\n*L\n515#1:738,4\n527#1:742,4\n533#1:746,4\n536#1:750,4\n*E\n"})
public final class H5Activity extends BaseActivity<ActivityH5Binding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String from = "";

    @Nullable
    private BannerADUtil bannerADUtil;
    private boolean isCanClick;

    @Nullable
    private UserInfo mUserInfo;

    @Nullable
    private llL1ii myWebChromeClient;
    private boolean noParameter;

    @Nullable
    private String restrict_token;
    private iILLl taskContreJavascriptInterface;

    @Nullable
    private GetAppTaskStateResponse taskStateResponse;

    @Nullable
    private com.novelah.util.LL1IL timeCount;

    @Nullable
    private iI1iI title;

    @Nullable
    private String titleName;

    @NotNull
    private String fromType = "";

    @NotNull
    private String originalUrl = "";

    @NotNull
    private String isBackground = "";
    private final int showRewardDialog = 5;

    @NotNull
    private String classUrl = "";

    @NotNull
    private String articlegold = "";

    @NotNull
    private final Handler mHandler = new H5Activity$mHandler$1(this);

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J6\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013J*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0013J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/novelah/page/h5/H5Activity$Companion;", "", "<init>", "()V", TypedValues.TransitionType.S_FROM, "", "getFrom", "()Ljava/lang/String;", "setFrom", "(Ljava/lang/String;)V", "getIntent", "Landroid/content/Intent;", AdminPermission.CONTEXT, "Landroid/content/Context;", "originalUrl", "open", "", "fromType", "noParameter", "", "downRefresh", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context, @Nullable String originalUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) H5Activity.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            return intent;
        }

        public final void open(@NotNull Context context, @Nullable String originalUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (originalUrl == null || originalUrl.length() == 0) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) H5Activity.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        private Companion() {
        }

        public static /* synthetic */ Intent getIntent$default(Companion companion, Context context, String str, String str2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = true;
            }
            return companion.getIntent(context, str, str2, z3, z2);
        }

        public static /* synthetic */ void open$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            companion.open(context, str, str2, z);
        }

        public final void setFrom(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            H5Activity.from = str;
        }

        @NotNull
        public final String getFrom() {
            return H5Activity.from;
        }

        @Nullable
        public final Intent getIntent(@NotNull Context context, @Nullable String originalUrl, @NotNull String fromType, boolean noParameter, boolean downRefresh) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            Intent intent = new Intent(context, (Class<?>) H5Activity.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            intent.putExtra("fromType", fromType);
            intent.putExtra("noParameter", noParameter);
            intent.putExtra("downRefresh", downRefresh);
            return intent;
        }

        public final void open(@NotNull Context context, @Nullable String originalUrl, @NotNull String fromType, boolean noParameter) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            if (originalUrl == null || originalUrl.length() == 0) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) H5Activity.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            intent.putExtra("fromType", fromType);
            intent.putExtra("noParameter", noParameter);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        @Nullable
        public final Intent getIntent(@NotNull Context context, @Nullable String originalUrl, @NotNull String fromType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            Intent intent = new Intent(context, (Class<?>) H5Activity.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            intent.putExtra("fromType", fromType);
            intent.putExtra("noParameter", false);
            return intent;
        }

        public final void open(@NotNull Context context, @Nullable String originalUrl, @NotNull String fromType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            if (originalUrl == null || originalUrl.length() == 0) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) H5Activity.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            intent.putExtra("fromType", fromType);
            intent.putExtra("noParameter", false);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0013\u0010\u0010J-\u0010\u0017\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001a\u0010\u0010J7\u0010\u001e\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b \u0010\fJ#\u0010!\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0017¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\nH\u0017¢\u0006\u0004\b$\u0010\u0010J\u0019\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b&\u0010\f¨\u0006'"}, d2 = {"Lcom/novelah/page/h5/H5Activity$TaskContreJavascriptInterface;", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "Landroid/app/Activity;", "activity", "Landroid/webkit/WebView;", "view", "<init>", "(Lcom/novelah/page/h5/H5Activity;Landroid/app/Activity;Landroid/webkit/WebView;)V", "", "Type", "", "showLeftBtn", "(Ljava/lang/String;)V", MainConstant.GGC, "copyCode", "closeRootVC", "()V", "showCloseBtn", "changeTitle", "refreshWindow", "type", "rigthText", "jumpUrl", "jumpRightBtn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "callService", "goldVoice", "key", "configvalue", "articleid", "shareChannel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "jumpView", "jumpWay", "(Ljava/lang/String;Ljava/lang/String;)V", "loginApp", "loginOut", "state", "changSwipeRefreshLayoutState", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TaskContreJavascriptInterface extends iILLl {
        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void callService() {
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void showLeftBtn(@Nullable String Type) {
        }

        public TaskContreJavascriptInterface(@Nullable Activity activity, @Nullable WebView webView) {
            super(activity, webView);
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void changSwipeRefreshLayoutState(@Nullable final String state) {
            Activity activity = this.activity;
            final H5Activity h5Activity = H5Activity.this;
            activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.I丨iL
                @Override // java.lang.Runnable
                public final void run() {
                    H5Activity.TaskContreJavascriptInterface.changSwipeRefreshLayoutState$lambda$1(h5Activity, state);
                }
            });
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void changeTitle(@NotNull String Type) {
            Intrinsics.checkNotNullParameter(Type, "Type");
            if (Intrinsics.areEqual("", Type)) {
                return;
            }
            H5Activity.this.titleName = Type;
            H5Activity.this.mHandler.sendEmptyMessage(2);
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void closeRootVC() {
            this.activity.finish();
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void copyCode(@Nullable String ggc) {
            Object systemService = this.activity.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, ggc));
            ILLIi.ILil(this.activity, R$string.copy_success);
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void goldVoice() {
            lLi1LL lli1llIL1Iii = lLi1LL.IL1Iii(this.activity, R$raw.transferdropgold);
            Intrinsics.checkNotNullExpressionValue(lli1llIL1Iii, "getInstan(...)");
            lli1llIL1Iii.I1I();
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void jumpRightBtn(@Nullable final String type, @Nullable final String rigthText, @Nullable final String jumpUrl) {
            Activity activity = this.activity;
            final H5Activity h5Activity = H5Activity.this;
            activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    H5Activity.TaskContreJavascriptInterface.jumpRightBtn$lambda$0(this.f8765ill, type, rigthText, jumpUrl, h5Activity);
                }
            });
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void refreshWindow() {
            H5Activity.this.getBinding().f28277LLL.reload();
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void showCloseBtn(@NotNull String Type) {
            Intrinsics.checkNotNullParameter(Type, "Type");
            if (Intrinsics.areEqual(Type, "yes")) {
                H5Activity.this.mHandler.sendEmptyMessage(3);
            } else if (Intrinsics.areEqual(Type, "no")) {
                H5Activity.this.mHandler.sendEmptyMessage(4);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void changSwipeRefreshLayoutState$lambda$1(H5Activity h5Activity, String str) {
            PageRefreshLayout pageRefreshLayout = h5Activity.getBinding().f10292L11;
            if (pageRefreshLayout != null) {
                pageRefreshLayout.setEnableRefresh(!Intrinsics.areEqual("1", str));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void jumpRightBtn$lambda$0(TaskContreJavascriptInterface taskContreJavascriptInterface, String str, String str2, String str3, H5Activity h5Activity) {
            taskContreJavascriptInterface.goJumpRightBtn(str, str2, str3, h5Activity.title);
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void jumpView(@Nullable String type) {
            super.jumpView(type);
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void jumpWay(@Nullable String Type, @Nullable String jumpUrl) {
            super.jumpWay(Type, jumpUrl);
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void loginApp() {
            super.loginApp();
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void loginOut() {
            super.loginOut();
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void shareChannel(@Nullable String type, @Nullable String key, @Nullable String configvalue, @Nullable String articleid) {
            super.shareChannel(type, key, configvalue, articleid);
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_h5;
    }

    private final void initObserver() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.h5.H5Activity$initObserver$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                PayEvent payEvent = (PayEvent) t;
                if (this.this$0.getBinding().f28277LLL != null) {
                    if (payEvent.getState() == 1) {
                        ILLIi.m8522lLi1LL(this.this$0, R$string.purchase_success);
                    } else {
                        ILLIi.m8522lLi1LL(this.this$0, R$string.purchase_fail);
                    }
                    this.this$0.getBinding().f28277LLL.loadUrl("javascript:payStatus(" + payEvent.getState() + ")");
                }
            }
        });
        if (!TextUtils.isEmpty(this.originalUrl) && StringsKt.contains$default((CharSequence) this.originalUrl, (CharSequence) "shop", false, 2, (Object) null)) {
            from = "1";
            p2691lIii.IL1Iii.ILil(BusKeyKt.Show_Order_Continue_Dialog, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.h5.H5Activity$initObserver$$inlined$observe$2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t) {
                    new IL1Iii.C0067IL1Iii(this.this$0).ILil(new ContinueOrderDialog(this.this$0)).show();
                }
            });
        }
        p2691lIii.IL1Iii.ILil(BusKeyKt.CHANG_TABLE_READNOVEL, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.h5.H5Activity$initObserver$$inlined$observe$3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.finish();
            }
        });
        p2691lIii.IL1Iii.ILil("TaskCenterNoAd", Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.h5.H5Activity$initObserver$$inlined$observe$4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                    return;
                }
                new IL1Iii.C0067IL1Iii(this.this$0).ILil(new AdNotAvailableDialog(this.this$0)).show();
            }
        });
    }

    private final void initTitle() {
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        iI1iI ii1ii = new iI1iI(this);
        this.title = ii1ii;
        ImageView imageView3 = ii1ii.f28887IL1Iii;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    H5Activity.initTitle$lambda$4(this.f8731ill, view);
                }
            });
        }
        iI1iI ii1ii2 = this.title;
        if (ii1ii2 != null && (imageView2 = ii1ii2.f28887IL1Iii) != null) {
            imageView2.setImageResource(R$drawable.back);
        }
        iI1iI ii1ii3 = this.title;
        if (ii1ii3 != null && (imageView = ii1ii3.f28887IL1Iii) != null) {
            imageView.setVisibility(0);
        }
        iI1iI ii1ii4 = this.title;
        if (ii1ii4 == null || (textView = ii1ii4.f13093IiL) == null) {
            return;
        }
        textView.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTitle$lambda$4(H5Activity h5Activity, View view) {
        iILLl iilll = h5Activity.taskContreJavascriptInterface;
        if (iilll != null) {
            if (iilll == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taskContreJavascriptInterface");
                iilll = null;
            }
            iilll.clickLeftBtn();
        }
        String str = h5Activity.isBackground;
        if (str != null && !TextUtils.equals("", str)) {
            h5Activity.isBackground = "";
        }
        if (h5Activity.noParameter) {
            h5Activity.finish();
        } else if (h5Activity.getBinding().f28277LLL.canGoBack()) {
            h5Activity.getBinding().f28277LLL.goBack();
        } else {
            h5Activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(H5Activity h5Activity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(h5Activity, INSTANCE.getIntent(h5Activity, AbstractC0675.ILil(MainConstant.APP_H5_FREE_AD_CARD_PURCHASE_RECORD_PAGE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(H5Activity h5Activity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        h5Activity.getBinding().f28277LLL.reload();
        return Unit.INSTANCE;
    }

    @Nullable
    public final BannerADUtil getBannerADUtil() {
        return this.bannerADUtil;
    }

    @Nullable
    public final llL1ii getMyWebChromeClient() {
        return this.myWebChromeClient;
    }

    @Nullable
    public final String getRestrict_token() {
        return this.restrict_token;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        this.mHandler.sendEmptyMessage(1);
    }

    @NotNull
    /* JADX INFO: renamed from: isBackground, reason: from getter */
    public final String getIsBackground() {
        return this.isBackground;
    }

    public final void loadUrl(boolean noParameter) {
        if (noParameter) {
            getBinding().f28277LLL.loadUrl(this.originalUrl);
            return;
        }
        String str = this.classUrl;
        String strILil = IiL.ILil();
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        this.classUrl = str + "&lang=" + strILil + "&country=" + mMKVUtils.getString("country", "") + "&appName=" + getResources().getString(2131951743) + "&packageName=" + AbstractC3166Lil.ILil(this);
        UserInfo userInfo = this.mUserInfo;
        if (userInfo != null) {
            Intrinsics.checkNotNull(userInfo);
            if (userInfo.getNickname() != null) {
                UserInfo userInfo2 = this.mUserInfo;
                if (!TextUtils.isEmpty(userInfo2 != null ? userInfo2.getNickname() : null)) {
                    String str2 = this.classUrl;
                    UserInfo userInfo3 = this.mUserInfo;
                    Intrinsics.checkNotNull(userInfo3);
                    this.classUrl = str2 + "&nickName=" + userInfo3.getNickname();
                }
            }
        }
        this.classUrl = this.classUrl + "&googleadid=" + mMKVUtils.getString(MainConstant.GOOGLEADID, "") + "&adtrackingenabled=" + mMKVUtils.getBoolean(MainConstant.ADTRACKINGENABLED, false);
        getBinding().f28277LLL.loadUrl(this.classUrl);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        iILLl iilll = this.taskContreJavascriptInterface;
        if (iilll != null) {
            if (iilll == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taskContreJavascriptInterface");
                iilll = null;
            }
            iilll.clickLeftBtn();
        }
        String str = this.isBackground;
        if (str != null && !TextUtils.equals("", str)) {
            this.isBackground = "";
        }
        if (getBinding().f28277LLL == null) {
            super.onBackPressed();
        } else if (getBinding().f28277LLL.canGoBack()) {
            getBinding().f28277LLL.goBack();
        } else {
            super.onBackPressed();
        }
    }

    public final void setBackground(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isBackground = str;
    }

    public final void setBannerADUtil(@Nullable BannerADUtil bannerADUtil) {
        this.bannerADUtil = bannerADUtil;
    }

    public final void setMyWebChromeClient(@Nullable llL1ii lll1ii) {
        this.myWebChromeClient = lll1ii;
    }

    public final void setRestrict_token(@Nullable String str) {
        this.restrict_token = str;
    }

    private final void initBannerAd(String adPositionCode) {
        try {
            if (ADUtil.isShowAdViewByCode(adPositionCode)) {
                AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(adPositionCode);
                BannerADUtil bannerADUtil = new BannerADUtil(this, getBinding().f10297);
                this.bannerADUtil = bannerADUtil;
                bannerADUtil.initBannerAd(adPositionCode, adListPositionResponse);
            }
        } catch (Exception unused) {
        }
    }

    private final void initProgressBar() {
        getBinding().f10293LlIl.setMax(100);
        getBinding().f10293LlIl.setProgressDrawable(ContextCompat.getDrawable(this, 2131231424));
        getBinding().f10293LlIl.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initUrl() {
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() == 0) {
            this.classUrl = this.originalUrl + "infversionApp=" + AppUtils.INSTANCE.appVersionName(this) + "&judge=1&appso=0";
            loadUrl(this.noParameter);
            return;
        }
        if (com.example.mvvm.utils.Lil.ILil() != null && !TextUtils.isEmpty(com.example.mvvm.utils.Lil.ILil())) {
            this.restrict_token = com.example.mvvm.utils.Lil.ILil();
            this.classUrl = this.originalUrl + "userid=" + com.example.mvvm.utils.Lil.m4426IL() + "&token=" + this.restrict_token + "&infversionApp=" + AppUtils.INSTANCE.appVersionName(this) + "&judge=1&articlegold=" + this.articlegold;
            loadUrl(this.noParameter);
            return;
        }
        this.classUrl = this.originalUrl + "infversionApp=" + AppUtils.INSTANCE.appVersionName(this) + "&judge=1&appso=0";
        loadUrl(this.noParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(H5Activity h5Activity, View view) {
        if (!AbstractC3169il.ILil()) {
            App.Companion companion = App.INSTANCE;
            companion.getFireBaseInstance().IL1Iii("Invite", companion.getAnalyticsBundle("invite_top_friend"));
            if (LoginUtil.INSTANCE.isLogin(h5Activity)) {
                INSTANCE.open(h5Activity, AbstractC0675.ILil(MainConstant.APP_H5_INVITEFRIEND));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(H5Activity h5Activity, View view) {
        if (!AbstractC3169il.ILil() && LoginUtil.INSTANCE.isLogin(h5Activity)) {
            INSTANCE.open(h5Activity, AbstractC0675.ILil(MainConstant.APP_H5_COUPON_ILLUSTRATE));
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.novelah.page.h5.H5Activity$initWebView$3] */
    private final void initWebView() {
        WebSettings settings = getBinding().f28277LLL.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setAllowContentAccess(true);
        settings.setTextZoom(100);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setCacheMode(-1);
        settings.setMixedContentMode(0);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(getBinding().f28277LLL, true);
        this.taskContreJavascriptInterface = new TaskContreJavascriptInterface(this, getBinding().f28277LLL);
        WebView webView = getBinding().f28277LLL;
        iILLl iilll = this.taskContreJavascriptInterface;
        if (iilll == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskContreJavascriptInterface");
            iilll = null;
        }
        webView.addJavascriptInterface(iilll, "taskCentre");
        getBinding().f28277LLL.setWebViewClient(new WebViewClient() { // from class: com.novelah.page.h5.H5Activity.initWebView.1
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(error, "error");
                super.onReceivedError(view, request, error);
                request.isForMainFrame();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                String string = request.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                try {
                    if (com.novelah.util.I1I.I1I(H5Activity.this, string)) {
                        return true;
                    }
                    return super.shouldOverrideUrlLoading(view, request);
                } catch (Throwable unused) {
                    return true;
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                PageRefreshLayout.finish$default(H5Activity.this.getBinding().f10292L11, false, false, 3, null);
                H5Activity.this.getBinding().f10296lliiI1.f12653ILLIi.setText(view.getTitle());
                H5Activity.this.getBinding().f10293LlIl.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(error, "error");
                super.onReceivedSslError(view, handler, error);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                super.onReceivedError(view, errorCode, description, failingUrl);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                return super.shouldOverrideUrlLoading(view, url);
            }
        });
        this.myWebChromeClient = new llL1ii(new llL1ii.IL1Iii() { // from class: com.novelah.page.h5.H5Activity.initWebView.3
            @Override // com.novelah.page.h5.llL1ii.IL1Iii
            public void onOpenFileChooser() {
                H5Activity.this.setBackground("Image Chooser");
            }

            @Override // com.novelah.page.h5.llL1ii.IL1Iii
            public void onReceivedTitle(WebView view, String titles) {
                iI1iI ii1ii;
                TextView textView;
                if (!TextUtils.isEmpty(titles) && (ii1ii = H5Activity.this.title) != null && (textView = ii1ii.f13093IiL) != null) {
                    textView.setText(titles);
                }
            }
        }) { // from class: com.novelah.page.h5.H5Activity.initWebView.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                ProgressBar progressBar = H5Activity.this.getBinding().f10293LlIl;
                if (progressBar != null) {
                    progressBar.setProgress(newProgress);
                }
            }
        };
        getBinding().f28277LLL.setWebChromeClient(this.myWebChromeClient);
        getBinding().f28277LLL.setDownloadListener(new lIlii(this));
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        if (getIntent().hasExtra("fromType")) {
            String stringExtra = getIntent().getStringExtra("fromType");
            Intrinsics.checkNotNull(stringExtra);
            this.fromType = stringExtra;
        }
        if (getIntent().hasExtra("originalUrl")) {
            String stringExtra2 = getIntent().getStringExtra("originalUrl");
            Intrinsics.checkNotNull(stringExtra2);
            this.originalUrl = stringExtra2;
        }
        if (getIntent().hasExtra("noParameter")) {
            this.noParameter = getIntent().getBooleanExtra("noParameter", false);
        }
        if (getIntent() != null && getIntent().hasExtra("UserInfo")) {
            this.mUserInfo = (UserInfo) getIntent().getSerializableExtra("UserInfo");
        }
        if (getIntent().hasExtra("articlegold")) {
            this.articlegold = String.valueOf(getIntent().getStringExtra("articlegold"));
        }
        if (getIntent().hasExtra("downRefresh")) {
            getBinding().f10292L11.setEnabled(getIntent().getBooleanExtra("downRefresh", true));
        }
        initProgressBar();
        initWebView();
        initTitle();
        if (Intrinsics.areEqual("invite_friend_menu", this.fromType)) {
            getBinding().f10296lliiI1.f12655LlIl.setVisibility(0);
            getBinding().f10296lliiI1.f12655LlIl.setImageResource(R$drawable.icon_friend);
            getBinding().f10296lliiI1.f12655LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    H5Activity.initView$lambda$0(this.f8733ill, view);
                }
            });
        } else if (Intrinsics.areEqual("coupon", this.fromType)) {
            getBinding().f10296lliiI1.f12655LlIl.setVisibility(0);
            getBinding().f10296lliiI1.f12655LlIl.setImageResource(R$drawable.ic_task_question);
            getBinding().f10296lliiI1.f12655LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.I1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    H5Activity.initView$lambda$1(this.f8730ill, view);
                }
            });
        } else if (Intrinsics.areEqual("from_ad_free", this.fromType)) {
            iI1iI ii1ii = this.title;
            if (ii1ii != null && (textView3 = ii1ii.f13096iILLL1) != null) {
                textView3.setVisibility(0);
            }
            iI1iI ii1ii2 = this.title;
            if (ii1ii2 != null && (textView2 = ii1ii2.f13096iILLL1) != null) {
                textView2.setText(R$string.record);
            }
            iI1iI ii1ii3 = this.title;
            if (ii1ii3 != null && (textView = ii1ii3.f13096iILLL1) != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.I丨L
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        H5Activity.initView$lambda$2(this.f8738ill, view);
                    }
                });
            }
        }
        String str = this.fromType;
        int iHashCode = str.hashCode();
        if (iHashCode != -2083458536) {
            if (iHashCode != -1387734864) {
                initBannerAd(GoogleADConstant.CASHOUT_TOP);
            } else {
                initBannerAd(GoogleADConstant.CASHOUT_TOP);
            }
        } else if (str.equals(MainConstant.APP_H5_SHOURUMINGXI)) {
            initBannerAd(GoogleADConstant.RECORDS_TOP);
        }
        initObserver();
        getBinding().f10292L11.onRefresh(new Function1() { // from class: com.novelah.page.h5.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H5Activity.initView$lambda$3(this.f8772ill, (PageRefreshLayout) obj);
            }
        });
        getBinding().f10292L11.setEnableLoadMore(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        llL1ii lll1ii = this.myWebChromeClient;
        if (lll1ii != null) {
            Intrinsics.checkNotNull(lll1ii);
            lll1ii.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null) {
            bannerADUtil.onDestroy();
        }
        iILLl iilll = this.taskContreJavascriptInterface;
        if (iilll == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskContreJavascriptInterface");
            iilll = null;
        }
        iilll.destroy();
        com.novelah.util.LL1IL ll1il = this.timeCount;
        if (ll1il != null) {
            ll1il.onFinish();
        }
        this.timeCount = null;
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        String str = this.fromType;
        if (str != null && Intrinsics.areEqual(str, MainConstant.APP_GET_VIP_SHARE_CHANNEL)) {
            getBinding().f28277LLL.reload();
        } else if (Intrinsics.areEqual("from_ad_free", this.fromType) && !TextUtils.isEmpty(com.example.mvvm.utils.Lil.m4426IL())) {
            getBinding().f28277LLL.loadUrl("javascript:toActivityCenter()");
        }
    }
}
