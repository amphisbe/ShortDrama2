package com.novelah.page.read.commentAndErrorDialog;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.o1.b;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class BeingBannedWithNightDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo f9350L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9351ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f9352;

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
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(BeingBannedWithNightDialog.this.f9351ill, H5Activity.INSTANCE.getIntent(BeingBannedWithNightDialog.this.f9351ill, AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_COMMENT_FORBIDDEN)));
            BeingBannedWithNightDialog.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeingBannedWithNightDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_being_banned_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        String string;
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_open);
        TextView textView2 = (TextView) findViewById(R$id.tv_mute_tip);
        TextView textView3 = (TextView) findViewById(R$id.tv_being_banned);
        ImageView imageView = (ImageView) findViewById(R$id.iv_notification_tip);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_dlg_close);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_root);
        if (!this.f9352) {
            relativeLayout.setBackgroundResource(R$drawable.shape_corner_night);
            textView3.setTextColor(getContext().getResources().getColor(2131099983));
            imageView.setImageResource(R$drawable.icon_mute_night);
            textView2.setTextColor(getContext().getResources().getColor(2131099924));
            textView.setBackgroundResource(R$drawable.shape_green_100_night);
            textView.setTextColor(getContext().getResources().getColor(R$color.colorCDCDCD));
        }
        GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo = this.f9350L11;
        int i = forbiddenInfo.forbiddenRemainTime;
        int i2 = forbiddenInfo.forbiddenState;
        if (i2 == 1) {
            if (i > 86400) {
                StringBuilder sb = new StringBuilder();
                sb.append((i / 86400) + 1);
                sb.append(AppUtils.INSTANCE.getString(this.f9351ill, R$string.day_end));
                string = sb.toString();
            } else if (i > 3600) {
                string = ((i / b.l2) + 1) + AppUtils.INSTANCE.getString(this.f9351ill, R$string.hour);
            } else if (i > 60) {
                string = ((i / 60) + 1) + AppUtils.INSTANCE.getString(this.f9351ill, R$string.minute);
            } else {
                string = 1L + AppUtils.INSTANCE.getString(this.f9351ill, R$string.minute);
            }
            com.novelah.util.LLL.I1I(getContext(), textView2, this.f9351ill.getString(R$string.temporarily_mute, string), string);
        } else if (i2 == 2) {
            textView2.setText(R$string.permanent_mute);
        }
        textView.setOnClickListener(new IL1Iii());
        imageView2.setOnClickListener(new ILil());
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9351ill;
        if (activity == null || activity.isDestroyed() || this.f9351ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public BeingBannedWithNightDialog(Activity activity, GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo, boolean z) {
        super(activity);
        this.f9351ill = activity;
        this.f9350L11 = forbiddenInfo;
        this.f9352 = z;
    }
}
