package com.novelah.page.read.dialog;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC0675;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class HighRewardDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f9455L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f9456LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f9457ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ImageView f9458;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_high_reward;
    }

    public HighRewardDialog(@NonNull Context context) {
        super(context);
        this.f9457ill = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362487 && id != 2131364446) {
            if (id != 2131364692) {
                return;
            }
            Context context = this.f9457ill;
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, H5Activity.INSTANCE.getIntent(context, AbstractC0675.ILil(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE)));
            dismiss();
            return;
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f9458 = (ImageView) findViewById(R$id.iv_close);
        this.f9455L11 = (TextView) findViewById(R$id.tv_continue_reading);
        this.f9456LlIl = (TextView) findViewById(R$id.tv_reading_reward);
        this.f9458.setOnClickListener(this);
        this.f9455L11.setOnClickListener(this);
        this.f9456LlIl.setOnClickListener(this);
    }
}
