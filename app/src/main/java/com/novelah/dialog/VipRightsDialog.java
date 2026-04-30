package com.novelah.dialog;

import I11li1.C1153il;
import LlIILI.IL1Iii;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.billingclient.api.ProductDetails;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.dialog.VipListDialog;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.entity.QueryCardClassInfoReq;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogVipRightsLayoutBinding;
import com.novelah.util.AdJustUtil;
import com.novelah.util.BookCountUtil;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.novelah.widget.dialog.l1Lll;
import com.thinkup.core.common.n.mo;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007J\b\u0010\u0014\u001a\u00020\u0005H\u0014J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0014J\b\u0010\u001a\u001a\u00020\tH\u0014J\b\u0010\u001b\u001a\u00020\tH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/novelah/dialog/VipRightsDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "showRewardDialog", "", "unlockStr", "", "unlockType", "", "<init>", "(Landroid/content/Context;ZLjava/lang/String;I)V", "binding", "Lcom/novelah/storyon/databinding/DialogVipRightsLayoutBinding;", "onCreate", "", "dealPrice", "price", "", "symbol", "onBackPressed", "closeDialog", "processAmount", "originalAmount", "onDestroy", "onDetachedFromWindow", "getMaxHeight", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipRightsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipRightsDialog.kt\ncom/novelah/dialog/VipRightsDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,317:1\n257#2,2:318\n*S KotlinDebug\n*F\n+ 1 VipRightsDialog.kt\ncom/novelah/dialog/VipRightsDialog\n*L\n63#1:318,2\n*E\n"})
public final class VipRightsDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogVipRightsLayoutBinding binding;
    private boolean showRewardDialog;

    @NotNull
    private String unlockStr;
    private int unlockType;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/novelah/dialog/VipRightsDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "showRewardDialog", "", "unlockStr", "", "unlockType", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void open$default(Companion companion, Context context, boolean z, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            companion.open(context, z, str, i);
        }

        public final void open(@NotNull Context context, boolean showRewardDialog, @NotNull String unlockStr, int unlockType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(unlockStr, "unlockStr");
            new IL1Iii.C0067IL1Iii(context).m2546il(true).ILil(new VipRightsDialog(context, showRewardDialog, unlockStr, unlockType)).show();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_vip_rights_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBindingBind = DialogVipRightsLayoutBinding.bind(getPopupContentView());
        this.binding = dialogVipRightsLayoutBindingBind;
        if (dialogVipRightsLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBinding = this.binding;
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBinding2 = null;
        if (dialogVipRightsLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipRightsLayoutBinding = null;
        }
        dialogVipRightsLayoutBinding.f11268.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.L丨lLLL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8501ill.closeDialog();
            }
        });
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBinding3 = this.binding;
        if (dialogVipRightsLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipRightsLayoutBinding3 = null;
        }
        dialogVipRightsLayoutBinding3.f28499iIilII1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.lI丨II
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8510ill.closeDialog();
            }
        });
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBinding4 = this.binding;
        if (dialogVipRightsLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipRightsLayoutBinding4 = null;
        }
        TextView textView = dialogVipRightsLayoutBinding4.f28498i1;
        Context context = getContext();
        BookCountUtil bookCountUtil = BookCountUtil.INSTANCE;
        textView.setText(context.getString(R$string.key47, bookCountUtil.getBookCountStr()));
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBinding5 = this.binding;
        if (dialogVipRightsLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipRightsLayoutBinding5 = null;
        }
        dialogVipRightsLayoutBinding5.f11264ili11.setText(getContext().getString(R$string.key51, bookCountUtil.getPlayletCountStr()));
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBinding6 = this.binding;
        if (dialogVipRightsLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVipRightsLayoutBinding6 = null;
        }
        RelativeLayout rlShort = dialogVipRightsLayoutBinding6.f11263iI1iI;
        Intrinsics.checkNotNullExpressionValue(rlShort, "rlShort");
        rlShort.setVisibility(0);
        DialogVipRightsLayoutBinding dialogVipRightsLayoutBinding7 = this.binding;
        if (dialogVipRightsLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogVipRightsLayoutBinding2 = dialogVipRightsLayoutBinding7;
        }
        dialogVipRightsLayoutBinding2.f11267li11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.LL1IL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipRightsDialog.onCreate$lambda$3$lambda$2(this.f8497ill, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipRightsDialog(@NotNull Context context, boolean z, @NotNull String unlockStr, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unlockStr, "unlockStr");
        this.showRewardDialog = z;
        this.unlockStr = unlockStr;
        this.unlockType = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeDialog() {
        if (this.showRewardDialog) {
            dismiss();
        } else {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3$lambda$2(final VipRightsDialog vipRightsDialog, View view) {
        LoginUtil loginUtil = LoginUtil.INSTANCE;
        Context context = vipRightsDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (loginUtil.isLogin(context)) {
            l1Lll.I1I(vipRightsDialog.getContext(), 2131952574);
            JavaToKotlinNet.INSTANCE.queryCardClassInfo(new QueryCardClassInfoReq("1"), new J2KCallBackWithT<BuyPointResponse>() { // from class: com.novelah.dialog.VipRightsDialog$onCreate$1$3$1
                @Override // com.novelah.net.J2KCallBackWithT
                public void backT(final BuyPointResponse any) {
                    if (any == null) {
                        l1Lll.IL1Iii();
                        return;
                    }
                    if (any.cardList.isEmpty()) {
                        l1Lll.IL1Iii();
                        return;
                    }
                    ReadActivity.INSTANCE.setServer(any);
                    ArrayList arrayList = new ArrayList();
                    for (BuyPointResponse.BuyPoint buyPoint : any.cardList) {
                        if (!TextUtils.isEmpty(buyPoint.paymentPlatformProductCode)) {
                            arrayList.add(buyPoint.paymentPlatformProductCode);
                        }
                    }
                    p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
                    final VipRightsDialog vipRightsDialog2 = this.this$0;
                    Ilil2.ILL(arrayList, new C1153il.iIi1() { // from class: com.novelah.dialog.VipRightsDialog$onCreate$1$3$1$backT$1
                        @Override // I11li1.C1153il.iIi1
                        public void onSkuDetailsError(String s) {
                            Intrinsics.checkNotNullParameter(s, "s");
                        }

                        @Override // I11li1.C1153il.iIi1
                        public void onSkuDetailsResponse(List<ProductDetails> list) {
                            int i;
                            Iterator it;
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails;
                            String str;
                            int i2 = 1;
                            List<BuyPointResponse.BuyPoint> cardList = any.cardList;
                            Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
                            BuyPointResponse buyPointResponse = any;
                            Iterator it2 = cardList.iterator();
                            while (it2.hasNext()) {
                                BuyPointResponse.BuyPoint buyPoint2 = (BuyPointResponse.BuyPoint) it2.next();
                                if (list != null) {
                                    for (ProductDetails productDetails : list) {
                                        if (!Intrinsics.areEqual(buyPoint2.paymentPlatformProductCode, productDetails.getProductId()) || (subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails()) == null) {
                                            i = i2;
                                            it = it2;
                                        } else {
                                            Iterator<T> it3 = subscriptionOfferDetails.iterator();
                                            boolean z = false;
                                            while (true) {
                                                str = "%.0f";
                                                if (!it3.hasNext()) {
                                                    break;
                                                }
                                                ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) it3.next();
                                                if (!TextUtils.isEmpty(subscriptionOfferDetails2.getOfferId())) {
                                                    buyPoint2.basePlanId = subscriptionOfferDetails2.getBasePlanId();
                                                    buyPoint2.offerId = subscriptionOfferDetails2.getOfferId();
                                                    buyPoint2.isFirst = i2;
                                                    buyPoint2.googlePlayPrice = subscriptionOfferDetails.get(0).getPricingPhases().getPricingPhaseList().get(0).getFormattedPrice();
                                                    if (subscriptionOfferDetails.get(0).getPricingPhases().getPricingPhaseList().size() > i2) {
                                                        buyPoint2.googlePlayOriginalPrice = subscriptionOfferDetails.get(0).getPricingPhases().getPricingPhaseList().get(i2).getFormattedPrice();
                                                    }
                                                    String googlePlayPrice = buyPoint2.googlePlayPrice;
                                                    buyPoint2.formattedPrice = googlePlayPrice;
                                                    Intrinsics.checkNotNullExpressionValue(googlePlayPrice, "googlePlayPrice");
                                                    String strReplace = new Regex("[\\d.,]").replace(googlePlayPrice, "");
                                                    double dDoubleValue = new BigDecimal((subscriptionOfferDetails.get(0).getPricingPhases().getPricingPhaseList().get(0).getPriceAmountMicros() / 1000000.0d) / ((double) buyPoint2.days)).setScale(2, RoundingMode.HALF_UP).doubleValue();
                                                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                                    if (dDoubleValue % ((double) 1) != 0.0d && buyPointResponse.isKeepDecimal != 0) {
                                                        str = "%.2f";
                                                    }
                                                    String str2 = String.format(str, Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                                                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                                    buyPoint2.oneMonthPrice = strReplace + str2;
                                                    z = true;
                                                }
                                                i2 = 1;
                                            }
                                            if (z) {
                                                it = it2;
                                                i = 1;
                                            } else {
                                                String googlePlayPrice2 = subscriptionOfferDetails.get(0).getPricingPhases().getPricingPhaseList().get(0).getFormattedPrice();
                                                buyPoint2.googlePlayPrice = googlePlayPrice2;
                                                Intrinsics.checkNotNullExpressionValue(googlePlayPrice2, "googlePlayPrice");
                                                String strReplace2 = new Regex("[\\d.,]").replace(googlePlayPrice2, "");
                                                BigDecimal bigDecimal = new BigDecimal(subscriptionOfferDetails.get(0).getPricingPhases().getPricingPhaseList().get(0).getPriceAmountMicros() / 1000000.0d);
                                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                                double dDoubleValue2 = bigDecimal.setScale(2, roundingMode).doubleValue();
                                                double d = buyPoint2.discount;
                                                if (d == 0.0d) {
                                                    it = it2;
                                                } else {
                                                    double dDoubleValue3 = new BigDecimal(dDoubleValue2 / d).setScale(2, roundingMode).doubleValue();
                                                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                                    it = it2;
                                                    String str3 = String.format((dDoubleValue3 % ((double) 1) == 0.0d || buyPointResponse.isKeepDecimal == 0) ? "%.0f" : "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                                                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                                    buyPoint2.googlePlayOriginalPrice = strReplace2 + str3;
                                                }
                                                double dDoubleValue4 = new BigDecimal(dDoubleValue2 / ((double) buyPoint2.days)).setScale(2, roundingMode).doubleValue();
                                                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                                                i = 1;
                                                if (dDoubleValue4 % ((double) 1) != 0.0d && buyPointResponse.isKeepDecimal != 0) {
                                                    str = "%.2f";
                                                }
                                                String str4 = String.format(str, Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1));
                                                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                                buyPoint2.oneMonthPrice = strReplace2 + str4;
                                                i2 = i;
                                                it2 = it;
                                            }
                                        }
                                        i2 = i;
                                        it2 = it;
                                    }
                                }
                                i2 = i2;
                                it2 = it2;
                            }
                            l1Lll.IL1Iii();
                            VipListDialog.Companion companion = VipListDialog.Companion;
                            Context context2 = vipRightsDialog2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            companion.open(context2, any);
                            vipRightsDialog2.dismiss();
                        }
                    });
                }
            });
            AdJustUtil.INSTANCE.postEvent(AdJustUtil.CHAPTER_UNLOCK_VIP, null);
        }
    }

    @NotNull
    public final String dealPrice(long price, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        double dDoubleValue = new BigDecimal(price / 1000000.0d).setScale(2, RoundingMode.HALF_UP).doubleValue();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(dDoubleValue % ((double) 1) == 0.0d ? "%.0f" : "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return symbol + str;
    }

    @NotNull
    public final String processAmount(@NotNull String originalAmount) {
        Intrinsics.checkNotNullParameter(originalAmount, "originalAmount");
        String strReplace$default = StringsKt.contains$default((CharSequence) originalAmount, (CharSequence) "Rp", false, 2, (Object) null) ? StringsKt.replace$default(StringsKt.replace$default(originalAmount, mo.ono, "", false, 4, (Object) null), ",", mo.ono, false, 4, (Object) null) : StringsKt.contains$default((CharSequence) originalAmount, (CharSequence) "MYR", false, 2, (Object) null) ? StringsKt.replace$default(originalAmount, ",", mo.ono, false, 4, (Object) null) : (StringsKt.contains$default((CharSequence) originalAmount, (CharSequence) "IDR", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) originalAmount, (CharSequence) "idr", false, 2, (Object) null)) ? StringsKt.replace$default(originalAmount, ",", "", false, 4, (Object) null) : StringsKt.replace$default(originalAmount, ",", "", false, 4, (Object) null);
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(\\d+\\.\\d+)|(\\d+)"), strReplace$default, 0, 2, null);
        return StringsKt.replace$default(strReplace$default, matchResultFind$default != null ? matchResultFind$default.getValue() : strReplace$default, "", false, 4, (Object) null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 0.99f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public boolean onBackPressed() {
        closeDialog();
        return super.onBackPressed();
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
