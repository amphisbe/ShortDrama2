package com.novelah.widget.dialog;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.mvvm.utils.AppUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.App;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class CopyDialog extends CenterPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13405ill;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ CheckBox f13406ill;

        public IL1Iii(CheckBox checkBox) {
            this.f13406ill = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f13406ill.setChecked(!r2.isChecked());
            App.INSTANCE.setShowShare(this.f13406ill.isChecked());
        }
    }

    public class ILil implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ CheckBox f13408ill;

        public ILil(CheckBox checkBox) {
            this.f13408ill = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.INSTANCE.setShowCopy(this.f13408ill.isChecked());
            CopyDialog.this.dismiss();
        }
    }

    public static /* synthetic */ void Ilil(View view) {
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_share_copy;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13405ill;
        if (activity == null) {
            return null;
        }
        if (androidx.activity.Ll1.IL1Iii(activity)) {
            Activity activity2 = this.f13405ill;
            if (activity2.isDestroyed() || activity2.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    public CopyDialog(Activity activity) {
        super(activity);
        this.f13405ill = activity;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_title);
        TextView textView2 = (TextView) findViewById(R$id.tv_type);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_checkbox);
        TextView textView3 = (TextView) findViewById(R$id.tv_checkbox);
        TextView textView4 = (TextView) findViewById(R$id.tv_ok);
        CheckBox checkBox = (CheckBox) findViewById(R$id.iv_checkbox);
        if (!ReadSettingUtil.INSTANCE.isDay()) {
            relativeLayout.setBackgroundResource(R$drawable.bg_dialog_share_new2);
            textView.setTextColor(Color.parseColor("#ACACAC"));
            textView2.setTextColor(Color.parseColor("#999999"));
            textView3.setTextColor(Color.parseColor("#666666"));
            textView4.setTextColor(Color.parseColor("#9DA89F"));
            textView4.setBackgroundResource(R$drawable.bg_shape_copy_ok2);
            checkBox.setBackgroundResource(2131231415);
        }
        linearLayout.setOnClickListener(new IL1Iii(checkBox));
        textView4.setOnClickListener(new ILil(checkBox));
        AppUtils appUtils = AppUtils.INSTANCE;
        com.novelah.util.LLL.ILil(this.f13405ill, textView2, appUtils.getString(this.f13405ill, R$string.open_share_type), appUtils.getString(this.f13405ill, R$string.open_share_type2), new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨丨丨丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CopyDialog.Ilil(view);
            }
        });
    }
}
