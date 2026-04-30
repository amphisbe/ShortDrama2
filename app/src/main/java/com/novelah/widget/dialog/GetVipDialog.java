package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class GetVipDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13433L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public IL1Iii f13434LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13435ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13436;

    public interface IL1Iii {
        void ok();
    }

    public GetVipDialog(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_get_vip;
    }

    public GetVipDialog(Activity activity, IL1Iii iL1Iii) {
        super(activity);
        this.f13435ill = activity;
        this.f13434LlIl = iL1Iii;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362040) {
            if (id != 2131363261) {
                return;
            }
            dismiss();
            IL1Iii iL1Iii = this.f13434LlIl;
            if (iL1Iii == null) {
                this.f13435ill.finish();
                return;
            } else {
                iL1Iii.ok();
                return;
            }
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13436 = (TextView) findViewById(R$id.cancel_tv);
        this.f13433L11 = (TextView) findViewById(R$id.ok_tv);
        this.f13436.setOnClickListener(this);
        this.f13433L11.setOnClickListener(this);
    }
}
