package com.novelah.page.task.item;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.example.mvvm.base.BaseFragment;
import com.novelah.adapter.BaseRecyclerAdapter;
import com.novelah.page.task.TaskCenterItem;
import com.novelah.page.task.dialog.TaskShiWanRulesDialog;
import com.novelah.page.task.net.QueryShiWanListResponse;
import com.novelah.page.task.net.QueryShiWanMultipleDetailResponse;
import com.novelah.page.task.net.QueryShiWanTopDetailResponse;
import com.novelah.page.task.widget.EarnPointView;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LL1IL;
import com.novelah.util.llliI;
import com.novelah.widget.RoundImageView;
import com.thinkup.core.common.om.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class TaskCenterShiWanDelagate implements p072L1ILII.IL1Iii, LifecycleEventObserver {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public LL1IL f9898I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public QueryShiWanMultipleDetailResponse f9899IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BaseFragment f9900L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public BaseRecyclerAdapter f28176LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public QueryShiWanListResponse f9901LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public QueryShiWanTopDetailResponse f9902iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9903ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f9904lliiI1 = new ArrayList();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LifecycleOwner f9905;

    public class IL1Iii implements LL1IL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ TextView f28177I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TextView f28178IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ TextView f28179ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ TextView f9906IL;

        public IL1Iii(TextView textView, TextView textView2, TextView textView3, TextView textView4) {
            this.f28178IL1Iii = textView;
            this.f28179ILil = textView2;
            this.f28177I1I = textView3;
            this.f9906IL = textView4;
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void finish() {
            this.f28178IL1Iii.setText("0" + TaskCenterShiWanDelagate.this.f9903ill.getString(R$string.day_countdown));
            this.f28178IL1Iii.setVisibility(8);
            this.f28179ILil.setText("00");
            this.f28177I1I.setText("00");
            this.f9906IL.setText("00");
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void everySecond(long j) {
            StringBuilder sb;
            StringBuilder sb2;
            StringBuilder sb3;
            long j2 = j / 86400000;
            long j3 = j % 86400000;
            long j4 = j3 / n.m;
            long j5 = j3 % n.m;
            if (j4 < 10) {
                sb = new StringBuilder();
                sb.append("0");
                sb.append(j4);
            } else {
                sb = new StringBuilder();
                sb.append(j4);
                sb.append("");
            }
            String string = sb.toString();
            long j6 = j5 / 60000;
            long j7 = j5 % 60000;
            if (j6 < 10) {
                sb2 = new StringBuilder();
                sb2.append("0");
                sb2.append(j6);
            } else {
                sb2 = new StringBuilder();
                sb2.append(j6);
                sb2.append("");
            }
            String string2 = sb2.toString();
            long j8 = j7 / 1000;
            if (j8 < 10) {
                sb3 = new StringBuilder();
                sb3.append("0");
                sb3.append(j8);
            } else {
                sb3 = new StringBuilder();
                sb3.append(j8);
                sb3.append("");
            }
            String string3 = sb3.toString();
            if (j2 > 0) {
                this.f28178IL1Iii.setVisibility(0);
            } else {
                this.f28178IL1Iii.setVisibility(8);
            }
            this.f28178IL1Iii.setText(j2 + TaskCenterShiWanDelagate.this.f9903ill.getString(R$string.day_countdown));
            this.f28179ILil.setText(string);
            this.f28177I1I.setText(string2);
            this.f9906IL.setText(string3);
        }
    }

    public class ILil implements LL1IL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ TextView f28181I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TextView f28182IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ TextView f28183ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ TextView f9907IL;

        public ILil(TextView textView, TextView textView2, TextView textView3, TextView textView4) {
            this.f28182IL1Iii = textView;
            this.f28183ILil = textView2;
            this.f28181I1I = textView3;
            this.f9907IL = textView4;
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void finish() {
            this.f28182IL1Iii.setText("0" + TaskCenterShiWanDelagate.this.f9903ill.getString(R$string.day_countdown));
            this.f28182IL1Iii.setVisibility(8);
            this.f28183ILil.setText("00");
            this.f28181I1I.setText("00");
            this.f9907IL.setText("00");
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void everySecond(long j) {
            StringBuilder sb;
            StringBuilder sb2;
            StringBuilder sb3;
            long j2 = j / 86400000;
            long j3 = j % 86400000;
            long j4 = j3 / n.m;
            long j5 = j3 % n.m;
            if (j4 < 10) {
                sb = new StringBuilder();
                sb.append("0");
                sb.append(j4);
            } else {
                sb = new StringBuilder();
                sb.append(j4);
                sb.append("");
            }
            String string = sb.toString();
            long j6 = j5 / 60000;
            long j7 = j5 % 60000;
            if (j6 < 10) {
                sb2 = new StringBuilder();
                sb2.append("0");
                sb2.append(j6);
            } else {
                sb2 = new StringBuilder();
                sb2.append(j6);
                sb2.append("");
            }
            String string2 = sb2.toString();
            long j8 = j7 / 1000;
            if (j8 < 10) {
                sb3 = new StringBuilder();
                sb3.append("0");
                sb3.append(j8);
            } else {
                sb3 = new StringBuilder();
                sb3.append(j8);
                sb3.append("");
            }
            String string3 = sb3.toString();
            if (j2 > 0) {
                this.f28182IL1Iii.setVisibility(0);
            } else {
                this.f28182IL1Iii.setVisibility(8);
            }
            this.f28182IL1Iii.setText(j2 + TaskCenterShiWanDelagate.this.f9903ill.getString(R$string.day_countdown));
            this.f28183ILil.setText(string);
            this.f28181I1I.setText(string2);
            this.f9907IL.setText(string3);
        }
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_shiwan_task_layout;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final /* synthetic */ void m8261ILl(AppCompatTextView appCompatTextView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, AppCompatTextView appCompatTextView2, RelativeLayout relativeLayout4, RoundImageView roundImageView, AppCompatTextView appCompatTextView3, TextView textView, RelativeLayout relativeLayout5, RoundImageView roundImageView2, AppCompatTextView appCompatTextView4, TextView textView2, RelativeLayout relativeLayout6, RoundImageView roundImageView3, AppCompatTextView appCompatTextView5, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, Object obj) {
        if (obj == null) {
            this.f9902iI1iI = null;
            relativeLayout3.setVisibility(8);
            LL1IL ll1il = this.f9898I1L11L;
            if (ll1il != null) {
                ll1il.onFinish();
            }
            if (this.f9899IIiI == null) {
                relativeLayout.setVisibility(8);
                appCompatTextView2.setVisibility(8);
                textView8.setText(R$string.trial_mission_tasks);
                return;
            }
            return;
        }
        if (obj instanceof QueryShiWanTopDetailResponse) {
            this.f9902iI1iI = (QueryShiWanTopDetailResponse) obj;
        }
        if (TextUtils.isEmpty(this.f9902iI1iI.totalReward) || TextUtils.isEmpty(this.f9902iI1iI.tragetNum)) {
            appCompatTextView.setText("");
        } else {
            appCompatTextView.setText(Html.fromHtml(this.f9903ill.getString(R$string.top_app_game_gold_coins_share, "<b><font color='#FF493E' >" + this.f9902iI1iI.tragetNum + "</font></b>", "<b><font color='#FF493E' >" + this.f9902iI1iI.monetaryUnit + this.f9902iI1iI.totalReward + "</font></b>")));
        }
        List<QueryShiWanTopDetailResponse.ShiWanTaskItem> list = this.f9902iI1iI.topItems;
        if (list != null && list.size() > 0) {
            int i = 0;
            relativeLayout.setVisibility(0);
            relativeLayout2.setVisibility(0);
            relativeLayout3.setVisibility(0);
            appCompatTextView2.setVisibility(0);
            List<QueryShiWanTopDetailResponse.ShiWanTaskItem> list2 = this.f9902iI1iI.topItems;
            if (list2 == null || list2.size() < 1) {
                relativeLayout4.setVisibility(0);
                roundImageView.setImageResource(2131231472);
                appCompatTextView3.setText(R$string.to_be_listed);
                textView.setVisibility(4);
            } else {
                relativeLayout4.setVisibility(0);
                QueryShiWanTopDetailResponse.ShiWanTaskItem shiWanTaskItem = this.f9902iI1iI.topItems.get(0);
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.iIlLiL(this.f9903ill).m4203ILl(shiWanTaskItem.photo).m14001il()).Lil(2131231472)).m139951(2131231472)).m4194iLI(roundImageView);
                appCompatTextView3.setText(!TextUtils.isEmpty(shiWanTaskItem.nickName) ? shiWanTaskItem.nickName : "");
                textView.setText(!TextUtils.isEmpty(shiWanTaskItem.totalGold) ? shiWanTaskItem.totalGold : "");
                i = 0;
                textView.setVisibility(0);
            }
            List<QueryShiWanTopDetailResponse.ShiWanTaskItem> list3 = this.f9902iI1iI.topItems;
            if (list3 == null || list3.size() < 2) {
                relativeLayout5.setVisibility(i);
                roundImageView2.setImageResource(2131231472);
                appCompatTextView4.setText(R$string.to_be_listed);
                textView2.setVisibility(8);
            } else {
                relativeLayout5.setVisibility(i);
                QueryShiWanTopDetailResponse.ShiWanTaskItem shiWanTaskItem2 = this.f9902iI1iI.topItems.get(1);
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.iIlLiL(this.f9903ill).m4203ILl(shiWanTaskItem2.photo).m14001il()).Lil(2131231472)).m139951(2131231472)).m4194iLI(roundImageView2);
                appCompatTextView4.setText(!TextUtils.isEmpty(shiWanTaskItem2.nickName) ? shiWanTaskItem2.nickName : "");
                textView2.setText(!TextUtils.isEmpty(shiWanTaskItem2.totalGold) ? shiWanTaskItem2.totalGold : "");
                i = 0;
                textView2.setVisibility(0);
            }
            List<QueryShiWanTopDetailResponse.ShiWanTaskItem> list4 = this.f9902iI1iI.topItems;
            if (list4 == null || list4.size() < 3) {
                relativeLayout6.setVisibility(i);
                roundImageView3.setImageResource(2131231472);
                appCompatTextView5.setText(R$string.to_be_listed);
                textView3.setVisibility(8);
            } else {
                relativeLayout6.setVisibility(i);
                QueryShiWanTopDetailResponse.ShiWanTaskItem shiWanTaskItem3 = this.f9902iI1iI.topItems.get(2);
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.iIlLiL(this.f9903ill).m4203ILl(shiWanTaskItem3.photo).m14001il()).Lil(2131231472)).m139951(2131231472)).m4194iLI(roundImageView3);
                appCompatTextView5.setText(!TextUtils.isEmpty(shiWanTaskItem3.nickName) ? shiWanTaskItem3.nickName : "");
                textView3.setText(TextUtils.isEmpty(shiWanTaskItem3.totalGold) ? "" : shiWanTaskItem3.totalGold);
                textView3.setVisibility(0);
            }
        } else if (!TextUtils.isEmpty(this.f9902iI1iI.taskId)) {
            relativeLayout.setVisibility(0);
            relativeLayout2.setVisibility(0);
            relativeLayout3.setVisibility(0);
            appCompatTextView2.setVisibility(0);
            relativeLayout4.setVisibility(0);
            roundImageView.setImageResource(2131231472);
            appCompatTextView3.setText(R$string.to_be_listed);
            textView.setVisibility(4);
            relativeLayout5.setVisibility(0);
            roundImageView2.setImageResource(2131231472);
            appCompatTextView4.setText(R$string.to_be_listed);
            textView2.setVisibility(8);
            relativeLayout6.setVisibility(0);
            roundImageView3.setImageResource(2131231472);
            appCompatTextView5.setText(R$string.to_be_listed);
            textView3.setVisibility(8);
        }
        if (this.f9902iI1iI.countDownTime > 0) {
            LL1IL ll1il2 = this.f9898I1L11L;
            if (ll1il2 != null) {
                ll1il2.onFinish();
            }
            LL1IL ll1il3 = new LL1IL(this.f9902iI1iI.countDownTime, 1000L, new ILil(textView4, textView5, textView6, textView7));
            this.f9898I1L11L = ll1il3;
            ll1il3.start();
            return;
        }
        textView4.setText("0" + this.f9903ill.getString(R$string.day_countdown));
        textView4.setVisibility(8);
        textView5.setText("00");
        textView6.setText("00");
        textView7.setText("00");
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
    public boolean IL1Iii(TaskCenterItem taskCenterItem, int i) {
        return taskCenterItem.taskItemType == 4;
    }

    public final /* synthetic */ void Lil(RecyclerView recyclerView, RelativeLayout relativeLayout, Object obj) {
        if (obj != null) {
            if (obj instanceof QueryShiWanListResponse) {
                this.f9901LlIl = (QueryShiWanListResponse) obj;
            }
            List<QueryShiWanListResponse.ShiWanTaskItem> list = this.f9901LlIl.taskList;
            if (list == null || list.size() <= 0) {
                this.f9904lliiI1.clear();
                this.f28176LLL.notifyDataSetChanged();
            } else {
                this.f9904lliiI1.clear();
                this.f9904lliiI1.addAll(this.f9901LlIl.taskList);
                this.f28176LLL.notifyDataSetChanged();
            }
        }
        if (this.f9904lliiI1.size() > 0) {
            recyclerView.setVisibility(0);
            relativeLayout.setVisibility(0);
        } else {
            recyclerView.setVisibility(8);
            relativeLayout.setVisibility(8);
        }
    }

    public final /* synthetic */ void LlLI1(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, AppCompatTextView appCompatTextView, EarnPointView earnPointView, TextView textView, Object obj) {
        if (obj == null) {
            this.f9899IIiI = null;
            earnPointView.setVisibility(8);
            if (this.f9902iI1iI == null) {
                relativeLayout.setVisibility(8);
                appCompatTextView.setVisibility(8);
                textView.setText(R$string.trial_mission_tasks);
                return;
            }
            return;
        }
        if (obj instanceof QueryShiWanMultipleDetailResponse) {
            this.f9899IIiI = (QueryShiWanMultipleDetailResponse) obj;
            relativeLayout.setVisibility(0);
            relativeLayout2.setVisibility(0);
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(this.f9899IIiI.beginTimeLocal + "-" + this.f9899IIiI.endTimeLocal);
            earnPointView.setVisibility(0);
            earnPointView.setData(this.f9899IIiI);
            textView.setText(R$string.shiwan_earn_point);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final /* synthetic */ void m8262Ll1(View view) {
        QueryShiWanTopDetailResponse queryShiWanTopDetailResponse = this.f9902iI1iI;
        if (queryShiWanTopDetailResponse == null || TextUtils.isEmpty(queryShiWanTopDetailResponse.linkUrl)) {
            return;
        }
        llliI.m8555lLi1LL(this.f9903ill, "2", this.f9902iI1iI.linkUrl);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x050e  */
    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ILil(com.zhy.adapter.recyclerview.base.ViewHolder r42, com.novelah.page.task.TaskCenterItem r43, int r44) {
        /*
            Method dump skipped, instruction units count: 1536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.task.item.TaskCenterShiWanDelagate.ILil(com.zhy.adapter.recyclerview.base.ViewHolder, com.novelah.page.task.TaskCenterItem, int):void");
    }

    public TaskCenterShiWanDelagate(Activity activity, LifecycleOwner lifecycleOwner, BaseFragment baseFragment) {
        this.f9903ill = activity;
        this.f9905 = lifecycleOwner;
        this.f9900L11 = baseFragment;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8263lIiI(View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            QueryShiWanTopDetailResponse queryShiWanTopDetailResponse = this.f9902iI1iI;
            String str = "";
            if (queryShiWanTopDetailResponse != null) {
                if (!TextUtils.isEmpty(queryShiWanTopDetailResponse.taskRule)) {
                    IL1Iii.C0067IL1Iii c0067IL1IiiM2538IiL = new IL1Iii.C0067IL1Iii(this.f9903ill).Ilil(Boolean.FALSE).m2545lLi1LL(false).m2538IiL(Boolean.TRUE);
                    Activity activity = this.f9903ill;
                    if (!TextUtils.isEmpty(this.f9902iI1iI.taskRule)) {
                        str = this.f9902iI1iI.taskRule;
                    }
                    c0067IL1IiiM2538IiL.ILil(new TaskShiWanRulesDialog(activity, str)).show();
                    return;
                }
                return;
            }
            QueryShiWanMultipleDetailResponse queryShiWanMultipleDetailResponse = this.f9899IIiI;
            if (queryShiWanMultipleDetailResponse != null && !TextUtils.isEmpty(queryShiWanMultipleDetailResponse.taskRule)) {
                IL1Iii.C0067IL1Iii c0067IL1IiiM2538IiL2 = new IL1Iii.C0067IL1Iii(this.f9903ill).Ilil(Boolean.FALSE).m2545lLi1LL(false).m2538IiL(Boolean.TRUE);
                Activity activity2 = this.f9903ill;
                if (!TextUtils.isEmpty(this.f9899IIiI.taskRule)) {
                    str = this.f9899IIiI.taskRule;
                }
                c0067IL1IiiM2538IiL2.ILil(new TaskShiWanRulesDialog(activity2, str)).show();
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        LL1IL ll1il;
        if (event.getTargetState() == Lifecycle.State.DESTROYED && (ll1il = this.f9898I1L11L) != null) {
            ll1il.cancel();
            this.f9898I1L11L = null;
        }
    }
}
