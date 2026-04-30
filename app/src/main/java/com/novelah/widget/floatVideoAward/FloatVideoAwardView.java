package com.novelah.widget.floatVideoAward;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.Ll1;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.Lil;
import com.novelah.dialog.RewardTaskDialog;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.novelah.page.read.entity.QueryReadRewardTaskInfo;
import com.novelah.page.read.entity.RewardInfo;
import com.novelah.page.read.entity.SaveReadRewardReq;
import com.novelah.page.read.entity.SaveReadRewardResp;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.SelfActivityManager;
import com.novelah.util.llL1ii;
import com.novelah.widget.CircularProgressBar;
import com.novelah.widget.floatVideoAward.FloatVideoAwardView;
import com.novelah.widget.videodragview.VideoDragView;
import com.robinhood.ticker.TickerView;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ\u0010\u00108\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0018\u0010:\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u0001012\u0006\u0010<\u001a\u000203J\u0010\u0010=\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010,J\u0010\u0010>\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010.J\u000e\u0010?\u001a\u0002092\u0006\u0010@\u001a\u00020\u000bJ\b\u0010A\u001a\u000209H\u0002J\u0018\u0010B\u001a\u0002092\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020DH\u0002J\b\u0010F\u001a\u000209H\u0002J\n\u0010G\u001a\u0004\u0018\u00010HH\u0002J\b\u0010I\u001a\u00020\u001eH\u0002J\u000e\u0010J\u001a\u0002092\u0006\u0010K\u001a\u00020\u001eR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010 \u001a\n \"*\u0004\u0018\u00010!0!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006L"}, d2 = {"Lcom/novelah/widget/floatVideoAward/FloatVideoAwardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/lifecycle/LifecycleObserver;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "rlRootFloat", "bgView", "Landroid/view/View;", "rlBg", "Landroid/widget/RelativeLayout;", "tvAwardPoint", "Landroid/widget/TextView;", "tvPoint", "Lcom/robinhood/ticker/TickerView;", "circularProgressBar", "Lcom/novelah/widget/CircularProgressBar;", "ivGoldBox", "Landroid/widget/ImageView;", "ivGoldBoxGrey", "tvGetPoint", "Landroidx/appcompat/widget/AppCompatTextView;", "showGetPoint", "", "noNeedCircular", "valueAnimator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "getValueAnimator", "()Landroid/animation/ValueAnimator;", "setValueAnimator", "(Landroid/animation/ValueAnimator;)V", "Landroid/animation/ValueAnimator;", "progress", "", "singleAnimationFinish", "playItem", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "playItemDerail", "Lcom/novelah/net/response/DetailShortSeriesResp;", "taskId", "mQueryReadRewardResp", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", "mPosition", "Lcom/novelah/key/EarnPointTaskPosition;", "getMPosition", "()Lcom/novelah/key/EarnPointTaskPosition;", "setMPosition", "(Lcom/novelah/key/EarnPointTaskPosition;)V", "initView", "", "setQueryReadRewardResp", "bean", b.b0, "setNowPlayItemByHome", "setNowPlayItem", "setState", "state", "saveReadReward", "saveReadWardById", "playletId", "", "playletEpisodesId", "attachLifecycleObserver", "findLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getOverlapState", "setOverlapState", "isOverlap", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatVideoAwardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatVideoAwardView.kt\ncom/novelah/widget/floatVideoAward/FloatVideoAwardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,456:1\n1#2:457\n*E\n"})
public final class FloatVideoAwardView extends ConstraintLayout implements LifecycleObserver {

    @Nullable
    private View bgView;

    @Nullable
    private CircularProgressBar circularProgressBar;

    @NotNull
    private Context context;

    @Nullable
    private ImageView ivGoldBox;

    @Nullable
    private ImageView ivGoldBoxGrey;

    @Nullable
    private EarnPointTaskPosition mPosition;

    @Nullable
    private QueryReadRewardResp mQueryReadRewardResp;
    private boolean noNeedCircular;

    @Nullable
    private GuessLikeNovelsResp playItem;

    @Nullable
    private DetailShortSeriesResp playItemDerail;
    private float progress;

    @Nullable
    private RelativeLayout rlBg;

    @Nullable
    private ConstraintLayout rlRootFloat;
    private boolean showGetPoint;
    private boolean singleAnimationFinish;
    private int taskId;

    @Nullable
    private TextView tvAwardPoint;

    @Nullable
    private AppCompatTextView tvGetPoint;

    @Nullable
    private TickerView tvPoint;
    private ValueAnimator valueAnimator;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.floatVideoAward.FloatVideoAwardView$saveReadWardById$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/novelah/widget/floatVideoAward/FloatVideoAwardView$saveReadWardById$1", "Lcom/novelah/net/J2KCallBackWithT;", "Lcom/novelah/page/read/entity/SaveReadRewardResp;", "backT", "", "data", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatVideoAwardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatVideoAwardView.kt\ncom/novelah/widget/floatVideoAward/FloatVideoAwardView$saveReadWardById$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,456:1\n376#2,2:457\n*S KotlinDebug\n*F\n+ 1 FloatVideoAwardView.kt\ncom/novelah/widget/floatVideoAward/FloatVideoAwardView$saveReadWardById$1\n*L\n297#1:457,2\n*E\n"})
    public static final class AnonymousClass1 implements J2KCallBackWithT<SaveReadRewardResp> {
        public AnonymousClass1() {
        }

        @Override // com.novelah.net.J2KCallBackWithT
        public void backT(SaveReadRewardResp data) {
            if (data == null) {
                FloatVideoAwardView.this.getValueAnimator().cancel();
                FloatVideoAwardView.this.singleAnimationFinish = false;
                CircularProgressBar circularProgressBar = FloatVideoAwardView.this.circularProgressBar;
                if (circularProgressBar != null) {
                    circularProgressBar.setProgress(0.0f);
                }
                FloatVideoAwardView.this.getValueAnimator().start();
                return;
            }
            if (data.getHighestReward() == 1) {
                FloatVideoAwardView.this.noNeedCircular = true;
                CircularProgressBar circularProgressBar2 = FloatVideoAwardView.this.circularProgressBar;
                if (circularProgressBar2 != null) {
                    circularProgressBar2.setProgressBarColor(FloatVideoAwardView.this.getResources().getColor(2131101226));
                }
            } else {
                FloatVideoAwardView.this.noNeedCircular = false;
            }
            if (data.getExistTask() == 1) {
                ConstraintLayout constraintLayout = FloatVideoAwardView.this.rlRootFloat;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                QueryReadRewardTaskInfo taskInfo = data.getTaskInfo();
                if (taskInfo != null) {
                    final FloatVideoAwardView floatVideoAwardView = FloatVideoAwardView.this;
                    floatVideoAwardView.taskId = taskInfo.getTaskId();
                    TickerView tickerView = floatVideoAwardView.tvPoint;
                    if (tickerView != null) {
                        tickerView.setText(taskInfo.getRemainGold() > 0 ? String.valueOf(taskInfo.getRemainGold()) : "");
                    }
                    if (taskInfo.getRewardInfo() != null) {
                        AppCompatTextView appCompatTextView = floatVideoAwardView.tvGetPoint;
                        if (appCompatTextView != null) {
                            appCompatTextView.setText(floatVideoAwardView.context.getString(R$string.key1_finovel));
                        }
                        AppCompatTextView appCompatTextView2 = floatVideoAwardView.tvGetPoint;
                        if (appCompatTextView2 != null) {
                            appCompatTextView2.setVisibility(floatVideoAwardView.getOverlapState() ? 8 : 0);
                        }
                        floatVideoAwardView.showGetPoint = true;
                        RewardInfo rewardInfo = taskInfo.getRewardInfo();
                        if (rewardInfo != null) {
                            TextView textView = floatVideoAwardView.tvAwardPoint;
                            if (textView != null) {
                                textView.setText(floatVideoAwardView.context.getString(R$string.key2_finovel, String.valueOf(rewardInfo.getRewardGold())));
                            }
                            String strILil = llL1ii.ILil();
                            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
                            if (!Intrinsics.areEqual(strILil, mMKVUtils.getString(SpKeyConstantKt.SHOW_FLOAT_REWARD_PROGRESS, "")) && !floatVideoAwardView.getOverlapState()) {
                                mMKVUtils.putString(SpKeyConstantKt.SHOW_FLOAT_REWARD_PROGRESS, llL1ii.ILil());
                                TextView textView2 = floatVideoAwardView.tvAwardPoint;
                                if (textView2 != null) {
                                    textView2.setVisibility(0);
                                }
                                floatVideoAwardView.post(new Runnable() { // from class: com.novelah.widget.floatVideoAward.I丨L
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        FloatVideoAwardView.AnonymousClass1.backT$lambda$3$lambda$2$lambda$1(floatVideoAwardView);
                                    }
                                });
                            }
                        }
                    } else {
                        AppCompatTextView appCompatTextView3 = floatVideoAwardView.tvGetPoint;
                        if (appCompatTextView3 != null) {
                            appCompatTextView3.setVisibility(floatVideoAwardView.getOverlapState() ? 8 : 4);
                        }
                        floatVideoAwardView.showGetPoint = false;
                    }
                    ImageView imageView = floatVideoAwardView.ivGoldBoxGrey;
                    if (imageView != null) {
                        imageView.setImageResource(floatVideoAwardView.showGetPoint ? R$drawable.ic_float_video_box : R$drawable.ic_float_video_box_grey);
                    }
                    if (taskInfo.isCompleted() == 1) {
                        floatVideoAwardView.noNeedCircular = true;
                        CircularProgressBar circularProgressBar3 = floatVideoAwardView.circularProgressBar;
                        if (circularProgressBar3 != null) {
                            circularProgressBar3.setProgressBarColor(floatVideoAwardView.getResources().getColor(2131101226));
                        }
                    } else {
                        floatVideoAwardView.noNeedCircular = false;
                        CircularProgressBar circularProgressBar4 = floatVideoAwardView.circularProgressBar;
                        if (circularProgressBar4 != null) {
                            circularProgressBar4.setProgressBarColor(floatVideoAwardView.getResources().getColor((!floatVideoAwardView.getOverlapState() || floatVideoAwardView.showGetPoint) ? R$color.color_FDD870 : R$color.color_9a855a));
                        }
                    }
                }
            } else {
                ConstraintLayout constraintLayout2 = FloatVideoAwardView.this.rlRootFloat;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
            }
            CircularProgressBar circularProgressBar5 = FloatVideoAwardView.this.circularProgressBar;
            if (circularProgressBar5 != null) {
                circularProgressBar5.setProgress(0.0f);
            }
            FloatVideoAwardView.this.getValueAnimator().start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final void backT$lambda$3$lambda$2$lambda$1(final com.novelah.widget.floatVideoAward.FloatVideoAwardView r6) {
            /*
                android.view.ViewParent r0 = r6.getParent()
                boolean r1 = r0 instanceof com.novelah.widget.videodragview.VideoDragView
                if (r1 == 0) goto Lb
                com.novelah.widget.videodragview.VideoDragView r0 = (com.novelah.widget.videodragview.VideoDragView) r0
                goto Lc
            Lb:
                r0 = 0
            Lc:
                r1 = 0
                if (r0 == 0) goto L1e
                android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
                boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r3 == 0) goto L1e
                android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
                int r2 = r2.getMarginStart()
                goto L1f
            L1e:
                r2 = r1
            L1f:
                int r3 = r6.getMeasuredWidth()
                int r3 = r2 - r3
                android.content.Context r4 = com.novelah.widget.floatVideoAward.FloatVideoAwardView.access$getContext$p(r6)
                android.content.res.Resources r4 = r4.getResources()
                r5 = 2131166600(0x7f070588, float:1.794745E38)
                int r4 = r4.getDimensionPixelSize(r5)
                int r3 = r3 - r4
                if (r0 == 0) goto L41
                if (r3 >= 0) goto L3a
                r3 = r1
            L3a:
                int r4 = r0.getmTop()
                r0.IL1Iii(r3, r4, r1, r1)
            L41:
                com.novelah.widget.floatVideoAward.l丨Li1LL r1 = new com.novelah.widget.floatVideoAward.l丨Li1LL
                r1.<init>()
                r2 = 2000(0x7d0, double:9.88E-321)
                r6.postDelayed(r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.floatVideoAward.FloatVideoAwardView.AnonymousClass1.backT$lambda$3$lambda$2$lambda$1(com.novelah.widget.floatVideoAward.FloatVideoAwardView):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void backT$lambda$3$lambda$2$lambda$1$lambda$0(FloatVideoAwardView floatVideoAwardView, VideoDragView videoDragView, int i) {
            TextView textView = floatVideoAwardView.tvAwardPoint;
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (videoDragView != null) {
                videoDragView.IL1Iii(i, videoDragView.getmTop(), 0, 0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatVideoAwardView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.valueAnimator = ValueAnimator.ofFloat(0.0f, 100.0f);
        this.context = context;
        initView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachLifecycleObserver$lambda$9(FloatVideoAwardView floatVideoAwardView, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 4) {
            floatVideoAwardView.valueAnimator.pause();
            return;
        }
        if (i == 5) {
            floatVideoAwardView.valueAnimator.pause();
        } else {
            if (i != 6) {
                return;
            }
            floatVideoAwardView.valueAnimator.cancel();
            floatVideoAwardView.setNowPlayItemByHome(null);
            floatVideoAwardView.setNowPlayItem(null);
        }
    }

    private final LifecycleOwner findLifecycleOwner() {
        Object baseContext = this.context;
        while (Ll1.IL1Iii(baseContext)) {
            if (baseContext instanceof LifecycleOwner) {
                return (LifecycleOwner) baseContext;
            }
            ContextWrapper contextWrapper = baseContext instanceof ContextWrapper ? (ContextWrapper) baseContext : null;
            if (contextWrapper == null || (baseContext = contextWrapper.getBaseContext()) == null) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getOverlapState() {
        return MMKVUtils.INSTANCE.getBoolean(SpKeyConstantKt.OPERATE_VIDEO_DRAG_STATE, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(FloatVideoAwardView floatVideoAwardView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        floatVideoAwardView.progress = fFloatValue;
        CircularProgressBar circularProgressBar = floatVideoAwardView.circularProgressBar;
        if (circularProgressBar != null) {
            circularProgressBar.setProgress(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(FloatVideoAwardView floatVideoAwardView, View view) {
        EarnPointTaskPosition earnPointTaskPosition;
        Activity topActivity = SelfActivityManager.INSTANCE.getTopActivity();
        if (topActivity == null || (earnPointTaskPosition = floatVideoAwardView.mPosition) == null) {
            return;
        }
        RewardTaskDialog.Companion.open$default(RewardTaskDialog.INSTANCE, topActivity, "richang_playlet_earn", earnPointTaskPosition, false, 8, null);
    }

    private final void saveReadWardById(long playletId, long playletEpisodesId) {
        this.valueAnimator.cancel();
        this.singleAnimationFinish = false;
        JavaToKotlinNet.INSTANCE.saveReadRewardReq(new SaveReadRewardReq((int) playletId, (int) playletEpisodesId, "playlet", this.taskId), new AnonymousClass1());
    }

    @Nullable
    public final EarnPointTaskPosition getMPosition() {
        return this.mPosition;
    }

    public final ValueAnimator getValueAnimator() {
        return this.valueAnimator;
    }

    public final void setMPosition(@Nullable EarnPointTaskPosition earnPointTaskPosition) {
        this.mPosition = earnPointTaskPosition;
    }

    public final void setNowPlayItem(@Nullable DetailShortSeriesResp bean) {
        LogUtil.INSTANCE.e("DetailShortSeriesResp " + (bean == null));
        this.playItemDerail = bean;
        this.playItem = null;
    }

    public final void setNowPlayItemByHome(@Nullable GuessLikeNovelsResp bean) {
        LogUtil.INSTANCE.e("GuessLikeNovelsResp " + (bean == null));
        this.playItem = bean;
        this.playItemDerail = null;
    }

    public final void setQueryReadRewardResp(@Nullable QueryReadRewardResp bean, @NotNull EarnPointTaskPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.mPosition = position;
        ConstraintLayout constraintLayout = this.rlRootFloat;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        if (bean != null) {
            this.mQueryReadRewardResp = bean;
            if (bean.getExistTask() == 1) {
                ConstraintLayout constraintLayout2 = this.rlRootFloat;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(0);
                }
                QueryReadRewardTaskInfo taskInfo = bean.getTaskInfo();
                if (taskInfo != null) {
                    this.taskId = taskInfo.getTaskId();
                    TickerView tickerView = this.tvPoint;
                    if (tickerView != null) {
                        tickerView.setText(taskInfo.getRemainGold() > 0 ? String.valueOf(taskInfo.getRemainGold()) : "");
                    }
                    if (taskInfo.getRewardInfo() != null) {
                        AppCompatTextView appCompatTextView = this.tvGetPoint;
                        if (appCompatTextView != null) {
                            appCompatTextView.setText(this.context.getString(R$string.key1_finovel));
                        }
                        AppCompatTextView appCompatTextView2 = this.tvGetPoint;
                        if (appCompatTextView2 != null) {
                            appCompatTextView2.setVisibility(getOverlapState() ? 8 : 0);
                        }
                        this.showGetPoint = true;
                    } else {
                        AppCompatTextView appCompatTextView3 = this.tvGetPoint;
                        if (appCompatTextView3 != null) {
                            appCompatTextView3.setVisibility(getOverlapState() ? 8 : 4);
                        }
                        this.showGetPoint = false;
                    }
                    ImageView imageView = this.ivGoldBoxGrey;
                    if (imageView != null) {
                        imageView.setImageResource(this.showGetPoint ? R$drawable.ic_float_video_box : R$drawable.ic_float_video_box_grey);
                    }
                    if (taskInfo.isCompleted() == 1) {
                        this.noNeedCircular = true;
                        CircularProgressBar circularProgressBar = this.circularProgressBar;
                        if (circularProgressBar != null) {
                            circularProgressBar.setProgressBarColor(getResources().getColor(2131101226));
                        }
                    } else {
                        this.noNeedCircular = false;
                        CircularProgressBar circularProgressBar2 = this.circularProgressBar;
                        if (circularProgressBar2 != null) {
                            circularProgressBar2.setProgressBarColor(getResources().getColor((!getOverlapState() || this.showGetPoint) ? R$color.color_FDD870 : R$color.color_9a855a));
                        }
                    }
                }
            } else {
                ConstraintLayout constraintLayout3 = this.rlRootFloat;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(8);
                }
            }
            if (this.valueAnimator.setDuration(bean.getReadSeconds() * 1000) != null) {
                return;
            }
        }
        ConstraintLayout constraintLayout4 = this.rlRootFloat;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        Unit unit = Unit.INSTANCE;
    }

    public final void setState(int state) {
        if (this.mQueryReadRewardResp == null) {
            this.valueAnimator.cancel();
            return;
        }
        long duration = this.valueAnimator.getDuration();
        Intrinsics.checkNotNull(this.mQueryReadRewardResp);
        if (duration < r2.getReadSeconds() * 1000) {
            this.valueAnimator.cancel();
            return;
        }
        if (state == 0) {
            this.valueAnimator.cancel();
            return;
        }
        if (state != 1) {
            if (state != 2) {
                return;
            }
            this.valueAnimator.pause();
        } else if (this.valueAnimator.isPaused()) {
            this.valueAnimator.resume();
        } else {
            if (this.valueAnimator.isRunning()) {
                return;
            }
            this.valueAnimator.start();
        }
    }

    public final void setValueAnimator(ValueAnimator valueAnimator) {
        this.valueAnimator = valueAnimator;
    }

    private final void attachLifecycleObserver() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwnerFindLifecycleOwner = findLifecycleOwner();
        if (lifecycleOwnerFindLifecycleOwner != null && (lifecycle = lifecycleOwnerFindLifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.novelah.widget.floatVideoAward.I1I
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    FloatVideoAwardView.attachLifecycleObserver$lambda$9(this.f13734ill, lifecycleOwner, event);
                }
            });
        }
    }

    private final void initView(Context context) {
        LayoutInflater.from(context).inflate(R$layout.view_float_video_award_layout, (ViewGroup) this, true);
        attachLifecycleObserver();
        this.bgView = findViewById(R$id.bg_view);
        this.rlBg = (RelativeLayout) findViewById(R$id.rl_bg);
        this.rlRootFloat = (ConstraintLayout) findViewById(R$id.rl_root_float);
        this.tvAwardPoint = (TextView) findViewById(R$id.tv_award_point);
        this.circularProgressBar = (CircularProgressBar) findViewById(R$id.circularProgressBar);
        this.tvPoint = (TickerView) findViewById(R$id.tv_point);
        this.ivGoldBox = (ImageView) findViewById(R$id.iv_gold_box);
        this.ivGoldBoxGrey = (ImageView) findViewById(R$id.iv_gold_box_grey);
        this.tvGetPoint = (AppCompatTextView) findViewById(R$id.tv_get_point);
        ConstraintLayout constraintLayout = this.rlRootFloat;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        TextView textView = this.tvAwardPoint;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.widget.floatVideoAward.IL1Iii
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FloatVideoAwardView.initView$lambda$0(this.f13735ill, valueAnimator);
            }
        });
        this.valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.novelah.widget.floatVideoAward.FloatVideoAwardView.initView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                FloatVideoAwardView.this.singleAnimationFinish = true;
                CircularProgressBar circularProgressBar = FloatVideoAwardView.this.circularProgressBar;
                Float fValueOf = circularProgressBar != null ? Float.valueOf(circularProgressBar.getProgress()) : null;
                Intrinsics.checkNotNull(fValueOf);
                if (fValueOf.floatValue() < 100.0f || !FloatVideoAwardView.this.singleAnimationFinish) {
                    return;
                }
                FloatVideoAwardView.this.saveReadReward();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                FloatVideoAwardView.this.singleAnimationFinish = false;
            }
        });
        ConstraintLayout constraintLayout2 = this.rlRootFloat;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.floatVideoAward.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FloatVideoAwardView.initView$lambda$3(this.f13736ill, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveReadReward() {
        String strM4426IL = Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() > 0) {
            GuessLikeNovelsResp guessLikeNovelsResp = this.playItem;
            if (guessLikeNovelsResp != null) {
                if (guessLikeNovelsResp != null) {
                    saveReadWardById(guessLikeNovelsResp.getPlayletId(), guessLikeNovelsResp.getPlayletEpisodesId());
                }
            } else {
                DetailShortSeriesResp detailShortSeriesResp = this.playItemDerail;
                if (detailShortSeriesResp != null && detailShortSeriesResp != null) {
                    saveReadWardById(detailShortSeriesResp.getPlayletId(), detailShortSeriesResp.getLastReadPlayletEpisodesId());
                }
            }
        }
    }

    public final void setOverlapState(boolean isOverlap) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int i;
        int i2 = R$color.color_FDD870;
        ViewGroup.LayoutParams layoutParams3 = null;
        int i3 = 0;
        if (isOverlap) {
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(2131165675);
            View view = this.bgView;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                layoutParams2.width = dimensionPixelSize;
            }
            if (layoutParams2 != null) {
                layoutParams2.height = dimensionPixelSize;
            }
            View view2 = this.bgView;
            if (view2 != null) {
                view2.setLayoutParams(layoutParams2);
            }
            int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(2131165697);
            CircularProgressBar circularProgressBar = this.circularProgressBar;
            if (circularProgressBar != null) {
                layoutParams3 = circularProgressBar.getLayoutParams();
            }
            if (layoutParams3 != null) {
                layoutParams3.width = dimensionPixelSize2;
            }
            if (layoutParams3 != null) {
                layoutParams3.height = dimensionPixelSize2;
            }
            CircularProgressBar circularProgressBar2 = this.circularProgressBar;
            if (circularProgressBar2 != null) {
                circularProgressBar2.setLayoutParams(layoutParams3);
            }
            TickerView tickerView = this.tvPoint;
            if (tickerView != null) {
                tickerView.setVisibility(8);
            }
            ImageView imageView = this.ivGoldBox;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            RelativeLayout relativeLayout = this.rlBg;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            ImageView imageView2 = this.ivGoldBoxGrey;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            AppCompatTextView appCompatTextView = this.tvGetPoint;
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
            ImageView imageView3 = this.ivGoldBoxGrey;
            if (imageView3 != null) {
                if (this.showGetPoint) {
                    i = R$drawable.ic_float_video_box;
                } else {
                    i = R$drawable.ic_float_video_box_grey;
                }
                imageView3.setImageResource(i);
            }
            CircularProgressBar circularProgressBar3 = this.circularProgressBar;
            if (circularProgressBar3 != null) {
                Resources resources = getResources();
                if (this.noNeedCircular) {
                    i2 = 2131101226;
                } else if (!this.showGetPoint) {
                    i2 = R$color.color_9a855a;
                }
                circularProgressBar3.setProgressBarColor(resources.getColor(i2));
            }
            CircularProgressBar circularProgressBar4 = this.circularProgressBar;
            if (circularProgressBar4 != null) {
                circularProgressBar4.setProgressBarWidth(2.0f);
                return;
            }
            return;
        }
        int dimensionPixelSize3 = this.context.getResources().getDimensionPixelSize(2131165732);
        View view3 = this.bgView;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.width = dimensionPixelSize3;
        }
        if (layoutParams != null) {
            layoutParams.height = dimensionPixelSize3;
        }
        View view4 = this.bgView;
        if (view4 != null) {
            view4.setLayoutParams(layoutParams);
        }
        int dimensionPixelSize4 = this.context.getResources().getDimensionPixelSize(2131165735);
        CircularProgressBar circularProgressBar5 = this.circularProgressBar;
        if (circularProgressBar5 != null) {
            layoutParams3 = circularProgressBar5.getLayoutParams();
        }
        if (layoutParams3 != null) {
            layoutParams3.width = dimensionPixelSize4;
        }
        if (layoutParams3 != null) {
            layoutParams3.height = dimensionPixelSize4;
        }
        CircularProgressBar circularProgressBar6 = this.circularProgressBar;
        if (circularProgressBar6 != null) {
            circularProgressBar6.setLayoutParams(layoutParams3);
        }
        TickerView tickerView2 = this.tvPoint;
        if (tickerView2 != null) {
            tickerView2.setVisibility(0);
        }
        ImageView imageView4 = this.ivGoldBox;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.rlBg;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        ImageView imageView5 = this.ivGoldBoxGrey;
        if (imageView5 != null) {
            imageView5.setVisibility(8);
        }
        AppCompatTextView appCompatTextView2 = this.tvGetPoint;
        if (appCompatTextView2 != null) {
            if (!this.showGetPoint) {
                i3 = 4;
            }
            appCompatTextView2.setVisibility(i3);
        }
        CircularProgressBar circularProgressBar7 = this.circularProgressBar;
        if (circularProgressBar7 != null) {
            Resources resources2 = getResources();
            if (this.noNeedCircular) {
                i2 = 2131101226;
            }
            circularProgressBar7.setProgressBarColor(resources2.getColor(i2));
        }
        CircularProgressBar circularProgressBar8 = this.circularProgressBar;
        if (circularProgressBar8 != null) {
            circularProgressBar8.setProgressBarWidth(3.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatVideoAwardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.valueAnimator = ValueAnimator.ofFloat(0.0f, 100.0f);
        this.context = context;
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatVideoAwardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.valueAnimator = ValueAnimator.ofFloat(0.0f, 100.0f);
        this.context = context;
        initView(context);
    }
}
