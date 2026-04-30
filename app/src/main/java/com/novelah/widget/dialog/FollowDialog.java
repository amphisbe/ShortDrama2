package com.novelah.widget.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class FollowDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13423L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public IL1Iii f13424LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f13425ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13426;

    public interface IL1Iii {
        void IL1Iii();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_follow;
    }

    public FollowDialog(Context context, IL1Iii iL1Iii) {
        super(context);
        this.f13424LlIl = iL1Iii;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362040) {
            if (id != 2131363261) {
                return;
            }
            dismiss();
            this.f13424LlIl.IL1Iii();
            return;
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13425ill = (TextView) findViewById(R$id.cancel_tv);
        this.f13426 = (TextView) findViewById(R$id.ok_tv);
        this.f13423L11 = (TextView) findViewById(R$id.dialog_title_tv);
        this.f13425ill.setText(getResources().getString(2131951815));
        this.f13426.setText(R$string.unfollow);
        this.f13423L11.setText(R$string.no_longer_care_about_this_author);
        this.f13425ill.setOnClickListener(this);
        this.f13426.setOnClickListener(this);
    }
}
