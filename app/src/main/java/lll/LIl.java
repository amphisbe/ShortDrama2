package LLl;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.example.mvvm.base.BaseFragment;
import com.example.mvvm.utils.AppUtils;
import com.novelah.key.LiveDataConst;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.page.task.dialog.TaskNewRewardGoldDialog;
import com.novelah.page.task.dialog.TaskRankRewardCashDemeterDialog;
import com.novelah.page.task.dialog.TaskRankRewardCashDialog;
import com.novelah.page.task.dialog.TaskRankRewardGoldDemeterDialog;
import com.novelah.page.task.dialog.TaskRankRewardGoldDialog;
import com.novelah.page.task.net.ChatAccessResponse;
import com.novelah.page.task.net.ConfirmOptinListResponse;
import com.novelah.page.task.net.OpenBack;
import com.novelah.page.task.net.ReceiveShiWanMultipleBoxRequest;
import com.novelah.page.task.net.TaskCenterBoxListResponse;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.net.URLEncoder;
import java.util.List;

/* JADX INFO: renamed from: LLl.LI丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class LIl implements p072L1ILII.IL1Iii {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BaseFragment f1580L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f1581ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f1582;

    /* JADX INFO: renamed from: LLl.LI丨l$I1I */
    public class I1I implements J2KCallBackWithT {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TaskCenterBoxListResponse.TaskGiftBox f22785IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f22786ILil;

        public I1I(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i) {
            this.f22785IL1Iii = taskGiftBox;
            this.f22786ILil = i;
        }

        @Override // com.novelah.net.J2KCallBackWithT
        public void backT(Object obj) {
            LIl.this.f1580L11.dismissLoading();
            if (LIl.this.f1581ill.isDestroyed() || LIl.this.f1581ill.isFinishing()) {
                return;
            }
            this.f22785IL1Iii.isOpen = true;
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterGiftRewardPos.name()).I1I(Integer.valueOf(this.f22786ILil));
            TaskNewRewardGoldDialog.Ilil(LIl.this.f1581ill, this.f22785IL1Iii.gold);
        }
    }

    /* JADX INFO: renamed from: LLl.LI丨l$IL1Iii */
    public class IL1Iii implements J2KCallBackWithT {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TaskCenterBoxListResponse.TaskGiftBox f22788IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f22789ILil;

        public IL1Iii(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i) {
            this.f22788IL1Iii = taskGiftBox;
            this.f22789ILil = i;
        }

        @Override // com.novelah.net.J2KCallBackWithT
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void backT(String str) {
            LIl.this.f1580L11.dismissLoading();
            if (LIl.this.f1581ill.isDestroyed() || LIl.this.f1581ill.isFinishing()) {
                return;
            }
            this.f22788IL1Iii.isOpen = true;
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterGiftRewardPos.name()).I1I(Integer.valueOf(this.f22789ILil));
            TaskNewRewardGoldDialog.Ilil(LIl.this.f1581ill, this.f22788IL1Iii.rewardGold);
        }
    }

    /* JADX INFO: renamed from: LLl.LI丨l$ILil */
    public class ILil implements J2KCallBackWithT {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TaskCenterBoxListResponse.TaskGiftBox f22791IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f22792ILil;

        public ILil(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i) {
            this.f22791IL1Iii = taskGiftBox;
            this.f22792ILil = i;
        }

        @Override // com.novelah.net.J2KCallBackWithT
        public void backT(Object obj) {
            LIl.this.f1580L11.dismissLoading();
            if (LIl.this.f1581ill.isDestroyed() || LIl.this.f1581ill.isFinishing()) {
                return;
            }
            this.f22791IL1Iii.isOpen = true;
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterGiftRewardPos.name()).I1I(Integer.valueOf(this.f22792ILil));
            TaskNewRewardGoldDialog.Ilil(LIl.this.f1581ill, this.f22791IL1Iii.rewardGold);
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.REFRESHCOIN.name()).I1I("");
        }
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public boolean IL1Iii(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i) {
        return true;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m2257lL(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox) {
        this.f1580L11.showLoading();
        if (TextUtils.isEmpty(taskGiftBox.chatType) || "whatsapp".equals(taskGiftBox.chatType)) {
            JavaToKotlinNet.INSTANCE.confirmOptin(new J2KCallBackWithT() { // from class: LLl.i1
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f22805IL1Iii.m2256llL1ii((ConfirmOptinListResponse) obj);
                }
            });
        } else {
            JavaToKotlinNet.INSTANCE.chatAccess("task_box", taskGiftBox.chatType, new J2KCallBackWithT() { // from class: LLl.ili丨11
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f22808IL1Iii.m2255lIlii((ChatAccessResponse) obj);
                }
            });
        }
    }

    @Override // p072L1ILII.IL1Iii
    /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
    public void ILil(ViewHolder viewHolder, final TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, final int i) {
        ValueAnimator valueAnimator;
        int i2;
        View view = viewHolder.getView(R$id.v_gift_line);
        TextView textView = (TextView) viewHolder.getView(R$id.tv_gift_title);
        RelativeLayout relativeLayout = (RelativeLayout) viewHolder.getView(R$id.rl_gift_box);
        ImageView imageView = (ImageView) viewHolder.getView(R$id.iv_gift_box);
        TextView textView2 = (TextView) viewHolder.getView(R$id.tv_gift_gold);
        if (viewHolder.itemView.getTag() != null) {
            valueAnimator = (ValueAnimator) viewHolder.itemView.getTag();
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 8.0f, -20.0f, 6.0f, -6.0f, 0.0f, 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(1500L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            viewHolder.itemView.setTag(objectAnimatorOfFloat);
            valueAnimator = objectAnimatorOfFloat;
        }
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (TextUtils.isEmpty(taskGiftBox.rewardBoxType)) {
            i2 = 0;
        } else {
            String str = "";
            if ("shiWanTopTaskBox".equals(taskGiftBox.rewardBoxType)) {
                i2 = 0;
                textView.setText(Html.fromHtml(this.f1581ill.getString(R$string.rank_reward_title, "<font color='#FC5639' >" + taskGiftBox.orderNo + "</font>", "<font color='#FC5639' >" + taskGiftBox.monetaryUnit + taskGiftBox.rewardAmount + "</font>")));
                if (!TextUtils.isEmpty(taskGiftBox.rewardGold)) {
                    str = "+" + taskGiftBox.rewardGold;
                }
                textView2.setText(str);
            } else {
                i2 = 0;
                if ("shiWanMultipleBox".equals(taskGiftBox.rewardBoxType)) {
                    textView.setText(Html.fromHtml(TextUtils.isEmpty(taskGiftBox.content) ? "" : taskGiftBox.content));
                    if (!TextUtils.isEmpty(taskGiftBox.rewardGold)) {
                        str = "+" + taskGiftBox.rewardGold;
                    }
                    textView2.setText(str);
                } else {
                    textView.setText(Html.fromHtml(TextUtils.isEmpty(taskGiftBox.rewardContent) ? "" : taskGiftBox.rewardContent));
                    if (!TextUtils.isEmpty(taskGiftBox.gold)) {
                        str = "+" + taskGiftBox.gold;
                    }
                    textView2.setText(str);
                }
            }
        }
        if (this.f1582 != null) {
            if (i == r4.size() - 1) {
                view.setVisibility(8);
            } else {
                view.setVisibility(i2);
            }
        }
        if (taskGiftBox.isOpen) {
            imageView.setImageResource(R$drawable.icon_gift_box_gray2);
            textView2.setBackground(ContextCompat.getDrawable(this.f1581ill, R$drawable.bg_gift_gold_gray));
            textView2.setTextColor(ContextCompat.getColor(this.f1581ill, R$color.color979797));
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        } else {
            imageView.setImageResource(R$drawable.icon_gift_box2);
            textView2.setBackground(ContextCompat.getDrawable(this.f1581ill, R$drawable.bg_gift_gold));
            textView2.setTextColor(ContextCompat.getColor(this.f1581ill, 2131100058));
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: LLl.iI1i丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f1606ill.I11L(taskGiftBox, i, view2);
            }
        });
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m2254lIiI(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i) {
        this.f1580L11.showLoading();
        JavaToKotlinNet.INSTANCE.saveReceiveReward(taskGiftBox.rewardId, new I1I(taskGiftBox, i));
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final /* synthetic */ void m2255lIlii(ChatAccessResponse chatAccessResponse) {
        this.f1580L11.dismissLoading();
        if (chatAccessResponse == null || this.f1581ill.isDestroyed() || this.f1581ill.isFinishing() || TextUtils.isEmpty(chatAccessResponse.url)) {
            return;
        }
        try {
            com.novelah.util.llliI.m8555lLi1LL(this.f1581ill, "1", chatAccessResponse.url);
        } catch (Exception unused) {
            AppUtils.INSTANCE.startBrowser(chatAccessResponse.url, this.f1581ill);
        }
    }

    public final void llliI(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i) {
        this.f1580L11.showLoading();
        JavaToKotlinNet.INSTANCE.receiveShiWanMultipleBoxRequest(new ReceiveShiWanMultipleBoxRequest(taskGiftBox.id), new IL1Iii(taskGiftBox, i));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final /* synthetic */ void m2256llL1ii(ConfirmOptinListResponse confirmOptinListResponse) {
        this.f1580L11.dismissLoading();
        if (confirmOptinListResponse == null || this.f1581ill.isDestroyed() || this.f1581ill.isFinishing() || TextUtils.isEmpty(confirmOptinListResponse.isOptIn)) {
            return;
        }
        if (!"Y".equals(confirmOptinListResponse.isOptIn)) {
            if (TextUtils.isEmpty(confirmOptinListResponse.whatsappUrl)) {
                return;
            }
            try {
                com.novelah.util.llliI.m8555lLi1LL(this.f1581ill, "1", confirmOptinListResponse.whatsappUrl);
                return;
            } catch (Exception unused) {
                AppUtils.INSTANCE.startBrowser(confirmOptinListResponse.whatsappUrl, this.f1581ill);
                return;
            }
        }
        if (TextUtils.isEmpty(confirmOptinListResponse.linkUrl)) {
            return;
        }
        com.novelah.util.llliI.m8555lLi1LL(this.f1581ill, "2", confirmOptinListResponse.linkUrl + "mobileRegionCode=" + URLEncoder.encode(confirmOptinListResponse.mobileRegionCode) + "&defaultPhone=" + confirmOptinListResponse.defaultPhone + "&");
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m2258l(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i) {
        this.f1580L11.showLoading();
        JavaToKotlinNet.INSTANCE.userReceiveShiWanPaiHangBaoXiang(taskGiftBox.taskIssueId, new ILil(taskGiftBox, i));
    }

    public LIl(Activity activity, List list, BaseFragment baseFragment) {
        this.f1581ill = activity;
        this.f1582 = list;
        this.f1580L11 = baseFragment;
    }

    public final /* synthetic */ void I11L(final TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, final int i, View view) {
        if (!AbstractC3169il.I1I(view.getId()) && !taskGiftBox.isOpen && !TextUtils.isEmpty(taskGiftBox.rewardBoxType)) {
            if ("shiWanTopTaskBox".equals(taskGiftBox.rewardBoxType)) {
                if (taskGiftBox.receiveType == 1) {
                    if (taskGiftBox.sendRewardType.equals("cash")) {
                        TaskRankRewardCashDialog.m8244L11I(this.f1581ill, taskGiftBox, new OpenBack() { // from class: LLl.I1L丨11L
                            @Override // com.novelah.page.task.net.OpenBack
                            public final void open(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox2) {
                                this.f22772IL1Iii.iIi1(taskGiftBox, i, taskGiftBox2);
                            }
                        });
                        return;
                    } else {
                        TaskRankRewardGoldDialog.m8252L11I(this.f1581ill, taskGiftBox, new OpenBack() { // from class: LLl.ILL丨Ii
                            @Override // com.novelah.page.task.net.OpenBack
                            public final void open(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox2) {
                                this.f22775IL1Iii.iIlLiL(taskGiftBox, i, taskGiftBox2);
                            }
                        });
                        return;
                    }
                }
                if (taskGiftBox.sendRewardType.equals("cash")) {
                    TaskRankRewardCashDemeterDialog.m8240L11I(this.f1581ill, taskGiftBox, new OpenBack() { // from class: LLl.l丨丨i11
                        @Override // com.novelah.page.task.net.OpenBack
                        public final void open(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox2) {
                            this.f22826IL1Iii.I11li1(taskGiftBox2);
                        }
                    });
                    return;
                } else {
                    TaskRankRewardGoldDemeterDialog.m8248L11I(this.f1581ill, taskGiftBox, new OpenBack() { // from class: LLl.iIilII1
                        @Override // com.novelah.page.task.net.OpenBack
                        public final void open(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox2) {
                            this.f22807IL1Iii.m2257lL(taskGiftBox2);
                        }
                    });
                    return;
                }
            }
            if ("shiWanMultipleBox".equals(taskGiftBox.rewardBoxType)) {
                llliI(taskGiftBox, i);
            } else {
                m2254lIiI(taskGiftBox, i);
            }
        }
    }

    @Override // p072L1ILII.IL1Iii
    public int I1I() {
        return R$layout.item_gift_reward_layout;
    }

    public final /* synthetic */ void iIi1(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox2) {
        m2258l(taskGiftBox, i);
    }

    public final /* synthetic */ void iIlLiL(TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, int i, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox2) {
        m2258l(taskGiftBox, i);
    }
}
