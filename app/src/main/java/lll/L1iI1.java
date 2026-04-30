package LLl;

import android.app.Activity;
import android.content.Intent;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.task.net.QueryXianShiTaskWapResponse;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import com.safedk.android.utils.Logger;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.List;
import p072L1ILII.IL1Iii;
import p081LllI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class L1iI1 implements IL1Iii {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f1578ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f1579;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean IL1Iii(QueryXianShiTaskWapResponse.TimeLimiterTaskItem timeLimiterTaskItem, int i) {
        return true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final /* synthetic */ void m2245il(QueryXianShiTaskWapResponse.TimeLimiterTaskItem timeLimiterTaskItem, View view) {
        if (AbstractC3169il.I1I(view.getId()) || TextUtils.isEmpty(timeLimiterTaskItem.type)) {
            return;
        }
        String str = timeLimiterTaskItem.type;
        str.getClass();
        switch (str) {
            case "7":
            case "8":
            case "9":
                com.novelah.util.llliI.m8555lLi1LL(this.f1578ill, "2", timeLimiterTaskItem.linkurl + "taskid=" + timeLimiterTaskItem.taskid + "&");
                break;
            case "10":
                if (TextUtils.isEmpty(timeLimiterTaskItem.timeLimtType)) {
                    Activity activity = this.f1578ill;
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Flow));
                    break;
                } else {
                    String str2 = timeLimiterTaskItem.timeLimtType;
                    int iHashCode = str2.hashCode();
                    if (iHashCode == 54) {
                        if (str2.equals("6")) {
                            Activity activity2 = this.f1578ill;
                            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity2, HomeActivity.INSTANCE.getIntent(activity2, HomeActivity.Tab_Flow));
                        }
                        break;
                    } else if (iHashCode == 55) {
                        str2.equals("7");
                        break;
                    }
                }
                break;
            case "20":
                Activity activity3 = this.f1578ill;
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity3, HomeActivity.INSTANCE.getIntent(activity3, HomeActivity.Tab_Invite));
                break;
        }
    }

    public L1iI1(Activity activity, List list) {
        this.f1578ill = activity;
        this.f1579 = list;
    }

    public static /* synthetic */ void Ilil(QueryXianShiTaskWapResponse.TimeLimiterTaskItem timeLimiterTaskItem, TextView textView, ImageView imageView, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        if (timeLimiterTaskItem.isOpen) {
            timeLimiterTaskItem.isOpen = false;
            textView.setMaxLines(2);
            imageView.setImageResource(R$drawable.icon_task_info_down);
        } else {
            timeLimiterTaskItem.isOpen = true;
            textView.setMaxLines(300);
            imageView.setImageResource(R$drawable.icon_task_info_up);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m2241iILLL1(QueryXianShiTaskWapResponse.TimeLimiterTaskItem timeLimiterTaskItem, TextView textView, ImageView imageView, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        if (timeLimiterTaskItem.isOpen) {
            timeLimiterTaskItem.isOpen = false;
            textView.setMaxLines(2);
            imageView.setImageResource(R$drawable.icon_task_info_down);
        } else {
            timeLimiterTaskItem.isOpen = true;
            textView.setMaxLines(300);
            imageView.setImageResource(R$drawable.icon_task_info_up);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m2242lLi1LL(final TextView textView, final ImageView imageView, final QueryXianShiTaskWapResponse.TimeLimiterTaskItem timeLimiterTaskItem) {
        if (textView.getLineCount() > 2) {
            textView.setMaxLines(2);
            imageView.setVisibility(0);
            if (timeLimiterTaskItem.isOpen) {
                imageView.setImageResource(R$drawable.icon_task_info_up);
            } else {
                imageView.setImageResource(R$drawable.icon_task_info_down);
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: LLl.iI丨Li丨lI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    L1iI1.m2241iILLL1(timeLimiterTaskItem, textView, imageView, view);
                }
            });
            textView.setOnClickListener(new View.OnClickListener() { // from class: LLl.丨i1丨1i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    L1iI1.Ilil(timeLimiterTaskItem, textView, imageView, view);
                }
            });
            return;
        }
        imageView.setVisibility(8);
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_time_limited_task_item_layout2;
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, final QueryXianShiTaskWapResponse.TimeLimiterTaskItem timeLimiterTaskItem, int i) {
        CharSequence charSequenceM2853IL;
        TextView textView = (TextView) viewHolder.getView(R$id.tv_task_time);
        TextView textView2 = (TextView) viewHolder.getView(R$id.tv_task_item_name);
        RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.rl_task_gold);
        TextView textView3 = (TextView) viewHolder.getView(R$id.tv_task_item_gold);
        TextView textView4 = (TextView) viewHolder.getView(R$id.tv_task_item_tag);
        final TextView textView5 = (TextView) viewHolder.getView(R$id.tv_task_item_info);
        textView5.setMaxLines(5);
        final ImageView imageView = (ImageView) viewHolder.getView(R$id.iv_task_item_down);
        TextView textView6 = (TextView) viewHolder.getView(R$id.tv_task_item_do);
        View view = viewHolder.getView(R$id.v_item_bottom_line);
        if (this.f1579 != null) {
            if (i == r8.size() - 1) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
        if (!TextUtils.isEmpty(timeLimiterTaskItem.beginTimeLocal) && !TextUtils.isEmpty(timeLimiterTaskItem.endTimeLocal)) {
            textView.setVisibility(0);
            textView.setText(timeLimiterTaskItem.beginTimeLocal + "-" + timeLimiterTaskItem.endTimeLocal);
        } else {
            textView.setVisibility(8);
        }
        textView2.setText(timeLimiterTaskItem.tasktitle);
        CharSequence charSequenceFromHtml = "";
        if (!TextUtils.isEmpty(timeLimiterTaskItem.gold)) {
            relativeLayout.setVisibility(0);
            textView3.setText("+" + timeLimiterTaskItem.gold);
        } else {
            textView3.setText("");
            relativeLayout.setVisibility(8);
        }
        if (!TextUtils.isEmpty(timeLimiterTaskItem.tag)) {
            textView4.setVisibility(0);
            textView4.setText(timeLimiterTaskItem.tag);
        } else {
            textView4.setText("");
            textView4.setVisibility(8);
        }
        try {
            if (TextUtils.isEmpty(timeLimiterTaskItem.taskinro)) {
                charSequenceM2853IL = "";
            } else {
                charSequenceM2853IL = new IL().m2853IL(timeLimiterTaskItem.taskinro);
            }
            textView5.setText(charSequenceM2853IL);
        } catch (Exception unused) {
            if (!TextUtils.isEmpty(timeLimiterTaskItem.taskinro)) {
                charSequenceFromHtml = Html.fromHtml(timeLimiterTaskItem.taskinro);
            }
            textView5.setText(charSequenceFromHtml);
        }
        textView5.setMaxLines(300);
        imageView.setVisibility(8);
        textView5.post(new Runnable() { // from class: LLl.I丨
            @Override // java.lang.Runnable
            public final void run() {
                L1iI1.m2242lLi1LL(textView5, imageView, timeLimiterTaskItem);
            }
        });
        textView6.setOnClickListener(new View.OnClickListener() { // from class: LLl.iiIIi丨11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f1617ill.m2245il(timeLimiterTaskItem, view2);
            }
        });
    }
}
