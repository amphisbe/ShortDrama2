package com.novelah.page.bookCity.recommend;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.bumptech.glide.L11I;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.Banner;
import com.novelah.net.response.BookRecommend;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetHomePageTaskListResp;
import com.novelah.net.response.GetLastReadResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.RecommendPageResp;
import com.novelah.net.response.TaskModule;
import com.novelah.page.bookCity.recommend.RecommendFragment;
import com.novelah.page.bookType.BookTypeActivity;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.offerTask.OfferTaskActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.FragmentRecommendNovelBinding;
import com.novelah.util.AbstractC3166Lil;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.LoginUtil;
import com.novelah.widget.BannerView;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.IExposureCallback;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u000223B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007J\u001a\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010 \u001a\u00020\nH\u0016J\b\u0010!\u001a\u00020\u000bH\u0014J\b\u0010\"\u001a\u00020\u000bH\u0014J\b\u0010#\u001a\u00020\u000bH\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020%H\u0014J\n\u0010&\u001a\u0004\u0018\u00010'H\u0016J\n\u0010(\u001a\u0004\u0018\u00010)H\u0016J<\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\n2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0/2\b\b\u0002\u00100\u001a\u000201H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/novelah/page/bookCity/recommend/RecommendFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/bookCity/recommend/RecommendVM;", "Lcom/novelah/storyon/databinding/FragmentRecommendNovelBinding;", "<init>", "()V", "onBannerChangeListener", "Lcom/novelah/page/bookCity/recommend/RecommendFragment$OnBannerChangeListener;", "onScrollListener", "Lkotlin/Function1;", "", "", "accumulatedScrollY", "setOnBannerChangeListener", "listener", "setOnScrollListener", "getCurrentBannerUrl", "", "hasBannerData", "", "mTaskBookRecommend", "Lcom/novelah/net/response/BookRecommend;", "offerTaskList", "", "Lcom/novelah/net/response/TaskModule;", "bookRecommendList", "getBookRecommendList", "()Ljava/util/List;", "setBookRecommendList", "(Ljava/util/List;)V", "tempNovelChapterId", "tempNovelChapterNo", "getLayoutRes", "initView", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "countDownCoroutines", "Lkotlinx/coroutines/Job;", "total", "onTick", "onFinish", "Lkotlin/Function0;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "OnBannerChangeListener", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendFragment extends BaseRecyclerViewModelFragment<RecommendVM, FragmentRecommendNovelBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int accumulatedScrollY;
    private OnBannerChangeListener onBannerChangeListener;
    private Function1<? super Integer, Unit> onScrollListener;
    private BookRecommend mTaskBookRecommend = new BookRecommend(BookRecommend.INSTANCE.getTASK(), null, null, null, null, null, false, 126, null);
    private List<TaskModule> offerTaskList = new ArrayList();
    private List<BookRecommend> bookRecommendList = new ArrayList();
    private String tempNovelChapterId = "";
    private String tempNovelChapterNo = "";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/novelah/page/bookCity/recommend/RecommendFragment$Companion;", "", "<init>", "()V", "getInstance", "Lcom/novelah/page/bookCity/recommend/RecommendFragment;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RecommendFragment getInstance() {
            Bundle bundle = new Bundle();
            RecommendFragment recommendFragment = new RecommendFragment();
            recommendFragment.setArguments(bundle);
            return recommendFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/novelah/page/bookCity/recommend/RecommendFragment$OnBannerChangeListener;", "", "onBannerChanged", "", "bannerUrl", "", "hasBannerData", "", "onBannerAvailable", "hasData", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnBannerChangeListener {
        void onBannerAvailable(boolean hasData);

        void onBannerChanged(String bannerUrl, boolean hasBannerData);
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendFragment$countDownCoroutines$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendFragment$countDownCoroutines$1", f = "RecommendFragment.kt", i = {0, 0, 1, 1}, l = {1110, 1111}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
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
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.recommend.RecommendFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendFragment$countDownCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendFragment$countDownCoroutines$2", f = "RecommendFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendFragment$countDownCoroutines$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendFragment$countDownCoroutines$3", f = "RecommendFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_recommend_novel;
    }

    private final Job countDownCoroutines(int total, Function1<? super Integer, Unit> onTick, Function0<Unit> onFinish, CoroutineScope scope) {
        return FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(total, null)), Dispatchers.getDefault()), new AnonymousClass2(onFinish, null)), new AnonymousClass3(onTick, null)), Dispatchers.getMain()), scope);
    }

    public static /* synthetic */ Job countDownCoroutines$default(RecommendFragment recommendFragment, int i, Function1 function1, Function0 function0, CoroutineScope coroutineScope, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            coroutineScope = LifecycleOwnerKt.getLifecycleScope(recommendFragment);
        }
        return recommendFragment.countDownCoroutines(i, function1, function0, coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$2(RecommendFragment recommendFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((RecommendVM) recommendFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28(final RecommendFragment recommendFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.onCreate(new Function2() { // from class: com.novelah.page.bookCity.recommend.I11li1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendFragment.initView$lambda$28$lambda$20(this.f8583ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        Function2 function2 = new Function2() { // from class: com.novelah.page.bookCity.recommend.丨lL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(RecommendFragment.initView$lambda$28$lambda$21((BookRecommend) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(BookRecommend.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(BookRecommend.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(BookRecommend.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.recommend.I11L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.initView$lambda$28$lambda$27(this.f8582ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20(final RecommendFragment recommendFragment, BindingAdapter.BindingViewHolder onCreate, int i) {
        Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
        switch (i) {
            case R$layout.item_home_task_layout /* 2131558721 */:
                RecyclerUtilsKt.setup(RecyclerUtilsKt.grid$default((RecyclerView) onCreate.findView(R$id.recycler_task), 4, 0, false, false, 14, null), new Function2() { // from class: com.novelah.page.bookCity.recommend.Lil
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendFragment.initView$lambda$28$lambda$20$lambda$10(this.f8595ill, (BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                break;
            case R$layout.view_item_error_correct /* 2131559297 */:
                RecyclerView recyclerView = (RecyclerView) onCreate.findView(R$id.recycler_view_error);
                RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookCity.recommend.ll丨L1ii
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendFragment.initView$lambda$28$lambda$20$lambda$16((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                recyclerView.setLayoutManager(new LinearLayoutManager(onCreate.getContext(), 0, false));
                break;
            case R$layout.view_item_great_book /* 2131559300 */:
                RecyclerView recyclerView2 = (RecyclerView) onCreate.findView(R$id.recycler_view);
                RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookCity.recommend.IL丨丨l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendFragment.initView$lambda$28$lambda$20$lambda$7((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                recyclerView2.setLayoutManager(new GridLayoutManager(onCreate.getContext(), 3));
                break;
            case R$layout.view_item_integral /* 2131559305 */:
                RecyclerView recyclerView3 = (RecyclerView) onCreate.findView(R$id.recycler_view_limit);
                RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView3, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookCity.recommend.lI丨lii
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendFragment.initView$lambda$28$lambda$20$lambda$19((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                recyclerView3.setLayoutManager(new GridLayoutManager(onCreate.getContext(), 2));
                break;
            case R$layout.view_item_new_book /* 2131559308 */:
                RecyclerView recyclerView4 = (RecyclerView) onCreate.findView(R$id.recycler_view_new);
                RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView4, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookCity.recommend.LlLI1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendFragment.initView$lambda$28$lambda$20$lambda$13((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                recyclerView4.setLayoutManager(new GridLayoutManager(onCreate.getContext(), 3, 0, false));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$10(final RecommendFragment recommendFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(TaskModule.class.getModifiers());
        final int i = R$layout.item_offertask_main_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(TaskModule.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$10$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(TaskModule.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$10$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.recommend.丨l丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$10$lambda$8((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_root, new Function2() { // from class: com.novelah.page.bookCity.recommend.丨丨丨1丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$10$lambda$9(this.f8611ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$10$lambda$8(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        TaskModule taskModule = (TaskModule) onBind.getModel();
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_task_icon);
        AppCompatTextView appCompatTextView = (AppCompatTextView) onBind.findView(R$id.tv_task_tag);
        TextView textView = (TextView) onBind.findView(R$id.tv_task_name);
        if (!TextUtils.isEmpty(taskModule.getTaskName())) {
            textView.setText(taskModule.getTaskName());
        }
        if (TextUtils.isEmpty(taskModule.getTaskTag())) {
            appCompatTextView.setVisibility(8);
        } else {
            appCompatTextView.setText(taskModule.getTaskTag());
            appCompatTextView.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.shape_offertask_tag));
            appCompatTextView.setVisibility(0);
        }
        if (TextUtils.isEmpty(taskModule.getTaskImage())) {
            imageView.setImageResource(2131231472);
        } else if (onBind.getContext() != null) {
            ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(taskModule.getTaskImage()).m139951(2131231472)).Lil(2131231472)).m13976L11I(p143l1IIi1.ILL.f30919IL1Iii)).m4194iLI(imageView);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$10$lambda$9(RecommendFragment recommendFragment, BindingAdapter.BindingViewHolder onClick, int i) {
        String taskId;
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        TaskModule taskModule = (TaskModule) onClick.getModel();
        if (!Intrinsics.areEqual("1", taskModule.getJumpMode()) && !Intrinsics.areEqual("2", taskModule.getJumpMode()) && !Intrinsics.areEqual("40", taskModule.getJumpMode()) && !LoginUtil.INSTANCE.isLogin(onClick.getContext())) {
            return Unit.INSTANCE;
        }
        if (taskModule.isIntegralWall() == 1) {
            OfferTaskActivity.INSTANCE.open(onClick.getContext(), taskModule.getTaskId());
        } else {
            try {
                safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(recommendFragment, com.novelah.util.llliI.ILil(onClick.getContext(), taskModule.getJumpMode(), taskModule.getDownloadUrl(), taskModule.getExtra()));
                EventUtils eventUtils = EventUtils.INSTANCE;
                String jumpMode = taskModule.getJumpMode();
                if (taskModule.getTaskId() == null) {
                    taskId = "";
                } else {
                    taskId = taskModule.getTaskId();
                    Intrinsics.checkNotNull(taskId);
                }
                eventUtils.postJumpEvent(jumpMode, taskId, "Home_task");
            } catch (Exception unused) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$13(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.view_item_new_book_child3;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$13$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$13$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.recommend.iIi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$13$lambda$11((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.bookCity.recommend.iIlLiL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$13$lambda$12((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$28$lambda$20$lambda$13$lambda$11(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_book_name)).setText(((NovelBean) objectRef.element).name);
        ((TextView) onBind.findView(R$id.tv_author)).setText(((NovelBean) objectRef.element).getAuthor());
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_img);
        TagView tagView = (TagView) onBind.findView(R$id.tagView);
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((NovelBean) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(((NovelBean) objectRef.element).contractOnlyOne == 1);
        tagView.setData(((NovelBean) objectRef.element).labelList);
        onBind.findView(R$id.tv_state_free).setVisibility(8);
        int status = ((NovelBean) objectRef.element).getStatus();
        if (status == 1) {
            onBind.findView(R$id.tv_state_serialization).setVisibility(0);
            onBind.findView(R$id.tv_state_end).setVisibility(8);
        } else if (status != 2) {
            onBind.findView(R$id.tv_state_serialization).setVisibility(8);
            onBind.findView(R$id.tv_state_end).setVisibility(8);
        } else {
            onBind.findView(R$id.tv_state_serialization).setVisibility(8);
            onBind.findView(R$id.tv_state_end).setVisibility(0);
        }
        ExposureLayout exposureLayout = (ExposureLayout) onBind.findView(R$id.exposureLayout);
        exposureLayout.setTimeLimit(2000);
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$4$1$3$1$1
            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_newbook_show_" + objectRef.element.novelId, String.valueOf(objectRef.element.novelId), objectRef.element.recommend, 0, 16, null);
                App.INSTANCE.getFireBaseInstance().IL1Iii("Home_newbook_show_" + objectRef.element.novelId, new Bundle());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$13$lambda$12(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelBean novelBean = (NovelBean) onClick.getModel();
        NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(novelBean.novelId), "Home_newbook", novelBean.recommend);
        EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_newbook_click_" + novelBean.novelId, String.valueOf(novelBean.novelId), novelBean.recommend, 0, 16, null);
        App.INSTANCE.getFireBaseInstance().IL1Iii("Home_newbook_click_" + novelBean.novelId, new Bundle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$16(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.view_item_error_correct_child;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$16$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$16$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.recommend.L丨1l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$16$lambda$14((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.bookCity.recommend.丨iI丨丨LLl
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$16$lambda$15((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$16$lambda$14(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        NovelBean novelBean = (NovelBean) onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_book_name)).setText(novelBean.name);
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_img);
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(novelBean.getPhoto()).m139951(R$drawable.ic_book_list_default_night)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(novelBean.contractOnlyOne == 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$16$lambda$15(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(((NovelBean) onClick.getModel()).novelId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$19(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.view_item_integral_child;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$19$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$19$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.recommend.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$19$lambda$17((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.bookCity.recommend.Ll丨1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$19$lambda$18((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$28$lambda$20$lambda$19$lambda$17(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_book_name)).setText(((NovelBean) objectRef.element).name);
        ((TextView) onBind.findView(R$id.tv_author)).setText(((NovelBean) objectRef.element).getAuthor());
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_img);
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((NovelBean) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(((NovelBean) objectRef.element).contractOnlyOne == 1);
        ExposureLayout exposureLayout = (ExposureLayout) onBind.findView(R$id.exposureLayout);
        exposureLayout.setTimeLimit(2000);
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$4$1$5$1$1
            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_limitfree_show_" + objectRef.element.novelId, String.valueOf(objectRef.element.novelId), objectRef.element.recommend, 0, 16, null);
                App.INSTANCE.getFireBaseInstance().IL1Iii("Home_limitfree_show_" + objectRef.element.novelId, new Bundle());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$19$lambda$18(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelBean novelBean = (NovelBean) onClick.getModel();
        NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(novelBean.novelId), "Home_limitfree", novelBean.recommend);
        EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_limitfree_click_" + novelBean.novelId, String.valueOf(novelBean.novelId), novelBean.recommend, 0, 16, null);
        App.INSTANCE.getFireBaseInstance().IL1Iii("Home_limitfree_click_" + novelBean.novelId, new Bundle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$7(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.onCreate(new Function2() { // from class: com.novelah.page.bookCity.recommend.IL1Iii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$7$lambda$4((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.view_item_great_book_child;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$7$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$lambda$28$lambda$20$lambda$7$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.recommend.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$7$lambda$5((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.bookCity.recommend.llliI
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendFragment.initView$lambda$28$lambda$20$lambda$7$lambda$6((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$7$lambda$4(BindingAdapter.BindingViewHolder onCreate, int i) {
        Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$28$lambda$20$lambda$7$lambda$5(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_book_name)).setText(((NovelBean) objectRef.element).name);
        ((TextView) onBind.findView(R$id.tv_author)).setText(((NovelBean) objectRef.element).getAuthor());
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_img);
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((NovelBean) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(((NovelBean) objectRef.element).contractOnlyOne == 1);
        ExposureLayout exposureLayout = (ExposureLayout) onBind.findView(R$id.exposureLayout);
        exposureLayout.setTimeLimit(2000);
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$4$1$1$2$1
            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_editorcho_show_" + objectRef.element.novelId, String.valueOf(objectRef.element.novelId), objectRef.element.recommend, 0, 16, null);
                App.INSTANCE.getFireBaseInstance().IL1Iii("Home_editorcho_show_" + objectRef.element.novelId, new Bundle());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$28$lambda$20$lambda$7$lambda$6(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelBean novelBean = (NovelBean) onClick.getModel();
        NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(novelBean.novelId), "Home_editorcho", novelBean.recommend);
        App.INSTANCE.getFireBaseInstance().IL1Iii("Home_editorcho_click_" + novelBean.novelId, new Bundle());
        EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_editorcho_click_" + novelBean.novelId, String.valueOf(novelBean.novelId), novelBean.recommend, 0, 16, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$28$lambda$21(BookRecommend addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        int type = addType.getType();
        BookRecommend.Companion companion = BookRecommend.INSTANCE;
        return type == companion.getBANANER() ? R$layout.view_home_banner : type == companion.getTASK() ? R$layout.item_home_task_layout : type == companion.getGOODSLIST() ? R$layout.view_item_great_book : type == companion.getNEW_BOOK() ? R$layout.view_item_new_book : type == companion.getERROR_CORRECT() ? R$layout.view_item_error_correct : type == companion.getLIMIT_INTEGRAL() ? R$layout.view_item_integral : type == companion.getLIKE() ? R$layout.view_item_like : type == companion.getLIKE_ITEM() ? R$layout.item_new_list_main_guess : R$layout.view_item_hot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.novelah.net.response.NovelBean] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Unit initView$lambda$28$lambda$27(final RecommendFragment recommendFragment, final BindingAdapter.BindingViewHolder onBind) {
        String summary;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        imageUrl = null;
        String imageUrl = null;
        z = true;
        boolean z = true;
        switch (onBind.getItemViewType()) {
            case R$layout.item_home_task_layout /* 2131558721 */:
                ((RecyclerView) onBind.findView(R$id.recycler_task)).setLayoutManager(new GridLayoutManager(onBind.getContext(), recommendFragment.offerTaskList.isEmpty() ? 1 : recommendFragment.offerTaskList.size()));
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_task), recommendFragment.offerTaskList);
                ((RecyclerView) onBind.findView(R$id.recycler_task)).setVisibility(recommendFragment.offerTaskList.isEmpty() ? 8 : 0);
                break;
            case R$layout.item_new_list_main_guess /* 2131558748 */:
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = ((BookRecommend) objectRef.element).getNovelBean();
                TextView textView = (TextView) onBind.findView(R$id.tv_bookname);
                NovelBean novelBean = (NovelBean) objectRef2.element;
                textView.setText(novelBean != null ? novelBean.name : null);
                TextView textView2 = (TextView) onBind.findView(R$id.tv_bookauthor);
                NovelBean novelBean2 = (NovelBean) objectRef2.element;
                textView2.setText(novelBean2 != null ? novelBean2.getAuthor() : null);
                TextView textView3 = (TextView) onBind.findView(R$id.tv_bookdesc);
                NovelBean novelBean3 = (NovelBean) objectRef2.element;
                textView3.setText((novelBean3 == null || (summary = novelBean3.getSummary()) == null) ? null : StringsKt.trim((CharSequence) summary).toString());
                TextView textView4 = (TextView) onBind.findView(R$id.tv_state_serialization);
                LinearLayout linearLayout = (LinearLayout) onBind.findView(R$id.ll_book_item);
                TextView textView5 = (TextView) onBind.findView(R$id.tv_state_free);
                TextView textView6 = (TextView) onBind.findView(R$id.tv_state_end);
                RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_book);
                TagView tagView = (TagView) onBind.findView(R$id.tagView);
                textView5.setVisibility(8);
                NovelBean novelBean4 = (NovelBean) objectRef2.element;
                Integer numValueOf = novelBean4 != null ? Integer.valueOf(novelBean4.getStatus()) : null;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    textView4.setVisibility(0);
                    textView6.setVisibility(8);
                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                    textView4.setVisibility(8);
                    textView6.setVisibility(0);
                } else {
                    textView4.setVisibility(8);
                    textView6.setVisibility(8);
                }
                L11I l11iI11li1 = com.bumptech.glide.ILil.I11li1(onBind.getContext());
                NovelBean novelBean5 = (NovelBean) objectRef2.element;
                ((IiL) l11iI11li1.m4203ILl(novelBean5 != null ? novelBean5.getPhoto() : null).m139951(R$drawable.ic_book_list_default_night)).m4194iLI(roundImageView);
                NovelBean novelBean6 = (NovelBean) objectRef2.element;
                roundImageView.m8599iILLL1((novelBean6 != null ? Integer.valueOf(novelBean6.contractOnlyOne) : null) == 1);
                NovelBean novelBean7 = (NovelBean) objectRef2.element;
                tagView.setData(novelBean7 != null ? novelBean7.labelList : null);
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.丨丨LLlI1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommendFragment.initView$lambda$28$lambda$27$lambda$26(onBind, objectRef2, view);
                    }
                });
                ExposureLayout exposureLayout = (ExposureLayout) onBind.findView(R$id.exposureLayout);
                exposureLayout.setTimeLimit(2000);
                exposureLayout.setShowRatio(0.5f);
                exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$4$3$8
                    @Override // com.novelah.widget.IExposureCallback
                    public void show() {
                        EventUtils eventUtils = EventUtils.INSTANCE;
                        NovelBean novelBean8 = objectRef2.element;
                        String str = "Home_guessyoulike_show_" + (novelBean8 != null ? Long.valueOf(novelBean8.novelId) : null);
                        NovelBean novelBean9 = objectRef2.element;
                        String strValueOf = String.valueOf(novelBean9 != null ? Long.valueOf(novelBean9.novelId) : null);
                        NovelBean novelBean10 = objectRef2.element;
                        EventUtils.sendEvent$default(eventUtils, "show", str, strValueOf, novelBean10 != null ? novelBean10.recommend : null, 0, 16, null);
                        FirebaseAnalytics fireBaseInstance = App.INSTANCE.getFireBaseInstance();
                        NovelBean novelBean11 = objectRef2.element;
                        fireBaseInstance.IL1Iii("Home_guessyoulike_show_" + (novelBean11 != null ? Long.valueOf(novelBean11.novelId) : null), new Bundle());
                    }
                });
                break;
            case R$layout.view_home_banner /* 2131559290 */:
                final BannerView bannerView = (BannerView) onBind.findView(R$id.bannerView);
                bannerView.Ilil(8, 8, 1.0f);
                List<Banner> bannerList = ((BookRecommend) objectRef.element).getBannerList();
                List<Banner> list = bannerList;
                if (list != null && !list.isEmpty()) {
                    z = false;
                }
                boolean z2 = !z;
                if (!z) {
                    Intrinsics.checkNotNull(bannerList);
                    if (!list.isEmpty()) {
                        imageUrl = bannerList.get(0).getImageUrl();
                    }
                }
                OnBannerChangeListener onBannerChangeListener = recommendFragment.onBannerChangeListener;
                if (onBannerChangeListener != null) {
                    onBannerChangeListener.onBannerChanged(imageUrl, z2);
                }
                OnBannerChangeListener onBannerChangeListener2 = recommendFragment.onBannerChangeListener;
                if (onBannerChangeListener2 != null) {
                    onBannerChangeListener2.onBannerAvailable(z2);
                }
                bannerView.setOnBannerChangeListener(new BannerView.I1I() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$4$3$1
                    @Override // com.novelah.widget.BannerView.I1I
                    public void onBannerChanged(String imageUrl2, int position) {
                        RecommendFragment.OnBannerChangeListener onBannerChangeListener3 = this.this$0.onBannerChangeListener;
                        if (onBannerChangeListener3 != null) {
                            onBannerChangeListener3.onBannerChanged(imageUrl2, true);
                        }
                    }
                });
                bannerView.m8578lLi1LL(((BookRecommend) objectRef.element).getBannerList(), 0);
                recommendFragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$initView$4$3$2

                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Lifecycle.Event.values().length];
                            try {
                                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        BannerView bannerView2;
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                        if (i == 1) {
                            BannerView bannerView3 = bannerView;
                            if (bannerView3 != null) {
                                bannerView3.I1I();
                                return;
                            }
                            return;
                        }
                        if (i != 2) {
                            if (i == 3 && (bannerView2 = bannerView) != null) {
                                bannerView2.m8576IiL();
                                return;
                            }
                            return;
                        }
                        BannerView bannerView4 = bannerView;
                        if (bannerView4 != null) {
                            bannerView4.m8577iILLL1();
                        }
                    }
                });
                break;
            case R$layout.view_item_error_correct /* 2131559297 */:
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_view_error), ((BookRecommend) objectRef.element).getNovelBeanList());
                onBind.findView(R$id.ll_more).setVisibility(((BookRecommend) objectRef.element).getNovelBeanList().size() >= 12 ? 0 : 8);
                onBind.findView(R$id.ll_more).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.LL1IL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommendFragment.initView$lambda$28$lambda$27$lambda$24(objectRef, onBind, view);
                    }
                });
                break;
            case R$layout.view_item_great_book /* 2131559300 */:
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_view), ((BookRecommend) objectRef.element).getNovelBeanList());
                onBind.findView(R$id.ll_refresh).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.L丨lLLL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommendFragment.initView$lambda$28$lambda$27$lambda$22(this.f8598ill, view);
                    }
                });
                break;
            case R$layout.view_item_integral /* 2131559305 */:
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_view_limit), ((BookRecommend) objectRef.element).getNovelBeanList());
                onBind.findView(R$id.ll_more).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.L11丨丨丨1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommendFragment.initView$lambda$28$lambda$27$lambda$25(objectRef, onBind, view);
                    }
                });
                break;
            case R$layout.view_item_new_book /* 2131559308 */:
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_view_new), ((BookRecommend) objectRef.element).getNovelBeanList());
                if (((BookRecommend) objectRef.element).getNovelBeanList().size() == 1 || ((BookRecommend) objectRef.element).getNovelBeanList().size() == 2) {
                    ((RecyclerView) onBind.findView(R$id.recycler_view_new)).setLayoutManager(new GridLayoutManager(onBind.getContext(), 2, 0, false));
                }
                onBind.findView(R$id.ll_more).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.lI丨II
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommendFragment.initView$lambda$28$lambda$27$lambda$23(objectRef, onBind, view);
                    }
                });
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$28$lambda$27$lambda$26(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        NovelDetailActivity.Companion companion = NovelDetailActivity.INSTANCE;
        Context context = bindingViewHolder.getContext();
        NovelBean novelBean = (NovelBean) objectRef.element;
        String strValueOf = String.valueOf(novelBean != null ? Long.valueOf(novelBean.novelId) : null);
        NovelBean novelBean2 = (NovelBean) objectRef.element;
        companion.open(context, strValueOf, "Home_guessyoulike", novelBean2 != null ? novelBean2.recommend : null);
        EventUtils eventUtils = EventUtils.INSTANCE;
        NovelBean novelBean3 = (NovelBean) objectRef.element;
        String str = "Home_guessyoulike_click_" + (novelBean3 != null ? Long.valueOf(novelBean3.novelId) : null);
        NovelBean novelBean4 = (NovelBean) objectRef.element;
        String strValueOf2 = String.valueOf(novelBean4 != null ? Long.valueOf(novelBean4.novelId) : null);
        NovelBean novelBean5 = (NovelBean) objectRef.element;
        EventUtils.sendEvent$default(eventUtils, "click", str, strValueOf2, novelBean5 != null ? novelBean5.recommend : null, 0, 16, null);
        FirebaseAnalytics fireBaseInstance = App.INSTANCE.getFireBaseInstance();
        NovelBean novelBean6 = (NovelBean) objectRef.element;
        fireBaseInstance.IL1Iii("Home_guessyoulike_click_" + (novelBean6 != null ? Long.valueOf(novelBean6.novelId) : null), new Bundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$3(RecommendFragment recommendFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((RecommendVM) recommendFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$36(RecommendFragment recommendFragment, RecommendPageResp recommendPageResp) {
        RecyclerView recyclerView;
        OnBannerChangeListener onBannerChangeListener;
        if (recommendPageResp != null) {
            recommendFragment.bookRecommendList.clear();
            recommendFragment.accumulatedScrollY = 0;
            List<Banner> bannerImageList = recommendPageResp.getBannerImageList();
            if (bannerImageList != null) {
                List<Banner> list = bannerImageList;
                boolean zIsEmpty = list.isEmpty();
                boolean z = !zIsEmpty;
                OnBannerChangeListener onBannerChangeListener2 = recommendFragment.onBannerChangeListener;
                if (onBannerChangeListener2 != null) {
                    onBannerChangeListener2.onBannerAvailable(z);
                }
                if (!zIsEmpty) {
                    recommendFragment.bookRecommendList.add(new BookRecommend(BookRecommend.INSTANCE.getBANANER(), null, null, bannerImageList, null, null, false, 118, null));
                    if (!list.isEmpty() && (onBannerChangeListener = recommendFragment.onBannerChangeListener) != null) {
                        onBannerChangeListener.onBannerChanged(bannerImageList.get(0).getImageUrl(), true);
                    }
                }
            }
            recommendFragment.bookRecommendList.add(recommendFragment.mTaskBookRecommend);
            List<NovelBean> goodList = recommendPageResp.getGoodList();
            if (goodList != null && !goodList.isEmpty()) {
                recommendFragment.bookRecommendList.add(new BookRecommend(BookRecommend.INSTANCE.getGOODSLIST(), null, goodList, null, null, null, false, 122, null));
            }
            List<NovelBean> recentlyList = recommendPageResp.getRecentlyList();
            if (recentlyList != null && !recentlyList.isEmpty()) {
                recommendFragment.bookRecommendList.add(new BookRecommend(BookRecommend.INSTANCE.getNEW_BOOK(), null, recentlyList, null, null, null, false, 122, null));
            }
            List<NovelBean> correctionList = recommendPageResp.getCorrectionList();
            if (correctionList != null && !correctionList.isEmpty()) {
                recommendFragment.bookRecommendList.add(new BookRecommend(BookRecommend.INSTANCE.getERROR_CORRECT(), null, correctionList, null, null, null, false, 122, null));
            }
            List<NovelBean> guessLikeList = recommendPageResp.getGuessLikeList();
            if (guessLikeList != null && !guessLikeList.isEmpty()) {
                recommendFragment.bookRecommendList.add(new BookRecommend(BookRecommend.INSTANCE.getLIKE(), null, null, null, null, null, false, 126, null));
                List<NovelBean> list2 = guessLikeList;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Boolean.valueOf(recommendFragment.bookRecommendList.add(new BookRecommend(BookRecommend.INSTANCE.getLIKE_ITEM(), (NovelBean) it.next(), null, null, null, null, false, 124, null))));
                }
            }
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding != null && (recyclerView = fragmentRecommendNovelBinding.f11525lliiI1) != null) {
                RecyclerUtilsKt.setModels(recyclerView, recommendFragment.bookRecommendList);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$39(RecommendFragment recommendFragment, List list) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView2;
        if (list != null) {
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            Object obj = null;
            List<Object> models = (fragmentRecommendNovelBinding == null || (recyclerView2 = fragmentRecommendNovelBinding.f11525lliiI1) == null) ? null : RecyclerUtilsKt.getModels(recyclerView2);
            Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.List<com.novelah.net.response.BookRecommend>");
            Iterator<T> it = models.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((BookRecommend) next).getType() == BookRecommend.INSTANCE.getGOODSLIST()) {
                    obj = next;
                    break;
                }
            }
            BookRecommend bookRecommend = (BookRecommend) obj;
            if (bookRecommend != null) {
                bookRecommend.setNovelBeanList(list);
            }
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding2 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding2 != null && (recyclerView = fragmentRecommendNovelBinding2.f11525lliiI1) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$43(RecommendFragment recommendFragment, List list) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView2;
        if (list != null) {
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            Object obj = null;
            List<Object> models = (fragmentRecommendNovelBinding == null || (recyclerView2 = fragmentRecommendNovelBinding.f11525lliiI1) == null) ? null : RecyclerUtilsKt.getModels(recyclerView2);
            Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.MutableList<com.novelah.net.response.BookRecommend>");
            List listAsMutableList = TypeIntrinsics.asMutableList(models);
            Iterator it = listAsMutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((BookRecommend) next).getType() == BookRecommend.INSTANCE.getLIKE()) {
                    obj = next;
                    break;
                }
            }
            BookRecommend bookRecommend = (BookRecommend) obj;
            if (list.size() > 0 && bookRecommend == null) {
                listAsMutableList.add(new BookRecommend(BookRecommend.INSTANCE.getLIKE(), null, null, null, null, null, false, 126, null));
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(Boolean.valueOf(listAsMutableList.add(new BookRecommend(BookRecommend.INSTANCE.getLIKE_ITEM(), (NovelBean) it2.next(), null, null, null, null, false, 124, null))));
            }
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding2 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding2 != null && (recyclerView = fragmentRecommendNovelBinding2.f11525lliiI1) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$45(RecommendFragment recommendFragment, GetHomePageTaskListResp getHomePageTaskListResp) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView2;
        RecyclerView.Adapter adapter2;
        if (getHomePageTaskListResp != null && getHomePageTaskListResp.isShowTaskModule() == 1 && getHomePageTaskListResp.getTaskInfoList() != null && getHomePageTaskListResp.getTaskInfoList().size() > 0) {
            recommendFragment.offerTaskList.clear();
            recommendFragment.offerTaskList.addAll(getHomePageTaskListResp.getTaskInfoList());
            Iterator<TaskModule> it = recommendFragment.offerTaskList.iterator();
            while (it.hasNext()) {
                TaskModule next = it.next();
                if (!TextUtils.isEmpty(next.getTaskPackageName()) && next.getTaskStatus() != 1 && AbstractC3166Lil.I1I(recommendFragment.getContext(), next.getTaskPackageName())) {
                    it.remove();
                }
            }
            if (recommendFragment.offerTaskList.size() > 1) {
                if (recommendFragment.offerTaskList.size() > 4) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < 4; i++) {
                        arrayList.add(recommendFragment.offerTaskList.remove(0));
                    }
                    recommendFragment.offerTaskList.clear();
                    recommendFragment.offerTaskList.addAll(arrayList);
                }
                FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
                if (fragmentRecommendNovelBinding != null && (recyclerView2 = fragmentRecommendNovelBinding.f11525lliiI1) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
                    adapter2.notifyDataSetChanged();
                }
            } else {
                recommendFragment.offerTaskList.clear();
                FragmentRecommendNovelBinding fragmentRecommendNovelBinding2 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
                if (fragmentRecommendNovelBinding2 != null && (recyclerView = fragmentRecommendNovelBinding2.f11525lliiI1) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$50(final RecommendFragment recommendFragment, final GetLastReadResp getLastReadResp) {
        GuideBookHistoryView guideBookHistoryView;
        GuideBookHistoryView guideBookHistoryView2;
        GuideBookHistoryView guideBookHistoryView3;
        GuideBookHistoryView guideBookHistoryView4;
        GuideBookHistoryView guideBookHistoryView5;
        GuideBookHistoryView guideBookHistoryView6;
        if (getLastReadResp != null) {
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding != null && (guideBookHistoryView6 = fragmentRecommendNovelBinding.f11526) != null) {
                guideBookHistoryView6.setVisibility(0);
            }
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding2 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding2 != null && (guideBookHistoryView5 = fragmentRecommendNovelBinding2.f11526) != null) {
                guideBookHistoryView5.setTitle(getLastReadResp.getName());
            }
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding3 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding3 != null && (guideBookHistoryView4 = fragmentRecommendNovelBinding3.f11526) != null) {
                guideBookHistoryView4.setchapterNo(String.valueOf(getLastReadResp.getChapterNo()));
            }
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding4 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding4 != null && (guideBookHistoryView3 = fragmentRecommendNovelBinding4.f11526) != null) {
                guideBookHistoryView3.setBookPhoto(getLastReadResp.getPhoto());
            }
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding5 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding5 != null && (guideBookHistoryView2 = fragmentRecommendNovelBinding5.f11526) != null) {
                guideBookHistoryView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.I丨Ii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommendFragment.observe$lambda$55$lambda$50$lambda$46(this.f8586ill, getLastReadResp, view);
                    }
                });
            }
            countDownCoroutines$default(recommendFragment, 15, new Function1() { // from class: com.novelah.page.bookCity.recommend.LI丨丨l丨l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecommendFragment.observe$lambda$55$lambda$50$lambda$47(((Integer) obj).intValue());
                }
            }, new Function0() { // from class: com.novelah.page.bookCity.recommend.ILil
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RecommendFragment.observe$lambda$55$lambda$50$lambda$48(this.f8585ill);
                }
            }, null, 8, null);
            FragmentRecommendNovelBinding fragmentRecommendNovelBinding6 = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
            if (fragmentRecommendNovelBinding6 != null && (guideBookHistoryView = fragmentRecommendNovelBinding6.f11526) != null) {
                guideBookHistoryView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.I1I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommendFragment.observe$lambda$55$lambda$50$lambda$49(this.f8584ill, view);
                    }
                });
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(recommendFragment), null, null, new RecommendFragment$observe$1$5$5(recommendFragment, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$55$lambda$50$lambda$47(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$55$lambda$54(RecommendFragment recommendFragment, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        if (getNovelDetailInfoResp != null && recommendFragment.tempNovelChapterId.length() > 0 && recommendFragment.tempNovelChapterNo.length() > 0) {
            List<ChapterBean> chapterList = getNovelDetailInfoResp.getChapterList();
            if (chapterList != null) {
                chapterList.isEmpty();
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(recommendFragment), null, null, new RecommendFragment$observe$1$6$1$2$1(recommendFragment, getNovelDetailInfoResp, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public final List<BookRecommend> getBookRecommendList() {
        return this.bookRecommendList;
    }

    public final String getCurrentBannerUrl() {
        Object next;
        Iterator<T> it = this.bookRecommendList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((BookRecommend) next).getType() == BookRecommend.INSTANCE.getBANANER()) {
                break;
            }
        }
        BookRecommend bookRecommend = (BookRecommend) next;
        List<Banner> bannerList = bookRecommend != null ? bookRecommend.getBannerList() : null;
        List<Banner> list = bannerList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return bannerList.get(0).getImageUrl();
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<RecommendVM> getViewModelClass() {
        return RecommendVM.class;
    }

    public final boolean hasBannerData() {
        List<BookRecommend> list = this.bookRecommendList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((BookRecommend) it.next()).getType() == BookRecommend.INSTANCE.getBANANER()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        this.bookRecommendList.add(this.mTaskBookRecommend);
        ((RecommendVM) getMViewModel()).initData();
        ((RecommendVM) getMViewModel()).getHomePageTaskList();
        ((RecommendVM) getMViewModel()).getLastRead();
    }

    public final void setBookRecommendList(List<BookRecommend> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bookRecommendList = list;
    }

    public final void setOnBannerChangeListener(OnBannerChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onBannerChangeListener = listener;
    }

    public final void setOnScrollListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onScrollListener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentRecommendNovelBinding access$getBinding(RecommendFragment recommendFragment) {
        return (FragmentRecommendNovelBinding) recommendFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ RecommendVM access$getMViewModel(RecommendFragment recommendFragment) {
        return (RecommendVM) recommendFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$28$lambda$27$lambda$22(RecommendFragment recommendFragment, View view) {
        ((RecommendVM) recommendFragment.getMViewModel()).reloadGoodList();
        App.INSTANCE.getFireBaseInstance().IL1Iii("Home_editorcho_click", new Bundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$28$lambda$27$lambda$23(Ref.ObjectRef objectRef, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<NovelBean> it = ((BookRecommend) objectRef.element).getNovelBeanList().iterator();
        while (it.hasNext()) {
            long j = it.next().novelId;
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            arrayList.add(sb.toString());
        }
        BookTypeActivity.INSTANCE.open(bindingViewHolder.getContext(), "recentlyList", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$28$lambda$27$lambda$24(Ref.ObjectRef objectRef, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<NovelBean> it = ((BookRecommend) objectRef.element).getNovelBeanList().iterator();
        while (it.hasNext()) {
            long j = it.next().novelId;
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            arrayList.add(sb.toString());
        }
        BookTypeActivity.INSTANCE.open(bindingViewHolder.getContext(), "correctionList", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$28$lambda$27$lambda$25(Ref.ObjectRef objectRef, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<NovelBean> it = ((BookRecommend) objectRef.element).getNovelBeanList().iterator();
        while (it.hasNext()) {
            long j = it.next().novelId;
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            arrayList.add(sb.toString());
        }
        BookTypeActivity.INSTANCE.open(bindingViewHolder.getContext(), "limitFreeList", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$55$lambda$50$lambda$46(RecommendFragment recommendFragment, GetLastReadResp getLastReadResp, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        ((RecommendVM) recommendFragment.getMViewModel()).doContinueReading(String.valueOf(getLastReadResp.getNovelId()));
        recommendFragment.tempNovelChapterId = String.valueOf(getLastReadResp.getNovelChapterId());
        recommendFragment.tempNovelChapterNo = String.valueOf(getLastReadResp.getChapterNo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$50$lambda$48(RecommendFragment recommendFragment) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
        if (fragmentRecommendNovelBinding != null && (guideBookHistoryView = fragmentRecommendNovelBinding.f11526) != null) {
            guideBookHistoryView.setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$55$lambda$50$lambda$49(RecommendFragment recommendFragment, View view) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) recommendFragment.getBinding();
        if (fragmentRecommendNovelBinding != null && (guideBookHistoryView = fragmentRecommendNovelBinding.f11526) != null) {
            guideBookHistoryView.setVisibility(4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding != null) {
            return fragmentRecommendNovelBinding.f11521IIiI;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public RecyclerView getRecycleView() {
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding != null) {
            return fragmentRecommendNovelBinding.f11525lliiI1;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        RecyclerView recyclerView3;
        PageRefreshLayout pageRefreshLayout3;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding != null && (pageRefreshLayout5 = fragmentRecommendNovelBinding.f11521IIiI) != null) {
            pageRefreshLayout5.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding2 = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding2 != null && (pageRefreshLayout4 = fragmentRecommendNovelBinding2.f11521IIiI) != null) {
            pageRefreshLayout4.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding3 = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding3 != null && (pageRefreshLayout3 = fragmentRecommendNovelBinding3.f11521IIiI) != null) {
            pageRefreshLayout3.setErrorLayout(R$layout.error_view_night);
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding4 = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding4 != null && (recyclerView3 = fragmentRecommendNovelBinding4.f11525lliiI1) != null) {
            recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment.initView.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView4, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                    super.onScrolled(recyclerView4, dx, dy);
                    RecommendFragment.this.accumulatedScrollY += dy;
                    if (RecommendFragment.this.accumulatedScrollY > 0) {
                        Function1 function1 = RecommendFragment.this.onScrollListener;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(RecommendFragment.this.accumulatedScrollY));
                            return;
                        }
                        return;
                    }
                    Function1 function12 = RecommendFragment.this.onScrollListener;
                    if (function12 != null) {
                        function12.invoke(0);
                    }
                }
            });
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding5 = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding5 != null && (pageRefreshLayout2 = fragmentRecommendNovelBinding5.f11521IIiI) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.bookCity.recommend.丨丨
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecommendFragment.initView$lambda$2(this.f8608ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding6 = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding6 != null && (pageRefreshLayout = fragmentRecommendNovelBinding6.f11521IIiI) != null) {
            pageRefreshLayout.onLoadMore(new Function1() { // from class: com.novelah.page.bookCity.recommend.llI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecommendFragment.initView$lambda$3(this.f8605ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding7 = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding7 != null && (recyclerView2 = fragmentRecommendNovelBinding7.f11525lliiI1) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.bookCity.recommend.l1IIi1丨
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendFragment.initView$lambda$28(this.f8602ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBinding8 = (FragmentRecommendNovelBinding) getBinding();
        if (fragmentRecommendNovelBinding8 != null && (recyclerView = fragmentRecommendNovelBinding8.f11525lliiI1) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        RecommendVM recommendVM = (RecommendVM) getMViewModel();
        recommendVM.getVmRecommendPageResp().observe(getViewLifecycleOwner(), new RecommendFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.recommend.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.observe$lambda$55$lambda$36(this.f8588ill, (RecommendPageResp) obj);
            }
        }));
        recommendVM.getVmGoodList().observe(getViewLifecycleOwner(), new RecommendFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.recommend.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.observe$lambda$55$lambda$39(this.f8606ill, (List) obj);
            }
        }));
        recommendVM.getVmGuessLikeResp().observe(getViewLifecycleOwner(), new RecommendFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.recommend.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.observe$lambda$55$lambda$43(this.f8599ill, (List) obj);
            }
        }));
        recommendVM.getVmGetHomePageTaskListResp().observe(getViewLifecycleOwner(), new RecommendFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.recommend.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.observe$lambda$55$lambda$45(this.f8589ill, (GetHomePageTaskListResp) obj);
            }
        }));
        recommendVM.getVmLastReadResp().observe(getViewLifecycleOwner(), new RecommendFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.recommend.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.observe$lambda$55$lambda$50(this.f8597ill, (GetLastReadResp) obj);
            }
        }));
        recommendVM.getVmNovelDetailInfoResp().observe(getViewLifecycleOwner(), new RecommendFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.recommend.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFragment.observe$lambda$55$lambda$54(this.f8607ill, (GetNovelDetailInfoResp) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Recommend_Tag_Click, Integer.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).intValue();
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.bookCity.recommend.RecommendFragment$observe$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                RecommendFragment.access$getMViewModel(this.this$0).getHomePageTaskList();
            }
        });
    }
}
