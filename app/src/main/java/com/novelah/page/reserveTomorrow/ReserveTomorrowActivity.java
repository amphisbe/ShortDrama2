package com.novelah.page.reserveTomorrow;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.bumptech.glide.IiL;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseStateLayoutModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.novelah.adapter.BannerReserveUserAdapter;
import com.novelah.adapter.BannerReserveUserHolder;
import com.novelah.dialog.ReserveSuccessDialog;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.DailyTaskReservationDetailResp;
import com.novelah.net.response.DailyTaskReservationReceiveRewardResp;
import com.novelah.net.response.DailyTaskReservationScrollInfoItem;
import com.novelah.net.response.DailyTaskReservationScrollInfoResp;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityReserveTomorrowGoldLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.CalendarRewardHelper;
import com.novelah.util.ILLIi;
import com.novelah.util.LlLI1;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.RepeatReserverEarnPointAdRewardDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.o1.b;
import com.youth.banner.adapter.BannerAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 A2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u0005J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001f\u0010\u0005J/\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00172\u000e\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0014¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0014¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0014¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\bH\u0014¢\u0006\u0004\b-\u0010\u0005R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u000eR\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/novelah/page/reserveTomorrow/ReserveTomorrowActivity;", "Lcom/example/mvvm/base/BaseStateLayoutModelActivity;", "Lcom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel;", "Lcom/novelah/storyon/databinding/ActivityReserveTomorrowGoldLayoutBinding;", "<init>", "()V", "Landroid/view/View;", "v", "", "setAnimator", "(Landroid/view/View;)V", "Lcom/novelah/net/response/DailyTaskReservationDetailResp;", "itemDetail", "setUIState", "(Lcom/novelah/net/response/DailyTaskReservationDetailResp;)V", "", "countDownTime", "startCountDown", "(J)V", "seconds", "", "formatTime", "(J)Ljava/lang/String;", "", "getLayoutRes", "()I", "initView", "initData", "Lcom/drake/statelayout/StateLayout;", "getStateLayout", "()Lcom/drake/statelayout/StateLayout;", "observe", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "onStart", "onResume", "onStop", "onDestroy", "taskID", "I", "", "Lcom/novelah/net/response/DailyTaskReservationScrollInfoItem;", "bannerList", "Ljava/util/List;", "getBannerList", "()Ljava/util/List;", "mDailyTaskReservationDetailResp", "Lcom/novelah/net/response/DailyTaskReservationDetailResp;", "getMDailyTaskReservationDetailResp", "()Lcom/novelah/net/response/DailyTaskReservationDetailResp;", "setMDailyTaskReservationDetailResp", "Lcom/novelah/util/LlLI1;", "countDownTimer", "Lcom/novelah/util/LlLI1;", "Landroid/animation/AnimatorSet;", "animatorSet", "Landroid/animation/AnimatorSet;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReserveTomorrowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowActivity.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,563:1\n19#2,4:564\n1#3:568\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowActivity.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowActivity\n*L\n250#1:564,4\n*E\n"})
public final class ReserveTomorrowActivity extends BaseStateLayoutModelActivity<ReserveTomorrowViewModel, ActivityReserveTomorrowGoldLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private AnimatorSet animatorSet;

    @NotNull
    private final List<DailyTaskReservationScrollInfoItem> bannerList = new ArrayList();

    @Nullable
    private LlLI1 countDownTimer;

    @Nullable
    private DailyTaskReservationDetailResp mDailyTaskReservationDetailResp;
    private int taskID;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/novelah/page/reserveTomorrow/ReserveTomorrowActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        @Nullable
        public final Intent getIntent(@Nullable Context context) {
            return new Intent(context, (Class<?>) ReserveTomorrowActivity.class);
        }

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) ReserveTomorrowActivity.class));
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_reserve_tomorrow_gold_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatTime(long seconds) {
        long j = b.l2;
        long j2 = seconds / j;
        long j3 = 60;
        long j4 = (seconds % j) / j3;
        long j5 = seconds % j3;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j5)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(ReserveTomorrowActivity reserveTomorrowActivity, View view) {
        H5Activity.INSTANCE.open(reserveTomorrowActivity, AbstractC0675.ILil(MainConstant.APP_H5_REWARDRULES));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$3(ReserveTomorrowActivity reserveTomorrowActivity, View view) {
        DailyTaskReservationDetailResp dailyTaskReservationDetailResp = reserveTomorrowActivity.mDailyTaskReservationDetailResp;
        if (dailyTaskReservationDetailResp != null) {
            if (dailyTaskReservationDetailResp.getStatus() == 0 || dailyTaskReservationDetailResp.getStatus() == 3) {
                ((ReserveTomorrowViewModel) reserveTomorrowActivity.getMViewModel()).dailyTaskReservationAdd(reserveTomorrowActivity.taskID);
            } else if (dailyTaskReservationDetailResp.getStatus() == 1) {
                ILLIi.ILil(reserveTomorrowActivity, R$string.key53_fd);
            } else if (dailyTaskReservationDetailResp.getStatus() == 2) {
                ((ReserveTomorrowViewModel) reserveTomorrowActivity.getMViewModel()).dailyTaskReservationReceiveReward(reserveTomorrowActivity.taskID, dailyTaskReservationDetailResp.getRewardId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$4(ReserveTomorrowActivity reserveTomorrowActivity, View view) {
        CalendarRewardHelper calendarRewardHelper = CalendarRewardHelper.INSTANCE;
        if (!calendarRewardHelper.hasCalendarPermission(reserveTomorrowActivity)) {
            calendarRewardHelper.requestCalendarPermission(reserveTomorrowActivity, 1001);
            return;
        }
        if (calendarRewardHelper.hasWrittenEvent(reserveTomorrowActivity)) {
            calendarRewardHelper.deleteRewardEvent(reserveTomorrowActivity);
            ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10455i11i.setText(reserveTomorrowActivity.getString(R$string.key34_fd));
            ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10455i11i.setTextColor(ContextCompat.getColor(reserveTomorrowActivity, R$color.color_fc632d));
            ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f28335iIilII1.setImageResource(R$drawable.ic_bell_orange);
            return;
        }
        calendarRewardHelper.addRewardEvent(reserveTomorrowActivity);
        ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10455i11i.setText(reserveTomorrowActivity.getString(R$string.key54_fd));
        ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10455i11i.setTextColor(ContextCompat.getColor(reserveTomorrowActivity, R$color.color_737373));
        ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f28335iIilII1.setImageResource(R$drawable.ic_bell);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(final ReserveTomorrowActivity reserveTomorrowActivity, View view) {
        AdRewardLoadingDialog.INSTANCE.showDialong(reserveTomorrowActivity, GoogleADConstant.DAILY_REMIND_CLAIM_REWARD_EXTRA_VIDEO, true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.reserveTomorrow.ReserveTomorrowActivity$initView$5$1
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public void dismissAd(boolean isSuccess) {
                if (isSuccess) {
                    ReserveTomorrowActivity.access$getMViewModel(this.this$0).mulRewardConfigReceive();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$11(ReserveTomorrowActivity reserveTomorrowActivity, DailyTaskReservationDetailResp dailyTaskReservationDetailResp) {
        if (dailyTaskReservationDetailResp != null) {
            reserveTomorrowActivity.mDailyTaskReservationDetailResp = dailyTaskReservationDetailResp;
            reserveTomorrowActivity.taskID = dailyTaskReservationDetailResp.getTaskId();
            reserveTomorrowActivity.setUIState(dailyTaskReservationDetailResp);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$15(ReserveTomorrowActivity reserveTomorrowActivity, DailyTaskReservationReceiveRewardResp dailyTaskReservationReceiveRewardResp) {
        if (dailyTaskReservationReceiveRewardResp != null) {
            DailyTaskReservationDetailResp dailyTaskReservationDetailResp = reserveTomorrowActivity.mDailyTaskReservationDetailResp;
            if (dailyTaskReservationDetailResp != null) {
                dailyTaskReservationDetailResp.setStatus(3);
                reserveTomorrowActivity.setUIState(dailyTaskReservationDetailResp);
            }
            ReserveTomorrowViewModel.dailyTaskReservationDetail$default((ReserveTomorrowViewModel) reserveTomorrowActivity.getMViewModel(), false, 1, null);
            RepeatReserverEarnPointAdRewardDialog.INSTANCE.showRepeatReserverEarnPointAdRewardDialog(reserveTomorrowActivity, true, dailyTaskReservationReceiveRewardResp.getMulRewardConfig().getActionId(), dailyTaskReservationReceiveRewardResp.getGold(), dailyTaskReservationReceiveRewardResp.getMulRewardConfig().getMulRewardGold(), dailyTaskReservationReceiveRewardResp.getMulRewardConfig().getMulRemainNum(), GoogleADConstant.DAILY_REMIND_CLAIM_REWARD);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$17(ReserveTomorrowActivity reserveTomorrowActivity, DailyTaskReservationReceiveRewardResp dailyTaskReservationReceiveRewardResp) {
        if (dailyTaskReservationReceiveRewardResp != null) {
            RepeatReserverEarnPointAdRewardDialog.INSTANCE.showRepeatReserverEarnPointAdRewardDialog(reserveTomorrowActivity, false, dailyTaskReservationReceiveRewardResp.getMulRewardConfig().getActionId(), dailyTaskReservationReceiveRewardResp.getGold(), dailyTaskReservationReceiveRewardResp.getMulRewardConfig().getMulRewardGold(), dailyTaskReservationReceiveRewardResp.getMulRewardConfig().getMulRemainNum(), GoogleADConstant.DAILY_REMIND_CLAIM_REWARD_EXTRA_VIDEO);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$9(ReserveTomorrowActivity reserveTomorrowActivity, DailyTaskReservationScrollInfoResp dailyTaskReservationScrollInfoResp) {
        if (dailyTaskReservationScrollInfoResp != null) {
            if (dailyTaskReservationScrollInfoResp.getList().isEmpty()) {
                reserveTomorrowActivity.bannerList.clear();
                BannerAdapter adapter = ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10452ill.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10452ill.setVisibility(8);
            } else {
                reserveTomorrowActivity.bannerList.clear();
                reserveTomorrowActivity.bannerList.addAll(dailyTaskReservationScrollInfoResp.getList());
                BannerAdapter adapter2 = ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10452ill.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyDataSetChanged();
                }
                ((ActivityReserveTomorrowGoldLayoutBinding) reserveTomorrowActivity.getBinding()).f10452ill.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    private final void setAnimator(View v) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, (Property<View, Float>) View.TRANSLATION_Y, 5.0f, -5.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(750L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
        this.animatorSet = animatorSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUIState(DailyTaskReservationDetailResp itemDetail) {
        LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10449iILilI.setText(String.valueOf(itemDetail.getGold()));
        int status = itemDetail.getStatus();
        if (status == 0) {
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10448iI1iI.setImageResource(R$drawable.ic_orange_check);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28337lL.setBackgroundColor(ContextCompat.getColor(this, R$color.color_ffe4db));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28332LLL.setImageResource(R$drawable.ic_orange_check_no);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28331L1iI1.setBackgroundColor(ContextCompat.getColor(this, R$color.color_ffe4db));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10453lliiI1.setImageResource(R$drawable.ic_orange_check_no);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setTextColor(ContextCompat.getColor(this, 2131100058));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setText(getString(R$string.key40_fd));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setBackgroundResource(R$drawable.bg_btn_reserve_red);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28330I1.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28336l1Lll.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28333i1.setVisibility(0);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10442ILLIi.setImageResource(R$drawable.ic_gift_box_no_gold);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28335iIilII1.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10450iiIIi11.setText(getString(R$string.key32_fd));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10450iiIIi11.setTextColor(ContextCompat.getColor(this, R$color.color_9e3d0b));
            CalendarRewardHelper.INSTANCE.deleteRewardEvent(this);
            return;
        }
        if (status == 1) {
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10448iI1iI.setImageResource(R$drawable.ic_orange_check);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28337lL.setBackgroundColor(ContextCompat.getColor(this, R$color.color_fc632d));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28332LLL.setImageResource(R$drawable.ic_orange_check);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28331L1iI1.setBackgroundColor(ContextCompat.getColor(this, R$color.color_ffe4db));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10453lliiI1.setImageResource(R$drawable.ic_orange_check_no);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setTextColor(ContextCompat.getColor(this, R$color.color_989292));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setText(getString(R$string.key37_fd));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setBackgroundResource(R$drawable.bg_btn_reserve_gray);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28330I1.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28336l1Lll.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28333i1.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10442ILLIi.setImageResource(R$drawable.ic_gift_box_no_gold);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setVisibility(0);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28335iIilII1.setVisibility(0);
            if (itemDetail.getCountdowntime() > 0) {
                startCountDown(itemDetail.getCountdowntime());
            }
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10450iiIIi11.setTextColor(ContextCompat.getColor(this, R$color.color_973603));
            CalendarRewardHelper calendarRewardHelper = CalendarRewardHelper.INSTANCE;
            if (calendarRewardHelper.hasCalendarPermission(this) && calendarRewardHelper.hasWrittenEvent(this)) {
                ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setText(getString(R$string.key54_fd));
                ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setTextColor(ContextCompat.getColor(this, R$color.color_737373));
                ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28335iIilII1.setImageResource(R$drawable.ic_bell);
                return;
            } else {
                ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setText(getString(R$string.key34_fd));
                ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setTextColor(ContextCompat.getColor(this, R$color.color_fc632d));
                ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28335iIilII1.setImageResource(R$drawable.ic_bell_orange);
                return;
            }
        }
        if (status == 2) {
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10448iI1iI.setImageResource(R$drawable.ic_orange_check);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28337lL.setBackgroundColor(ContextCompat.getColor(this, R$color.color_fc632d));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28332LLL.setImageResource(R$drawable.ic_orange_check);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28331L1iI1.setBackgroundColor(ContextCompat.getColor(this, R$color.color_fc632d));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10453lliiI1.setImageResource(R$drawable.ic_orange_check);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setTextColor(ContextCompat.getColor(this, 2131100058));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setText(getString(R$string.key46_fd));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setBackgroundResource(R$drawable.bg_btn_reserve_red);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28330I1.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28336l1Lll.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28333i1.setVisibility(0);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10442ILLIi.setImageResource(R$drawable.ic_gift_box_gold);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28335iIilII1.setVisibility(8);
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10450iiIIi11.setText(getString(R$string.key51_fd));
            ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10450iiIIi11.setTextColor(ContextCompat.getColor(this, R$color.color_973603));
            CalendarRewardHelper.INSTANCE.deleteRewardEvent(this);
            return;
        }
        if (status != 3) {
            return;
        }
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10448iI1iI.setImageResource(R$drawable.ic_orange_check);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28337lL.setBackgroundColor(ContextCompat.getColor(this, R$color.color_ffe4db));
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28332LLL.setImageResource(R$drawable.ic_orange_check_no);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28331L1iI1.setBackgroundColor(ContextCompat.getColor(this, R$color.color_ffe4db));
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10453lliiI1.setImageResource(R$drawable.ic_orange_check_no);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setTextColor(ContextCompat.getColor(this, 2131100058));
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setText(getString(R$string.key47_fd));
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setBackgroundResource(R$drawable.bg_btn_reserve_red);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28330I1.setVisibility(0);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28336l1Lll.setVisibility(0);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28333i1.setVisibility(0);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10442ILLIi.setImageResource(R$drawable.ic_gift_box_no_gold);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setVisibility(8);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28335iIilII1.setVisibility(8);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10450iiIIi11.setText(getString(R$string.key32_fd));
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10450iiIIi11.setTextColor(ContextCompat.getColor(this, R$color.color_9e3d0b));
        CalendarRewardHelper.INSTANCE.deleteRewardEvent(this);
    }

    private final void startCountDown(long countDownTime) {
        LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
        this.countDownTimer = new LlLI1(countDownTime) { // from class: com.novelah.page.reserveTomorrow.ReserveTomorrowActivity.startCountDown.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.novelah.util.LlLI1
            public void onFinish() {
                ReserveTomorrowViewModel.dailyTaskReservationDetail$default(ReserveTomorrowActivity.access$getMViewModel(this), false, 1, null);
                ((ActivityReserveTomorrowGoldLayoutBinding) this.getBinding()).f10450iiIIi11.setText(this.getString(R$string.key52_fd, "00:00:00"));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.novelah.util.LlLI1
            public void onTick(long millisUntilFinished) {
                TextView textView = ((ActivityReserveTomorrowGoldLayoutBinding) this.getBinding()).f10450iiIIi11;
                ReserveTomorrowActivity reserveTomorrowActivity = this;
                textView.setText(reserveTomorrowActivity.getString(R$string.key52_fd, reserveTomorrowActivity.formatTime(millisUntilFinished / ((long) 1000))));
            }
        }.start();
    }

    @NotNull
    public final List<DailyTaskReservationScrollInfoItem> getBannerList() {
        return this.bannerList;
    }

    @Nullable
    public final DailyTaskReservationDetailResp getMDailyTaskReservationDetailResp() {
        return this.mDailyTaskReservationDetailResp;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<ReserveTomorrowViewModel> getViewModelClass() {
        return ReserveTomorrowViewModel.class;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1001) {
            Map map = MapsKt.toMap(ArraysKt.zip(permissions, ArraysKt.toTypedArray(grantResults)));
            Integer num = (Integer) map.get("android.permission.WRITE_CALENDAR");
            boolean z = num != null && num.intValue() == 0;
            Integer num2 = (Integer) map.get("android.permission.READ_CALENDAR");
            if (num2 != null) {
                num2.intValue();
            }
            if (z) {
                CalendarRewardHelper.INSTANCE.addRewardEvent(this);
                DailyTaskReservationDetailResp dailyTaskReservationDetailResp = this.mDailyTaskReservationDetailResp;
                if (dailyTaskReservationDetailResp != null) {
                    setUIState(dailyTaskReservationDetailResp);
                    return;
                }
                return;
            }
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.WRITE_CALENDAR")) {
                CalendarRewardHelper.INSTANCE.insertByIntent(this);
            } else {
                ILLIi.I1I(this, getString(R$string.key44_fd));
                CalendarRewardHelper.INSTANCE.jumpToAppSettings(this);
            }
        }
    }

    public final void setMDailyTaskReservationDetailResp(@Nullable DailyTaskReservationDetailResp dailyTaskReservationDetailResp) {
        this.mDailyTaskReservationDetailResp = dailyTaskReservationDetailResp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ReserveTomorrowViewModel access$getMViewModel(ReserveTomorrowActivity reserveTomorrowActivity) {
        return (ReserveTomorrowViewModel) reserveTomorrowActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$12(ReserveTomorrowActivity reserveTomorrowActivity, Boolean bool) {
        if (bool.booleanValue()) {
            ReserveTomorrowViewModel.dailyTaskReservationDetail$default((ReserveTomorrowViewModel) reserveTomorrowActivity.getMViewModel(), false, 1, null);
            ReserveSuccessDialog.INSTANCE.open(reserveTomorrowActivity);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity
    @Nullable
    public StateLayout getStateLayout() {
        return ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f28334iI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        ((ReserveTomorrowViewModel) getMViewModel()).dailyTaskReservationScrollInfo();
        ((ReserveTomorrowViewModel) getMViewModel()).dailyTaskReservationDetail(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10447LlLiLL.f12645LlIl.setImageResource(R$drawable.back);
        int i = 0;
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10447LlLiLL.f12645LlIl.setVisibility(0);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10447LlLiLL.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.reserveTomorrow.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9753ill.finish();
            }
        });
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10447LlLiLL.f12641I1L11L.setVisibility(0);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10447LlLiLL.f12641I1L11L.setText(getString(R$string.rules));
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10447LlLiLL.f12641I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.reserveTomorrow.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReserveTomorrowActivity.initView$lambda$1(this.f9751ill, view);
            }
        });
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10443I.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.reserveTomorrow.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReserveTomorrowActivity.initView$lambda$3(this.f9752ill, view);
            }
        });
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10455i11i.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.reserveTomorrow.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReserveTomorrowActivity.initView$lambda$4(this.f9755ill, view);
            }
        });
        boolean zIsShowAdViewByCode = ADUtil.isShowAdViewByCode(GoogleADConstant.DAILY_REMIND_CLAIM_REWARD_EXTRA_VIDEO);
        if (zIsShowAdViewByCode) {
            ConstraintLayout clBubble = ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10456;
            Intrinsics.checkNotNullExpressionValue(clBubble, "clBubble");
            setAnimator(clBubble);
        }
        ConstraintLayout constraintLayout = ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10456;
        if (!zIsShowAdViewByCode) {
            i = 8;
        }
        constraintLayout.setVisibility(i);
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10456.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.reserveTomorrow.ILL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReserveTomorrowActivity.initView$lambda$5(this.f9748ill, view);
            }
        });
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10452ill.setAdapter(new BannerReserveUserAdapter(this.bannerList) { // from class: com.novelah.page.reserveTomorrow.ReserveTomorrowActivity.initView.6
            @Override // com.youth.banner.holder.IViewHolder
            public void onBindView(BannerReserveUserHolder holder, DailyTaskReservationScrollInfoItem data, int position, int size) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                ReserveTomorrowActivity reserveTomorrowActivity = ReserveTomorrowActivity.this;
                ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(reserveTomorrowActivity).m4203ILl(data.getPhoto()).m139951(R$drawable.bg_banner_default)).Lil(R$drawable.bg_banner_default)).m4194iLI(holder.getCivUserPhoto());
                holder.getTvDes().setText(reserveTomorrowActivity.getString(R$string.key50_fd, data.getNickName(), data.getGoldFormat()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        ReserveTomorrowViewModel reserveTomorrowViewModel = (ReserveTomorrowViewModel) getMViewModel();
        reserveTomorrowViewModel.getVmDailyTaskReservationScrollInfoResp().observe(this, new ReserveTomorrowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.reserveTomorrow.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReserveTomorrowActivity.observe$lambda$18$lambda$9(this.f9747ill, (DailyTaskReservationScrollInfoResp) obj);
            }
        }));
        reserveTomorrowViewModel.getVmDailyTaskReservationDetailResp().observe(this, new ReserveTomorrowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.reserveTomorrow.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReserveTomorrowActivity.observe$lambda$18$lambda$11(this.f9749ill, (DailyTaskReservationDetailResp) obj);
            }
        }));
        reserveTomorrowViewModel.getVmDailyTaskReservationAdd().observe(this, new ReserveTomorrowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.reserveTomorrow.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReserveTomorrowActivity.observe$lambda$18$lambda$12(this.f9746ill, (Boolean) obj);
            }
        }));
        reserveTomorrowViewModel.getVmDailyTaskReservationReceiveReward().observe(this, new ReserveTomorrowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.reserveTomorrow.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReserveTomorrowActivity.observe$lambda$18$lambda$15(this.f9750ill, (DailyTaskReservationReceiveRewardResp) obj);
            }
        }));
        reserveTomorrowViewModel.getVmMulRewardConfigReceiveResp().observe(this, new ReserveTomorrowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.reserveTomorrow.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReserveTomorrowActivity.observe$lambda$18$lambda$17(this.f9754ill, (DailyTaskReservationReceiveRewardResp) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.ADD_CALENDAR, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.reserveTomorrow.ReserveTomorrowActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                CalendarRewardHelper calendarRewardHelper = CalendarRewardHelper.INSTANCE;
                if (!calendarRewardHelper.hasCalendarPermission(this.this$0)) {
                    calendarRewardHelper.requestCalendarPermission(this.this$0, 1001);
                    return;
                }
                calendarRewardHelper.addRewardEvent(this.this$0);
                ((ActivityReserveTomorrowGoldLayoutBinding) this.this$0.getBinding()).f10455i11i.setText(this.this$0.getString(R$string.key54_fd));
                ((ActivityReserveTomorrowGoldLayoutBinding) this.this$0.getBinding()).f10455i11i.setTextColor(ContextCompat.getColor(this.this$0, R$color.color_737373));
                ((ActivityReserveTomorrowGoldLayoutBinding) this.this$0.getBinding()).f28335iIilII1.setImageResource(R$drawable.ic_bell);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10452ill.destroy();
        LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10452ill.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((ActivityReserveTomorrowGoldLayoutBinding) getBinding()).f10452ill.stop();
    }
}
