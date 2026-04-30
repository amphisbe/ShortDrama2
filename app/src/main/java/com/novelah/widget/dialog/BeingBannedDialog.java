package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.o1.b;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class BeingBannedDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public long f13357L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13358ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13359;

    public class IL1Iii implements View.OnClickListener {
        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(BeingBannedDialog.this.f13358ill, H5Activity.INSTANCE.getIntent(BeingBannedDialog.this.f13358ill, AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_COMMENT_FORBIDDEN)));
            BeingBannedDialog.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeingBannedDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_being_banned_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13358ill;
        if (activity == null || activity.isDestroyed() || this.f13358ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public BeingBannedDialog(Activity activity, String str, long j) {
        super(activity);
        this.f13358ill = activity;
        this.f13359 = str;
        this.f13357L11 = j;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        String str;
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_open);
        TextView textView2 = (TextView) findViewById(R$id.tv_mute_tip);
        ImageView imageView = (ImageView) findViewById(R$id.iv_dlg_close);
        if (this.f13359.equals("1")) {
            long j = this.f13357L11;
            long j2 = 86400;
            if (j > j2) {
                str = ((j / j2) + 1) + AppUtils.INSTANCE.getString(this.f13358ill, R$string.day_end);
            } else {
                long j3 = b.l2;
                if (j > j3) {
                    str = ((j / j3) + 1) + AppUtils.INSTANCE.getString(this.f13358ill, R$string.hour);
                } else {
                    long j4 = 60;
                    if (j > j4) {
                        str = ((j / j4) + 1) + AppUtils.INSTANCE.getString(this.f13358ill, R$string.minute);
                    } else {
                        str = 1L + AppUtils.INSTANCE.getString(this.f13358ill, R$string.minute);
                    }
                }
            }
            com.novelah.util.LLL.I1I(getContext(), textView2, this.f13358ill.getString(R$string.temporarily_mute, str), str);
        } else if (this.f13359.equals("2")) {
            textView2.setText(R$string.permanent_mute);
        }
        textView.setOnClickListener(new IL1Iii());
        imageView.setOnClickListener(new ILil());
    }
}
