package com.novelah.widget.dialog;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IsPublicSexDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f13478L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public p183lll.I1I f13479ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Activity f13480;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IsPublicSexDialog.this.dismiss();
            if (IsPublicSexDialog.this.f13479ill != null) {
                IsPublicSexDialog.this.f13479ill.IL1Iii(view, IsPublicSexDialog.this.f13478L11);
            }
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IsPublicSexDialog.this.dismiss();
            if (IsPublicSexDialog.this.f13479ill != null) {
                IsPublicSexDialog.this.f13479ill.IL1Iii(view, IsPublicSexDialog.this.f13478L11);
            }
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_is_public_sex_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13480;
        if (activity == null || activity.isDestroyed() || this.f13480.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public IsPublicSexDialog(Activity activity, p183lll.I1I i1i, int i) {
        super(activity);
        this.f13480 = activity;
        this.f13479ill = i1i;
        this.f13478L11 = i;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(getContext()) * 0.85f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_private);
        TextView textView2 = (TextView) findViewById(R$id.tv_public);
        textView.setOnClickListener(new IL1Iii());
        textView2.setOnClickListener(new ILil());
    }
}
