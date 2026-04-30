package com.novelah.widget.dialog.reward;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.android.billingclient.api.ProductDetails;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.pay.PayUtil;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.dialog.JifenDialog;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.thinkup.core.common.oo.o;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class BuyPointAdapter extends BaseQuickAdapter<BuyPointResponse.BuyPoint, BaseViewHolder> {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f13646ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public long f13647;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ BuyPointResponse.BuyPoint f13649ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ BaseViewHolder f13650;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BuyPointAdapter.this.f13647 > this.f13649ill.gold) {
                if (BuyPointAdapter.this.f13646ill instanceof Activity) {
                    TextView textView = (TextView) this.f13650.getView(R$id.tv_title);
                    new IL1Iii.C0067IL1Iii(BuyPointAdapter.this.f13646ill).ILil(new JifenDialog((Activity) BuyPointAdapter.this.f13646ill, textView.getText().toString(), BuyPointAdapter.this.f13646ill.getString(R$string.spend_points, this.f13649ill.gold + ""), this.f13649ill, true, 2)).show();
                    return;
                }
                return;
            }
            if (BuyPointAdapter.this.f13646ill instanceof Activity) {
                TextView textView2 = (TextView) this.f13650.getView(R$id.tv_title);
                new IL1Iii.C0067IL1Iii(BuyPointAdapter.this.f13646ill).ILil(new JifenDialog((Activity) BuyPointAdapter.this.f13646ill, textView2.getText().toString(), BuyPointAdapter.this.f13646ill.getString(R$string.spend_points, this.f13649ill.gold + ""), this.f13649ill, false, 0)).show();
            }
        }

        public IL1Iii(BuyPointResponse.BuyPoint buyPoint, BaseViewHolder baseViewHolder) {
            this.f13649ill = buyPoint;
            this.f13650 = baseViewHolder;
        }
    }

    public class ILil implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ BuyPointResponse.BuyPoint f13651ill;

        public ILil(BuyPointResponse.BuyPoint buyPoint) {
            this.f13651ill = buyPoint;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if ((BuyPointAdapter.this.f13646ill instanceof Activity) && p254lL.ILil.Ilil().ILil()) {
                HomeActivity.INSTANCE.setCardClassId(this.f13651ill.cardClassId + "");
                p254lL.ILil.Ilil().Lil((Activity) BuyPointAdapter.this.f13646ill, this.f13651ill.paymentPlatformProductCode);
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static SpannableString m8797IL(Context context, String str, String str2, String str3, int i, int i2) {
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(str);
        while (matcher.find()) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str3)), matcher.start() - i, matcher.end() + i2, 33);
        }
        return spannableString;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder, BuyPointResponse.BuyPoint buyPoint) {
        String string;
        if (o.C0953o.mn.equals(buyPoint.timeUnit)) {
            baseViewHolder.setText(R$id.tv_title, this.f13646ill.getString(R$string.free_days, buyPoint.days + ""));
        } else if (buyPoint.days == 1) {
            baseViewHolder.setText(R$id.tv_title, this.f13646ill.getString(R$string.free_months2, buyPoint.days + ""));
        } else {
            baseViewHolder.setText(R$id.tv_title, this.f13646ill.getString(R$string.free_months, buyPoint.days + ""));
        }
        if (buyPoint.allowSubscribe == 1) {
            if (buyPoint.additionalDays == 0) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("(");
                sb.append(this.f13646ill.getString(R$string.free_trial, buyPoint.additionalDays + ""));
                sb.append(")");
                string = sb.toString();
            }
            ProductDetails productDetailsM16439IiL = p254lL.ILil.Ilil().m16439IiL(buyPoint.paymentPlatformProductCode);
            String formattedPrice = productDetailsM16439IiL != null ? PayUtil.INSTANCE.getFormattedPrice(productDetailsM16439IiL) : "";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f13646ill.getString(R$string.spend));
            sb2.append(" ");
            if (TextUtils.isEmpty(formattedPrice)) {
                formattedPrice = buyPoint.paymentPlatformAmount;
            }
            sb2.append(formattedPrice);
            sb2.append(string);
            sb2.append("/");
            sb2.append(buyPoint.goldCustom);
            sb2.append(this.f13646ill.getString(R$string.points));
            String string2 = sb2.toString();
            Context context = this.f13646ill;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("(");
            sb3.append(this.f13646ill.getString(R$string.free_trial, buyPoint.additionalDays + ""));
            sb3.append(")");
            baseViewHolder.setText(R$id.tv_tips_1, m8797IL(context, string2, sb3.toString(), "#FF992C", 0, 0));
            baseViewHolder.setGone(R$id.tv_subscribe, false);
        } else {
            baseViewHolder.setText(R$id.tv_tips_1, this.f13646ill.getString(R$string.spend_points, buyPoint.goldCustom + ""));
            baseViewHolder.setGone(R$id.tv_subscribe, true);
        }
        if (buyPoint.subscriptionStatus == 1) {
            baseViewHolder.setText(R$id.tv_subscribe, R$string.subscribed);
        } else {
            baseViewHolder.setText(R$id.tv_subscribe, R$string.subscribe);
        }
        baseViewHolder.setText(R$id.tv_tips_2, this.f13646ill.getString(R$string.origin_price) + buyPoint.originalPriceCustom + this.f13646ill.getString(R$string.points));
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_tips_2);
        textView.getPaint().setFlags(16);
        textView.getPaint().setAntiAlias(true);
        baseViewHolder.getView(R$id.tv_get).setOnClickListener(new IL1Iii(buyPoint, baseViewHolder));
        baseViewHolder.getView(R$id.tv_subscribe).setOnClickListener(new ILil(buyPoint));
        if (ReadSettingUtil.INSTANCE.isDay()) {
            baseViewHolder.setTextColor(R$id.tv_title, Color.parseColor("#fffff5e5"));
            baseViewHolder.setTextColor(R$id.tv_tips_1, Color.parseColor("#ffffd58e"));
            baseViewHolder.setTextColor(R$id.tv_tips_2, Color.parseColor("#ffb4a18d"));
            baseViewHolder.setBackgroundResource(R$id.tv_subscribe, R$drawable.bg_btn_subscriber);
            baseViewHolder.setBackgroundResource(R$id.tv_get, R$drawable.bg_btn2_subscriber);
            baseViewHolder.setTextColor(R$id.tv_subscribe, Color.parseColor("#ff492412"));
            baseViewHolder.setTextColor(R$id.tv_get, Color.parseColor("#ffffda9b"));
            baseViewHolder.setBackgroundResource(R$id.rl_container, R$drawable.bg_subscribe);
            if (buyPoint.subscriptionStatus == 1) {
                baseViewHolder.setTextColor(R$id.tv_subscribe, Color.parseColor("#d4c9b9"));
                baseViewHolder.setBackgroundResource(R$id.tv_subscribe, R$drawable.bg_btn_subscriber2);
                return;
            }
            return;
        }
        baseViewHolder.setTextColor(R$id.tv_title, Color.parseColor("#B4AB9C"));
        baseViewHolder.setTextColor(R$id.tv_tips_1, Color.parseColor("#D4AD87"));
        baseViewHolder.setTextColor(R$id.tv_tips_2, Color.parseColor("#6D655F"));
        baseViewHolder.setBackgroundResource(R$id.tv_subscribe, R$drawable.bg_btn_subscriber_night);
        baseViewHolder.setBackgroundResource(R$id.tv_get, R$drawable.bg_btn2_subscriber_night);
        baseViewHolder.setTextColor(R$id.tv_subscribe, Color.parseColor("#492412"));
        baseViewHolder.setTextColor(R$id.tv_get, Color.parseColor("#C19D79"));
        baseViewHolder.setBackgroundResource(R$id.rl_container, R$drawable.bg_subscribe_night);
        if (buyPoint.subscriptionStatus == 1) {
            baseViewHolder.setTextColor(R$id.tv_subscribe, Color.parseColor("#514a40"));
            baseViewHolder.setBackgroundResource(R$id.tv_subscribe, R$drawable.bg_btn_subscriber_night2);
        }
    }

    public BuyPointAdapter(Context context, List list, long j) {
        super(R$layout.item_buy_point_view, list);
        this.f13646ill = context;
        this.f13647 = j;
    }
}
