package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogReportAllLayoutBinding;
import com.safedk.android.utils.Logger;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B9\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\fB9\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\u0010J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0014J\b\u0010\u001c\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/novelah/widget/dialog/ReportAllDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", TypedValues.TransitionType.S_FROM, "", "novelId", "novelName", "authorId", "authorName", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "commentId", "commentName", "postCommentUserId", "(Ljava/lang/String;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContext", "()Landroid/app/Activity;", "binding", "Lcom/novelah/storyon/databinding/DialogReportAllLayoutBinding;", "onCreate", "", "getMaxWidth", "", "shieldComment", "shieldType", "getImplLayoutId", "dismiss", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportAllDialog extends BaseBottomPopupView {

    @NotNull
    public static final String AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR = "author_page_report_book_or_author";

    @NotNull
    public static final String AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR_ITEM = "author_page_report_book_or_author_item";

    @NotNull
    public static final String BOOK_COMMENT_PAGE_REPORT_COMMENT = "book_comment_page_report_comment";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String HOME_REPORT_BOOK_OR_AUTHOR = "home_report_book_or_author";

    @NotNull
    public static final String NOVEL_DETAIL_REPORT_BOOK_OR_AUTHOR = "novel_detail_report_book_or_author";

    @NotNull
    public static final String PARAGRAPH_COMMENT_PAGE_REPORT_COMMENT = "paragraph_comment_page_report_comment";

    @NotNull
    public static final String READ_PAGE_REPORT_BOOK_OR_AUTHOR = "read_page_report_book_or_author";

    @NotNull
    private String authorId;

    @NotNull
    private String authorName;
    private DialogReportAllLayoutBinding binding;

    @NotNull
    private String commentId;

    @NotNull
    private String commentName;

    @NotNull
    private final Activity context;

    @NotNull
    private String from;

    @NotNull
    private String novelId;

    @NotNull
    private String novelName;

    @NotNull
    private String postCommentUserId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J6\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/novelah/widget/dialog/ReportAllDialog$Companion;", "", "<init>", "()V", "HOME_REPORT_BOOK_OR_AUTHOR", "", "NOVEL_DETAIL_REPORT_BOOK_OR_AUTHOR", "READ_PAGE_REPORT_BOOK_OR_AUTHOR", "AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR", "AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR_ITEM", "BOOK_COMMENT_PAGE_REPORT_COMMENT", "PARAGRAPH_COMMENT_PAGE_REPORT_COMMENT", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", TypedValues.TransitionType.S_FROM, "novelId", "novelName", "authorId", "authorName", "commentId", "commentName", "postCommentUserId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void open(@NotNull Activity context, @NotNull String from, @NotNull String novelId, @NotNull String novelName, @NotNull String authorId, @NotNull String authorName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(novelId, "novelId");
            Intrinsics.checkNotNullParameter(novelName, "novelName");
            Intrinsics.checkNotNullParameter(authorId, "authorId");
            Intrinsics.checkNotNullParameter(authorName, "authorName");
            new IL1Iii.C0067IL1Iii(context).ILil(new ReportAllDialog(context, from, novelId, novelName, authorId, authorName)).show();
        }

        private Companion() {
        }

        public final void open(@NotNull String from, @NotNull Activity context, @NotNull String novelId, @NotNull String commentId, @NotNull String commentName, @NotNull String postCommentUserId) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelId, "novelId");
            Intrinsics.checkNotNullParameter(commentId, "commentId");
            Intrinsics.checkNotNullParameter(commentName, "commentName");
            Intrinsics.checkNotNullParameter(postCommentUserId, "postCommentUserId");
            new IL1Iii.C0067IL1Iii(context).ILil(new ReportAllDialog(from, context, novelId, commentId, commentName, postCommentUserId)).show();
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.ReportAllDialog$shieldComment$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.ReportAllDialog$shieldComment$1", f = "ReportAllDialog.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReportAllDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportAllDialog.kt\ncom/novelah/widget/dialog/ReportAllDialog$shieldComment$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,317:1\n10#2,2:318\n*S KotlinDebug\n*F\n+ 1 ReportAllDialog.kt\ncom/novelah/widget/dialog/ReportAllDialog$shieldComment$1\n*L\n255#1:318,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $shieldType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$shieldType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportAllDialog.this.new AnonymousClass1(this.$shieldType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                ReportAllDialog$shieldComment$1$bean$1 reportAllDialog$shieldComment$1$bean$1 = new ReportAllDialog$shieldComment$1$bean$1(this.$shieldType, ReportAllDialog.this, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, reportAllDialog$shieldComment$1$bean$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = ReportAllDialog.this.from;
            if (Intrinsics.areEqual(str, ReportAllDialog.BOOK_COMMENT_PAGE_REPORT_COMMENT) || Intrinsics.areEqual(str, ReportAllDialog.PARAGRAPH_COMMENT_PAGE_REPORT_COMMENT)) {
                ReportAllDialog.this.dismiss();
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.AFTER_REPORT_REFRESH_DATA, String.class).I1I("");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportAllDialog(@NotNull Activity context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.from = "";
        this.novelName = "";
        this.authorName = "";
        this.commentId = "";
        this.commentName = "";
        this.postCommentUserId = "";
        this.novelId = "";
        this.authorId = "";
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
        return R$layout.dialog_report_all_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void onCreate$lambda$5$lambda$0(com.novelah.widget.dialog.ReportAllDialog r6, android.view.View r7) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.ReportAllDialog.onCreate$lambda$5$lambda$0(com.novelah.widget.dialog.ReportAllDialog, android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void onCreate$lambda$5$lambda$1(com.novelah.widget.dialog.ReportAllDialog r7, android.view.View r8) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.ReportAllDialog.onCreate$lambda$5$lambda$1(com.novelah.widget.dialog.ReportAllDialog, android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void onCreate$lambda$5$lambda$2(ReportAllDialog reportAllDialog, View view) {
        String str = reportAllDialog.from;
        switch (str.hashCode()) {
            case -1341162859:
                if (!str.equals(READ_PAGE_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, "content");
                return;
            case 64403406:
                if (!str.equals(BOOK_COMMENT_PAGE_REPORT_COMMENT)) {
                    return;
                }
                break;
            case 597228755:
                if (!str.equals(PARAGRAPH_COMMENT_PAGE_REPORT_COMMENT)) {
                    return;
                }
                break;
            case 841474204:
                if (!str.equals(HOME_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, "content");
                return;
            case 914317696:
                if (!str.equals(AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, "content");
                return;
            case 1265529265:
                if (!str.equals(NOVEL_DETAIL_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, "content");
                return;
            case 1724760690:
                if (!str.equals(AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR_ITEM)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, "content");
                return;
            default:
                return;
        }
        reportAllDialog.shieldComment("comment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void onCreate$lambda$5$lambda$3(ReportAllDialog reportAllDialog, View view) {
        String str = reportAllDialog.from;
        switch (str.hashCode()) {
            case -1341162859:
                if (!str.equals(READ_PAGE_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, ShieldConfirmDialog.POSTEDBY);
                return;
            case 64403406:
                if (!str.equals(BOOK_COMMENT_PAGE_REPORT_COMMENT)) {
                    return;
                }
                break;
            case 597228755:
                if (!str.equals(PARAGRAPH_COMMENT_PAGE_REPORT_COMMENT)) {
                    return;
                }
                break;
            case 841474204:
                if (!str.equals(HOME_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, ShieldConfirmDialog.POSTEDBY);
                return;
            case 914317696:
                if (!str.equals(AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, ShieldConfirmDialog.POSTEDBY);
                return;
            case 1265529265:
                if (!str.equals(NOVEL_DETAIL_REPORT_BOOK_OR_AUTHOR)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, ShieldConfirmDialog.POSTEDBY);
                return;
            case 1724760690:
                if (!str.equals(AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR_ITEM)) {
                    return;
                }
                reportAllDialog.dismiss();
                ShieldConfirmDialog.INSTANCE.open(reportAllDialog.context, reportAllDialog.from, reportAllDialog.novelId, reportAllDialog.novelName, reportAllDialog.authorId, reportAllDialog.authorName, ShieldConfirmDialog.POSTEDBY);
                return;
            default:
                return;
        }
        reportAllDialog.shieldComment("commentUser");
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(this.context) * 1.0f);
    }

    private final void shieldComment(String shieldType) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(shieldType, null), 3, null);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    @Override // com.lxj.xpopup.core.BasePopupView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate() {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.ReportAllDialog.onCreate():void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReportAllDialog(@NotNull Activity context, @NotNull String from, @NotNull String novelId, @NotNull String novelName, @NotNull String authorId, @NotNull String authorName) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(novelName, "novelName");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        this.from = from;
        this.novelName = novelName;
        this.authorName = authorName;
        this.novelId = novelId;
        this.authorId = authorId;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReportAllDialog(@NotNull String from, @NotNull Activity context, @NotNull String novelId, @NotNull String commentId, @NotNull String commentName, @NotNull String postCommentUserId) {
        this(context);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(commentName, "commentName");
        Intrinsics.checkNotNullParameter(postCommentUserId, "postCommentUserId");
        this.from = from;
        this.novelId = novelId;
        this.commentId = commentId;
        this.commentName = commentName;
        this.postCommentUserId = postCommentUserId;
    }
}
