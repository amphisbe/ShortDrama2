package com.novelah.widget.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class DeleteContentDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f13410IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13411L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p183lll.ILil f13412LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f13413ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13414;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_delete_content_layout;
    }

    public DeleteContentDialog(Context context, String str, p183lll.ILil iLil) {
        super(context);
        this.f13410IIiI = str;
        this.f13412LlIl = iLil;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return getResources().getDimensionPixelSize(R$dimen.dp_300);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362040) {
            if (id != 2131363261) {
                return;
            }
            dismiss();
            this.f13412LlIl.nothing();
            return;
        }
        dismiss();
        this.f13412LlIl.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13413ill = (TextView) findViewById(R$id.dialog_title_tv);
        this.f13414 = (TextView) findViewById(R$id.cancel_tv);
        this.f13411L11 = (TextView) findViewById(R$id.ok_tv);
        this.f13413ill.setText(this.f13410IIiI);
        this.f13414.setOnClickListener(this);
        this.f13411L11.setOnClickListener(this);
    }
}
