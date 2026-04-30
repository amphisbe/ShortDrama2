package com.novelah.page.task.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import ii1IlLLL.I1I;
import ii1IlLLL.IL;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class TaskNewTaskTipsDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f9864L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f9865LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9866ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LinearLayout f9867;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_new_task_tips_layout;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8236L11I(Activity activity) {
        new IL1Iii.C0067IL1Iii(activity).ILil(new TaskNewTaskTipsDialog(activity)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initData() {
        this.f9865LlIl.setText(this.f9866ill.getString(R$string.new_task_tip_one) + IOUtils.LINE_SEPARATOR_UNIX + this.f9866ill.getString(R$string.new_task_tip_two));
    }

    public void initListener() {
        this.f9867.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19607ill.m8237iILLL1(view);
            }
        });
        this.f9864L11.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19614ill.m8235IiL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9866ill;
        if (activity == null || activity.isDestroyed() || this.f9866ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public TaskNewTaskTipsDialog(Activity activity) {
        super(activity);
        this.f9866ill = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8235IiL(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public /* synthetic */ void m8237iILLL1(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        dismiss();
    }

    public void initView() {
        this.f9867 = (LinearLayout) findViewById(R$id.ll_do_it);
        this.f9864L11 = (ImageView) findViewById(R$id.iv_dlg_close);
        this.f9865LlIl = (TextView) findViewById(R$id.tv_mute_tip);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        initData();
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
