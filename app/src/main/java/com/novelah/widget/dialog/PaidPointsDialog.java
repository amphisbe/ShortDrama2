package com.novelah.widget.dialog;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.util.LoginUtil;
import l1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PaidPointsDialog extends BaseBottomPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ImageView f13524I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f13525IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public TextView f13526ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13527L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public LinearLayout f29014LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f13528LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public TextView f13529iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13530ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f13531lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public TextView f13532li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13533;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    private void m8720IiL(boolean z) {
        if (z) {
            this.f13531lliiI1.setBackground(ContextCompat.getDrawable(getContext(), 2131231175));
            lLi1LL.Ilil(this.f13531lliiI1, 2131099979);
            this.f29014LLL.setBackgroundColor(ContextCompat.getColor(getContext(), 2131099889));
            this.f13529iI1iI.setBackground(ContextCompat.getDrawable(getContext(), 2131231101));
            this.f13529iI1iI.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R$drawable.icon_green_point_night), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f13524I1L11L.setImageResource(R$drawable.icon_close_dialog_gray_night);
            lLi1LL.Ilil(this.f13526ILLIi, 2131099899);
            lLi1LL.Ilil(this.f13532li11, 2131099921);
            this.f13532li11.setBackground(ContextCompat.getDrawable(getContext(), 2131233107));
            return;
        }
        this.f13531lliiI1.setBackground(ContextCompat.getDrawable(getContext(), 2131231174));
        lLi1LL.Ilil(this.f13531lliiI1, 2131100058);
        this.f29014LLL.setBackgroundColor(ContextCompat.getColor(getContext(), 2131100058));
        this.f13529iI1iI.setBackground(ContextCompat.getDrawable(getContext(), 2131231100));
        this.f13529iI1iI.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R$drawable.icon_green_point), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f13524I1L11L.setImageResource(R$drawable.icon_close_dialog_gray);
        lLi1LL.Ilil(this.f13526ILLIi, 2131100238);
        lLi1LL.Ilil(this.f13532li11, 2131100058);
        this.f13532li11.setBackground(ContextCompat.getDrawable(getContext(), 2131233105));
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_paid_points_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13530ill;
        if (activity == null || activity.isDestroyed() || this.f13530ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public PaidPointsDialog(Activity activity, String str, String str2, String str3, int i) {
        super(activity);
        this.f13530ill = activity;
        this.f13533 = str;
        this.f13527L11 = str2;
        this.f13528LlIl = str3;
        this.f13525IIiI = i;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (com.lxj.xpopup.util.lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362488) {
            if (id != 2131364440) {
                if (id == 2131364606 && LoginUtil.INSTANCE.isLogin(this.f13530ill)) {
                    H5Activity.INSTANCE.open(this.f13530ill, AbstractC0675.ILil(MainConstant.APP_H5_SHOURUMINGXI), MainConstant.APP_H5_SHOURUMINGXI);
                    return;
                }
                return;
            }
            if (LoginUtil.INSTANCE.isLogin(this.f13530ill)) {
                com.novelah.util.llliI.m8552IiL(this.f13530ill);
                dismiss();
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13531lliiI1 = (TextView) findViewById(R$id.tv_need_point);
        this.f29014LLL = (LinearLayout) findViewById(R$id.ll_bg_paid_points);
        this.f13529iI1iI = (TextView) findViewById(R$id.tv_my_point);
        this.f13526ILLIi = (TextView) findViewById(R$id.tv_paid_points_tip);
        this.f13532li11 = (TextView) findViewById(R$id.tv_complet_task_earn_point);
        this.f13524I1L11L = (ImageView) findViewById(R$id.iv_close_dialog);
        this.f13531lliiI1.setText(this.f13530ill.getString(R$string.points_needed, this.f13533));
        this.f13529iI1iI.setText(this.f13527L11);
        m8720IiL(!ReadSettingUtil.INSTANCE.isDay());
        this.f13524I1L11L.setOnClickListener(this);
        this.f13532li11.setOnClickListener(this);
        this.f13529iI1iI.setOnClickListener(this);
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }
}
