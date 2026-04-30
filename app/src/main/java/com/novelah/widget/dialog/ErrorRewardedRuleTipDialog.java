package com.novelah.widget.dialog;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.PositionPopupView;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadActivity;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC0675;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ErrorRewardedRuleTipDialog extends PositionPopupView {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_error_rewarded_rule_tip_layout;
    }

    public ErrorRewardedRuleTipDialog(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupWidth() {
        return super.getPopupWidth();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        if (AbstractC0675.I1I(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE) == null) {
            return;
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), H5Activity.INSTANCE.getIntent(getContext(), AbstractC0675.ILil(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE)));
        ReadActivity.INSTANCE.setShowGuide(true);
    }
}
