package com.novelah.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.busEvent.PayEvent;
import com.novelah.dialog.VipOfferDialog;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.SubscribeCouponsResp;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogVipListLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LL1IL;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.ruite.ad.utils.ScreenUtils;
import com.thinkup.core.common.oo.o;
import java.lang.reflect.Modifier;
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
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0006\u0010\u0014\u001a\u00020\u0013J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/novelah/dialog/VipListDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "data", "Lcom/novelah/net/response/BuyPointResponse;", "<init>", "(Landroid/content/Context;Lcom/novelah/net/response/BuyPointResponse;)V", "getData", "()Lcom/novelah/net/response/BuyPointResponse;", "binding", "Lcom/novelah/storyon/databinding/DialogVipListLayoutBinding;", "popOfferDialog", "", "getPopOfferDialog", "()Z", "setPopOfferDialog", "(Z)V", "onCreate", "", "setMaxHeight", "onDestroy", "onDetachedFromWindow", "getMaxHeight", "", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipListDialog.kt\ncom/novelah/dialog/VipListDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,484:1\n1863#2,2:485\n1863#2,2:487\n1863#2,2:497\n1863#2,2:499\n1863#2,2:501\n1863#2,2:503\n19#3,4:489\n19#3,4:493\n257#4,2:505\n257#4,2:507\n299#4,2:509\n278#4,2:511\n257#4,2:513\n257#4,2:515\n257#4,2:517\n257#4,2:519\n278#4,2:521\n257#5,6:523\n*S KotlinDebug\n*F\n+ 1 VipListDialog.kt\ncom/novelah/dialog/VipListDialog\n*L\n72#1:485,2\n86#1:487,2\n433#1:497,2\n191#1:499,2\n287#1:501,2\n416#1:503,2\n115#1:489,4\n138#1:493,4\n239#1:505,2\n240#1:507,2\n259#1:509,2\n272#1:511,2\n340#1:513,2\n345#1:515,2\n361#1:517,2\n362#1:519,2\n397#1:521,2\n208#1:523,6\n*E\n"})
public final class VipListDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogVipListLayoutBinding binding;

    @NotNull
    private final BuyPointResponse data;
    private boolean popOfferDialog;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/dialog/VipListDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "buyPointResponse", "Lcom/novelah/net/response/BuyPointResponse;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Context context, @NotNull BuyPointResponse buyPointResponse) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(buyPointResponse, "buyPointResponse");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = new IL1Iii.C0067IL1Iii(context).m2546il(true);
            Boolean bool = Boolean.FALSE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).ILil(new VipListDialog(context, buyPointResponse)).show();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_vip_list_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipListDialog(@NotNull Context context, @NotNull BuyPointResponse data) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(VipListDialog vipListDialog, PayEvent payEvent) {
        Intrinsics.checkNotNullParameter(payEvent, "payEvent");
        if (payEvent.getState() == 1) {
            vipListDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$29$lambda$16(VipListDialog vipListDialog, Ref.ObjectRef objectRef, DialogVipListLayoutBinding dialogVipListLayoutBinding, View view) {
        if (vipListDialog.popOfferDialog) {
            vipListDialog.dismiss();
            return;
        }
        BuyPointResponse.BuyPoint buyPoint = (BuyPointResponse.BuyPoint) objectRef.element;
        if (buyPoint == null) {
            vipListDialog.dismiss();
            return;
        }
        if (buyPoint.isFirst != 1) {
            vipListDialog.dismiss();
            return;
        }
        VipOfferDialog.Companion companion = VipOfferDialog.INSTANCE;
        companion.setComeFrom("novel_reading_purchase_coupons");
        Context context = vipListDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.open(context, buyPoint);
        vipListDialog.popOfferDialog = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$29$lambda$19(VipListDialog vipListDialog, View view) {
        VipOfferDialog.INSTANCE.setComeFrom("novel_reading_purchase_coupons_more");
        SubscribeActivity.Companion companion = SubscribeActivity.INSTANCE;
        Context context = vipListDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.open(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$29$lambda$27(final VipListDialog vipListDialog, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        Function2 function2 = new Function2() { // from class: com.novelah.dialog.lIi丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(VipListDialog.onCreate$lambda$29$lambda$27$lambda$20((BuyPointResponse.BuyPoint) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(BuyPointResponse.BuyPoint.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(BuyPointResponse.BuyPoint.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(BuyPointResponse.BuyPoint.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onCreate(new Function2() { // from class: com.novelah.dialog.Lil
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VipListDialog.onCreate$lambda$29$lambda$27$lambda$21((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onBind(new Function1() { // from class: com.novelah.dialog.LlLI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VipListDialog.onCreate$lambda$29$lambda$27$lambda$26(this.f8498ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int onCreate$lambda$29$lambda$27$lambda$20(BuyPointResponse.BuyPoint addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return addType.type == 1 ? R$layout.item_vip_layout : R$layout.item_vip_two_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$29$lambda$27$lambda$21(BindingAdapter.BindingViewHolder onCreate, int i) {
        Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r15v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v10, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, android.view.View] */
    public static final Unit onCreate$lambda$29$lambda$27$lambda$26(final VipListDialog vipListDialog, BindingAdapter.BindingViewHolder onBind) {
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
            TextView textView = (TextView) onBind.findView(R$id.tv_price_month);
            TextView textView2 = (TextView) onBind.findView(R$id.tv_vip_time);
            TextView textView3 = (TextView) onBind.findView(R$id.tv_vip_offer);
            TextView textView4 = (TextView) onBind.findView(R$id.tv_offer_price);
            textView4.getPaint().setFlags(16);
            TextView textView5 = (TextView) onBind.findView(R$id.tv_price);
            TextView textView6 = (TextView) onBind.findView(R$id.tv_automatically);
            final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            ?? model = onBind.getModel();
            objectRef5.element = model;
            imageView.setVisibility(((BuyPointResponse.BuyPoint) model).defaultSelected == 1 ? 0 : 8);
            relativeLayout2.setVisibility(((BuyPointResponse.BuyPoint) objectRef5.element).defaultSelected == 1 ? 0 : 8);
            textView2.setText("");
            if (Intrinsics.areEqual(o.C0953o.mn, ((BuyPointResponse.BuyPoint) objectRef5.element).timeUnit)) {
                Context context = onBind.getContext();
                int i = ((BuyPointResponse.BuyPoint) objectRef5.element).days;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                textView2.setText(context.getString(R$string.free_days, sb.toString()));
            } else if (((BuyPointResponse.BuyPoint) objectRef5.element).days == 1) {
                Context context2 = onBind.getContext();
                int i2 = ((BuyPointResponse.BuyPoint) objectRef5.element).days;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i2);
                textView2.setText(context2.getString(R$string.free_months2, sb2.toString()));
            } else {
                Context context3 = onBind.getContext();
                int i3 = ((BuyPointResponse.BuyPoint) objectRef5.element).days;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i3);
                textView2.setText(context3.getString(R$string.free_months, sb3.toString()));
            }
            textView5.setText(((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayPrice);
            textView4.setText(((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayOriginalPrice);
            textView6.setVisibility(((BuyPointResponse.BuyPoint) objectRef5.element).isFirst != 1 ? 8 : 0);
            textView6.setText(onBind.getContext().getString(R$string.key67, ((BuyPointResponse.BuyPoint) objectRef5.element).googlePlayOriginalPrice));
            T t = objectRef5.element;
            if (((BuyPointResponse.BuyPoint) t).isFirst == 1 || ((BuyPointResponse.BuyPoint) t).recommended == 1) {
                textView3.setText(((BuyPointResponse.BuyPoint) t).leftTips);
            }
            textView3.setVisibility(TextUtils.isEmpty(((BuyPointResponse.BuyPoint) objectRef5.element).leftTips) ? 4 : 0);
            if (Intrinsics.areEqual(o.C0953o.mn, ((BuyPointResponse.BuyPoint) objectRef5.element).timeUnit)) {
                String str = ((BuyPointResponse.BuyPoint) objectRef5.element).oneMonthPrice;
                String string = onBind.getContext().getString(R$string.day_end);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                textView.setText(str + "/" + StringsKt.replace$default(string, " ", "", false, 4, (Object) null));
            } else {
                textView.setText(((BuyPointResponse.BuyPoint) objectRef5.element).oneMonthPrice + "/" + onBind.getContext().getString(R$string.key68));
            }
            if (((BuyPointResponse.BuyPoint) objectRef5.element).discount == 0.0d) {
                textView4.setVisibility(8);
            } else {
                textView4.setVisibility(0);
            }
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.I11L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VipListDialog.onCreate$lambda$29$lambda$27$lambda$26$lambda$23(this.f8486ill, objectRef5, view);
                }
            });
            if (((BuyPointResponse.BuyPoint) objectRef5.element).overTime > 0) {
                new com.novelah.util.LL1IL(((BuyPointResponse.BuyPoint) objectRef5.element).overTime, 1000L, new LL1IL.IL1Iii() { // from class: com.novelah.dialog.VipListDialog$onCreate$7$4$3$2
                    @Override // com.novelah.util.LL1IL.IL1Iii
                    public void everySecond(long millisUntilFinished) {
                        StringBuilder sb4;
                        StringBuilder sb5;
                        StringBuilder sb6;
                        if (this.this$0.isDismiss()) {
                            return;
                        }
                        long j = 3600000;
                        long j2 = millisUntilFinished / j;
                        long j3 = millisUntilFinished % j;
                        if (j2 < 10) {
                            sb4 = new StringBuilder();
                            sb4.append("0");
                        } else {
                            sb4 = new StringBuilder();
                        }
                        sb4.append(j2);
                        String string2 = sb4.toString();
                        long j4 = 60000;
                        long j5 = j3 / j4;
                        long j6 = j3 % j4;
                        if (j5 < 10) {
                            sb5 = new StringBuilder();
                            sb5.append("0");
                        } else {
                            sb5 = new StringBuilder();
                        }
                        sb5.append(j5);
                        String string3 = sb5.toString();
                        long j7 = j6 / ((long) 1000);
                        if (j7 < 10) {
                            sb6 = new StringBuilder();
                            sb6.append("0");
                        } else {
                            sb6 = new StringBuilder();
                        }
                        sb6.append(j7);
                        String string4 = sb6.toString();
                        objectRef4.element.setText(string2);
                        objectRef3.element.setText(string3);
                        objectRef2.element.setText(string4);
                        objectRef5.element.overTime = millisUntilFinished;
                    }

                    @Override // com.novelah.util.LL1IL.IL1Iii
                    public void finish() {
                        if (this.this$0.isDismiss()) {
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
            TextView textView7 = (TextView) onBind.findView(R$id.tv_price_month);
            TextView textView8 = (TextView) onBind.findView(R$id.tv_vip_time);
            TextView textView9 = (TextView) onBind.findView(R$id.tv_vip_offer);
            TextView textView10 = (TextView) onBind.findView(R$id.tv_offer_price);
            textView10.getPaint().setFlags(16);
            TextView textView11 = (TextView) onBind.findView(R$id.tv_price);
            final Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
            ?? model2 = onBind.getModel();
            objectRef6.element = model2;
            imageView2.setVisibility(((BuyPointResponse.BuyPoint) model2).defaultSelected == 1 ? 0 : 8);
            relativeLayout3.setVisibility(((BuyPointResponse.BuyPoint) objectRef6.element).defaultSelected == 1 ? 0 : 8);
            textView8.setText("");
            if (Intrinsics.areEqual(o.C0953o.mn, ((BuyPointResponse.BuyPoint) objectRef6.element).timeUnit)) {
                Context context4 = onBind.getContext();
                int i4 = ((BuyPointResponse.BuyPoint) objectRef6.element).days;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(i4);
                textView8.setText(context4.getString(R$string.free_days, sb4.toString()));
            } else if (((BuyPointResponse.BuyPoint) objectRef6.element).days == 1) {
                Context context5 = onBind.getContext();
                int i5 = ((BuyPointResponse.BuyPoint) objectRef6.element).days;
                StringBuilder sb5 = new StringBuilder();
                sb5.append(i5);
                textView8.setText(context5.getString(R$string.free_months2, sb5.toString()));
            } else {
                Context context6 = onBind.getContext();
                int i6 = ((BuyPointResponse.BuyPoint) objectRef6.element).days;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i6);
                textView8.setText(context6.getString(R$string.free_months, sb6.toString()));
            }
            textView11.setText(((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayPrice);
            textView10.setText(((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayOriginalPrice);
            T t2 = objectRef6.element;
            if (((BuyPointResponse.BuyPoint) t2).discount != 0.0d) {
                if (Intrinsics.areEqual(o.C0953o.mn, ((BuyPointResponse.BuyPoint) t2).timeUnit)) {
                    String str2 = ((BuyPointResponse.BuyPoint) objectRef6.element).oneMonthPrice;
                    String string2 = onBind.getContext().getString(R$string.day_end);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    textView7.setText(str2 + "/" + StringsKt.replace$default(string2, " ", "", false, 4, (Object) null));
                } else {
                    T t3 = objectRef6.element;
                    if (((BuyPointResponse.BuyPoint) t3).days == 1) {
                        textView7.setText(((BuyPointResponse.BuyPoint) t3).oneMonthPrice);
                    } else {
                        textView7.setText(((BuyPointResponse.BuyPoint) t3).oneMonthPrice + "/" + onBind.getContext().getString(R$string.key68));
                    }
                }
                textView10.setVisibility(0);
                textView11.setVisibility(0);
                textView9.setVisibility(TextUtils.isEmpty(((BuyPointResponse.BuyPoint) objectRef6.element).rightTips) ? 4 : 0);
                textView9.setText(((BuyPointResponse.BuyPoint) objectRef6.element).rightTips);
            } else if (((BuyPointResponse.BuyPoint) t2).days == 1) {
                textView7.setText("");
                textView10.setVisibility(4);
                textView11.setText(((BuyPointResponse.BuyPoint) objectRef6.element).googlePlayPrice);
                textView11.setVisibility(0);
                textView9.setVisibility(4);
            } else {
                textView7.setText(((BuyPointResponse.BuyPoint) t2).googlePlayPrice);
                textView10.setVisibility(4);
                textView11.setVisibility(4);
                textView9.setVisibility(4);
            }
            relativeLayout4.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.IL丨丨l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VipListDialog.onCreate$lambda$29$lambda$27$lambda$26$lambda$25(this.f8493ill, objectRef6, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$29$lambda$27$lambda$26$lambda$23(VipListDialog vipListDialog, Ref.ObjectRef objectRef, View view) {
        List<BuyPointResponse.BuyPoint> cardList = vipListDialog.data.cardList;
        Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
        Iterator<T> it = cardList.iterator();
        while (it.hasNext()) {
            ((BuyPointResponse.BuyPoint) it.next()).defaultSelected = 0;
        }
        ((BuyPointResponse.BuyPoint) objectRef.element).defaultSelected = 1;
        DialogVipListLayoutBinding dialogVipListLayoutBinding = vipListDialog.binding;
        if (dialogVipListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding = null;
        }
        RecyclerView recyclerView = dialogVipListLayoutBinding.f11242LlIl;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, vipListDialog.data.cardList);
        vipListDialog.setMaxHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$29$lambda$27$lambda$26$lambda$25(VipListDialog vipListDialog, Ref.ObjectRef objectRef, View view) {
        List<BuyPointResponse.BuyPoint> cardList = vipListDialog.data.cardList;
        Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
        Iterator<T> it = cardList.iterator();
        while (it.hasNext()) {
            ((BuyPointResponse.BuyPoint) it.next()).defaultSelected = 0;
        }
        ((BuyPointResponse.BuyPoint) objectRef.element).defaultSelected = 1;
        DialogVipListLayoutBinding dialogVipListLayoutBinding = vipListDialog.binding;
        if (dialogVipListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding = null;
        }
        RecyclerView recyclerView = dialogVipListLayoutBinding.f11242LlIl;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, vipListDialog.data.cardList);
        vipListDialog.setMaxHeight();
    }

    @NotNull
    public final BuyPointResponse getData() {
        return this.data;
    }

    public final boolean getPopOfferDialog() {
        return this.popOfferDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, com.novelah.net.response.BuyPointResponse$BuyPoint] */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.binding = DialogVipListLayoutBinding.bind(getPopupContentView());
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.dialog.lI丨lii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VipListDialog.onCreate$lambda$0(this.f27834IL1Iii, (PayEvent) obj);
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<BuyPointResponse.BuyPoint> cardList = this.data.cardList;
        Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
        Iterator<T> it = cardList.iterator();
        long j = 0;
        while (it.hasNext()) {
            ?? r8 = (BuyPointResponse.BuyPoint) it.next();
            if (r8.isFirst == 1 || r8.isDiscount == 1) {
                objectRef.element = r8;
                j = r8.overTime;
            }
        }
        if (j <= 0) {
            T t = objectRef.element;
            if (((BuyPointResponse.BuyPoint) t) != null) {
                this.data.cardList.remove(t);
            }
        } else {
            BuyPointResponse.BuyPoint buyPoint = (BuyPointResponse.BuyPoint) objectRef.element;
            if (buyPoint != null) {
                List<BuyPointResponse.BuyPoint> cardList2 = this.data.cardList;
                Intrinsics.checkNotNullExpressionValue(cardList2, "cardList");
                Iterator<T> it2 = cardList2.iterator();
                while (it2.hasNext()) {
                    ((BuyPointResponse.BuyPoint) it2.next()).defaultSelected = 0;
                }
                buyPoint.defaultSelected = 1;
            }
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.COUNT_DOWN_FINISH, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.dialog.VipListDialog$onCreate$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                BuyPointResponse.BuyPoint buyPoint2;
                List<BuyPointResponse.BuyPoint> cardList3 = this.this$0.getData().cardList;
                Intrinsics.checkNotNullExpressionValue(cardList3, "cardList");
                Iterator<T> it3 = cardList3.iterator();
                boolean z = false;
                while (it3.hasNext()) {
                    if (((BuyPointResponse.BuyPoint) it3.next()).isFirst == 1) {
                        z = true;
                    }
                }
                if (!z || (buyPoint2 = (BuyPointResponse.BuyPoint) objectRef.element) == null) {
                    return;
                }
                this.this$0.getData().cardList.remove(buyPoint2);
                List<BuyPointResponse.BuyPoint> cardList4 = this.this$0.getData().cardList;
                Intrinsics.checkNotNullExpressionValue(cardList4, "cardList");
                Iterator<T> it4 = cardList4.iterator();
                while (it4.hasNext()) {
                    ((BuyPointResponse.BuyPoint) it4.next()).defaultSelected = 0;
                }
                if (this.this$0.getData().cardList.size() > 0) {
                    this.this$0.getData().cardList.get(0).defaultSelected = 1;
                }
                DialogVipListLayoutBinding dialogVipListLayoutBinding = this.this$0.binding;
                if (dialogVipListLayoutBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogVipListLayoutBinding = null;
                }
                RecyclerView recyclerView = dialogVipListLayoutBinding.f11242LlIl;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                RecyclerUtilsKt.setModels(recyclerView, this.this$0.getData().cardList);
                this.this$0.setMaxHeight();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GET_COUP, SubscribeCouponsResp.class).mo15763IL(this, new Observer() { // from class: com.novelah.dialog.VipListDialog$onCreate$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                BuyPointResponse.BuyPoint buyPoint2;
                SubscribeCouponsResp subscribeCouponsResp = (SubscribeCouponsResp) t2;
                List<BuyPointResponse.BuyPoint> cardList3 = this.this$0.getData().cardList;
                Intrinsics.checkNotNullExpressionValue(cardList3, "cardList");
                Iterator<T> it3 = cardList3.iterator();
                boolean z = false;
                while (it3.hasNext()) {
                    if (((BuyPointResponse.BuyPoint) it3.next()).isFirst == 1) {
                        z = true;
                    }
                }
                if (z || (buyPoint2 = (BuyPointResponse.BuyPoint) objectRef.element) == null) {
                    return;
                }
                if (subscribeCouponsResp != null) {
                    buyPoint2.overTime = subscribeCouponsResp.getOverTime();
                }
                this.this$0.getData().cardList.add(0, buyPoint2);
                List<BuyPointResponse.BuyPoint> cardList4 = this.this$0.getData().cardList;
                Intrinsics.checkNotNullExpressionValue(cardList4, "cardList");
                for (BuyPointResponse.BuyPoint buyPoint3 : cardList4) {
                    buyPoint3.defaultSelected = 0;
                    if (buyPoint3.isFirst == 1 || buyPoint3.recommended == 1) {
                        buyPoint3.type = 1;
                    } else {
                        buyPoint3.type = 0;
                    }
                }
                buyPoint2.defaultSelected = 1;
                DialogVipListLayoutBinding dialogVipListLayoutBinding = this.this$0.binding;
                if (dialogVipListLayoutBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogVipListLayoutBinding = null;
                }
                RecyclerView recyclerView = dialogVipListLayoutBinding.f11242LlIl;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                RecyclerUtilsKt.setModels(recyclerView, this.this$0.getData().cardList);
                this.this$0.setMaxHeight();
            }
        });
        final DialogVipListLayoutBinding dialogVipListLayoutBinding = this.binding;
        DialogVipListLayoutBinding dialogVipListLayoutBinding2 = null;
        if (dialogVipListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding = null;
        }
        DialogVipListLayoutBinding dialogVipListLayoutBinding3 = this.binding;
        if (dialogVipListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding3 = null;
        }
        dialogVipListLayoutBinding3.f11246.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.iIi1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipListDialog.onCreate$lambda$29$lambda$16(this.f8506ill, objectRef, dialogVipListLayoutBinding, view);
            }
        });
        DialogVipListLayoutBinding dialogVipListLayoutBinding4 = this.binding;
        if (dialogVipListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding4 = null;
        }
        dialogVipListLayoutBinding4.f11238I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.iIlLiL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipListDialog.onCreate$lambda$29$lambda$18(this.f8508ill, view);
            }
        });
        DialogVipListLayoutBinding dialogVipListLayoutBinding5 = this.binding;
        if (dialogVipListLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding5 = null;
        }
        dialogVipListLayoutBinding5.f11245lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.I11li1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipListDialog.onCreate$lambda$29$lambda$19(this.f8488ill, view);
            }
        });
        DialogVipListLayoutBinding dialogVipListLayoutBinding6 = this.binding;
        if (dialogVipListLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding6 = null;
        }
        RecyclerView recyclerView = dialogVipListLayoutBinding6.f11242LlIl;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.grid$default(recyclerView, 2, 1, false, false, 12, null), new Function2() { // from class: com.novelah.dialog.丨lL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VipListDialog.onCreate$lambda$29$lambda$27(this.f8514ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        DialogVipListLayoutBinding dialogVipListLayoutBinding7 = this.binding;
        if (dialogVipListLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding7 = null;
        }
        RecyclerView.LayoutManager layoutManager = dialogVipListLayoutBinding7.f11242LlIl.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.novelah.dialog.VipListDialog$onCreate$7$5
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                return (this.this$0.getData().cardList.get(position).isFirst == 1 || this.this$0.getData().cardList.get(position).recommended == 1) ? 2 : 1;
            }
        });
        List<BuyPointResponse.BuyPoint> cardList3 = this.data.cardList;
        Intrinsics.checkNotNullExpressionValue(cardList3, "cardList");
        for (BuyPointResponse.BuyPoint buyPoint2 : cardList3) {
            if (buyPoint2.isFirst == 1 || buyPoint2.recommended == 1) {
                buyPoint2.type = 1;
            } else {
                buyPoint2.type = 0;
            }
        }
        DialogVipListLayoutBinding dialogVipListLayoutBinding8 = this.binding;
        if (dialogVipListLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogVipListLayoutBinding2 = dialogVipListLayoutBinding8;
        }
        RecyclerView recyclerView2 = dialogVipListLayoutBinding2.f11242LlIl;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView2, this.data.cardList);
        setMaxHeight();
    }

    public final void setMaxHeight() {
        DialogVipListLayoutBinding dialogVipListLayoutBinding = this.binding;
        if (dialogVipListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding = null;
        }
        dialogVipListLayoutBinding.f11242LlIl.postDelayed(new Runnable() { // from class: com.novelah.dialog.ll丨L1ii
            @Override // java.lang.Runnable
            public final void run() {
                VipListDialog.setMaxHeight$lambda$30(this.f8511ill);
            }
        }, 100L);
    }

    public final void setPopOfferDialog(boolean z) {
        this.popOfferDialog = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$29$lambda$18(VipListDialog vipListDialog, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            List<BuyPointResponse.BuyPoint> cardList = vipListDialog.data.cardList;
            Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
            for (BuyPointResponse.BuyPoint buyPoint : cardList) {
                if (buyPoint.defaultSelected == 1) {
                    HomeActivity.Companion companion = HomeActivity.INSTANCE;
                    int i = buyPoint.cardClassId;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    companion.setCardClassId(sb.toString());
                    p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
                    Context context = vipListDialog.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Ilil2.Lil((Activity) context, buyPoint.paymentPlatformProductCode);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMaxHeight$lambda$30(VipListDialog vipListDialog) {
        if (vipListDialog.isDismiss()) {
            return;
        }
        DialogVipListLayoutBinding dialogVipListLayoutBinding = vipListDialog.binding;
        DialogVipListLayoutBinding dialogVipListLayoutBinding2 = null;
        if (dialogVipListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipListLayoutBinding = null;
        }
        if (dialogVipListLayoutBinding.f11239IIiI.getTop() < ScreenUtils.dip2px(vipListDialog.getContext(), 50.0f)) {
            DialogVipListLayoutBinding dialogVipListLayoutBinding3 = vipListDialog.binding;
            if (dialogVipListLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dialogVipListLayoutBinding2 = dialogVipListLayoutBinding3;
            }
            dialogVipListLayoutBinding2.f11241L11.setmMaxHeight(vipListDialog.getContext().getResources().getDimensionPixelOffset(2131165687));
            return;
        }
        DialogVipListLayoutBinding dialogVipListLayoutBinding4 = vipListDialog.binding;
        if (dialogVipListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogVipListLayoutBinding2 = dialogVipListLayoutBinding4;
        }
        dialogVipListLayoutBinding2.f11241L11.setmMaxHeight(vipListDialog.getContext().getResources().getDimensionPixelOffset(2131165708));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 0.99f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
