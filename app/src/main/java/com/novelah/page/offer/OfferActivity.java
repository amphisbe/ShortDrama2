package com.novelah.page.offer;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseStateLayoutModelActivity;
import com.example.mvvm.utils.Lil;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ActivityOfferLayoutBinding;
import com.novelah.util.LoginUtil;
import com.ruite.ad.ADManage;
import com.ruite.ad.offerWall.AdjoeOfferWallUtil;
import com.ruite.ad.offerWall.FyberOfferWallUtil;
import com.ruite.ad.offerWall.IOfferWallCallBack;
import com.ruite.ad.offerWall.OfferWallUtil;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0014H\u0014J\b\u0010\u001a\u001a\u00020\u0014H\u0014J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u001f\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010 \u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fJ\u001a\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\u0011H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/novelah/page/offer/OfferActivity;", "Lcom/example/mvvm/base/BaseStateLayoutModelActivity;", "Lcom/novelah/page/offer/OfferViewModel;", "Lcom/novelah/storyon/databinding/ActivityOfferLayoutBinding;", "<init>", "()V", "adjoeOfferWallUtil", "Lcom/ruite/ad/offerWall/AdjoeOfferWallUtil;", "fyberOfferWallUtil", "Lcom/ruite/ad/offerWall/FyberOfferWallUtil;", "tapjoyOfferWallUtil", "Lcom/ruite/ad/offerWall/OfferWallUtil;", "offerWallAdType", "", "offerwallType", "", "mTimeOut", "", "getLayoutRes", "initView", "", "initData", "saveOfferWallOperateInfo", "getViewModelClass", "Ljava/lang/Class;", "observe", "onDestroy", "getStateLayout", "Lcom/drake/statelayout/StateLayout;", "openTapjoyOfferWall", "appKey", "openFyberOfferWall", "openAdjoeOfferWall", "onOfferWallStateChange", "state", "timeOut", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferActivity extends BaseStateLayoutModelActivity<OfferViewModel, ActivityOfferLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private AdjoeOfferWallUtil adjoeOfferWallUtil;

    @Nullable
    private FyberOfferWallUtil fyberOfferWallUtil;
    private int offerWallAdType;

    @Nullable
    private OfferWallUtil tapjoyOfferWallUtil;

    @NotNull
    private String offerwallType = "";
    private boolean mTimeOut = true;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/novelah/page/offer/OfferActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "offerWallAdType", "", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private Companion() {
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context, int offerWallAdType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OfferActivity.class);
            intent.putExtra("offerWallAdType", offerWallAdType);
            return intent;
        }

        public final void open(@NotNull Context context, int offerWallAdType) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (LoginUtil.INSTANCE.isLogin(context)) {
                Intent intent = new Intent(context, (Class<?>) OfferActivity.class);
                intent.putExtra("offerWallAdType", offerWallAdType);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onOfferWallStateChange(int state, boolean timeOut) {
        this.mTimeOut = false;
        if (state == 0) {
            ((OfferViewModel) getMViewModel()).recording(this.offerwallType, timeOut);
        } else {
            finish();
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_offer_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$1(OfferActivity offerActivity, StateLayout onRefresh, Object obj) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        offerActivity.initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$3$lambda$2(OfferActivity offerActivity, Boolean bool) {
        if (offerActivity.mTimeOut) {
            offerActivity.onOfferWallStateChange(0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void onOfferWallStateChange$default(OfferActivity offerActivity, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        offerActivity.onOfferWallStateChange(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAdjoeOfferWall$lambda$9(final OfferActivity offerActivity, final int i) {
        offerActivity.runOnUiThread(new Runnable() { // from class: com.novelah.page.offer.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                OfferActivity.onOfferWallStateChange$default(this.f9126ill, i, false, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openFyberOfferWall$lambda$7(final OfferActivity offerActivity, final int i) {
        offerActivity.runOnUiThread(new Runnable() { // from class: com.novelah.page.offer.iI丨LLL1
            @Override // java.lang.Runnable
            public final void run() {
                OfferActivity.onOfferWallStateChange$default(this.f9131ill, i, false, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openTapjoyOfferWall$lambda$5(final OfferActivity offerActivity, final int i) {
        offerActivity.runOnUiThread(new Runnable() { // from class: com.novelah.page.offer.ILil
            @Override // java.lang.Runnable
            public final void run() {
                OfferActivity.onOfferWallStateChange$default(this.f9128ill, i, false, 2, null);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<OfferViewModel> getViewModelClass() {
        return OfferViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        if (this.offerWallAdType == 0) {
            finish();
        }
        this.mTimeOut = true;
        ((OfferViewModel) getMViewModel()).showLoading();
        int i = this.offerWallAdType;
        if (i == 1) {
            this.offerwallType = "tapjoy_offerwall";
            openTapjoyOfferWall("");
        } else if (i == 3) {
            this.offerwallType = "fyber_offerwall";
            openFyberOfferWall("");
        } else if (i == 4) {
            this.offerwallType = "adjoe_offerwall";
            openAdjoeOfferWall("");
        }
        saveOfferWallOperateInfo();
    }

    private final void openFyberOfferWall(String appKey) {
        ADManage.getInstance().setUserID(Lil.m4426IL());
        FyberOfferWallUtil fyberOfferWallUtil = this.fyberOfferWallUtil;
        if (fyberOfferWallUtil != null) {
            if (fyberOfferWallUtil != null) {
                fyberOfferWallUtil.startOfferwall();
            }
        } else {
            FyberOfferWallUtil fyberOfferWallUtil2 = new FyberOfferWallUtil(this, appKey, new IOfferWallCallBack() { // from class: com.novelah.page.offer.丨il
                @Override // com.ruite.ad.offerWall.IOfferWallCallBack
                public final void onStateChange(int i) {
                    OfferActivity.openFyberOfferWall$lambda$7(this.f27913IL1Iii, i);
                }
            });
            this.fyberOfferWallUtil = fyberOfferWallUtil2;
            fyberOfferWallUtil2.initOfferwall(true);
        }
    }

    private final void openTapjoyOfferWall(String appKey) {
        ADManage.getInstance().setUserID(Lil.m4426IL());
        OfferWallUtil offerWallUtil = this.tapjoyOfferWallUtil;
        if (offerWallUtil != null) {
            if (offerWallUtil != null) {
                offerWallUtil.startTapjoyOfferwall();
            }
        } else {
            OfferWallUtil offerWallUtil2 = new OfferWallUtil(this, appKey, new IOfferWallCallBack() { // from class: com.novelah.page.offer.I丨iL
                @Override // com.ruite.ad.offerWall.IOfferWallCallBack
                public final void onStateChange(int i) {
                    OfferActivity.openTapjoyOfferWall$lambda$5(this.f27911IL1Iii, i);
                }
            });
            this.tapjoyOfferWallUtil = offerWallUtil2;
            offerWallUtil2.initTapjoyOfferwall(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void saveOfferWallOperateInfo() {
        ((OfferViewModel) getMViewModel()).saveOfferWallOperateInfo(this.offerwallType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity
    @Nullable
    public StateLayout getStateLayout() {
        return ((ActivityOfferLayoutBinding) getBinding()).f10368;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        this.offerWallAdType = getIntent().getIntExtra("offerWallAdType", 0);
        ((ActivityOfferLayoutBinding) getBinding()).f10365L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.offer.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9125ill.finish();
            }
        });
        ((ActivityOfferLayoutBinding) getBinding()).f10366LlIl.setText(getString(2131952574));
        ((ActivityOfferLayoutBinding) getBinding()).f10368.onRefresh(new Function2() { // from class: com.novelah.page.offer.I丨L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return OfferActivity.initView$lambda$1(this.f9130ill, (StateLayout) obj, obj2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        ((OfferViewModel) getMViewModel()).getVmTomeOut().observe(this, new OfferActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.offer.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfferActivity.observe$lambda$3$lambda$2(this.f9133ill, (Boolean) obj);
            }
        }));
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        OfferWallUtil offerWallUtil = this.tapjoyOfferWallUtil;
        if (offerWallUtil != null) {
            offerWallUtil.destory();
        }
        FyberOfferWallUtil fyberOfferWallUtil = this.fyberOfferWallUtil;
        if (fyberOfferWallUtil != null) {
            fyberOfferWallUtil.destory();
        }
        AdjoeOfferWallUtil adjoeOfferWallUtil = this.adjoeOfferWallUtil;
        if (adjoeOfferWallUtil != null) {
            adjoeOfferWallUtil.destory();
        }
    }

    public final void openAdjoeOfferWall(@Nullable String appKey) {
        ADManage.getInstance().setUserID(Lil.m4426IL());
        AdjoeOfferWallUtil adjoeOfferWallUtil = this.adjoeOfferWallUtil;
        if (adjoeOfferWallUtil != null) {
            if (adjoeOfferWallUtil != null) {
                adjoeOfferWallUtil.startOfferwall(Lil.m4426IL());
            }
        } else {
            AdjoeOfferWallUtil adjoeOfferWallUtil2 = new AdjoeOfferWallUtil(this, appKey, new IOfferWallCallBack() { // from class: com.novelah.page.offer.L丨1丨1丨I
                @Override // com.ruite.ad.offerWall.IOfferWallCallBack
                public final void onStateChange(int i) {
                    OfferActivity.openAdjoeOfferWall$lambda$9(this.f27912IL1Iii, i);
                }
            });
            this.adjoeOfferWallUtil = adjoeOfferWallUtil2;
            adjoeOfferWallUtil2.initOfferwall(true, Lil.m4426IL());
        }
    }
}
