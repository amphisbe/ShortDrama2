package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.page.bookCity.columnWork.ColumnWorkActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.ruite.ad.utils.SPUtils;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class GuideLanguageDialog extends FullScreenPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ImageView f13437I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public TextView f13438ILLIi;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Activity f13439iI1iI;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_guide_language_select;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return lLi1LL.m7372ILl(getContext());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362641) {
            if (id != 2131364544) {
                return;
            }
            dismiss();
        } else {
            Activity activity = this.f13439iI1iI;
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, ColumnWorkActivity.INSTANCE.getIntent(activity, 0));
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13437I1L11L = (ImageView) findViewById(R$id.iv_to_language);
        this.f13438ILLIi = (TextView) findViewById(R$id.tv_got_it);
        if (!SPUtils.getBoolean(MainConstant.Guide_Select_Language, true)) {
            dismiss();
        }
        this.f13437I1L11L.setOnClickListener(this);
        this.f13438ILLIi.setOnClickListener(this);
        SPUtils.putBoolean(MainConstant.Guide_Select_Language, false);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
