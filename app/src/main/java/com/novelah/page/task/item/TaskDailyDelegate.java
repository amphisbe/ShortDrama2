package com.novelah.page.task.item;

import android.app.Activity;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.example.mvvm.base.BaseActivity;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.DailyTaskBillionPointsReviveReq;
import com.novelah.net.response.DailyTaskBillionPointsReviveResp;
import com.novelah.page.grabPoints.GrabPointsActivity;
import com.novelah.page.reserveTomorrow.ReserveTomorrowActivity;
import com.novelah.page.task.item.TaskDailyDelegate;
import com.novelah.page.task.net.QueryUserMyDailyTaskWapResponse;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.LL1IL;
import com.novelah.util.SelfActivityManager;
import com.novelah.util.llliI;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.ruite.ad.GoogleADConstant;
import com.thinkup.core.common.om.n;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TaskDailyDelegate implements p072L1ILII.IL1Iii, LifecycleEventObserver {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static boolean f9917LlIl;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public SparseArray f9918L11 = new SparseArray();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9919ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f9920;

    public class IL1Iii implements LL1IL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ TextView f28186I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ LinearLayout f28187IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ TextView f28188ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ QueryUserMyDailyTaskWapResponse.DailyTaskItem f28189Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ TextView f9921IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ TextView f9923lLi1LL;

        public IL1Iii(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem, TextView textView4) {
            this.f28187IL1Iii = linearLayout;
            this.f28188ILil = textView;
            this.f28186I1I = textView2;
            this.f9921IL = textView3;
            this.f28189Ilil = dailyTaskItem;
            this.f9923lLi1LL = textView4;
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void finish() {
            this.f28188ILil.setText("00");
            this.f28186I1I.setText("00");
            this.f9921IL.setText("00");
            this.f28187IL1Iii.setVisibility(8);
            this.f9923lLi1LL.setTextColor(ContextCompat.getColor(TaskDailyDelegate.this.f9919ill, 2131101285));
            this.f9923lLi1LL.setBackground(ContextCompat.getDrawable(TaskDailyDelegate.this.f9919ill, R$drawable.bg_taskcenter_item_right_button));
            this.f28189Ilil.canClick = true;
        }

        @Override // com.novelah.util.LL1IL.IL1Iii
        public void everySecond(long j) {
            StringBuilder sb;
            StringBuilder sb2;
            StringBuilder sb3;
            long j2 = j / n.m;
            long j3 = j % n.m;
            if (j2 < 10) {
                sb = new StringBuilder();
                sb.append("0");
                sb.append(j2);
            } else {
                sb = new StringBuilder();
                sb.append(j2);
                sb.append("");
            }
            String string = sb.toString();
            long j4 = j3 / 60000;
            long j5 = j3 % 60000;
            if (j4 < 10) {
                sb2 = new StringBuilder();
                sb2.append("0");
                sb2.append(j4);
            } else {
                sb2 = new StringBuilder();
                sb2.append(j4);
                sb2.append("");
            }
            String string2 = sb2.toString();
            long j6 = j5 / 1000;
            if (j6 < 10) {
                sb3 = new StringBuilder();
                sb3.append("0");
                sb3.append(j6);
            } else {
                sb3 = new StringBuilder();
                sb3.append(j6);
                sb3.append("");
            }
            String string3 = sb3.toString();
            this.f28187IL1Iii.setVisibility(0);
            this.f28188ILil.setText(string);
            this.f28186I1I.setText(string2);
            this.f9921IL.setText(string3);
            if (!"19".equals(this.f28189Ilil.type)) {
                this.f28189Ilil.canClick = false;
                this.f9923lLi1LL.setTextColor(ContextCompat.getColor(TaskDailyDelegate.this.f9919ill, R$color.color9F9F9F));
                this.f9923lLi1LL.setBackground(ContextCompat.getDrawable(TaskDailyDelegate.this.f9919ill, R$drawable.bg_taskcenter_item_right_button_gary));
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ void m8276IiL(DailyTaskBillionPointsReviveResp dailyTaskBillionPointsReviveResp) {
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_taskcenter_time_limited_task_item_layout;
    }

    public final /* synthetic */ void Lil(QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem, TextView textView, boolean z) {
        if (!z) {
            GrabPointsActivity.INSTANCE.open(this.f9919ill, false);
            return;
        }
        JavaToKotlinNet.INSTANCE.dailyTaskBillionPointsRevive(new DailyTaskBillionPointsReviveReq(Integer.parseInt(dailyTaskItem.taskid), dailyTaskItem.periodId), new J2KCallBackWithT() { // from class: LLl.l丨liiI1
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                TaskDailyDelegate.m8276IiL((DailyTaskBillionPointsReviveResp) obj);
            }
        });
        SelfActivityManager selfActivityManager = SelfActivityManager.INSTANCE;
        if (selfActivityManager.getTopActivity() == null) {
            f9917LlIl = true;
            return;
        }
        Activity topActivity = selfActivityManager.getTopActivity();
        if (this.f9919ill != topActivity || !(topActivity instanceof BaseActivity)) {
            f9917LlIl = true;
        } else {
            f9917LlIl = false;
            textView.postDelayed(new Runnable() { // from class: LLl.LLL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1592ill.m8281ILl();
                }
            }, 500L);
        }
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean IL1Iii(QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem, int i) {
        return true;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final /* synthetic */ void m8281ILl() {
        GrabPointsActivity.INSTANCE.open(this.f9919ill, true);
    }

    public final /* synthetic */ void LlLI1(final QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem, final TextView textView, View view) {
        if (AbstractC3169il.I1I(view.getId()) || !dailyTaskItem.canClick || TextUtils.isEmpty(dailyTaskItem.type)) {
            return;
        }
        String str = dailyTaskItem.type;
        str.getClass();
        switch (str) {
            case "4":
                llliI.m8553L11I(this.f9919ill, "13", "", "");
                break;
            case "7":
            case "8":
            case "13":
                if (!TextUtils.isEmpty(dailyTaskItem.url)) {
                    llliI.m8555lLi1LL(this.f9919ill, "2", dailyTaskItem.url + "taskid=" + dailyTaskItem.taskid + "&");
                    break;
                }
                break;
            case "14":
                if (!TextUtils.isEmpty(dailyTaskItem.jumto)) {
                    if (!"18".equals(dailyTaskItem.jumto)) {
                        llliI.m8553L11I(this.f9919ill, dailyTaskItem.jumto, dailyTaskItem.url, "");
                        EventUtils.INSTANCE.postJumpEvent(dailyTaskItem.jumto, dailyTaskItem.taskid + "", "Daily_task");
                    } else if (!TextUtils.isEmpty(dailyTaskItem.url)) {
                        llliI.m8555lLi1LL(this.f9919ill, "2", dailyTaskItem.url + "taskid=" + dailyTaskItem.taskid + "&");
                    }
                    break;
                }
                break;
            case "16":
                llliI.m8553L11I(this.f9919ill, "7", "", "");
                break;
            case "18":
                ReserveTomorrowActivity.INSTANCE.open(this.f9919ill);
                break;
            case "19":
                if (dailyTaskItem.status == 4) {
                    AdRewardLoadingDialog.INSTANCE.showDialong(this.f9919ill, GoogleADConstant.SHARE_BILLIONS_REVIVE_REWARD_VIDEO, true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: LLl.L11丨
                        @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
                        public final void dismissAd(boolean z) {
                            this.f22781IL1Iii.Lil(dailyTaskItem, textView, z);
                        }
                    });
                    break;
                } else {
                    GrabPointsActivity.INSTANCE.open(this.f9919ill, false);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(1:4)|5|(2:7|(1:9)(17:11|13|(1:15)(1:16)|17|(2:22|(1:24)(1:25))(1:21)|79|26|(1:28)(1:29)|30|37|(1:44)|45|(3:47|(1:49)(1:50)|51)(1:52)|53|(2:55|(1:63)(1:(1:60)(1:(1:62))))(2:64|(2:66|(1:76)(1:(1:(0)(1:(2:71|(1:73)(0))(1:74)))(1:75))))|77|78))(1:12)|10|13|(0)(0)|17|(3:19|22|(0)(0))(0)|79|26|(0)(0)|30|37|(3:39|42|44)|45|(0)(0)|53|(0)(0)|77|78) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0154, code lost:
    
        if (android.text.TextUtils.isEmpty(r26.taskinro) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0157, code lost:
    
        r11 = android.text.Html.fromHtml(r26.taskinro);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x015d, code lost:
    
        r10.setText(r11);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013f A[Catch: Exception -> 0x014e, TryCatch #0 {Exception -> 0x014e, blocks: (B:26:0x0135, B:30:0x014a, B:29:0x013f), top: B:79:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02c4  */
    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ILil(com.zhy.adapter.recyclerview.base.ViewHolder r25, final com.novelah.page.task.net.QueryUserMyDailyTaskWapResponse.DailyTaskItem r26, int r27) {
        /*
            Method dump skipped, instruction units count: 723
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.task.item.TaskDailyDelegate.ILil(com.zhy.adapter.recyclerview.base.ViewHolder, com.novelah.page.task.net.QueryUserMyDailyTaskWapResponse$DailyTaskItem, int):void");
    }

    public TaskDailyDelegate(Activity activity, LifecycleOwner lifecycleOwner, List list) {
        this.f9919ill = activity;
        this.f9920 = list;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public static /* synthetic */ void Ilil(final TextView textView, final ImageView imageView, final QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem) {
        if (textView.getLineCount() > 2) {
            textView.setMaxLines(2);
            imageView.setVisibility(0);
            if (dailyTaskItem.isOpen) {
                imageView.setImageResource(R$drawable.icon_task_info_up);
            } else {
                imageView.setImageResource(R$drawable.icon_task_info_down);
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: LLl.LlIl丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TaskDailyDelegate.m8275IL(dailyTaskItem, textView, imageView, view);
                }
            });
            textView.setOnClickListener(new View.OnClickListener() { // from class: LLl.IIi丨丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TaskDailyDelegate.m8278iILLL1(dailyTaskItem, textView, imageView, view);
                }
            });
            return;
        }
        imageView.setVisibility(8);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ void m8275IL(QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem, TextView textView, ImageView imageView, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        if (dailyTaskItem.isOpen) {
            dailyTaskItem.isOpen = false;
            textView.setMaxLines(2);
            imageView.setImageResource(R$drawable.icon_task_info_down);
        } else {
            dailyTaskItem.isOpen = true;
            textView.setMaxLines(300);
            imageView.setImageResource(R$drawable.icon_task_info_up);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m8278iILLL1(QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem, TextView textView, ImageView imageView, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        if (dailyTaskItem.isOpen) {
            dailyTaskItem.isOpen = false;
            textView.setMaxLines(2);
            imageView.setImageResource(R$drawable.icon_task_info_down);
        } else {
            dailyTaskItem.isOpen = true;
            textView.setMaxLines(300);
            imageView.setImageResource(R$drawable.icon_task_info_up);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.getTargetState() == Lifecycle.State.DESTROYED) {
            SparseArray sparseArray = this.f9918L11;
            if (sparseArray != null && sparseArray.size() > 0) {
                for (int i = 0; i < this.f9918L11.size(); i++) {
                    SparseArray sparseArray2 = this.f9918L11;
                    LL1IL ll1il = (LL1IL) sparseArray2.get(sparseArray2.keyAt(i));
                    if (ll1il != null) {
                        ll1il.onFinish();
                    }
                }
                return;
            }
            return;
        }
        if (event.getTargetState() == Lifecycle.State.RESUMED && f9917LlIl) {
            f9917LlIl = false;
            GrabPointsActivity.INSTANCE.open(this.f9919ill, true);
        }
    }
}
