package LLl;

import android.app.Activity;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.base.BaseFragment;
import com.novelah.adapter.BaseRecyclerAdapter;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.key.LiveDataConst;
import com.novelah.net.response.EarnPointTaskListResp;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import com.novelah.page.task.TaskCenterItem;
import com.novelah.page.task.item.TaskDailyDelegate;
import com.novelah.page.task.net.QueryReadChallengeDetailResp;
import com.novelah.page.task.net.QueryUserMyDailyTaskWapResponse;
import com.novelah.page.task.widget.ReadEarnPointView;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.TaskReadBookOrVideoEarnPoinsView;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import p072L1ILII.IL1Iii;

/* JADX INFO: renamed from: LLl.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class llL1ii implements IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public QueryReadChallengeDetailResp f1637IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BaseFragment f1638L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public BaseRecyclerAdapter f22825LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public QueryUserMyDailyTaskWapResponse f1639LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public List f1640iI1iI = new ArrayList();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f1641ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public QueryEarnPointTaskListResp f1642lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LifecycleOwner f1643;

    public final /* synthetic */ void ILL(RelativeLayout relativeLayout, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView2, ReadEarnPointView readEarnPointView, Object obj) {
        if (obj != null && (obj instanceof QueryEarnPointTaskListResp)) {
            QueryEarnPointTaskListResp queryEarnPointTaskListResp = (QueryEarnPointTaskListResp) obj;
            if (queryEarnPointTaskListResp.getList().size() > 0) {
                relativeLayout.setVisibility(0);
                this.f1642lliiI1 = queryEarnPointTaskListResp;
                for (EarnPointTaskListResp earnPointTaskListResp : queryEarnPointTaskListResp.getList()) {
                    if ("richang_read_earn".equals(earnPointTaskListResp.getTaskClassCode())) {
                        taskReadBookOrVideoEarnPoinsView.setVisibility(0);
                        taskReadBookOrVideoEarnPoinsView.setData(earnPointTaskListResp, EarnPointTaskPosition.TASK_PAGE);
                    }
                    if ("richang_playlet_earn".equals(earnPointTaskListResp.getTaskClassCode())) {
                        if (this.f1642lliiI1.getList().size() > 1) {
                            taskReadBookOrVideoEarnPoinsView2.setBackground(null);
                        } else {
                            taskReadBookOrVideoEarnPoinsView2.setBackground(ContextCompat.getDrawable(this.f1641ill, R$drawable.bg_read_earn_point));
                        }
                        taskReadBookOrVideoEarnPoinsView2.setVisibility(0);
                        taskReadBookOrVideoEarnPoinsView2.setData(earnPointTaskListResp, EarnPointTaskPosition.TASK_PAGE);
                    }
                }
                return;
            }
        }
        if (this.f1639LlIl == null && this.f1637IIiI == null) {
            readEarnPointView.setVisibility(8);
            relativeLayout.setVisibility(8);
        }
        this.f1637IIiI = null;
        readEarnPointView.setVisibility(8);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final /* synthetic */ void m2284L11I(RelativeLayout relativeLayout, RecyclerView recyclerView, Object obj) {
        if (obj != null) {
            if (obj instanceof QueryUserMyDailyTaskWapResponse) {
                this.f1639LlIl = (QueryUserMyDailyTaskWapResponse) obj;
            }
            List<QueryUserMyDailyTaskWapResponse.DailyTaskItem> list = this.f1639LlIl.list;
            if (list == null || list.size() <= 0) {
                this.f1640iI1iI.clear();
                this.f22825LLL.notifyDataSetChanged();
                recyclerView.setVisibility(8);
                if (this.f1637IIiI == null && this.f1642lliiI1 == null) {
                    relativeLayout.setVisibility(8);
                }
            } else {
                relativeLayout.setVisibility(0);
                recyclerView.setVisibility(0);
                this.f1640iI1iI.clear();
                this.f1640iI1iI.addAll(this.f1639LlIl.list);
                this.f22825LLL.notifyDataSetChanged();
            }
        } else {
            if (this.f1637IIiI == null && this.f1642lliiI1 == null) {
                relativeLayout.setVisibility(8);
            }
            recyclerView.setVisibility(8);
        }
        if (this.f1640iI1iI.size() > 0) {
            relativeLayout.setVisibility(0);
            recyclerView.setVisibility(0);
            return;
        }
        recyclerView.setVisibility(8);
        if (this.f1637IIiI == null && this.f1642lliiI1 == null) {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean IL1Iii(TaskCenterItem taskCenterItem, int i) {
        return taskCenterItem.taskItemType == 6;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final /* synthetic */ void m2286il(ReadEarnPointView readEarnPointView, RelativeLayout relativeLayout, Object obj) {
        if (obj != null && (obj instanceof QueryReadChallengeDetailResp)) {
            readEarnPointView.setVisibility(0);
            relativeLayout.setVisibility(0);
            QueryReadChallengeDetailResp queryReadChallengeDetailResp = (QueryReadChallengeDetailResp) obj;
            this.f1637IIiI = queryReadChallengeDetailResp;
            readEarnPointView.setData(queryReadChallengeDetailResp);
            return;
        }
        if (this.f1639LlIl == null && this.f1642lliiI1 == null) {
            readEarnPointView.setVisibility(8);
            relativeLayout.setVisibility(8);
        }
        this.f1637IIiI = null;
        readEarnPointView.setVisibility(8);
    }

    public llL1ii(Activity activity, LifecycleOwner lifecycleOwner, BaseFragment baseFragment) {
        this.f1641ill = activity;
        this.f1643 = lifecycleOwner;
        this.f1638L11 = baseFragment;
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_daily_task_layout;
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, TaskCenterItem taskCenterItem, int i) {
        final RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.rl_daily_task);
        final ReadEarnPointView readEarnPointView = (ReadEarnPointView) viewHolder.getView(R$id.readEarnPointView);
        final TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView = (TaskReadBookOrVideoEarnPoinsView) viewHolder.getView(R$id.readBookView);
        final TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView2 = (TaskReadBookOrVideoEarnPoinsView) viewHolder.getView(R$id.readVideoView);
        relativeLayout.setVisibility(8);
        final RecyclerView recyclerView = (RecyclerView) viewHolder.getView(R$id.rv_daily_task);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f1641ill, 1, false));
        BaseRecyclerAdapter baseRecyclerAdapter = new BaseRecyclerAdapter(this.f1641ill, this.f1640iI1iI);
        this.f22825LLL = baseRecyclerAdapter;
        baseRecyclerAdapter.addItemViewDelegate(new TaskDailyDelegate(this.f1641ill, this.f1643, this.f1640iI1iI));
        recyclerView.setAdapter(this.f22825LLL);
        if (this.f1640iI1iI.size() > 0) {
            relativeLayout.setVisibility(0);
            recyclerView.setVisibility(0);
        } else {
            recyclerView.setVisibility(8);
            if (this.f1637IIiI == null && this.f1642lliiI1 == null) {
                relativeLayout.setVisibility(8);
            }
        }
        if (this.f1637IIiI != null) {
            readEarnPointView.setVisibility(0);
            relativeLayout.setVisibility(0);
            readEarnPointView.setData(this.f1637IIiI);
        } else {
            readEarnPointView.setVisibility(8);
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterDailyTaskDate.name()).mo15763IL(this.f1643, new Observer() { // from class: LLl.IL丨丨l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22778IL1Iii.m2284L11I(relativeLayout, recyclerView, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.READ_EARN_POINT.name()).mo15763IL(this.f1643, new Observer() { // from class: LLl.Lil
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22796IL1Iii.m2286il(readEarnPointView, relativeLayout, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterEarnPointTask.name()).mo15763IL(this.f1643, new Observer() { // from class: LLl.LlLI1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22799IL1Iii.ILL(relativeLayout, taskReadBookOrVideoEarnPoinsView, taskReadBookOrVideoEarnPoinsView2, readEarnPointView, obj);
            }
        });
    }
}
