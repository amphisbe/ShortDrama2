package com.novelah.page.subscribe;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.busEvent.PayEvent;
import com.novelah.dialog.VipOfferDialog;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.ChatAccessResp;
import com.novelah.net.response.GetShowChatConfigResp;
import com.novelah.net.response.ShowChatConfigDataChatConfigList;
import com.novelah.net.response.SubscribeCouponsResp;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityVipSubLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LL1IL;
import com.novelah.util.LLL;
import com.safedk.android.utils.Logger;
import com.thinkup.core.common.oo.o;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rH\u0014J\b\u0010!\u001a\u00020\u001bH\u0014J\b\u0010\"\u001a\u00020\u001bH\u0016J\b\u0010#\u001a\u00020\u001bH\u0002J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\rH\u0002J\b\u0010&\u001a\u00020\u001bH\u0014J\u000e\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u00020\u001bH\u0014J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020/H\u0014J\b\u00100\u001a\u000201H\u0016J\n\u00102\u001a\u0004\u0018\u000103H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010'\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011¨\u00065"}, d2 = {"Lcom/novelah/page/subscribe/SubscribeActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/subscribe/SubscribeVM;", "Lcom/novelah/storyon/databinding/ActivityVipSubLayoutBinding;", "<init>", "()V", "offer", "Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "getOffer", "()Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "setOffer", "(Lcom/novelah/net/response/BuyPointResponse$BuyPoint;)V", "ishowChatName", "", "getIshowChatName", "()Z", "setIshowChatName", "(Z)V", "subscribeData", "", "getSubscribeData", "()Ljava/util/List;", "setSubscribeData", "(Ljava/util/List;)V", "getLayoutRes", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "findBaseView", "isAppearanceLightStatusBars", "isJustPaddingBottom", "initView", "onBackPressed", "backPage", "setHeepText", "isShowChat", "initData", "popOfferDialog", "getPopOfferDialog", "setPopOfferDialog", "showUI", "data", "Lcom/novelah/net/response/BuyPointResponse;", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscribeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscribeActivity.kt\ncom/novelah/page/subscribe/SubscribeActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,703:1\n257#2,2:704\n257#2,2:706\n257#2,2:730\n257#2,2:732\n299#2,2:734\n278#2,2:736\n257#2,2:738\n257#2,2:740\n257#2,2:742\n257#2,2:744\n278#2,2:746\n1863#3,2:708\n1863#3,2:710\n1863#3,2:726\n1863#3,2:728\n19#4,4:712\n19#4,4:716\n243#5,6:720\n257#5,6:748\n1#6:754\n*S KotlinDebug\n*F\n+ 1 SubscribeActivity.kt\ncom/novelah/page/subscribe/SubscribeActivity\n*L\n96#1:704,2\n104#1:706,2\n246#1:730,2\n247#1:732,2\n280#1:734,2\n290#1:736,2\n366#1:738,2\n371#1:740,2\n386#1:742,2\n387#1:744,2\n438#1:746,2\n551#1:708,2\n572#1:710,2\n310#1:726,2\n468#1:728,2\n631#1:712,4\n653#1:716,4\n175#1:720,6\n215#1:748,6\n*E\n"})
public final class SubscribeActivity extends BaseRecyclerViewModelActivity<SubscribeVM, ActivityVipSubLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private boolean ishowChatName;

    @Nullable
    private BuyPointResponse.BuyPoint offer;
    private boolean popOfferDialog;

    @NotNull
    private List<BuyPointResponse.BuyPoint> subscribeData = new ArrayList();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/subscribe/SubscribeActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) SubscribeActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8(SubscribeActivity subscribeActivity, View view) {
        view.setVisibility(4);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10593li11.getLayoutParams().width = (int) subscribeActivity.getResources().getDimension(2131165492);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10585LlIl.setVisibility(0);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f28400iI.setVisibility(0);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10586LlLiLL.setVisibility(0);
        subscribeActivity.ishowChatName = true;
        RecyclerView.Adapter adapter = ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10579I1L11L.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10593li11.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$9(SubscribeActivity subscribeActivity, View view) {
        view.setVisibility(4);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10593li11.getLayoutParams().width = (int) subscribeActivity.getResources().getDimension(2131165760);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10583L11.setVisibility(0);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f28400iI.setVisibility(8);
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10586LlLiLL.setVisibility(8);
        subscribeActivity.ishowChatName = false;
        RecyclerView.Adapter adapter = ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10579I1L11L.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10593li11.requestLayout();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void findBaseView(boolean isAppearanceLightStatusBars, boolean isJustPaddingBottom) {
        super.findBaseView(false, isJustPaddingBottom);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_vip_sub_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void backPage() {
        if (this.popOfferDialog) {
            finish();
            return;
        }
        BuyPointResponse.BuyPoint buyPoint = this.offer;
        if (buyPoint == null) {
            finish();
        } else if (!buyPoint.isSpecialOffer || buyPoint.overTime > 0) {
            finish();
        } else {
            VipOfferDialog.INSTANCE.open(this, buyPoint);
            this.popOfferDialog = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0(SubscribeActivity subscribeActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        subscribeActivity.initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$17(final SubscribeActivity subscribeActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        Function2 function2 = new Function2() { // from class: com.novelah.page.subscribe.Ll丨1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SubscribeActivity.initView$lambda$17$lambda$10((BuyPointResponse.BuyPoint) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(BuyPointResponse.BuyPoint.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(BuyPointResponse.BuyPoint.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(BuyPointResponse.BuyPoint.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onCreate(new Function2() { // from class: com.novelah.page.subscribe.lIi丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SubscribeActivity.initView$lambda$17$lambda$11((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onBind(new Function1() { // from class: com.novelah.page.subscribe.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubscribeActivity.initView$lambda$17$lambda$16(this.f9802ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$17$lambda$10(BuyPointResponse.BuyPoint addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return addType.type == 1 ? R$layout.item_vip_layout : R$layout.item_vip_two_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$17$lambda$11(BindingAdapter.BindingViewHolder onCreate, int i) {
        Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r15v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, android.view.View] */
    public static final Unit initView$lambda$17$lambda$16(final SubscribeActivity subscribeActivity, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        int itemViewType = onBind.getItemViewType();
        if (itemViewType == 2131558801) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = onBind.findView(R$id.ll_down);
            RelativeLayout relativeLayout = (RelativeLayout) onBind.findView(R$id.rl_container);
            RelativeLayout relativeLayout2 = (RelativeLayout) onBind.findView(R$id.rl_bg);
            ImageView imageView = (ImageView) onBind.findView(R$id.iv_select);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = onBind.findView(R$id.tv_countdown_sec);
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = onBind.findView(R$id.tv_countdown_min);
            final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            objectRef4.element = onBind.findView(R$id.tv_countdown_hour);
            TextView textView = (TextView) onBind.findView(R$id.tv_vip_time);
            TextView textView2 = (TextView) onBind.findView(R$id.tv_vip_offer);
            TextView textView3 = (TextView) onBind.findView(R$id.tv_offer_price);
            textView3.getPaint().setFlags(16);
            TextView textView4 = (TextView) onBind.findView(R$id.tv_price);
            TextView textView5 = (TextView) onBind.findView(R$id.tv_automatically);
            final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            ?? model = onBind.getModel();
            objectRef5.element = model;
            imageView.setVisibility(((BuyPointResponse.BuyPoint) model).isDefaultRecommend ? 0 : 8);
            relativeLayout2.setVisibility(((BuyPointResponse.BuyPoint) objectRef5.element).isDefaultRecommend ? 0 : 8);
            textView.setText("");
            if (!Intrinsics.areEqual(o.C0953o.mn, ((BuyPointResponse.BuyPoint) objectRef5.element).timeUnit)) {
                int i = ((BuyPointResponse.BuyPoint) objectRef5.element).days;
                if (i == 1) {
                    textView.setText(onBind.getContext().getString(R$string.key4_fl));
                } else if (i == 3) {
                    textView.setText(onBind.getContext().getString(R$string.key5_fl));
                } else if (i != 12) {
                    Context context = onBind.getContext();
                    int i2 = ((BuyPointResponse.BuyPoint) objectRef5.element).days;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    textView.setText(context.getString(R$string.free_months, sb.toString()));
                } else {
                    textView.setText(onBind.getContext().getString(R$string.key6_fl));
                }
            } else if (7 == ((BuyPointResponse.BuyPoint) objectRef5.element).days) {
                textView.setText(onBind.getContext().getString(R$string.key3_fl));
            } else {
                Context context2 = onBind.getContext();
                int i3 = ((BuyPointResponse.BuyPoint) objectRef5.element).days;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i3);
                textView.setText(context2.getString(R$string.free_days, sb2.toString()));
            }
            String str = ((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayPrice;
            textView4.setText((str == null || str.length() == 0) ? ((BuyPointResponse.BuyPoint) objectRef5.element).paymentPlatformAmountStr : ((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayPrice);
            String str2 = ((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayOriginalPrice;
            textView3.setText((str2 == null || str2.length() == 0) ? ((BuyPointResponse.BuyPoint) objectRef5.element).paymentPlatformAmountStr : ((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayOriginalPrice);
            textView5.setVisibility(((BuyPointResponse.BuyPoint) objectRef5.element).isFirst != 1 ? 8 : 0);
            textView5.setText((Intrinsics.areEqual(o.C0953o.mn, ((BuyPointResponse.BuyPoint) objectRef5.element).timeUnit) && 7 == ((BuyPointResponse.BuyPoint) objectRef5.element).days) ? onBind.getContext().getString(R$string.key7_fl, ((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayOriginalPrice) : onBind.getContext().getString(R$string.key67, ((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayOriginalPrice));
            textView2.setText(!TextUtils.isEmpty(((BuyPointResponse.BuyPoint) objectRef5.element).leftTips) ? ((BuyPointResponse.BuyPoint) objectRef5.element).leftTips : ((BuyPointResponse.BuyPoint) objectRef5.element).rightTips);
            textView2.setVisibility(TextUtils.isEmpty(((BuyPointResponse.BuyPoint) objectRef5.element).leftTips) && TextUtils.isEmpty(((BuyPointResponse.BuyPoint) objectRef5.element).rightTips) ? 4 : 0);
            T t = objectRef5.element;
            if (((BuyPointResponse.BuyPoint) t).discount != 0.0d || ((BuyPointResponse.BuyPoint) t).isFirst == 1) {
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SubscribeActivity.initView$lambda$17$lambda$16$lambda$13(this.f9813ill, objectRef5, onBind, view);
                }
            });
            if (((BuyPointResponse.BuyPoint) objectRef5.element).overTime > 0) {
                new LL1IL(((BuyPointResponse.BuyPoint) objectRef5.element).overTime, 1000L, new LL1IL.IL1Iii() { // from class: com.novelah.page.subscribe.SubscribeActivity$initView$9$3$2
                    @Override // com.novelah.util.LL1IL.IL1Iii
                    public void everySecond(long millisUntilFinished) {
                        StringBuilder sb3;
                        StringBuilder sb4;
                        StringBuilder sb5;
                        if (this.this$0.isFinishing()) {
                            return;
                        }
                        long j = 3600000;
                        long j2 = millisUntilFinished / j;
                        long j3 = millisUntilFinished % j;
                        if (j2 < 10) {
                            sb3 = new StringBuilder();
                            sb3.append("0");
                        } else {
                            sb3 = new StringBuilder();
                        }
                        sb3.append(j2);
                        String string = sb3.toString();
                        long j4 = 60000;
                        long j5 = j3 / j4;
                        long j6 = j3 % j4;
                        if (j5 < 10) {
                            sb4 = new StringBuilder();
                            sb4.append("0");
                        } else {
                            sb4 = new StringBuilder();
                        }
                        sb4.append(j5);
                        String string2 = sb4.toString();
                        long j7 = j6 / ((long) 1000);
                        if (j7 < 10) {
                            sb5 = new StringBuilder();
                            sb5.append("0");
                        } else {
                            sb5 = new StringBuilder();
                        }
                        sb5.append(j7);
                        String string3 = sb5.toString();
                        objectRef4.element.setText(string);
                        objectRef3.element.setText(string2);
                        objectRef2.element.setText(string3);
                        objectRef5.element.overTime = millisUntilFinished;
                    }

                    @Override // com.novelah.util.LL1IL.IL1Iii
                    public void finish() {
                        if (this.this$0.isFinishing()) {
                            return;
                        }
                        objectRef4.element.setText("00");
                        objectRef3.element.setText("00");
                        objectRef2.element.setText("00");
                        objectRef.element.setVisibility(8);
                        objectRef5.element.overTime = 0L;
                        Bus bus = Bus.INSTANCE;
                        p2691lIii.IL1Iii.ILil(BusKeyKt.COUNT_DOWN_FINISH, String.class).I1I("");
                    }
                }).start();
                ((View) objectRef.element).setVisibility(0);
            } else {
                ((TextView) objectRef4.element).setText("00");
                ((TextView) objectRef3.element).setText("00");
                ((TextView) objectRef2.element).setText("00");
                ((View) objectRef.element).setVisibility(8);
            }
        } else if (itemViewType == 2131558803) {
            RelativeLayout relativeLayout3 = (RelativeLayout) onBind.findView(R$id.rl_bg);
            RelativeLayout relativeLayout4 = (RelativeLayout) onBind.findView(R$id.rl_container);
            ImageView imageView2 = (ImageView) onBind.findView(R$id.iv_select);
            TextView textView6 = (TextView) onBind.findView(R$id.tv_vip_time);
            TextView textView7 = (TextView) onBind.findView(R$id.tv_vip_offer);
            TextView textView8 = (TextView) onBind.findView(R$id.tv_offer_price);
            textView8.getPaint().setFlags(16);
            TextView textView9 = (TextView) onBind.findView(R$id.tv_price);
            final Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
            ?? model2 = onBind.getModel();
            objectRef6.element = model2;
            imageView2.setVisibility(((BuyPointResponse.BuyPoint) model2).isDefaultRecommend ? 0 : 8);
            relativeLayout3.setVisibility(((BuyPointResponse.BuyPoint) objectRef6.element).isDefaultRecommend ? 0 : 8);
            textView6.setText("");
            if (!Intrinsics.areEqual(o.C0953o.mn, ((BuyPointResponse.BuyPoint) objectRef6.element).timeUnit)) {
                int i4 = ((BuyPointResponse.BuyPoint) objectRef6.element).days;
                if (i4 == 1) {
                    textView6.setText(onBind.getContext().getString(R$string.key4_fl));
                } else if (i4 == 3) {
                    textView6.setText(onBind.getContext().getString(R$string.key5_fl));
                } else if (i4 != 12) {
                    Context context3 = onBind.getContext();
                    int i5 = ((BuyPointResponse.BuyPoint) objectRef6.element).days;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i5);
                    textView6.setText(context3.getString(R$string.free_months, sb3.toString()));
                } else {
                    textView6.setText(onBind.getContext().getString(R$string.key6_fl));
                }
            } else if (7 == ((BuyPointResponse.BuyPoint) objectRef6.element).days) {
                textView6.setText(onBind.getContext().getString(R$string.key3_fl));
            } else {
                Context context4 = onBind.getContext();
                int i6 = ((BuyPointResponse.BuyPoint) objectRef6.element).days;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(i6);
                textView6.setText(context4.getString(R$string.free_days, sb4.toString()));
            }
            String str3 = ((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayPrice;
            textView9.setText((str3 == null || str3.length() == 0) ? ((BuyPointResponse.BuyPoint) objectRef6.element).paymentPlatformAmountStr : ((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayPrice);
            String str4 = ((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayOriginalPrice;
            textView8.setText((str4 == null || str4.length() == 0) ? ((BuyPointResponse.BuyPoint) objectRef6.element).paymentPlatformAmountStr : ((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayOriginalPrice);
            T t2 = objectRef6.element;
            double d = ((BuyPointResponse.BuyPoint) t2).discount;
            if (((BuyPointResponse.BuyPoint) t2).discount != 0.0d) {
                textView8.setVisibility(0);
                textView9.setVisibility(0);
                textView7.setVisibility(TextUtils.isEmpty(((BuyPointResponse.BuyPoint) objectRef6.element).rightTips) ? 4 : 0);
                textView7.setText(((BuyPointResponse.BuyPoint) objectRef6.element).rightTips);
            } else if (((BuyPointResponse.BuyPoint) t2).days == 1) {
                textView8.setVisibility(8);
                String str5 = ((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayPrice;
                textView9.setText((str5 == null || str5.length() == 0) ? ((BuyPointResponse.BuyPoint) objectRef6.element).paymentPlatformAmountStr : ((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayPrice);
                textView9.setVisibility(0);
                textView7.setVisibility(4);
            } else {
                String str6 = ((BuyPointResponse.BuyPoint) t2).googlePlayPrice;
                textView9.setText((str6 == null || str6.length() == 0) ? ((BuyPointResponse.BuyPoint) objectRef6.element).paymentPlatformAmountStr : ((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayPrice);
                textView8.setVisibility(8);
                textView9.setVisibility(0);
                textView7.setVisibility(4);
            }
            relativeLayout4.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SubscribeActivity.initView$lambda$17$lambda$16$lambda$15(this.f9796ill, objectRef6, onBind, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(SubscribeActivity subscribeActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(subscribeActivity, H5Activity.INSTANCE.getIntent(subscribeActivity, AbstractC0675.ILil(MainConstant.APP_H5_FREE_AD_CARD_PURCHASE_RECORD_PAGE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(SubscribeActivity subscribeActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(subscribeActivity, H5Activity.INSTANCE.getIntent(subscribeActivity, "https://storymorph.pointsculture.com/copyright.html?"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(SubscribeActivity subscribeActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(subscribeActivity, H5Activity.INSTANCE.getIntent(subscribeActivity, "https://storymorph.pointsculture.com/privacy.html?"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final SubscribeActivity subscribeActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(ShowChatConfigDataChatConfigList.class.getModifiers());
        final int i = R$layout.item_chat_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShowChatConfigDataChatConfigList.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.subscribe.SubscribeActivity$initView$lambda$7$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(ShowChatConfigDataChatConfigList.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.subscribe.SubscribeActivity$initView$lambda$7$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.subscribe.llliI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubscribeActivity.initView$lambda$7$lambda$6(this.f9809ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$7$lambda$6(final SubscribeActivity subscribeActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_type)).setText(((ShowChatConfigDataChatConfigList) objectRef.element).getChatTypeName());
        ((TextView) onBind.findView(R$id.tv_type)).setVisibility(subscribeActivity.ishowChatName ? 0 : 8);
        ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(subscribeActivity).m4203ILl(((ShowChatConfigDataChatConfigList) objectRef.element).getPhoto()).m139951(2131231472)).Lil(2131231472)).m4194iLI((ImageView) onBind.findView(R$id.iv_type));
        ((LinearLayout) onBind.findView(R$id.ll_type)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.LlLI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscribeActivity.initView$lambda$7$lambda$6$lambda$5(this.f9803ill, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33$lambda$25(SubscribeActivity subscribeActivity, BuyPointResponse buyPointResponse) {
        if (buyPointResponse != null) {
            subscribeActivity.showUI(buyPointResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33$lambda$27(SubscribeActivity subscribeActivity, ChatAccessResp chatAccessResp) {
        AppUtils.INSTANCE.startBrowser(chatAccessResp.getUrl(), subscribeActivity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$33$lambda$32(SubscribeActivity subscribeActivity, UserInfo userInfo) {
        if (userInfo != null) {
            ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f28403lL.setText(userInfo.getNickname());
            ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f28397L1iI1.setText(subscribeActivity.getString(R$string.invitation_code) + "  " + userInfo.getGgc());
            String photo = userInfo.getPhoto();
            if (photo != null) {
                if (photo.length() <= 0) {
                    photo = null;
                }
                if (photo != null) {
                    ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(subscribeActivity).m4203ILl(photo).Lil(2131231472)).m139951(2131231472)).m4194iLI(((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10591ill);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$43(SubscribeActivity subscribeActivity, PayEvent payEvent) {
        Intrinsics.checkNotNullParameter(payEvent, "payEvent");
        if (payEvent.getState() == 1) {
            subscribeActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setHeepText$lambda$20(SubscribeActivity subscribeActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(subscribeActivity, H5Activity.INSTANCE.getIntent(subscribeActivity, AbstractC0675.ILil(MainConstant.APP_H5_COMMON_PROBLEM)));
    }

    public final boolean getIshowChatName() {
        return this.ishowChatName;
    }

    @Nullable
    public final BuyPointResponse.BuyPoint getOffer() {
        return this.offer;
    }

    public final boolean getPopOfferDialog() {
        return this.popOfferDialog;
    }

    @NotNull
    public final List<BuyPointResponse.BuyPoint> getSubscribeData() {
        return this.subscribeData;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<SubscribeVM> getViewModelClass() {
        return SubscribeVM.class;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.popOfferDialog) {
            super.onBackPressed();
        }
        backPage();
    }

    public final void setIshowChatName(boolean z) {
        this.ishowChatName = z;
    }

    public final void setOffer(@Nullable BuyPointResponse.BuyPoint buyPoint) {
        this.offer = buyPoint;
    }

    public final void setPopOfferDialog(boolean z) {
        this.popOfferDialog = z;
    }

    public final void setSubscribeData(@NotNull List<BuyPointResponse.BuyPoint> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.subscribeData = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showUI(@NotNull BuyPointResponse data) {
        BuyPointResponse.BuyPoint buyPoint;
        Intrinsics.checkNotNullParameter(data, "data");
        List<BuyPointResponse.BuyPoint> cardList = data.cardList;
        Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
        long j = 0;
        for (BuyPointResponse.BuyPoint buyPoint2 : cardList) {
            if (buyPoint2.isSpecialOffer) {
                this.offer = buyPoint2;
                j = buyPoint2.overTime;
            }
        }
        if (j <= 0 && (buyPoint = this.offer) != null) {
            data.cardList.remove(buyPoint);
        }
        List<BuyPointResponse.BuyPoint> cardList2 = data.cardList;
        Intrinsics.checkNotNullExpressionValue(cardList2, "cardList");
        for (BuyPointResponse.BuyPoint buyPoint3 : cardList2) {
            if (buyPoint3.isFirst == 1 || buyPoint3.isSpecialOffer) {
                buyPoint3.type = 1;
            } else {
                buyPoint3.type = 0;
            }
        }
        this.subscribeData.clear();
        List<BuyPointResponse.BuyPoint> list = this.subscribeData;
        List<BuyPointResponse.BuyPoint> cardList3 = data.cardList;
        Intrinsics.checkNotNullExpressionValue(cardList3, "cardList");
        list.addAll(cardList3);
        RecyclerView recyclerView = ((ActivityVipSubLayoutBinding) getBinding()).f10581ILLIi;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, this.subscribeData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$17$lambda$16$lambda$13(SubscribeActivity subscribeActivity, Ref.ObjectRef objectRef, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        Iterator<T> it = subscribeActivity.subscribeData.iterator();
        while (it.hasNext()) {
            ((BuyPointResponse.BuyPoint) it.next()).isDefaultRecommend = false;
        }
        ((BuyPointResponse.BuyPoint) objectRef.element).isDefaultRecommend = true;
        RecyclerView recyclerView = ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10581ILLIi;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, subscribeActivity.subscribeData);
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        int i = ((BuyPointResponse.BuyPoint) objectRef.element).cardClassId;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        companion.setCardClassId(sb.toString());
        p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
        Context context = bindingViewHolder.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Ilil2.Lil((Activity) context, ((BuyPointResponse.BuyPoint) objectRef.element).paymentPlatformProductCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$17$lambda$16$lambda$15(SubscribeActivity subscribeActivity, Ref.ObjectRef objectRef, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        Iterator<T> it = subscribeActivity.subscribeData.iterator();
        while (it.hasNext()) {
            ((BuyPointResponse.BuyPoint) it.next()).isDefaultRecommend = false;
        }
        ((BuyPointResponse.BuyPoint) objectRef.element).isDefaultRecommend = true;
        RecyclerView recyclerView = ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10581ILLIi;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, subscribeActivity.subscribeData);
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        int i = ((BuyPointResponse.BuyPoint) objectRef.element).cardClassId;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        companion.setCardClassId(sb.toString());
        p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
        Context context = bindingViewHolder.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Ilil2.Lil((Activity) context, ((BuyPointResponse.BuyPoint) objectRef.element).paymentPlatformProductCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$5(SubscribeActivity subscribeActivity, Ref.ObjectRef objectRef, View view) {
        ((SubscribeVM) subscribeActivity.getMViewModel()).chatAccess(((ShowChatConfigDataChatConfigList) objectRef.element).getChatType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$33$lambda$26(SubscribeActivity subscribeActivity, GetShowChatConfigResp getShowChatConfigResp) {
        if (!getShowChatConfigResp.getChatTypeList().isEmpty()) {
            subscribeActivity.setHeepText(true);
            ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10593li11.setVisibility(0);
            RecyclerView recyclerChat = ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10579I1L11L;
            Intrinsics.checkNotNullExpressionValue(recyclerChat, "recyclerChat");
            RecyclerUtilsKt.setModels(recyclerChat, getShowChatConfigResp.getChatTypeList());
        } else {
            subscribeActivity.setHeepText(false);
            ((ActivityVipSubLayoutBinding) subscribeActivity.getBinding()).f10593li11.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setHeepText(boolean isShowChat) {
        String string = getString(R$string.key92, getString(R$string.key93));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (isShowChat) {
            string = string + getString(R$string.key33_finovel);
        }
        LLL.m8531iILLL1(this, ((ActivityVipSubLayoutBinding) getBinding()).f28396I1, string, getString(R$string.key93), 2131100004, new View.OnClickListener() { // from class: com.novelah.page.subscribe.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscribeActivity.setHeepText$lambda$20(this.f9793ill, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @NotNull
    public PageRefreshLayout getPageRefreshLayout() {
        PageRefreshLayout prlRoot = ((ActivityVipSubLayoutBinding) getBinding()).f10587iI1iI;
        Intrinsics.checkNotNullExpressionValue(prlRoot, "prlRoot");
        return prlRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @Nullable
    public RecyclerView getRecycleView() {
        return ((ActivityVipSubLayoutBinding) getBinding()).f10581ILLIi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        ((SubscribeVM) getMViewModel()).queryCardClassInfo();
        ((SubscribeVM) getMViewModel()).getShowChatConfig();
        ((SubscribeVM) getMViewModel()).getUserInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityVipSubLayoutBinding) getBinding()).f10587iI1iI.setLoadingLayout(R$layout.loading_view_night);
        ((ActivityVipSubLayoutBinding) getBinding()).f10587iI1iI.setEmptyLayout(R$layout.empty_view_night);
        ((ActivityVipSubLayoutBinding) getBinding()).f10587iI1iI.setErrorLayout(R$layout.error_view_night);
        ((ActivityVipSubLayoutBinding) getBinding()).f10587iI1iI.onRefresh(new Function1() { // from class: com.novelah.page.subscribe.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubscribeActivity.initView$lambda$0(this.f9798ill, (PageRefreshLayout) obj);
            }
        });
        View bottomLine = ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12660;
        Intrinsics.checkNotNullExpressionValue(bottomLine, "bottomLine");
        bottomLine.setVisibility(8);
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12654L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.IL丨丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9799ill.backPage();
            }
        });
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12654L11.setImageResource(R$drawable.back);
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12654L11.setImageTintList(ContextCompat.getColorStateList(this, 2131100058));
        ImageView titleIvLeftImage = ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12654L11;
        Intrinsics.checkNotNullExpressionValue(titleIvLeftImage, "titleIvLeftImage");
        titleIvLeftImage.setVisibility(0);
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12653ILLIi.setVisibility(0);
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12653ILLIi.setText(getString(R$string.key95));
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12653ILLIi.setTextColor(ContextCompat.getColor(this, 2131100058));
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12656iI1iI.setVisibility(0);
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12656iI1iI.setText(R$string.record);
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12656iI1iI.setTextColor(ContextCompat.getColor(this, 2131100244));
        ((ActivityVipSubLayoutBinding) getBinding()).f10584LIl.f12656iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.ll丨L1ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscribeActivity.initView$lambda$2(this.f9810ill, view);
            }
        });
        setHeepText(false);
        String string = getString(R$string.key94, getString(R$string.terms), getString(R$string.privacy_policy));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.terms);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$string.privacy_policy);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LLL.m8532lLi1LL(this, ((ActivityVipSubLayoutBinding) getBinding()).f10594i11i, string, string2, string3, 2131100004, new View.OnClickListener() { // from class: com.novelah.page.subscribe.lI丨lii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscribeActivity.initView$lambda$3(this.f9808ill, view);
            }
        }, new View.OnClickListener() { // from class: com.novelah.page.subscribe.iIi1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscribeActivity.initView$lambda$4(this.f9805ill, view);
            }
        });
        RecyclerView recyclerChat = ((ActivityVipSubLayoutBinding) getBinding()).f10579I1L11L;
        Intrinsics.checkNotNullExpressionValue(recyclerChat, "recyclerChat");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerChat, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.subscribe.iIlLiL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SubscribeActivity.initView$lambda$7(this.f9806ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityVipSubLayoutBinding) getBinding()).f10583L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.I11li1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscribeActivity.initView$lambda$8(this.f9792ill, view);
            }
        });
        ((ActivityVipSubLayoutBinding) getBinding()).f10585LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.丨lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubscribeActivity.initView$lambda$9(this.f9815ill, view);
            }
        });
        ((ActivityVipSubLayoutBinding) getBinding()).f10593li11.getLayoutParams().width = (int) getResources().getDimension(2131165760);
        RecyclerView recyclerView = ((ActivityVipSubLayoutBinding) getBinding()).f10581ILLIi;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.grid$default(recyclerView, 2, 1, false, false, 12, null), new Function2() { // from class: com.novelah.page.subscribe.I11L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SubscribeActivity.initView$lambda$17(this.f9791ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView.LayoutManager layoutManager = ((ActivityVipSubLayoutBinding) getBinding()).f10581ILLIi.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.novelah.page.subscribe.SubscribeActivity.initView.10
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                return (SubscribeActivity.this.getSubscribeData().get(position).isFirst == 1 || SubscribeActivity.this.getSubscribeData().get(position).isSpecialOffer) ? 2 : 1;
            }
        });
        RecyclerView recyclerView2 = ((ActivityVipSubLayoutBinding) getBinding()).f10581ILLIi;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView2, this.subscribeData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        SubscribeVM subscribeVM = (SubscribeVM) getMViewModel();
        subscribeVM.getVmBuyPointResponse().observe(this, new SubscribeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.subscribe.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubscribeActivity.observe$lambda$33$lambda$25(this.f9800ill, (BuyPointResponse) obj);
            }
        }));
        subscribeVM.getVmGetShowChatConfigResp().observe(this, new SubscribeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.subscribe.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubscribeActivity.observe$lambda$33$lambda$26(this.f9811ill, (GetShowChatConfigResp) obj);
            }
        }));
        subscribeVM.getVmChatAccess().observe(this, new SubscribeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.subscribe.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubscribeActivity.observe$lambda$33$lambda$27(this.f9807ill, (ChatAccessResp) obj);
            }
        }));
        subscribeVM.getVmUserInfo().observe(this, new SubscribeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.subscribe.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SubscribeActivity.observe$lambda$33$lambda$32(this.f9801ill, (UserInfo) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.COUNT_DOWN_FINISH, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.subscribe.SubscribeActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BuyPointResponse.BuyPoint offer;
                boolean z = false;
                for (BuyPointResponse.BuyPoint buyPoint : this.this$0.getSubscribeData()) {
                    if (buyPoint.isFirst == 1 || buyPoint.isSpecialOffer) {
                        z = true;
                    }
                }
                if (!z || (offer = this.this$0.getOffer()) == null) {
                    return;
                }
                this.this$0.getSubscribeData().remove(offer);
                Iterator<T> it = this.this$0.getSubscribeData().iterator();
                while (it.hasNext()) {
                    ((BuyPointResponse.BuyPoint) it.next()).isDefaultRecommend = false;
                }
                if (this.this$0.getSubscribeData().size() > 0) {
                    this.this$0.getSubscribeData().get(0).isDefaultRecommend = true;
                }
                RecyclerView recyclerView = ((ActivityVipSubLayoutBinding) this.this$0.getBinding()).f10581ILLIi;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                RecyclerUtilsKt.setModels(recyclerView, this.this$0.getSubscribeData());
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GET_COUP, SubscribeCouponsResp.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.subscribe.SubscribeActivity$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BuyPointResponse.BuyPoint offer;
                SubscribeCouponsResp subscribeCouponsResp = (SubscribeCouponsResp) t;
                Iterator<T> it = this.this$0.getSubscribeData().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (((BuyPointResponse.BuyPoint) it.next()).isSpecialOffer) {
                        z = true;
                    }
                }
                if (z || (offer = this.this$0.getOffer()) == null) {
                    return;
                }
                if (subscribeCouponsResp != null) {
                    offer.overTime = subscribeCouponsResp.getOverTime();
                }
                this.this$0.getSubscribeData().add(0, offer);
                for (BuyPointResponse.BuyPoint buyPoint : this.this$0.getSubscribeData()) {
                    buyPoint.isDefaultRecommend = false;
                    if (buyPoint.isFirst == 1 || buyPoint.isSpecialOffer) {
                        buyPoint.type = 1;
                    } else {
                        buyPoint.type = 0;
                    }
                }
                offer.isDefaultRecommend = true;
                RecyclerView recyclerView = ((ActivityVipSubLayoutBinding) this.this$0.getBinding()).f10581ILLIi;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                RecyclerUtilsKt.setModels(recyclerView, this.this$0.getSubscribeData());
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.subscribe.L丨1丨1丨I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubscribeActivity.observe$lambda$43(this.f28161IL1Iii, (PayEvent) obj);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p254lL.ILil.Ilil().m16440Ll1(getApplicationContext(), App.INSTANCE.getHandler());
    }
}
