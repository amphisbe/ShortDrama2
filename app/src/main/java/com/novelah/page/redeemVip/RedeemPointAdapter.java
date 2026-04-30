package com.novelah.page.redeemVip;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.billingclient.api.ProductDetails;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.pay.PayUtil;
import com.novelah.page.read.dialog.JifenDialog;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.thinkup.core.common.oo.o;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0014R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/novelah/page/redeemVip/RedeemPointAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "list", "", "userGold", "", "<init>", "(Ljava/util/List;J)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getUserGold", "()J", "setUserGold", "(J)V", "convert", "", "baseViewHolder", "buyPoint", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedeemPointAdapter extends BaseQuickAdapter<BuyPointResponse.BuyPoint, BaseViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private List<BuyPointResponse.BuyPoint> list;
    private long userGold;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/novelah/page/redeemVip/RedeemPointAdapter$Companion;", "", "<init>", "()V", "highlight", "Landroid/text/SpannableString;", AdminPermission.CONTEXT, "Landroid/content/Context;", "text", "", TypedValues.AttributesType.S_TARGET, "color", "start", "", "end", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final SpannableString highlight(@Nullable Context context, @Nullable String text, @Nullable String target, @Nullable String color, int start, int end) {
            SpannableString spannableString = new SpannableString(text);
            Matcher matcher = Pattern.compile(target).matcher(text);
            while (matcher.find()) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(color)), matcher.start() - start, matcher.end() + end, 33);
            }
            return spannableString;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(RedeemPointAdapter redeemPointAdapter, BuyPointResponse.BuyPoint buyPoint, BaseViewHolder baseViewHolder, View view) {
        if (redeemPointAdapter.userGold > buyPoint.gold) {
            if (redeemPointAdapter.getContext() instanceof Activity) {
                TextView textView = (TextView) baseViewHolder.getView(R$id.tv_title);
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(redeemPointAdapter.getContext());
                Context context = redeemPointAdapter.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                String string = textView.getText().toString();
                Context context2 = redeemPointAdapter.getContext();
                long j = buyPoint.gold;
                StringBuilder sb = new StringBuilder();
                sb.append(j);
                c0067IL1Iii.ILil(new JifenDialog((Activity) context, string, context2.getString(R$string.spend_points, sb.toString()), buyPoint, true, 2)).show();
                return;
            }
            return;
        }
        if (redeemPointAdapter.getContext() instanceof Activity) {
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_title);
            IL1Iii.C0067IL1Iii c0067IL1Iii2 = new IL1Iii.C0067IL1Iii(redeemPointAdapter.getContext());
            Context context3 = redeemPointAdapter.getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
            String string2 = textView2.getText().toString();
            Context context4 = redeemPointAdapter.getContext();
            long j2 = buyPoint.gold;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j2);
            c0067IL1Iii2.ILil(new JifenDialog((Activity) context3, string2, context4.getString(R$string.spend_points, sb2.toString()), buyPoint, false, 0)).show();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder baseViewHolder, @NotNull final BuyPointResponse.BuyPoint buyPoint) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(baseViewHolder, "baseViewHolder");
        Intrinsics.checkNotNullParameter(buyPoint, "buyPoint");
        if (Intrinsics.areEqual(o.C0953o.mn, buyPoint.timeUnit)) {
            Context context = getContext();
            int i = buyPoint.days;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            baseViewHolder.setText(R$id.tv_title, context.getString(R$string.free_days, sb.toString()));
        } else if (buyPoint.days == 1) {
            Context context2 = getContext();
            int i2 = buyPoint.days;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i2);
            baseViewHolder.setText(R$id.tv_title, context2.getString(R$string.free_months2, sb2.toString()));
        } else {
            Context context3 = getContext();
            int i3 = buyPoint.days;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i3);
            baseViewHolder.setText(R$id.tv_title, context3.getString(R$string.free_months, sb3.toString()));
        }
        if (buyPoint.allowSubscribe == 1) {
            if (buyPoint.additionalDays == 0) {
                str2 = "";
            } else {
                Context context4 = getContext();
                int i4 = buyPoint.additionalDays;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(i4);
                str2 = "(" + context4.getString(R$string.free_trial, sb4.toString()) + ")";
            }
            ProductDetails productDetailsM16439IiL = p254lL.ILil.Ilil().m16439IiL(buyPoint.paymentPlatformProductCode);
            String formattedPrice = productDetailsM16439IiL != null ? PayUtil.INSTANCE.getFormattedPrice(productDetailsM16439IiL) : "";
            String string = getContext().getString(R$string.spend);
            if (TextUtils.isEmpty(formattedPrice)) {
                formattedPrice = buyPoint.paymentPlatformAmount;
            }
            String str3 = string + " " + formattedPrice + str2 + "/" + buyPoint.goldCustom + getContext().getString(R$string.points);
            Companion companion = INSTANCE;
            Context context5 = getContext();
            Context context6 = getContext();
            int i5 = buyPoint.additionalDays;
            StringBuilder sb5 = new StringBuilder();
            sb5.append(i5);
            baseViewHolder.setText(R$id.tv_tips_1, companion.highlight(context5, str3, "(" + context6.getString(R$string.free_trial, sb5.toString()) + ")", "#FF992C", 0, 0));
            baseViewHolder.setGone(R$id.tv_subscribe, false);
        } else {
            baseViewHolder.setText(R$id.tv_tips_1, getContext().getString(R$string.spend_points, buyPoint.goldCustom));
            baseViewHolder.setGone(R$id.tv_subscribe, true);
        }
        if (buyPoint.subscriptionStatus == 1) {
            baseViewHolder.setText(R$id.tv_subscribe, R$string.subscribed);
        } else {
            baseViewHolder.setText(R$id.tv_subscribe, R$string.subscribe);
        }
        String str4 = buyPoint.originalPriceCustom;
        if (str4 == null || (str = buyPoint.goldCustom) == null || !Intrinsics.areEqual(str, str4)) {
            baseViewHolder.setVisible(R$id.tv_tips_2, true);
            baseViewHolder.setText(R$id.tv_tips_2, getContext().getString(R$string.origin_price) + buyPoint.originalPriceCustom + getContext().getString(R$string.points));
        } else {
            baseViewHolder.setVisible(R$id.tv_tips_2, false);
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_tips_2);
        textView.getPaint().setFlags(16);
        textView.getPaint().setAntiAlias(true);
        baseViewHolder.getView(R$id.tv_get).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.redeemVip.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemPointAdapter.convert$lambda$0(this.f9734ill, buyPoint, baseViewHolder, view);
            }
        });
        baseViewHolder.getView(R$id.tv_subscribe).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.redeemVip.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemPointAdapter.convert$lambda$1(this.f9737ill, buyPoint, view);
            }
        });
        baseViewHolder.setTextColor(R$id.tv_title, Color.parseColor("#fffff5e5"));
        baseViewHolder.setTextColor(R$id.tv_tips_1, Color.parseColor("#ffffd58e"));
        baseViewHolder.setTextColor(R$id.tv_tips_2, Color.parseColor("#ffb4a18d"));
        baseViewHolder.setBackgroundResource(R$id.tv_subscribe, R$drawable.bg_btn_subscriber);
        baseViewHolder.setBackgroundResource(R$id.tv_get, R$drawable.bg_btn_subscriber);
        baseViewHolder.setTextColor(R$id.tv_subscribe, Color.parseColor("#ff492412"));
        baseViewHolder.setTextColor(R$id.tv_get, Color.parseColor("#ff492412"));
        baseViewHolder.setBackgroundResource(R$id.rl_container, R$drawable.bg_subscribe);
        if (buyPoint.subscriptionStatus == 1) {
            baseViewHolder.setTextColor(R$id.tv_subscribe, Color.parseColor("#d4c9b9"));
            baseViewHolder.setBackgroundResource(R$id.tv_subscribe, R$drawable.bg_btn_subscriber2);
        }
    }

    @Nullable
    public final List<BuyPointResponse.BuyPoint> getList() {
        return this.list;
    }

    public final long getUserGold() {
        return this.userGold;
    }

    public final void setList(@Nullable List<BuyPointResponse.BuyPoint> list) {
        this.list = list;
    }

    public final void setUserGold(long j) {
        this.userGold = j;
    }

    public RedeemPointAdapter(@Nullable List<BuyPointResponse.BuyPoint> list, long j) {
        super(R$layout.item_buy_point_view, list);
        this.list = list;
        this.userGold = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(RedeemPointAdapter redeemPointAdapter, BuyPointResponse.BuyPoint buyPoint, View view) {
        if ((redeemPointAdapter.getContext() instanceof Activity) && p254lL.ILil.Ilil().ILil()) {
            HomeActivity.Companion companion = HomeActivity.INSTANCE;
            int i = buyPoint.cardClassId;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            companion.setCardClassId(sb.toString());
            p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
            Context context = redeemPointAdapter.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Ilil2.Lil((Activity) context, buyPoint.paymentPlatformProductCode);
        }
    }
}
