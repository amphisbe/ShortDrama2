package com.novelah.page.task.ui;

import LlIILI.IL1Iii;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.utils.ILL;
import com.example.mvvm.utils.Lil;
import com.novelah.App;
import com.novelah.key.LiveDataConst;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.page.task.TaskCenterFragment;
import com.novelah.page.task.net.GetIncentiveGoldResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityTaskBinding;
import com.novelah.util.ILLIi;
import com.novelah.util.LL1IL;
import com.novelah.util.LoginUtil;
import com.novelah.util.iI1iI;
import com.novelah.util.l1IIi1;
import com.novelah.widget.dialog.AdNotAvailableDialog;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.AdViewRewardSuccessDialog;
import com.novelah.widget.dialog.BaseRewardDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.reward.RewardADConstant;
import com.ruite.ad.reward.RewardAdUtil;
import com.smartdigimkt.q0.b;
import com.thinkup.core.common.om.n;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class TaskActivity extends BaseActivity<ActivityTaskBinding> {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public LL1IL f9933IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f9934ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public iI1iI f9935L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f28190LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f9936LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public AdRewardLoadingDialog.RewardAdDismiss f9937iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RelativeLayout f9938ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public GetAppTaskStateResponse f9939lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f9940li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f9941;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ArrayList f9932I1L11L = new ArrayList();

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Handler f28192iIilII1 = new Handler();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f28191i1 = "0";

    public class IL1Iii implements LL1IL.IL1Iii {
        public IL1Iii() {
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void finish() {
            if (TaskActivity.this.f9939lliiI1 != null) {
                TaskActivity.this.f9941.setText("+" + TaskActivity.this.f9939lliiI1.getAdcolonyGold());
            }
            TaskActivity.this.f9936LlIl = true;
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void everySecond(long j) {
            String str;
            if (j < 60000) {
                long j2 = (j % 60000) / 1000;
                if (j2 < 10) {
                    str = "00:0" + j2;
                } else {
                    str = "00:" + j2;
                }
            } else if (j >= 60000 && j < n.m) {
                long j3 = (j % 60000) / 1000;
                if (j3 < 10) {
                    str = ((j % n.m) / 60000) + ":0" + j3;
                } else {
                    str = ((j % n.m) / 60000) + ":" + j3;
                }
            } else {
                str = "";
            }
            TaskActivity.this.f9941.setText(str);
            TaskActivity.this.f9936LlIl = false;
        }
    }

    public class ILil implements BaseRewardDialog.RewardCallBack {
        public ILil() {
        }

        @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
        public void deal(String str) {
            TaskActivity.this.m8298IIi();
        }

        @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
        public void play(String str) {
            if (!RewardAdUtil.getInstance().isRewardAdReady(GoogleADConstant.ACTIVE_TOP_REWARD)) {
                TaskActivity.this.m8298IIi();
                return;
            }
            RewardADConstant.rewardADShowCount++;
            RewardADConstant.rewardADShowGold = Integer.valueOf(TaskActivity.this.f28191i1).intValue();
            AdRewardLoadingDialog.Companion companion = AdRewardLoadingDialog.INSTANCE;
            TaskActivity taskActivity = TaskActivity.this;
            companion.showDialong(taskActivity, GoogleADConstant.ACTIVE_TOP_REWARD, true, taskActivity.f9937iI1iI);
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m8298IIi() {
        if (this.f9940li11 > 0) {
            ILLIi.I1I(this, getString(R$string.claimed_coins, "" + this.f9940li11));
        }
        this.f9932I1L11L.clear();
        RewardADConstant.rewardADShowCount = 0;
        RewardADConstant.rewardADShowGold = 0;
        this.f9940li11 = 0;
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(GoogleADConstant.ACTIVE_TOP_REWARD);
        if (adListPositionResponse != null) {
            try {
                String nummin = adListPositionResponse.getNummin();
                String nummax = adListPositionResponse.getNummax();
                if (TextUtils.isEmpty(nummin) || TextUtils.isEmpty(nummax)) {
                    return;
                }
                this.f9934ILLIi = l1IIi1.IL1Iii(Integer.valueOf(nummin).intValue(), Integer.valueOf(nummax).intValue());
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_task;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
    }

    private void initTitle() {
        iI1iI ii1ii = new iI1iI(this);
        this.f9935L11 = ii1ii;
        ii1ii.f28887IL1Iii.setOnClickListener(new View.OnClickListener() { // from class: Ll.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f1939ill.llI(view);
            }
        });
        this.f9938ill.setOnClickListener(new View.OnClickListener() { // from class: Ll.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f1941ill.m8301l1IIi1(view);
            }
        });
        this.f9938ill.setVisibility(8);
        this.f9935L11.f28887IL1Iii.setImageResource(R$drawable.back);
        this.f9935L11.f28887IL1Iii.setVisibility(0);
        this.f9935L11.f13093IiL.setText(R$string.you_have_not_enough_points2);
    }

    public final /* synthetic */ void LL1IL(GetIncentiveGoldResp getIncentiveGoldResp) {
        String[] strArrSplit;
        if (getIncentiveGoldResp == null || TextUtils.isEmpty(getIncentiveGoldResp.incentiveGolds) || (strArrSplit = getIncentiveGoldResp.incentiveGolds.split(",")) == null || strArrSplit.length <= 0) {
            return;
        }
        this.f9932I1L11L.addAll(Arrays.asList(strArrSplit));
        if (this.f9934ILLIi > this.f9932I1L11L.size()) {
            this.f9934ILLIi = this.f9932I1L11L.size();
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final /* synthetic */ void m8301l1IIi1(View view) {
        App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("analy_todo"));
        if (LoginUtil.INSTANCE.isLogin(this)) {
            if (!this.f9936LlIl || this.f9939lliiI1 == null) {
                if (this.f9939lliiI1 != null) {
                    new IL1Iii.C0067IL1Iii(this).ILil(new AdViewRewardSuccessDialog(this, this.f9939lliiI1.getAdcolonyGold(), true)).show();
                }
            } else {
                if (System.currentTimeMillis() - this.f28190LLL <= this.f9939lliiI1.ttlSecond * 1000) {
                    new IL1Iii.C0067IL1Iii(this).ILil(new AdNotAvailableDialog(this)).show();
                    return;
                }
                if (ADUtil.isShowAdViewByCode(GoogleADConstant.ACTIVE_TOP_REWARD)) {
                    m8298IIi();
                    if (RewardAdUtil.getInstance().isRewardAdReady()) {
                        m8300LlLLL();
                    } else {
                        RewardAdUtil.getInstance().loadRewardAd();
                    }
                    AdRewardLoadingDialog.INSTANCE.showDialong(this, GoogleADConstant.ACTIVE_TOP_REWARD, true, this.f9937iI1iI);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final /* synthetic */ void m8302lIII(GetAppTaskStateResponse getAppTaskStateResponse) {
        this.f9939lliiI1 = getAppTaskStateResponse;
        if (getAppTaskStateResponse == null) {
            this.f9938ill.setVisibility(8);
            ILLIi.ILil(this, R$string.net_request_failure);
            return;
        }
        this.f28190LLL = System.currentTimeMillis();
        if (!"1".equals(this.f9939lliiI1.getAdcolonyFlag())) {
            this.f9936LlIl = false;
            this.f9938ill.setVisibility(8);
            return;
        }
        this.f9938ill.setVisibility(0);
        LL1IL ll1il = this.f9933IIiI;
        if (ll1il != null) {
            ll1il.onFinish();
        }
        this.f9933IIiI = new LL1IL(Long.parseLong(this.f9939lliiI1.getTtl()) * 1000, 1000L, new IL1Iii());
        if ("1".equals(this.f9939lliiI1.getIsViewTime())) {
            this.f9936LlIl = false;
            this.f9933IIiI.start();
            return;
        }
        this.f9936LlIl = true;
        LL1IL ll1il2 = this.f9933IIiI;
        if (ll1il2 != null) {
            ll1il2.onFinish();
        }
        this.f9941.setText("+" + this.f9939lliiI1.getAdcolonyGold());
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final /* synthetic */ void m8304(boolean z) {
        if (!z) {
            m8298IIi();
        } else if (!isFinishing() && !isDestroyed()) {
            runOnUiThread(new Runnable() { // from class: Ll.lIi丨I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1940ill.m8305LLlI1();
                }
            });
        } else {
            RewardADConstant.rewardADShowCount = 0;
            RewardADConstant.rewardADShowGold = 0;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final /* synthetic */ void m8305LLlI1() {
        try {
            if (this.f9939lliiI1 != null) {
                if (this.f9934ILLIi <= 0 || this.f9932I1L11L.size() <= 0) {
                    this.f9940li11 += Integer.valueOf(this.f9939lliiI1.getAdcolonyGold()).intValue();
                    m8298IIi();
                } else {
                    if (RewardADConstant.rewardADShowCount == 0) {
                        this.f9940li11 += Integer.valueOf(this.f9939lliiI1.getAdcolonyGold()).intValue();
                    } else {
                        this.f9940li11 += RewardADConstant.rewardADShowGold;
                        RewardADConstant.rewardADShowGold = 0;
                    }
                    int i = RewardADConstant.rewardADShowCount;
                    if (i >= this.f9934ILLIi || i >= this.f9932I1L11L.size()) {
                        m8298IIi();
                    } else {
                        this.f28192iIilII1.postDelayed(new Runnable() { // from class: Ll.IL丨丨l
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f1938ill.m8299L111();
                            }
                        }, 500L);
                    }
                }
                if (RewardADConstant.rewardADShowCount == 0) {
                    Lil.m4426IL().getClass();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public /* synthetic */ void m8292L1l(Object obj) {
        if (!isFinishing() && !isDestroyed()) {
            new IL1Iii.C0067IL1Iii(this).ILil(new AdNotAvailableDialog(this)).show();
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final /* synthetic */ void m8299L111() {
        String adcolonyGold;
        if (!isDestroyed() && !isFinishing() && this.f9939lliiI1 != null) {
            if (RewardADConstant.rewardADShowCount >= this.f9932I1L11L.size()) {
                m8298IIi();
                return;
            }
            if (RewardAdUtil.getInstance().isRewardAdReady()) {
                this.f28191i1 = "0";
                int i = RewardADConstant.rewardADShowCount;
                if (i > 0) {
                    adcolonyGold = (String) this.f9932I1L11L.get(i - 1);
                    this.f28191i1 = (String) this.f9932I1L11L.get(RewardADConstant.rewardADShowCount);
                } else {
                    adcolonyGold = this.f9939lliiI1.getAdcolonyGold();
                    this.f28191i1 = (String) this.f9932I1L11L.get(0);
                }
                BaseRewardDialog.INSTANCE.showBaseRewardDialog(this, true, false, false, null, BaseRewardDialog.taskReward, adcolonyGold, this.f28191i1, new ILil());
                return;
            }
            m8298IIi();
            return;
        }
        RewardADConstant.rewardADShowCount = 0;
        RewardADConstant.rewardADShowGold = 0;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m8300LlLLL() {
        if (!ILL.IL1Iii(this)) {
            ILLIi.ILil(this, R$string.net_no_networks_found);
        } else {
            JavaToKotlinNet.INSTANCE.getIncentiveGold(new J2KCallBackWithT() { // from class: Ll.Ll丨1
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f23079IL1Iii.LL1IL((GetIncentiveGoldResp) obj);
                }
            });
        }
    }

    public final void initRewardAdUtil(String str) {
        if (!ADUtil.isShowAdViewByCode(str)) {
            return;
        }
        this.f9937iI1iI = new AdRewardLoadingDialog.RewardAdDismiss() { // from class: Ll.ILL
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                this.f23077IL1Iii.m8304(z);
            }
        };
        RewardAdUtil.getInstance().loadRewardAd();
    }

    public final /* synthetic */ void llI(View view) {
        finish();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9938ill = (RelativeLayout) findViewById(R$id.title_ll_right_countdown);
        this.f9941 = (TextView) findViewById(R$id.title_tv_right_text_count_down);
        initTitle();
        getSupportFragmentManager().beginTransaction().add(R$id.frameLayout, TaskCenterFragment.m8202iILLl(getIntent().getIntExtra(b.b0, 0)), TaskCenterFragment.class.getSimpleName()).commit();
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterNoAd.name()).mo15763IL(this, new Observer() { // from class: Ll.l丨Li1LL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f23081IL1Iii.m8292L1l(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterGETAPPSTATE.name()).mo15763IL(this, new Observer() { // from class: Ll.iI丨LLL1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f23080IL1Iii.m8303iILLl(obj);
            }
        });
        initRewardAdUtil(GoogleADConstant.ACTIVE_TOP_REWARD);
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f9937iI1iI != null) {
            this.f9937iI1iI = null;
        }
        LL1IL ll1il = this.f9933IIiI;
        if (ll1il != null) {
            ll1il.onFinish();
            this.f9933IIiI = null;
        }
        this.f28192iIilII1.removeCallbacksAndMessages(null);
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m83061();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final /* synthetic */ void m8303iILLl(Object obj) {
        if (!isFinishing() && !isDestroyed()) {
            m83061();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m83061() {
        if (!ILL.IL1Iii(this)) {
            ILLIi.ILil(this, R$string.net_no_networks_found);
        } else {
            JavaToKotlinNet.INSTANCE.getAppTaskState(new J2KCallBackWithT() { // from class: Ll.I丨iL
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f23078IL1Iii.m8302lIII((GetAppTaskStateResponse) obj);
                }
            });
        }
    }
}
