package LLl;

import android.app.Activity;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.base.BaseFragment;
import com.novelah.adapter.BaseRecyclerAdapter;
import com.novelah.key.LiveDataConst;
import com.novelah.page.task.TaskCenterItem;
import com.novelah.page.task.net.TaskCenterBoxListResponse;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import p072L1ILII.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iIlLiL implements IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public BaseRecyclerAdapter f1608IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BaseFragment f1609L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TaskCenterBoxListResponse f1610LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f1611ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f1612lliiI1 = new ArrayList();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LifecycleOwner f1613;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m2272IiL(RelativeLayout relativeLayout, RecyclerView recyclerView, Object obj) {
        if (obj != null) {
            if (obj instanceof TaskCenterBoxListResponse) {
                this.f1610LlIl = (TaskCenterBoxListResponse) obj;
            }
            List<TaskCenterBoxListResponse.TaskGiftBox> list = this.f1610LlIl.boxList;
            if (list == null || list.size() <= 0) {
                this.f1612lliiI1.clear();
                this.f1608IIiI.notifyDataSetChanged();
                recyclerView.setVisibility(8);
                relativeLayout.setVisibility(8);
            } else {
                relativeLayout.setVisibility(0);
                recyclerView.setVisibility(0);
                this.f1612lliiI1.clear();
                this.f1612lliiI1.addAll(this.f1610LlIl.boxList);
                this.f1608IIiI.notifyDataSetChanged();
            }
        } else {
            recyclerView.setVisibility(8);
            relativeLayout.setVisibility(8);
        }
        if (this.f1612lliiI1.size() > 0) {
            relativeLayout.setVisibility(0);
            recyclerView.setVisibility(0);
        } else {
            recyclerView.setVisibility(8);
            relativeLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final /* synthetic */ void m2273L11I(Object obj) {
        if (obj == null || !(obj instanceof Integer)) {
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        BaseRecyclerAdapter baseRecyclerAdapter = this.f1608IIiI;
        if (baseRecyclerAdapter != null) {
            baseRecyclerAdapter.notifyItemChanged(iIntValue);
        }
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean IL1Iii(TaskCenterItem taskCenterItem, int i) {
        return taskCenterItem.taskItemType == 3;
    }

    public iIlLiL(Activity activity, LifecycleOwner lifecycleOwner, BaseFragment baseFragment) {
        this.f1611ill = activity;
        this.f1613 = lifecycleOwner;
        this.f1609L11 = baseFragment;
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_gift_layout;
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, TaskCenterItem taskCenterItem, int i) {
        final RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.rl_gift_task);
        relativeLayout.setVisibility(8);
        final RecyclerView recyclerView = (RecyclerView) viewHolder.getView(R$id.rv_gift_task);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f1611ill, 1, false));
        BaseRecyclerAdapter baseRecyclerAdapter = new BaseRecyclerAdapter(this.f1611ill, this.f1612lliiI1);
        this.f1608IIiI = baseRecyclerAdapter;
        baseRecyclerAdapter.addItemViewDelegate(new LIl(this.f1611ill, this.f1612lliiI1, this.f1609L11));
        recyclerView.setAdapter(this.f1608IIiI);
        if (this.f1612lliiI1.size() > 0) {
            relativeLayout.setVisibility(0);
            recyclerView.setVisibility(0);
        } else {
            recyclerView.setVisibility(8);
            relativeLayout.setVisibility(8);
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterGiftBoxListDate.name()).mo15763IL(this.f1613, new Observer() { // from class: LLl.lI丨lii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22817IL1Iii.m2272IiL(relativeLayout, recyclerView, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterGiftRewardPos.name()).mo15763IL(this.f1613, new Observer() { // from class: LLl.iIi1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22806IL1Iii.m2273L11I(obj);
            }
        });
    }
}
