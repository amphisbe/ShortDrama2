package com.novelah.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.busEvent.PayEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.SubscribeCouponsReq;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.SubscribeCouponsResp;
import com.novelah.page.home.HomeActivity;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogVipOfferLayoutBinding;
import com.smartdigimkt.n8.g;
import com.thinkup.core.common.oo.o;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/novelah/dialog/VipOfferDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "Landroid/content/Context;", AdminPermission.CONTEXT, "Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "bean", "<init>", "(Landroid/content/Context;Lcom/novelah/net/response/BuyPointResponse$BuyPoint;)V", "", "onCreate", "()V", "onDestroy", "onDetachedFromWindow", "", "getMaxHeight", "()I", "getImplLayoutId", "dismiss", "Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "getBean", "()Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "setBean", "(Lcom/novelah/net/response/BuyPointResponse$BuyPoint;)V", "Lcom/novelah/storyon/databinding/DialogVipOfferLayoutBinding;", "binding", "Lcom/novelah/storyon/databinding/DialogVipOfferLayoutBinding;", "Lcom/novelah/util/LlLI1;", "countDownTimer", "Lcom/novelah/util/LlLI1;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipOfferDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String comeFrom = "";
    private BuyPointResponse.BuyPoint bean;
    private DialogVipOfferLayoutBinding binding;
    private com.novelah.util.LlLI1 countDownTimer;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/novelah/dialog/VipOfferDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "buyPoint", "Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "comeFrom", "", "getComeFrom", "()Ljava/lang/String;", "setComeFrom", "(Ljava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(Context context, BuyPointResponse.BuyPoint buyPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(buyPoint, "buyPoint");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = new IL1Iii.C0067IL1Iii(context).m2546il(true);
            Boolean bool = Boolean.FALSE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).iIlLiL(Color.parseColor("#33000000")).ILil(new VipOfferDialog(context, buyPoint)).show();
        }

        public final void setComeFrom(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            VipOfferDialog.comeFrom = str;
        }

        public final String getComeFrom() {
            return VipOfferDialog.comeFrom;
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_vip_offer_layout;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.text.DateFormat, java.text.SimpleDateFormat] */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.dialog.llliI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VipOfferDialog.onCreate$lambda$0(this.f27835IL1Iii, (PayEvent) obj);
            }
        });
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBindingBind = DialogVipOfferLayoutBinding.bind(getPopupContentView());
        this.binding = dialogVipOfferLayoutBindingBind;
        if (dialogVipOfferLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding = this.binding;
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding2 = null;
        if (dialogVipOfferLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding = null;
        }
        dialogVipOfferLayoutBinding.f11256.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.丨l丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipOfferDialog.onCreate$lambda$3$lambda$1(this.f8515ill, view);
            }
        });
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding3 = this.binding;
        if (dialogVipOfferLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding3 = null;
        }
        dialogVipOfferLayoutBinding3.f28494LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.丨丨丨1丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipOfferDialog.onCreate$lambda$3$lambda$2(this.f8516ill, view);
            }
        });
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding4 = this.binding;
        if (dialogVipOfferLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding4 = null;
        }
        dialogVipOfferLayoutBinding4.f11255li11.setText(!TextUtils.isEmpty(this.bean.leftTips) ? this.bean.leftTips : this.bean.rightTips);
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding5 = this.binding;
        if (dialogVipOfferLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding5 = null;
        }
        TextView tvVipOffer = dialogVipOfferLayoutBinding5.f11255li11;
        Intrinsics.checkNotNullExpressionValue(tvVipOffer, "tvVipOffer");
        tvVipOffer.setVisibility(!TextUtils.isEmpty(this.bean.leftTips) || !TextUtils.isEmpty(this.bean.rightTips) ? 0 : 8);
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding6 = this.binding;
        if (dialogVipOfferLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding6 = null;
        }
        TextView textView = dialogVipOfferLayoutBinding6.f28496iIilII1;
        String str = this.bean.googlePlayPrice;
        textView.setText((str == null || str.length() == 0) ? this.bean.paymentPlatformAmountStr : this.bean.googlePlayPrice);
        if (!Intrinsics.areEqual(o.C0953o.mn, this.bean.timeUnit)) {
            int i = this.bean.days;
            if (i == 1) {
                DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding7 = this.binding;
                if (dialogVipOfferLayoutBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogVipOfferLayoutBinding7 = null;
                }
                dialogVipOfferLayoutBinding7.f11247I1L11L.setText(getContext().getString(R$string.key4_fl));
            } else if (i == 3) {
                DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding8 = this.binding;
                if (dialogVipOfferLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogVipOfferLayoutBinding8 = null;
                }
                dialogVipOfferLayoutBinding8.f11247I1L11L.setText(getContext().getString(R$string.key5_fl));
            } else if (i != 12) {
                DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding9 = this.binding;
                if (dialogVipOfferLayoutBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogVipOfferLayoutBinding9 = null;
                }
                TextView textView2 = dialogVipOfferLayoutBinding9.f11247I1L11L;
                Context context = getContext();
                int i2 = this.bean.days;
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                textView2.setText(context.getString(R$string.free_months, sb.toString()));
            } else {
                DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding10 = this.binding;
                if (dialogVipOfferLayoutBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogVipOfferLayoutBinding10 = null;
                }
                dialogVipOfferLayoutBinding10.f11247I1L11L.setText(getContext().getString(R$string.key6_fl));
            }
        } else if (7 == this.bean.days) {
            DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding11 = this.binding;
            if (dialogVipOfferLayoutBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogVipOfferLayoutBinding11 = null;
            }
            dialogVipOfferLayoutBinding11.f11247I1L11L.setText(getContext().getString(R$string.key3_fl));
        } else {
            DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding12 = this.binding;
            if (dialogVipOfferLayoutBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogVipOfferLayoutBinding12 = null;
            }
            TextView textView3 = dialogVipOfferLayoutBinding12.f11247I1L11L;
            Context context2 = getContext();
            int i3 = this.bean.days;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i3);
            textView3.setText(context2.getString(R$string.free_days, sb2.toString()));
        }
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding13 = this.binding;
        if (dialogVipOfferLayoutBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding13 = null;
        }
        TextView textView4 = dialogVipOfferLayoutBinding13.f11252iI1iI;
        String str2 = this.bean.googlePlayOriginalPrice;
        textView4.setText((str2 == null || str2.length() == 0) ? this.bean.paymentPlatformAmountStr : this.bean.googlePlayOriginalPrice);
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding14 = this.binding;
        if (dialogVipOfferLayoutBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding14 = null;
        }
        dialogVipOfferLayoutBinding14.f11252iI1iI.getPaint().setFlags(16);
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding15 = this.binding;
        if (dialogVipOfferLayoutBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipOfferLayoutBinding15 = null;
        }
        dialogVipOfferLayoutBinding15.f11254lliiI1.setText((Intrinsics.areEqual(o.C0953o.mn, this.bean.timeUnit) && 7 == this.bean.days) ? getContext().getString(R$string.key7_fl, this.bean.googlePlayOriginalPrice) : getContext().getString(R$string.key67, this.bean.googlePlayOriginalPrice));
        DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding16 = this.binding;
        if (dialogVipOfferLayoutBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogVipOfferLayoutBinding2 = dialogVipOfferLayoutBinding16;
        }
        dialogVipOfferLayoutBinding2.f11254lliiI1.setVisibility(this.bean.isFirst != 1 ? 4 : 0);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (objectRef.element == 0) {
            ?? simpleDateFormat = new SimpleDateFormat(g.c, Locale.getDefault());
            objectRef.element = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }
        com.novelah.util.LlLI1 llLI1 = new com.novelah.util.LlLI1() { // from class: com.novelah.dialog.VipOfferDialog.onCreate.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(30000L, 1000L);
            }

            @Override // com.novelah.util.LlLI1
            public void onFinish() {
                if (this.countDownTimer != null) {
                    VipOfferDialog vipOfferDialog = this;
                    String paymentPlatformProductCode = vipOfferDialog.getBean().paymentPlatformProductCode;
                    Intrinsics.checkNotNullExpressionValue(paymentPlatformProductCode, "paymentPlatformProductCode");
                    JavaToKotlinNet.INSTANCE.subscribeCoupons(new SubscribeCouponsReq(paymentPlatformProductCode, VipOfferDialog.INSTANCE.getComeFrom(), vipOfferDialog.getBean().basePlanId, vipOfferDialog.getBean().offerId, vipOfferDialog.getBean().formattedPrice, vipOfferDialog.getBean().subscriptionOfferDetails), new J2KCallBackWithT<SubscribeCouponsResp>() { // from class: com.novelah.dialog.VipOfferDialog$onCreate$3$onFinish$1$1
                        @Override // com.novelah.net.J2KCallBackWithT
                        public void backT(SubscribeCouponsResp any) {
                            Bus bus = Bus.INSTANCE;
                            p2691lIii.IL1Iii.ILil(BusKeyKt.GET_COUP, SubscribeCouponsResp.class).I1I(any);
                        }
                    });
                    vipOfferDialog.dismiss();
                }
            }

            @Override // com.novelah.util.LlLI1
            public void onTick(long millisUntilFinished) {
                SimpleDateFormat simpleDateFormat2 = objectRef.element;
                if (simpleDateFormat2 != null) {
                    VipOfferDialog vipOfferDialog = this;
                    Date date = new Date(millisUntilFinished);
                    DialogVipOfferLayoutBinding dialogVipOfferLayoutBinding17 = vipOfferDialog.binding;
                    if (dialogVipOfferLayoutBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        dialogVipOfferLayoutBinding17 = null;
                    }
                    dialogVipOfferLayoutBinding17.f11249ILLIi.setText(simpleDateFormat2.format(date));
                }
            }
        };
        this.countDownTimer = llLI1;
        llLI1.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipOfferDialog(Context context, BuyPointResponse.BuyPoint bean) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.bean = bean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(VipOfferDialog vipOfferDialog, PayEvent payEvent) {
        Intrinsics.checkNotNullParameter(payEvent, "payEvent");
        if (payEvent.getState() == 1) {
            vipOfferDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3$lambda$1(VipOfferDialog vipOfferDialog, View view) {
        String paymentPlatformProductCode = vipOfferDialog.bean.paymentPlatformProductCode;
        Intrinsics.checkNotNullExpressionValue(paymentPlatformProductCode, "paymentPlatformProductCode");
        String str = comeFrom;
        BuyPointResponse.BuyPoint buyPoint = vipOfferDialog.bean;
        JavaToKotlinNet.INSTANCE.subscribeCoupons(new SubscribeCouponsReq(paymentPlatformProductCode, str, buyPoint.basePlanId, buyPoint.offerId, buyPoint.formattedPrice, buyPoint.subscriptionOfferDetails), new J2KCallBackWithT<SubscribeCouponsResp>() { // from class: com.novelah.dialog.VipOfferDialog$onCreate$2$1$1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(SubscribeCouponsResp any) {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.GET_COUP, SubscribeCouponsResp.class).I1I(any);
            }
        });
        vipOfferDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3$lambda$2(VipOfferDialog vipOfferDialog, View view) {
        String paymentPlatformProductCode = vipOfferDialog.bean.paymentPlatformProductCode;
        Intrinsics.checkNotNullExpressionValue(paymentPlatformProductCode, "paymentPlatformProductCode");
        String str = comeFrom;
        BuyPointResponse.BuyPoint buyPoint = vipOfferDialog.bean;
        JavaToKotlinNet.INSTANCE.subscribeCoupons(new SubscribeCouponsReq(paymentPlatformProductCode, str, buyPoint.basePlanId, buyPoint.offerId, buyPoint.formattedPrice, buyPoint.subscriptionOfferDetails), new J2KCallBackWithT<SubscribeCouponsResp>() { // from class: com.novelah.dialog.VipOfferDialog$onCreate$2$2$1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(SubscribeCouponsResp any) {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.GET_COUP, SubscribeCouponsResp.class).I1I(any);
            }
        });
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        int i = vipOfferDialog.bean.cardClassId;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        companion.setCardClassId(sb.toString());
        p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
        Context context = vipOfferDialog.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Ilil2.Lil((Activity) context, vipOfferDialog.bean.paymentPlatformProductCode);
    }

    public final BuyPointResponse.BuyPoint getBean() {
        return this.bean;
    }

    public final void setBean(BuyPointResponse.BuyPoint buyPoint) {
        Intrinsics.checkNotNullParameter(buyPoint, "<set-?>");
        this.bean = buyPoint;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        com.novelah.util.LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
        this.countDownTimer = null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 0.9f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
