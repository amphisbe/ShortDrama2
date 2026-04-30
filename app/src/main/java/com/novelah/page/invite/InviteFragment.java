package com.novelah.page.invite;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.drake.brv.PageRefreshLayout;
import com.example.mvvm.base.BaseFragment;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.IiL;
import com.example.mvvm.utils.Lil;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.page.h5.iILLl;
import com.novelah.page.h5.lIlii;
import com.novelah.page.h5.llL1ii;
import com.novelah.page.invite.InviteFragment;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$raw;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FrgWebPageLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgHomeWorkBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3166Lil;
import com.novelah.util.ILLIi;
import com.novelah.util.lLi1LL;
import com.novelah.widget.NestedWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\"\u0010(\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010,\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u0016\u0010.\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010!R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00102\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010!\u001a\u0004\b3\u0010)\"\u0004\b4\u0010+R\u0016\u00105\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010!R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/novelah/page/invite/InviteFragment;", "Lcom/example/mvvm/base/BaseFragment;", "Lcom/novelah/storyon/databinding/FrgWebPageLayoutBinding;", "<init>", "()V", "", "initUrl", "initProgressBar", "initWebView", "versionJavaScript", "initObserver", "", "getLayoutRes", "()I", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "lazyInitData", "onResume", "", "noParameter", "loadUrl", "(Z)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "fromType", "Ljava/lang/String;", "Z", "originalUrl", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "taskContreJavascriptInterface", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "titleName", "isTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "isBackground", "setBackground", "classUrl", "Lcom/example/mvvm/baseNet/UserInfo;", "mUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "restrict_token", "getRestrict_token", "setRestrict_token", "articlegold", "Lcom/novelah/page/h5/ll丨L1ii;", "myWebChromeClient", "Lcom/novelah/page/h5/ll丨L1ii;", "getMyWebChromeClient", "()Lcom/novelah/page/h5/ll丨L1ii;", "setMyWebChromeClient", "(Lcom/novelah/page/h5/ll丨L1ii;)V", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "TaskContreJavascriptInterface", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviteFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteFragment.kt\ncom/novelah/page/invite/InviteFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n19#2,4:506\n19#2,4:510\n1#3:514\n*S KotlinDebug\n*F\n+ 1 InviteFragment.kt\ncom/novelah/page/invite/InviteFragment\n*L\n134#1:506,4\n137#1:510,4\n*E\n"})
public final class InviteFragment extends BaseFragment<FrgWebPageLayoutBinding> {

    @NotNull
    private final Handler mHandler;

    @Nullable
    private UserInfo mUserInfo;

    @Nullable
    private llL1ii myWebChromeClient;
    private boolean noParameter;

    @Nullable
    private String restrict_token;
    private iILLl taskContreJavascriptInterface;

    @Nullable
    private String titleName;

    @NotNull
    private String fromType = "";

    @NotNull
    private String originalUrl = "";

    @NotNull
    private String isTag = "";

    @NotNull
    private String isBackground = "";

    @NotNull
    private String classUrl = "";

    @NotNull
    private String articlegold = "";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0013\u0010\u0010J-\u0010\u0017\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001a\u0010\u0010J7\u0010\u001e\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b \u0010\fJ#\u0010!\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0017¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\nH\u0017¢\u0006\u0004\b$\u0010\u0010J\u0019\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b&\u0010\f¨\u0006'"}, d2 = {"Lcom/novelah/page/invite/InviteFragment$TaskContreJavascriptInterface;", "Lcom/novelah/page/h5/丨iI丨丨LLl;", "Landroid/app/Activity;", "activity", "Landroid/webkit/WebView;", "view", "<init>", "(Lcom/novelah/page/invite/InviteFragment;Landroid/app/Activity;Landroid/webkit/WebView;)V", "", "Type", "", "showLeftBtn", "(Ljava/lang/String;)V", MainConstant.GGC, "copyCode", "closeRootVC", "()V", "showCloseBtn", "changeTitle", "refreshWindow", "type", "rigthText", "jumpUrl", "jumpRightBtn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "callService", "goldVoice", "key", "configvalue", "articleid", "shareChannel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "jumpView", "jumpWay", "(Ljava/lang/String;Ljava/lang/String;)V", "loginApp", "loginOut", "state", "changSwipeRefreshLayoutState", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TaskContreJavascriptInterface extends iILLl {
        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void callService() {
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void jumpRightBtn(@Nullable String type, @Nullable String rigthText, @Nullable String jumpUrl) {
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
            if (activity != null) {
                final InviteFragment inviteFragment = InviteFragment.this;
                activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.invite.I1I
                    @Override // java.lang.Runnable
                    public final void run() {
                        InviteFragment.TaskContreJavascriptInterface.changSwipeRefreshLayoutState$lambda$0(inviteFragment, state);
                    }
                });
            }
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void changeTitle(@NotNull String Type) {
            Intrinsics.checkNotNullParameter(Type, "Type");
            if (Intrinsics.areEqual("", Type)) {
                return;
            }
            InviteFragment.this.titleName = Type;
            InviteFragment.this.mHandler.sendEmptyMessage(2);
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
        public void refreshWindow() {
            NestedWebView nestedWebView;
            FrgWebPageLayoutBinding frgWebPageLayoutBindingAccess$getBinding = InviteFragment.access$getBinding(InviteFragment.this);
            if (frgWebPageLayoutBindingAccess$getBinding == null || (nestedWebView = frgWebPageLayoutBindingAccess$getBinding.f11586IIiI) == null) {
                return;
            }
            nestedWebView.reload();
        }

        @Override // com.novelah.page.h5.iILLl
        @JavascriptInterface
        public void showCloseBtn(@NotNull String Type) {
            Intrinsics.checkNotNullParameter(Type, "Type");
            if (Intrinsics.areEqual(Type, "yes")) {
                InviteFragment.this.mHandler.sendEmptyMessage(3);
            } else if (Intrinsics.areEqual(Type, "no")) {
                InviteFragment.this.mHandler.sendEmptyMessage(4);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void changSwipeRefreshLayoutState$lambda$0(InviteFragment inviteFragment, String str) {
            PageRefreshLayout pageRefreshLayout;
            FrgWebPageLayoutBinding frgWebPageLayoutBindingAccess$getBinding = InviteFragment.access$getBinding(inviteFragment);
            if (frgWebPageLayoutBindingAccess$getBinding != null && (pageRefreshLayout = frgWebPageLayoutBindingAccess$getBinding.f11591) != null) {
                pageRefreshLayout.setEnableRefresh(!Intrinsics.areEqual("1", str));
            }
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

    private final void initObserver() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void versionJavaScript$lambda$5(String str) {
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.frg_web_page_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0(InviteFragment inviteFragment, PageRefreshLayout onRefresh) {
        NestedWebView nestedWebView;
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        FrgWebPageLayoutBinding binding = inviteFragment.getBinding();
        if (binding != null && (nestedWebView = binding.f11586IIiI) != null) {
            nestedWebView.reload();
        }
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

    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        this.originalUrl = AbstractC0675.ILil(MainConstant.APP_H5_GETSHAREMONEY);
        initProgressBar();
        initWebView();
        initObserver();
        FrgWebPageLayoutBinding binding = getBinding();
        if (binding != null && (pageRefreshLayout2 = binding.f11591) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.invite.IL1Iii
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InviteFragment.initView$lambda$0(this.f8876ill, (PageRefreshLayout) obj);
                }
            });
        }
        FrgWebPageLayoutBinding binding2 = getBinding();
        if (binding2 == null || (pageRefreshLayout = binding2.f11591) == null) {
            return;
        }
        pageRefreshLayout.setEnableLoadMore(false);
    }

    @NotNull
    /* JADX INFO: renamed from: isBackground, reason: from getter */
    public final String getIsBackground() {
        return this.isBackground;
    }

    @NotNull
    /* JADX INFO: renamed from: isTag, reason: from getter */
    public final String getIsTag() {
        return this.isTag;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        this.mHandler.sendEmptyMessage(1);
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

    public final void setTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isTag = str;
    }

    public InviteFragment() {
        final Looper mainLooper = Looper.getMainLooper();
        this.mHandler = new Handler(mainLooper) { // from class: com.novelah.page.invite.InviteFragment$mHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    if (!this.this$0.noParameter) {
                        this.this$0.initUrl();
                    } else {
                        InviteFragment inviteFragment = this.this$0;
                        inviteFragment.loadUrl(inviteFragment.noParameter);
                    }
                }
            }
        };
    }

    public static final /* synthetic */ FrgWebPageLayoutBinding access$getBinding(InviteFragment inviteFragment) {
        return inviteFragment.getBinding();
    }

    private final void initProgressBar() {
        ProgressBar progressBar;
        ProgressBar progressBar2;
        Drawable drawable;
        ProgressBar progressBar3;
        FrgWebPageLayoutBinding binding = getBinding();
        if (binding != null && (progressBar3 = binding.f11587L11) != null) {
            progressBar3.setMax(100);
        }
        FrgWebPageLayoutBinding binding2 = getBinding();
        if (binding2 != null && (progressBar2 = binding2.f11587L11) != null) {
            Context context = getContext();
            if (context != null) {
                drawable = ContextCompat.getDrawable(context, 2131231424);
            } else {
                drawable = null;
            }
            progressBar2.setProgressDrawable(drawable);
        }
        FrgWebPageLayoutBinding binding3 = getBinding();
        if (binding3 != null && (progressBar = binding3.f11587L11) != null) {
            progressBar.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initUrl() {
        String strM4426IL = Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() == 0) {
            this.classUrl = this.originalUrl + "infversionApp=" + AppUtils.INSTANCE.appVersionName(getActivity()) + "&judge=1&appso=0";
            loadUrl(this.noParameter);
            return;
        }
        if (Lil.ILil() != null && !TextUtils.isEmpty(Lil.ILil())) {
            this.restrict_token = Lil.ILil();
            this.classUrl = this.originalUrl + "userid=" + Lil.m4426IL() + "&token=" + this.restrict_token + "&infversionApp=" + AppUtils.INSTANCE.appVersionName(getActivity()) + "&judge=1&articlegold=" + this.articlegold;
            loadUrl(this.noParameter);
            return;
        }
        this.classUrl = this.originalUrl + "infversionApp=" + AppUtils.INSTANCE.appVersionName(getActivity()) + "&judge=1&appso=0";
        loadUrl(this.noParameter);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.novelah.page.invite.InviteFragment$initWebView$3] */
    private final void initWebView() {
        WebSettings settings;
        NestedWebView nestedWebView;
        NestedWebView nestedWebView2;
        NestedWebView nestedWebView3;
        NestedWebView nestedWebView4;
        NestedWebView nestedWebView5;
        NestedWebView nestedWebView6;
        NestedWebView nestedWebView7;
        FrgWebPageLayoutBinding binding = getBinding();
        iILLl iilll = null;
        if (binding != null && (nestedWebView7 = binding.f11586IIiI) != null) {
            settings = nestedWebView7.getSettings();
        } else {
            settings = null;
        }
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        if (settings != null) {
            settings.setSupportZoom(false);
        }
        if (settings != null) {
            settings.setUseWideViewPort(true);
        }
        if (settings != null) {
            settings.setLoadWithOverviewMode(true);
        }
        if (settings != null) {
            settings.setDefaultTextEncodingName("UTF-8");
        }
        if (settings != null) {
            settings.setAllowContentAccess(true);
        }
        if (settings != null) {
            settings.setTextZoom(100);
        }
        if (settings != null) {
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        }
        if (settings != null) {
            settings.setCacheMode(-1);
        }
        if (settings != null) {
            settings.setMixedContentMode(0);
        }
        if (settings != null) {
            settings.setDomStorageEnabled(true);
        }
        if (settings != null) {
            settings.setAllowFileAccess(false);
        }
        if (settings != null) {
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
        }
        if (settings != null) {
            settings.setLoadsImagesAutomatically(true);
        }
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager cookieManager = CookieManager.getInstance();
        FrgWebPageLayoutBinding binding2 = getBinding();
        if (binding2 != null) {
            nestedWebView = binding2.f11586IIiI;
        } else {
            nestedWebView = null;
        }
        cookieManager.setAcceptThirdPartyCookies(nestedWebView, true);
        FragmentActivity activity = getActivity();
        FrgWebPageLayoutBinding binding3 = getBinding();
        if (binding3 != null) {
            nestedWebView2 = binding3.f11586IIiI;
        } else {
            nestedWebView2 = null;
        }
        this.taskContreJavascriptInterface = new TaskContreJavascriptInterface(activity, nestedWebView2);
        FrgWebPageLayoutBinding binding4 = getBinding();
        if (binding4 != null && (nestedWebView6 = binding4.f11586IIiI) != null) {
            iILLl iilll2 = this.taskContreJavascriptInterface;
            if (iilll2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taskContreJavascriptInterface");
            } else {
                iilll = iilll2;
            }
            nestedWebView6.addJavascriptInterface(iilll, "taskCentre");
        }
        FrgWebPageLayoutBinding binding5 = getBinding();
        if (binding5 != null && (nestedWebView5 = binding5.f11586IIiI) != null) {
            nestedWebView5.setWebViewClient(new WebViewClient() { // from class: com.novelah.page.invite.InviteFragment.initWebView.1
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
                    ProgressBar progressBar;
                    UicompTitleBarWhiteBgHomeWorkBinding uicompTitleBarWhiteBgHomeWorkBinding;
                    TextView textView;
                    PageRefreshLayout pageRefreshLayout;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url, "url");
                    FrgWebPageLayoutBinding frgWebPageLayoutBindingAccess$getBinding = InviteFragment.access$getBinding(InviteFragment.this);
                    if (frgWebPageLayoutBindingAccess$getBinding != null && (pageRefreshLayout = frgWebPageLayoutBindingAccess$getBinding.f11591) != null) {
                        PageRefreshLayout.finish$default(pageRefreshLayout, false, false, 3, null);
                    }
                    FrgWebPageLayoutBinding frgWebPageLayoutBindingAccess$getBinding2 = InviteFragment.access$getBinding(InviteFragment.this);
                    if (frgWebPageLayoutBindingAccess$getBinding2 != null && (uicompTitleBarWhiteBgHomeWorkBinding = frgWebPageLayoutBindingAccess$getBinding2.f11588LlIl) != null && (textView = uicompTitleBarWhiteBgHomeWorkBinding.f12663ILLIi) != null) {
                        textView.setText(view.getTitle());
                    }
                    FrgWebPageLayoutBinding frgWebPageLayoutBindingAccess$getBinding3 = InviteFragment.access$getBinding(InviteFragment.this);
                    if (frgWebPageLayoutBindingAccess$getBinding3 == null || (progressBar = frgWebPageLayoutBindingAccess$getBinding3.f11587L11) == null) {
                        return;
                    }
                    progressBar.setVisibility(8);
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
        }
        this.myWebChromeClient = new llL1ii(getActivity(), new llL1ii.IL1Iii() { // from class: com.novelah.page.invite.InviteFragment.initWebView.3
            @Override // com.novelah.page.h5.llL1ii.IL1Iii
            public void onOpenFileChooser() {
                InviteFragment.this.setBackground("Image Chooser");
            }

            @Override // com.novelah.page.h5.llL1ii.IL1Iii
            public void onReceivedTitle(WebView view, String titles) {
                TextUtils.isEmpty(titles);
            }
        }) { // from class: com.novelah.page.invite.InviteFragment.initWebView.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                ProgressBar progressBar;
                super.onProgressChanged(view, newProgress);
                FrgWebPageLayoutBinding frgWebPageLayoutBindingAccess$getBinding = InviteFragment.access$getBinding(InviteFragment.this);
                if (frgWebPageLayoutBindingAccess$getBinding != null && (progressBar = frgWebPageLayoutBindingAccess$getBinding.f11587L11) != null) {
                    progressBar.setProgress(newProgress);
                }
            }
        };
        FrgWebPageLayoutBinding binding6 = getBinding();
        if (binding6 != null && (nestedWebView4 = binding6.f11586IIiI) != null) {
            nestedWebView4.setWebChromeClient(this.myWebChromeClient);
        }
        FrgWebPageLayoutBinding binding7 = getBinding();
        if (binding7 != null && (nestedWebView3 = binding7.f11586IIiI) != null) {
            nestedWebView3.setDownloadListener(new lIlii(getActivity()));
        }
    }

    private final void versionJavaScript() {
        NestedWebView nestedWebView;
        FrgWebPageLayoutBinding binding = getBinding();
        if (binding != null && (nestedWebView = binding.f11586IIiI) != null) {
            nestedWebView.evaluateJavascript("javascript:popupWindow()", new ValueCallback() { // from class: com.novelah.page.invite.ILil
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    InviteFragment.versionJavaScript$lambda$5((String) obj);
                }
            });
        }
    }

    public final void loadUrl(boolean noParameter) {
        NestedWebView nestedWebView;
        String nickname;
        NestedWebView nestedWebView2;
        if (getContext() != null) {
            if (noParameter) {
                FrgWebPageLayoutBinding binding = getBinding();
                if (binding != null && (nestedWebView2 = binding.f11586IIiI) != null) {
                    nestedWebView2.loadUrl(this.originalUrl);
                    return;
                }
                return;
            }
            String str = this.classUrl;
            String strILil = IiL.ILil();
            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
            this.classUrl = str + "&lang=" + strILil + "&country=" + mMKVUtils.getString("country", "") + "&appName=" + getResources().getString(2131951743) + "&packageName=" + AbstractC3166Lil.ILil(App.INSTANCE.getInstance());
            UserInfo userInfo = this.mUserInfo;
            if (userInfo != null) {
                Intrinsics.checkNotNull(userInfo);
                if (userInfo.getNickname() != null) {
                    UserInfo userInfo2 = this.mUserInfo;
                    if (userInfo2 != null) {
                        nickname = userInfo2.getNickname();
                    } else {
                        nickname = null;
                    }
                    if (!TextUtils.isEmpty(nickname)) {
                        String str2 = this.classUrl;
                        UserInfo userInfo3 = this.mUserInfo;
                        Intrinsics.checkNotNull(userInfo3);
                        this.classUrl = str2 + "&nickName=" + userInfo3.getNickname();
                    }
                }
            }
            this.classUrl = this.classUrl + "&googleadid=" + mMKVUtils.getString(MainConstant.GOOGLEADID, "") + "&adtrackingenabled=" + mMKVUtils.getBoolean(MainConstant.ADTRACKINGENABLED, false);
            FrgWebPageLayoutBinding binding2 = getBinding();
            if (binding2 != null && (nestedWebView = binding2.f11586IIiI) != null) {
                nestedWebView.loadUrl(this.classUrl);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        llL1ii lll1ii = this.myWebChromeClient;
        if (lll1ii != null) {
            Intrinsics.checkNotNull(lll1ii);
            lll1ii.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil("INVITE_CHOUMA", String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.invite.InviteFragment$onCreate$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.mHandler.sendEmptyMessage(1);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.invite.InviteFragment$onCreate$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.mHandler.sendEmptyMessage(1);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
