package com.novelah.widget.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class CommentCoverDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public p183lll.ILil f13390L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f13391ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13392;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_update_comment_confirm;
    }

    public CommentCoverDialog(Context context, p183lll.ILil iLil) {
        super(context);
        this.f13390L11 = iLil;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362040) {
            if (id != 2131363261) {
                return;
            }
            dismiss();
            this.f13390L11.dismiss();
            return;
        }
        dismiss();
        this.f13390L11.nothing();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13391ill = (TextView) findViewById(R$id.cancel_tv);
        this.f13392 = (TextView) findViewById(R$id.ok_tv);
        this.f13391ill.setOnClickListener(this);
        this.f13392.setOnClickListener(this);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }
}
