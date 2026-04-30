package com.novelah.widget.dialog;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.page.myComment.entity.MyChapterComment;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class BottomDeleteCommentDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f13362IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13363L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28972LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p183lll.IL1Iii f13364LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f13365iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13366ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public MyChapterComment f13367lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13368;

    public class IL1Iii implements J2KCallBack {
        public IL1Iii() {
        }

        @Override // com.novelah.net.J2KCallBack
        public void backT(Object obj) {
            if (obj != null && (obj instanceof Boolean)) {
                ILLIi.ILil(BottomDeleteCommentDialog.this.f13366ill, R$string.delete_success);
                BottomDeleteCommentDialog.this.dismiss();
                BottomDeleteCommentDialog.this.f13364LlIl.IL1Iii();
            }
        }
    }

    public BottomDeleteCommentDialog(Activity activity, String str, String str2, p183lll.IL1Iii iL1Iii) {
        super(activity);
        this.f13366ill = activity;
        this.f13368 = str;
        this.f13363L11 = str2;
        this.f13364LlIl = iL1Iii;
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_delete_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public /* synthetic */ void m8662llL1ii(View view) {
        if (!this.f13362IIiI) {
            m8665lIiI(this.f13363L11, this.f13368);
        } else if (this.f13367lliiI1 != null) {
            m8664ILl(this.f13367lliiI1.novelId + "", this.f13367lliiI1.chapterId + "", this.f13367lliiI1.paragraphId, this.f13367lliiI1.getCommendId() + "");
        } else {
            m8664ILl(this.f13368, this.f28972LLL, this.f13365iI1iI, this.f13363L11);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m8664ILl(String str, String str2, String str3, String str4) {
        JavaToKotlinNet.INSTANCE.deleteNovelParagraphComment(str, str2, str3, str4, new IL1Iii());
    }

    public final /* synthetic */ void Lil(Object obj) {
        if (obj == null) {
            return;
        }
        ILLIi.ILil(this.f13366ill, R$string.delete_success);
        dismiss();
        this.f13364LlIl.IL1Iii();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m8665lIiI(String str, String str2) {
        JavaToKotlinNet.INSTANCE.deleteBookComment(this.f13363L11, str2, new J2KCallBack() { // from class: com.novelah.widget.dialog.L11丨丨丨1
            @Override // com.novelah.net.J2KCallBack
            public final void backT(Object obj) {
                this.f29007IL1Iii.Lil(obj);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13366ill;
        if (activity == null || activity.isDestroyed() || this.f13366ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void LlLI1(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_comment_delete);
        ((TextView) findViewById(R$id.tv_cancel_dialog)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.lI丨II
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13636ill.LlLI1(view);
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LL1IL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13500ill.m8662llL1ii(view);
            }
        });
    }

    public BottomDeleteCommentDialog(Activity activity, MyChapterComment myChapterComment, boolean z, p183lll.IL1Iii iL1Iii) {
        super(activity);
        this.f13366ill = activity;
        this.f13367lliiI1 = myChapterComment;
        this.f13364LlIl = iL1Iii;
        this.f13362IIiI = z;
    }
}
