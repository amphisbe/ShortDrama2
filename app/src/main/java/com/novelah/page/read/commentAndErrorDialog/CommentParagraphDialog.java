package com.novelah.page.read.commentAndErrorDialog;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.Paragraph;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.util.KeyboardUtils;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.safedk.android.utils.Logger;
import p131iI1II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class CommentParagraphDialog extends BaseBottomPopupView implements View.OnClickListener, lLi1LL {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public View f9371I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RelativeLayout f9372IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ImageView f9373ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f9374L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public EditText f28044LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f9375LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f28045i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public i1 f9376iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Paragraph f28046iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public Handler f9377ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9378ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public RelativeLayout f9379lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ChapterBean f9380li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f9381;

    public class IL1Iii implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public IL1Iii() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CommentParagraphDialog.this.setSendColor();
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final /* synthetic */ void LlLI1(Object obj) {
        this.f28045i1 = true;
        if (obj == JavaToKotlinNet.ServiceFail) {
            return;
        }
        this.f28044LLL.setText("");
        dismiss();
        this.f9376iI1iI.commitSuccess();
    }

    @Override // p131iI1II.lLi1LL
    public void beforeDismiss(BasePopupView basePopupView) {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void beforeShow() {
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_comment_paragraph;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public boolean onBackPressed() {
        return false;
    }

    @Override // p131iI1II.lLi1LL
    public void onClickOutside(BasePopupView basePopupView) {
    }

    @Override // p131iI1II.lLi1LL
    public void onDismiss(BasePopupView basePopupView) {
    }

    @Override // p131iI1II.lLi1LL
    public void onDrag(BasePopupView basePopupView, int i, float f, boolean z) {
    }

    @Override // p131iI1II.lLi1LL
    public void onKeyBoardStateChanged(BasePopupView basePopupView, int i) {
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onShow() {
    }

    public final /* synthetic */ void Lil(View view) {
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f9378ill, H5Activity.INSTANCE.getIntent(getContext(), AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_COMMENT_FORBIDDEN)));
    }

    @Override // p131iI1II.lLi1LL
    public void beforeShow(BasePopupView basePopupView) {
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final /* synthetic */ void m7977lIiI() {
        KeyboardUtils.ILil(this.f28044LLL);
    }

    @Override // p131iI1II.lLi1LL
    public boolean onBackPressed(BasePopupView basePopupView) {
        return false;
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        KeyboardUtils.IL1Iii(this.f28044LLL);
        i1 i1Var = this.f9376iI1iI;
        if (i1Var != null) {
            i1Var.saveComment(this.f28044LLL.getText().toString());
        }
        super.onDismiss();
    }

    @Override // p131iI1II.lLi1LL
    public void onShow(BasePopupView basePopupView) {
    }

    public final void sendComment() {
        if (this.f9380li11 == null || this.f28046iIilII1 == null || this.f28044LLL.getText().toString().trim().isEmpty() || !this.f28045i1) {
            return;
        }
        this.f28045i1 = false;
        JavaToKotlinNet.INSTANCE.sendParagraphComment(this.f9380li11.getNovelId(), this.f9380li11.getNovelChapterId() + "", this.f28046iIilII1.getParagraphId() + "", this.f28044LLL.getText().toString(), new J2KCallBack() { // from class: com.novelah.page.read.commentAndErrorDialog.丨il
            @Override // com.novelah.net.J2KCallBack
            public final void backT(Object obj) {
                this.f28055IL1Iii.LlLI1(obj);
            }
        });
    }

    public final void setSendColor() {
        if (this.f28044LLL.getText().toString().isEmpty()) {
            if (ReadSettingUtil.INSTANCE.isDay()) {
                this.f9375LlIl.setTextColor(this.f9378ill.getResources().getColor(2131101285));
                this.f9375LlIl.setBackgroundResource(R$drawable.button_gray_5);
                return;
            } else {
                this.f9375LlIl.setTextColor(this.f9378ill.getResources().getColor(2131100069));
                this.f9375LlIl.setBackgroundResource(R$drawable.button_gray_5_night);
                return;
            }
        }
        if (ReadSettingUtil.INSTANCE.isDay()) {
            this.f9375LlIl.setTextColor(this.f9378ill.getResources().getColor(2131101285));
            this.f9375LlIl.setBackgroundResource(R$drawable.button_green_5);
        } else {
            this.f9375LlIl.setTextColor(this.f9378ill.getResources().getColor(2131099939));
            this.f9375LlIl.setBackgroundResource(R$drawable.button_green_5_night);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9378ill;
        if (activity == null || activity.isDestroyed() || this.f9378ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public CommentParagraphDialog(Activity activity, ChapterBean chapterBean, Paragraph paragraph, i1 i1Var) {
        super(activity);
        this.f28045i1 = true;
        this.f9377ili11 = new Handler();
        this.f9378ill = activity;
        this.f9380li11 = chapterBean;
        this.f28046iIilII1 = paragraph;
        this.f9376iI1iI = i1Var;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final /* synthetic */ void m7976ILl(View view) {
        sendComment();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (com.lxj.xpopup.util.lLi1LL.m7380lIiI(getContext()) * 0.9f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (com.lxj.xpopup.util.lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // p131iI1II.lLi1LL
    public void onCreated(BasePopupView basePopupView) {
        super.onCreate();
        if (this.f9380li11 != null && this.f28046iIilII1 != null) {
            this.f9371I1L11L = findViewById(R$id.v_line);
            this.f9381 = (TextView) findViewById(R$id.tv_paragraph_content);
            this.f9374L11 = (TextView) findViewById(R$id.tv_user_protocol);
            this.f9372IIiI = (RelativeLayout) findViewById(R$id.rl_root);
            this.f9379lliiI1 = (RelativeLayout) findViewById(R$id.rl_comment);
            this.f9375LlIl = (TextView) findViewById(R$id.tv_send);
            this.f28044LLL = (EditText) findViewById(R$id.et_comment_content);
            this.f9373ILLIi = (ImageView) findViewById(R$id.iv_edit);
            String strTrim = this.f28046iIilII1.getParagraphContent().replace((char) 12288, ' ').trim();
            this.f9381.setText(((Object) getResources().getText(R$string.original)) + ":" + strTrim);
            this.f9377ili11.postDelayed(new Runnable() { // from class: com.novelah.page.read.commentAndErrorDialog.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9415ill.m7977lIiI();
                }
            }, 10L);
            if (ReadSettingUtil.INSTANCE.isDay()) {
                this.f9372IIiI.setBackgroundColor(this.f9378ill.getResources().getColor(2131101285));
                this.f9374L11.setTextColor(this.f9378ill.getResources().getColor(2131099924));
                this.f9381.setTextColor(this.f9378ill.getResources().getColor(2131099813));
                this.f9379lliiI1.setBackgroundResource(R$drawable.bg_search);
                this.f28044LLL.setHighlightColor(this.f9378ill.getResources().getColor(2131100005));
                this.f9371I1L11L.setBackgroundColor(this.f9378ill.getResources().getColor(2131100076));
                this.f9373ILLIi.setImageResource(R$drawable.icon_comment_edit);
            } else {
                this.f9372IIiI.setBackgroundColor(this.f9378ill.getResources().getColor(2131099889));
                this.f9374L11.setTextColor(this.f9378ill.getResources().getColor(2131099813));
                this.f9381.setTextColor(this.f9378ill.getResources().getColor(2131099924));
                this.f9379lliiI1.setBackgroundResource(R$drawable.bg_search_night);
                this.f28044LLL.setHighlightColor(this.f9378ill.getResources().getColor(2131100069));
                this.f28044LLL.setTextColor(this.f9378ill.getResources().getColor(R$color.colorD4D4D4));
                this.f9371I1L11L.setBackgroundColor(this.f9378ill.getResources().getColor(R$color.color333333));
                this.f9373ILLIi.setImageResource(R$drawable.icon_comment_edit_night);
            }
            if (this.f28046iIilII1.getLastComment() != null && !this.f28046iIilII1.getLastComment().trim().isEmpty()) {
                this.f28044LLL.setText(this.f28046iIilII1.getLastComment());
                EditText editText = this.f28044LLL;
                editText.setSelection(editText.getText().toString().length());
            }
            this.f9375LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.I丨iL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9398ill.m7976ILl(view);
                }
            });
            this.f28044LLL.addTextChangedListener(new IL1Iii());
            TextView textView = this.f9374L11;
            p251l.I1I i1i = new p251l.I1I(getContext(), new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.L丨1丨1丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9409ill.Lil(view);
                }
            });
            AppUtils appUtils = AppUtils.INSTANCE;
            com.novelah.util.LLL.m8530IL(textView, i1i, appUtils.getString(getContext(), R$string.note_please_follow), appUtils.getString(getContext(), R$string.community_policy_word));
            setSendColor();
            return;
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
