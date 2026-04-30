package com.novelah.widget.dialog;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ContinueOrderDialog extends CenterPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13404ill;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_continue_order;
    }

    public ContinueOrderDialog(Activity activity) {
        super(activity);
        this.f13404ill = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8679IiL(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public /* synthetic */ void m8680iILLL1(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        H5Activity.INSTANCE.setFrom("");
        p254lL.ILil.Ilil().Lil(this.f13404ill, p254lL.ILil.Ilil().m16444lLi1LL());
        HomeActivity.INSTANCE.sendEvent(p254lL.ILil.Ilil().m16444lLi1LL(), "", "");
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.ok_tv);
        TextView textView2 = (TextView) findViewById(R$id.cancel_tv);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LI丨丨l丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13499ill.m8680iILLL1(view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.il丨l丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13628ill.m8679IiL(view);
            }
        });
    }
}
