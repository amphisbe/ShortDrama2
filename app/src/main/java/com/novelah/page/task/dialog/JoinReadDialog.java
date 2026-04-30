package com.novelah.page.task.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.key.LiveDataConst;
import com.novelah.page.task.net.QueryReadChallengeDetailResp;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import ii1IlLLL.I1I;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class JoinReadDialog extends CenterPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9845ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public QueryReadChallengeDetailResp f9846;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JoinReadDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_join_read;
    }

    public static void Ilil(Activity activity, QueryReadChallengeDetailResp queryReadChallengeDetailResp) {
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(activity);
        Boolean bool = Boolean.FALSE;
        c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new JoinReadDialog(activity, queryReadChallengeDetailResp)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9845ill;
        if (activity == null || activity.isDestroyed() || this.f9845ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public JoinReadDialog(Activity activity, QueryReadChallengeDetailResp queryReadChallengeDetailResp) {
        super(activity);
        this.f9845ill = activity;
        this.f9846 = queryReadChallengeDetailResp;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.REFRESHREAD_EARN_POINT.name()).I1I("");
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_hours);
        TextView textView2 = (TextView) findViewById(R$id.tv_daily_point);
        TextView textView3 = (TextView) findViewById(R$id.tv_daily_chall);
        TextView textView4 = (TextView) findViewById(R$id.tv_ok);
        textView.setText(Html.fromHtml(this.f9845ill.getString(R$string.Valid_for_24_hours, "<b><font color='#FF493E' >" + this.f9846.resetTime + "</font></b>")));
        StringBuilder sb = new StringBuilder();
        sb.append("≈");
        sb.append(this.f9846.richangReadTotalReward);
        textView2.setText(sb.toString());
        textView3.setText("≈" + this.f9846.challengeReadTotalReward);
        textView4.setOnClickListener(new IL1Iii());
    }
}
