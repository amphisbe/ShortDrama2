package com.novelah.page.recommend;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.mediarouter.media.MediaRouter;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.page.recommend.adapter.NoScrollGridLayoutManager;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogHomeReadMoreBinding;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.novelah.widget.dialog.CopyDialog;
import com.ruite.ad.utils.SPUtils;
import java.lang.reflect.Modifier;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001a\u001a\u00020\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020$H\u0014J\b\u0010%\u001a\u00020$H\u0014J\n\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020$H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/novelah/page/recommend/HomeReadMoreDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "novelId", "", "resp", "Lcom/novelah/net/response/GetNovelShareUrlResp;", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Lcom/novelah/net/response/GetNovelShareUrlResp;Lcom/novelah/net/response/GuessLikeNovelsResp;)V", "getContext", "()Landroid/app/Activity;", "getNovelId", "()Ljava/lang/String;", "getResp", "()Lcom/novelah/net/response/GetNovelShareUrlResp;", "getItem", "()Lcom/novelah/net/response/GuessLikeNovelsResp;", "binding", "Lcom/novelah/storyon/databinding/DialogHomeReadMoreBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogHomeReadMoreBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogHomeReadMoreBinding;)V", "onCreate", "", "setShareClick", "bean", "Lcom/novelah/net/response/GetNovelShareUrlResp$Origin;", "disLike", "copy", "saveShareRecord", "initState", "getMaxWidth", "", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeReadMoreDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeReadMoreDialog.kt\ncom/novelah/page/recommend/HomeReadMoreDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,371:1\n10#2,2:372\n10#2,2:374\n10#2,2:376\n10#2,2:378\n10#2,2:380\n10#2,2:382\n10#2,2:384\n10#2,2:386\n10#2,2:388\n10#2,2:390\n10#2,2:392\n257#3,6:394\n*S KotlinDebug\n*F\n+ 1 HomeReadMoreDialog.kt\ncom/novelah/page/recommend/HomeReadMoreDialog\n*L\n183#1:372,2\n68#1:374,2\n73#1:376,2\n78#1:378,2\n83#1:380,2\n88#1:382,2\n93#1:384,2\n98#1:386,2\n103#1:388,2\n108#1:390,2\n113#1:392,2\n118#1:394,6\n*E\n"})
public final class HomeReadMoreDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static Job job;

    @Nullable
    private DialogHomeReadMoreBinding binding;

    @NotNull
    private final Activity context;

    @NotNull
    private final GuessLikeNovelsResp item;

    @NotNull
    private final String novelId;

    @NotNull
    private final GetNovelShareUrlResp resp;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/novelah/page/recommend/HomeReadMoreDialog$Companion;", "", "<init>", "()V", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "setJob", "(Lkotlinx/coroutines/Job;)V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "novelId", "", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @NotNull String novelId, @NotNull GuessLikeNovelsResp item) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelId, "novelId");
            Intrinsics.checkNotNullParameter(item, "item");
            Job job = getJob();
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            setJob(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new HomeReadMoreDialog$Companion$open$1(context, novelId, item, null), 3, null));
        }

        @Nullable
        public final Job getJob() {
            return HomeReadMoreDialog.job;
        }

        public final void setJob(@Nullable Job job) {
            HomeReadMoreDialog.job = job;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeReadMoreDialog$disLike$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeReadMoreDialog$disLike$1", f = "HomeReadMoreDialog.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeReadMoreDialog.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                HomeReadMoreDialog$disLike$1$bean$1 homeReadMoreDialog$disLike$1$bean$1 = new HomeReadMoreDialog$disLike$1$bean$1(HomeReadMoreDialog.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, homeReadMoreDialog$disLike$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((String) obj) != null) {
                HomeReadMoreDialog.this.dismiss();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeReadMoreDialog$saveShareRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeReadMoreDialog$saveShareRecord$1", f = "HomeReadMoreDialog.kt", i = {}, l = {MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GetNovelShareUrlResp.Origin $bean;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29981(GetNovelShareUrlResp.Origin origin, Continuation<? super C29981> continuation) {
            super(2, continuation);
            this.$bean = origin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeReadMoreDialog.this.new C29981(this.$bean, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C29981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                HomeReadMoreDialog$saveShareRecord$1$bean$1 homeReadMoreDialog$saveShareRecord$1$bean$1 = new HomeReadMoreDialog$saveShareRecord$1$bean$1(HomeReadMoreDialog.this, this.$bean, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, homeReadMoreDialog$saveShareRecord$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int onCreate$lambda$13$lambda$11(GetNovelShareUrlResp.Origin addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_home_read_share;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:3:0x0003, B:6:0x0009, B:10:0x0018, B:55:0x0121, B:57:0x0127, B:60:0x0131, B:69:0x0180, B:61:0x0158, B:13:0x0022, B:16:0x002c, B:17:0x0048, B:23:0x005c, B:25:0x0062, B:28:0x006c, B:29:0x0079, B:20:0x0052, B:31:0x0084, B:34:0x008e, B:37:0x009a, B:38:0x00bc, B:41:0x00c6, B:44:0x00d0, B:46:0x00d6, B:49:0x00e0, B:50:0x010d, B:52:0x0118, B:63:0x0163, B:65:0x0169, B:68:0x0173, B:71:0x0187), top: B:74:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0127 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:3:0x0003, B:6:0x0009, B:10:0x0018, B:55:0x0121, B:57:0x0127, B:60:0x0131, B:69:0x0180, B:61:0x0158, B:13:0x0022, B:16:0x002c, B:17:0x0048, B:23:0x005c, B:25:0x0062, B:28:0x006c, B:29:0x0079, B:20:0x0052, B:31:0x0084, B:34:0x008e, B:37:0x009a, B:38:0x00bc, B:41:0x00c6, B:44:0x00d0, B:46:0x00d6, B:49:0x00e0, B:50:0x010d, B:52:0x0118, B:63:0x0163, B:65:0x0169, B:68:0x0173, B:71:0x0187), top: B:74:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0163 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:3:0x0003, B:6:0x0009, B:10:0x0018, B:55:0x0121, B:57:0x0127, B:60:0x0131, B:69:0x0180, B:61:0x0158, B:13:0x0022, B:16:0x002c, B:17:0x0048, B:23:0x005c, B:25:0x0062, B:28:0x006c, B:29:0x0079, B:20:0x0052, B:31:0x0084, B:34:0x008e, B:37:0x009a, B:38:0x00bc, B:41:0x00c6, B:44:0x00d0, B:46:0x00d6, B:49:0x00e0, B:50:0x010d, B:52:0x0118, B:63:0x0163, B:65:0x0169, B:68:0x0173, B:71:0x0187), top: B:74:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0169 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:3:0x0003, B:6:0x0009, B:10:0x0018, B:55:0x0121, B:57:0x0127, B:60:0x0131, B:69:0x0180, B:61:0x0158, B:13:0x0022, B:16:0x002c, B:17:0x0048, B:23:0x005c, B:25:0x0062, B:28:0x006c, B:29:0x0079, B:20:0x0052, B:31:0x0084, B:34:0x008e, B:37:0x009a, B:38:0x00bc, B:41:0x00c6, B:44:0x00d0, B:46:0x00d6, B:49:0x00e0, B:50:0x010d, B:52:0x0118, B:63:0x0163, B:65:0x0169, B:68:0x0173, B:71:0x0187), top: B:74:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setShareClick(com.novelah.net.response.GetNovelShareUrlResp.Origin r10) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeReadMoreDialog.setShareClick(com.novelah.net.response.GetNovelShareUrlResp$Origin):void");
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_home_read_more;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeReadMoreDialog(@NotNull Activity context, @NotNull String novelId, @NotNull GetNovelShareUrlResp resp, @NotNull GuessLikeNovelsResp item) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(resp, "resp");
        Intrinsics.checkNotNullParameter(item, "item");
        this.context = context;
        this.novelId = novelId;
        this.resp = resp;
        this.item = item;
    }

    private final void copy() {
        if (App.INSTANCE.getShowCopy()) {
            return;
        }
        new IL1Iii.C0067IL1Iii(this.context).ILil(new CopyDialog(this.context)).show();
    }

    private final void initState() {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding;
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding2;
        int i = SPUtils.getInt(MainConstant.HomeReadSizeKey, 18);
        float f = SPUtils.getFloat(MainConstant.HomeSpeedKey, 1.0f);
        if (i == 14) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding3 = this.binding;
            if (dialogHomeReadMoreBinding3 != null) {
                dialogHomeReadMoreBinding3.mo8466iILLL1(1);
            }
        } else if (i == 16) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding4 = this.binding;
            if (dialogHomeReadMoreBinding4 != null) {
                dialogHomeReadMoreBinding4.mo8466iILLL1(2);
            }
        } else if (i == 18) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding5 = this.binding;
            if (dialogHomeReadMoreBinding5 != null) {
                dialogHomeReadMoreBinding5.mo8466iILLL1(3);
            }
        } else if (i == 20) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding6 = this.binding;
            if (dialogHomeReadMoreBinding6 != null) {
                dialogHomeReadMoreBinding6.mo8466iILLL1(4);
            }
        } else if (i == 22 && (dialogHomeReadMoreBinding2 = this.binding) != null) {
            dialogHomeReadMoreBinding2.mo8466iILLL1(5);
        }
        if (f == 0.5f) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding7 = this.binding;
            if (dialogHomeReadMoreBinding7 != null) {
                dialogHomeReadMoreBinding7.mo8465IiL(1);
                return;
            }
            return;
        }
        if (f == 0.75f) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding8 = this.binding;
            if (dialogHomeReadMoreBinding8 != null) {
                dialogHomeReadMoreBinding8.mo8465IiL(2);
                return;
            }
            return;
        }
        if (f == 1.0f) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding9 = this.binding;
            if (dialogHomeReadMoreBinding9 != null) {
                dialogHomeReadMoreBinding9.mo8465IiL(3);
                return;
            }
            return;
        }
        if (f == 1.25f) {
            DialogHomeReadMoreBinding dialogHomeReadMoreBinding10 = this.binding;
            if (dialogHomeReadMoreBinding10 != null) {
                dialogHomeReadMoreBinding10.mo8465IiL(4);
                return;
            }
            return;
        }
        if (f != 1.5f || (dialogHomeReadMoreBinding = this.binding) == null) {
            return;
        }
        dialogHomeReadMoreBinding.mo8465IiL(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8465IiL(1);
        }
        SPUtils.putFloat(MainConstant.HomeSpeedKey, 0.5f);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(homeReadMoreDialog.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8465IiL(2);
        }
        SPUtils.putFloat(MainConstant.HomeSpeedKey, 0.75f);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(homeReadMoreDialog.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13(final HomeReadMoreDialog homeReadMoreDialog, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.recommend.丨丨LLlI1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(HomeReadMoreDialog.onCreate$lambda$13$lambda$11((GetNovelShareUrlResp.Origin) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(GetNovelShareUrlResp.Origin.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(GetNovelShareUrlResp.Origin.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(GetNovelShareUrlResp.Origin.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onClick(R$id.ll_type, new Function2() { // from class: com.novelah.page.recommend.丨丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HomeReadMoreDialog.onCreate$lambda$13$lambda$12(this.f9731ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12(HomeReadMoreDialog homeReadMoreDialog, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        homeReadMoreDialog.setShareClick((GetNovelShareUrlResp.Origin) onClick.getModel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8465IiL(3);
        }
        SPUtils.putFloat(MainConstant.HomeSpeedKey, 1.0f);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(homeReadMoreDialog.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8465IiL(4);
        }
        SPUtils.putFloat(MainConstant.HomeSpeedKey, 1.25f);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(homeReadMoreDialog.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8465IiL(5);
        }
        SPUtils.putFloat(MainConstant.HomeSpeedKey, 1.5f);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil("HOME_SELECT_BOOK", String.class).I1I(homeReadMoreDialog.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8466iILLL1(1);
        }
        SPUtils.putInt(MainConstant.HomeReadSizeKey, 14);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Font_Size, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8466iILLL1(2);
        }
        SPUtils.putInt(MainConstant.HomeReadSizeKey, 16);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Font_Size, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8466iILLL1(3);
        }
        SPUtils.putInt(MainConstant.HomeReadSizeKey, 18);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Font_Size, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8466iILLL1(4);
        }
        SPUtils.putInt(MainConstant.HomeReadSizeKey, 20);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Font_Size, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(HomeReadMoreDialog homeReadMoreDialog, View view) {
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = homeReadMoreDialog.binding;
        if (dialogHomeReadMoreBinding != null) {
            dialogHomeReadMoreBinding.mo8466iILLL1(5);
        }
        SPUtils.putInt(MainConstant.HomeReadSizeKey, 22);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Font_Size, String.class).I1I("");
    }

    private final void saveShareRecord(GetNovelShareUrlResp.Origin bean) {
        String originId = bean.originId;
        Intrinsics.checkNotNullExpressionValue(originId, "originId");
        if (originId.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C29981(bean, null), 3, null);
    }

    @Nullable
    public final DialogHomeReadMoreBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @NotNull
    public final GuessLikeNovelsResp getItem() {
        return this.item;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.8f);
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final GetNovelShareUrlResp getResp() {
        return this.resp;
    }

    public final void setBinding(@Nullable DialogHomeReadMoreBinding dialogHomeReadMoreBinding) {
        this.binding = dialogHomeReadMoreBinding;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    @Nullable
    public BasePopupView show() {
        if (this.context.isDestroyed() || this.context.isFinishing()) {
            return null;
        }
        return super.show();
    }

    private final void disLike() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        super.onCreate();
        this.binding = (DialogHomeReadMoreBinding) DataBindingUtil.bind(getPopupImplView());
        initState();
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding = this.binding;
        if (dialogHomeReadMoreBinding != null && (textView11 = dialogHomeReadMoreBinding.f10910iI1iI) != null) {
            textView11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.lI丨II
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$0(this.f9700ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding2 = this.binding;
        if (dialogHomeReadMoreBinding2 != null && (textView10 = dialogHomeReadMoreBinding2.f10902I1L11L) != null) {
            textView10.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.L丨1l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$1(this.f9686ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding3 = this.binding;
        if (dialogHomeReadMoreBinding3 != null && (textView9 = dialogHomeReadMoreBinding3.f10904ILLIi) != null) {
            textView9.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.丨iI丨丨LLl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$2(this.f9728ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding4 = this.binding;
        if (dialogHomeReadMoreBinding4 != null && (textView8 = dialogHomeReadMoreBinding4.f10916li11) != null) {
            textView8.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.I丨Ii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$3(this.f9674ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding5 = this.binding;
        if (dialogHomeReadMoreBinding5 != null && (textView7 = dialogHomeReadMoreBinding5.f28446iIilII1) != null) {
            textView7.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.LI丨丨l丨l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$4(this.f9680ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding6 = this.binding;
        if (dialogHomeReadMoreBinding6 != null && (textView6 = dialogHomeReadMoreBinding6.f10903IIiI) != null) {
            textView6.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.il丨l丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$5(this.f9696ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding7 = this.binding;
        if (dialogHomeReadMoreBinding7 != null && (textView5 = dialogHomeReadMoreBinding7.f10908LlIl) != null) {
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.丨丨丨丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$6(this.f9732ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding8 = this.binding;
        if (dialogHomeReadMoreBinding8 != null && (textView4 = dialogHomeReadMoreBinding8.f10906L11) != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.L11丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$7(this.f9677ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding9 = this.binding;
        if (dialogHomeReadMoreBinding9 != null && (textView3 = dialogHomeReadMoreBinding9.f10915lliiI1) != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.LL1IL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$8(this.f9681ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding10 = this.binding;
        if (dialogHomeReadMoreBinding10 != null && (textView2 = dialogHomeReadMoreBinding10.f28443LLL) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.L11丨丨丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeReadMoreDialog.onCreate$lambda$9(this.f9678ill, view);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding11 = this.binding;
        if (dialogHomeReadMoreBinding11 != null && (textView = dialogHomeReadMoreBinding11.f28445iI) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.llI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9702ill.dismiss();
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding12 = this.binding;
        if (dialogHomeReadMoreBinding12 != null && (recyclerView4 = dialogHomeReadMoreBinding12.f10918) != null) {
            RecyclerUtilsKt.setup(recyclerView4, new Function2() { // from class: com.novelah.page.recommend.l1IIi1丨
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeReadMoreDialog.onCreate$lambda$13(this.f9697ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding13 = this.binding;
        if (dialogHomeReadMoreBinding13 != null && (recyclerView3 = dialogHomeReadMoreBinding13.f10918) != null) {
            recyclerView3.setLayoutManager(new NoScrollGridLayoutManager(this.context, 4));
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding14 = this.binding;
        if (dialogHomeReadMoreBinding14 != null && (recyclerView2 = dialogHomeReadMoreBinding14.f10918) != null) {
            recyclerView2.setNestedScrollingEnabled(false);
        }
        DialogHomeReadMoreBinding dialogHomeReadMoreBinding15 = this.binding;
        if (dialogHomeReadMoreBinding15 != null && (recyclerView = dialogHomeReadMoreBinding15.f10918) != null) {
            RecyclerUtilsKt.setModels(recyclerView, this.resp.originList);
        }
    }
}
