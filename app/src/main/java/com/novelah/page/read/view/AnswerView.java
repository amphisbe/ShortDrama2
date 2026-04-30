package com.novelah.page.read.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.SaveChapterQuestionAnswerReq;
import com.novelah.net.response.AnswerItem;
import com.novelah.net.response.AnswerResponse;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.view.AnswerAdapter;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.AnswerRewardDialog;
import com.ruite.ad.utils.SPUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class AnswerView extends RelativeLayout implements LifecycleOwner {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public TextView f9525I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f9526IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public View f9527ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public AnswerAdapter f9528L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public RelativeLayout f9529LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28091LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f9530LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ImageView f28092i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public TextView f9531iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f28093iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public RelativeLayout f9532ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LifecycleRegistry f9533ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f9534lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public LinearLayout f9535li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public RecyclerView f9536;

    public class IL1Iii implements AnswerAdapter.ILil {
        public IL1Iii() {
        }

        public final /* synthetic */ void I1I(AnswerResponse answerResponse) {
            if (answerResponse == null) {
                return;
            }
            AnswerView answerView = AnswerView.this;
            answerResponse.count = answerView.f28093iIilII1;
            AnswerRewardDialog.INSTANCE.showBaseRewardDialog(answerView.getContext(), true, false, false, AnswerView.this.f9526IIiI, answerResponse);
        }

        @Override // com.novelah.page.read.view.AnswerAdapter.ILil
        public void IL1Iii(AnswerItem answerItem) {
            if (LoginUtil.INSTANCE.isLogin(AnswerView.this.getContext())) {
                SPUtils.putLong(MainConstant.ANSWER_TIME, Long.valueOf(System.currentTimeMillis()));
                for (AnswerItem answerItem2 : AnswerView.this.f9530LlIl) {
                    answerItem2.select = false;
                    answerItem2.click = false;
                }
                answerItem.select = true;
                AnswerView.this.f9528L11.notifyDataSetChanged();
                JavaToKotlinNet.INSTANCE.saveChapterQuestionAnswer(new SaveChapterQuestionAnswerReq(AnswerView.this.f9534lliiI1, AnswerView.this.f28091LLL, AnswerView.this.f9526IIiI, answerItem.answerId, answerItem.rightAnswer), new J2KCallBackWithT() { // from class: com.novelah.page.read.view.ILil
                    @Override // com.novelah.net.J2KCallBackWithT
                    public final void backT(Object obj) {
                        this.f28104IL1Iii.I1I((AnswerResponse) obj);
                    }
                });
            }
        }
    }

    public AnswerView(Context context) {
        super(context);
        this.f9533ill = new LifecycleRegistry(this);
        this.f9530LlIl = new ArrayList();
        this.f28093iIilII1 = 0;
        m8046iILLL1();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8049L11I(p168lilIL.ILil iLil) {
        try {
            this.f28093iIilII1 = 1;
            if (iLil.f31387IL1Iii == this.f9526IIiI) {
                for (AnswerItem answerItem : this.f9530LlIl) {
                    answerItem.select = false;
                    answerItem.click = true;
                }
                this.f9528L11.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m8048IiL() {
        p2691lIii.IL1Iii.ILil(BusKeyKt.AnswerReLifeEvent, p168lilIL.ILil.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.view.IL1Iii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28102IL1Iii.m8049L11I((p168lilIL.ILil) obj);
            }
        });
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f9533ill;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m8050il(String str, String str2, int i, String str3, List list, int i2) {
        this.f9526IIiI = i;
        this.f9534lliiI1 = str;
        this.f28091LLL = str2;
        if (AbstractC3165ILl.IL1Iii(list)) {
            list = new ArrayList();
        }
        this.f9530LlIl.clear();
        this.f9530LlIl.addAll(list);
        AnswerAdapter answerAdapter = this.f9528L11;
        if (answerAdapter != null) {
            answerAdapter.notifyDataSetChanged();
        }
        TextView textView = this.f9531iI1iI;
        if (textView != null) {
            textView.setText(str3 + "");
        }
        TextView textView2 = this.f9525I1L11L;
        if (textView2 != null) {
            textView2.setText(getContext().getString(R$string.correct_answer_points, i2 + ""));
        }
        try {
            if (ReadSettingUtil.INSTANCE.isDay()) {
                this.f9532ili11.setBackgroundResource(2131230945);
                this.f9529LIl.setBackgroundResource(2131230933);
                this.f28092i1.setImageResource(R$drawable.ic_answer_white);
                this.f9531iI1iI.setTextColor(getContext().getResources().getColor(2131099728));
                this.f9525I1L11L.setTextColor(getContext().getResources().getColor(2131101285));
                return;
            }
            this.f9532ili11.setBackgroundResource(2131230946);
            this.f9529LIl.setBackgroundResource(2131230940);
            this.f9531iI1iI.setTextColor(getContext().getResources().getColor(2131099903));
            this.f9525I1L11L.setTextColor(getContext().getResources().getColor(2131099911));
            this.f28092i1.setImageResource(R$drawable.ic_answer_white_night);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    private void m8046iILLL1() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_answer, this);
        this.f9536 = (RecyclerView) viewInflate.findViewById(R$id.recycler_view);
        this.f9527ILLIi = viewInflate.findViewById(R$id.view);
        this.f9535li11 = (LinearLayout) viewInflate.findViewById(R$id.f28221ll);
        this.f9536.setLayoutManager(new LinearLayoutManager(getContext()));
        AnswerAdapter answerAdapter = new AnswerAdapter(this.f9530LlIl, new IL1Iii());
        this.f9528L11 = answerAdapter;
        this.f9536.setAdapter(answerAdapter);
        this.f9531iI1iI = (TextView) findViewById(R$id.tv_title);
        this.f9525I1L11L = (TextView) findViewById(R$id.tv_top);
        this.f28092i1 = (ImageView) findViewById(R$id.iv_gold);
        this.f9532ili11 = (RelativeLayout) findViewById(R$id.rl_top);
        this.f9529LIl = (RelativeLayout) findViewById(R$id.rl_answer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9533ill.setCurrentState(Lifecycle.State.CREATED);
        m8048IiL();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9533ill.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public AnswerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9533ill = new LifecycleRegistry(this);
        this.f9530LlIl = new ArrayList();
        this.f28093iIilII1 = 0;
        m8046iILLL1();
    }

    public AnswerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9533ill = new LifecycleRegistry(this);
        this.f9530LlIl = new ArrayList();
        this.f28093iIilII1 = 0;
        m8046iILLL1();
    }
}
