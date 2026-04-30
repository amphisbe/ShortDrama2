package com.novelah.widget;

import I1IILIIL.IL1Iii;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.key.AppConstant;
import com.novelah.net.response.BubbleListItem;
import com.novelah.net.response.QueryBubbleResp;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$drawable;
import com.novelah.util.AbstractC3169il;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.BaseRewardDialog;
import com.ruite.ad.GoogleADConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB%\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J)\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\rH\u0014¢\u0006\u0004\b&\u0010\u000fJ\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R(\u00108\u001a\b\u0012\u0004\u0012\u00020\u0016078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/novelah/widget/BubbleView;", "Landroid/widget/RelativeLayout;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/content/Context;", AdminPermission.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "init", "()V", "Lcom/novelah/widget/BubbleImageView;", "v", "setAnimator", "(Lcom/novelah/widget/BubbleImageView;)V", "imageView", "playRewardAd", "Lcom/novelah/net/response/BubbleListItem;", LandscapeVideoActivity.EXTRA_ITEM, "", "motivationalVideo", "giveBubbleRewards", "(Lcom/novelah/widget/BubbleImageView;Lcom/novelah/net/response/BubbleListItem;Ljava/lang/String;)V", "Lcom/novelah/net/response/QueryBubbleResp;", "queryBubbleResp", "setDate", "(Lcom/novelah/net/response/QueryBubbleResp;)V", "", "cancelable", "showLoading", "(Z)V", "dismissLoading", "clearView", "onDetachedFromWindow", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStop", "(Landroidx/lifecycle/LifecycleOwner;)V", "onDestroy", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/CountDownTimer;", "bubbleCount", "I", "LI1IILIIL/IL1Iii;", "mmLoading", "LI1IILIIL/IL1Iii;", "Ljava/util/Random;", "random", "Ljava/util/Random;", "", "mBubbleList", "Ljava/util/List;", "getMBubbleList", "()Ljava/util/List;", "setMBubbleList", "(Ljava/util/List;)V", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBubbleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BubbleView.kt\ncom/novelah/widget/BubbleView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
public final class BubbleView extends RelativeLayout implements DefaultLifecycleObserver {
    private static final int MIN_DISTANCE = 40;
    private int bubbleCount;

    @Nullable
    private CountDownTimer countDownTimer;

    @NotNull
    private List<BubbleListItem> mBubbleList;

    @Nullable
    private I1IILIIL.IL1Iii mmLoading;

    @Nullable
    private Random random;
    private static int NUM_IMAGEVIEWS = 4;

    /* JADX INFO: renamed from: com.novelah.widget.BubbleView$giveBubbleRewards$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.BubbleView$giveBubbleRewards$1", f = "BubbleView.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BubbleImageView $imageView;
        final /* synthetic */ BubbleListItem $item;
        final /* synthetic */ String $motivationalVideo;
        int label;
        final /* synthetic */ BubbleView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BubbleImageView bubbleImageView, BubbleView bubbleView, BubbleListItem bubbleListItem, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageView = bubbleImageView;
            this.this$0 = bubbleView;
            this.$item = bubbleListItem;
            this.$motivationalVideo = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageView, this.this$0, this.$item, this.$motivationalVideo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objWithContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                BubbleView$giveBubbleRewards$1$bean$1 bubbleView$giveBubbleRewards$1$bean$1 = new BubbleView$giveBubbleRewards$1$bean$1(this.$item, this.$motivationalVideo, null);
                this.label = 1;
                objWithContext = BuildersKt.withContext(io2, bubbleView$giveBubbleRewards$1$bean$1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            }
            if (((String) objWithContext) != null) {
                AnimatorSet mAnimatorSet = this.$imageView.getMAnimatorSet();
                if (mAnimatorSet != null) {
                    mAnimatorSet.cancel();
                }
                this.this$0.removeView(this.$imageView);
                if (Intrinsics.areEqual(this.$item.getBubbleType(), BubbleListItem.INSTANCE.getAD())) {
                    BaseRewardDialog.Companion companion = BaseRewardDialog.INSTANCE;
                    Context context = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    BaseRewardDialog.Companion.showBaseRewardDialog$default(companion, context, false, false, false, this.$item, BaseRewardDialog.Bubble, null, null, null, 462, null);
                } else {
                    MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
                    int i2 = mMKVUtils.getInt(AppConstant.BubbleClickCount, 0) + 1;
                    mMKVUtils.putInt(AppConstant.BubbleClickCount, i2);
                    if (i2 == 1) {
                        BaseRewardDialog.Companion companion2 = BaseRewardDialog.INSTANCE;
                        Context context2 = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        BaseRewardDialog.Companion.showBaseRewardDialog$default(companion2, context2, true, false, false, this.$item, BaseRewardDialog.Bubble, null, null, null, 452, null);
                    } else {
                        Random random = this.this$0.random;
                        Intrinsics.checkNotNull(random);
                        double dNextDouble = random.nextDouble();
                        if (this.$item.getProbability() == 1.0d || dNextDouble < this.$item.getProbability() || i2 == this.this$0.bubbleCount - 1) {
                            BaseRewardDialog.Companion companion3 = BaseRewardDialog.INSTANCE;
                            Context context3 = this.this$0.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            BaseRewardDialog.Companion.showBaseRewardDialog$default(companion3, context3, true, false, true, this.$item, BaseRewardDialog.Bubble, null, null, null, 452, null);
                        } else {
                            BaseRewardDialog.Companion companion4 = BaseRewardDialog.INSTANCE;
                            Context context4 = this.this$0.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            BaseRewardDialog.Companion.showBaseRewardDialog$default(companion4, context4, true, false, false, this.$item, BaseRewardDialog.Bubble, null, null, null, 452, null);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public BubbleView(@Nullable Context context) {
        super(context);
        this.mBubbleList = new ArrayList();
        init();
    }

    private final void setAnimator(BubbleImageView v) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, (Property<BubbleImageView, Float>) View.TRANSLATION_Y, 5.0f, -5.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(750L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
        v.setAnimator(animatorSet);
    }

    public static /* synthetic */ void showLoading$default(BubbleView bubbleView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        bubbleView.showLoading(z);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        androidx.lifecycle.I1I.IL1Iii(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        androidx.lifecycle.I1I.I1I(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        androidx.lifecycle.I1I.m2989IL(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        androidx.lifecycle.I1I.Ilil(this, lifecycleOwner);
    }

    public static /* synthetic */ void giveBubbleRewards$default(BubbleView bubbleView, BubbleImageView bubbleImageView, BubbleListItem bubbleListItem, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "N";
        }
        bubbleView.giveBubbleRewards(bubbleImageView, bubbleListItem, str);
    }

    private final void playRewardAd(final BubbleImageView imageView) {
        AdRewardLoadingDialog.Companion companion = AdRewardLoadingDialog.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.showDialong(context, GoogleADConstant.BUBBLE_READWARD_VIDEO, true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.widget.BubbleView.playRewardAd.1
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public void dismissAd(boolean isSuccess) {
                BubbleListItem mBubbleItem;
                if (!isSuccess || (mBubbleItem = imageView.getMBubbleItem()) == null) {
                    return;
                }
                this.giveBubbleRewards(imageView, mBubbleItem, "Y");
            }
        });
    }

    public void clearView() {
        this.mBubbleList.clear();
        removeAllViews();
    }

    public final void dismissLoading() {
        I1IILIIL.IL1Iii iL1Iii;
        I1IILIIL.IL1Iii iL1Iii2 = this.mmLoading;
        if (iL1Iii2 == null || iL1Iii2 == null || !iL1Iii2.isShowing() || (iL1Iii = this.mmLoading) == null) {
            return;
        }
        iL1Iii.dismiss();
    }

    @NotNull
    public final List<BubbleListItem> getMBubbleList() {
        return this.mBubbleList;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        androidx.lifecycle.I1I.ILil(this, owner);
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dismissLoading();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        androidx.lifecycle.I1I.m2990lLi1LL(this, owner);
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dismissLoading();
    }

    public void setDate(@NotNull QueryBubbleResp queryBubbleResp) {
        boolean z;
        Iterator it;
        int i;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(queryBubbleResp, "queryBubbleResp");
        this.bubbleCount = queryBubbleResp.getBubbleCount();
        int i3 = 0;
        if (queryBubbleResp.getBubbleCount() == queryBubbleResp.getBubbleList().size()) {
            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
            mMKVUtils.putInt(AppConstant.BubbleClickCount, 0);
            mMKVUtils.putBoolean(AppConstant.BubbleShowAD, false);
        }
        List<BubbleListItem> bubbleList = queryBubbleResp.getBubbleList();
        if (bubbleList.isEmpty()) {
            this.mBubbleList.clear();
            removeAllViews();
            return;
        }
        removeAllViews();
        this.mBubbleList.clear();
        this.mBubbleList.addAll(bubbleList);
        NUM_IMAGEVIEWS = bubbleList.size();
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            width = getResources().getDisplayMetrics().widthPixels;
            height = getResources().getDisplayMetrics().heightPixels - getResources().getDimensionPixelSize(R$dimen.dp_300);
        }
        int i4 = height / NUM_IMAGEVIEWS;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = bubbleList.iterator();
        int i5 = 0;
        while (it2.hasNext()) {
            int i6 = i5 + 1;
            BubbleListItem bubbleListItem = (BubbleListItem) it2.next();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BubbleImageView bubbleImageView = new BubbleImageView(context);
            if (Intrinsics.areEqual(bubbleListItem.getBubbleType(), BubbleListItem.INSTANCE.getAD())) {
                bubbleImageView.setImageResource(R$drawable.ic_bubble_ad);
            } else {
                bubbleImageView.setImageResource(R$drawable.ic_bubble);
            }
            bubbleImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            bubbleImageView.setDate(bubbleListItem);
            int dimensionPixelSize = getResources().getDimensionPixelSize(2131165725);
            if (width <= dimensionPixelSize) {
                width = dimensionPixelSize + 1;
            }
            if (i4 <= dimensionPixelSize) {
                i4 = dimensionPixelSize + 1;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            int i7 = i3;
            while (true) {
                Random random = this.random;
                Intrinsics.checkNotNull(random);
                int iNextInt = random.nextInt(width - dimensionPixelSize);
                Random random2 = this.random;
                Intrinsics.checkNotNull(random2);
                int iNextInt2 = random2.nextInt(i4 - dimensionPixelSize) + (i4 * i5);
                Iterator it3 = arrayList.iterator();
                while (true) {
                    z = true;
                    if (!it3.hasNext()) {
                        it = it2;
                        i = width;
                        i2 = i4;
                        z2 = true;
                        break;
                    }
                    it = it2;
                    i = width;
                    i2 = i4;
                    if (Math.sqrt(Math.pow(iNextInt - ((ImageView) it3.next()).getLeft(), 2.0d) + Math.pow(iNextInt2 - r15.getTop(), 2.0d)) < 40.0d) {
                        z2 = false;
                        break;
                    } else {
                        it2 = it;
                        width = i;
                        i4 = i2;
                    }
                }
                layoutParams.setMarginStart(iNextInt);
                layoutParams.topMargin = iNextInt2;
                bubbleImageView.setLayoutParams(layoutParams);
                i7++;
                if (i7 > 100) {
                    break;
                }
                if (z2) {
                    z = z2;
                    break;
                } else {
                    it2 = it;
                    width = i;
                    i4 = i2;
                }
            }
            if (z) {
                setAnimator(bubbleImageView);
                arrayList.add(bubbleImageView);
                addView(bubbleImageView);
                bubbleImageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.I1I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BubbleView.setDate$lambda$1(this.f13191ill, view);
                    }
                });
            }
            it2 = it;
            i5 = i6;
            width = i;
            i4 = i2;
            i3 = 0;
        }
    }

    public final void setMBubbleList(@NotNull List<BubbleListItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mBubbleList = list;
    }

    public final void showLoading(boolean cancelable) {
        I1IILIIL.IL1Iii IL1Iii2;
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii == null) {
            IL1Iii.C0001IL1Iii c0001IL1IiiILil = new IL1Iii.C0001IL1Iii(getContext()).Ilil(false).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil, "setCancelOutside(...)");
            IL1Iii2 = c0001IL1IiiILil.IL1Iii();
        } else {
            Intrinsics.checkNotNull(iL1Iii);
            iL1Iii.dismiss();
            IL1Iii2 = this.mmLoading;
        }
        this.mmLoading = IL1Iii2;
        if (IL1Iii2 != null) {
            IL1Iii2.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void giveBubbleRewards(BubbleImageView imageView, BubbleListItem item, String motivationalVideo) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(imageView, this, item, motivationalVideo, null), 3, null);
    }

    private final void init() {
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) context).getLifecycle().addObserver(this);
        this.random = new Random();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDate$lambda$1(BubbleView bubbleView, View view) {
        String bubbleType;
        if (!AbstractC3169il.ILil() && (view instanceof BubbleImageView)) {
            BubbleImageView bubbleImageView = (BubbleImageView) view;
            BubbleListItem mBubbleItem = bubbleImageView.getMBubbleItem();
            if (mBubbleItem != null) {
                bubbleType = mBubbleItem.getBubbleType();
            } else {
                bubbleType = null;
            }
            if (Intrinsics.areEqual(bubbleType, BubbleListItem.INSTANCE.getAD())) {
                bubbleView.playRewardAd(bubbleImageView);
                return;
            }
            BubbleListItem mBubbleItem2 = bubbleImageView.getMBubbleItem();
            if (mBubbleItem2 != null) {
                giveBubbleRewards$default(bubbleView, bubbleImageView, mBubbleItem2, null, 4, null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dismissLoading();
    }

    public BubbleView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBubbleList = new ArrayList();
        init();
    }

    public BubbleView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBubbleList = new ArrayList();
        init();
    }
}
