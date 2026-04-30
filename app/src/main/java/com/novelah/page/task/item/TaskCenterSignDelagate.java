package com.novelah.page.task.item;

import LLl.C1267il;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.CountDownTimer;
import android.text.Html;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.base.BaseFragment;
import com.novelah.adapter.BaseRecyclerAdapter;
import com.novelah.key.LiveDataConst;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.SignInListResponse;
import com.novelah.net.response.SignInSuccessfullyResponse;
import com.novelah.page.task.TaskCenterItem;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.ruite.ad.GoogleADConstant;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p072L1ILII.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TaskCenterSignDelagate implements IL1Iii, LifecycleEventObserver {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public AnimatorSet f9908I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public List f9909IIiI = new ArrayList();

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public CountDownTimer f9910ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public SignInListResponse f9911L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ObjectAnimator f28185LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public BaseRecyclerAdapter f9912LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ObjectAnimator f9913iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9914ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public BaseFragment f9915lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LifecycleOwner f9916;

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_signin_layout2;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8272lIiI(TextView textView, TextView textView2, TextView textView3, ImageView imageView, AppCompatTextView appCompatTextView, View view, RelativeLayout relativeLayout, C1267il c1267il, Object obj) {
        if (obj != null && (obj instanceof SignInListResponse)) {
            SignInListResponse signInListResponse = (SignInListResponse) obj;
            this.f9911L11 = signInListResponse;
            textView.setText(signInListResponse.balanceGold);
            List<String> list = this.f9911L11.signInList;
            long j = 0;
            if (list != null && list.size() > 0) {
                Iterator<String> it = this.f9911L11.signInList.iterator();
                while (it.hasNext()) {
                    try {
                        j += Long.parseLong(it.next());
                    } catch (Exception unused) {
                    }
                }
            }
            String str = "<strong><font color='#FCA600' >" + this.f9911L11.continuousCumulateDays + "</font></strong>";
            textView2.setText(Html.fromHtml(this.f9914ill.getString(R$string.continuous_sign_coins, "<strong><font color='#FCA600' >" + j + "</font></strong>")));
            textView3.setText(Html.fromHtml(this.f9914ill.getString(R$string.checked_in_days, str)));
            if (this.f9911L11.signInToday == 0) {
                AnimatorSet animatorSet = this.f9908I1L11L;
                if (animatorSet != null) {
                    animatorSet.start();
                }
                imageView.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) appCompatTextView.getLayoutParams();
                layoutParams.addRule(1, R$id.iv_ad);
                layoutParams.removeRule(13);
                appCompatTextView.setLayoutParams(layoutParams);
                appCompatTextView.setText(this.f9914ill.getString(R$string.coins_for_today_sign_in));
                view.setVisibility(8);
                relativeLayout.setBackground(ContextCompat.getDrawable(this.f9914ill, R$drawable.bg_taskcenter_check));
            } else {
                AnimatorSet animatorSet2 = this.f9908I1L11L;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                imageView.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) appCompatTextView.getLayoutParams();
                layoutParams2.removeRule(1);
                layoutParams2.addRule(13);
                appCompatTextView.setLayoutParams(layoutParams2);
                appCompatTextView.setText(this.f9914ill.getString(R$string.get_coins_free_tomorrow, this.f9911L11.tomorrowReward));
                view.setVisibility(8);
                relativeLayout.setBackground(ContextCompat.getDrawable(this.f9914ill, R$drawable.bg_taskcenter_check_gary));
            }
            this.f9909IIiI.clear();
            List<String> list2 = this.f9911L11.signInList;
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            this.f9909IIiI.addAll(this.f9911L11.signInList);
            c1267il.m2288lLi1LL(this.f9911L11);
            this.f9912LlIl.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public /* synthetic */ void m8267Ll1(View view) {
        SignInListResponse signInListResponse = this.f9911L11;
        if (signInListResponse == null || signInListResponse.signInToday == 1 || AbstractC3169il.I1I(view.getId())) {
            return;
        }
        LoginUtil.INSTANCE.isLogin(this.f9914ill);
        LlLI1();
    }

    public final /* synthetic */ void Lil(SignInSuccessfullyResponse signInSuccessfullyResponse) {
        this.f9915lliiI1.dismissLoading();
        if (signInSuccessfullyResponse == null) {
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterClickSignInSuccess.name()).I1I(signInSuccessfullyResponse);
    }

    public final void LlLI1() {
        AdRewardLoadingDialog.INSTANCE.showDialong(this.f9914ill, GoogleADConstant.ACTIVE_CHECK_IN, true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: LLl.LL1IL
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                this.f22794IL1Iii.m8270ILl(z);
            }
        });
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m8273llL1ii() {
        this.f9915lliiI1.showLoading();
        JavaToKotlinNet.INSTANCE.signIn(new J2KCallBackWithT() { // from class: LLl.L11丨丨丨1
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f22783IL1Iii.Lil((SignInSuccessfullyResponse) obj);
            }
        });
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean IL1Iii(TaskCenterItem taskCenterItem, int i) {
        return taskCenterItem.taskItemType == 1;
    }

    public TaskCenterSignDelagate(Activity activity, LifecycleOwner lifecycleOwner, BaseFragment baseFragment) {
        this.f9914ill = activity;
        this.f9916 = lifecycleOwner;
        this.f9915lliiI1 = baseFragment;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ILL(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        LoginUtil.INSTANCE.isLogin(this.f9914ill);
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterClickMyGold.name()).I1I(null);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final /* synthetic */ void m8270ILl(boolean z) {
        m8273llL1ii();
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, TaskCenterItem taskCenterItem, int i) {
        RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.ll_my_gold);
        final RelativeLayout relativeLayout2 = (RelativeLayout) viewHolder.getView(R$id.rl_btn);
        final TextView textView = (TextView) viewHolder.getView(R$id.tv_my_gold);
        final ImageView imageView = (ImageView) viewHolder.getView(R$id.iv_ad);
        final TextView textView2 = (TextView) viewHolder.getView(R$id.tv_check_gold);
        final TextView textView3 = (TextView) viewHolder.getView(R$id.tv_check_day);
        RecyclerView recyclerView = (RecyclerView) viewHolder.getView(R$id.rv_check_list);
        final View view = viewHolder.getView(R$id.view_red_dot);
        final AppCompatTextView appCompatTextView = (AppCompatTextView) viewHolder.getView(R$id.tv_check);
        if (this.f28185LLL == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout2, (Property<RelativeLayout, Float>) View.SCALE_X, 1.0f, 0.9f);
            this.f28185LLL = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setRepeatCount(-1);
            this.f28185LLL.setRepeatMode(2);
        }
        if (this.f9913iI1iI == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout2, (Property<RelativeLayout, Float>) View.SCALE_Y, 1.0f, 0.9f);
            this.f9913iI1iI = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setRepeatMode(2);
            this.f9913iI1iI.setRepeatCount(-1);
        }
        if (this.f9908I1L11L == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f9908I1L11L = animatorSet;
            animatorSet.setDuration(750L);
            this.f9908I1L11L.play(this.f28185LLL).with(this.f9913iI1iI);
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: LLl.丨丨丨1丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f1665ill.ILL(view2);
            }
        });
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: LLl.L丨lLLL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f1602ill.m8267Ll1(view2);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f9914ill, 0, false));
        this.f9912LlIl = new BaseRecyclerAdapter(this.f9914ill, this.f9909IIiI);
        final C1267il c1267il = new C1267il(this.f9914ill, this.f9909IIiI, this.f9911L11);
        this.f9912LlIl.addItemViewDelegate(c1267il);
        recyclerView.setAdapter(this.f9912LlIl);
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterSignIn.name()).mo15763IL(this.f9916, new Observer() { // from class: LLl.lI丨II
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22813IL1Iii.m8272lIiI(textView, textView2, textView3, imageView, appCompatTextView, view, relativeLayout2, c1267il, obj);
            }
        });
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.getTargetState() == Lifecycle.State.DESTROYED) {
            ObjectAnimator objectAnimator = this.f28185LLL;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.f28185LLL = null;
            }
            ObjectAnimator objectAnimator2 = this.f9913iI1iI;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
                this.f9913iI1iI = null;
            }
            AnimatorSet animatorSet = this.f9908I1L11L;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f9908I1L11L = null;
            }
            CountDownTimer countDownTimer = this.f9910ILLIi;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            BaseFragment baseFragment = this.f9915lliiI1;
            if (baseFragment != null) {
                baseFragment.dismissLoading();
            }
        }
        if (event.getTargetState() == Lifecycle.State.CREATED) {
            CountDownTimer countDownTimer2 = this.f9910ILLIi;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
            }
            BaseFragment baseFragment2 = this.f9915lliiI1;
            if (baseFragment2 != null) {
                baseFragment2.dismissLoading();
            }
        }
    }
}
