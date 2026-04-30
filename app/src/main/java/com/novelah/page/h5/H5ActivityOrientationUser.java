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
import com.novelah.page.h5.H5ActivityOrientationUser;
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
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002BAB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0004R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\"\u0010#\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0018R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0018\u001a\u0004\b1\u0010$\"\u0004\b2\u0010&R\u0016\u00103\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u0018R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/novelah/page/h5/H5ActivityOrientationUser;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/ActivityH5Binding;", "<init>", "()V", "", "initUrl", "initTitle", "initProgressBar", "initWebView", "initObserver", "", "getLayoutRes", "()I", "initView", "initData", "", "noParameter", "loadUrl", "(Z)V", "onResume", "onDestroy", "", "fromType", "Ljava/lang/String;", "Z", "originalUrl", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "taskContreJavascriptInterface", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "titleName", "Lcom/novelah/util/iI1i丨I;", "title", "Lcom/novelah/util/iI1i丨I;", "isCanClick", "isBackground", "()Ljava/lang/String;", "setBackground", "(Ljava/lang/String;)V", "Lcom/novelah/util/LL1IL;", "timeCount", "Lcom/novelah/util/LL1IL;", "showRewardDialog", "I", "classUrl", "Lcom/example/mvvm/baseNet/UserInfo;", "mUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "restrict_token", "getRestrict_token", "setRestrict_token", "articlegold", "Lcom/novelah/page/h5/ll丨L1ii;", "myWebChromeClient", "Lcom/novelah/page/h5/ll丨L1ii;", "getMyWebChromeClient", "()Lcom/novelah/page/h5/ll丨L1ii;", "setMyWebChromeClient", "(Lcom/novelah/page/h5/ll丨L1ii;)V", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "taskStateResponse", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "Companion", "TaskContreJavascriptInterface", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nH5ActivityOrientationUser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H5ActivityOrientationUser.kt\ncom/novelah/page/h5/H5ActivityOrientationUser\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,675:1\n19#2,4:676\n19#2,4:680\n19#2,4:684\n*S KotlinDebug\n*F\n+ 1 H5ActivityOrientationUser.kt\ncom/novelah/page/h5/H5ActivityOrientationUser\n*L\n445#1:676,4\n455#1:680,4\n460#1:684,4\n*E\n"})
public final class H5ActivityOrientationUser extends BaseActivity<ActivityH5Binding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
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
    private final Handler mHandler = new H5ActivityOrientationUser$mHandler$1(this);

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ,\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJ*\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\tJ\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\tJ0\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/h5/H5ActivityOrientationUser$Companion;", "", "<init>", "()V", "getIntent", "Landroid/content/Intent;", AdminPermission.CONTEXT, "Landroid/content/Context;", "originalUrl", "", "open", "", "fromType", "noParameter", "", "mUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            Intent intent = new Intent(context, (Class<?>) H5ActivityOrientationUser.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            return intent;
        }

        public final void open(@NotNull Context context, @Nullable String originalUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (originalUrl == null || originalUrl.length() == 0) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) H5ActivityOrientationUser.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        private Companion() {
        }

        public static /* synthetic */ Intent getIntent$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.getIntent(context, str, str2, z);
        }

        public static /* synthetic */ void open$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            companion.open(context, str, str2, z);
        }

        @Nullable
        public final Intent getIntent(@NotNull Context context, @Nullable String originalUrl, @NotNull String fromType, boolean noParameter) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            if (originalUrl == null || originalUrl.length() == 0) {
                return null;
            }
            Intent intent = new Intent(context, (Class<?>) H5ActivityOrientationUser.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            intent.putExtra("fromType", fromType);
            intent.putExtra("noParameter", noParameter);
            return intent;
        }

        public final void open(@NotNull Context context, @Nullable String originalUrl, @NotNull String fromType, boolean noParameter) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            if (originalUrl == null || originalUrl.length() == 0) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) H5ActivityOrientationUser.class);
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
            if (originalUrl == null || originalUrl.length() == 0) {
                return null;
            }
            Intent intent = new Intent(context, (Class<?>) H5ActivityOrientationUser.class);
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
            Intent intent = new Intent(context, (Class<?>) H5ActivityOrientationUser.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            intent.putExtra("fromType", fromType);
            intent.putExtra("noParameter", false);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        @Nullable
        public final Intent getIntent(@Nullable Context context, @Nullable String originalUrl, @Nullable String fromType, @Nullable UserInfo mUserInfo) {
            Intent intent = new Intent(context, (Class<?>) H5ActivityOrientationUser.class);
            intent.setFlags(268435456);
            intent.putExtra("originalUrl", originalUrl);
            intent.putExtra("fromType", fromType);
            intent.putExtra("UserInfo", mUserInfo);
            return intent;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0013\u0010\u0010J-\u0010\u0017\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001a\u0010\u0010J7\u0010\u001e\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b \u0010\fJ#\u0010!\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0017¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\nH\u0017¢\u0006\u0004\b$\u0010\u0010J\u0019\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b&\u0010\f¨\u0006'"}, d2 = {"Lcom/novelah/page/h5/H5ActivityOrientationUser$TaskContreJavascriptInterface;", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "Landroid/app/Activity;", "activity", "Landroid/webkit/WebView;", "view", "<init>", "(Lcom/novelah/page/h5/H5ActivityOrientationUser;Landroid/app/Activity;Landroid/webkit/WebView;)V", "", "Type", "", "showLeftBtn", "(Ljava/lang/String;)V", MainConstant.GGC, "copyCode", "closeRootVC", "()V", "showCloseBtn", "changeTitle", "refreshWindow", "type", "rigthText", "jumpUrl", "jumpRightBtn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "callService", "goldVoice", "key", "configvalue", "articleid", "shareChannel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "jumpView", "jumpWay", "(Ljava/lang/String;Ljava/lang/String;)V", "loginApp", "loginOut", "state", "changSwipeRefreshLayoutState", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            final H5ActivityOrientationUser h5ActivityOrientationUser = H5ActivityOrientationUser.this;
            activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.IL丨丨l
                @Override // java.lang.Runnable
                public final void run() {
                    H5ActivityOrientationUser.TaskContreJavascriptInterface.changSwipeRefreshLayoutState$lambda$1(h5ActivityOrientationUser, state);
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
            H5ActivityOrientationUser.this.titleName = Type;
            H5ActivityOrientationUser.this.mHandler.sendEmptyMessage(2);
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
            final H5ActivityOrientationUser h5ActivityOrientationUser = H5ActivityOrientationUser.this;
            activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.Lil
                @Override // java.lang.Runnable
                public final void run() {
                    H5ActivityOrientationUser.TaskContreJavascriptInterface.jumpRightBtn$lambda$0(this.f8748ill, type, rigthText, jumpUrl, h5ActivityOrientationUser);
                }
            });
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void refreshWindow() {
            H5ActivityOrientationUser.this.getBinding().f28277LLL.reload();
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void showCloseBtn(@NotNull String Type) {
            Intrinsics.checkNotNullParameter(Type, "Type");
            if (Intrinsics.areEqual(Type, "yes")) {
                H5ActivityOrientationUser.this.mHandler.sendEmptyMessage(3);
            } else if (Intrinsics.areEqual(Type, "no")) {
                H5ActivityOrientationUser.this.mHandler.sendEmptyMessage(4);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void changSwipeRefreshLayoutState$lambda$1(H5ActivityOrientationUser h5ActivityOrientationUser, String str) {
            PageRefreshLayout pageRefreshLayout = h5ActivityOrientationUser.getBinding().f10292L11;
            if (pageRefreshLayout != null) {
                pageRefreshLayout.setEnableRefresh(!Intrinsics.areEqual("1", str));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void jumpRightBtn$lambda$0(TaskContreJavascriptInterface taskContreJavascriptInterface, String str, String str2, String str3, H5ActivityOrientationUser h5ActivityOrientationUser) {
            taskContreJavascriptInterface.goJumpRightBtn(str, str2, str3, h5ActivityOrientationUser.title);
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

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_h5;
    }

    private final void initObserver() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.h5.H5ActivityOrientationUser$initObserver$$inlined$observe$1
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
        p2691lIii.IL1Iii.ILil(BusKeyKt.Show_Order_Continue_Dialog, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.h5.H5ActivityOrientationUser$initObserver$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                new IL1Iii.C0067IL1Iii(this.this$0).ILil(new ContinueOrderDialog(this.this$0)).show();
            }
        });
        p2691lIii.IL1Iii.ILil("TaskCenterNoAd", Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.h5.H5ActivityOrientationUser$initObserver$$inlined$observe$3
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
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    H5ActivityOrientationUser.initTitle$lambda$3(this.f8801ill, view);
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
    public static final void initTitle$lambda$3(H5ActivityOrientationUser h5ActivityOrientationUser, View view) {
        if (h5ActivityOrientationUser.taskContreJavascriptInterface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskContreJavascriptInterface");
        }
        iILLl iilll = h5ActivityOrientationUser.taskContreJavascriptInterface;
        if (iilll == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskContreJavascriptInterface");
            iilll = null;
        }
        iilll.clickLeftBtn();
        String str = h5ActivityOrientationUser.isBackground;
        if (str != null && !TextUtils.equals("", str)) {
            h5ActivityOrientationUser.isBackground = "";
        }
        if (h5ActivityOrientationUser.noParameter) {
            h5ActivityOrientationUser.finish();
        } else if (h5ActivityOrientationUser.getBinding().f28277LLL.canGoBack()) {
            h5ActivityOrientationUser.getBinding().f28277LLL.goBack();
        } else {
            h5ActivityOrientationUser.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(H5ActivityOrientationUser h5ActivityOrientationUser, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        h5ActivityOrientationUser.getBinding().f28277LLL.reload();
        return Unit.INSTANCE;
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

    public final void setBackground(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isBackground = str;
    }

    public final void setMyWebChromeClient(@Nullable llL1ii lll1ii) {
        this.myWebChromeClient = lll1ii;
    }

    public final void setRestrict_token(@Nullable String str) {
        this.restrict_token = str;
    }

    private final void initProgressBar() {
        getBinding().f10293LlIl.setMax(100);
        getBinding().f10293LlIl.setProgressDrawable(getResources().getDrawable(2131231424));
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
    public static final void initView$lambda$0(H5ActivityOrientationUser h5ActivityOrientationUser, View view) {
        if (!AbstractC3169il.ILil()) {
            App.Companion companion = App.INSTANCE;
            companion.getFireBaseInstance().IL1Iii("Invite", companion.getAnalyticsBundle("invite_top_friend"));
            if (LoginUtil.INSTANCE.isLogin(h5ActivityOrientationUser)) {
                INSTANCE.open(h5ActivityOrientationUser, AbstractC0675.ILil(MainConstant.APP_H5_INVITEFRIEND));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(H5ActivityOrientationUser h5ActivityOrientationUser, View view) {
        if (!AbstractC3169il.ILil() && LoginUtil.INSTANCE.isLogin(h5ActivityOrientationUser)) {
            INSTANCE.open(h5ActivityOrientationUser, AbstractC0675.ILil(MainConstant.APP_H5_COUPON_ILLUSTRATE));
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.novelah.page.h5.H5ActivityOrientationUser$initWebView$3] */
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
        getBinding().f28277LLL.setWebViewClient(new WebViewClient() { // from class: com.novelah.page.h5.H5ActivityOrientationUser.initWebView.1
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(error, "error");
                super.onReceivedError(view, request, error);
                request.isForMainFrame();
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                PageRefreshLayout.finish$default(H5ActivityOrientationUser.this.getBinding().f10292L11, false, false, 3, null);
                H5ActivityOrientationUser.this.getBinding().f10296lliiI1.f12653ILLIi.setText(view.getTitle());
                H5ActivityOrientationUser.this.getBinding().f10293LlIl.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(error, "error");
                super.onReceivedSslError(view, handler, error);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                return super.shouldOverrideUrlLoading(view, url);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                super.onReceivedError(view, errorCode, description, failingUrl);
            }
        });
        this.myWebChromeClient = new llL1ii(new llL1ii.IL1Iii() { // from class: com.novelah.page.h5.H5ActivityOrientationUser.initWebView.3
            @Override // com.novelah.page.h5.llL1ii.IL1Iii
            public void onOpenFileChooser() {
                H5ActivityOrientationUser.this.setBackground("Image Chooser");
            }

            @Override // com.novelah.page.h5.llL1ii.IL1Iii
            public void onReceivedTitle(WebView view, String titles) {
                iI1iI ii1ii;
                TextView textView;
                if (!TextUtils.isEmpty(titles) && (ii1ii = H5ActivityOrientationUser.this.title) != null && (textView = ii1ii.f13093IiL) != null) {
                    textView.setText(titles);
                }
            }
        }) { // from class: com.novelah.page.h5.H5ActivityOrientationUser.initWebView.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                ProgressBar progressBar = H5ActivityOrientationUser.this.getBinding().f10293LlIl;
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
        if (getIntent().hasExtra("fromType")) {
            String stringExtra = getIntent().getStringExtra("fromType");
            Intrinsics.checkNotNull(stringExtra);
            this.fromType = stringExtra;
            if (Intrinsics.areEqual("invite_friend_menu", stringExtra)) {
                getBinding().f10296lliiI1.f12655LlIl.setVisibility(0);
                getBinding().f10296lliiI1.f12655LlIl.setImageResource(R$drawable.icon_friend);
                getBinding().f10296lliiI1.f12655LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.ILL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        H5ActivityOrientationUser.initView$lambda$0(this.f8732ill, view);
                    }
                });
            } else if (Intrinsics.areEqual("coupon", this.fromType)) {
                getBinding().f10296lliiI1.f12655LlIl.setVisibility(0);
                getBinding().f10296lliiI1.f12655LlIl.setImageResource(R$drawable.ic_task_question);
                getBinding().f10296lliiI1.f12655LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.Ll丨1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        H5ActivityOrientationUser.initView$lambda$1(this.f8751ill, view);
                    }
                });
            }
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
        initProgressBar();
        initWebView();
        initTitle();
        initObserver();
        getBinding().f10292L11.onRefresh(new Function1() { // from class: com.novelah.page.h5.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H5ActivityOrientationUser.initView$lambda$2(this.f8768ill, (PageRefreshLayout) obj);
            }
        });
        getBinding().f10292L11.setEnableLoadMore(false);
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
        }
    }
}
