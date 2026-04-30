package LLl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.base.BaseFragment;
import com.novelah.adapter.BaseRecyclerAdapter;
import com.novelah.key.LiveDataConst;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.me.UserInfoActivity;
import com.novelah.page.offer.OfferActivity;
import com.novelah.page.task.TaskCenterItem;
import com.novelah.page.task.dialog.TaskNewTaskTipsDialog;
import com.novelah.page.task.net.QueryUserMyNewTaskWapResponse;
import com.novelah.page.task.net.QueryXianShiTaskWapResponse;
import com.novelah.page.task.widget.CenterLayoutManager;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import com.safedk.android.utils.Logger;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: LLl.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class LIll implements p072L1ILII.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public BaseRecyclerAdapter f1583I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public BaseRecyclerAdapter f1584IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BaseFragment f1585L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public QueryUserMyNewTaskWapResponse f22793LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public QueryXianShiTaskWapResponse f1586LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f1588ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LifecycleOwner f1590;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f1589lliiI1 = new ArrayList();

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public List f1587iI1iI = new ArrayList();

    /* JADX INFO: renamed from: LLl.LI丨丨l丨l$IL1Iii */
    public class IL1Iii extends ClickableSpan {
        public IL1Iii() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (AbstractC3169il.I1I(view.getId())) {
                return;
            }
            TaskNewTaskTipsDialog.m8236L11I(LIll.this.f1588ill);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m2263iILLL1(View view) {
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final /* synthetic */ void iIi1(RecyclerView recyclerView, View view, RelativeLayout relativeLayout, Object obj) {
        if (obj != null) {
            if (obj instanceof QueryXianShiTaskWapResponse) {
                this.f1586LlIl = (QueryXianShiTaskWapResponse) obj;
            }
            List<QueryXianShiTaskWapResponse.TimeLimiterTaskItem> list = this.f1586LlIl.itemList;
            if (list == null || list.size() <= 0) {
                this.f1589lliiI1.clear();
                this.f1584IIiI.notifyDataSetChanged();
                recyclerView.setVisibility(8);
                view.setVisibility(8);
            } else {
                recyclerView.setVisibility(0);
                view.setVisibility(0);
                this.f1589lliiI1.clear();
                this.f1589lliiI1.addAll(this.f1586LlIl.itemList);
                this.f1584IIiI.notifyDataSetChanged();
            }
        } else {
            recyclerView.setVisibility(8);
            view.setVisibility(8);
        }
        if (this.f22793LLL == null && this.f1586LlIl == null) {
            relativeLayout.setVisibility(8);
        } else {
            relativeLayout.setVisibility(0);
        }
        if (this.f1587iI1iI.size() == 0 && this.f1589lliiI1.size() == 0) {
            relativeLayout.setVisibility(8);
        } else {
            relativeLayout.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m2267lIiI(QueryUserMyNewTaskWapResponse.NewTaskItem newTaskItem) {
        if (newTaskItem == null || 3 != newTaskItem.taskState || TextUtils.isEmpty(newTaskItem.jumpType)) {
            return;
        }
        LoginUtil loginUtil = LoginUtil.INSTANCE;
        if (loginUtil.isLogin(this.f1588ill)) {
            String str = newTaskItem.jumpType;
            str.getClass();
            switch (str) {
                case "1":
                    Activity activity = this.f1588ill;
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, UserInfoActivity.INSTANCE.getIntent(activity));
                    break;
                case "2":
                    Activity activity2 = this.f1588ill;
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity2, HomeActivity.INSTANCE.getIntent(activity2, HomeActivity.Tab_Book_City));
                    break;
                case "3":
                case "5":
                    Activity activity3 = this.f1588ill;
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity3, HomeActivity.INSTANCE.getIntent(activity3, HomeActivity.Tab_Book_City));
                    p2691lIii.IL1Iii.IL1Iii(LiveDataConst.JumpToLuckyDraw.name()).I1I(newTaskItem.jumpType);
                    break;
                case "4":
                    Activity activity4 = this.f1588ill;
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity4, HomeActivity.INSTANCE.getIntent(activity4, HomeActivity.Tab_Flow));
                    break;
                case "7":
                    if (loginUtil.isLogin(this.f1588ill)) {
                        OfferActivity.INSTANCE.open(this.f1588ill, 3);
                        break;
                    }
                    break;
                case "8":
                    if (loginUtil.isLogin(this.f1588ill)) {
                        OfferActivity.INSTANCE.open(this.f1588ill, 4);
                        break;
                    }
                    break;
                case "13":
                    if (loginUtil.isLogin(this.f1588ill)) {
                        OfferActivity.INSTANCE.open(this.f1588ill, 1);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final /* synthetic */ void m2268lIlii(TextView textView, TextView textView2, RecyclerView recyclerView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView3, TextView textView4, RelativeLayout relativeLayout3, TextView textView5, TextView textView6, final TextView textView7, final ImageView imageView, TextView textView8, RelativeLayout relativeLayout4, Object obj) {
        int i;
        int i2;
        if (obj != null) {
            int i3 = 3;
            if (obj instanceof QueryUserMyNewTaskWapResponse) {
                this.f22793LLL = (QueryUserMyNewTaskWapResponse) obj;
            }
            List<QueryUserMyNewTaskWapResponse.NewTaskItem> list = this.f22793LLL.itemList;
            if (list == null || list.size() <= 0) {
                i = 8;
                this.f1587iI1iI.clear();
                this.f1583I1L11L.notifyDataSetChanged();
                relativeLayout.setVisibility(8);
            } else if (this.f22793LLL.itemList.size() > 1) {
                if (TextUtils.isEmpty(this.f22793LLL.beginTimeLocal) || TextUtils.isEmpty(this.f22793LLL.endTimeLocal)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(this.f22793LLL.beginTimeLocal + "-" + this.f22793LLL.endTimeLocal);
                    textView.setVisibility(0);
                }
                List<QueryUserMyNewTaskWapResponse.NewTaskItem> list2 = this.f22793LLL.itemList;
                if (list2 != null && list2.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    Activity activity = this.f1588ill;
                    String str = this.f22793LLL.itemList.size() + "";
                    QueryUserMyNewTaskWapResponse queryUserMyNewTaskWapResponse = this.f22793LLL;
                    sb.append(activity.getString(R$string.days_must_completed, str, queryUserMyNewTaskWapResponse.totalGold, queryUserMyNewTaskWapResponse.processNum, this.f22793LLL.itemList.size() + ""));
                    sb.append("  ");
                    String string = sb.toString();
                    if (!TextUtils.isEmpty(string)) {
                        SpannableString spannableStringM2259ILl = m2259ILl(this.f1588ill, string, this.f22793LLL.processNum, "#FCA600", 0, 0);
                        spannableStringM2259ILl.setSpan(new com.novelah.page.task.widget.IL1Iii(this.f1588ill, new View.OnClickListener() { // from class: LLl.l1IIi1丨
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                LIll.m2263iILLL1(view);
                            }
                        }), string.length() - 1, string.length(), 17);
                        spannableStringM2259ILl.setSpan(new IL1Iii(), string.length() - 1, string.length(), 33);
                        textView2.setText(spannableStringM2259ILl);
                        textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                }
                this.f1587iI1iI.clear();
                this.f1587iI1iI.addAll(this.f22793LLL.itemList);
                this.f1583I1L11L.notifyDataSetChanged();
                int i4 = 0;
                while (true) {
                    if (i4 >= this.f22793LLL.itemList.size()) {
                        break;
                    }
                    int i5 = i3;
                    if (this.f22793LLL.itemList.get(i4).taskState == i5) {
                        recyclerView.smoothScrollToPosition(i4);
                        break;
                    } else {
                        i4++;
                        i3 = i5;
                    }
                }
                relativeLayout.setVisibility(0);
                i = 8;
                relativeLayout2.setVisibility(8);
            } else {
                final QueryUserMyNewTaskWapResponse.NewTaskItem newTaskItem = this.f22793LLL.itemList.get(0);
                if (TextUtils.isEmpty(this.f22793LLL.beginTimeLocal) || TextUtils.isEmpty(this.f22793LLL.endTimeLocal)) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(this.f22793LLL.beginTimeLocal + "-" + this.f22793LLL.endTimeLocal);
                    textView3.setVisibility(0);
                }
                if (newTaskItem != null) {
                    textView4.setText(newTaskItem.tasktitle);
                    if (TextUtils.isEmpty(newTaskItem.gold)) {
                        textView5.setText("");
                        i2 = 8;
                        relativeLayout3.setVisibility(8);
                    } else {
                        relativeLayout3.setVisibility(0);
                        textView5.setText("+" + newTaskItem.gold);
                        i2 = 8;
                    }
                    if (TextUtils.isEmpty(newTaskItem.tag)) {
                        textView6.setText("");
                        textView6.setVisibility(i2);
                    } else {
                        textView6.setVisibility(0);
                        textView6.setText(newTaskItem.tag);
                    }
                    textView7.setText(newTaskItem.taskinro);
                    textView7.post(new Runnable() { // from class: LLl.L丨1l
                        @Override // java.lang.Runnable
                        public final void run() {
                            LIll.Ilil(textView7, imageView, newTaskItem);
                        }
                    });
                    textView8.setOnClickListener(new View.OnClickListener() { // from class: LLl.丨iI丨丨LLl
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f1647ill.m2269llL1ii(newTaskItem, view);
                        }
                    });
                }
                relativeLayout2.setVisibility(0);
                i = 8;
                relativeLayout.setVisibility(8);
            }
        } else {
            i = 8;
            relativeLayout.setVisibility(8);
        }
        if (this.f22793LLL == null && this.f1586LlIl == null) {
            relativeLayout4.setVisibility(i);
        } else {
            relativeLayout4.setVisibility(0);
        }
        if (this.f1587iI1iI.size() == 0 && this.f1589lliiI1.size() == 0) {
            relativeLayout4.setVisibility(8);
        } else {
            relativeLayout4.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static SpannableString m2259ILl(Context context, String str, String str2, String str3, int i, int i2) {
        SpannableString spannableString = new SpannableString(str);
        try {
            Matcher matcher = Pattern.compile(str2).matcher(str);
            while (matcher.find()) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor(str3));
                SpannableString spannableString2 = new SpannableString(str);
                try {
                    spannableString2.setSpan(foregroundColorSpan, matcher.start() - i, matcher.end() + i2, 33);
                    spannableString = spannableString2;
                } catch (Exception unused) {
                    return spannableString2;
                }
            }
            return spannableString;
        } catch (Exception unused2) {
            return spannableString;
        }
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
    public boolean IL1Iii(TaskCenterItem taskCenterItem, int i) {
        return taskCenterItem.taskItemType == 5;
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, TaskCenterItem taskCenterItem, int i) {
        final RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.rl_time_task);
        relativeLayout.setVisibility(8);
        final RelativeLayout relativeLayout2 = (RelativeLayout) viewHolder.getView(R$id.rl_new_user_task);
        final RelativeLayout relativeLayout3 = (RelativeLayout) viewHolder.getView(R$id.rl_new_user_task_one);
        final TextView textView = (TextView) viewHolder.getView(R$id.tv_task_time_new_task);
        final TextView textView2 = (TextView) viewHolder.getView(R$id.tv_task_item_num);
        TextView textView3 = (TextView) viewHolder.getView(R$id.tv_task_item_do_new_task);
        final RecyclerView recyclerView = (RecyclerView) viewHolder.getView(R$id.rv_new_user_task);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: LLl.丨丨LLlI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f1664ill.LlLI1(view);
            }
        });
        final TextView textView4 = (TextView) viewHolder.getView(R$id.tv_task_time);
        final TextView textView5 = (TextView) viewHolder.getView(R$id.tv_task_item_name);
        final RelativeLayout relativeLayout4 = (RelativeLayout) viewHolder.getView(R$id.rl_task_gold);
        final TextView textView6 = (TextView) viewHolder.getView(R$id.tv_task_item_gold);
        final TextView textView7 = (TextView) viewHolder.getView(R$id.tv_task_item_tag);
        final TextView textView8 = (TextView) viewHolder.getView(R$id.tv_task_item_info);
        final ImageView imageView = (ImageView) viewHolder.getView(R$id.iv_task_item_down);
        final TextView textView9 = (TextView) viewHolder.getView(R$id.tv_task_item_do);
        viewHolder.getView(R$id.v_item_bottom_line);
        recyclerView.setLayoutManager(new CenterLayoutManager(this.f1588ill, 0, false));
        BaseRecyclerAdapter baseRecyclerAdapter = new BaseRecyclerAdapter(this.f1588ill, this.f1587iI1iI);
        this.f1583I1L11L = baseRecyclerAdapter;
        baseRecyclerAdapter.addItemViewDelegate(new iI(this.f1588ill, this.f1587iI1iI));
        recyclerView.setAdapter(this.f1583I1L11L);
        final View view = viewHolder.getView(R$id.view_line);
        final RecyclerView recyclerView2 = (RecyclerView) viewHolder.getView(R$id.rv_limited_task);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f1588ill, 1, false));
        BaseRecyclerAdapter baseRecyclerAdapter2 = new BaseRecyclerAdapter(this.f1588ill, this.f1589lliiI1);
        this.f1584IIiI = baseRecyclerAdapter2;
        baseRecyclerAdapter2.addItemViewDelegate(new L1iI1(this.f1588ill, this.f1589lliiI1));
        recyclerView2.setAdapter(this.f1584IIiI);
        if (this.f22793LLL == null && this.f1586LlIl == null) {
            relativeLayout.setVisibility(8);
        } else {
            relativeLayout.setVisibility(0);
        }
        if (this.f1587iI1iI.size() == 0 && this.f1589lliiI1.size() == 0) {
            relativeLayout.setVisibility(8);
        } else {
            relativeLayout.setVisibility(0);
        }
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterNewTaskDate.name()).mo15763IL(this.f1590, new Observer() { // from class: LLl.丨丨
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22832IL1Iii.m2268lIlii(textView, textView2, recyclerView, relativeLayout2, relativeLayout3, textView4, textView5, relativeLayout4, textView6, textView7, textView8, imageView, textView9, relativeLayout, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterTimeTaskDate.name()).mo15763IL(this.f1590, new Observer() { // from class: LLl.llI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22820IL1Iii.iIi1(recyclerView2, view, relativeLayout, obj);
            }
        });
    }

    public LIll(Activity activity, LifecycleOwner lifecycleOwner, BaseFragment baseFragment) {
        this.f1588ill = activity;
        this.f1590 = lifecycleOwner;
        this.f1585L11 = baseFragment;
    }

    public static /* synthetic */ void Ilil(final TextView textView, final ImageView imageView, final QueryUserMyNewTaskWapResponse.NewTaskItem newTaskItem) {
        if (textView.getLineCount() > 2) {
            textView.setMaxLines(2);
            imageView.setVisibility(0);
            if (newTaskItem.isOpen) {
                imageView.setImageResource(R$drawable.icon_task_info_up);
            } else {
                imageView.setImageResource(R$drawable.icon_task_info_down);
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: LLl.I丨Ii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LIll.m2260IL(newTaskItem, textView, imageView, view);
                }
            });
            return;
        }
        imageView.setVisibility(8);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ void m2260IL(QueryUserMyNewTaskWapResponse.NewTaskItem newTaskItem, TextView textView, ImageView imageView, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        if (newTaskItem.isOpen) {
            newTaskItem.isOpen = false;
            textView.setMaxLines(2);
            imageView.setImageResource(R$drawable.icon_task_info_down);
        } else {
            newTaskItem.isOpen = true;
            textView.setMaxLines(300);
            imageView.setImageResource(R$drawable.icon_task_info_up);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void LlLI1(View view) {
        List<QueryUserMyNewTaskWapResponse.NewTaskItem> list;
        if (!AbstractC3169il.I1I(view.getId()) && (list = this.f22793LLL.itemList) != null && list.size() > 0) {
            for (QueryUserMyNewTaskWapResponse.NewTaskItem newTaskItem : this.f22793LLL.itemList) {
                if (newTaskItem.taskState == 3) {
                    m2267lIiI(newTaskItem);
                    return;
                }
            }
        }
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_time_limited_task_layout;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final /* synthetic */ void m2269llL1ii(QueryUserMyNewTaskWapResponse.NewTaskItem newTaskItem, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        m2267lIiI(newTaskItem);
    }
}
