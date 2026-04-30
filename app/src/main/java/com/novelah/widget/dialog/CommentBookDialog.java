package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.KeyboardUtils;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.UploadCommentResp;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;
import com.novelah.widget.MyRatingBar;
import com.ruite.ad.utils.SPUtils;
import p131iI1II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class CommentBookDialog extends BaseBottomPopupView implements View.OnClickListener, lLi1LL {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public iIl1il f13378I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f13379IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f13380ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageButton f13381L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public MyRatingBar f28974LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f13382LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f28975i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public EditText f13383iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f28976iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public Handler f13384ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13385ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f13386lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f13387li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f13388;

    public class I1I implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public I1I() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if ((CommentBookDialog.this.f13383iI1iI.getText().toString().trim().length() > SPUtils.getInt("commend_send_chat_min_word_limit", 5) || CommentBookDialog.this.f13383iI1iI.getText().toString().trim().isEmpty()) && CommentBookDialog.this.m8674lIlii()) {
                CommentBookDialog.this.f13382LlIl.setTextColor(CommentBookDialog.this.f13385ill.getResources().getColor(2131099875));
            } else {
                CommentBookDialog.this.f13382LlIl.setTextColor(CommentBookDialog.this.f13385ill.getResources().getColor(2131099822));
            }
            if (CommentBookDialog.this.f13383iI1iI.getText().toString().trim().length() > 500) {
                CommentBookDialog.this.f13383iI1iI.setText(editable.toString().substring(0, 500));
                CommentBookDialog.this.f13383iI1iI.setSelection(500);
                return;
            }
            CommentBookDialog.this.f13386lliiI1.setText(CommentBookDialog.this.f13383iI1iI.getText().toString().trim().length() + "/ 500");
        }
    }

    public class IL1Iii implements p183lll.ILil {
        public IL1Iii() {
        }

        @Override // p183lll.ILil
        public void dismiss() {
            KeyboardUtils.I1I(CommentBookDialog.this.f13383iI1iI);
            CommentBookDialog.this.dismiss();
        }

        @Override // p183lll.ILil
        public void nothing() {
            KeyboardUtils.m7355lLi1LL(CommentBookDialog.this.f13383iI1iI);
        }
    }

    public class ILil implements p183lll.ILil {
        public ILil() {
        }

        @Override // p183lll.ILil
        public void dismiss() {
            CommentBookDialog commentBookDialog = CommentBookDialog.this;
            commentBookDialog.m8675lL(commentBookDialog.f13387li11, CommentBookDialog.this.f13383iI1iI.getText().toString().trim(), CommentBookDialog.this.f13379IIiI.getText().toString());
        }

        @Override // p183lll.ILil
        public void nothing() {
            KeyboardUtils.m7355lLi1LL(CommentBookDialog.this.f13383iI1iI);
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.CommentBookDialog$I丨L, reason: invalid class name */
    public class IL implements p183lll.ILil {
        public IL() {
        }

        @Override // p183lll.ILil
        public void dismiss() {
            KeyboardUtils.I1I(CommentBookDialog.this.f13383iI1iI);
            CommentBookDialog.this.dismiss();
        }

        @Override // p183lll.ILil
        public void nothing() {
            KeyboardUtils.m7355lLi1LL(CommentBookDialog.this.f13383iI1iI);
        }
    }

    @Override // p131iI1II.lLi1LL
    public void beforeShow(BasePopupView basePopupView) {
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_comment_book;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362381) {
            if (!m8674lIlii() || this.f28976iIilII1 == 0) {
                KeyboardUtils.I1I(this.f13383iI1iI);
                dismiss();
                return;
            } else {
                KeyboardUtils.I1I(this.f13383iI1iI);
                new IL1Iii.C0067IL1Iii(this.f13385ill).ILil(new CommentBackDialog(this.f13385ill, new IL1Iii())).show();
                return;
            }
        }
        if (id != 2131364682) {
            return;
        }
        if (this.f13383iI1iI.getText().toString().trim().length() <= SPUtils.getInt("commend_send_chat_min_word_limit", 5) && this.f13383iI1iI.getText().toString().trim().length() != 0) {
            ILLIi.I1I(this.f13385ill, String.format(getResources().getString(R$string.comment_min_words, SPUtils.getInt("commend_send_chat_min_word_limit", 5) + ""), new Object[0]));
            return;
        }
        if (this.f28976iIilII1 == 0) {
            m8675lL(this.f13387li11, this.f13383iI1iI.getText().toString().trim(), this.f13379IIiI.getText().toString());
        } else if (m8674lIlii()) {
            KeyboardUtils.I1I(this.f13383iI1iI);
            new IL1Iii.C0067IL1Iii(this.f13385ill).ILil(new CommentCoverDialog(this.f13385ill, new ILil())).show();
        }
    }

    @Override // p131iI1II.lLi1LL
    public void onClickOutside(BasePopupView basePopupView) {
    }

    @Override // p131iI1II.lLi1LL
    public void onDrag(BasePopupView basePopupView, int i, float f, boolean z) {
    }

    @Override // p131iI1II.lLi1LL
    public void onKeyBoardStateChanged(BasePopupView basePopupView, int i) {
    }

    @Override // p131iI1II.lLi1LL
    public void onShow(BasePopupView basePopupView) {
    }

    public final /* synthetic */ void I11li1(Object obj) {
        if (obj == null) {
            dismiss();
            return;
        }
        if (obj instanceof UploadCommentResp) {
            UploadCommentResp uploadCommentResp = (UploadCommentResp) obj;
            int commentForbidden = uploadCommentResp.getCommentForbidden();
            if (commentForbidden == 1) {
                long commentForbiddenTime = uploadCommentResp.getCommentForbiddenTime();
                new IL1Iii.C0067IL1Iii(this.f13385ill).ILil(new BeingBannedDialog(this.f13385ill, uploadCommentResp.getCommentForbidden() + "", commentForbiddenTime)).show();
                return;
            }
            if (commentForbidden != 2) {
                ILLIi.ILil(this.f13385ill, R$string.comment_success);
                KeyboardUtils.I1I(this.f13383iI1iI);
                this.f13378I1L11L.add((int) Double.parseDouble(this.f13379IIiI.getText().toString()));
                this.f28975i1 = true;
                dismiss();
                return;
            }
            new IL1Iii.C0067IL1Iii(this.f13385ill).ILil(new BeingBannedDialog(this.f13385ill, uploadCommentResp.getCommentForbidden() + "", uploadCommentResp.getCommentForbiddenTime())).show();
        }
    }

    @Override // p131iI1II.lLi1LL
    public void beforeDismiss(BasePopupView basePopupView) {
        KeyboardUtils.I1I(this.f13383iI1iI);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void doAfterDismiss() {
        KeyboardUtils.I1I(this.f13383iI1iI);
        super.doAfterDismiss();
    }

    public final /* synthetic */ void iIi1(MyRatingBar myRatingBar, float f) {
        this.f13379IIiI.setText(((int) f) + ".0");
        if ((this.f13383iI1iI.getText().toString().trim().length() > 5 || this.f13383iI1iI.getText().toString().trim().isEmpty()) && m8674lIlii()) {
            this.f13382LlIl.setTextColor(this.f13385ill.getResources().getColor(2131099875));
        } else {
            this.f13382LlIl.setTextColor(this.f13385ill.getResources().getColor(2131099822));
        }
    }

    public final /* synthetic */ void iIlLiL() {
        KeyboardUtils.m7355lLi1LL(this.f13383iI1iI);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m8674lIlii() {
        return (this.f13380ILLIi.equals(this.f13383iI1iI.getText().toString().trim()) && this.f28976iIilII1 == ((int) Double.parseDouble(this.f13379IIiI.getText().toString())) && this.f28976iIilII1 != 0) ? false : true;
    }

    @Override // p131iI1II.lLi1LL
    public void onDismiss(BasePopupView basePopupView) {
        KeyboardUtils.I1I(this.f13383iI1iI);
        if (!this.f28975i1) {
            this.f13378I1L11L.justClose();
        }
        super.onDismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13385ill;
        if (activity == null || activity.isDestroyed() || this.f13385ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m8675lL(String str, String str2, String str3) {
        String str4 = ((int) Double.parseDouble(str3)) + "";
        KeyboardUtils.I1I(this.f13383iI1iI);
        JavaToKotlinNet.INSTANCE.saveNovelComment(str, str2, str4, new J2KCallBack() { // from class: com.novelah.widget.dialog.l1IIi1丨
            @Override // com.novelah.net.J2KCallBack
            public final void backT(Object obj) {
                this.f29025IL1Iii.I11li1(obj);
            }
        });
    }

    public CommentBookDialog(Activity activity, int i, String str, String str2, int i2, iIl1il iil1il) {
        super(activity);
        this.f13384ili11 = new Handler();
        this.f13385ill = activity;
        this.f13388 = i;
        if (i == 0) {
            this.f13388 = 1;
        }
        this.f13378I1L11L = iil1il;
        this.f13380ILLIi = str;
        this.f13387li11 = str2;
        this.f28976iIilII1 = i2;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (com.lxj.xpopup.util.lLi1LL.m7380lIiI(getContext()) * 0.9f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (com.lxj.xpopup.util.lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // p131iI1II.lLi1LL
    public boolean onBackPressed(BasePopupView basePopupView) {
        if (m8674lIlii() && this.f28976iIilII1 != 0) {
            KeyboardUtils.I1I(this.f13383iI1iI);
            new IL1Iii.C0067IL1Iii(this.f13385ill).ILil(new CommentBackDialog(this.f13385ill, new IL())).show();
            return true;
        }
        return false;
    }

    @Override // p131iI1II.lLi1LL
    public void onCreated(BasePopupView basePopupView) {
        super.onCreate();
        this.f13381L11 = (ImageButton) findViewById(R$id.ibt_close);
        this.f13382LlIl = (TextView) findViewById(R$id.tv_publish);
        this.f13379IIiI = (TextView) findViewById(R$id.tv_point);
        this.f13386lliiI1 = (TextView) findViewById(R$id.tv_edit_limit);
        this.f28974LLL = (MyRatingBar) findViewById(R$id.star_bar);
        this.f13383iI1iI = (EditText) findViewById(R$id.edit_comment);
        this.f13379IIiI.setText(this.f13388 + ".0");
        this.f28974LLL.setStar((float) this.f13388);
        this.f28974LLL.setOnRatingChangeListener(new MyRatingBar.IL1Iii() { // from class: com.novelah.widget.dialog.丨丨
            @Override // com.novelah.widget.MyRatingBar.IL1Iii
            public final void IL1Iii(MyRatingBar myRatingBar, float f) {
                this.f29040IL1Iii.iIi1(myRatingBar, f);
            }
        });
        this.f13381L11.setOnClickListener(this);
        this.f13382LlIl.setOnClickListener(this);
        if (this.f28976iIilII1 != this.f13388) {
            this.f13382LlIl.setTextColor(getResources().getColor(2131099875));
        } else {
            this.f13382LlIl.setTextColor(getResources().getColor(2131099822));
        }
        this.f13383iI1iI.addTextChangedListener(new I1I());
        this.f13384ili11.postDelayed(new Runnable() { // from class: com.novelah.widget.dialog.llI
            @Override // java.lang.Runnable
            public final void run() {
                this.f13641ill.iIlLiL();
            }
        }, 10L);
        if (!this.f13380ILLIi.trim().isEmpty()) {
            this.f13383iI1iI.setText(this.f13380ILLIi);
            EditText editText = this.f13383iI1iI;
            editText.setSelection(editText.getText().toString().length());
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
