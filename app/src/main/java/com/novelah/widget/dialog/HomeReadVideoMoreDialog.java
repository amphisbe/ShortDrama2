package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.App;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogHomeReadVideoMoreBinding;
import com.novelah.widget.NoScrollGridLayoutManager;
import com.safedk.android.utils.Logger;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020 H\u0014J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020 H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/novelah/widget/dialog/HomeReadVideoMoreDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "playletId", "", "resp", "Lcom/novelah/net/response/GetNovelShareUrlResp;", "playletEpisodesId", "<init>", "(Landroid/app/Activity;JLcom/novelah/net/response/GetNovelShareUrlResp;J)V", "getContext", "()Landroid/app/Activity;", "getPlayletId", "()J", "getResp", "()Lcom/novelah/net/response/GetNovelShareUrlResp;", "getPlayletEpisodesId", "binding", "Lcom/novelah/storyon/databinding/DialogHomeReadVideoMoreBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogHomeReadVideoMoreBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogHomeReadVideoMoreBinding;)V", "onCreate", "", "setShareClick", "bean", "Lcom/novelah/net/response/GetNovelShareUrlResp$Origin;", "disLike", "copy", "getMaxWidth", "", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeReadVideoMoreDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeReadVideoMoreDialog.kt\ncom/novelah/widget/dialog/HomeReadVideoMoreDialog\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,294:1\n257#2,6:295\n*S KotlinDebug\n*F\n+ 1 HomeReadVideoMoreDialog.kt\ncom/novelah/widget/dialog/HomeReadVideoMoreDialog\n*L\n51#1:295,6\n*E\n"})
public final class HomeReadVideoMoreDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static Job job;

    @Nullable
    private DialogHomeReadVideoMoreBinding binding;

    @NotNull
    private final Activity context;
    private final long playletEpisodesId;
    private final long playletId;

    @NotNull
    private final GetNovelShareUrlResp resp;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/novelah/widget/dialog/HomeReadVideoMoreDialog$Companion;", "", "<init>", "()V", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "setJob", "(Lkotlinx/coroutines/Job;)V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "playletId", "", "playletEpisodesId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, long playletId, long playletEpisodesId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Job job = getJob();
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            setJob(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new HomeReadVideoMoreDialog$Companion$open$1(context, playletId, playletEpisodesId, null), 3, null));
        }

        @Nullable
        public final Job getJob() {
            return HomeReadVideoMoreDialog.job;
        }

        public final void setJob(@Nullable Job job) {
            HomeReadVideoMoreDialog.job = job;
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.HomeReadVideoMoreDialog$disLike$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.HomeReadVideoMoreDialog$disLike$1", f = "HomeReadVideoMoreDialog.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeReadVideoMoreDialog.this.new AnonymousClass1(continuation);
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
                HomeReadVideoMoreDialog$disLike$1$bean$1 homeReadVideoMoreDialog$disLike$1$bean$1 = new HomeReadVideoMoreDialog$disLike$1$bean$1(HomeReadVideoMoreDialog.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, homeReadVideoMoreDialog$disLike$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((String) obj) != null) {
                HomeReadVideoMoreDialog.this.dismiss();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int onCreate$lambda$3$lambda$1(GetNovelShareUrlResp.Origin addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_home_read_share;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_home_read_video_more;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeReadVideoMoreDialog(@NotNull Activity context, long j, @NotNull GetNovelShareUrlResp resp, long j2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.context = context;
        this.playletId = j;
        this.resp = resp;
        this.playletEpisodesId = j2;
    }

    private final void copy() {
        if (App.INSTANCE.getShowCopy()) {
            return;
        }
        new IL1Iii.C0067IL1Iii(this.context).ILil(new CopyDialog(this.context)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(final HomeReadVideoMoreDialog homeReadVideoMoreDialog, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.widget.dialog.ILL丨Ii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(HomeReadVideoMoreDialog.onCreate$lambda$3$lambda$1((GetNovelShareUrlResp.Origin) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(GetNovelShareUrlResp.Origin.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(GetNovelShareUrlResp.Origin.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(GetNovelShareUrlResp.Origin.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onClick(R$id.ll_type, new Function2() { // from class: com.novelah.widget.dialog.l丨丨i11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HomeReadVideoMoreDialog.onCreate$lambda$3$lambda$2(this.f13645ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2(HomeReadVideoMoreDialog homeReadVideoMoreDialog, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        homeReadVideoMoreDialog.setShareClick((GetNovelShareUrlResp.Origin) onClick.getModel());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:3:0x0002, B:6:0x0008, B:7:0x000c, B:9:0x0011, B:54:0x0123, B:56:0x012b, B:59:0x013b, B:68:0x0179, B:60:0x0149, B:12:0x001b, B:15:0x0025, B:16:0x0032, B:22:0x0046, B:24:0x004e, B:27:0x005e, B:28:0x006b, B:19:0x003c, B:30:0x0076, B:33:0x0080, B:36:0x008c, B:37:0x00d2, B:40:0x00dc, B:43:0x00e6, B:45:0x00ee, B:48:0x00fe, B:49:0x010f, B:51:0x011a, B:62:0x0154, B:64:0x015c, B:67:0x016c, B:70:0x017d), top: B:73:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012b A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:3:0x0002, B:6:0x0008, B:7:0x000c, B:9:0x0011, B:54:0x0123, B:56:0x012b, B:59:0x013b, B:68:0x0179, B:60:0x0149, B:12:0x001b, B:15:0x0025, B:16:0x0032, B:22:0x0046, B:24:0x004e, B:27:0x005e, B:28:0x006b, B:19:0x003c, B:30:0x0076, B:33:0x0080, B:36:0x008c, B:37:0x00d2, B:40:0x00dc, B:43:0x00e6, B:45:0x00ee, B:48:0x00fe, B:49:0x010f, B:51:0x011a, B:62:0x0154, B:64:0x015c, B:67:0x016c, B:70:0x017d), top: B:73:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015c A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:3:0x0002, B:6:0x0008, B:7:0x000c, B:9:0x0011, B:54:0x0123, B:56:0x012b, B:59:0x013b, B:68:0x0179, B:60:0x0149, B:12:0x001b, B:15:0x0025, B:16:0x0032, B:22:0x0046, B:24:0x004e, B:27:0x005e, B:28:0x006b, B:19:0x003c, B:30:0x0076, B:33:0x0080, B:36:0x008c, B:37:0x00d2, B:40:0x00dc, B:43:0x00e6, B:45:0x00ee, B:48:0x00fe, B:49:0x010f, B:51:0x011a, B:62:0x0154, B:64:0x015c, B:67:0x016c, B:70:0x017d), top: B:73:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setShareClick(com.novelah.net.response.GetNovelShareUrlResp.Origin r5) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.HomeReadVideoMoreDialog.setShareClick(com.novelah.net.response.GetNovelShareUrlResp$Origin):void");
    }

    @Nullable
    public final DialogHomeReadVideoMoreBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.8f);
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    @NotNull
    public final GetNovelShareUrlResp getResp() {
        return this.resp;
    }

    public final void setBinding(@Nullable DialogHomeReadVideoMoreBinding dialogHomeReadVideoMoreBinding) {
        this.binding = dialogHomeReadVideoMoreBinding;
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
        super.onCreate();
        DialogHomeReadVideoMoreBinding dialogHomeReadVideoMoreBinding = (DialogHomeReadVideoMoreBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogHomeReadVideoMoreBinding;
        if (dialogHomeReadVideoMoreBinding != null && (textView = dialogHomeReadVideoMoreBinding.f10921LlIl) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.iIilII1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13618ill.dismiss();
                }
            });
        }
        DialogHomeReadVideoMoreBinding dialogHomeReadVideoMoreBinding2 = this.binding;
        if (dialogHomeReadVideoMoreBinding2 != null && (recyclerView4 = dialogHomeReadVideoMoreBinding2.f10924) != null) {
            RecyclerUtilsKt.setup(recyclerView4, new Function2() { // from class: com.novelah.widget.dialog.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeReadVideoMoreDialog.onCreate$lambda$3(this.f13613ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        DialogHomeReadVideoMoreBinding dialogHomeReadVideoMoreBinding3 = this.binding;
        if (dialogHomeReadVideoMoreBinding3 != null && (recyclerView3 = dialogHomeReadVideoMoreBinding3.f10924) != null) {
            recyclerView3.setLayoutManager(new NoScrollGridLayoutManager(this.context, 4));
        }
        DialogHomeReadVideoMoreBinding dialogHomeReadVideoMoreBinding4 = this.binding;
        if (dialogHomeReadVideoMoreBinding4 != null && (recyclerView2 = dialogHomeReadVideoMoreBinding4.f10924) != null) {
            recyclerView2.setNestedScrollingEnabled(false);
        }
        DialogHomeReadVideoMoreBinding dialogHomeReadVideoMoreBinding5 = this.binding;
        if (dialogHomeReadVideoMoreBinding5 != null && (recyclerView = dialogHomeReadVideoMoreBinding5.f10924) != null) {
            RecyclerUtilsKt.setModels(recyclerView, this.resp.originList);
        }
    }
}
