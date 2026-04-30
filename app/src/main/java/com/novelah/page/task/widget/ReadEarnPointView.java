package com.novelah.page.task.widget;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.facebook.login.widget.ToolTipPopup;
import com.facebook.share.internal.ShareConstants;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.task.adapter.ReadEarnPointAdapter;
import com.novelah.page.task.dialog.JoinReadDialog;
import com.novelah.page.task.net.JoinReadChallengeReq;
import com.novelah.page.task.net.QueryReadChallengeDetailResp;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ItemTaskcenterReadEarnPointLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.LL1IL;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.q0.b;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/novelah/page/task/widget/ReadEarnPointView;", "Landroid/widget/RelativeLayout;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", AdminPermission.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "view", "", "initAnim", "(Landroid/view/View;)V", "Lcom/novelah/page/task/net/QueryReadChallengeDetailResp;", "queryReadChallengeDetailResp", "setData", "(Lcom/novelah/page/task/net/QueryReadChallengeDetailResp;)V", "Landroidx/lifecycle/LifecycleOwner;", ShareConstants.FEED_SOURCE_PARAM, "Landroidx/lifecycle/Lifecycle$Event;", "event", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Landroid/animation/ObjectAnimator;", "rotationXAnimator", "Landroid/animation/ObjectAnimator;", "getRotationXAnimator", "()Landroid/animation/ObjectAnimator;", "setRotationXAnimator", "(Landroid/animation/ObjectAnimator;)V", "Lcom/novelah/util/LL1IL;", "mTimeCount", "Lcom/novelah/util/LL1IL;", "getMTimeCount", "()Lcom/novelah/util/LL1IL;", "setMTimeCount", "(Lcom/novelah/util/LL1IL;)V", "Lcom/novelah/storyon/databinding/ItemTaskcenterReadEarnPointLayoutBinding;", "binding", "Lcom/novelah/storyon/databinding/ItemTaskcenterReadEarnPointLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/ItemTaskcenterReadEarnPointLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/ItemTaskcenterReadEarnPointLayoutBinding;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReadEarnPointView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReadEarnPointView.kt\ncom/novelah/page/task/widget/ReadEarnPointView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1872#2,3:230\n*S KotlinDebug\n*F\n+ 1 ReadEarnPointView.kt\ncom/novelah/page/task/widget/ReadEarnPointView\n*L\n181#1:230,3\n*E\n"})
public final class ReadEarnPointView extends RelativeLayout implements LifecycleEventObserver {

    @NotNull
    private ItemTaskcenterReadEarnPointLayoutBinding binding;

    @Nullable
    private LL1IL mTimeCount;

    @Nullable
    private ObjectAnimator rotationXAnimator;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadEarnPointView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void setData(@Nullable final QueryReadChallengeDetailResp queryReadChallengeDetailResp) {
        int i = 0;
        if (queryReadChallengeDetailResp != null) {
            if (getTag() != null) {
                Object tag = getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.novelah.util.MyTimeCount");
                ((LL1IL) tag).cancel();
                setTag(null);
            }
            if (queryReadChallengeDetailResp.isJoin) {
                this.binding.f12334L11.setVisibility(0);
                this.binding.f12336iI1iI.setText(getContext().getString(R$string.go_get_now));
                this.binding.f12333ILLIi.setText(Html.fromHtml(getContext().getString(R$string.read_earn_tootal_point, "<b><font color='#FF493E' >" + queryReadChallengeDetailResp.curTotalReward + "</font></b>")));
                this.binding.f12336iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.task.widget.ILil
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ReadEarnPointView.setData$lambda$7$lambda$0(this.f9946ill, view);
                    }
                });
                LL1IL ll1il = new LL1IL(queryReadChallengeDetailResp.countDownTime, 1000L, new LL1IL.IL1Iii() { // from class: com.novelah.page.task.widget.ReadEarnPointView$setData$1$2
                    @Override // com.novelah.util.LL1IL.IL1Iii
                    public void finish() {
                        Bus bus = Bus.INSTANCE;
                        p2691lIii.IL1Iii.ILil("REFRESHREAD_EARN_POINT", String.class).I1I("");
                    }

                    @Override // com.novelah.util.LL1IL.IL1Iii
                    public void everySecond(long millisUntilFinished) {
                        StringBuilder sb;
                        StringBuilder sb2;
                        StringBuilder sb3;
                        long j = 3600000;
                        long j2 = millisUntilFinished / j;
                        long j3 = millisUntilFinished % j;
                        if (j2 < 10) {
                            sb = new StringBuilder();
                            sb.append("0");
                        } else {
                            sb = new StringBuilder();
                        }
                        sb.append(j2);
                        String string = sb.toString();
                        long j4 = 60000;
                        long j5 = j3 / j4;
                        long j6 = j3 % j4;
                        if (j5 < 10) {
                            sb2 = new StringBuilder();
                            sb2.append("0");
                        } else {
                            sb2 = new StringBuilder();
                        }
                        sb2.append(j5);
                        String string2 = sb2.toString();
                        long j7 = j6 / ((long) 1000);
                        if (j7 < 10) {
                            sb3 = new StringBuilder();
                            sb3.append("0");
                        } else {
                            sb3 = new StringBuilder();
                        }
                        sb3.append(j7);
                        String str = string + ":" + string2 + ":" + sb3.toString();
                        this.this$0.getBinding().f12331I1L11L.setText(String.valueOf(queryReadChallengeDetailResp.countDownTime));
                        this.this$0.getBinding().f12331I1L11L.setText(Html.fromHtml(this.this$0.getContext().getString(R$string.Reading_Challenge, String.valueOf("<b><font color='#FF493E' >" + str + "</font></b>"))));
                    }
                });
                this.mTimeCount = ll1il;
                ll1il.start();
                setTag(this.mTimeCount);
            } else {
                this.binding.f12334L11.setVisibility(8);
                this.binding.f12331I1L11L.setText(Html.fromHtml(getContext().getString(R$string.hours_resetTime, String.valueOf("<b><font color='#FF493E' >" + queryReadChallengeDetailResp.resetTime + "</font></b>"))));
                this.binding.f12333ILLIi.setText(getContext().getString(R$string.join_challenge_get_point, queryReadChallengeDetailResp.totalReward));
                this.binding.f12336iI1iI.setText(getContext().getString(R$string.join_the_challenge));
                this.binding.f12336iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.task.widget.I1I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ReadEarnPointView.setData$lambda$7$lambda$1(this.f9942ill, queryReadChallengeDetailResp, view);
                    }
                });
            }
            this.binding.f12335LlIl.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            this.binding.f12335LlIl.setAdapter(new ReadEarnPointAdapter(queryReadChallengeDetailResp.rewardItems, queryReadChallengeDetailResp.curStage));
            List<QueryReadChallengeDetailResp.RewardItemsDTO> rewardItems = queryReadChallengeDetailResp.rewardItems;
            if (rewardItems != null) {
                try {
                    Intrinsics.checkNotNullExpressionValue(rewardItems, "rewardItems");
                    Iterator<T> it = rewardItems.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        }
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        QueryReadChallengeDetailResp.RewardItemsDTO rewardItemsDTO = (QueryReadChallengeDetailResp.RewardItemsDTO) next;
                        if (i < queryReadChallengeDetailResp.curStage && rewardItemsDTO.rewardStatus == 0) {
                            break;
                        } else {
                            i = i2;
                        }
                    }
                    if (i == -1) {
                        int size = rewardItems.size();
                        int i3 = queryReadChallengeDetailResp.curStage;
                        if (size == i3 || i3 > 0) {
                            this.binding.f12335LlIl.scrollToPosition(i3 - 1);
                        }
                    } else {
                        this.binding.f12335LlIl.scrollToPosition(i);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.binding.f28731LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.task.widget.I丨L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReadEarnPointView.setData$lambda$7$lambda$6(this.f9947ill, view);
                }
            });
            ImageView ivGoldChallenge = this.binding.f12337ill;
            Intrinsics.checkNotNullExpressionValue(ivGoldChallenge, "ivGoldChallenge");
            initAnim(ivGoldChallenge);
        }
    }

    public /* synthetic */ ReadEarnPointView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void initAnim(View view) {
        this.rotationXAnimator = ObjectAnimator.ofFloat(view, "rotationX", 0.0f, 360.0f, 0.0f, 360.0f, 360.0f, 0.0f, 360.0f, 0.0f);
        view.setCameraDistance(getResources().getDisplayMetrics().density * 10000);
        ObjectAnimator objectAnimator = this.rotationXAnimator;
        if (objectAnimator != null) {
            objectAnimator.setDuration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
        }
        ObjectAnimator objectAnimator2 = this.rotationXAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator3 = this.rotationXAnimator;
        if (objectAnimator3 != null) {
            objectAnimator3.setStartDelay(1000L);
        }
        ObjectAnimator objectAnimator4 = this.rotationXAnimator;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$7$lambda$1(ReadEarnPointView readEarnPointView, QueryReadChallengeDetailResp queryReadChallengeDetailResp, View view) {
        JavaToKotlinNet.INSTANCE.joinReadChallenge(new JoinReadChallengeReq(), new J2KCallBackWithT<String>() { // from class: com.novelah.page.task.widget.ReadEarnPointView$setData$1$3$1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(String any) {
            }
        });
        JoinReadDialog.Ilil((Activity) readEarnPointView.getContext(), queryReadChallengeDetailResp);
    }

    @NotNull
    public final ItemTaskcenterReadEarnPointLayoutBinding getBinding() {
        return this.binding;
    }

    @Nullable
    public final LL1IL getMTimeCount() {
        return this.mTimeCount;
    }

    @Nullable
    public final ObjectAnimator getRotationXAnimator() {
        return this.rotationXAnimator;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getTargetState() == Lifecycle.State.DESTROYED) {
            ObjectAnimator objectAnimator = this.rotationXAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = this.rotationXAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.setTarget(null);
            }
            this.rotationXAnimator = null;
            LL1IL ll1il = this.mTimeCount;
            if (ll1il != null) {
                ll1il.cancel();
            }
            this.mTimeCount = null;
        }
    }

    public final void setBinding(@NotNull ItemTaskcenterReadEarnPointLayoutBinding itemTaskcenterReadEarnPointLayoutBinding) {
        Intrinsics.checkNotNullParameter(itemTaskcenterReadEarnPointLayoutBinding, "<set-?>");
        this.binding = itemTaskcenterReadEarnPointLayoutBinding;
    }

    public final void setMTimeCount(@Nullable LL1IL ll1il) {
        this.mTimeCount = ll1il;
    }

    public final void setRotationXAnimator(@Nullable ObjectAnimator objectAnimator) {
        this.rotationXAnimator = objectAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ReadEarnPointView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = (ItemTaskcenterReadEarnPointLayoutBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R$layout.item_taskcenter_read_earn_point_layout, this, true);
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
        this.binding.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$7$lambda$0(ReadEarnPointView readEarnPointView, View view) {
        Context context = readEarnPointView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (activity.getIntent().getIntExtra(b.b0, 0) == 5) {
            activity.finish();
            return;
        }
        Context context2 = readEarnPointView.getContext();
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        Context context3 = readEarnPointView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, companion.getIntent(context3, HomeActivity.Tab_Book_City));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$7$lambda$6(ReadEarnPointView readEarnPointView, View view) {
        Context context = readEarnPointView.getContext();
        H5Activity.Companion companion = H5Activity.INSTANCE;
        Context context2 = readEarnPointView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, companion.getIntent(context2, AbstractC0675.ILil(MainConstant.DAILY_READING_RULES)));
    }
}
