package com.novelah.page.task;

import LLl.LIll;
import LLl.iIlLiL;
import LLl.lIiI;
import LlIILI.IL1Iii;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.example.mvvm.base.BaseFragment;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.Lil;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.novelah.App;
import com.novelah.adapter.BaseRecyclerAdapter;
import com.novelah.dialog.ReserveTomorrowGoldDialog;
import com.novelah.key.BusKeyKt;
import com.novelah.key.LiveDataConst;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.QueryEarnPointTaskListReq;
import com.novelah.net.response.AppPopupResponse;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import com.novelah.net.response.SignInListResponse;
import com.novelah.net.response.SignInSuccessfullyResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.inviteTask.InviteAndTaskFragment;
import com.novelah.page.task.TaskCenterFragment;
import com.novelah.page.task.dialog.CardPopSignInSuccessDialog;
import com.novelah.page.task.dialog.SigninSuccessRewardDialog;
import com.novelah.page.task.item.TaskCenterShiWanDelagate;
import com.novelah.page.task.item.TaskCenterSignDelagate;
import com.novelah.page.task.net.FindBannerListResponse;
import com.novelah.page.task.net.QueryReadChallengeDetailReq;
import com.novelah.page.task.net.QueryReadChallengeDetailResp;
import com.novelah.page.task.net.QueryShiWanListResponse;
import com.novelah.page.task.net.QueryShiWanMultipleDetailRequest;
import com.novelah.page.task.net.QueryShiWanMultipleDetailResponse;
import com.novelah.page.task.net.QueryShiWanTopDetailResponse;
import com.novelah.page.task.net.QueryUserMyDailyTaskWapResponse;
import com.novelah.page.task.net.QueryUserMyNewTaskWapResponse;
import com.novelah.page.task.net.QueryXianShiTaskWapResponse;
import com.novelah.page.task.net.TaskCenterBoxListResponse;
import com.novelah.page.task.widget.TopSmoothScroller;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.FragmentTaskcenterLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.llL1ii;
import com.novelah.util.llliI;
import com.novelah.widget.dialog.BaseRewardDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.banner.BannerADUtil;
import com.safedk.android.utils.Logger;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.smartdigimkt.q0.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class TaskCenterFragment extends BaseFragment<FragmentTaskcenterLayoutBinding> {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public RelativeLayout f9816I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ImageView f9818ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public PageRefreshLayout f9819L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f9820LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public SignInSuccessfullyResponse f28162LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public RecyclerView f9821LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public iIilII1.I1I f9822LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public QueryUserMyDailyTaskWapResponse.DailyTaskItem f28164iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ImageView f9823iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public List f28165iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f9824ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LinearLayout f9825ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public BaseRecyclerAdapter f9826lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f9827li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public BannerADUtil f9828;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ArrayList f9817IIiI = new ArrayList();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f28163i1 = 3;

    public class I1I extends p131iI1II.IL {
        public I1I() {
        }

        @Override // p131iI1II.IL, p131iI1II.lLi1LL
        public void onDismiss(BasePopupView basePopupView) {
            TaskCenterFragment taskCenterFragment = TaskCenterFragment.this;
            taskCenterFragment.I1IILIIL(taskCenterFragment.f9821LlIl);
            TaskCenterFragment.this.m8228i11LL();
        }
    }

    public class IL1Iii implements BaseRewardDialog.RewardCallBack {
        @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
        public void play(String str) {
        }

        public IL1Iii() {
        }

        @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
        public void deal(String str) {
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterSignInEnd.name()).I1I(null);
        }
    }

    public class ILil extends p131iI1II.IL {
        public ILil() {
        }

        @Override // p131iI1II.IL, p131iI1II.lLi1LL
        public void onDismiss(BasePopupView basePopupView) {
            TaskCenterFragment taskCenterFragment = TaskCenterFragment.this;
            taskCenterFragment.I1IILIIL(taskCenterFragment.f9821LlIl);
            TaskCenterFragment.this.m8228i11LL();
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.task.TaskCenterFragment$I丨L, reason: invalid class name */
    public class IL extends RecyclerView.OnScrollListener {
        public IL() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (TaskCenterFragment.this.f9824ili11 && i == 0) {
                TaskCenterFragment.this.f9824ili11 = false;
                int iFindFirstVisibleItemPosition = TaskCenterFragment.this.f28163i1 - ((LinearLayoutManager) TaskCenterFragment.this.f9821LlIl.getLayoutManager()).findFirstVisibleItemPosition();
                if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition < TaskCenterFragment.this.f9821LlIl.getChildCount()) {
                    TaskCenterFragment.this.f9821LlIl.smoothScrollBy(0, TaskCenterFragment.this.f9821LlIl.getChildAt(iFindFirstVisibleItemPosition).getTop());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.task.TaskCenterFragment$I丨iL, reason: invalid class name */
    public class IiL implements J2KCallBackWithT {
        public IiL() {
        }

        public final /* synthetic */ void I1I() {
            if (TaskCenterFragment.this.getActivity() != null) {
                TopSmoothScroller topSmoothScroller = new TopSmoothScroller(TaskCenterFragment.this.getActivity());
                topSmoothScroller.setTargetPosition(5);
                if (TaskCenterFragment.this.f9821LlIl.getLayoutManager() != null) {
                    TaskCenterFragment.this.f9821LlIl.getLayoutManager().startSmoothScroll(topSmoothScroller);
                }
                TaskCenterFragment.this.f9820LIl = 0;
            }
        }

        @Override // com.novelah.net.J2KCallBackWithT
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void backT(QueryReadChallengeDetailResp queryReadChallengeDetailResp) {
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.READ_EARN_POINT.name()).I1I(queryReadChallengeDetailResp);
            if (TaskCenterFragment.this.f9820LIl != 5 || TaskCenterFragment.this.f9821LlIl == null) {
                return;
            }
            TaskCenterFragment.this.f9821LlIl.postDelayed(new Runnable() { // from class: 丨IL丨lLl.丨lL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19249ill.I1I();
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.task.TaskCenterFragment$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends iIilII1.I1I {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f9831ill;

        public L11I(int i) {
            this.f9831ill = i;
        }

        @Override // iIilII1.ILL
        public void onLoadCleared(Drawable drawable) {
            if (TaskCenterFragment.this.f9823iI1iI != null) {
                TaskCenterFragment.this.f9823iI1iI.setImageDrawable(drawable);
            }
        }

        @Override // iIilII1.I1I, iIilII1.ILL
        public void onLoadFailed(Drawable drawable) {
            if (TaskCenterFragment.this.f9816I1L11L != null) {
                TaskCenterFragment.this.f9816I1L11L.setVisibility(8);
            }
        }

        @Override // iIilII1.ILL
        public void onResourceReady(Drawable drawable, i1.lLi1LL lli1ll) {
            if (TaskCenterFragment.this.isDetached()) {
                return;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                    return;
                }
            }
            TaskCenterFragment.this.f9816I1L11L.setVisibility(0);
            TaskCenterFragment.this.f9823iI1iI.setImageDrawable(drawable);
            TaskCenterFragment.this.f9827li11 = this.f9831ill;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.task.TaskCenterFragment$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements J2KCallBackWithT {
        public iILLL1() {
        }

        @Override // com.novelah.net.J2KCallBackWithT
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void backT(QueryShiWanMultipleDetailResponse queryShiWanMultipleDetailResponse) {
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterEarnPoint.name()).I1I(queryShiWanMultipleDetailResponse);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.task.TaskCenterFragment$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements J2KCallBackWithT {
        public lLi1LL() {
        }

        @Override // com.novelah.net.J2KCallBackWithT
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void backT(QueryEarnPointTaskListResp queryEarnPointTaskListResp) {
            if (queryEarnPointTaskListResp != null) {
                p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterEarnPointTask.name()).I1I(queryEarnPointTaskListResp);
            }
        }
    }

    public static /* synthetic */ void Ilil(View view) {
    }

    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void I1IILIIL(RecyclerView recyclerView) {
        ill1LI1l(recyclerView, 3);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_taskcenter_layout;
    }

    public static /* synthetic */ void iIlLiL(QueryXianShiTaskWapResponse queryXianShiTaskWapResponse) {
        if (queryXianShiTaskWapResponse == null) {
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterTimeTaskDate.name()).I1I(queryXianShiTaskWapResponse);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m8195iILLL1(QueryUserMyNewTaskWapResponse queryUserMyNewTaskWapResponse) {
        if (queryUserMyNewTaskWapResponse == null) {
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterNewTaskDate.name()).I1I(queryUserMyNewTaskWapResponse);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    private void m8196ill() {
        this.f9817IIiI.clear();
        TaskCenterItem taskCenterItem = new TaskCenterItem(1);
        TaskCenterItem taskCenterItem2 = new TaskCenterItem(2);
        TaskCenterItem taskCenterItem3 = new TaskCenterItem(3);
        TaskCenterItem taskCenterItem4 = new TaskCenterItem(4);
        TaskCenterItem taskCenterItem5 = new TaskCenterItem(5);
        TaskCenterItem taskCenterItem6 = new TaskCenterItem(6);
        this.f9817IIiI.add(taskCenterItem);
        this.f9817IIiI.add(taskCenterItem2);
        this.f9817IIiI.add(taskCenterItem3);
        this.f9817IIiI.add(taskCenterItem4);
        this.f9817IIiI.add(taskCenterItem5);
        this.f9817IIiI.add(taskCenterItem6);
        this.f9826lliiI1.notifyDataSetChanged();
    }

    private void initListener() {
        this.f9819L11.setOnRefreshListener(new p001I1ILII1.IiL() { // from class: 丨IL丨lLl.I丨L
            @Override // p001I1ILII1.IiL
            public final void onRefresh(RefreshLayout refreshLayout) {
                this.f19246ill.m8225lliiI1(refreshLayout);
            }
        });
        this.f9823iI1iI.setOnClickListener(new View.OnClickListener() { // from class: 丨IL丨lLl.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19248ill.LLL(view);
            }
        });
        this.f9818ILLIi.setOnClickListener(new View.OnClickListener() { // from class: 丨IL丨lLl.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19247ill.m8210IIiI(view);
            }
        });
        this.f9816I1L11L.setOnClickListener(new View.OnClickListener() { // from class: 丨IL丨lLl.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TaskCenterFragment.Ilil(view);
            }
        });
        this.f9821LlIl.setOnScrollListener(new IL());
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ void m8197lIiI(QueryShiWanListResponse queryShiWanListResponse) {
        if (queryShiWanListResponse == null) {
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterShiWanTaskDate.name()).I1I(queryShiWanListResponse);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static /* synthetic */ void m8200llL1ii(TaskCenterBoxListResponse taskCenterBoxListResponse) {
        if (taskCenterBoxListResponse == null) {
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterGiftBoxListDate.name()).I1I(taskCenterBoxListResponse);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static TaskCenterFragment m8202iILLl(int i) {
        TaskCenterFragment taskCenterFragment = new TaskCenterFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(b.b0, i);
        taskCenterFragment.setArguments(bundle);
        return taskCenterFragment;
    }

    public final void I1() {
        JavaToKotlinNet.INSTANCE.queryShiWanMultipleDetailRequest(new QueryShiWanMultipleDetailRequest(), new iILLL1());
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final /* synthetic */ void m8209I1L11L(Object obj) {
        if (obj != null) {
            if (obj instanceof SignInSuccessfullyResponse) {
                this.f28162LLL = (SignInSuccessfullyResponse) obj;
            }
            SignInSuccessfullyResponse signInSuccessfullyResponse = this.f28162LLL;
            if (signInSuccessfullyResponse == null || TextUtils.isEmpty(signInSuccessfullyResponse.getSignGold())) {
                return;
            }
            BaseRewardDialog.INSTANCE.showBaseRewardDialog(getActivity(), false, true, true, null, "sign", this.f28162LLL.getSignGold(), this.f28162LLL.getSignExplain(), new IL1Iii());
            m8213IIi();
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8210IIiI(View view) {
        if (this.f9822LlLiLL != null) {
            com.bumptech.glide.ILil.I11li1(App.INSTANCE.getInstance()).Ilil(this.f9822LlLiLL);
        }
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        List list = this.f28165iIilII1;
        if (list == null || list.size() <= 0) {
            this.f9816I1L11L.setVisibility(8);
            return;
        }
        int size = this.f28165iIilII1.size();
        int i = this.f9827li11;
        if (size <= i) {
            this.f9816I1L11L.setVisibility(8);
            return;
        }
        AppPopupResponse appPopupResponse = (AppPopupResponse) this.f28165iIilII1.get(i);
        if (appPopupResponse.getMustJumpTo() == 1) {
            llliI.m8553L11I(getActivity(), appPopupResponse.getProptype(), appPopupResponse.getPopurl(), appPopupResponse.getExtra());
        }
        this.f9816I1L11L.setVisibility(8);
        m8223l1IIi1(appPopupResponse.getPopid());
        if (appPopupResponse.getMorePopup() == 1) {
            this.f28165iIilII1.remove(this.f9827li11);
            List list2 = this.f28165iIilII1;
            if (list2 == null || list2.size() <= 0) {
                m8218L1l();
            } else {
                m8224lIIiIlL();
            }
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final /* synthetic */ void m8211ILLIi(Object obj) {
        SignInSuccessfullyResponse signInSuccessfullyResponse = this.f28162LLL;
        if (signInSuccessfullyResponse == null) {
            I1IILIIL(this.f9821LlIl);
            m8228i11LL();
            return;
        }
        SignInSuccessfullyResponse.ChipBean chipBean = signInSuccessfullyResponse.chipsMap;
        if (chipBean != null && "chips".equalsIgnoreCase(chipBean.type)) {
            SigninSuccessRewardDialog.m8233iILLL1(getActivity(), new ILil(), this.f28162LLL.chipsMap);
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.INVITE_CHOUMA.name()).I1I("");
        } else if (this.f28162LLL.getCardMap() == null || TextUtils.isEmpty(this.f28162LLL.getCardMap().cardName)) {
            I1IILIIL(this.f9821LlIl);
            m8228i11LL();
        } else {
            IL1Iii.C0067IL1Iii c0067IL1IiiILL = new IL1Iii.C0067IL1Iii(getContext()).ILL(false);
            Boolean bool = Boolean.FALSE;
            c0067IL1IiiILL.m2537IL(bool).Ilil(bool).iIi1(new I1I()).ILil(new CardPopSignInSuccessDialog(getActivity(), this.f28162LLL)).show();
        }
        this.f28162LLL = null;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m8212I() {
        JavaToKotlinNet.INSTANCE.queryEarnPointTaskList(new QueryEarnPointTaskListReq(), new lLi1LL());
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m8213IIi() {
        JavaToKotlinNet.INSTANCE.getSignInList(new J2KCallBackWithT() { // from class: 丨IL丨lLl.L丨1丨1丨I
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f33094IL1Iii.m8217LlIl((SignInListResponse) obj);
            }
        });
    }

    public final void L1iI1() {
        JavaToKotlinNet.INSTANCE.queryUserMyDailyTaskWap(new J2KCallBackWithT() { // from class: 丨IL丨lLl.丨il
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f33100IL1Iii.iI((QueryUserMyDailyTaskWapResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final /* synthetic */ void m8215LIl(Object obj) {
        BannerADUtil bannerADUtil = this.f9828;
        if (bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(InviteAndTaskFragment.INSTANCE.getPagePos() == 1);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m8216LIll() {
        JavaToKotlinNet.INSTANCE.getTaskCenterBoxList(new J2KCallBackWithT() { // from class: 丨IL丨lLl.ILL
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                TaskCenterFragment.m8200llL1ii((TaskCenterBoxListResponse) obj);
            }
        });
    }

    public final /* synthetic */ void LLL(View view) {
        if (this.f9822LlLiLL != null) {
            com.bumptech.glide.ILil.I11li1(App.INSTANCE.getInstance()).Ilil(this.f9822LlLiLL);
        }
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        List list = this.f28165iIilII1;
        if (list == null || list.size() <= 0) {
            this.f9816I1L11L.setVisibility(8);
            return;
        }
        int size = this.f28165iIilII1.size();
        int i = this.f9827li11;
        if (size <= i) {
            this.f9816I1L11L.setVisibility(8);
            return;
        }
        AppPopupResponse appPopupResponse = (AppPopupResponse) this.f28165iIilII1.get(i);
        llliI.m8553L11I(getActivity(), appPopupResponse.getProptype(), appPopupResponse.getPopurl(), appPopupResponse.getExtra());
        EventUtils.INSTANCE.postJumpEvent(appPopupResponse.getProptype(), appPopupResponse.getPopid() + "", "Task_popups");
        this.f9816I1L11L.setVisibility(8);
        m8223l1IIi1(appPopupResponse.getPopid());
        if (appPopupResponse.getMorePopup() == 1) {
            this.f28165iIilII1.remove(this.f9827li11);
            List list2 = this.f28165iIilII1;
            if (list2 == null || list2.size() <= 0) {
                m8218L1l();
            } else {
                m8224lIIiIlL();
            }
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final /* synthetic */ void m8217LlIl(SignInListResponse signInListResponse) {
        this.f9819L11.finishRefresh();
        if (signInListResponse == null) {
            return;
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterSignIn.name()).I1I(signInListResponse);
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterBannerDate.name()).I1I(new FindBannerListResponse(signInListResponse.bannerItem));
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m8218L1l() {
        JavaToKotlinNet.INSTANCE.getAppPopupList(new J2KCallBackWithT() { // from class: 丨IL丨lLl.I1I
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f33090IL1Iii.m8214L11((List) obj);
            }
        });
    }

    public final /* synthetic */ void iI(QueryUserMyDailyTaskWapResponse queryUserMyDailyTaskWapResponse) {
        QueryUserMyDailyTaskWapResponse.DailyTaskItem next;
        if (queryUserMyDailyTaskWapResponse == null) {
            return;
        }
        List<QueryUserMyDailyTaskWapResponse.DailyTaskItem> list = queryUserMyDailyTaskWapResponse.list;
        if (list != null && !list.isEmpty()) {
            Iterator<QueryUserMyDailyTaskWapResponse.DailyTaskItem> it = queryUserMyDailyTaskWapResponse.list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if ("18".equals(next.type)) {
                        break;
                    }
                }
            }
            if (next != null) {
                this.f28164iI = next;
                m8228i11LL();
            }
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterDailyTaskDate.name()).I1I(queryUserMyDailyTaskWapResponse);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8219iI1iI(Object obj) {
        if (AbstractC0675.I1I(MainConstant.APP_H5_SHOURUMINGXI) != null) {
            safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(this, H5Activity.INSTANCE.getIntent(getActivity(), AbstractC0675.ILil(MainConstant.APP_H5_SHOURUMINGXI), MainConstant.APP_H5_SHOURUMINGXI));
        }
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m8220iILilI() {
        JavaToKotlinNet.INSTANCE.queryShiWanList(new J2KCallBackWithT() { // from class: 丨IL丨lLl.ILil
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                TaskCenterFragment.m8197lIiI((QueryShiWanListResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m8221iiIIi11() {
        JavaToKotlinNet.INSTANCE.queryReadChallengeDetailReq(new QueryReadChallengeDetailReq(), new IiL());
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final /* synthetic */ void m8222ili11(Object obj) {
        if (obj instanceof Integer) {
            this.f9820LIl = ((Integer) obj).intValue();
        }
    }

    public final void ill1LI1l(RecyclerView recyclerView, int i) {
        this.f28163i1 = i;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int i2 = this.f28163i1;
        if (i2 < iFindFirstVisibleItemPosition) {
            recyclerView.smoothScrollToPosition(i2);
        } else if (i2 < iFindLastVisibleItemPosition) {
            recyclerView.smoothScrollBy(0, recyclerView.getChildAt(i2 - iFindFirstVisibleItemPosition).getTop());
        } else {
            this.f9824ili11 = true;
            recyclerView.smoothScrollToPosition(i2);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m8223l1IIi1(String str) {
        JavaToKotlinNet.INSTANCE.closePopupOperate(str);
    }

    public final void l1Lll() {
        JavaToKotlinNet.INSTANCE.queryXianShiTaskWap(new J2KCallBackWithT() { // from class: 丨IL丨lLl.IL1Iii
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                TaskCenterFragment.iIlLiL((QueryXianShiTaskWapResponse) obj);
            }
        });
    }

    public final void lL() {
        JavaToKotlinNet.INSTANCE.queryUserMyNewTaskWap(new J2KCallBackWithT() { // from class: 丨IL丨lLl.I11li1
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                TaskCenterFragment.m8195iILLL1((QueryUserMyNewTaskWapResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final void m8227i11i() {
        JavaToKotlinNet.INSTANCE.queryShiWanTopDetail(new J2KCallBackWithT() { // from class: 丨IL丨lLl.Ll丨1
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterShiWanTopDetailDate.name()).I1I((QueryShiWanTopDetailResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final void m8228i11LL() {
        QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem;
        if (HomeActivity.INSTANCE.getCurrentPosition() != 2 || InviteAndTaskFragment.INSTANCE.getPagePos() != 1 || (dailyTaskItem = this.f28164iI) == null || dailyTaskItem.isShowDialog != 1 || getActivity() == null || llL1ii.ILil().equals(MMKVUtils.INSTANCE.getString(SpKeyConstantKt.SHOW_RESERVE_TOMORROW_DIALOG, ""))) {
            return;
        }
        ReserveTomorrowGoldDialog.INSTANCE.open(getActivity(), this.f28164iI);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m8229() {
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterClickMyGold.name()).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.lIi丨I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33097IL1Iii.m8219iI1iI(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterClickSignInSuccess.name()).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.IL丨丨l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33091IL1Iii.m8209I1L11L(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterSignInEnd.name()).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.Lil
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33092IL1Iii.m8211ILLIi(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Login_Success).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.LlLI1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33093IL1Iii.m8226li11(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.REFRESHCOIN.name()).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.ll丨L1ii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33099IL1Iii.iIilII1(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.REFRESHREAD_EARN_POINT.name()).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.lI丨lii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33098IL1Iii.i1(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TASKCENTER_SCROLL_POSITION.name()).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.iIi1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33095IL1Iii.m8222ili11(obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.INVITE_AND_TASK_CHANGE).mo15763IL(this, new Observer() { // from class: 丨IL丨lLl.iIlLiL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33096IL1Iii.m8215LIl(obj);
            }
        });
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    private void m8191LlLiLL() {
        if (!TextUtils.isEmpty(Lil.m4426IL())) {
            m8218L1l();
            m8213IIi();
            m8216LIll();
            m8227i11i();
            m8220iILilI();
            lL();
            l1Lll();
            L1iI1();
            I1();
            m8221iiIIi11();
            m8212I();
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final /* synthetic */ void m8214L11(List list) {
        if (!AbstractC3165ILl.IL1Iii(list)) {
            this.f9827li11 = 0;
            this.f28165iIilII1 = list;
            if (list != null && !list.isEmpty()) {
                m8224lIIiIlL();
            }
        }
    }

    public final /* synthetic */ void i1(Object obj) {
        m8221iiIIi11();
    }

    public final /* synthetic */ void iIilII1(Object obj) {
        if (!Lil.m4426IL().isEmpty()) {
            m8213IIi();
        }
    }

    public final void initAd(String str) {
        try {
            if (ADUtil.isShowAdViewByCode(str)) {
                AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
                BannerADUtil bannerADUtil = new BannerADUtil(getActivity(), this.f9825ill);
                this.f9828 = bannerADUtil;
                bannerADUtil.initBannerAd(str, adListPositionResponse);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        View view = getView();
        if (view == null) {
            return;
        }
        this.f9819L11 = (PageRefreshLayout) view.findViewById(R$id.srl_taskcenter);
        this.f9821LlIl = (RecyclerView) view.findViewById(R$id.srv_taskcenter);
        this.f9816I1L11L = (RelativeLayout) view.findViewById(R$id.rl_dialog_bg);
        this.f9823iI1iI = (ImageView) view.findViewById(R$id.iv_popup_bg);
        this.f9818ILLIi = (ImageView) view.findViewById(R$id.iv_dialog_close);
        this.f9825ill = (LinearLayout) view.findViewById(R$id.ll_ad_view);
        this.f9821LlIl.setLayoutManager(new LinearLayoutManager(getActivity()));
        BaseRecyclerAdapter baseRecyclerAdapter = new BaseRecyclerAdapter(getActivity(), this.f9817IIiI);
        this.f9826lliiI1 = baseRecyclerAdapter;
        baseRecyclerAdapter.setHasStableIds(true);
        this.f9826lliiI1.addItemViewDelegate(new TaskCenterSignDelagate(getActivity(), this, this));
        this.f9826lliiI1.addItemViewDelegate(new lIiI(getActivity(), this, this));
        this.f9826lliiI1.addItemViewDelegate(new iIlLiL(getActivity(), this, this));
        this.f9826lliiI1.addItemViewDelegate(new TaskCenterShiWanDelagate(getActivity(), this, this));
        this.f9826lliiI1.addItemViewDelegate(new LIll(getActivity(), this, this));
        this.f9826lliiI1.addItemViewDelegate(new LLl.llL1ii(getActivity(), this, this));
        this.f9821LlIl.setAdapter(this.f9826lliiI1);
        initListener();
        initAd(GoogleADConstant.OFFER_LIST_TOP);
        this.f9819L11.setEnableLoadMore(false);
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final void m8224lIIiIlL() {
        List list;
        if (!isDetached() && getContext() != null && isAdded() && (list = this.f28165iIilII1) != null && !list.isEmpty()) {
            for (int i = 0; i < this.f28165iIilII1.size(); i++) {
                AppPopupResponse appPopupResponse = (AppPopupResponse) this.f28165iIilII1.get(i);
                if (!TextUtils.isEmpty(appPopupResponse.getPopcontent())) {
                    this.f9822LlLiLL = new L11I(i);
                    com.bumptech.glide.ILil.I11li1(App.INSTANCE.getInstance()).m4203ILl(appPopupResponse.getPopcontent()).m4195IL1iLI(this.f9822LlLiLL);
                    return;
                }
            }
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        m8196ill();
        m8229();
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final /* synthetic */ void m8225lliiI1(RefreshLayout refreshLayout) {
        m8191LlLiLL();
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final /* synthetic */ void m8226li11(Object obj) {
        if (!Lil.m4426IL().isEmpty()) {
            m8191LlLiLL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f9820LIl = getArguments().getInt(b.b0);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BannerADUtil bannerADUtil = this.f9828;
        if (bannerADUtil != null) {
            bannerADUtil.onDestroy();
        }
        if (this.f9822LlLiLL != null) {
            com.bumptech.glide.ILil.I11li1(App.INSTANCE.getInstance()).Ilil(this.f9822LlLiLL);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        BannerADUtil bannerADUtil = this.f9828;
        if (bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(false);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        BannerADUtil bannerADUtil;
        super.onResume();
        if (InviteAndTaskFragment.INSTANCE.getPagePos() == 1 && (bannerADUtil = this.f9828) != null) {
            bannerADUtil.setAutoRefreshEnabled(true);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void onVisible() {
        super.onVisible();
        m8191LlLiLL();
    }
}
