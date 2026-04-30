package com.novelah.page.grabPoints;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseStateLayoutModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BillionPointsDetail;
import com.novelah.net.response.BillionPointsDialogDetail;
import com.novelah.net.response.BillionPointsRecent;
import com.novelah.net.response.BillionPointsUserDetail;
import com.novelah.net.response.DailyTaskBillionPointsClockInResp;
import com.novelah.net.response.DailyTaskBillionPointsDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsInvestPointListResp;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailRank;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsMyDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsReviveResp;
import com.novelah.net.response.DailyTaskBillionPointsScrollInfoResp;
import com.novelah.net.response.DailyTaskBillionPointsTaskDetailResp;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityGrabPointsLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.CalendarRewardHelper;
import com.novelah.util.ILLIi;
import com.novelah.util.SelfActivityManager;
import com.novelah.widget.GrabPointTopDataView;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.grabPoint.GrabCheckInReviveDialog;
import com.novelah.widget.dialog.grabPoint.GrabCheckInSuccessDialog;
import com.novelah.widget.dialog.grabPoint.GrabGoWatchDialog;
import com.novelah.widget.dialog.grabPoint.GrabInvestPointDialog;
import com.novelah.widget.dialog.grabPoint.GrabMissChanceDialog;
import com.novelah.widget.dialog.grabPoint.GrabReviveSuccessDialog;
import com.novelah.widget.dialog.grabPoint.GrabSharedSuccessDialog;
import com.ruite.ad.GoogleADConstant;
import com.safedk.android.utils.Logger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0014J-\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u000f2\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#H\u0016¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020&H\u0014J\b\u0010'\u001a\u00020\u0018H\u0014J\b\u0010(\u001a\u00020\u0018H\u0014J\b\u0010)\u001a\u00020\u0018H\u0014J\b\u0010*\u001a\u00020\u0018H\u0014J\b\u0010+\u001a\u00020\u0018H\u0014J\u0016\u0010,\u001a\u00020\u00182\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.J\u000e\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u000202J\b\u00103\u001a\u00020\u0018H\u0002J\u000e\u00104\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u00105J\b\u00106\u001a\u00020\u0018H\u0002J\b\u00107\u001a\u00020\u0018H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/novelah/page/grabPoints/GrabPointsActivity;", "Lcom/example/mvvm/base/BaseStateLayoutModelActivity;", "Lcom/novelah/page/grabPoints/GrabPointsViewModel;", "Lcom/novelah/storyon/databinding/ActivityGrabPointsLayoutBinding;", "<init>", "()V", "dailyTaskLoopJob", "Lkotlinx/coroutines/Job;", "scrollJob", "coinQueue", "Lkotlin/collections/ArrayDeque;", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "taskID", "", "periodId", "mDailyTaskBillionPointsDetailResp", "Lcom/novelah/net/response/DailyTaskBillionPointsDetailResp;", "isPlayReward", "", "isFirstOpen", "getLayoutRes", "initView", "", "initData", "getStateLayout", "Lcom/drake/statelayout/StateLayout;", "observe", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "getViewModelClass", "Ljava/lang/Class;", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onRecentListFromApi", "recentList", "", "Lcom/novelah/net/response/BillionPointsRecent;", "addOneRecent", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/DailyTaskBillionPointsTaskDetailResp;", "startScroll", "consumeOne", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startDailyTaskBillionPointsTaskDetailLoop", "stopDailyTaskLoop", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabPointsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsActivity.kt\ncom/novelah/page/grabPoints/GrabPointsActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,554:1\n19#2,4:555\n19#2,4:559\n19#2,4:563\n19#2,4:567\n10#2,2:581\n10#2,2:583\n10#2,2:585\n116#3,10:571\n*S KotlinDebug\n*F\n+ 1 GrabPointsActivity.kt\ncom/novelah/page/grabPoints/GrabPointsActivity\n*L\n283#1:555,4\n326#1:559,4\n331#1:563,4\n336#1:567,4\n103#1:581,2\n195#1:583,2\n212#1:585,2\n491#1:571,10\n*E\n"})
public final class GrabPointsActivity extends BaseStateLayoutModelActivity<GrabPointsViewModel, ActivityGrabPointsLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private Job dailyTaskLoopJob;
    private boolean isPlayReward;

    @Nullable
    private DailyTaskBillionPointsDetailResp mDailyTaskBillionPointsDetailResp;
    private int periodId;

    @Nullable
    private Job scrollJob;
    private int taskID;

    @NotNull
    private final ArrayDeque<Object> coinQueue = new ArrayDeque<>(10);

    @NotNull
    private final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    private boolean isFirstOpen = true;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Lcom/novelah/page/grabPoints/GrabPointsActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "isPlayReward", "", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ void open$default(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            companion.open(context, z);
        }

        @Nullable
        public final Intent getIntent(@Nullable Context context) {
            return new Intent(context, (Class<?>) GrabPointsActivity.class);
        }

        public final void open(@NotNull Context context, boolean isPlayReward) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) GrabPointsActivity.class);
            intent.putExtra("isPlayReward", isPlayReward);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsActivity$addOneRecent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsActivity$addOneRecent$1", f = "GrabPointsActivity.kt", i = {0}, l = {559}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nGrabPointsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsActivity.kt\ncom/novelah/page/grabPoints/GrabPointsActivity$addOneRecent$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,554:1\n116#2,10:555\n*S KotlinDebug\n*F\n+ 1 GrabPointsActivity.kt\ncom/novelah/page/grabPoints/GrabPointsActivity$addOneRecent$1\n*L\n464#1:555,10\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DailyTaskBillionPointsTaskDetailResp $item;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DailyTaskBillionPointsTaskDetailResp dailyTaskBillionPointsTaskDetailResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = dailyTaskBillionPointsTaskDetailResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsActivity.this.new AnonymousClass1(this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GrabPointsActivity grabPointsActivity;
            Mutex mutex;
            DailyTaskBillionPointsTaskDetailResp dailyTaskBillionPointsTaskDetailResp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    dailyTaskBillionPointsTaskDetailResp = (DailyTaskBillionPointsTaskDetailResp) this.L$2;
                    grabPointsActivity = (GrabPointsActivity) this.L$1;
                    mutex = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = GrabPointsActivity.this.mutex;
                grabPointsActivity = GrabPointsActivity.this;
                DailyTaskBillionPointsTaskDetailResp dailyTaskBillionPointsTaskDetailResp2 = this.$item;
                this.L$0 = mutex2;
                this.L$1 = grabPointsActivity;
                this.L$2 = dailyTaskBillionPointsTaskDetailResp2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                dailyTaskBillionPointsTaskDetailResp = dailyTaskBillionPointsTaskDetailResp2;
            }
            try {
                if (grabPointsActivity.coinQueue.size() >= 10) {
                    grabPointsActivity.coinQueue.removeFirst();
                }
                grabPointsActivity.coinQueue.addLast(dailyTaskBillionPointsTaskDetailResp);
                Unit unit = Unit.INSTANCE;
                mutex.unlock(null);
                GrabPointsActivity.this.startScroll();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsActivity$consumeOne$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsActivity", f = "GrabPointsActivity.kt", i = {0, 0}, l = {559}, m = "consumeOne", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class C27301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C27301(Continuation<? super C27301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrabPointsActivity.this.consumeOne(this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsActivity$onRecentListFromApi$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsActivity$onRecentListFromApi$1", f = "GrabPointsActivity.kt", i = {0}, l = {559}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nGrabPointsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsActivity.kt\ncom/novelah/page/grabPoints/GrabPointsActivity$onRecentListFromApi$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,554:1\n116#2,7:555\n124#2,2:564\n1863#3,2:562\n*S KotlinDebug\n*F\n+ 1 GrabPointsActivity.kt\ncom/novelah/page/grabPoints/GrabPointsActivity$onRecentListFromApi$1\n*L\n449#1:555,7\n449#1:564,2\n450#1:562,2\n*E\n"})
    public static final class C27311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<BillionPointsRecent> $recentList;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27311(List<BillionPointsRecent> list, Continuation<? super C27311> continuation) {
            super(2, continuation);
            this.$recentList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsActivity.this.new C27311(this.$recentList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C27311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<BillionPointsRecent> list;
            Mutex mutex;
            GrabPointsActivity grabPointsActivity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    grabPointsActivity = (GrabPointsActivity) this.L$2;
                    list = (List) this.L$1;
                    mutex = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = GrabPointsActivity.this.mutex;
                list = this.$recentList;
                GrabPointsActivity grabPointsActivity2 = GrabPointsActivity.this;
                this.L$0 = mutex2;
                this.L$1 = list;
                this.L$2 = grabPointsActivity2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                grabPointsActivity = grabPointsActivity2;
            }
            try {
                for (BillionPointsRecent billionPointsRecent : list) {
                    if (grabPointsActivity.coinQueue.size() >= 10) {
                        grabPointsActivity.coinQueue.removeFirst();
                    }
                    grabPointsActivity.coinQueue.addLast(billionPointsRecent);
                }
                Unit unit = Unit.INSTANCE;
                mutex.unlock(null);
                GrabPointsActivity.this.startScroll();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsActivity$startDailyTaskBillionPointsTaskDetailLoop$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsActivity$startDailyTaskBillionPointsTaskDetailLoop$1", f = "GrabPointsActivity.kt", i = {}, l = {512}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsActivity$startDailyTaskBillionPointsTaskDetailLoop$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsActivity$startDailyTaskBillionPointsTaskDetailLoop$1$1", f = "GrabPointsActivity.kt", i = {0}, l = {530}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, s = {"L$0"})
        public static final class C06341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ GrabPointsActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06341(GrabPointsActivity grabPointsActivity, Continuation<? super C06341> continuation) {
                super(2, continuation);
                this.this$0 = grabPointsActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C06341 c06341 = new C06341(this.this$0, continuation);
                c06341.L$0 = obj;
                return c06341;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope;
                BillionPointsUserDetail userTaskDetail;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        coroutineScope = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = (CoroutineScope) this.L$0;
                }
                while (CoroutineScopeKt.isActive(coroutineScope)) {
                    if (this.this$0.taskID == 0 || this.this$0.periodId == 0) {
                        Job job = this.this$0.dailyTaskLoopJob;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    }
                    DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = this.this$0.mDailyTaskBillionPointsDetailResp;
                    if (dailyTaskBillionPointsDetailResp != null) {
                        userTaskDetail = dailyTaskBillionPointsDetailResp.getUserTaskDetail();
                    } else {
                        userTaskDetail = null;
                    }
                    if (userTaskDetail == null || (userTaskDetail.getTaskStatus() != 0 && userTaskDetail.getTaskStatus() != 1)) {
                        Job job2 = this.this$0.dailyTaskLoopJob;
                        if (job2 != null) {
                            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    }
                    GrabPointsActivity.access$getMViewModel(this.this$0).dailyTaskBillionPointsTaskDetail(this.this$0.taskID, this.this$0.periodId);
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public C27321(Continuation<? super C27321> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsActivity.this.new C27321(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C27321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                GrabPointsActivity grabPointsActivity = GrabPointsActivity.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                C06341 c06341 = new C06341(grabPointsActivity, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(grabPointsActivity, state, c06341, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsActivity$startScroll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsActivity$startScroll$1", f = "GrabPointsActivity.kt", i = {0, 1}, l = {481, 482}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    public static final class C27331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C27331(Continuation<? super C27331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C27331 c27331 = GrabPointsActivity.this.new C27331(continuation);
            c27331.L$0 = obj;
            return c27331;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C27331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(2000, r6) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004c -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
            L15:
                r7 = r1
                goto L2e
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1f:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            L2e:
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r7)
                if (r1 == 0) goto L4f
                com.novelah.page.grabPoints.GrabPointsActivity r1 = com.novelah.page.grabPoints.GrabPointsActivity.this
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r1 = com.novelah.page.grabPoints.GrabPointsActivity.access$consumeOne(r1, r6)
                if (r1 != r0) goto L41
                goto L4e
            L41:
                r1 = r7
            L42:
                r6.L$0 = r1
                r6.label = r2
                r4 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
                if (r7 != r0) goto L15
            L4e:
                return r0
            L4f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.grabPoints.GrabPointsActivity.C27331.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_grab_points_layout;
    }

    public final void onRecentListFromApi(@Nullable List<BillionPointsRecent> recentList) {
        List<BillionPointsRecent> list = recentList;
        if (list == null || list.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C27311(recentList, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object consumeOne(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.novelah.page.grabPoints.GrabPointsActivity.C27301
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.grabPoints.GrabPointsActivity$consumeOne$1 r0 = (com.novelah.page.grabPoints.GrabPointsActivity.C27301) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.grabPoints.GrabPointsActivity$consumeOne$1 r0 = new com.novelah.page.grabPoints.GrabPointsActivity$consumeOne$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.L$1
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r0 = r0.L$0
            com.novelah.page.grabPoints.GrabPointsActivity r0 = (com.novelah.page.grabPoints.GrabPointsActivity) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.Mutex r6 = r5.mutex
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r0 = r6.lock(r4, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r5
            r1 = r6
        L4e:
            kotlin.collections.ArrayDeque<java.lang.Object> r6 = r0.coinQueue     // Catch: java.lang.Throwable -> L86
            java.lang.Object r6 = r6.removeFirstOrNull()     // Catch: java.lang.Throwable -> L86
            r1.unlock(r4)
            if (r6 != 0) goto L5c
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L5c:
            boolean r1 = r6 instanceof com.novelah.net.response.BillionPointsRecent
            if (r1 == 0) goto L72
            androidx.databinding.ViewDataBinding r0 = r0.getBinding()
            com.novelah.storyon.databinding.ActivityGrabPointsLayoutBinding r0 = (com.novelah.storyon.databinding.ActivityGrabPointsLayoutBinding) r0
            com.novelah.widget.GrabPointTopDataView r0 = r0.f10267IIiI
            com.novelah.net.response.BillionPointsRecent r6 = (com.novelah.net.response.BillionPointsRecent) r6
            java.lang.String r6 = r6.getPeriodsRewardPointsFormat()
            r0.setLastPeriodsRewardPoints(r6)
            goto L83
        L72:
            boolean r1 = r6 instanceof com.novelah.net.response.DailyTaskBillionPointsTaskDetailResp
            if (r1 == 0) goto L83
            androidx.databinding.ViewDataBinding r0 = r0.getBinding()
            com.novelah.storyon.databinding.ActivityGrabPointsLayoutBinding r0 = (com.novelah.storyon.databinding.ActivityGrabPointsLayoutBinding) r0
            com.novelah.widget.GrabPointTopDataView r0 = r0.f10267IIiI
            com.novelah.net.response.DailyTaskBillionPointsTaskDetailResp r6 = (com.novelah.net.response.DailyTaskBillionPointsTaskDetailResp) r6
            r0.setTaskLastPointUI(r6)
        L83:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L86:
            r6 = move-exception
            r1.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.grabPoints.GrabPointsActivity.consumeOne(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(GrabPointsActivity grabPointsActivity, View view) {
        H5Activity.INSTANCE.open(grabPointsActivity, AbstractC0675.ILil(MainConstant.APP_H5_BILLION_POINTS_RULES) + "taskId=" + grabPointsActivity.getTaskId() + "&periodId=" + grabPointsActivity.periodId + "&");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7(GrabPointsActivity grabPointsActivity, View view) {
        BillionPointsDetail taskDetail;
        BillionPointsUserDetail userTaskDetail;
        BillionPointsDetail taskDetail2;
        BillionPointsUserDetail userTaskDetail2;
        DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = grabPointsActivity.mDailyTaskBillionPointsDetailResp;
        if (dailyTaskBillionPointsDetailResp == null || dailyTaskBillionPointsDetailResp.getExistTask() != 1 || (taskDetail = dailyTaskBillionPointsDetailResp.getTaskDetail()) == null || (userTaskDetail = dailyTaskBillionPointsDetailResp.getUserTaskDetail()) == null) {
            return;
        }
        if (userTaskDetail.getTaskStatus() == 0) {
            ((GrabPointsViewModel) grabPointsActivity.getMViewModel()).dailyTaskBillionPointsInvestPointList(taskDetail.getTaskId(), taskDetail.getPeriodId());
            return;
        }
        if (userTaskDetail.getTaskStatus() == 2 && userTaskDetail.getClockInStatus() == 1) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).I1I(1);
        } else {
            if (!((userTaskDetail.getTaskStatus() == 2 && userTaskDetail.getClockInStatus() == 0) || userTaskDetail.getTaskStatus() == 4) || (taskDetail2 = dailyTaskBillionPointsDetailResp.getTaskDetail()) == null || (userTaskDetail2 = dailyTaskBillionPointsDetailResp.getUserTaskDetail()) == null) {
                return;
            }
            taskDetail2.setCountDownTime(((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10267IIiI.getMCountDownTime());
            GrabGoWatchDialog.INSTANCE.open(grabPointsActivity, taskDetail2, userTaskDetail2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$31$lambda$12(GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp) {
        BillionPointsUserDetail userTaskDetail;
        if (dailyTaskBillionPointsDetailResp != null) {
            grabPointsActivity.mDailyTaskBillionPointsDetailResp = dailyTaskBillionPointsDetailResp;
            if (dailyTaskBillionPointsDetailResp.getExistTask() == 1) {
                BillionPointsDetail taskDetail = dailyTaskBillionPointsDetailResp.getTaskDetail();
                if (taskDetail != null) {
                    ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10267IIiI.setVisibility(0);
                    ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10269L11.setVisibility(8);
                    grabPointsActivity.taskID = taskDetail.getTaskId();
                    grabPointsActivity.periodId = taskDetail.getPeriodId();
                    ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10275li11.f12641I1L11L.setVisibility(0);
                    BillionPointsUserDetail userTaskDetail2 = dailyTaskBillionPointsDetailResp.getUserTaskDetail();
                    if (userTaskDetail2 != null) {
                        GrabPointTopDataView grabPointTopDataView = ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10267IIiI;
                        List<BillionPointsRecent> recentList = dailyTaskBillionPointsDetailResp.getRecentList();
                        grabPointTopDataView.setTaskDetailUI(taskDetail, userTaskDetail2, recentList != null && recentList.isEmpty());
                        ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10267IIiI.setTaskUserDetailUI(taskDetail, userTaskDetail2);
                        if (userTaskDetail2.getTaskStatus() == 0 || userTaskDetail2.getTaskStatus() == 1) {
                            ((GrabPointsViewModel) grabPointsActivity.getMViewModel()).dailyTaskBillionPointsScrollInfo(taskDetail.getTaskId(), taskDetail.getPeriodId());
                        }
                        if (grabPointsActivity.isPlayReward) {
                            grabPointsActivity.isPlayReward = false;
                            if (userTaskDetail2.getWatchedVideoCount() >= taskDetail.getRequiredVideoCount()) {
                                GrabReviveSuccessDialog.INSTANCE.open(grabPointsActivity);
                            } else {
                                GrabCheckInReviveDialog.INSTANCE.open(grabPointsActivity, null, userTaskDetail2, taskDetail);
                            }
                        }
                    }
                    BillionPointsUserDetail userTaskDetail3 = dailyTaskBillionPointsDetailResp.getUserTaskDetail();
                    if ((userTaskDetail3 == null || userTaskDetail3.getTaskStatus() != 0) && ((userTaskDetail = dailyTaskBillionPointsDetailResp.getUserTaskDetail()) == null || userTaskDetail.getTaskStatus() != 1)) {
                        grabPointsActivity.stopDailyTaskLoop();
                    } else {
                        grabPointsActivity.onRecentListFromApi(dailyTaskBillionPointsDetailResp.getRecentList());
                        grabPointsActivity.startDailyTaskBillionPointsTaskDetailLoop();
                    }
                }
            } else {
                grabPointsActivity.taskID = 0;
                grabPointsActivity.periodId = 0;
                ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10275li11.f12641I1L11L.setVisibility(8);
                ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10267IIiI.setVisibility(8);
                ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10269L11.setVisibility(0);
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_CALENDAR, Integer.class).I1I(1);
            }
            ((GrabPointsViewModel) grabPointsActivity.getMViewModel()).dailyTaskBillionPointsLastDetail(grabPointsActivity.taskID);
            if (dailyTaskBillionPointsDetailResp.getExistDialog() == 1) {
                BillionPointsDialogDetail dialogDetail = dailyTaskBillionPointsDetailResp.getDialogDetail();
                if (dialogDetail != null) {
                    if (dialogDetail.getDialogType() == 1) {
                        GrabSharedSuccessDialog.INSTANCE.open(grabPointsActivity, dialogDetail);
                    } else if (dialogDetail.getDialogType() == 2) {
                        GrabMissChanceDialog.INSTANCE.open(grabPointsActivity, dialogDetail.getPeriodNo(), dialogDetail.getInvestPointFormat());
                    }
                    Bus bus2 = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_CALENDAR, Integer.class).I1I(1);
                }
                ((GrabPointsViewModel) grabPointsActivity.getMViewModel()).dailyTaskBillionPointsMyDetail();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$31$lambda$14(GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsInvestPointListResp dailyTaskBillionPointsInvestPointListResp) {
        if (dailyTaskBillionPointsInvestPointListResp != null) {
            GrabInvestPointDialog.INSTANCE.open(grabPointsActivity, dailyTaskBillionPointsInvestPointListResp);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$31$lambda$16(GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsScrollInfoResp dailyTaskBillionPointsScrollInfoResp) {
        if (dailyTaskBillionPointsScrollInfoResp != null) {
            ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10267IIiI.setLeftLoopScrollData(dailyTaskBillionPointsScrollInfoResp.getList());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$31$lambda$18(GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsTaskDetailResp dailyTaskBillionPointsTaskDetailResp) {
        if (dailyTaskBillionPointsTaskDetailResp != null) {
            grabPointsActivity.addOneRecent(dailyTaskBillionPointsTaskDetailResp);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$31$lambda$20(GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsClockInResp dailyTaskBillionPointsClockInResp) {
        if (dailyTaskBillionPointsClockInResp != null) {
            GrabCheckInSuccessDialog.INSTANCE.open(grabPointsActivity, dailyTaskBillionPointsClockInResp);
            ((GrabPointsViewModel) grabPointsActivity.getMViewModel()).dailyTaskBillionPointsDetail(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$31$lambda$22(GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsMyDetailResp dailyTaskBillionPointsMyDetailResp) {
        if (dailyTaskBillionPointsMyDetailResp != null) {
            ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f28271i1.setText(String.valueOf(dailyTaskBillionPointsMyDetailResp.getJoinCount()));
            ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10272ili11.setText(dailyTaskBillionPointsMyDetailResp.getReceivePointFormat());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$31$lambda$27(GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsReviveResp dailyTaskBillionPointsReviveResp) {
        BillionPointsUserDetail userTaskDetail;
        BillionPointsDetail taskDetail;
        if (dailyTaskBillionPointsReviveResp != null) {
            if (dailyTaskBillionPointsReviveResp.getWatchedVideoCount() < dailyTaskBillionPointsReviveResp.getRequiredVideoCount()) {
                DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = grabPointsActivity.mDailyTaskBillionPointsDetailResp;
                if (dailyTaskBillionPointsDetailResp != null && (userTaskDetail = dailyTaskBillionPointsDetailResp.getUserTaskDetail()) != null && (taskDetail = dailyTaskBillionPointsDetailResp.getTaskDetail()) != null) {
                    GrabCheckInReviveDialog.INSTANCE.open(grabPointsActivity, dailyTaskBillionPointsReviveResp, userTaskDetail, taskDetail);
                }
            } else {
                GrabReviveSuccessDialog.INSTANCE.open(grabPointsActivity);
            }
            ((GrabPointsViewModel) grabPointsActivity.getMViewModel()).dailyTaskBillionPointsDetail(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$31$lambda$30(GrabPointsViewModel grabPointsViewModel, GrabPointsActivity grabPointsActivity, DailyTaskBillionPointsLastDetailResp dailyTaskBillionPointsLastDetailResp) {
        List<DailyTaskBillionPointsLastDetailRank> rankList;
        if (dailyTaskBillionPointsLastDetailResp == null || (rankList = dailyTaskBillionPointsLastDetailResp.getRankList()) == null || rankList.size() < 3) {
            ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10270LlIl.setVisibility(8);
        } else {
            ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10270LlIl.setVisibility(0);
            ((ActivityGrabPointsLayoutBinding) grabPointsActivity.getBinding()).f10270LlIl.setData(dailyTaskBillionPointsLastDetailResp);
        }
        return Unit.INSTANCE;
    }

    private final void startDailyTaskBillionPointsTaskDetailLoop() {
        Job job = this.dailyTaskLoopJob;
        if (job == null || !job.isActive()) {
            this.dailyTaskLoopJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C27321(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startScroll() {
        if (this.scrollJob != null) {
            return;
        }
        this.scrollJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C27331(null), 3, null);
    }

    private final void stopDailyTaskLoop() {
        Job job = this.dailyTaskLoopJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.dailyTaskLoopJob = null;
    }

    public final void addOneRecent(@NotNull DailyTaskBillionPointsTaskDetailResp item) {
        Intrinsics.checkNotNullParameter(item, "item");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(item, null), 3, null);
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<GrabPointsViewModel> getViewModelClass() {
        return GrabPointsViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        BillionPointsDetail taskDetail;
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
            if (!z) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.WRITE_CALENDAR")) {
                    return;
                }
                ILLIi.I1I(this, getString(R$string.key44_fd));
                CalendarRewardHelper.INSTANCE.jumpToAppSettings(this);
                return;
            }
            DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = this.mDailyTaskBillionPointsDetailResp;
            if (dailyTaskBillionPointsDetailResp == null || (taskDetail = dailyTaskBillionPointsDetailResp.getTaskDetail()) == null) {
                return;
            }
            CalendarRewardHelper.INSTANCE.addRewardEventWithRule(this, taskDetail.getRemainClockDays() + 1);
            ((ActivityGrabPointsLayoutBinding) getBinding()).f10267IIiI.setRemindMeState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ GrabPointsViewModel access$getMViewModel(GrabPointsActivity grabPointsActivity) {
        return (GrabPointsViewModel) grabPointsActivity.getMViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity
    @Nullable
    public StateLayout getStateLayout() {
        return ((ActivityGrabPointsLayoutBinding) getBinding()).f10268ILLIi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        ((GrabPointsViewModel) getMViewModel()).dailyTaskBillionPointsDetail(true);
        ((GrabPointsViewModel) getMViewModel()).dailyTaskBillionPointsMyDetail();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        this.isPlayReward = getIntent().getBooleanExtra("isPlayReward", false);
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10275li11.f12645LlIl.setImageResource(R$drawable.back);
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10275li11.f12645LlIl.setVisibility(0);
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10275li11.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.grabPoints.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8701ill.finish();
            }
        });
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10275li11.f12641I1L11L.setVisibility(8);
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10275li11.f12641I1L11L.setText(getString(R$string.rules));
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10275li11.f12641I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.grabPoints.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointsActivity.initView$lambda$1(this.f8700ill, view);
            }
        });
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10267IIiI.setTvJoinOnclick(new View.OnClickListener() { // from class: com.novelah.page.grabPoints.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointsActivity.initView$lambda$7(this.f8705ill, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        final GrabPointsViewModel grabPointsViewModel = (GrabPointsViewModel) getMViewModel();
        grabPointsViewModel.getVmDailyTaskBillionPointsDetailResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$12(this.f8710ill, (DailyTaskBillionPointsDetailResp) obj);
            }
        }));
        grabPointsViewModel.getVmDailyTaskBillionPointsInvestPointListResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$14(this.f8709ill, (DailyTaskBillionPointsInvestPointListResp) obj);
            }
        }));
        grabPointsViewModel.getVmDailyTaskBillionPointsScrollInfoResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$16(this.f8706ill, (DailyTaskBillionPointsScrollInfoResp) obj);
            }
        }));
        grabPointsViewModel.getVmDailyTaskBillionPointsTaskDetailResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$18(this.f8708ill, (DailyTaskBillionPointsTaskDetailResp) obj);
            }
        }));
        grabPointsViewModel.getVmDailyTaskBillionPointsClockInResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$20(this.f8728ill, (DailyTaskBillionPointsClockInResp) obj);
            }
        }));
        grabPointsViewModel.getVmDailyTaskBillionPointsMyDetailResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$22(this.f8702ill, (DailyTaskBillionPointsMyDetailResp) obj);
            }
        }));
        grabPointsViewModel.getVmDailyTaskBillionPointsReviveResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$27(this.f8707ill, (DailyTaskBillionPointsReviveResp) obj);
            }
        }));
        grabPointsViewModel.getVmDailyTaskBillionPointsLastDetailResp().observe(this, new GrabPointsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsActivity.observe$lambda$31$lambda$30(grabPointsViewModel, this, (DailyTaskBillionPointsLastDetailResp) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.grabPoints.GrabPointsActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BillionPointsUserDetail userTaskDetail;
                int iIntValue = ((Number) t).intValue();
                if (iIntValue == 0) {
                    SelfActivityManager selfActivityManager = SelfActivityManager.INSTANCE;
                    if (selfActivityManager.isActivityExist(VideoActivity.class)) {
                        selfActivityManager.jumpToActivity(VideoActivity.class);
                        return;
                    } else {
                        HomeActivity.INSTANCE.openWithTag(this.this$0, HomeActivity.Tab_Short);
                        return;
                    }
                }
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        return;
                    }
                    AdRewardLoadingDialog.Companion companion = AdRewardLoadingDialog.INSTANCE;
                    final GrabPointsActivity grabPointsActivity = this.this$0;
                    companion.showDialong(grabPointsActivity, GoogleADConstant.SHARE_BILLIONS_REVIVE_REWARD_VIDEO, true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.grabPoints.GrabPointsActivity$observe$2$2
                        @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
                        public void dismissAd(boolean isSuccess) {
                            if (!isSuccess || grabPointsActivity.taskID == 0 || grabPointsActivity.periodId == 0) {
                                return;
                            }
                            GrabPointsActivity.access$getMViewModel(grabPointsActivity).dailyTaskBillionPointsRevive(grabPointsActivity.taskID, grabPointsActivity.periodId);
                        }
                    });
                    return;
                }
                DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = this.this$0.mDailyTaskBillionPointsDetailResp;
                if (dailyTaskBillionPointsDetailResp == null || (userTaskDetail = dailyTaskBillionPointsDetailResp.getUserTaskDetail()) == null || this.this$0.taskID == 0 || this.this$0.periodId == 0 || userTaskDetail.getTaskStatus() != 2) {
                    return;
                }
                GrabPointsActivity.access$getMViewModel(this.this$0).dailyTaskBillionPointsClockIn(this.this$0.taskID, this.this$0.periodId);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.REFRESH_GRAB_TASK, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.grabPoints.GrabPointsActivity$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                GrabPointsActivity.access$getMViewModel(this.this$0).dailyTaskBillionPointsDetail(false);
                GrabPointsActivity.access$getMViewModel(this.this$0).dailyTaskBillionPointsMyDetail();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_NEXT_ROUND, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.grabPoints.GrabPointsActivity$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((ActivityGrabPointsLayoutBinding) this.this$0.getBinding()).f10274lliiI1.startAnimation();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_CALENDAR, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.grabPoints.GrabPointsActivity$observe$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BillionPointsDetail taskDetail;
                if (((Number) t).intValue() != 0) {
                    CalendarRewardHelper.INSTANCE.deleteRewardEventWithRule(this.this$0);
                    ((ActivityGrabPointsLayoutBinding) this.this$0.getBinding()).f10267IIiI.setRemindMeState();
                    return;
                }
                CalendarRewardHelper calendarRewardHelper = CalendarRewardHelper.INSTANCE;
                if (!calendarRewardHelper.hasCalendarPermission(this.this$0)) {
                    calendarRewardHelper.requestCalendarPermission(this.this$0, 1001);
                    return;
                }
                DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = this.this$0.mDailyTaskBillionPointsDetailResp;
                if (dailyTaskBillionPointsDetailResp == null || (taskDetail = dailyTaskBillionPointsDetailResp.getTaskDetail()) == null) {
                    return;
                }
                calendarRewardHelper.addRewardEventWithRule(this.this$0, taskDetail.getRemainClockDays() + 1);
                ((ActivityGrabPointsLayoutBinding) this.this$0.getBinding()).f10267IIiI.setRemindMeState();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10267IIiI.stop();
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10267IIiI.stopCountDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10267IIiI.pause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.isFirstOpen) {
            ((GrabPointsViewModel) getMViewModel()).dailyTaskBillionPointsDetail(false);
        }
        ((ActivityGrabPointsLayoutBinding) getBinding()).f10267IIiI.start();
        this.isFirstOpen = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
