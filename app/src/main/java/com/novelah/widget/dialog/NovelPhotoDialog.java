package com.novelah.widget.dialog;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.IiL;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class NovelPhotoDialog extends FullScreenPopupView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f13522I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Activity f13523iI1iI;

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_img_novel_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.impl.FullScreenPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.TranslateAlphaFromRight);
    }

    public NovelPhotoDialog(Activity activity, String str) {
        super(activity);
        this.f13523iI1iI = activity;
        this.f13522I1L11L = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public /* synthetic */ void m8719lLi1LL(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_dialog_bg);
        ImageView imageView = (ImageView) findViewById(R$id.iv_img);
        Activity activity = this.f13523iI1iI;
        if (activity != null && !activity.isDestroyed() && !this.f13523iI1iI.isFinishing()) {
            ((IiL) ((IiL) com.bumptech.glide.ILil.iIlLiL(this.f13523iI1iI).m4203ILl(this.f13522I1L11L).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI(imageView);
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨i1丨1丨LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13674ill.m8719lLi1LL(view);
            }
        });
    }
}
