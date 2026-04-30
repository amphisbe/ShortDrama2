package com.novelah.widget.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class DeleteHistoryDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13415L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p183lll.ILil f13416LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f13417ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13418;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_his;
    }

    public DeleteHistoryDialog(Context context, p183lll.ILil iLil) {
        super(context);
        this.f13416LlIl = iLil;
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
            this.f13416LlIl.nothing();
            return;
        }
        dismiss();
        this.f13416LlIl.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13417ill = (TextView) findViewById(R$id.cancel_tv);
        this.f13418 = (TextView) findViewById(R$id.ok_tv);
        this.f13415L11 = (TextView) findViewById(R$id.dialog_title_tv);
        this.f13417ill.setText(getResources().getString(2131951815));
        this.f13418.setText(R$string.delete);
        this.f13415L11.setText(R$string.delete_search_confirm);
        this.f13417ill.setOnClickListener(this);
        this.f13418.setOnClickListener(this);
    }
}
