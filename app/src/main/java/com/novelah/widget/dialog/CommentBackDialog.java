package com.novelah.widget.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class CommentBackDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f13373IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13374L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p183lll.ILil f13375LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f13376ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13377;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_comment_common;
    }

    public CommentBackDialog(Context context, p183lll.ILil iLil) {
        super(context);
        this.f13373IIiI = false;
        this.f13375LlIl = iLil;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        if (!this.f13373IIiI) {
            this.f13375LlIl.nothing();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362040) {
            if (id != 2131363261) {
                return;
            }
            dismiss();
        } else {
            this.f13373IIiI = true;
            dismiss();
            this.f13375LlIl.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13376ill = (TextView) findViewById(R$id.cancel_tv);
        this.f13377 = (TextView) findViewById(R$id.ok_tv);
        this.f13374L11 = (TextView) findViewById(R$id.dialog_title_tv);
        this.f13376ill.setText(getResources().getString(R$string.finish));
        this.f13377.setText(getResources().getString(R$string.continue_editing));
        this.f13374L11.setText(getResources().getString(R$string.edit_quit_warning));
        this.f13376ill.setOnClickListener(this);
        this.f13377.setOnClickListener(this);
    }
}
