package com.novelah.page.read.view;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.PaidPointsDialog;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class BalanceAdequateView extends LinearLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public TextView f9537I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public CheckBox f9538IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public TextView f9539ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public LinearLayout f9540I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public LinearLayout f9541L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public LinearLayout f9542LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f28095LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public CheckBox f9543LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public FrameLayout f9544LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public TextView f28096i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public LinearLayout f28097iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public TextView f9545iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public TextView f28098iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f9546iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f9547iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ImageView f9548ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LinearLayout f9549ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9550lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public TextView f9551li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LinearLayout f9552;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReadActivity.Companion companion = ReadActivity.INSTANCE;
            companion.setClickBuyPointChapter(BalanceAdequateView.this.f9546iILilI);
            companion.setClickPage(0);
            if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(BalanceAdequateView.this.getContext())) {
                SubscribeActivity.INSTANCE.open(BalanceAdequateView.this.getContext());
            }
        }
    }

    public BalanceAdequateView(Context context) {
        super(context);
        if (isInEditMode()) {
            return;
        }
        Ilil();
    }

    public void setData(final ChapterBean chapterBean) {
        if (chapterBean == null) {
            return;
        }
        int gold = chapterBean.getGold();
        try {
            this.f9545iI1iI.setText(getContext().getString(R$string.balance_points, chapterBean.balanceGoldCustom + ""));
            this.f9537I1L11L.setText(getContext().getString(R$string.need_points_read_chapter, chapterBean.getGold() + ""));
            if (gold != chapterBean.getOldGold()) {
                this.f28095LLL.setVisibility(8);
                this.f28095LLL.getPaint().setFlags(16);
                this.f28095LLL.setText(getContext().getString(R$string.points_originally_consumed, chapterBean.getOldGold() + ""));
            } else {
                this.f28095LLL.setVisibility(8);
            }
            if (1 == this.f9547iiIIi11) {
                this.f28096i1.setText(R$string.subscribechapter);
                this.f9552.setVisibility(8);
            }
            this.f28096i1.setText(getContext().getString(R$string.watch_ad_video_lock_chapter, chapterBean.chaptersNum + ""));
            this.f9550lliiI1.setText(getContext().getString(R$string.spend_points, gold + ""));
            this.f9549ill.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.view.I1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9582ill.m8055lLi1LL(view);
                }
            });
            this.f9541L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.view.I丨L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9583ill.m8054iILLL1(chapterBean, view);
                }
            });
            this.f9552.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.view.l丨Li1LL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9625ill.m8052IiL(view);
                }
            });
            setBalanceBg(ReadSettingUtil.INSTANCE.isDay());
            int i = this.f9547iiIIi11;
            if (i == 2 || i == 3) {
                this.f9540I.setVisibility(0);
            }
            this.f9540I.setOnClickListener(new IL1Iii());
        } catch (Exception unused) {
        }
    }

    private void setBalanceBg(boolean z) {
        try {
            if (z) {
                LinearLayout linearLayout = this.f28097iI;
                ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
                linearLayout.setBackgroundResource(readSettingUtil.getBalanceViewBgDrawable());
                this.f9542LIl.setBackgroundColor(readSettingUtil.bgBalanceViewColorId());
                this.f9544LlLiLL.setVisibility(8);
                this.f9539ILLIi.setTextColor(getResources().getColor(2131099728));
                this.f9550lliiI1.setTextColor(getResources().getColor(2131099875));
                this.f28098iIilII1.setTextColor(getResources().getColor(2131099875));
                this.f9543LlIl.setBackground(getResources().getDrawable(2131231414));
                this.f9538IIiI.setBackground(getResources().getDrawable(2131231414));
                this.f9551li11.setTextColor(getResources().getColor(2131100012));
                this.f28096i1.setTextColor(getResources().getColor(2131100058));
                this.f9549ill.setBackgroundResource(2131233105);
                this.f28095LLL.setTextColor(getResources().getColor(2131099989));
                Drawable drawable = getResources().getDrawable(R$drawable.icon_integral);
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                this.f9548ili11.setImageResource(R$drawable.random_more);
                return;
            }
            LinearLayout linearLayout2 = this.f28097iI;
            ReadSettingUtil readSettingUtil2 = ReadSettingUtil.INSTANCE;
            linearLayout2.setBackgroundResource(readSettingUtil2.getBalanceViewBgDrawable());
            this.f9542LIl.setBackgroundColor(readSettingUtil2.bgBalanceViewColorId());
            this.f9544LlLiLL.setVisibility(0);
            this.f9539ILLIi.setTextColor(getResources().getColor(2131099822));
            this.f9550lliiI1.setTextColor(Color.parseColor("#be4909"));
            this.f28098iIilII1.setTextColor(Color.parseColor("#be4909"));
            this.f9551li11.setTextColor(getResources().getColor(2131100232));
            this.f28095LLL.setTextColor(getResources().getColor(2131099959));
            Drawable drawable2 = getResources().getDrawable(R$drawable.icon_integral_h);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.f9543LlIl.setBackground(getResources().getDrawable(2131231415));
            this.f9538IIiI.setBackground(getResources().getDrawable(2131231415));
            this.f28096i1.setTextColor(getResources().getColor(2131099939));
            this.f9549ill.setBackgroundResource(2131233106);
            this.f9548ili11.setImageResource(R$drawable.random_more_night);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final /* synthetic */ void m8052IiL(View view) {
        this.f9538IIiI.setChecked(!r2.isChecked());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m8053L11I(int i, int i2) {
        this.f9547iiIIi11 = i;
        this.f9546iILilI = i2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final /* synthetic */ void m8055lLi1LL(View view) {
        ReadActivity.Companion companion = ReadActivity.INSTANCE;
        companion.setClickBuyPointChapter(this.f9546iILilI);
        companion.setClickPage(0);
        int i = this.f9547iiIIi11;
        if (i == 2 || i == 3) {
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.RewardEvent).I1I(new p168lilIL.I1I(p168lilIL.I1I.f31383I1I));
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m8056il(boolean z) {
        LinearLayout linearLayout = this.f9552;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public final void Ilil() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_balance_adequate, this);
        this.f9540I = (LinearLayout) viewInflate.findViewById(2131362811);
        this.f9548ili11 = (ImageView) viewInflate.findViewById(R$id.iv_right);
        this.f28098iIilII1 = (TextView) viewInflate.findViewById(R$id.tv_read);
        this.f9549ill = (LinearLayout) viewInflate.findViewById(R$id.ll_subscri);
        this.f9552 = (LinearLayout) viewInflate.findViewById(R$id.ll_agree_auto_pay);
        this.f9541L11 = (LinearLayout) viewInflate.findViewById(R$id.ll_show_task_dialog);
        this.f9543LlIl = (CheckBox) viewInflate.findViewById(R$id.cb_agree_pay);
        this.f9538IIiI = (CheckBox) viewInflate.findViewById(R$id.cb_agree);
        this.f9550lliiI1 = (TextView) viewInflate.findViewById(R$id.tv_point_tip);
        this.f28095LLL = (TextView) viewInflate.findViewById(R$id.tvacttime);
        this.f9545iI1iI = (TextView) viewInflate.findViewById(R$id.tv_my_balance);
        this.f9537I1L11L = (TextView) viewInflate.findViewById(R$id.tv_required_points);
        this.f9539ILLIi = (TextView) viewInflate.findViewById(R$id.tv_thank);
        this.f9542LIl = (LinearLayout) viewInflate.findViewById(R$id.ll_balance_adequate_content);
        this.f9551li11 = (TextView) viewInflate.findViewById(R$id.tvnotip);
        this.f9544LlLiLL = (FrameLayout) viewInflate.findViewById(R$id.fl_bottom_bg);
        this.f28096i1 = (TextView) viewInflate.findViewById(R$id.tv_invitation);
        this.f28097iI = (LinearLayout) viewInflate.findViewById(R$id.ll_balance_adequate);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final /* synthetic */ void m8054iILLL1(ChapterBean chapterBean, View view) {
        if (getContext() instanceof Activity) {
            Activity activity = (Activity) getContext();
            new IL1Iii.C0067IL1Iii(getContext()).ILil(new PaidPointsDialog(activity, chapterBean.getGold() + "", chapterBean.balanceGoldCustom + "", "", 12)).show();
        }
    }

    public BalanceAdequateView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        Ilil();
    }

    public BalanceAdequateView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (isInEditMode()) {
            return;
        }
        Ilil();
    }
}
