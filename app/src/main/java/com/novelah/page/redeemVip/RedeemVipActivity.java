package com.novelah.page.redeemVip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.busEvent.PayEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.subscribe.RightsDescVipDialog;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityRedeemVipLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.BookCountUtil;
import com.novelah.util.ILLIi;
import com.novelah.util.LLL;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\f\u001a\u00020\tH\u0014J\b\u0010\r\u001a\u00020\tH\u0014J\b\u0010\u000e\u001a\u00020\tH\u0014J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016¨\u0006\u0016"}, d2 = {"Lcom/novelah/page/redeemVip/RedeemVipActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/redeemVip/RedeemVipVM;", "Lcom/novelah/storyon/databinding/ActivityRedeemVipLayoutBinding;", "<init>", "()V", "getLayoutRes", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemVipActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemVipActivity.kt\ncom/novelah/page/redeemVip/RedeemVipActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,180:1\n257#2,2:181\n257#2,2:183\n*S KotlinDebug\n*F\n+ 1 RedeemVipActivity.kt\ncom/novelah/page/redeemVip/RedeemVipActivity\n*L\n55#1:181,2\n77#1:183,2\n*E\n"})
public final class RedeemVipActivity extends BaseRecyclerViewModelActivity<RedeemVipVM, ActivityRedeemVipLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/redeemVip/RedeemVipActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) RedeemVipActivity.class));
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
        return R$layout.activity_redeem_vip_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(RedeemVipActivity redeemVipActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((RedeemVipVM) redeemVipActivity.getMViewModel()).queryCardClassInfo();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(RedeemVipActivity redeemVipActivity, View view) {
        RightsDescVipDialog.INSTANCE.open(redeemVipActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(RedeemVipActivity redeemVipActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(redeemVipActivity, H5Activity.INSTANCE.getIntent(redeemVipActivity, AbstractC0675.ILil(MainConstant.APP_H5_FREE_AD_CARD_PURCHASE_RECORD_PAGE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(RedeemVipActivity redeemVipActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(redeemVipActivity, H5Activity.INSTANCE.getIntent(redeemVipActivity, AbstractC0675.ILil(MainConstant.APP_H5_COMMON_PROBLEM)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(RedeemVipActivity redeemVipActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(redeemVipActivity, H5Activity.INSTANCE.getIntent(redeemVipActivity, "https://storymorph.pointsculture.com/copyright.html?"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(RedeemVipActivity redeemVipActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(redeemVipActivity, H5Activity.INSTANCE.getIntent(redeemVipActivity, "https://storymorph.pointsculture.com/privacy.html?"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$10(RedeemVipActivity redeemVipActivity, PayEvent payEvent) {
        Intrinsics.checkNotNullParameter(payEvent, "payEvent");
        if (payEvent.getState() != 1) {
            ILLIi.m8522lLi1LL(redeemVipActivity, R$string.purchase_fail);
        } else {
            ILLIi.m8522lLi1LL(redeemVipActivity, R$string.purchase_success);
            redeemVipActivity.finish();
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<RedeemVipVM> getViewModelClass() {
        return RedeemVipVM.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recyclerView = ((ActivityRedeemVipLayoutBinding) getBinding()).f10430LlIl;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.redeemVip.I1I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RedeemVipActivity.initView$lambda$0((BindingAdapter) obj, (RecyclerView) obj2);
            }
        }).setModels(new ArrayList());
        ActivityRedeemVipLayoutBinding activityRedeemVipLayoutBinding = (ActivityRedeemVipLayoutBinding) getBinding();
        if (activityRedeemVipLayoutBinding != null && (pageRefreshLayout = activityRedeemVipLayoutBinding.f10428L11) != null) {
            pageRefreshLayout.onRefresh(new Function1() { // from class: com.novelah.page.redeemVip.I丨L
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RedeemVipActivity.initView$lambda$1(this.f9739ill, (PageRefreshLayout) obj);
                }
            });
        }
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12654L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.redeemVip.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9744ill.finish();
            }
        });
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12654L11.setImageResource(R$drawable.back);
        ImageView titleIvLeftImage = ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12654L11;
        Intrinsics.checkNotNullExpressionValue(titleIvLeftImage, "titleIvLeftImage");
        titleIvLeftImage.setVisibility(0);
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10429LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.redeemVip.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemVipActivity.initView$lambda$3(this.f9743ill, view);
            }
        });
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12653ILLIi.setVisibility(0);
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12653ILLIi.setText(getString(R$string.key34_finovel));
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12656iI1iI.setVisibility(0);
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12656iI1iI.setText(R$string.record);
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10432iI1iI.f12656iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.redeemVip.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemVipActivity.initView$lambda$4(this.f9740ill, view);
            }
        });
        TextView textView = ((ActivityRedeemVipLayoutBinding) getBinding()).f10431LlLiLL.f12464L11;
        BookCountUtil bookCountUtil = BookCountUtil.INSTANCE;
        textView.setText(getString(R$string.key21, bookCountUtil.getBookCountStr()));
        ((ActivityRedeemVipLayoutBinding) getBinding()).f10431LlLiLL.f12465LlIl.setText(getString(R$string.key25, bookCountUtil.getPlayletCountStr()));
        LinearLayout llShortPlay = ((ActivityRedeemVipLayoutBinding) getBinding()).f10431LlLiLL.f12467;
        Intrinsics.checkNotNullExpressionValue(llShortPlay, "llShortPlay");
        llShortPlay.setVisibility(0);
        String string = getString(R$string.key92, getString(R$string.key93));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LLL.m8531iILLL1(this, ((ActivityRedeemVipLayoutBinding) getBinding()).f28326i1, string, getString(R$string.key93), R$color.color_C49133, new View.OnClickListener() { // from class: com.novelah.page.redeemVip.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemVipActivity.initView$lambda$5(this.f9742ill, view);
            }
        });
        String string2 = getString(R$string.key30_finovel, getString(R$string.terms), getString(R$string.privacy_policy));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$string.terms);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R$string.privacy_policy);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        LLL.m8532lLi1LL(this, ((ActivityRedeemVipLayoutBinding) getBinding()).f10433ili11, string2, string3, string4, R$color.color_C49133, new View.OnClickListener() { // from class: com.novelah.page.redeemVip.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemVipActivity.initView$lambda$6(this.f9745ill, view);
            }
        }, new View.OnClickListener() { // from class: com.novelah.page.redeemVip.ILL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemVipActivity.initView$lambda$7(this.f9736ill, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$9$lambda$8(RedeemVipActivity redeemVipActivity, BuyPointResponse buyPointResponse) {
        ((ActivityRedeemVipLayoutBinding) redeemVipActivity.getBinding()).f10424I1L11L.setText(buyPointResponse.userGoldCustom);
        ((ActivityRedeemVipLayoutBinding) redeemVipActivity.getBinding()).f10430LlIl.setLayoutManager(new LinearLayoutManager(redeemVipActivity));
        ((ActivityRedeemVipLayoutBinding) redeemVipActivity.getBinding()).f10430LlIl.setAdapter(new RedeemPointAdapter(buyPointResponse.cardList, buyPointResponse.userGold));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @NotNull
    public PageRefreshLayout getPageRefreshLayout() {
        PageRefreshLayout prlRoot = ((ActivityRedeemVipLayoutBinding) getBinding()).f10428L11;
        Intrinsics.checkNotNullExpressionValue(prlRoot, "prlRoot");
        return prlRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @Nullable
    public RecyclerView getRecycleView() {
        return ((ActivityRedeemVipLayoutBinding) getBinding()).f10430LlIl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        ((RedeemVipVM) getMViewModel()).queryCardClassInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        ((RedeemVipVM) getMViewModel()).getVmBuyPointResponse().observe(this, new RedeemVipActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.redeemVip.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedeemVipActivity.observe$lambda$9$lambda$8(this.f9741ill, (BuyPointResponse) obj);
            }
        }));
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.redeemVip.lIi丨I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RedeemVipActivity.observe$lambda$10(this.f28159IL1Iii, (PayEvent) obj);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p254lL.ILil.Ilil().m16440Ll1(getApplicationContext(), App.INSTANCE.getHandler());
    }
}
