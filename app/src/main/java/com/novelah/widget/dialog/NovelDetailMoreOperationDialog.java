package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.LoginUtil;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class NovelDetailMoreOperationDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f13514IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13515L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f13516LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f13517ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13518;

    public class I1I implements View.OnClickListener {
        public I1I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NovelDetailMoreOperationDialog.this.dismiss();
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NovelDetailMoreOperationDialog.this.m8718il();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NovelDetailMoreOperationDialog.this.ILL();
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_more_operation;
    }

    public final void ILL() {
        Context context = this.f13517ill;
        if ((context instanceof Activity) && LoginUtil.INSTANCE.isLogin(context)) {
            Ll1.m8714IL((Activity) this.f13517ill, this.f13518 + "", false);
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Context context = this.f13517ill;
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m8718il() {
        if (!TextUtils.isEmpty(this.f13516LlIl) && LoginUtil.INSTANCE.isLogin(this.f13517ill)) {
            Context context = this.f13517ill;
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, H5Activity.INSTANCE.getIntent(context, this.f13516LlIl + "novelId=" + this.f13518 + "&novelChapter=" + this.f13515L11 + "&"));
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_report);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.ll_container);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R$id.ll_share);
        TextView textView = (TextView) findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) findViewById(R$id.tv_report);
        TextView textView3 = (TextView) findViewById(R$id.tv_share);
        ImageView imageView = (ImageView) findViewById(R$id.iv_report);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_share);
        View viewFindViewById = findViewById(R$id.view);
        linearLayout.setOnClickListener(new IL1Iii());
        linearLayout3.setOnClickListener(new ILil());
        textView.setOnClickListener(new I1I());
        if (!ReadSettingUtil.INSTANCE.isDay() && !TextUtils.isEmpty(this.f13514IIiI)) {
            linearLayout2.setBackgroundColor(this.f13517ill.getResources().getColor(2131099889));
            viewFindViewById.setBackgroundColor(this.f13517ill.getResources().getColor(2131099732));
            textView2.setTextColor(this.f13517ill.getResources().getColor(2131099913));
            textView3.setTextColor(this.f13517ill.getResources().getColor(2131099913));
            textView3.setTextColor(this.f13517ill.getResources().getColor(2131100238));
            imageView.setImageResource(R$drawable.ic_report_new_night);
            imageView2.setImageResource(R$drawable.ic_share_new_night);
        }
    }
}
