package com.novelah.page.read.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.Ll1;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.busEvent.PayEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.llliI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class JifenDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f9459IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f9460L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public BuyPointResponse.BuyPoint f9461LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9462ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f9463lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f9464;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JifenDialog.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {

        public class IL1Iii implements J2KCallBackWithT {
            public IL1Iii() {
            }

            @Override // com.novelah.net.J2KCallBackWithT
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public void backT(String str) {
                if (str == null) {
                    return;
                }
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Refresh_Pay).I1I(new PayEvent(1, false, "", 0.0d));
            }
        }

        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!JifenDialog.this.f9459IIiI) {
                JifenDialog.this.dismiss();
                llliI.m8552IiL(JifenDialog.this.f9462ill);
                return;
            }
            JavaToKotlinNet.INSTANCE.byCardClassInfoRequest(new BuyCardClassInfoRequest(JifenDialog.this.f9461LlIl.cardClassId + ""), new IL1Iii());
            JifenDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_jifen;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static SpannableString m8005IiL(Context context, String str, String str2, String str3, int i, int i2) {
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(str);
        while (matcher.find()) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str3)), matcher.start() - i, matcher.end() + i2, 33);
        }
        return spannableString;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9462ill;
        if (activity == null) {
            return null;
        }
        if (Ll1.IL1Iii(activity)) {
            Activity activity2 = this.f9462ill;
            if (activity2.isDestroyed() || activity2.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    public JifenDialog(Activity activity, String str, String str2, BuyPointResponse.BuyPoint buyPoint, boolean z, int i) {
        super(activity);
        this.f9462ill = activity;
        this.f9464 = str;
        this.f9460L11 = str2;
        this.f9461LlIl = buyPoint;
        this.f9459IIiI = z;
        this.f9463lliiI1 = i;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(R$id.iv_card);
        TextView textView = (TextView) findViewById(R$id.tv_tips);
        TextView textView2 = (TextView) findViewById(R$id.tv_days);
        TextView textView3 = (TextView) findViewById(R$id.tv_jifen);
        TextView textView4 = (TextView) findViewById(R$id.tv_ok);
        TextView textView5 = (TextView) findViewById(R$id.tv_title);
        findViewById(R$id.iv_close).setOnClickListener(new IL1Iii());
        textView2.setText(this.f9464);
        Activity activity = this.f9462ill;
        textView3.setText(m8005IiL(activity, activity.getString(R$string.spend_points, this.f9461LlIl.goldCustom + ""), this.f9461LlIl.goldCustom + this.f9462ill.getString(R$string.points), "#FF6C1C", 0, 0));
        textView4.setOnClickListener(new ILil());
        if (this.f9459IIiI) {
            imageView.setImageResource(R$drawable.ic_card);
            textView4.setText(R$string.comfirm_ex);
            textView.setVisibility(8);
            textView5.setText(R$string.point_ex);
        } else {
            imageView.setImageResource(R$drawable.ic_card_yellow);
            textView4.setText(R$string.get_jifen);
            textView.setVisibility(0);
            Activity activity2 = this.f9462ill;
            textView.setText(m8005IiL(activity2, activity2.getString(R$string.you_have_not_enough_points), this.f9462ill.getString(R$string.you_have_not_enough_points2), "#FF6C1C", 0, 0));
            textView5.setText(R$string.points_not_enough);
        }
        if (this.f9463lliiI1 == 1) {
            textView.setVisibility(8);
            textView4.setVisibility(8);
        }
    }
}
