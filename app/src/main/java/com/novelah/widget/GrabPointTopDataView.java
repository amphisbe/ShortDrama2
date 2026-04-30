package com.novelah.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BillionPointsDetail;
import com.novelah.net.response.BillionPointsUserDetail;
import com.novelah.net.response.DailyTaskBillionPointsScrollInfo;
import com.novelah.net.response.DailyTaskBillionPointsTaskDetailResp;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ViewGrabPointTopDataLayoutBinding;
import com.novelah.util.CalendarRewardHelper;
import com.novelah.util.ILLIi;
import com.smartdigimkt.o1.b;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J%\u00102\u001a\u00020\n2\u0006\u0010+\u001a\u00020.2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0017¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\n2\u0006\u0010+\u001a\u00020.2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\n¢\u0006\u0004\b8\u00107J\r\u00109\u001a\u00020\n¢\u0006\u0004\b9\u00107J\r\u0010:\u001a\u00020\n¢\u0006\u0004\b:\u00107J\u001b\u0010>\u001a\u00020\n2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\n¢\u0006\u0004\b@\u00107J\u000f\u0010A\u001a\u00020\nH\u0014¢\u0006\u0004\bA\u00107R\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lcom/novelah/widget/GrabPointTopDataView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", AdminPermission.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "countDownTime", "", "startCountDown", "(J)V", "seconds", "", "formatTime", "(J)Ljava/lang/String;", "Landroid/view/View;", "v", "setInvestedMoreAnimator", "(Landroid/view/View;)V", "setInvestedAnimator", "view", "", "isRtl", "(Landroid/view/View;)Z", "Landroid/widget/ImageView;", "fingerView", "rippleView", "startFinger", "(Landroid/widget/ImageView;Landroid/view/View;)V", "showRipple", "(Landroid/view/View;Landroid/view/View;)V", "getCountDownTime", "()J", "Landroid/view/View$OnClickListener;", NotificationCompat.CATEGORY_CALL, "setTvJoinOnclick", "(Landroid/view/View$OnClickListener;)V", "periodsRewardPointsFormat", "setLastPeriodsRewardPoints", "(Ljava/lang/String;)V", "Lcom/novelah/net/response/DailyTaskBillionPointsTaskDetailResp;", "taskDetail", "setTaskLastPointUI", "(Lcom/novelah/net/response/DailyTaskBillionPointsTaskDetailResp;)V", "Lcom/novelah/net/response/BillionPointsDetail;", "Lcom/novelah/net/response/BillionPointsUserDetail;", "userDetail", "isEmptyRecentList", "setTaskDetailUI", "(Lcom/novelah/net/response/BillionPointsDetail;Lcom/novelah/net/response/BillionPointsUserDetail;Z)V", "setTaskUserDetailUI", "(Lcom/novelah/net/response/BillionPointsDetail;Lcom/novelah/net/response/BillionPointsUserDetail;)V", "setRemindMeState", "()V", "start", "pause", "stop", "", "Lcom/novelah/net/response/DailyTaskBillionPointsScrollInfo;", "list", "setLeftLoopScrollData", "(Ljava/util/List;)V", "stopCountDown", "onDetachedFromWindow", "Lcom/novelah/storyon/databinding/ViewGrabPointTopDataLayoutBinding;", "binding", "Lcom/novelah/storyon/databinding/ViewGrabPointTopDataLayoutBinding;", "Lcom/novelah/util/LlLI1;", "countDownTimer", "Lcom/novelah/util/LlLI1;", "Landroid/animation/AnimatorSet;", "animatorSetInvestedMore", "Landroid/animation/AnimatorSet;", "animatorSetInvested", "Landroid/animation/ObjectAnimator;", "animator", "Landroid/animation/ObjectAnimator;", "mCountDownTime", "J", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabPointTopDataView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointTopDataView.kt\ncom/novelah/widget/GrabPointTopDataView\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,712:1\n10#2,2:713\n10#2,2:715\n10#2,2:717\n10#2,2:719\n10#2,2:721\n*S KotlinDebug\n*F\n+ 1 GrabPointTopDataView.kt\ncom/novelah/widget/GrabPointTopDataView\n*L\n269#1:713,2\n288#1:715,2\n452#1:717,2\n535#1:719,2\n537#1:721,2\n*E\n"})
public final class GrabPointTopDataView extends RelativeLayout {

    @Nullable
    private ObjectAnimator animator;

    @Nullable
    private AnimatorSet animatorSetInvested;

    @Nullable
    private AnimatorSet animatorSetInvestedMore;

    @NotNull
    private final ViewGrabPointTopDataLayoutBinding binding;

    @Nullable
    private com.novelah.util.LlLI1 countDownTimer;
    private long mCountDownTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GrabPointTopDataView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setInvestedAnimator(View v) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, (Property<View, Float>) View.TRANSLATION_Y, 5.0f, -5.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(750L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
        this.animatorSetInvested = animatorSet;
    }

    private final void setInvestedMoreAnimator(View v) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, (Property<View, Float>) View.TRANSLATION_Y, 5.0f, -5.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(750L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
        this.animatorSetInvestedMore = animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTaskUserDetailUI$lambda$4(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTaskUserDetailUI$lambda$6(View view) {
    }

    private final void showRipple(View fingerView, View rippleView) {
        rippleView.setScaleX(0.0f);
        rippleView.setScaleY(0.0f);
        rippleView.setAlpha(1.0f);
        rippleView.animate().scaleX(3.0f).scaleY(3.0f).alpha(0.0f).setDuration(800L).withEndAction(new Runnable() { // from class: com.novelah.widget.IL丨丨l
            @Override // java.lang.Runnable
            public final void run() {
                GrabPointTopDataView.showRipple$lambda$14();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRipple$lambda$14() {
    }

    private final void startFinger(final ImageView fingerView, final View rippleView) {
        boolean zIsRtl = isRtl(fingerView);
        fingerView.setVisibility(0);
        rippleView.setVisibility(0);
        rippleView.setAlpha(0.0f);
        fingerView.setScaleX(zIsRtl ? -1.0f : 1.0f);
        float f = zIsRtl ? 30.0f : -30.0f;
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(fingerView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, 0.0f, f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, 0.0f, -30.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(800L);
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(2);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.widget.lIi丨I
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                GrabPointTopDataView.startFinger$lambda$13$lambda$12(this.f13765ill, fingerView, rippleView, valueAnimator);
            }
        });
        this.animator = objectAnimatorOfPropertyValuesHolder;
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public final void setTaskUserDetailUI(@NotNull BillionPointsDetail taskDetail, @NotNull BillionPointsUserDetail userDetail) {
        Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
        Intrinsics.checkNotNullParameter(userDetail, "userDetail");
        stopCountDown();
        this.binding.f28830i1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.Lil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointTopDataView.setTaskUserDetailUI$lambda$0(this.f13231ill, view);
            }
        });
        AnimatorSet animatorSet = this.animatorSetInvestedMore;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.animatorSetInvested;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.binding.f12846lliiI1.setVisibility(8);
        this.binding.f12833LlIl.setVisibility(8);
        int taskStatus = userDetail.getTaskStatus();
        if (taskStatus == 0) {
            this.binding.f12838iILilI.setBackground(getContext().getDrawable(R$drawable.btn_bg_grad_red));
            this.binding.f12839iiIIi11.setVisibility(8);
            this.binding.f12844lIIiIlL.setText(getContext().getString(R$string.key61_fd));
            this.binding.f28822I1IILIIL.setVisibility(0);
            TextView tvInvestedMore = this.binding.f28822I1IILIIL;
            Intrinsics.checkNotNullExpressionValue(tvInvestedMore, "tvInvestedMore");
            setInvestedMoreAnimator(tvInvestedMore);
            this.binding.f12843iILiiLl.setText(getContext().getString(R$string.key63_fd, String.valueOf(taskDetail.getCycleDays())));
            this.binding.f28824L1iI1.setVisibility(8);
            this.binding.f28831iI.setBackground(getContext().getDrawable(R$drawable.bg_step_yellow));
            this.binding.f12830I.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            this.binding.f12834LlLiLL.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            ImageViewCompat.setImageTintList(this.binding.f28827LLL, ColorStateList.valueOf(ContextCompat.getColor(getContext(), R$color.color_68280d)));
            ImageViewCompat.setImageTintList(this.binding.f12847li11, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            ImageViewCompat.setImageTintList(this.binding.f12835iI1iI, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            this.binding.f28825LI11.setText(getContext().getString(R$string.key67_fd));
            this.binding.f28828LiL1.setText(getContext().getString(R$string.key68_fd));
            this.binding.f12842i1I1I1l.setText(getContext().getString(R$string.key70_fd));
            this.binding.f12837iI1LI.setText(getContext().getString(R$string.key69_fd));
            this.binding.f28829Liil1L1l.setText(getContext().getString(R$string.key71_fd));
            this.binding.f28826LL.setText(taskDetail.getEndDateFormat());
            this.binding.f12852.setVisibility(8);
            this.binding.f12832LIl.setVisibility(8);
        } else if (taskStatus == 1) {
            this.binding.f12838iILilI.setBackground(getContext().getDrawable(R$drawable.btn_bg_grad_gray));
            this.binding.f12839iiIIi11.setVisibility(0);
            LinearLayout rlInvestedPoints = this.binding.f12839iiIIi11;
            Intrinsics.checkNotNullExpressionValue(rlInvestedPoints, "rlInvestedPoints");
            setInvestedAnimator(rlInvestedPoints);
            this.binding.f28834l1Lll.setText(userDetail.getInvestPointFormat());
            this.binding.f12844lIIiIlL.setText(getContext().getString(R$string.key62_fd));
            this.binding.f28822I1IILIIL.setVisibility(8);
            this.binding.f12843iILiiLl.setText(getContext().getString(R$string.key64_fd));
            this.binding.f28824L1iI1.setVisibility(0);
            this.binding.f28824L1iI1.setText(getContext().getString(R$string.key65_fd, userDetail.getExpectMinReceivePointFormat() + " - " + userDetail.getExpectMaxReceivePointFormat() + " " + getContext().getString(R$string.points)));
            this.binding.f28831iI.setBackground(getContext().getDrawable(R$drawable.bg_step_yellow));
            this.binding.f12830I.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            this.binding.f12834LlLiLL.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            ImageViewCompat.setImageTintList(this.binding.f28827LLL, ColorStateList.valueOf(ContextCompat.getColor(getContext(), R$color.color_68280d)));
            ImageViewCompat.setImageTintList(this.binding.f12847li11, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            ImageViewCompat.setImageTintList(this.binding.f12835iI1iI, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            this.binding.f28825LI11.setText(getContext().getString(R$string.key125_fd));
            this.binding.f28828LiL1.setText(getContext().getString(R$string.key68_fd));
            this.binding.f12842i1I1I1l.setText(getContext().getString(R$string.key70_fd));
            this.binding.f12837iI1LI.setText(getContext().getString(R$string.key69_fd));
            this.binding.f28829Liil1L1l.setText(getContext().getString(R$string.key71_fd));
            this.binding.f28826LL.setText(taskDetail.getEndDateFormat());
            this.binding.f12852.setVisibility(0);
            this.binding.f12832LIl.setVisibility(0);
            this.binding.f128491iIl.setText(getContext().getString(R$string.key72_fd, String.valueOf(taskDetail.getPlayletDuration())));
            this.binding.f12845l.setText(getContext().getString(R$string.key73_fd));
            this.binding.f28835lL.setBackground(getContext().getDrawable(R$drawable.bg_grab_watch_btn_gray));
            this.binding.f28835lL.setTextColor(ContextCompat.getColor(getContext(), R$color.color_FFE6E6));
            this.binding.f28835lL.setText(getContext().getString(R$string.key130_fd));
            this.binding.f12850i11i.setVisibility(8);
            this.binding.f28835lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.LlLI1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabPointTopDataView.setTaskUserDetailUI$lambda$1(this.f13232ill, view);
                }
            });
        } else if (taskStatus == 2) {
            this.binding.f12838iILilI.setBackground(getContext().getDrawable(R$drawable.btn_bg_grad_gray));
            this.binding.f12839iiIIi11.setVisibility(0);
            LinearLayout rlInvestedPoints2 = this.binding.f12839iiIIi11;
            Intrinsics.checkNotNullExpressionValue(rlInvestedPoints2, "rlInvestedPoints");
            setInvestedAnimator(rlInvestedPoints2);
            this.binding.f28834l1Lll.setText(userDetail.getInvestPointFormat());
            this.binding.f12844lIIiIlL.setText(getContext().getString(R$string.key123_fd));
            this.binding.f28822I1IILIIL.setVisibility(8);
            this.binding.f12843iILiiLl.setText(getContext().getString(R$string.key124_fd));
            this.binding.f28824L1iI1.setVisibility(0);
            this.binding.f28824L1iI1.setText(getContext().getString(R$string.key65_fd, userDetail.getExpectMinReceivePointFormat() + " - " + userDetail.getExpectMaxReceivePointFormat() + " " + getContext().getString(R$string.points)));
            this.binding.f28831iI.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            this.binding.f12830I.setBackground(getContext().getDrawable(R$drawable.bg_step_yellow));
            this.binding.f12834LlLiLL.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            ImageViewCompat.setImageTintList(this.binding.f28827LLL, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            ImageViewCompat.setImageTintList(this.binding.f12847li11, ColorStateList.valueOf(ContextCompat.getColor(getContext(), R$color.color_68280d)));
            ImageViewCompat.setImageTintList(this.binding.f12835iI1iI, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            this.binding.f28825LI11.setText(getContext().getString(R$string.key125_fd));
            this.binding.f28828LiL1.setText(taskDetail.getBeginDateFormat());
            this.binding.f12842i1I1I1l.setText(getContext().getString(R$string.key70_fd));
            this.binding.f12837iI1LI.setText(getContext().getString(R$string.key126_fd));
            this.binding.f28829Liil1L1l.setText(getContext().getString(R$string.key71_fd));
            this.binding.f28826LL.setText(taskDetail.getEndDateFormat());
            this.binding.f12852.setVisibility(0);
            this.binding.f12832LIl.setVisibility(0);
            this.binding.f128491iIl.setText(getContext().getString(R$string.key72_fd, String.valueOf(taskDetail.getPlayletDuration())));
            this.binding.f12845l.setText(getContext().getString(R$string.key73_fd));
            int clockInStatus = userDetail.getClockInStatus();
            if (clockInStatus == 0) {
                this.binding.f28835lL.setBackground(getContext().getDrawable(R$drawable.bg_grab_watch_btn_red));
                this.binding.f28835lL.setTextColor(ContextCompat.getColor(getContext(), 2131100058));
                this.binding.f28835lL.setText(getContext().getString(R$string.key131_fd));
                this.binding.f12850i11i.setVisibility(0);
                startCountDown(taskDetail.getCountDownTime());
                this.binding.f28835lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.ll丨L1ii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GrabPointTopDataView.setTaskUserDetailUI$lambda$2(view);
                    }
                });
            } else if (clockInStatus == 1) {
                this.binding.f28835lL.setBackground(getContext().getDrawable(R$drawable.bg_grab_watch_btn_red));
                this.binding.f28835lL.setTextColor(ContextCompat.getColor(getContext(), 2131100058));
                this.binding.f28835lL.setText(getContext().getString(R$string.key120_fd));
                this.binding.f12850i11i.setVisibility(0);
                startCountDown(taskDetail.getCountDownTime());
                this.binding.f28835lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.lI丨lii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GrabPointTopDataView.setTaskUserDetailUI$lambda$3(view);
                    }
                });
                ImageView ivFinger = this.binding.f12833LlIl;
                Intrinsics.checkNotNullExpressionValue(ivFinger, "ivFinger");
                ImageView ivRipple = this.binding.f12846lliiI1;
                Intrinsics.checkNotNullExpressionValue(ivRipple, "ivRipple");
                startFinger(ivFinger, ivRipple);
                this.binding.f12838iILilI.setBackground(getContext().getDrawable(R$drawable.btn_bg_grad_red));
            } else if (clockInStatus == 2) {
                this.binding.f28835lL.setBackground(getContext().getDrawable(R$drawable.bg_grab_watch_btn_gray));
                this.binding.f28835lL.setTextColor(ContextCompat.getColor(getContext(), R$color.color_FFE6E6));
                this.binding.f28835lL.setText(getContext().getString(R$string.key129_fd));
                this.binding.f12850i11i.setVisibility(8);
            }
            if (taskDetail.getRemainClockDays() == 0) {
                this.binding.f28826LL.setText(getContext().getString(R$string.key152_fd));
                this.binding.f12845l.setText(getContext().getString(R$string.key136_fd));
            }
        } else if (taskStatus == 3) {
            this.binding.f12838iILilI.setBackground(getContext().getDrawable(R$drawable.btn_bg_grad_gray));
            this.binding.f12839iiIIi11.setVisibility(0);
            LinearLayout rlInvestedPoints3 = this.binding.f12839iiIIi11;
            Intrinsics.checkNotNullExpressionValue(rlInvestedPoints3, "rlInvestedPoints");
            setInvestedAnimator(rlInvestedPoints3);
            this.binding.f28834l1Lll.setText(userDetail.getInvestPointFormat());
            this.binding.f12844lIIiIlL.setText(getContext().getString(R$string.key62_fd));
            this.binding.f28822I1IILIIL.setVisibility(8);
            this.binding.f12843iILiiLl.setText(getContext().getString(R$string.key64_fd));
            this.binding.f28824L1iI1.setVisibility(0);
            this.binding.f28824L1iI1.setText(getContext().getString(R$string.key65_fd, userDetail.getExpectMinReceivePointFormat() + " - " + userDetail.getExpectMaxReceivePointFormat() + " " + getContext().getString(R$string.points)));
            this.binding.f28831iI.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            this.binding.f12830I.setBackground(getContext().getDrawable(R$drawable.bg_step_yellow));
            this.binding.f12834LlLiLL.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            ImageViewCompat.setImageTintList(this.binding.f28827LLL, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            ImageViewCompat.setImageTintList(this.binding.f12847li11, ColorStateList.valueOf(ContextCompat.getColor(getContext(), R$color.color_68280d)));
            ImageViewCompat.setImageTintList(this.binding.f12835iI1iI, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            this.binding.f28825LI11.setText(getContext().getString(R$string.key125_fd));
            this.binding.f28828LiL1.setText(taskDetail.getBeginDateFormat());
            this.binding.f12842i1I1I1l.setText(getContext().getString(R$string.key70_fd));
            this.binding.f12837iI1LI.setText(getContext().getString(R$string.key126_fd));
            this.binding.f28829Liil1L1l.setText(getContext().getString(R$string.key71_fd));
            this.binding.f28826LL.setText(taskDetail.getEndDateFormat());
            this.binding.f12852.setVisibility(0);
            this.binding.f12832LIl.setVisibility(0);
            this.binding.f128491iIl.setText(getContext().getString(R$string.key72_fd, String.valueOf(taskDetail.getPlayletDuration())));
            this.binding.f12845l.setText(getContext().getString(R$string.key73_fd));
            this.binding.f28835lL.setBackground(getContext().getDrawable(R$drawable.bg_grab_watch_btn_gray));
            this.binding.f28835lL.setTextColor(ContextCompat.getColor(getContext(), R$color.color_FFE6E6));
            this.binding.f28835lL.setText(getContext().getString(R$string.key129_fd));
            this.binding.f12850i11i.setVisibility(8);
            this.binding.f28835lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.iIi1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabPointTopDataView.setTaskUserDetailUI$lambda$4(view);
                }
            });
            if (taskDetail.getRemainClockDays() == 0) {
                this.binding.f28826LL.setText(getContext().getString(R$string.key152_fd));
                this.binding.f12845l.setText(getContext().getString(R$string.key136_fd));
            }
        } else if (taskStatus == 4) {
            this.binding.f12838iILilI.setBackground(getContext().getDrawable(R$drawable.btn_bg_grad_gray));
            this.binding.f12839iiIIi11.setVisibility(0);
            LinearLayout rlInvestedPoints4 = this.binding.f12839iiIIi11;
            Intrinsics.checkNotNullExpressionValue(rlInvestedPoints4, "rlInvestedPoints");
            setInvestedAnimator(rlInvestedPoints4);
            this.binding.f28834l1Lll.setText(userDetail.getInvestPointFormat());
            this.binding.f12844lIIiIlL.setText(getContext().getString(R$string.key123_fd));
            this.binding.f28822I1IILIIL.setVisibility(8);
            this.binding.f12843iILiiLl.setText(getContext().getString(R$string.key124_fd));
            this.binding.f28824L1iI1.setVisibility(0);
            this.binding.f28824L1iI1.setText(getContext().getString(R$string.key65_fd, userDetail.getExpectMinReceivePointFormat() + " - " + userDetail.getExpectMaxReceivePointFormat() + " " + getContext().getString(R$string.points)));
            this.binding.f28831iI.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            this.binding.f12830I.setBackground(getContext().getDrawable(R$drawable.bg_step_yellow));
            this.binding.f12834LlLiLL.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            ImageViewCompat.setImageTintList(this.binding.f28827LLL, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            ImageViewCompat.setImageTintList(this.binding.f12847li11, ColorStateList.valueOf(ContextCompat.getColor(getContext(), R$color.color_68280d)));
            ImageViewCompat.setImageTintList(this.binding.f12835iI1iI, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            this.binding.f28825LI11.setText(getContext().getString(R$string.key125_fd));
            this.binding.f28828LiL1.setText(taskDetail.getBeginDateFormat());
            this.binding.f12842i1I1I1l.setText(getContext().getString(R$string.key70_fd));
            this.binding.f12837iI1LI.setText(getContext().getString(R$string.key126_fd));
            this.binding.f28829Liil1L1l.setText(getContext().getString(R$string.key71_fd));
            this.binding.f28826LL.setText(taskDetail.getEndDateFormat());
            this.binding.f12852.setVisibility(0);
            this.binding.f12832LIl.setVisibility(0);
            this.binding.f128491iIl.setText(getContext().getString(R$string.key132_fd, " " + userDetail.getWatchedVideoCount() + "/" + taskDetail.getRequiredVideoCount()));
            this.binding.f12845l.setText(getContext().getString(R$string.key135_fd));
            this.binding.f28835lL.setBackground(getContext().getDrawable(R$drawable.bg_grab_watch_btn_red));
            this.binding.f28835lL.setTextColor(ContextCompat.getColor(getContext(), 2131100058));
            this.binding.f28835lL.setText(getContext().getString(R$string.key121_fd));
            this.binding.f12850i11i.setVisibility(0);
            startCountDown(taskDetail.getCountDownTime());
            this.binding.f28835lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.iIlLiL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabPointTopDataView.setTaskUserDetailUI$lambda$5(view);
                }
            });
            if (taskDetail.getRemainClockDays() == 0) {
                this.binding.f28826LL.setText(getContext().getString(R$string.key152_fd));
                this.binding.f12845l.setText(getContext().getString(R$string.key136_fd));
            }
        } else if (taskStatus == 6) {
            this.binding.f12838iILilI.setBackground(getContext().getDrawable(R$drawable.btn_bg_grad_gray));
            this.binding.f12839iiIIi11.setVisibility(0);
            LinearLayout rlInvestedPoints5 = this.binding.f12839iiIIi11;
            Intrinsics.checkNotNullExpressionValue(rlInvestedPoints5, "rlInvestedPoints");
            setInvestedAnimator(rlInvestedPoints5);
            this.binding.f28834l1Lll.setText(userDetail.getInvestPointFormat());
            this.binding.f12844lIIiIlL.setText(getContext().getString(R$string.key122_fd));
            this.binding.f28822I1IILIIL.setVisibility(8);
            this.binding.f12843iILiiLl.setText(getContext().getString(R$string.key64_fd));
            this.binding.f28824L1iI1.setVisibility(0);
            this.binding.f28824L1iI1.setText(getContext().getString(R$string.key65_fd, userDetail.getExpectMinReceivePointFormat() + " - " + userDetail.getExpectMaxReceivePointFormat() + " " + getContext().getString(R$string.points)));
            this.binding.f28831iI.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            this.binding.f12830I.setBackground(getContext().getDrawable(R$drawable.bg_step_yellow));
            this.binding.f12834LlLiLL.setBackground(getContext().getDrawable(R$drawable.bg_step_gray));
            ImageViewCompat.setImageTintList(this.binding.f28827LLL, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            ImageViewCompat.setImageTintList(this.binding.f12847li11, ColorStateList.valueOf(ContextCompat.getColor(getContext(), R$color.color_68280d)));
            ImageViewCompat.setImageTintList(this.binding.f12835iI1iI, ColorStateList.valueOf(ContextCompat.getColor(getContext(), 2131099981)));
            this.binding.f28825LI11.setText(getContext().getString(R$string.key125_fd));
            this.binding.f28828LiL1.setText(taskDetail.getBeginDateFormat());
            this.binding.f12842i1I1I1l.setText(getContext().getString(R$string.key129_fd));
            this.binding.f12837iI1LI.setText(getContext().getString(R$string.key68_fd));
            this.binding.f28829Liil1L1l.setText(getContext().getString(R$string.key71_fd));
            this.binding.f28826LL.setText(getContext().getString(R$string.key152_fd));
            this.binding.f12852.setVisibility(0);
            this.binding.f12832LIl.setVisibility(0);
            this.binding.f128491iIl.setText(getContext().getString(R$string.key72_fd, String.valueOf(taskDetail.getPlayletDuration())));
            this.binding.f12845l.setText(getContext().getString(R$string.key136_fd));
            this.binding.f28835lL.setBackground(getContext().getDrawable(R$drawable.bg_grab_watch_btn_gray));
            this.binding.f28835lL.setTextColor(ContextCompat.getColor(getContext(), R$color.color_FFE6E6));
            this.binding.f28835lL.setText(getContext().getString(R$string.key129_fd));
            this.binding.f12850i11i.setVisibility(8);
            this.binding.f28835lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.I11li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabPointTopDataView.setTaskUserDetailUI$lambda$6(view);
                }
            });
        }
        this.binding.f12832LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.丨lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointTopDataView.setTaskUserDetailUI$lambda$7(this.f13850ill, view);
            }
        });
        CalendarRewardHelper calendarRewardHelper = CalendarRewardHelper.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (calendarRewardHelper.hasCalendarPermission(context)) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (calendarRewardHelper.hasWrittenRuleEvent(context2)) {
                this.binding.f12836iIl1il.setText(getContext().getString(R$string.key54_fd));
                this.binding.f28832iIilII1.setImageResource(R$drawable.ic_switch_red);
                return;
            }
        }
        this.binding.f12836iIl1il.setText(getContext().getString(R$string.key128_fd));
        this.binding.f28832iIilII1.setImageResource(R$drawable.ic_switch_no);
    }

    public /* synthetic */ GrabPointTopDataView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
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
    public static final void setTaskUserDetailUI$lambda$2(View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).I1I(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTaskUserDetailUI$lambda$3(View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).I1I(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTaskUserDetailUI$lambda$5(View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).I1I(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTaskUserDetailUI$lambda$7(GrabPointTopDataView grabPointTopDataView, View view) {
        CalendarRewardHelper calendarRewardHelper = CalendarRewardHelper.INSTANCE;
        Context context = grabPointTopDataView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (calendarRewardHelper.hasCalendarPermission(context)) {
            Context context2 = grabPointTopDataView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (calendarRewardHelper.hasWrittenRuleEvent(context2)) {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_CALENDAR, Integer.class).I1I(1);
                return;
            }
        }
        Bus bus2 = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_CALENDAR, Integer.class).I1I(0);
    }

    private final void startCountDown(long countDownTime) {
        com.novelah.util.LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
        this.countDownTimer = new com.novelah.util.LlLI1(countDownTime) { // from class: com.novelah.widget.GrabPointTopDataView.startCountDown.1
            @Override // com.novelah.util.LlLI1
            public void onFinish() {
            }

            @Override // com.novelah.util.LlLI1
            public void onTick(long millisUntilFinished) {
                this.mCountDownTime = millisUntilFinished;
                this.binding.f12850i11i.setText(this.formatTime(millisUntilFinished / ((long) 1000)));
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startFinger$lambda$13$lambda$12(GrabPointTopDataView grabPointTopDataView, ImageView imageView, View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (animation.getAnimatedFraction() > 0.9f) {
            grabPointTopDataView.showRipple(imageView, view);
        }
    }

    /* JADX INFO: renamed from: getCountDownTime, reason: from getter */
    public final long getMCountDownTime() {
        return this.mCountDownTime;
    }

    public final void pause() {
        this.binding.f12840ili11.pause();
    }

    public final void setLastPeriodsRewardPoints(@NotNull String periodsRewardPointsFormat) {
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        this.binding.f28821I1.m8584lLi1LL(periodsRewardPointsFormat, 1500L);
    }

    public final void setLeftLoopScrollData(@NotNull List<DailyTaskBillionPointsScrollInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.binding.f12840ili11.setData(list);
    }

    public final void setRemindMeState() {
        CalendarRewardHelper calendarRewardHelper = CalendarRewardHelper.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (calendarRewardHelper.hasCalendarPermission(context)) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (calendarRewardHelper.hasWrittenRuleEvent(context2)) {
                this.binding.f12836iIl1il.setText(getContext().getString(R$string.key54_fd));
                this.binding.f28832iIilII1.setImageResource(R$drawable.ic_switch_red);
                return;
            }
        }
        this.binding.f12836iIl1il.setText(getContext().getString(R$string.key128_fd));
        this.binding.f28832iIilII1.setImageResource(R$drawable.ic_switch_no);
    }

    public final void setTaskDetailUI(@NotNull BillionPointsDetail taskDetail, @NotNull BillionPointsUserDetail userDetail, boolean isEmptyRecentList) {
        Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
        Intrinsics.checkNotNullParameter(userDetail, "userDetail");
        this.binding.f28833ill1LI1l.setText(getContext().getString(R$string.key58_fd, String.valueOf(taskDetail.getPeriodNo())));
        if ((userDetail.getTaskStatus() != 0 && userDetail.getTaskStatus() != 1) || isEmptyRecentList) {
            this.binding.f28821I1.m8583iILLL1(taskDetail.getPeriodsRewardPointsFormat(), 1500L);
        }
        this.binding.f12851i11LL.setText(getContext().getString(R$string.key60_fd, String.valueOf(taskDetail.getJoinUserCount())));
        this.binding.f128481.setText(getContext().getString(R$string.key57_fd, String.valueOf(taskDetail.getCycleDays())));
    }

    public final void setTaskLastPointUI(@NotNull DailyTaskBillionPointsTaskDetailResp taskDetail) {
        Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
        this.binding.f28833ill1LI1l.setText(getContext().getString(R$string.key58_fd, String.valueOf(taskDetail.getPeriodNo())));
        this.binding.f28821I1.m8584lLi1LL(taskDetail.getPeriodsRewardPointsFormat(), 1500L);
        this.binding.f12851i11LL.setText(getContext().getString(R$string.key60_fd, String.valueOf(taskDetail.getJoinUserCount())));
    }

    public final void setTvJoinOnclick(@NotNull View.OnClickListener call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.binding.f12844lIIiIlL.setOnClickListener(call);
    }

    public final void start() {
        this.binding.f12840ili11.start();
    }

    public final void stop() {
        this.binding.f12840ili11.stop();
    }

    public final void stopCountDown() {
        com.novelah.util.LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GrabPointTopDataView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGrabPointTopDataLayoutBinding viewGrabPointTopDataLayoutBindingInflate = ViewGrabPointTopDataLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = viewGrabPointTopDataLayoutBindingInflate;
        viewGrabPointTopDataLayoutBindingInflate.getRoot();
    }

    private final boolean isRtl(View view) {
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTaskUserDetailUI$lambda$0(GrabPointTopDataView grabPointTopDataView, View view) {
        ILLIi.m8521IL(grabPointTopDataView.getContext(), grabPointTopDataView.getContext().getString(R$string.key133_fd));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTaskUserDetailUI$lambda$1(GrabPointTopDataView grabPointTopDataView, View view) {
        ILLIi.ILil(grabPointTopDataView.getContext(), R$string.key147_fd);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopCountDown();
        AnimatorSet animatorSet = this.animatorSetInvestedMore;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.animatorSetInvested;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }
}
