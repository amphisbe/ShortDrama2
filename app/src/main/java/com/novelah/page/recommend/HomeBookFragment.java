package com.novelah.page.recommend;

import LlIILI.IL1Iii;
import android.content.Context;
import android.graphics.Color;
import android.os.Vibrator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.lzx.starrysky.StarrySky;
import com.novelah.key.BusKeyKt;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetHomePageFloatInfoResp;
import com.novelah.net.response.GetLastReadResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.TaskInfo;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.read.EmptyView;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.novelah.page.recommend.HomeBookFragment;
import com.novelah.page.recommend.adapter.HomeBookVideoAdapter;
import com.novelah.page.recommend.widget.GuideRelativeLayout;
import com.novelah.page.video.PreloadManager;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.FragmentHomeBookBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.IiL;
import com.novelah.util.LoginUtil;
import com.novelah.util.llL1ii;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;
import com.novelah.widget.dialog.TaskInfoListDialog;
import com.novelah.widget.floatVideoAward.FloatVideoAwardViewManager;
import com.novelah.widget.videodragview.DragControlView;
import com.ruite.ad.utils.SPUtils;
import com.smartdigimkt.q0.b;
import iLl.IL;
import java.util.ArrayList;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p248il1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0016\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u0019H\u0014J\b\u0010 \u001a\u00020\u0019H\u0016J<\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00172\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190'2\b\b\u0002\u0010(\u001a\u00020)H\u0002J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020+H\u0014J\b\u0010,\u001a\u00020\u0019H\u0016J\b\u0010-\u001a\u00020\u0019H\u0016J\b\u0010.\u001a\u00020\u0019H\u0016J\b\u0010/\u001a\u00020\u0019H\u0002J\u0010\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\bH\u0002J\b\u00102\u001a\u00020\u0019H\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u00064"}, d2 = {"Lcom/novelah/page/recommend/HomeBookFragment;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "Lcom/novelah/page/recommend/HomeBookVm;", "Lcom/novelah/storyon/databinding/FragmentHomeBookBinding;", "<init>", "()V", "list", "", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "adapter", "Lcom/novelah/page/recommend/adapter/HomeBookVideoAdapter;", "emptyView", "Lcom/novelah/page/read/EmptyView;", "tempNovelChapterId", "", "getTempNovelChapterId", "()Ljava/lang/String;", "setTempNovelChapterId", "(Ljava/lang/String;)V", "tempNovelChapterNo", "getTempNovelChapterNo", "setTempNovelChapterNo", "getLayoutRes", "", "initView", "", "setSupportsChangeAnimations", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "enable", "", "lazyInitData", "observe", "countDownCoroutines", "Lkotlinx/coroutines/Job;", "total", "onTick", "Lkotlin/Function1;", "onFinish", "Lkotlin/Function0;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getViewModelClass", "Ljava/lang/Class;", "onPause", "onResume", "onDestroy", "rePlayMusic", "startDownload", "playletInfo", "stopDownload", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeBookFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeBookFragment.kt\ncom/novelah/page/recommend/HomeBookFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,758:1\n1#2:759\n19#3,4:760\n19#3,4:764\n19#3,4:768\n19#3,4:772\n19#3,4:776\n19#3,4:780\n19#3,4:784\n19#3,4:788\n19#3,4:792\n19#3,4:796\n19#3,4:800\n19#3,4:804\n19#3,4:808\n19#3,4:812\n19#3,4:816\n19#3,4:820\n19#3,4:824\n19#3,4:828\n10#3,2:832\n10#3,2:834\n10#3,2:846\n10#3,2:848\n10#3,2:850\n10#3,2:852\n10#3,2:854\n774#4:836\n865#4,2:837\n1872#4,3:843\n257#5,2:839\n257#5,2:841\n257#5,2:856\n257#5,2:858\n257#5,2:860\n*S KotlinDebug\n*F\n+ 1 HomeBookFragment.kt\ncom/novelah/page/recommend/HomeBookFragment\n*L\n275#1:760,4\n278#1:764,4\n288#1:768,4\n298#1:772,4\n307#1:776,4\n316#1:780,4\n319#1:784,4\n522#1:788,4\n531#1:792,4\n538#1:796,4\n542#1:800,4\n556#1:804,4\n559#1:808,4\n563#1:812,4\n574#1:816,4\n586#1:820,4\n597#1:824,4\n612#1:828,4\n648#1:832,2\n657#1:834,2\n401#1:846,2\n412#1:848,2\n418#1:850,2\n437#1:852,2\n434#1:854,2\n689#1:836\n689#1:837,2\n395#1:843,3\n366#1:839,2\n353#1:841,2\n504#1:856,2\n507#1:858,2\n491#1:860,2\n*E\n"})
public final class HomeBookFragment extends BaseViewModelFragment<HomeBookVm, FragmentHomeBookBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static boolean flag;
    private static int selectPos;

    @Nullable
    private HomeBookVideoAdapter adapter;

    @Nullable
    private EmptyView emptyView;

    @NotNull
    private List<GuessLikeNovelsResp> list = new ArrayList();

    @NotNull
    private String tempNovelChapterId = "";

    @NotNull
    private String tempNovelChapterNo = "";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/novelah/page/recommend/HomeBookFragment$Companion;", "", "<init>", "()V", "flag", "", "getFlag", "()Z", "setFlag", "(Z)V", "selectPos", "", "getSelectPos", "()I", "setSelectPos", "(I)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getFlag() {
            return HomeBookFragment.flag;
        }

        public final int getSelectPos() {
            return HomeBookFragment.selectPos;
        }

        public final void setFlag(boolean z) {
            HomeBookFragment.flag = z;
        }

        public final void setSelectPos(int i) {
            HomeBookFragment.selectPos = i;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookFragment$countDownCoroutines$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookFragment$countDownCoroutines$1", f = "HomeBookFragment.kt", i = {0, 0, 1, 1}, l = {623, 624}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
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
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookFragment$countDownCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookFragment$countDownCoroutines$2", f = "HomeBookFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookFragment$countDownCoroutines$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookFragment$countDownCoroutines$3", f = "HomeBookFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookFragment$initView$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/novelah/page/recommend/HomeBookFragment$initView$2", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", b.b0, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHomeBookFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeBookFragment.kt\ncom/novelah/page/recommend/HomeBookFragment$initView$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,758:1\n10#2,2:759\n10#2,2:761\n10#2,2:763\n*S KotlinDebug\n*F\n+ 1 HomeBookFragment.kt\ncom/novelah/page/recommend/HomeBookFragment$initView$2\n*L\n139#1:759,2\n182#1:761,2\n155#1:763,2\n*E\n"})
    public static final class C29712 extends ViewPager2.OnPageChangeCallback {
        final /* synthetic */ Ref.LongRef $enter;

        public C29712(Ref.LongRef longRef) {
            this.$enter = longRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onPageSelected$lambda$1(HomeBookFragment homeBookFragment, int i) {
            Integer numValueOf;
            List<GuessLikeNovelsResp> list;
            HomeBookVideoAdapter homeBookVideoAdapter = homeBookFragment.adapter;
            if (homeBookVideoAdapter != null && (list = homeBookVideoAdapter.getList()) != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > i) {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(String.valueOf(((GuessLikeNovelsResp) homeBookFragment.list.get(i)).getNovelId()));
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(final int position) {
            FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding;
            GuideRelativeLayout guideRelativeLayout;
            FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding2;
            GuideRelativeLayout guideRelativeLayout2;
            GuideRelativeLayout guideRelativeLayout3;
            ViewPager2 viewPager2;
            Integer numValueOf;
            HomeBookVideoAdapter homeBookVideoAdapter;
            List<GuessLikeNovelsResp> list;
            GuessLikeNovelsResp guessLikeNovelsResp;
            String musicSrc;
            List<GuessLikeNovelsResp> list2;
            GuessLikeNovelsResp guessLikeNovelsResp2;
            List<GuessLikeNovelsResp> list3;
            super.onPageSelected(position);
            if (position + 1 >= HomeBookFragment.this.list.size()) {
                HomeBookFragment.access$getMViewModel(HomeBookFragment.this).getHomeBookList(true);
            }
            HomeBookVideoAdapter homeBookVideoAdapter2 = HomeBookFragment.this.adapter;
            Intrinsics.checkNotNull(homeBookVideoAdapter2);
            if (homeBookVideoAdapter2.getList().size() > position) {
                Companion companion = HomeBookFragment.INSTANCE;
                if (companion.getSelectPos() != position && position >= 0) {
                    companion.setSelectPos(position);
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.BOOK_ITEM_NOTIFY, Integer.class).I1I(Integer.valueOf(position));
                    StarrySky.with().stopMusic();
                    if (HomeBookFragment.this.adapter != null) {
                        HomeBookFragment homeBookFragment = HomeBookFragment.this;
                        HomeBookVideoAdapter homeBookVideoAdapter3 = homeBookFragment.adapter;
                        String musicSrc2 = null;
                        if (homeBookVideoAdapter3 != null && (list3 = homeBookVideoAdapter3.getList()) != null) {
                            numValueOf = Integer.valueOf(list3.size());
                        } else {
                            numValueOf = null;
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        if (numValueOf.intValue() > position && HomeActivity.INSTANCE.isHomeTab() && com.novelah.util.IL1Iii.f13082il) {
                            HomeBookVideoAdapter homeBookVideoAdapter4 = homeBookFragment.adapter;
                            if (homeBookVideoAdapter4 != null && (list2 = homeBookVideoAdapter4.getList()) != null && (guessLikeNovelsResp2 = list2.get(position)) != null) {
                                musicSrc2 = guessLikeNovelsResp2.getMusicSrc();
                            }
                            if (musicSrc2 != null && (homeBookVideoAdapter = homeBookFragment.adapter) != null && (list = homeBookVideoAdapter.getList()) != null && (guessLikeNovelsResp = list.get(position)) != null && (musicSrc = guessLikeNovelsResp.getMusicSrc()) != null && musicSrc.length() > 0) {
                                HomeBookVideoAdapter homeBookVideoAdapter5 = homeBookFragment.adapter;
                                Intrinsics.checkNotNull(homeBookVideoAdapter5);
                                StarrySky.with().playMusicByUrl(homeBookVideoAdapter5.getList().get(position).getMusicSrc());
                            }
                        }
                    }
                    FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding3 = HomeBookFragment.access$getBinding(HomeBookFragment.this);
                    if (fragmentHomeBookBindingAccess$getBinding3 != null && (viewPager2 = fragmentHomeBookBindingAccess$getBinding3.f11451iI1iI) != null) {
                        final HomeBookFragment homeBookFragment2 = HomeBookFragment.this;
                        viewPager2.postDelayed(new Runnable() { // from class: com.novelah.page.recommend.iIi1
                            @Override // java.lang.Runnable
                            public final void run() {
                                HomeBookFragment.C29712.onPageSelected$lambda$1(homeBookFragment2, position);
                            }
                        }, 300L);
                    }
                    try {
                        EventUtils eventUtils = EventUtils.INSTANCE;
                        String str = "Home_book_read_show_" + ((GuessLikeNovelsResp) HomeBookFragment.this.list.get(companion.getSelectPos() - 1)).getNovelId();
                        long novelId = ((GuessLikeNovelsResp) HomeBookFragment.this.list.get(companion.getSelectPos() - 1)).getNovelId();
                        StringBuilder sb = new StringBuilder();
                        sb.append(novelId);
                        eventUtils.sendEvent("show", str, sb.toString(), ((GuessLikeNovelsResp) HomeBookFragment.this.list.get(companion.getSelectPos() - 1)).getRecommend(), System.currentTimeMillis() - this.$enter.element);
                    } catch (Exception unused) {
                    }
                    this.$enter.element = System.currentTimeMillis();
                }
            }
            if (!SPUtils.getBoolean(BusKeyKt.SHOW_SCROLL_TOP_GUIDE, true) && SPUtils.getBoolean(BusKeyKt.SHOW_SCROLL_LEFT_GUIDE, true) && HomeBookFragment.this.list.size() > position && position >= 0 && Intrinsics.areEqual(EventUtils.NOVEL, ((GuessLikeNovelsResp) HomeBookFragment.this.list.get(position)).getType()) && (fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(HomeBookFragment.this)) != null && (guideRelativeLayout = fragmentHomeBookBindingAccess$getBinding.f11450LlIl) != null && guideRelativeLayout.getVisibility() == 8 && (fragmentHomeBookBindingAccess$getBinding2 = HomeBookFragment.access$getBinding(HomeBookFragment.this)) != null && (guideRelativeLayout2 = fragmentHomeBookBindingAccess$getBinding2.f11453lliiI1) != null && guideRelativeLayout2.getVisibility() == 8) {
                Bus bus2 = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.GuideState, Boolean.class).I1I(Boolean.TRUE);
                FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding4 = HomeBookFragment.access$getBinding(HomeBookFragment.this);
                if (fragmentHomeBookBindingAccess$getBinding4 != null && (guideRelativeLayout3 = fragmentHomeBookBindingAccess$getBinding4.f11448IIiI) != null) {
                    guideRelativeLayout3.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit observe$lambda$27(com.novelah.page.recommend.HomeBookFragment r5, java.util.List r6) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookFragment.observe$lambda$27(com.novelah.page.recommend.HomeBookFragment, java.util.List):kotlin.Unit");
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_home_book;
    }

    private final Job countDownCoroutines(int total, Function1<? super Integer, Unit> onTick, Function0<Unit> onFinish, CoroutineScope scope) {
        return FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(total, null)), Dispatchers.getDefault()), new AnonymousClass2(onFinish, null)), new AnonymousClass3(onTick, null)), Dispatchers.getMain()), scope);
    }

    public static /* synthetic */ Job countDownCoroutines$default(HomeBookFragment homeBookFragment, int i, Function1 function1, Function0 function0, CoroutineScope coroutineScope, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            coroutineScope = GlobalScope.INSTANCE;
        }
        return homeBookFragment.countDownCoroutines(i, function1, function0, coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(HomeBookFragment homeBookFragment, View view) {
        EmptyView emptyView = homeBookFragment.emptyView;
        if (emptyView != null) {
            emptyView.m7890IL();
        }
        homeBookFragment.getMViewModel().getHomeBookList(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$13(QueryReadRewardResp queryReadRewardResp) {
        DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
        if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
            dragVideoControlView$app_StoryMorphOnlineRelease.setQueryReadRewardResp(queryReadRewardResp, EarnPointTaskPosition.VIDEO_PAGE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18(final HomeBookFragment homeBookFragment, GetHomePageFloatInfoResp getHomePageFloatInfoResp) {
        GuideTaskView guideTaskView;
        GuideTaskView guideTaskView2;
        GuideTaskView guideTaskView3;
        GuideTaskView guideTaskView4;
        GuideTaskView guideTaskView5;
        if (getHomePageFloatInfoResp == null) {
            return Unit.INSTANCE;
        }
        FragmentHomeBookBinding fragmentHomeBookBinding = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding != null && (guideTaskView5 = fragmentHomeBookBinding.f11449L11) != null) {
            guideTaskView5.setVisibility(0);
        }
        FragmentHomeBookBinding fragmentHomeBookBinding2 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding2 != null && (guideTaskView4 = fragmentHomeBookBinding2.f11449L11) != null) {
            guideTaskView4.setTitle(getHomePageFloatInfoResp.getTaskTitle());
        }
        FragmentHomeBookBinding fragmentHomeBookBinding3 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding3 != null && (guideTaskView3 = fragmentHomeBookBinding3.f11449L11) != null) {
            guideTaskView3.setGold("+" + getHomePageFloatInfoResp.getRewardGold());
        }
        FragmentHomeBookBinding fragmentHomeBookBinding4 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding4 != null && (guideTaskView2 = fragmentHomeBookBinding4.f11449L11) != null) {
            guideTaskView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookFragment.observe$lambda$18$lambda$16(this.f9668ill, view);
                }
            });
        }
        FragmentHomeBookBinding fragmentHomeBookBinding5 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding5 != null && (guideTaskView = fragmentHomeBookBinding5.f11449L11) != null) {
            guideTaskView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookFragment.observe$lambda$18$lambda$17(this.f9729ill, view);
                }
            });
        }
        if (!llL1ii.ILil().equals(MMKVUtils.INSTANCE.getString(MainConstant.APP_TASK_DIALOG_SHOW_DATA, ""))) {
            homeBookFragment.getMViewModel().getUserFirstInfo();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$22(HomeBookFragment homeBookFragment, GetUserFirstTaskInfoResp getUserFirstTaskInfoResp) {
        List<TaskInfo> taskInfo;
        if (getUserFirstTaskInfoResp != null && (taskInfo = getUserFirstTaskInfoResp.getTaskInfo()) != null) {
            if (taskInfo.isEmpty()) {
                taskInfo = null;
            }
            if (taskInfo != null) {
                MMKVUtils.INSTANCE.putString(MainConstant.APP_TASK_DIALOG_SHOW_DATA, llL1ii.ILil());
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(homeBookFragment.getActivity());
                FragmentActivity activity = homeBookFragment.getActivity();
                c0067IL1Iii.ILil(activity != null ? new TaskInfoListDialog(activity, getUserFirstTaskInfoResp) : null).show();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit observe$lambda$32(final com.novelah.page.recommend.HomeBookFragment r5, java.util.List r6) {
        /*
            if (r6 == 0) goto Lb1
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            r6 = r1
        Le:
            if (r6 == 0) goto Lb1
            com.novelah.page.read.EmptyView r0 = r5.emptyView
            if (r0 == 0) goto L17
            r0.ILil()
        L17:
            java.util.List<com.novelah.net.response.GuessLikeNovelsResp> r0 = r5.list
            int r0 = r0.size()
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L23
            r0 = r2
            goto L24
        L23:
            r0 = r3
        L24:
            java.util.List<com.novelah.net.response.GuessLikeNovelsResp> r4 = r5.list
            java.util.Collection r6 = (java.util.Collection) r6
            r4.addAll(r6)
            java.util.List<com.novelah.net.response.GuessLikeNovelsResp> r6 = r5.list
            java.lang.Object r6 = kotlin.collections.CollectionsKt.first(r6)
            com.novelah.net.response.GuessLikeNovelsResp r6 = (com.novelah.net.response.GuessLikeNovelsResp) r6
            r6.setShowing(r2)
            if (r0 == 0) goto La6
            java.util.List<com.novelah.net.response.GuessLikeNovelsResp> r6 = r5.list
            int r6 = r6.size()
            if (r6 <= 0) goto La6
            java.util.List<com.novelah.net.response.GuessLikeNovelsResp> r6 = r5.list
            java.lang.Object r6 = r6.get(r3)
            com.novelah.net.response.GuessLikeNovelsResp r6 = (com.novelah.net.response.GuessLikeNovelsResp) r6
            java.lang.String r6 = r6.getMusicSrc()
            if (r6 == 0) goto L7f
            java.util.List<com.novelah.net.response.GuessLikeNovelsResp> r6 = r5.list
            java.lang.Object r6 = r6.get(r3)
            com.novelah.net.response.GuessLikeNovelsResp r6 = (com.novelah.net.response.GuessLikeNovelsResp) r6
            java.lang.String r6 = r6.getMusicSrc()
            int r6 = r6.length()
            if (r6 <= 0) goto L7f
            com.novelah.page.home.HomeActivity$Companion r6 = com.novelah.page.home.HomeActivity.INSTANCE
            boolean r6 = r6.isHomeTab()
            if (r6 == 0) goto L7f
            boolean r6 = com.novelah.util.IL1Iii.f13082il
            if (r6 == 0) goto L7f
            com.lzx.starrysky.control.PlayerControl r6 = com.lzx.starrysky.StarrySky.with()
            java.util.List<com.novelah.net.response.GuessLikeNovelsResp> r0 = r5.list
            java.lang.Object r0 = r0.get(r3)
            com.novelah.net.response.GuessLikeNovelsResp r0 = (com.novelah.net.response.GuessLikeNovelsResp) r0
            java.lang.String r0 = r0.getMusicSrc()
            r6.playMusicByUrl(r0)
        L7f:
            com.example.mvvm.bus.Bus r6 = com.example.mvvm.bus.Bus.INSTANCE
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            java.lang.String r2 = "book_item_notify"
            丨L1I1Ll.I1I r0 = p2691lIii.IL1Iii.ILil(r2, r0)
            r0.I1I(r6)
            androidx.databinding.ViewDataBinding r6 = r5.getBinding()
            com.novelah.storyon.databinding.FragmentHomeBookBinding r6 = (com.novelah.storyon.databinding.FragmentHomeBookBinding) r6
            if (r6 == 0) goto La6
            androidx.viewpager2.widget.ViewPager2 r6 = r6.f11451iI1iI
            if (r6 == 0) goto La6
            com.novelah.page.recommend.Lil r0 = new com.novelah.page.recommend.Lil
            r0.<init>()
            r2 = 300(0x12c, double:1.48E-321)
            r6.postDelayed(r0, r2)
        La6:
            com.novelah.page.recommend.adapter.HomeBookVideoAdapter r6 = r5.adapter
            if (r6 == 0) goto Laf
            r6.notifyDataSetChanged()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        Laf:
            if (r1 != 0) goto Lb8
        Lb1:
            com.novelah.page.read.EmptyView r5 = r5.emptyView
            if (r5 == 0) goto Lb8
            r5.I1I()
        Lb8:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookFragment.observe$lambda$32(com.novelah.page.recommend.HomeBookFragment, java.util.List):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$32$lambda$30$lambda$29(HomeBookFragment homeBookFragment) {
        if (homeBookFragment.list.size() > 0) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(String.valueOf(homeBookFragment.list.get(0).getNovelId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$41$lambda$38(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rePlayMusic() {
        if (this.adapter == null || this.list.size() <= selectPos || !com.novelah.util.IL1Iii.f13082il || this.list.get(selectPos).getMusicSrc() == null || this.list.get(selectPos).getMusicSrc().length() <= 0 || !this.list.get(selectPos).getPlaying()) {
            return;
        }
        StarrySky.with().restoreMusic();
    }

    private final void stopDownload() {
        PreloadManager.INSTANCE.stopAll();
    }

    @NotNull
    public final String getTempNovelChapterId() {
        return this.tempNovelChapterId;
    }

    @NotNull
    public final String getTempNovelChapterNo() {
        return this.tempNovelChapterNo;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<HomeBookVm> getViewModelClass() {
        return HomeBookVm.class;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GET_BOX_REFRESH_POINT, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                HomeBookFragment.access$getMViewModel(this.this$0).queryReadReward();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                long jLongValue = ((Number) t).longValue();
                if (this.this$0.list.size() > 0) {
                    int i = 0;
                    for (T t2 : this.this$0.list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        GuessLikeNovelsResp guessLikeNovelsResp = (GuessLikeNovelsResp) t2;
                        if (Intrinsics.areEqual(guessLikeNovelsResp.getType(), "playlet") && guessLikeNovelsResp.getPlayletId() == jLongValue) {
                            ((GuessLikeNovelsResp) this.this$0.list.get(i)).setPlayletCollect(1);
                            HomeBookVideoAdapter homeBookVideoAdapter = this.this$0.adapter;
                            if (homeBookVideoAdapter != null) {
                                homeBookVideoAdapter.notifyItemChanged(i);
                            }
                        }
                        i = i2;
                    }
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                long jLongValue = ((Number) t).longValue();
                if (this.this$0.list.size() > 0) {
                    int i = 0;
                    for (T t2 : this.this$0.list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        GuessLikeNovelsResp guessLikeNovelsResp = (GuessLikeNovelsResp) t2;
                        if (Intrinsics.areEqual(guessLikeNovelsResp.getType(), "playlet") && guessLikeNovelsResp.getPlayletId() == jLongValue) {
                            ((GuessLikeNovelsResp) this.this$0.list.get(i)).setPlayletCollect(0);
                            HomeBookVideoAdapter homeBookVideoAdapter = this.this$0.adapter;
                            if (homeBookVideoAdapter != null) {
                                homeBookVideoAdapter.notifyItemChanged(i);
                            }
                        }
                        i = i2;
                    }
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_LIKE_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                long jLongValue = ((Number) t).longValue();
                if (this.this$0.list.size() > 0) {
                    for (GuessLikeNovelsResp guessLikeNovelsResp : this.this$0.list) {
                        if (Intrinsics.areEqual(guessLikeNovelsResp.getType(), "playlet") && guessLikeNovelsResp.getPlayletId() == jLongValue) {
                            guessLikeNovelsResp.setPlayletZan(1);
                        }
                    }
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_DISLIKE_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                long jLongValue = ((Number) t).longValue();
                if (this.this$0.list.size() > 0) {
                    for (GuessLikeNovelsResp guessLikeNovelsResp : this.this$0.list) {
                        if (Intrinsics.areEqual(guessLikeNovelsResp.getType(), "playlet") && guessLikeNovelsResp.getPlayletId() == jLongValue) {
                            guessLikeNovelsResp.setPlayletZan(0);
                        }
                    }
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int iIntValue = ((Number) t).intValue();
                DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
                if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
                    dragVideoControlView$app_StoryMorphOnlineRelease.setState(iIntValue);
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.BOOK_ITEM_NOTIFY, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int iIntValue = ((Number) t).intValue();
                if (this.this$0.list.size() <= iIntValue) {
                    Bus bus2 = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.HOME_DRAGCONTROLVIEW_SHOWSTATE, Integer.class).I1I(8);
                    return;
                }
                Bus bus3 = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE, Integer.class).I1I(2);
                if (Intrinsics.areEqual("playlet", ((GuessLikeNovelsResp) this.this$0.list.get(iIntValue)).getType())) {
                    DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
                    if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
                        dragVideoControlView$app_StoryMorphOnlineRelease.setNowPlayItemByHome((GuessLikeNovelsResp) this.this$0.list.get(iIntValue));
                    }
                    p2691lIii.IL1Iii.ILil(BusKeyKt.HOME_DRAGCONTROLVIEW_SHOWSTATE, Integer.class).I1I(0);
                } else {
                    p2691lIii.IL1Iii.ILil(BusKeyKt.HOME_DRAGCONTROLVIEW_SHOWSTATE, Integer.class).I1I(8);
                }
                int i = iIntValue + 1;
                if (this.this$0.list.size() > i) {
                    GuessLikeNovelsResp guessLikeNovelsResp = (GuessLikeNovelsResp) this.this$0.list.get(i);
                    if (Intrinsics.areEqual(guessLikeNovelsResp.getType(), "playlet") && Intrinsics.areEqual(guessLikeNovelsResp.getFromChannel(), "fameink")) {
                        this.this$0.startDownload(guessLikeNovelsResp);
                    }
                }
            }
        });
        getMViewModel().getVmQueryReadRewardResp().observe(this, new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.ll丨L1ii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$13((QueryReadRewardResp) obj);
            }
        }));
        getMViewModel().getVmLoadMore().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.lI丨lii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$14((Boolean) obj);
            }
        }));
        getMViewModel().getVmHomePageFloatInfoResp().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$18(this.f9672ill, (GetHomePageFloatInfoResp) obj);
            }
        }));
        getMViewModel().getVmUserFirstTaskInfoResp().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$22(this.f9664ill, (GetUserFirstTaskInfoResp) obj);
            }
        }));
        getMViewModel().getVmHomeBookListRespRefresh().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$27(this.f9675ill, (List) obj);
            }
        }));
        getMViewModel().getVmHomeBookListResp().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$32(this.f9705ill, (List) obj);
            }
        }));
        getMViewModel().getVmNovelDetailInfoResp().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$33(this.f9692ill, (GetNovelDetailInfoResp) obj);
            }
        }));
        getMViewModel().getVmReadingChapterBean().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$36(this.f9676ill, (ChapterBean) obj);
            }
        }));
        getMViewModel().getVmLastReadResp().observe(getViewLifecycleOwner(), new HomeBookFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$41(this.f9687ill, (GetLastReadResp) obj);
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Dislike_Novel, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                T next;
                int iIndexOf;
                String str = (String) t;
                Iterator<T> it = this.this$0.list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = (T) null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.areEqual(String.valueOf(((GuessLikeNovelsResp) next).getNovelId()), str)) {
                            break;
                        }
                    }
                }
                GuessLikeNovelsResp guessLikeNovelsResp = next;
                if (guessLikeNovelsResp == null || (iIndexOf = this.this$0.list.indexOf(guessLikeNovelsResp)) == -1) {
                    return;
                }
                this.this$0.list.remove(guessLikeNovelsResp);
                HomeBookVideoAdapter homeBookVideoAdapter = this.this$0.adapter;
                if (homeBookVideoAdapter != null) {
                    homeBookVideoAdapter.notifyItemRemoved(iIndexOf);
                }
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_City_Tab, String.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.list.clear();
                HomeBookVideoAdapter homeBookVideoAdapter = this.this$0.adapter;
                if (homeBookVideoAdapter != null) {
                    homeBookVideoAdapter.notifyDataSetChanged();
                }
                EmptyView emptyView = this.this$0.emptyView;
                if (emptyView != null) {
                    emptyView.m7890IL();
                }
                HomeBookFragment.access$getMViewModel(this.this$0).getHomeBookListRefresh();
            }
        });
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.START_READING, GuessLikeNovelsResp.class).mo15763IL(viewLifecycleOwner3, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$10
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                HomeBookFragment.access$getMViewModel(this.this$0).doContinueReading(String.valueOf(((GuessLikeNovelsResp) t).getNovelId()));
            }
        });
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Font_Size, String.class).mo15763IL(viewLifecycleOwner4, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$11
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                HomeBookVideoAdapter homeBookVideoAdapter = this.this$0.adapter;
                if (homeBookVideoAdapter != null) {
                    homeBookVideoAdapter.notifyDataSetChanged();
                }
                FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(this.this$0);
                if (fragmentHomeBookBindingAccess$getBinding == null || (viewPager2 = fragmentHomeBookBindingAccess$getBinding.f11451iI1iI) == null) {
                    return;
                }
                final HomeBookFragment homeBookFragment = this.this$0;
                viewPager2.postDelayed(new Runnable() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$20$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            Bus bus2 = Bus.INSTANCE;
                            p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(String.valueOf(((GuessLikeNovelsResp) homeBookFragment.list.get(HomeBookFragment.INSTANCE.getSelectPos())).getNovelId()));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }, 300L);
            }
        });
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.TAB_CHANGE_HOME, String.class).mo15763IL(viewLifecycleOwner5, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$12
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.rePlayMusic();
            }
        });
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.TAB_CHANGE_HOME2, String.class).mo15763IL(viewLifecycleOwner6, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$13
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                HomeBookFragment.access$getMViewModel(this.this$0).getHomeBookListRefresh();
            }
        });
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.GuideState, Boolean.class).mo15763IL(viewLifecycleOwner7, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$14
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (((Boolean) t).booleanValue()) {
                    StarrySky.with().pauseMusic();
                } else if (HomeActivity.INSTANCE.isHomeTab()) {
                    this.this$0.rePlayMusic();
                }
            }
        });
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(SpKeyConstantKt.Remove_To_Book_Home, String.class).mo15763IL(viewLifecycleOwner8, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                String str = (String) t;
                if (str == null || str.length() <= 0 || this.this$0.list == null || this.this$0.list.isEmpty()) {
                    return;
                }
                FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(this.this$0);
                if (fragmentHomeBookBindingAccess$getBinding != null && (viewPager2 = fragmentHomeBookBindingAccess$getBinding.f11451iI1iI) != null) {
                    viewPager2.getCurrentItem();
                }
                for (GuessLikeNovelsResp guessLikeNovelsResp : this.this$0.list) {
                    if (Intrinsics.areEqual(String.valueOf(guessLikeNovelsResp.getNovelId()), str)) {
                        guessLikeNovelsResp.setInBookshelf(0);
                        return;
                    }
                }
            }
        });
        LifecycleOwner viewLifecycleOwner9 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(SpKeyConstantKt.Add_To_Book_Home, String.class).mo15763IL(viewLifecycleOwner9, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$16
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                String str = (String) t;
                if (str == null || str.length() <= 0 || this.this$0.list == null || this.this$0.list.isEmpty()) {
                    return;
                }
                FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(this.this$0);
                if (fragmentHomeBookBindingAccess$getBinding != null && (viewPager2 = fragmentHomeBookBindingAccess$getBinding.f11451iI1iI) != null) {
                    viewPager2.getCurrentItem();
                }
                for (GuessLikeNovelsResp guessLikeNovelsResp : this.this$0.list) {
                    if (Intrinsics.areEqual(String.valueOf(guessLikeNovelsResp.getNovelId()), str)) {
                        guessLikeNovelsResp.setInBookshelf(1);
                        return;
                    }
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Show_Slid_Mode_Guide, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$17
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                GuideRelativeLayout guideRelativeLayout;
                if (this.this$0.list.size() <= 0 || SPUtils.getBoolean(SpKeyConstantKt.SHOW_CHANGE_MODE_GUIDE, true) || !SPUtils.getBoolean(BusKeyKt.SHOW_SCROLL_TOP_GUIDE, true)) {
                    return;
                }
                Bus bus2 = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.GuideState, Boolean.class).I1I(Boolean.TRUE);
                FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(this.this$0);
                if (fragmentHomeBookBindingAccess$getBinding == null || (guideRelativeLayout = fragmentHomeBookBindingAccess$getBinding.f11450LlIl) == null) {
                    return;
                }
                guideRelativeLayout.setVisibility(0);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookFragment$observe$$inlined$observe$18
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                HomeBookFragment.access$getMViewModel(this.this$0).queryReadReward();
            }
        });
    }

    public final void setSupportsChangeAnimations(@NotNull ViewPager2 viewPager, boolean enable) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        int childCount = viewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewPager.getChildAt(i);
            if (childAt instanceof RecyclerView) {
                RecyclerView.ItemAnimator itemAnimator = ((RecyclerView) childAt).getItemAnimator();
                if (itemAnimator != null) {
                    ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(enable);
                    return;
                }
                return;
            }
        }
    }

    public final void setTempNovelChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tempNovelChapterId = str;
    }

    public final void setTempNovelChapterNo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tempNovelChapterNo = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentHomeBookBinding access$getBinding(HomeBookFragment homeBookFragment) {
        return (FragmentHomeBookBinding) homeBookFragment.getBinding();
    }

    public static final /* synthetic */ HomeBookVm access$getMViewModel(HomeBookFragment homeBookFragment) {
        return homeBookFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$14(Boolean bool) {
        bool.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$18$lambda$16(HomeBookFragment homeBookFragment, View view) {
        Context context;
        if (!AbstractC3169il.I1I(view.getId()) && (context = homeBookFragment.getContext()) != null && LoginUtil.INSTANCE.isLogin(context)) {
            homeBookFragment.getMViewModel().getUserFirstInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$18$lambda$17(HomeBookFragment homeBookFragment, View view) {
        GuideTaskView guideTaskView;
        FragmentHomeBookBinding fragmentHomeBookBinding = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding != null && (guideTaskView = fragmentHomeBookBinding.f11449L11) != null) {
            guideTaskView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33(HomeBookFragment homeBookFragment, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        homeBookFragment.getMViewModel().doReading(String.valueOf(getNovelDetailInfoResp.getNovelInfo().novelId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36(HomeBookFragment homeBookFragment, ChapterBean chapterBean) {
        List<ChapterBean> chapterList;
        NovelBean novelInfo;
        NovelBean novelBeanI1I;
        GetNovelDetailInfoResp value = homeBookFragment.getMViewModel().getVmNovelDetailInfoResp().getValue();
        String str = null;
        if (value != null) {
            chapterList = value.getChapterList();
        } else {
            chapterList = null;
        }
        IiL.ILil().I1I("chapterBeans", chapterList);
        GetNovelDetailInfoResp value2 = homeBookFragment.getMViewModel().getVmNovelDetailInfoResp().getValue();
        if (value2 != null) {
            novelInfo = value2.getNovelInfo();
        } else {
            novelInfo = null;
        }
        if (novelInfo != null) {
            novelBeanI1I = IL.m10291IL().I1I(novelInfo.novelId);
        } else {
            novelBeanI1I = null;
        }
        if (novelBeanI1I != null) {
            if (novelInfo != null) {
                novelInfo.setLastReadPosition(novelBeanI1I.getLastReadPosition());
            }
            if (novelInfo != null) {
                novelInfo.setHisttoryChapterNum(novelBeanI1I.getHisttoryChapterNum());
            }
        } else if (novelInfo != null) {
            novelInfo.setHisttoryChapterNum(chapterBean.getChapterNo());
        }
        if (novelInfo != null) {
            novelInfo.setHistoryChapterId(chapterBean.getNovelChapterId());
        }
        Context context = homeBookFragment.getContext();
        if (context != null) {
            ReadActivity.Companion companion = ReadActivity.INSTANCE;
            if (novelInfo != null) {
                str = novelInfo.recommend;
            }
            companion.open(context, novelInfo, "Home_book_start_reading", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$41(final HomeBookFragment homeBookFragment, final GetLastReadResp getLastReadResp) {
        GuideBookHistoryView guideBookHistoryView;
        GuideBookHistoryView guideBookHistoryView2;
        GuideBookHistoryView guideBookHistoryView3;
        GuideBookHistoryView guideBookHistoryView4;
        GuideBookHistoryView guideBookHistoryView5;
        GuideBookHistoryView guideBookHistoryView6;
        FragmentHomeBookBinding fragmentHomeBookBinding = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding != null && (guideBookHistoryView6 = fragmentHomeBookBinding.f11454) != null) {
            guideBookHistoryView6.setVisibility(0);
        }
        FragmentHomeBookBinding fragmentHomeBookBinding2 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding2 != null && (guideBookHistoryView5 = fragmentHomeBookBinding2.f11454) != null) {
            guideBookHistoryView5.setTitle(getLastReadResp.getName());
        }
        FragmentHomeBookBinding fragmentHomeBookBinding3 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding3 != null && (guideBookHistoryView4 = fragmentHomeBookBinding3.f11454) != null) {
            guideBookHistoryView4.setchapterNo(String.valueOf(getLastReadResp.getChapterNo()));
        }
        FragmentHomeBookBinding fragmentHomeBookBinding4 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding4 != null && (guideBookHistoryView3 = fragmentHomeBookBinding4.f11454) != null) {
            guideBookHistoryView3.setBookPhoto(getLastReadResp.getPhoto());
        }
        FragmentHomeBookBinding fragmentHomeBookBinding5 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding5 != null && (guideBookHistoryView2 = fragmentHomeBookBinding5.f11454) != null) {
            guideBookHistoryView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookFragment.observe$lambda$41$lambda$37(this.f9669ill, getLastReadResp, view);
                }
            });
        }
        countDownCoroutines$default(homeBookFragment, 15, new Function1() { // from class: com.novelah.page.recommend.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeBookFragment.observe$lambda$41$lambda$38(((Integer) obj).intValue());
            }
        }, new Function0() { // from class: com.novelah.page.recommend.lIi丨I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeBookFragment.observe$lambda$41$lambda$39(this.f9699ill);
            }
        }, null, 8, null);
        FragmentHomeBookBinding fragmentHomeBookBinding6 = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding6 != null && (guideBookHistoryView = fragmentHomeBookBinding6.f11454) != null) {
            guideBookHistoryView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.IL丨丨l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookFragment.observe$lambda$41$lambda$40(this.f9673ill, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$41$lambda$37(HomeBookFragment homeBookFragment, GetLastReadResp getLastReadResp, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        homeBookFragment.getMViewModel().doContinueReading(String.valueOf(getLastReadResp.getNovelId()));
        homeBookFragment.tempNovelChapterId = String.valueOf(getLastReadResp.getNovelChapterId());
        homeBookFragment.tempNovelChapterNo = String.valueOf(getLastReadResp.getChapterNo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$41$lambda$39(HomeBookFragment homeBookFragment) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentHomeBookBinding fragmentHomeBookBinding = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding != null && (guideBookHistoryView = fragmentHomeBookBinding.f11454) != null) {
            guideBookHistoryView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$41$lambda$40(HomeBookFragment homeBookFragment, View view) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentHomeBookBinding fragmentHomeBookBinding = (FragmentHomeBookBinding) homeBookFragment.getBinding();
        if (fragmentHomeBookBinding != null && (guideBookHistoryView = fragmentHomeBookBinding.f11454) != null) {
            guideBookHistoryView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startDownload(com.novelah.net.response.GuessLikeNovelsResp r8) {
        /*
            r7 = this;
            java.util.List r0 = r8.getPlayletUrlList()
            int r0 = r0.size()
            r1 = 0
            r2 = 0
            if (r0 <= 0) goto L8c
            com.example.mvvm.mmkv.MMKVUtils r0 = com.example.mvvm.mmkv.MMKVUtils.INSTANCE
            java.lang.String r3 = r8.getEpisodesQuality()
            if (r3 != 0) goto L16
            java.lang.String r3 = "720p"
        L16:
            java.lang.String r4 = "short_resolution"
            java.lang.String r0 = r0.getString(r4, r3)
            int r3 = r0.length()
            if (r3 <= 0) goto L53
            java.util.List r3 = r8.getPlayletUrlList()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L31:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L4c
            java.lang.Object r5 = r3.next()
            r6 = r5
            com.novelah.net.response.PlayletUrl r6 = (com.novelah.net.response.PlayletUrl) r6
            java.lang.String r6 = r6.getEpisodesQuality()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == 0) goto L31
            r4.add(r5)
            goto L31
        L4c:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            com.novelah.net.response.PlayletUrl r0 = (com.novelah.net.response.PlayletUrl) r0
            goto L54
        L53:
            r0 = r2
        L54:
            if (r0 == 0) goto L5b
            java.lang.String r3 = r0.getEpisodesUrl()
            goto L5c
        L5b:
            r3 = r2
        L5c:
            if (r3 == 0) goto L63
            java.lang.String r8 = r0.getEpisodesUrl()
            goto L8e
        L63:
            java.util.List r0 = r8.getPlayletUrlList()
            int r0 = r0.size()
            if (r0 <= 0) goto L8c
            java.util.List r0 = r8.getPlayletUrlList()
            java.lang.Object r0 = r0.get(r1)
            com.novelah.net.response.PlayletUrl r0 = (com.novelah.net.response.PlayletUrl) r0
            java.lang.String r0 = r0.getEpisodesUrl()
            if (r0 == 0) goto L8c
            java.util.List r8 = r8.getPlayletUrlList()
            java.lang.Object r8 = r8.get(r1)
            com.novelah.net.response.PlayletUrl r8 = (com.novelah.net.response.PlayletUrl) r8
            java.lang.String r8 = r8.getEpisodesUrl()
            goto L8e
        L8c:
            java.lang.String r8 = ""
        L8e:
            if (r8 == 0) goto La4
            int r0 = r8.length()
            if (r0 != 0) goto L97
            return
        L97:
            java.lang.String r0 = "https"
            r3 = 2
            boolean r8 = kotlin.text.StringsKt.startsWith$default(r8, r0, r1, r3, r2)
            if (r8 != 0) goto La1
            goto La4
        La1:
            p125i.Lil.IL1Iii()
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookFragment.startDownload(com.novelah.net.response.GuessLikeNovelsResp):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        GuideRelativeLayout guideRelativeLayout;
        GuideRelativeLayout guideRelativeLayout2;
        GuideRelativeLayout guideRelativeLayout3;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        ViewPager2 viewPager23;
        FrameLayout frameLayout;
        View view;
        StarrySky.with().setRepeatMode(200, true);
        lLi1LL.ILil(p087i1ii.ILil.class);
        p125i.Lil.ILil(p087i1ii.I1I.class);
        EmptyView emptyView = new EmptyView(getContext(), true, new View.OnClickListener() { // from class: com.novelah.page.recommend.LlLI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HomeBookFragment.initView$lambda$0(this.f9684ill, view2);
            }
        });
        this.emptyView = emptyView;
        emptyView.setBackgroundColor(Color.parseColor("#1C1A1B"));
        EmptyView emptyView2 = this.emptyView;
        if (emptyView2 != null) {
            emptyView2.m7890IL();
        }
        FragmentHomeBookBinding fragmentHomeBookBinding = (FragmentHomeBookBinding) getBinding();
        if (fragmentHomeBookBinding != null && (frameLayout = fragmentHomeBookBinding.f11452ill) != null) {
            EmptyView emptyView3 = this.emptyView;
            if (emptyView3 != null) {
                view = emptyView3.getView();
            } else {
                view = null;
            }
            frameLayout.addView(view);
        }
        this.adapter = new HomeBookVideoAdapter(this, this.list);
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        FragmentHomeBookBinding fragmentHomeBookBinding2 = (FragmentHomeBookBinding) getBinding();
        if (fragmentHomeBookBinding2 != null && (viewPager23 = fragmentHomeBookBinding2.f11451iI1iI) != null) {
            viewPager23.registerOnPageChangeCallback(new C29712(longRef));
        }
        FragmentHomeBookBinding fragmentHomeBookBinding3 = (FragmentHomeBookBinding) getBinding();
        if (fragmentHomeBookBinding3 != null && (viewPager22 = fragmentHomeBookBinding3.f11451iI1iI) != null) {
            viewPager22.setAdapter(this.adapter);
        }
        FragmentHomeBookBinding fragmentHomeBookBinding4 = (FragmentHomeBookBinding) getBinding();
        if (fragmentHomeBookBinding4 != null && (viewPager2 = fragmentHomeBookBinding4.f11451iI1iI) != null) {
            setSupportsChangeAnimations(viewPager2, false);
        }
        FragmentHomeBookBinding fragmentHomeBookBinding5 = (FragmentHomeBookBinding) getBinding();
        if (fragmentHomeBookBinding5 != null && (guideRelativeLayout3 = fragmentHomeBookBinding5.f11450LlIl) != null) {
            guideRelativeLayout3.setCallback(new GuideRelativeLayout.Callback() { // from class: com.novelah.page.recommend.HomeBookFragment.initView.4
                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void longPress() {
                }

                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void scrollLeft() {
                }

                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void scrollTop() {
                    ViewPager2 viewPager24;
                    GuideRelativeLayout guideRelativeLayout4;
                    FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(HomeBookFragment.this);
                    if (fragmentHomeBookBindingAccess$getBinding != null && (guideRelativeLayout4 = fragmentHomeBookBindingAccess$getBinding.f11450LlIl) != null) {
                        guideRelativeLayout4.setVisibility(8);
                    }
                    SPUtils.putBoolean(BusKeyKt.SHOW_SCROLL_TOP_GUIDE, false);
                    FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding2 = HomeBookFragment.access$getBinding(HomeBookFragment.this);
                    if (fragmentHomeBookBindingAccess$getBinding2 == null || (viewPager24 = fragmentHomeBookBindingAccess$getBinding2.f11451iI1iI) == null) {
                        return;
                    }
                    viewPager24.setCurrentItem(1);
                }
            });
        }
        FragmentHomeBookBinding fragmentHomeBookBinding6 = (FragmentHomeBookBinding) getBinding();
        if (fragmentHomeBookBinding6 != null && (guideRelativeLayout2 = fragmentHomeBookBinding6.f11448IIiI) != null) {
            guideRelativeLayout2.setCallback(new GuideRelativeLayout.Callback() { // from class: com.novelah.page.recommend.HomeBookFragment.initView.5
                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void longPress() {
                }

                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void scrollTop() {
                }

                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void scrollLeft() {
                    GuideRelativeLayout guideRelativeLayout4;
                    Companion companion = HomeBookFragment.INSTANCE;
                    companion.setFlag(true);
                    Context context = HomeBookFragment.this.getContext();
                    if (context != null) {
                        HomeBookFragment homeBookFragment = HomeBookFragment.this;
                        if (homeBookFragment.list.size() > companion.getSelectPos() && companion.getSelectPos() >= 0) {
                            NovelDetailActivity.INSTANCE.open(context, String.valueOf(((GuessLikeNovelsResp) homeBookFragment.list.get(companion.getSelectPos())).getNovelId()));
                        }
                    }
                    SPUtils.putBoolean(BusKeyKt.SHOW_SCROLL_LEFT_GUIDE, false);
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.GuideState, Boolean.class).I1I(Boolean.FALSE);
                    FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(HomeBookFragment.this);
                    if (fragmentHomeBookBindingAccess$getBinding == null || (guideRelativeLayout4 = fragmentHomeBookBindingAccess$getBinding.f11448IIiI) == null) {
                        return;
                    }
                    guideRelativeLayout4.setVisibility(8);
                }
            });
        }
        FragmentHomeBookBinding fragmentHomeBookBinding7 = (FragmentHomeBookBinding) getBinding();
        if (fragmentHomeBookBinding7 != null && (guideRelativeLayout = fragmentHomeBookBinding7.f11453lliiI1) != null) {
            guideRelativeLayout.setCallback(new GuideRelativeLayout.Callback() { // from class: com.novelah.page.recommend.HomeBookFragment.initView.6
                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void scrollLeft() {
                }

                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void scrollTop() {
                }

                @Override // com.novelah.page.recommend.widget.GuideRelativeLayout.Callback
                public void longPress() {
                    GuideRelativeLayout guideRelativeLayout4;
                    FragmentHomeBookBinding fragmentHomeBookBindingAccess$getBinding = HomeBookFragment.access$getBinding(HomeBookFragment.this);
                    if (fragmentHomeBookBindingAccess$getBinding != null && (guideRelativeLayout4 = fragmentHomeBookBindingAccess$getBinding.f11453lliiI1) != null) {
                        guideRelativeLayout4.setVisibility(8);
                    }
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.GuideState, Boolean.class).I1I(Boolean.FALSE);
                    SPUtils.putBoolean(BusKeyKt.SHOW_SCROLL_LONG_PRESS_GUIDE, false);
                    Context context = HomeBookFragment.this.getContext();
                    Intrinsics.checkNotNull(context);
                    Object systemService = context.getSystemService("vibrator");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                    ((Vibrator) systemService).vibrate(300L);
                }
            });
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        getMViewModel().queryReadReward();
        getMViewModel().getHomeBookList(false);
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FloatVideoAwardViewManager.INSTANCE.hide();
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        StarrySky.with().pauseMusic();
        DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
        if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
            dragVideoControlView$app_StoryMorphOnlineRelease.setState(2);
        }
        stopDownload();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        FragmentHomeBookBinding fragmentHomeBookBinding;
        GuideRelativeLayout guideRelativeLayout;
        FragmentHomeBookBinding fragmentHomeBookBinding2;
        GuideRelativeLayout guideRelativeLayout2;
        GuideRelativeLayout guideRelativeLayout3;
        super.onResume();
        if (getContext() != null) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.BOOK_ITEM_NOTIFY, Integer.class).I1I(Integer.valueOf(selectPos));
        }
        if (HomeActivity.INSTANCE.isHomeTab()) {
            rePlayMusic();
        }
        if (flag && SPUtils.getBoolean(BusKeyKt.SHOW_SCROLL_LONG_PRESS_GUIDE, true) && (fragmentHomeBookBinding = (FragmentHomeBookBinding) getBinding()) != null && (guideRelativeLayout = fragmentHomeBookBinding.f11448IIiI) != null && guideRelativeLayout.getVisibility() == 8 && (fragmentHomeBookBinding2 = (FragmentHomeBookBinding) getBinding()) != null && (guideRelativeLayout2 = fragmentHomeBookBinding2.f11453lliiI1) != null && guideRelativeLayout2.getVisibility() == 8) {
            Bus bus2 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.GuideState, Boolean.class).I1I(Boolean.TRUE);
            FragmentHomeBookBinding fragmentHomeBookBinding3 = (FragmentHomeBookBinding) getBinding();
            if (fragmentHomeBookBinding3 != null && (guideRelativeLayout3 = fragmentHomeBookBinding3.f11453lliiI1) != null) {
                guideRelativeLayout3.setVisibility(0);
            }
        }
    }
}
