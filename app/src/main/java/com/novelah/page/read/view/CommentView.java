package com.novelah.page.read.view;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.SaveNovelTranslateScoreReq;
import com.novelah.net.response.AnswerItem;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.view.CommentAdapter;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.RewardPointDialog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class CommentView extends RelativeLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public LinearLayout f9566I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f9567IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f9568ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f9569L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f28100LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f9570LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public View f9571iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RecyclerView f9572ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9573lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f9574li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public CommentAdapter f9575;

    public class IL1Iii implements CommentAdapter.ILil {
        public IL1Iii() {
        }

        public final /* synthetic */ void I1I(Object obj) {
            if (CommentView.this.getContext() instanceof Activity) {
                new IL1Iii.C0067IL1Iii(CommentView.this.getContext()).ILil(new RewardPointDialog((Activity) CommentView.this.getContext(), CommentView.this.f9574li11 + "")).show();
                ILLIi.m8522lLi1LL(CommentView.this.getContext(), R$string.thank_your_support);
            }
        }

        @Override // com.novelah.page.read.view.CommentAdapter.ILil
        public void IL1Iii(AnswerItem answerItem) {
            if (LoginUtil.INSTANCE.isLogin(CommentView.this.getContext())) {
                for (AnswerItem answerItem2 : CommentView.this.f9569L11) {
                    answerItem2.select = false;
                    answerItem2.click = false;
                }
                answerItem.select = true;
                CommentView.this.f9575.notifyDataSetChanged();
                JavaToKotlinNet.INSTANCE.saveNovelTranslateScore(new SaveNovelTranslateScoreReq(CommentView.this.f9570LlIl, CommentView.this.f9567IIiI, answerItem.score, CommentView.this.f9568ILLIi), new J2KCallBack() { // from class: com.novelah.page.read.view.ILL
                    @Override // com.novelah.net.J2KCallBack
                    public final void backT(Object obj) {
                        this.f28103IL1Iii.I1I(obj);
                    }
                });
            }
        }
    }

    public CommentView(Context context) {
        super(context);
        this.f9569L11 = new ArrayList();
        m8066iILLL1();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m8065IiL(String str, String str2, String str3, int i, int i2, List list) {
        this.f9570LlIl = str;
        this.f9567IIiI = str2;
        this.f9568ILLIi = i2;
        this.f9574li11 = i;
        if (AbstractC3165ILl.IL1Iii(list)) {
            list = new ArrayList();
        }
        this.f9569L11.clear();
        this.f9569L11.addAll(list);
        CommentAdapter commentAdapter = this.f9575;
        if (commentAdapter != null) {
            commentAdapter.notifyDataSetChanged();
        }
        TextView textView = this.f9573lliiI1;
        if (textView != null) {
            textView.setText(str3 + "");
        }
        TextView textView2 = this.f28100LLL;
        if (textView2 != null) {
            textView2.setText(getContext().getString(R$string.rating_points, i + ""));
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m8066iILLL1() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_answer, this);
        this.f9572ill = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
        this.f9571iI1iI = viewInflate.findViewById(R$id.view);
        this.f9566I1L11L = (LinearLayout) viewInflate.findViewById(R$id.f28221ll);
        this.f9572ill.setLayoutManager(new LinearLayoutManager(getContext()));
        CommentAdapter commentAdapter = new CommentAdapter(this.f9569L11, new IL1Iii());
        this.f9575 = commentAdapter;
        this.f9572ill.setAdapter(commentAdapter);
        this.f9573lliiI1 = (TextView) findViewById(R$id.tv_title);
        this.f28100LLL = (TextView) findViewById(R$id.tv_top);
        ImageView imageView = (ImageView) findViewById(R$id.iv_gold);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_top);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R$id.rl_answer);
        if (ReadSettingUtil.INSTANCE.isDay()) {
            relativeLayout.setBackgroundResource(2131230945);
            relativeLayout2.setBackgroundResource(2131230933);
            imageView.setImageResource(R$drawable.ic_answer_white);
            this.f9573lliiI1.setTextColor(getContext().getResources().getColor(2131099728));
            this.f28100LLL.setTextColor(getContext().getResources().getColor(2131101285));
            return;
        }
        relativeLayout.setBackgroundResource(2131230946);
        relativeLayout2.setBackgroundResource(2131230940);
        this.f9573lliiI1.setTextColor(getContext().getResources().getColor(2131099903));
        this.f28100LLL.setTextColor(getContext().getResources().getColor(2131099911));
        imageView.setImageResource(R$drawable.ic_answer_white_night);
    }

    public CommentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9569L11 = new ArrayList();
        m8066iILLL1();
    }

    public CommentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9569L11 = new ArrayList();
        m8066iILLL1();
    }
}
