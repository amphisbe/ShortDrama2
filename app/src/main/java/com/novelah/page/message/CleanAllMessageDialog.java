package com.novelah.page.message;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class CleanAllMessageDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f8982L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f8983ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f8984;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_clear_message;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    public CleanAllMessageDialog(@NonNull Context context) {
        super(context);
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
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Empty_Message).I1I("");
            dismiss();
            return;
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f8983ill = (TextView) findViewById(R$id.cancel_tv);
        this.f8984 = (TextView) findViewById(R$id.ok_tv);
        this.f8982L11 = (TextView) findViewById(R$id.dialog_title_tv);
        this.f8983ill.setOnClickListener(this);
        this.f8984.setOnClickListener(this);
    }
}
