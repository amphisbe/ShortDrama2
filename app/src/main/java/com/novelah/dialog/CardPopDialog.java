package com.novelah.dialog;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.net.response.QueryTaskCardNumResponse;
import com.novelah.page.wordCollectTask.WordCollectTaskActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class CardPopDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f8476IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f8477L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public RelativeLayout f27831LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f8478LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IL f8479iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f8480ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ImageView f8481lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public QueryTaskCardNumResponse f8482;

    public class I1I implements View.OnClickListener {
        public I1I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WordCollectTaskActivity.INSTANCE.open(CardPopDialog.this.f8480ill);
            CardPopDialog.this.dismiss();
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CardPopDialog.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WordCollectTaskActivity.INSTANCE.open(CardPopDialog.this.f8480ill);
            CardPopDialog.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.novelah.dialog.CardPopDialog$I丨L, reason: invalid class name */
    public interface IL {
        void IL1Iii();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_card_pop;
    }

    public void initData() {
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new ii1IlLLL.IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initListener() {
        this.f8481lliiI1.setOnClickListener(new IL1Iii());
        this.f8476IIiI.setOnClickListener(new ILil());
        this.f27831LLL.setOnClickListener(new I1I());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f8480ill;
        if (activity == null || activity.isDestroyed() || this.f8480ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public CardPopDialog(Activity activity, QueryTaskCardNumResponse queryTaskCardNumResponse, IL il2) {
        super(activity);
        this.f8480ill = activity;
        this.f8482 = queryTaskCardNumResponse;
        this.f8479iI1iI = il2;
    }

    public void initView() {
        this.f8477L11 = (TextView) findViewById(R$id.tv_title);
        this.f8478LlIl = (TextView) findViewById(R$id.tv_original_info);
        this.f8476IIiI = (TextView) findViewById(R$id.tv_send);
        this.f8481lliiI1 = (ImageView) findViewById(R$id.iv_close);
        this.f27831LLL = (RelativeLayout) findViewById(R$id.rl_cover);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        initData();
        if (this.f8482 == null) {
            dismiss();
            return;
        }
        this.f8478LlIl.setText(this.f8480ill.getString(R$string.congrats_on_getting, this.f8482.cardCount + ""));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        IL il2 = this.f8479iI1iI;
        if (il2 != null) {
            il2.IL1Iii();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
