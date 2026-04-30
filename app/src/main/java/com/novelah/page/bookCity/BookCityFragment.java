package com.novelah.page.bookCity;

import LlIILI.IL1Iii;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.IiL;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseStateLayoutModelFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.adapter.VP2Adapter;
import com.novelah.key.BusKeyKt;
import com.novelah.net.request.GetUserIsRewardWaitReceiveReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.net.response.GetHomePageFloatInfoResp;
import com.novelah.net.response.GetLastReadResp;
import com.novelah.net.response.GetNovelCatalogListResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.GetUserIsRewardWaitReceiveResp;
import com.novelah.net.response.InteractiveTask;
import com.novelah.net.response.QueryBubbleResp;
import com.novelah.net.response.TaskInfo;
import com.novelah.page.bookCity.recommend.RecommendFragment;
import com.novelah.page.rank.RankFragment;
import com.novelah.page.search.SearchActivity;
import com.novelah.page.search.entity.QueryNovelTagResponse;
import com.novelah.page.video.ShortVideoFragment;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.FragmentBookCityBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.BlurUtils;
import com.novelah.util.EventUtils;
import com.novelah.util.LoginUtil;
import com.novelah.util.llL1ii;
import com.novelah.widget.BubbleView;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;
import com.novelah.widget.dialog.TaskInfoListDialog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020!H\u0014J\b\u0010)\u001a\u00020$H\u0014J\b\u0010*\u001a\u00020$H\u0002J\b\u0010+\u001a\u00020$H\u0014J\b\u0010,\u001a\u00020$H\u0016J\b\u0010-\u001a\u00020$H\u0016J\b\u0010.\u001a\u00020$H\u0016J\n\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020$H\u0016J<\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\t2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020$0#2\f\u00106\u001a\b\u0012\u0004\u0012\u00020$072\b\b\u0002\u00108\u001a\u000209H\u0002J\u000e\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020;H\u0014J\u0012\u0010<\u001a\u00020$2\b\u0010=\u001a\u0004\u0018\u00010\u0018H\u0002J\u001d\u0010>\u001a\u0004\u0018\u00010\t2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001e0@H\u0002¢\u0006\u0002\u0010AJ\b\u0010B\u001a\u00020$H\u0002J\b\u0010C\u001a\u00020$H\u0002J\n\u0010D\u001a\u0004\u0018\u00010\rH\u0002J\"\u0010E\u001a\u00020$2\b\u0010F\u001a\u0004\u0018\u00010\u00072\u0006\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020\tH\u0002J\u0010\u0010I\u001a\u00020$2\u0006\u0010H\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020$\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/novelah/page/bookCity/BookCityFragment;", "Lcom/example/mvvm/base/BaseStateLayoutModelFragment;", "Lcom/novelah/page/bookCity/BookCityViewModel;", "Lcom/novelah/storyon/databinding/FragmentBookCityBinding;", "<init>", "()V", "searchBookName", "", "getLayoutRes", "", "selectTypeIndex", "fragments", "", "Landroidx/fragment/app/Fragment;", "texts", "getTexts", "()Ljava/util/List;", "setTexts", "(Ljava/util/List;)V", "tempNovelChapterId", "tempNovelChapterNo", "objectAnimation", "Landroid/animation/ObjectAnimator;", "mUserIsRewardWaitReceiveResp", "Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "mHandler", "Landroid/os/Handler;", "taskIconRunnable", "Ljava/lang/Runnable;", "interactiveTaskItem", "Lcom/novelah/net/response/InteractiveTask;", "currentBannerUrl", "hasBanner", "", "onScrollListener", "Lkotlin/Function1;", "", "recommendScrollY", "shortVideoScrollY", "findBaseView", "isAppearanceLightStatusBars", "initView", "initAnmin", "lazyInitData", "onResume", "onStop", "onDestroy", "getStateLayout", "Lcom/drake/statelayout/StateLayout;", "observe", "countDownCoroutines", "Lkotlinx/coroutines/Job;", "total", "onTick", "onFinish", "Lkotlin/Function0;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getViewModelClass", "Ljava/lang/Class;", "showTaskIcon", "response", "getWeightConfigId", "inviteShareConfigs", "", "(Ljava/util/List;)Ljava/lang/Integer;", "postSetupFragmentListeners", "setupFragmentListeners", "getCurrentFragment", "updateBlurBackground", "bannerUrl", "hasBannerData", "scrollY", "updateBlurAlpha", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookCityFragment extends BaseStateLayoutModelFragment<BookCityViewModel, FragmentBookCityBinding> {
    private String currentBannerUrl;
    private boolean hasBanner;
    private InteractiveTask interactiveTaskItem;
    private GetUserIsRewardWaitReceiveResp mUserIsRewardWaitReceiveResp;
    private ObjectAnimator objectAnimation;
    private Function1<? super Integer, Unit> onScrollListener;
    private int recommendScrollY;
    private int selectTypeIndex;
    private int shortVideoScrollY;
    private String searchBookName = "";
    private List<Fragment> fragments = new ArrayList();
    private List<String> texts = new ArrayList();
    private String tempNovelChapterId = "";
    private String tempNovelChapterNo = "";
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private Runnable taskIconRunnable = new Runnable() { // from class: com.novelah.page.bookCity.iIi1
        @Override // java.lang.Runnable
        public final void run() {
            BookCityFragment.taskIconRunnable$lambda$0(this.f8574ill);
        }
    };

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityFragment$countDownCoroutines$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityFragment$countDownCoroutines$1", f = "BookCityFragment.kt", i = {0, 0, 1, 1}, l = {617, 618}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $total;
        int I$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$total = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$total, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(1000, r8) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0055 -> B:7:0x0018). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = -1
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1a
                int r1 = r8.I$0
                java.lang.Object r5 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                kotlin.ResultKt.throwOnFailure(r9)
            L18:
                r9 = r5
                goto L58
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                int r1 = r8.I$0
                java.lang.Object r5 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                kotlin.ResultKt.throwOnFailure(r9)
                goto L49
            L2c:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                int r1 = r8.$total
            L35:
                if (r2 >= r1) goto L5a
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                r8.L$0 = r9
                r8.I$0 = r1
                r8.label = r4
                java.lang.Object r5 = r9.emit(r5, r8)
                if (r5 != r0) goto L48
                goto L57
            L48:
                r5 = r9
            L49:
                r8.L$0 = r5
                r8.I$0 = r1
                r8.label = r3
                r6 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
                if (r9 != r0) goto L18
            L57:
                return r0
            L58:
                int r1 = r1 + r2
                goto L35
            L5a:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityFragment$countDownCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityFragment$countDownCoroutines$2", f = "BookCityFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onFinish;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$onFinish = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(this.$onFinish, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onFinish.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityFragment$countDownCoroutines$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityFragment$countDownCoroutines$3", f = "BookCityFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Integer, Unit> $onTick;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super Integer, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onTick = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$onTick, continuation);
            anonymousClass3.I$0 = ((Number) obj).intValue();
            return anonymousClass3;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onTick.invoke(Boxing.boxInt(this.I$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_book_city;
    }

    private final Job countDownCoroutines(int total, Function1<? super Integer, Unit> onTick, Function0<Unit> onFinish, CoroutineScope scope) {
        return FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(total, null)), Dispatchers.getDefault()), new AnonymousClass2(onFinish, null)), new AnonymousClass3(onTick, null)), Dispatchers.getMain()), scope);
    }

    public static /* synthetic */ Job countDownCoroutines$default(BookCityFragment bookCityFragment, int i, Function1 function1, Function0 function0, CoroutineScope coroutineScope, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            coroutineScope = LifecycleOwnerKt.getLifecycleScope(bookCityFragment);
        }
        return bookCityFragment.countDownCoroutines(i, function1, function0, coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat findBaseView$lambda$3$lambda$2(BookCityFragment bookCityFragment, View v, WindowInsetsCompat insets) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(0, insets2.f23568top, 0, 0);
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding != null && (imageView = fragmentBookCityBinding.f11334lliiI1) != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.height = insets2.f23568top + bookCityFragment.getResources().getDimensionPixelSize(2131165613);
            imageView.setLayoutParams(layoutParams);
        }
        return insets;
    }

    private final Integer getWeightConfigId(List<InteractiveTask> inviteShareConfigs) {
        ArrayList arrayList = new ArrayList();
        int size = inviteShareConfigs.size();
        for (int i = 0; i < size; i++) {
            InteractiveTask interactiveTask = inviteShareConfigs.get(i);
            if (interactiveTask.getWeight() > 0) {
                int weight = interactiveTask.getWeight();
                for (int i2 = 0; i2 < weight; i2++) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        Collections.shuffle(arrayList);
        return (Integer) arrayList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$8(BookCityFragment bookCityFragment, StateLayout onRefresh, Object obj) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((BookCityViewModel) bookCityFragment.getMViewModel()).getNovelCatalogList();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$13(BookCityFragment bookCityFragment, QueryNovelTagResponse queryNovelTagResponse) {
        TextView textView;
        if (queryNovelTagResponse != null) {
            bookCityFragment.searchBookName = queryNovelTagResponse.playletName;
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding != null && (textView = fragmentBookCityBinding.f28502I1) != null) {
                textView.setText(queryNovelTagResponse.playletName);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$15(BookCityFragment bookCityFragment, List list) {
        ViewPager2 viewPager2;
        RecyclerView.Adapter adapter;
        MagicIndicator magicIndicator;
        LlLL.IL1Iii navigator;
        if (list == null || list.isEmpty()) {
            return Unit.INSTANCE;
        }
        bookCityFragment.fragments.clear();
        bookCityFragment.texts.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GetNovelCatalogListResp getNovelCatalogListResp = (GetNovelCatalogListResp) it.next();
            bookCityFragment.texts.add(getNovelCatalogListResp.getCatalogName());
            if (Intrinsics.areEqual(getNovelCatalogListResp.getCode(), EventUtils.NOVEL)) {
                Bundle bundle = new Bundle();
                RecommendFragment recommendFragment = new RecommendFragment();
                recommendFragment.setArguments(bundle);
                bookCityFragment.fragments.add(recommendFragment);
            } else if (Intrinsics.areEqual(getNovelCatalogListResp.getCode(), "ranking")) {
                Bundle bundle2 = new Bundle();
                RankFragment rankFragment = new RankFragment();
                rankFragment.setArguments(bundle2);
                bookCityFragment.fragments.add(rankFragment);
            } else {
                bookCityFragment.fragments.add(new ShortVideoFragment());
            }
        }
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding != null && (magicIndicator = fragmentBookCityBinding.f11335li11) != null && (navigator = magicIndicator.getNavigator()) != null) {
            navigator.Ilil();
        }
        FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding2 != null && (viewPager2 = fragmentBookCityBinding2.f11336i11i) != null && (adapter = viewPager2.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        bookCityFragment.postSetupFragmentListeners();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$19(final BookCityFragment bookCityFragment, GetHomePageFloatInfoResp getHomePageFloatInfoResp) {
        GuideTaskView guideTaskView;
        GuideTaskView guideTaskView2;
        GuideTaskView guideTaskView3;
        GuideTaskView guideTaskView4;
        GuideTaskView guideTaskView5;
        GuideTaskView guideTaskView6;
        if (getHomePageFloatInfoResp == null) {
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding != null && (guideTaskView6 = fragmentBookCityBinding.f11327LlIl) != null) {
                guideTaskView6.setVisibility(8);
            }
            return Unit.INSTANCE;
        }
        FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding2 != null && (guideTaskView5 = fragmentBookCityBinding2.f11327LlIl) != null) {
            guideTaskView5.setVisibility(0);
        }
        FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding3 != null && (guideTaskView4 = fragmentBookCityBinding3.f11327LlIl) != null) {
            guideTaskView4.setTitle(getHomePageFloatInfoResp.getTaskTitle());
        }
        FragmentBookCityBinding fragmentBookCityBinding4 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding4 != null && (guideTaskView3 = fragmentBookCityBinding4.f11327LlIl) != null) {
            guideTaskView3.setGold("+" + getHomePageFloatInfoResp.getRewardGold());
        }
        FragmentBookCityBinding fragmentBookCityBinding5 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding5 != null && (guideTaskView2 = fragmentBookCityBinding5.f11327LlIl) != null) {
            guideTaskView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment.observe$lambda$36$lambda$19$lambda$17(this.f8612ill, view);
                }
            });
        }
        FragmentBookCityBinding fragmentBookCityBinding6 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding6 != null && (guideTaskView = fragmentBookCityBinding6.f11327LlIl) != null) {
            guideTaskView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment.observe$lambda$36$lambda$19$lambda$18(this.f8548ill, view);
                }
            });
        }
        if (!llL1ii.ILil().equals(MMKVUtils.INSTANCE.getString(MainConstant.APP_TASK_DIALOG_SHOW_DATA, ""))) {
            ((BookCityViewModel) bookCityFragment.getMViewModel()).getUserFirstInfo();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$23(BookCityFragment bookCityFragment, GetUserFirstTaskInfoResp getUserFirstTaskInfoResp) {
        List<TaskInfo> taskInfo;
        if (getUserFirstTaskInfoResp != null && (taskInfo = getUserFirstTaskInfoResp.getTaskInfo()) != null) {
            if (taskInfo.isEmpty()) {
                taskInfo = null;
            }
            if (taskInfo != null) {
                MMKVUtils.INSTANCE.putString(MainConstant.APP_TASK_DIALOG_SHOW_DATA, llL1ii.ILil());
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(bookCityFragment.getActivity());
                FragmentActivity activity = bookCityFragment.getActivity();
                c0067IL1Iii.ILil(activity != null ? new TaskInfoListDialog(activity, getUserFirstTaskInfoResp) : null).show();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$29(final BookCityFragment bookCityFragment, final GetLastReadResp getLastReadResp) {
        GuideBookHistoryView guideBookHistoryView;
        GuideBookHistoryView guideBookHistoryView2;
        GuideBookHistoryView guideBookHistoryView3;
        GuideBookHistoryView guideBookHistoryView4;
        GuideBookHistoryView guideBookHistoryView5;
        GuideBookHistoryView guideBookHistoryView6;
        if (getLastReadResp != null) {
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding != null && (guideBookHistoryView6 = fragmentBookCityBinding.f11325L11) != null) {
                guideBookHistoryView6.setVisibility(0);
            }
            FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding2 != null && (guideBookHistoryView5 = fragmentBookCityBinding2.f11325L11) != null) {
                guideBookHistoryView5.setTitle(getLastReadResp.getName());
            }
            FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding3 != null && (guideBookHistoryView4 = fragmentBookCityBinding3.f11325L11) != null) {
                guideBookHistoryView4.setchapterNo(String.valueOf(getLastReadResp.getChapterNo()));
            }
            FragmentBookCityBinding fragmentBookCityBinding4 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding4 != null && (guideBookHistoryView3 = fragmentBookCityBinding4.f11325L11) != null) {
                guideBookHistoryView3.setBookPhoto(getLastReadResp.getPhoto());
            }
            FragmentBookCityBinding fragmentBookCityBinding5 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding5 != null && (guideBookHistoryView2 = fragmentBookCityBinding5.f11325L11) != null) {
                guideBookHistoryView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.Lil
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BookCityFragment.observe$lambda$36$lambda$29$lambda$25(this.f8554ill, getLastReadResp, view);
                    }
                });
            }
            countDownCoroutines$default(bookCityFragment, 15, new Function1() { // from class: com.novelah.page.bookCity.LlLI1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookCityFragment.observe$lambda$36$lambda$29$lambda$26(((Integer) obj).intValue());
                }
            }, new Function0() { // from class: com.novelah.page.bookCity.ll丨L1ii
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookCityFragment.observe$lambda$36$lambda$29$lambda$27(this.f8580ill);
                }
            }, null, 8, null);
            FragmentBookCityBinding fragmentBookCityBinding6 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding6 != null && (guideBookHistoryView = fragmentBookCityBinding6.f11325L11) != null) {
                guideBookHistoryView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.lI丨lii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BookCityFragment.observe$lambda$36$lambda$29$lambda$28(this.f8578ill, view);
                    }
                });
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bookCityFragment), null, null, new BookCityFragment$observe$1$6$5(bookCityFragment, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$29$lambda$26(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$33(BookCityFragment bookCityFragment, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        if (getNovelDetailInfoResp != null && bookCityFragment.tempNovelChapterId.length() > 0 && bookCityFragment.tempNovelChapterNo.length() > 0) {
            List<ChapterBean> chapterList = getNovelDetailInfoResp.getChapterList();
            if (chapterList != null) {
                chapterList.isEmpty();
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bookCityFragment), null, null, new BookCityFragment$observe$1$7$1$2$1(bookCityFragment, getNovelDetailInfoResp, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$34(BookCityFragment bookCityFragment, GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp) {
        ImageView imageView;
        LinearLayout linearLayout;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        ImageView imageView7;
        LinearLayout linearLayout2;
        ImageView imageView8;
        ImageView imageView9;
        if (getUserIsRewardWaitReceiveResp == null) {
            ObjectAnimator objectAnimator = bookCityFragment.objectAnimation;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding != null && (imageView2 = fragmentBookCityBinding.f11321I1L11L) != null) {
                imageView2.setVisibility(4);
            }
            FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding2 != null && (linearLayout = fragmentBookCityBinding2.f11332ili11) != null) {
                linearLayout.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding3 != null && (imageView = fragmentBookCityBinding3.f11329iI1iI) != null) {
                imageView.setVisibility(4);
            }
        } else if (1 == getUserIsRewardWaitReceiveResp.isShowImg()) {
            bookCityFragment.mHandler.removeCallbacks(bookCityFragment.taskIconRunnable);
            Float fValueOf = null;
            bookCityFragment.interactiveTaskItem = null;
            FragmentBookCityBinding fragmentBookCityBinding4 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding4 != null && (imageView9 = fragmentBookCityBinding4.f11321I1L11L) != null) {
                imageView9.setImageResource(R$drawable.icon_gold_box);
            }
            FragmentBookCityBinding fragmentBookCityBinding5 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding5 != null && (imageView8 = fragmentBookCityBinding5.f11321I1L11L) != null) {
                imageView8.setVisibility(0);
            }
            FragmentBookCityBinding fragmentBookCityBinding6 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding6 != null && (linearLayout2 = fragmentBookCityBinding6.f11332ili11) != null) {
                linearLayout2.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding7 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding7 != null && (imageView7 = fragmentBookCityBinding7.f11329iI1iI) != null) {
                imageView7.setVisibility(4);
            }
            ObjectAnimator objectAnimator2 = bookCityFragment.objectAnimation;
            if (objectAnimator2 != null) {
                if (objectAnimator2 != null) {
                    Intrinsics.checkNotNull(objectAnimator2);
                    objectAnimator2.cancel();
                }
                FragmentBookCityBinding fragmentBookCityBinding8 = (FragmentBookCityBinding) bookCityFragment.getBinding();
                if (fragmentBookCityBinding8 != null && (imageView5 = fragmentBookCityBinding8.f11321I1L11L) != null) {
                    FragmentBookCityBinding fragmentBookCityBinding9 = (FragmentBookCityBinding) bookCityFragment.getBinding();
                    Intrinsics.checkNotNull((fragmentBookCityBinding9 == null || (imageView6 = fragmentBookCityBinding9.f11321I1L11L) == null) ? null : Integer.valueOf(imageView6.getWidth()));
                    imageView5.setPivotX(r1.intValue() / 2);
                }
                FragmentBookCityBinding fragmentBookCityBinding10 = (FragmentBookCityBinding) bookCityFragment.getBinding();
                if (fragmentBookCityBinding10 != null && (imageView3 = fragmentBookCityBinding10.f11321I1L11L) != null) {
                    FragmentBookCityBinding fragmentBookCityBinding11 = (FragmentBookCityBinding) bookCityFragment.getBinding();
                    if (fragmentBookCityBinding11 != null && (imageView4 = fragmentBookCityBinding11.f11321I1L11L) != null) {
                        fValueOf = Float.valueOf(imageView4.getHeight());
                    }
                    Intrinsics.checkNotNull(fValueOf);
                    imageView3.setPivotY(fValueOf.floatValue());
                }
                ObjectAnimator objectAnimator3 = bookCityFragment.objectAnimation;
                Intrinsics.checkNotNull(objectAnimator3);
                objectAnimator3.start();
            }
        } else if (bookCityFragment.mUserIsRewardWaitReceiveResp == null && getUserIsRewardWaitReceiveResp.getSuspensionList() != null && !getUserIsRewardWaitReceiveResp.getSuspensionList().isEmpty()) {
            bookCityFragment.mUserIsRewardWaitReceiveResp = getUserIsRewardWaitReceiveResp;
            ObjectAnimator objectAnimator4 = bookCityFragment.objectAnimation;
            if (objectAnimator4 != null) {
                Intrinsics.checkNotNull(objectAnimator4);
                objectAnimator4.cancel();
            }
            bookCityFragment.showTaskIcon(getUserIsRewardWaitReceiveResp);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$35(BookCityFragment bookCityFragment, QueryBubbleResp queryBubbleResp) {
        BubbleView bubbleView;
        BubbleView bubbleView2;
        BubbleView bubbleView3;
        if (queryBubbleResp == null) {
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding != null && (bubbleView = fragmentBookCityBinding.f11333ill) != null) {
                bubbleView.clearView();
            }
        } else if (queryBubbleResp.getBubbleList().isEmpty()) {
            FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding2 != null && (bubbleView2 = fragmentBookCityBinding2.f11333ill) != null) {
                bubbleView2.clearView();
            }
        } else {
            FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding3 != null && (bubbleView3 = fragmentBookCityBinding3.f11333ill) != null) {
                bubbleView3.setDate(queryBubbleResp);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupFragmentListeners$lambda$48(BookCityFragment bookCityFragment, int i) {
        bookCityFragment.recommendScrollY = i;
        bookCityFragment.updateBlurAlpha(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupFragmentListeners$lambda$49(BookCityFragment bookCityFragment, int i) {
        bookCityFragment.shortVideoScrollY = i;
        bookCityFragment.updateBlurAlpha(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showTaskIcon(GetUserIsRewardWaitReceiveResp response) {
        ImageView imageView;
        LinearLayout linearLayout;
        ImageView imageView2;
        ImageView imageView3;
        LinearLayout linearLayout2;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        ImageView imageView7;
        ImageView imageView8;
        ImageView imageView9;
        ImageView imageView10;
        ImageView imageView11;
        ImageView imageView12;
        LinearLayout linearLayout3;
        ImageView imageView13;
        ImageView imageView14;
        LinearLayout linearLayout4;
        ImageView imageView15;
        ImageView imageView16;
        LinearLayout linearLayout5;
        ImageView imageView17;
        this.mHandler.removeCallbacks(this.taskIconRunnable);
        Float fValueOf = null;
        if (response == null) {
            this.interactiveTaskItem = null;
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding != null && (imageView17 = fragmentBookCityBinding.f11321I1L11L) != null) {
                imageView17.setVisibility(4);
            }
            FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding2 != null && (linearLayout5 = fragmentBookCityBinding2.f11332ili11) != null) {
                linearLayout5.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding3 == null || (imageView16 = fragmentBookCityBinding3.f11329iI1iI) == null) {
                return;
            }
            imageView16.setVisibility(4);
            return;
        }
        if (isDetached() || getActivity() == null) {
            return;
        }
        if (MainConstant.INSTANCE.getCloseIconShowHome()) {
            this.interactiveTaskItem = null;
            FragmentBookCityBinding fragmentBookCityBinding4 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding4 != null && (imageView15 = fragmentBookCityBinding4.f11321I1L11L) != null) {
                imageView15.setVisibility(4);
            }
            FragmentBookCityBinding fragmentBookCityBinding5 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding5 != null && (linearLayout4 = fragmentBookCityBinding5.f11332ili11) != null) {
                linearLayout4.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding6 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding6 == null || (imageView14 = fragmentBookCityBinding6.f11329iI1iI) == null) {
                return;
            }
            imageView14.setVisibility(4);
            return;
        }
        if (response.getSuspensionList() == null || response.getSuspensionList().isEmpty()) {
            FragmentBookCityBinding fragmentBookCityBinding7 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding7 != null && (imageView2 = fragmentBookCityBinding7.f11321I1L11L) != null) {
                imageView2.setVisibility(4);
            }
            FragmentBookCityBinding fragmentBookCityBinding8 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding8 != null && (linearLayout = fragmentBookCityBinding8.f11332ili11) != null) {
                linearLayout.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding9 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding9 == null || (imageView = fragmentBookCityBinding9.f11329iI1iI) == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        Integer weightConfigId = getWeightConfigId(response.getSuspensionList());
        Intrinsics.checkNotNull(weightConfigId);
        int iIntValue = weightConfigId.intValue();
        if (iIntValue >= response.getSuspensionList().size()) {
            FragmentBookCityBinding fragmentBookCityBinding10 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding10 != null && (imageView4 = fragmentBookCityBinding10.f11321I1L11L) != null) {
                imageView4.setVisibility(4);
            }
            FragmentBookCityBinding fragmentBookCityBinding11 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding11 != null && (linearLayout2 = fragmentBookCityBinding11.f11332ili11) != null) {
                linearLayout2.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding12 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding12 == null || (imageView3 = fragmentBookCityBinding12.f11329iI1iI) == null) {
                return;
            }
            imageView3.setVisibility(8);
            return;
        }
        InteractiveTask interactiveTask = response.getSuspensionList().get(iIntValue);
        this.interactiveTaskItem = interactiveTask;
        if (Intrinsics.areEqual("39", interactiveTask.getType())) {
            return;
        }
        FragmentBookCityBinding fragmentBookCityBinding13 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding13 != null && (imageView13 = fragmentBookCityBinding13.f11321I1L11L) != null) {
            imageView13.setVisibility(0);
        }
        FragmentBookCityBinding fragmentBookCityBinding14 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding14 != null && (linearLayout3 = fragmentBookCityBinding14.f11332ili11) != null) {
            linearLayout3.setVisibility(8);
        }
        FragmentBookCityBinding fragmentBookCityBinding15 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding15 != null && (imageView12 = fragmentBookCityBinding15.f11329iI1iI) != null) {
            imageView12.setVisibility(0);
        }
        if (interactiveTask.isGif() == 0) {
            FragmentBookCityBinding fragmentBookCityBinding16 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding16 != null && (imageView11 = fragmentBookCityBinding16.f11321I1L11L) != null) {
                ((IiL) com.bumptech.glide.ILil.I11L(this).m4203ILl(interactiveTask.getImageUrl()).m14001il()).m4194iLI(imageView11);
            }
            if (this.objectAnimation != null) {
                FragmentBookCityBinding fragmentBookCityBinding17 = (FragmentBookCityBinding) getBinding();
                if (fragmentBookCityBinding17 != null && (imageView9 = fragmentBookCityBinding17.f11321I1L11L) != null) {
                    FragmentBookCityBinding fragmentBookCityBinding18 = (FragmentBookCityBinding) getBinding();
                    Intrinsics.checkNotNull((fragmentBookCityBinding18 == null || (imageView10 = fragmentBookCityBinding18.f11321I1L11L) == null) ? null : Integer.valueOf(imageView10.getWidth()));
                    imageView9.setPivotX(r2.intValue() / 2);
                }
                FragmentBookCityBinding fragmentBookCityBinding19 = (FragmentBookCityBinding) getBinding();
                if (fragmentBookCityBinding19 != null && (imageView7 = fragmentBookCityBinding19.f11321I1L11L) != null) {
                    FragmentBookCityBinding fragmentBookCityBinding20 = (FragmentBookCityBinding) getBinding();
                    if (fragmentBookCityBinding20 != null && (imageView8 = fragmentBookCityBinding20.f11321I1L11L) != null) {
                        fValueOf = Float.valueOf(imageView8.getHeight());
                    }
                    Intrinsics.checkNotNull(fValueOf);
                    imageView7.setPivotY(fValueOf.floatValue());
                }
                ObjectAnimator objectAnimator = this.objectAnimation;
                Intrinsics.checkNotNull(objectAnimator);
                objectAnimator.start();
            }
        } else {
            FragmentBookCityBinding fragmentBookCityBinding21 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding21 != null && (imageView6 = fragmentBookCityBinding21.f11321I1L11L) != null) {
                com.bumptech.glide.ILil.I11L(this).m4204IL().m4202l1L(interactiveTask.getImageUrl()).m4194iLI(imageView6);
            }
            FragmentBookCityBinding fragmentBookCityBinding22 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding22 != null && (imageView5 = fragmentBookCityBinding22.f11321I1L11L) != null) {
                imageView5.setRotation(0.0f);
            }
            ObjectAnimator objectAnimator2 = this.objectAnimation;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
        }
        if (response.getSuspensionList().size() > 1) {
            this.mHandler.postDelayed(this.taskIconRunnable, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void taskIconRunnable$lambda$0(BookCityFragment bookCityFragment) {
        bookCityFragment.showTaskIcon(bookCityFragment.mUserIsRewardWaitReceiveResp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateBlurAlpha(int scrollY) {
        View view;
        ImageView imageView;
        ImageView imageView2;
        if (this.hasBanner) {
            BlurUtils blurUtils = BlurUtils.INSTANCE;
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
            float fCalculateAlphaForImageView = blurUtils.calculateAlphaForImageView(scrollY, ((fragmentBookCityBinding == null || (imageView2 = fragmentBookCityBinding.f11334lliiI1) == null) ? 1 : imageView2.getHeight()) / 2);
            FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding2 != null && (imageView = fragmentBookCityBinding2.f11334lliiI1) != null) {
                imageView.setAlpha(fCalculateAlphaForImageView);
            }
            FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding3 == null || (view = fragmentBookCityBinding3.f11337) == null) {
                return;
            }
            view.setAlpha(fCalculateAlphaForImageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateBlurBackground(String bannerUrl, boolean hasBannerData, int scrollY) {
        View view;
        ImageView imageView;
        ImageView imageView2;
        Context context;
        View view2;
        View view3;
        ImageView imageView3;
        if (!hasBannerData || bannerUrl == null || bannerUrl.length() == 0) {
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding != null && (imageView = fragmentBookCityBinding.f11334lliiI1) != null) {
                imageView.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding2 == null || (view = fragmentBookCityBinding2.f11337) == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding3 == null || (imageView2 = fragmentBookCityBinding3.f11334lliiI1) == null || (context = getContext()) == null) {
            return;
        }
        BlurUtils blurUtils = BlurUtils.INSTANCE;
        FragmentBookCityBinding fragmentBookCityBinding4 = (FragmentBookCityBinding) getBinding();
        blurUtils.loadBlurImage(context, bannerUrl, imageView2, 20, 9, blurUtils.calculateAlphaForImageView(scrollY, ((fragmentBookCityBinding4 == null || (imageView3 = fragmentBookCityBinding4.f11334lliiI1) == null) ? 1 : imageView3.getHeight()) / 2));
        FragmentBookCityBinding fragmentBookCityBinding5 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding5 != null && (view3 = fragmentBookCityBinding5.f11337) != null) {
            view3.setVisibility(0);
        }
        FragmentBookCityBinding fragmentBookCityBinding6 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding6 == null || (view2 = fragmentBookCityBinding6.f11337) == null) {
            return;
        }
        view2.setAlpha(1.0f);
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<BookCityViewModel> getViewModelClass() {
        return BookCityViewModel.class;
    }

    public final void setTexts(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.texts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentBookCityBinding access$getBinding(BookCityFragment bookCityFragment) {
        return (FragmentBookCityBinding) bookCityFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ BookCityViewModel access$getMViewModel(BookCityFragment bookCityFragment) {
        return (BookCityViewModel) bookCityFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Fragment getCurrentFragment() {
        int currentItem;
        ViewPager2 viewPager2;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding != null && (viewPager2 = fragmentBookCityBinding.f11336i11i) != null) {
            currentItem = viewPager2.getCurrentItem();
        } else {
            currentItem = 0;
        }
        if (currentItem < this.fragments.size()) {
            return this.fragments.get(currentItem);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initAnmin() {
        ImageView imageView;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding != null) {
            imageView = fragmentBookCityBinding.f11321I1L11L;
        } else {
            imageView = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 8.0f, -20.0f, 6.0f, -6.0f, 0.0f, 1.0f, 0.0f);
        this.objectAnimation = objectAnimatorOfFloat;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(1500L);
        ObjectAnimator objectAnimator = this.objectAnimation;
        Intrinsics.checkNotNull(objectAnimator);
        objectAnimator.setRepeatCount(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10(BookCityFragment bookCityFragment, View view) {
        Context context = bookCityFragment.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            if (bookCityFragment.interactiveTaskItem != null) {
                try {
                    Context context2 = bookCityFragment.getContext();
                    InteractiveTask interactiveTask = bookCityFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask);
                    String type = interactiveTask.getType();
                    InteractiveTask interactiveTask2 = bookCityFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask2);
                    String jumpUrl = interactiveTask2.getJumpUrl();
                    InteractiveTask interactiveTask3 = bookCityFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask3);
                    com.novelah.util.llliI.m8553L11I(context2, type, jumpUrl, interactiveTask3.getExtra());
                    EventUtils eventUtils = EventUtils.INSTANCE;
                    InteractiveTask interactiveTask4 = bookCityFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask4);
                    String type2 = interactiveTask4.getType();
                    InteractiveTask interactiveTask5 = bookCityFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask5);
                    eventUtils.postJumpEvent(type2, interactiveTask5.getTaskId(), "Home_xuanfu_task");
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            com.novelah.util.llliI.m8552IiL(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11(BookCityFragment bookCityFragment, View view) {
        LinearLayout linearLayout;
        ImageView imageView;
        ImageView imageView2;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding != null && (imageView2 = fragmentBookCityBinding.f11329iI1iI) != null) {
            imageView2.setVisibility(4);
        }
        FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding2 != null && (imageView = fragmentBookCityBinding2.f11321I1L11L) != null) {
            imageView.setVisibility(4);
        }
        FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding3 != null && (linearLayout = fragmentBookCityBinding3.f11332ili11) != null) {
            linearLayout.setVisibility(8);
        }
        MainConstant.INSTANCE.setCloseIconShowHome(true);
        bookCityFragment.showTaskIcon(bookCityFragment.mUserIsRewardWaitReceiveResp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(BookCityFragment bookCityFragment, View view) {
        Context context;
        if (!AbstractC3169il.I1I(view.getId()) && (context = bookCityFragment.getContext()) != null) {
            SearchActivity.INSTANCE.open(context, bookCityFragment.searchBookName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7(BookCityFragment bookCityFragment, View view) {
        ImageView imageView;
        Context context = bookCityFragment.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            com.novelah.util.llliI.m8552IiL(context);
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding != null && (imageView = fragmentBookCityBinding.f11330iILilI) != null) {
                imageView.setImageResource(R$drawable.icon_check_in);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$36$lambda$19$lambda$17(BookCityFragment bookCityFragment, View view) {
        Context context;
        if (!AbstractC3169il.I1I(view.getId()) && (context = bookCityFragment.getContext()) != null && LoginUtil.INSTANCE.isLogin(context)) {
            ((BookCityViewModel) bookCityFragment.getMViewModel()).getUserFirstInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$36$lambda$19$lambda$18(BookCityFragment bookCityFragment, View view) {
        GuideTaskView guideTaskView;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding != null && (guideTaskView = fragmentBookCityBinding.f11327LlIl) != null) {
            guideTaskView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$24(BookCityFragment bookCityFragment, GetAppTaskStateResponse getAppTaskStateResponse) {
        ImageView imageView;
        ImageView imageView2;
        if (Intrinsics.areEqual(getAppTaskStateResponse.getTaskRedPointState(), "1")) {
            FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding != null && (imageView2 = fragmentBookCityBinding.f11330iILilI) != null) {
                imageView2.setImageResource(R$drawable.icon_check_in_red_dot);
            }
        } else {
            FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) bookCityFragment.getBinding();
            if (fragmentBookCityBinding2 != null && (imageView = fragmentBookCityBinding2.f11330iILilI) != null) {
                imageView.setImageResource(R$drawable.icon_check_in);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$36$lambda$29$lambda$25(BookCityFragment bookCityFragment, GetLastReadResp getLastReadResp, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        ((BookCityViewModel) bookCityFragment.getMViewModel()).doContinueReading(String.valueOf(getLastReadResp.getNovelId()));
        bookCityFragment.tempNovelChapterId = String.valueOf(getLastReadResp.getNovelChapterId());
        bookCityFragment.tempNovelChapterNo = String.valueOf(getLastReadResp.getChapterNo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$29$lambda$27(BookCityFragment bookCityFragment) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding != null && (guideBookHistoryView = fragmentBookCityBinding.f11325L11) != null) {
            guideBookHistoryView.setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$36$lambda$29$lambda$28(BookCityFragment bookCityFragment, View view) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) bookCityFragment.getBinding();
        if (fragmentBookCityBinding != null && (guideBookHistoryView = fragmentBookCityBinding.f11325L11) != null) {
            guideBookHistoryView.setVisibility(4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void postSetupFragmentListeners() {
        ViewPager2 viewPager2;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding != null && (viewPager2 = fragmentBookCityBinding.f11336i11i) != null) {
            viewPager2.post(new Runnable() { // from class: com.novelah.page.bookCity.Ll丨1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8556ill.setupFragmentListeners();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setupFragmentListeners() {
        View view;
        ImageView imageView;
        View view2;
        ImageView imageView2;
        final Fragment currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            this.onScrollListener = null;
            if (currentFragment instanceof RecommendFragment) {
                RecommendFragment recommendFragment = (RecommendFragment) currentFragment;
                recommendFragment.setOnBannerChangeListener(new RecommendFragment.OnBannerChangeListener() { // from class: com.novelah.page.bookCity.BookCityFragment.setupFragmentListeners.1
                    @Override // com.novelah.page.bookCity.recommend.RecommendFragment.OnBannerChangeListener
                    public void onBannerAvailable(boolean hasData) {
                        View view3;
                        ImageView imageView3;
                        if (BookCityFragment.this.getCurrentFragment() != currentFragment) {
                            return;
                        }
                        BookCityFragment.this.hasBanner = hasData;
                        if (hasData) {
                            return;
                        }
                        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(BookCityFragment.this);
                        if (fragmentBookCityBindingAccess$getBinding != null && (imageView3 = fragmentBookCityBindingAccess$getBinding.f11334lliiI1) != null) {
                            imageView3.setVisibility(8);
                        }
                        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding2 = BookCityFragment.access$getBinding(BookCityFragment.this);
                        if (fragmentBookCityBindingAccess$getBinding2 == null || (view3 = fragmentBookCityBindingAccess$getBinding2.f11337) == null) {
                            return;
                        }
                        view3.setVisibility(8);
                    }

                    @Override // com.novelah.page.bookCity.recommend.RecommendFragment.OnBannerChangeListener
                    public void onBannerChanged(String bannerUrl, boolean hasBannerData) {
                        if (BookCityFragment.this.getCurrentFragment() != currentFragment) {
                            return;
                        }
                        BookCityFragment.this.currentBannerUrl = bannerUrl;
                        BookCityFragment.this.hasBanner = hasBannerData;
                        BookCityFragment bookCityFragment = BookCityFragment.this;
                        bookCityFragment.updateBlurBackground(bannerUrl, hasBannerData, bookCityFragment.recommendScrollY);
                    }
                });
                recommendFragment.setOnScrollListener(new Function1() { // from class: com.novelah.page.bookCity.IL1Iii
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookCityFragment.setupFragmentListeners$lambda$48(this.f8547ill, ((Integer) obj).intValue());
                    }
                });
                String currentBannerUrl = recommendFragment.getCurrentBannerUrl();
                boolean zHasBannerData = recommendFragment.hasBannerData();
                this.hasBanner = zHasBannerData;
                updateBlurBackground(currentBannerUrl, zHasBannerData, this.recommendScrollY);
                return;
            }
            if (currentFragment instanceof ShortVideoFragment) {
                ShortVideoFragment shortVideoFragment = (ShortVideoFragment) currentFragment;
                shortVideoFragment.setOnBannerChangeListener(new ShortVideoFragment.OnBannerChangeListener() { // from class: com.novelah.page.bookCity.BookCityFragment.setupFragmentListeners.3
                    @Override // com.novelah.page.video.ShortVideoFragment.OnBannerChangeListener
                    public void onBannerAvailable(boolean hasData) {
                        View view3;
                        ImageView imageView3;
                        if (BookCityFragment.this.getCurrentFragment() != currentFragment) {
                            return;
                        }
                        BookCityFragment.this.hasBanner = hasData;
                        if (hasData) {
                            return;
                        }
                        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(BookCityFragment.this);
                        if (fragmentBookCityBindingAccess$getBinding != null && (imageView3 = fragmentBookCityBindingAccess$getBinding.f11334lliiI1) != null) {
                            imageView3.setVisibility(8);
                        }
                        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding2 = BookCityFragment.access$getBinding(BookCityFragment.this);
                        if (fragmentBookCityBindingAccess$getBinding2 == null || (view3 = fragmentBookCityBindingAccess$getBinding2.f11337) == null) {
                            return;
                        }
                        view3.setVisibility(8);
                    }

                    @Override // com.novelah.page.video.ShortVideoFragment.OnBannerChangeListener
                    public void onBannerChanged(String bannerUrl, boolean hasBannerData) {
                        if (BookCityFragment.this.getCurrentFragment() != currentFragment) {
                            return;
                        }
                        BookCityFragment.this.currentBannerUrl = bannerUrl;
                        BookCityFragment.this.hasBanner = hasBannerData;
                        BookCityFragment bookCityFragment = BookCityFragment.this;
                        bookCityFragment.updateBlurBackground(bannerUrl, hasBannerData, bookCityFragment.shortVideoScrollY);
                    }
                });
                shortVideoFragment.setOnScrollListener(new Function1() { // from class: com.novelah.page.bookCity.lIi丨I
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookCityFragment.setupFragmentListeners$lambda$49(this.f8577ill, ((Integer) obj).intValue());
                    }
                });
                String currentBannerUrl2 = shortVideoFragment.getCurrentBannerUrl();
                boolean zHasBannerData2 = shortVideoFragment.getHasBannerData();
                this.hasBanner = zHasBannerData2;
                updateBlurBackground(currentBannerUrl2, zHasBannerData2, this.shortVideoScrollY);
                return;
            }
            if (currentFragment instanceof RankFragment) {
                this.hasBanner = false;
                FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
                if (fragmentBookCityBinding != null && (imageView2 = fragmentBookCityBinding.f11334lliiI1) != null) {
                    imageView2.setVisibility(8);
                }
                FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) getBinding();
                if (fragmentBookCityBinding2 != null && (view2 = fragmentBookCityBinding2.f11337) != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            this.hasBanner = false;
            FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding3 != null && (imageView = fragmentBookCityBinding3.f11334lliiI1) != null) {
                imageView.setVisibility(8);
            }
            FragmentBookCityBinding fragmentBookCityBinding4 = (FragmentBookCityBinding) getBinding();
            if (fragmentBookCityBinding4 != null && (view = fragmentBookCityBinding4.f11337) != null) {
                view.setVisibility(8);
            }
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void findBaseView(boolean isAppearanceLightStatusBars) {
        View viewFindViewById;
        View view = getView();
        if (view != null && (viewFindViewById = view.findViewById(R$id.rl_top)) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.novelah.page.bookCity.IL丨丨l
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return BookCityFragment.findBaseView$lambda$3$lambda$2(this.f27837IL1Iii, view2, windowInsetsCompat);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelFragment
    public StateLayout getStateLayout() {
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding != null) {
            return fragmentBookCityBinding.f11331iiIIi11;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        ViewPager2 viewPager2;
        ImageView imageView;
        ImageView imageView2;
        ViewPager2 viewPager22;
        MagicIndicator magicIndicator;
        ViewPager2 viewPager23;
        StateLayout stateLayout;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        RelativeLayout relativeLayout;
        StateLayout stateLayout2;
        StateLayout stateLayout3;
        StateLayout stateLayout4;
        FragmentBookCityBinding fragmentBookCityBinding = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding != null && (stateLayout4 = fragmentBookCityBinding.f11331iiIIi11) != null) {
            stateLayout4.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentBookCityBinding fragmentBookCityBinding2 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding2 != null && (stateLayout3 = fragmentBookCityBinding2.f11331iiIIi11) != null) {
            stateLayout3.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentBookCityBinding fragmentBookCityBinding3 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding3 != null && (stateLayout2 = fragmentBookCityBinding3.f11331iiIIi11) != null) {
            stateLayout2.setErrorLayout(R$layout.error_view_night);
        }
        FragmentBookCityBinding fragmentBookCityBinding4 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding4 != null && (relativeLayout = fragmentBookCityBinding4.f28506iI) != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.iIlLiL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment.initView$lambda$5(this.f8575ill, view);
                }
            });
        }
        FragmentBookCityBinding fragmentBookCityBinding5 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding5 != null && (imageView5 = fragmentBookCityBinding5.f11330iILilI) != null) {
            imageView5.setImageResource(R$drawable.icon_check_in);
        }
        FragmentBookCityBinding fragmentBookCityBinding6 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding6 != null && (imageView4 = fragmentBookCityBinding6.f11330iILilI) != null) {
            imageView4.setVisibility(0);
        }
        FragmentBookCityBinding fragmentBookCityBinding7 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding7 != null && (imageView3 = fragmentBookCityBinding7.f11330iILilI) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.I11li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment.initView$lambda$7(this.f8545ill, view);
                }
            });
        }
        FragmentBookCityBinding fragmentBookCityBinding8 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding8 != null && (stateLayout = fragmentBookCityBinding8.f11331iiIIi11) != null) {
            stateLayout.onRefresh(new Function2() { // from class: com.novelah.page.bookCity.丨lL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BookCityFragment.initView$lambda$8(this.f8613ill, (StateLayout) obj, obj2);
                }
            });
        }
        FragmentBookCityBinding fragmentBookCityBinding9 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding9 != null && (viewPager23 = fragmentBookCityBinding9.f11336i11i) != null) {
            viewPager23.setAdapter(new VP2Adapter(this, this.fragments));
        }
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        Context context = getContext();
        List<String> list = this.texts;
        FragmentBookCityBinding fragmentBookCityBinding10 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding10 != null) {
            viewPager2 = fragmentBookCityBinding10.f11336i11i;
        } else {
            viewPager2 = null;
        }
        commonNavigator.setAdapter(new com.novelah.adapter.IL1Iii(context, list, viewPager2));
        FragmentBookCityBinding fragmentBookCityBinding11 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding11 != null && (magicIndicator = fragmentBookCityBinding11.f11335li11) != null) {
            magicIndicator.setNavigator(commonNavigator);
        }
        FragmentBookCityBinding fragmentBookCityBinding12 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding12 != null && (viewPager22 = fragmentBookCityBinding12.f11336i11i) != null) {
            viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.bookCity.BookCityFragment.initView.4
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrollStateChanged(int state) {
                    MagicIndicator magicIndicator2;
                    FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(BookCityFragment.this);
                    if (fragmentBookCityBindingAccess$getBinding == null || (magicIndicator2 = fragmentBookCityBindingAccess$getBinding.f11335li11) == null) {
                        return;
                    }
                    magicIndicator2.IL1Iii(state);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                    MagicIndicator magicIndicator2;
                    FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(BookCityFragment.this);
                    if (fragmentBookCityBindingAccess$getBinding == null || (magicIndicator2 = fragmentBookCityBindingAccess$getBinding.f11335li11) == null) {
                        return;
                    }
                    magicIndicator2.ILil(position, positionOffset, positionOffsetPixels);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    MagicIndicator magicIndicator2;
                    FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding;
                    FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding2;
                    ViewPager2 viewPager24;
                    ViewPager2 viewPager25;
                    BookCityFragment.this.selectTypeIndex = position;
                    if (position != 0 && (((fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(BookCityFragment.this)) == null || (viewPager25 = fragmentBookCityBindingAccess$getBinding.f11336i11i) == null || viewPager25.getOffscreenPageLimit() != 2) && (fragmentBookCityBindingAccess$getBinding2 = BookCityFragment.access$getBinding(BookCityFragment.this)) != null && (viewPager24 = fragmentBookCityBindingAccess$getBinding2.f11336i11i) != null)) {
                        viewPager24.setOffscreenPageLimit(2);
                    }
                    FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding3 = BookCityFragment.access$getBinding(BookCityFragment.this);
                    if (fragmentBookCityBindingAccess$getBinding3 != null && (magicIndicator2 = fragmentBookCityBindingAccess$getBinding3.f11335li11) != null) {
                        magicIndicator2.I1I(position);
                    }
                    BookCityFragment.this.setupFragmentListeners();
                }
            });
        }
        FragmentBookCityBinding fragmentBookCityBinding13 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding13 != null && (imageView2 = fragmentBookCityBinding13.f11321I1L11L) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.I11L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment.initView$lambda$10(this.f8544ill, view);
                }
            });
        }
        FragmentBookCityBinding fragmentBookCityBinding14 = (FragmentBookCityBinding) getBinding();
        if (fragmentBookCityBinding14 != null && (imageView = fragmentBookCityBinding14.f11329iI1iI) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.llliI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment.initView$lambda$11(this.f8579ill, view);
                }
            });
        }
        initAnmin();
        postSetupFragmentListeners();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((BookCityViewModel) getMViewModel()).getNovelCatalogList();
        ((BookCityViewModel) getMViewModel()).queryNovelTag();
        if (AppUtils.INSTANCE.getUserId().length() > 0) {
            ((BookCityViewModel) getMViewModel()).queryBubble();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        BookCityViewModel bookCityViewModel = (BookCityViewModel) getMViewModel();
        bookCityViewModel.getQueryNovelTagResponse().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.丨l丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$13(this.f8614ill, (QueryNovelTagResponse) obj);
            }
        }));
        bookCityViewModel.getVmCatalogList().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.丨丨丨1丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$15(this.f8615ill, (List) obj);
            }
        }));
        bookCityViewModel.getVmHomePageFloatInfoResp().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$19(this.f8549ill, (GetHomePageFloatInfoResp) obj);
            }
        }));
        bookCityViewModel.getVmUserFirstTaskInfoResp().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$23(this.f8546ill, (GetUserFirstTaskInfoResp) obj);
            }
        }));
        bookCityViewModel.getGetAppTaskStateResponse().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$24(this.f8550ill, (GetAppTaskStateResponse) obj);
            }
        }));
        bookCityViewModel.getVmLastReadResp().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$29(this.f8581ill, (GetLastReadResp) obj);
            }
        }));
        bookCityViewModel.getVmNovelDetailInfoResp().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$33(this.f8576ill, (GetNovelDetailInfoResp) obj);
            }
        }));
        bookCityViewModel.getVmGetUserIsRewardWaitReceiveResp().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$34(this.f8551ill, (GetUserIsRewardWaitReceiveResp) obj);
            }
        }));
        bookCityViewModel.getVmQueryBubbleResp().observe(getViewLifecycleOwner(), new BookCityFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookCityFragment.observe$lambda$36$lambda$35(this.f8557ill, (QueryBubbleResp) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.JUMP_HOME_BOOKCITY, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.bookCity.BookCityFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                if (Intrinsics.areEqual((String) t, EventUtils.NOVEL)) {
                    int i = 0;
                    for (T t2 : this.this$0.fragments) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        if (((Fragment) t2) instanceof RecommendFragment) {
                            FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(this.this$0);
                            if (fragmentBookCityBindingAccess$getBinding == null || (viewPager2 = fragmentBookCityBindingAccess$getBinding.f11336i11i) == null) {
                                return;
                            }
                            viewPager2.setCurrentItem(i);
                            return;
                        }
                        i = i2;
                    }
                }
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.SHOW_RANK, String.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.bookCity.BookCityFragment$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                if (this.this$0.fragments.size() > 0) {
                    Iterator<T> it = this.this$0.fragments.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        int i2 = i + 1;
                        if (((Fragment) it.next()) instanceof RankFragment) {
                            if (i < 0 || i >= this.this$0.fragments.size()) {
                                return;
                            }
                            this.this$0.selectTypeIndex = i;
                            FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(this.this$0);
                            if (fragmentBookCityBindingAccess$getBinding == null || (viewPager2 = fragmentBookCityBindingAccess$getBinding.f11336i11i) == null) {
                                return;
                            }
                            viewPager2.setCurrentItem(i);
                            return;
                        }
                        i = i2;
                    }
                }
            }
        });
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.SHORT_OR_NOVEL, String.class).mo15763IL(viewLifecycleOwner3, new Observer() { // from class: com.novelah.page.bookCity.BookCityFragment$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                if (this.this$0.fragments.size() > 0) {
                    Iterator<T> it = this.this$0.fragments.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        int i2 = i + 1;
                        if (((Fragment) it.next()) instanceof RecommendFragment) {
                            if (i < 0 || i >= this.this$0.fragments.size()) {
                                return;
                            }
                            this.this$0.selectTypeIndex = i;
                            FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(this.this$0);
                            if (fragmentBookCityBindingAccess$getBinding == null || (viewPager2 = fragmentBookCityBindingAccess$getBinding.f11336i11i) == null) {
                                return;
                            }
                            viewPager2.setCurrentItem(i);
                            return;
                        }
                        i = i2;
                    }
                }
            }
        });
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Switch_Novel_Column, Integer.class).mo15763IL(viewLifecycleOwner4, new Observer() { // from class: com.novelah.page.bookCity.BookCityFragment$observe$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                int iIntValue = ((Number) t).intValue();
                if (iIntValue < 0 || iIntValue >= this.this$0.fragments.size()) {
                    return;
                }
                this.this$0.selectTypeIndex = iIntValue;
                FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(this.this$0);
                if (fragmentBookCityBindingAccess$getBinding == null || (viewPager2 = fragmentBookCityBindingAccess$getBinding.f11336i11i) == null) {
                    return;
                }
                viewPager2.setCurrentItem(iIntValue);
            }
        });
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Logout_Success, Object.class).mo15763IL(viewLifecycleOwner5, new Observer() { // from class: com.novelah.page.bookCity.BookCityFragment$observe$$inlined$observe$5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BubbleView bubbleView;
                this.this$0.mUserIsRewardWaitReceiveResp = null;
                BookCityFragment bookCityFragment = this.this$0;
                bookCityFragment.showTaskIcon(bookCityFragment.mUserIsRewardWaitReceiveResp);
                FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(this.this$0);
                if (fragmentBookCityBindingAccess$getBinding == null || (bubbleView = fragmentBookCityBindingAccess$getBinding.f11333ill) == null) {
                    return;
                }
                bubbleView.clearView();
            }
        });
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner6, new Observer() { // from class: com.novelah.page.bookCity.BookCityFragment$observe$$inlined$observe$6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BubbleView bubbleView;
                FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(this.this$0);
                if (fragmentBookCityBindingAccess$getBinding != null && (bubbleView = fragmentBookCityBindingAccess$getBinding.f11333ill) != null) {
                    bubbleView.clearView();
                }
                BookCityFragment.access$getMViewModel(this.this$0).queryBubble();
            }
        });
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ObjectAnimator objectAnimator = this.objectAnimation;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.cancel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        if (strM4426IL != null && strM4426IL.length() != 0) {
            ((BookCityViewModel) getMViewModel()).getAppTaskState();
            ((BookCityViewModel) getMViewModel()).getUserIsRewardWaitReceive(GetUserIsRewardWaitReceiveReq.HOMEPAGE);
            GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp = this.mUserIsRewardWaitReceiveResp;
            if (getUserIsRewardWaitReceiveResp != null) {
                Intrinsics.checkNotNull(getUserIsRewardWaitReceiveResp);
                if (1 != getUserIsRewardWaitReceiveResp.isShowImg()) {
                    GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp2 = this.mUserIsRewardWaitReceiveResp;
                    Intrinsics.checkNotNull(getUserIsRewardWaitReceiveResp2);
                    if (getUserIsRewardWaitReceiveResp2.getSuspensionList() != null) {
                        GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp3 = this.mUserIsRewardWaitReceiveResp;
                        Intrinsics.checkNotNull(getUserIsRewardWaitReceiveResp3);
                        if (!getUserIsRewardWaitReceiveResp3.getSuspensionList().isEmpty()) {
                            this.mHandler.removeCallbacks(this.taskIconRunnable);
                            this.mHandler.postDelayed(this.taskIconRunnable, 10000L);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.mHandler.removeCallbacks(this.taskIconRunnable);
    }
}
