package com.novelah.page.novelDetail;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.novelah.busEvent.FollowAuthorEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ArticleCommentResponse;
import com.novelah.net.response.NovelCommentListWithMeResp;
import com.novelah.page.author.AuthorActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityNovelCommentListBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.dialog.BottomDeleteCommentDialog;
import com.novelah.widget.dialog.CommentBookDialog;
import com.novelah.widget.dialog.ReportAllDialog;
import com.novelah.widget.dialog.iIl1il;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 52\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010%\u001a\u00020\u0010H\u0016J\b\u0010&\u001a\u00020'H\u0014J\b\u0010(\u001a\u00020'H\u0014J\b\u0010)\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020'H\u0014J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0002J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0014J\b\u00101\u001a\u000202H\u0016J\n\u00103\u001a\u0004\u0018\u000104H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/novelah/page/novelDetail/NovelCommentActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/novelDetail/NovelCommentViewModel;", "Lcom/novelah/storyon/databinding/ActivityNovelCommentListBinding;", "<init>", "()V", "novelId", "", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "hotCommentId", "getHotCommentId", "setHotCommentId", "pageIndex", "", "getPageIndex", "()I", "setPageIndex", "(I)V", "pageFlag", "getPageFlag", "setPageFlag", "scoreScore", "getScoreScore", "setScoreScore", "lastCommentStr", "getLastCommentStr", "setLastCommentStr", "commentList", "", "Lcom/novelah/net/response/ArticleCommentResponse;", "getCommentList", "()Ljava/util/List;", "setCommentList", "(Ljava/util/List;)V", "getLayoutRes", "initView", "", "initData", "refreshData", "loadMore", "observe", "dealRefreshData", "resp", "Lcom/novelah/net/response/NovelCommentListWithMeResp;", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NovelCommentActivity extends BaseRecyclerViewModelActivity<NovelCommentViewModel, ActivityNovelCommentListBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String hotCommentId;
    private String novelId;
    private String pageFlag;
    private int scoreScore;
    private int pageIndex = 1;
    private String lastCommentStr = "";
    private List<ArticleCommentResponse> commentList = new ArrayList();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t¨\u0006\r"}, d2 = {"Lcom/novelah/page/novelDetail/NovelCommentActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "novelId", "", "getIntent", "Landroid/content/Intent;", "hotCommentId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(Context context, String novelId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) NovelCommentActivity.class);
            intent.setFlags(268435456);
            intent.putExtra("novelId", novelId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        private Companion() {
        }

        public final Intent getIntent(Context context, String novelId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) NovelCommentActivity.class);
            intent.setFlags(268435456);
            intent.putExtra("novelId", novelId);
            return intent;
        }

        public final void open(Context context, String novelId, String hotCommentId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) NovelCommentActivity.class);
            intent.setFlags(268435456);
            intent.putExtra("novelId", novelId);
            intent.putExtra("hotCommentId", hotCommentId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dealRefreshData(final NovelCommentListWithMeResp resp) {
        if (resp.commentCount > 0) {
            ((ActivityNovelCommentListBinding) getBinding()).f10358ili11.setText(getString(R$string.all_comments) + " (" + resp.commentCount + ")");
        }
        if (resp.authonShow == 1) {
            ((ActivityNovelCommentListBinding) getBinding()).f10347I1L11L.setVisibility(0);
            ((ActivityNovelCommentListBinding) getBinding()).f10350I.setText(resp.penName);
            ((ActivityNovelCommentListBinding) getBinding()).f10354LlLiLL.setText(getString(R$string.works, Integer.valueOf(resp.workSum)));
            if (resp.focusOn == 0) {
                ((ActivityNovelCommentListBinding) getBinding()).f10349ILLIi.setBackgroundResource(R$drawable.bg_follow);
                ((ActivityNovelCommentListBinding) getBinding()).f28296iI.setText(R$string.follow);
                ((ActivityNovelCommentListBinding) getBinding()).f28296iI.setTextColor(getResources().getColor(2131101285));
                ((ActivityNovelCommentListBinding) getBinding()).f10360lliiI1.setVisibility(0);
            } else {
                ((ActivityNovelCommentListBinding) getBinding()).f10349ILLIi.setBackgroundResource(R$drawable.bg_follow2);
                ((ActivityNovelCommentListBinding) getBinding()).f28296iI.setText(R$string.followed);
                ((ActivityNovelCommentListBinding) getBinding()).f28296iI.setTextColor(getResources().getColor(2131099907));
                ((ActivityNovelCommentListBinding) getBinding()).f10360lliiI1.setVisibility(8);
            }
            ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(this).m4203ILl(resp.authonIdPhoto).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI(((ActivityNovelCommentListBinding) getBinding()).f28294LLL);
            ((ActivityNovelCommentListBinding) getBinding()).f10347I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.I11li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NovelCommentActivity.dealRefreshData$lambda$41(this.f9041ill, resp, view);
                }
            });
            ((ActivityNovelCommentListBinding) getBinding()).f10349ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.丨lL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NovelCommentActivity.dealRefreshData$lambda$42(this.f9120ill, resp, view);
                }
            });
        } else {
            ((ActivityNovelCommentListBinding) getBinding()).f10347I1L11L.setVisibility(8);
        }
        ((ActivityNovelCommentListBinding) getBinding()).f28293L1iI1.setText(resp.getName());
        if (resp.getCommendPerson() > 0) {
            String string = getString(R$string.count_comments, String.valueOf(resp.getCommendPerson()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ((ActivityNovelCommentListBinding) getBinding()).f10362i11i.setText(string);
            ((ActivityNovelCommentListBinding) getBinding()).f10357iiIIi11.setText(resp.getAverageScore());
            ((ActivityNovelCommentListBinding) getBinding()).f10356iILilI.setVisibility(4);
            ((ActivityNovelCommentListBinding) getBinding()).f10357iiIIi11.setVisibility(0);
            ((ActivityNovelCommentListBinding) getBinding()).f28292I1.setVisibility(0);
        } else {
            ((ActivityNovelCommentListBinding) getBinding()).f10356iILilI.setVisibility(0);
            ((ActivityNovelCommentListBinding) getBinding()).f10357iiIIi11.setVisibility(4);
            ((ActivityNovelCommentListBinding) getBinding()).f28292I1.setVisibility(4);
            ((ActivityNovelCommentListBinding) getBinding()).f10362i11i.setText(getResources().getString(R$string.wait_for_u_comment));
            ((ActivityNovelCommentListBinding) getBinding()).f10352LIl.setText(getResources().getString(R$string.click_stars_to_comment));
            ((ActivityNovelCommentListBinding) getBinding()).f10352LIl.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            ((ActivityNovelCommentListBinding) getBinding()).f10363.setStar(0.0f);
        }
        if (resp.getNovelScore() > 0) {
            this.scoreScore = resp.getNovelScore();
            ((ActivityNovelCommentListBinding) getBinding()).f10363.setStar(resp.getNovelScore());
            ((ActivityNovelCommentListBinding) getBinding()).f10352LIl.setText(resp.getCommendTime() + "  " + getResources().getString(R$string.already_comments));
            ((ActivityNovelCommentListBinding) getBinding()).f10352LIl.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(getApplicationContext(), R$drawable.icon_edit), (Drawable) null);
        } else {
            ((ActivityNovelCommentListBinding) getBinding()).f10363.setStar(0.0f);
            ((ActivityNovelCommentListBinding) getBinding()).f10352LIl.setText(getResources().getString(R$string.click_stars_to_comment));
            ((ActivityNovelCommentListBinding) getBinding()).f10352LIl.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        List<ArticleCommentResponse> commendList = resp.getCommendList();
        if (commendList != null) {
            List<ArticleCommentResponse> list = commendList.size() > 0 ? commendList : null;
            if (list != null) {
                this.pageFlag = ((ArticleCommentResponse) CollectionsKt.last((List) list)).getCommendId();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$19$lambda$0(ArticleCommentResponse addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_novel_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshData() {
        this.pageIndex = 1;
        String str = this.novelId;
        if (str != null) {
            ((NovelCommentViewModel) getMViewModel()).initData(str, "", 10, this.pageIndex, this.hotCommentId);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_novel_comment_list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealRefreshData$lambda$41(NovelCommentActivity novelCommentActivity, NovelCommentListWithMeResp novelCommentListWithMeResp, View view) {
        AuthorActivity.INSTANCE.open(novelCommentActivity, String.valueOf(novelCommentListWithMeResp.authonId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$19(final NovelCommentActivity novelCommentActivity, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.novelDetail.IL丨丨l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(NovelCommentActivity.initView$lambda$19$lambda$0((ArticleCommentResponse) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ArticleCommentResponse.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(ArticleCommentResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(ArticleCommentResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.novelDetail.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelCommentActivity.initView$lambda$19$lambda$18(this.f9063ill, setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a2  */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit initView$lambda$19$lambda$18(final com.novelah.page.novelDetail.NovelCommentActivity r11, final com.drake.brv.BindingAdapter r12, final com.drake.brv.BindingAdapter.BindingViewHolder r13) {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelCommentActivity.initView$lambda$19$lambda$18(com.novelah.page.novelDetail.NovelCommentActivity, com.drake.brv.BindingAdapter, com.drake.brv.BindingAdapter$BindingViewHolder):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$19$lambda$18$lambda$14(NovelCommentActivity novelCommentActivity, Ref.ObjectRef objectRef, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (LoginUtil.INSTANCE.isLogin(novelCommentActivity)) {
            T t = objectRef.element;
            ((ArticleCommentResponse) t).setIsPick(Intrinsics.areEqual("1", ((ArticleCommentResponse) t).getIsPick()) ? "2" : "1");
            if (((ArticleCommentResponse) objectRef.element).getIsPick().equals("1")) {
                T t2 = objectRef.element;
                ArticleCommentResponse articleCommentResponse = (ArticleCommentResponse) t2;
                String pickNum = ((ArticleCommentResponse) t2).getPickNum();
                Intrinsics.checkNotNullExpressionValue(pickNum, "getPickNum(...)");
                int i = Integer.parseInt(pickNum) + 1;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                articleCommentResponse.setPickNum(sb.toString());
            } else {
                T t3 = objectRef.element;
                ArticleCommentResponse articleCommentResponse2 = (ArticleCommentResponse) t3;
                String pickNum2 = ((ArticleCommentResponse) t3).getPickNum();
                Intrinsics.checkNotNullExpressionValue(pickNum2, "getPickNum(...)");
                int i2 = Integer.parseInt(pickNum2) - 1;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i2);
                articleCommentResponse2.setPickNum(sb2.toString());
            }
            bindingAdapter.notifyItemChanged(bindingViewHolder.getModelPosition());
            if (Intrinsics.areEqual("1", ((ArticleCommentResponse) objectRef.element).getIsPick()) && System.currentTimeMillis() - ((ArticleCommentResponse) objectRef.element).getLastClickTime() < 3000) {
                ((ArticleCommentResponse) objectRef.element).setLastClickTime(System.currentTimeMillis());
                return;
            }
            NovelCommentViewModel novelCommentViewModel = (NovelCommentViewModel) novelCommentActivity.getMViewModel();
            String commendId = ((ArticleCommentResponse) objectRef.element).getCommendId();
            Intrinsics.checkNotNullExpressionValue(commendId, "getCommendId(...)");
            String isPick = ((ArticleCommentResponse) objectRef.element).getIsPick();
            Intrinsics.checkNotNullExpressionValue(isPick, "getIsPick(...)");
            novelCommentViewModel.zan(commendId, isPick);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$19$lambda$18$lambda$16(BindingAdapter.BindingViewHolder bindingViewHolder, final NovelCommentActivity novelCommentActivity, Ref.ObjectRef objectRef, View view) {
        new IL1Iii.C0067IL1Iii(bindingViewHolder.getContext()).ILil(new BottomDeleteCommentDialog(novelCommentActivity, novelCommentActivity.novelId, ((ArticleCommentResponse) objectRef.element).getCommendId(), new p183lll.IL1Iii() { // from class: com.novelah.page.novelDetail.LlLI1
            @Override // p183lll.IL1Iii
            public final void IL1Iii() {
                NovelCommentActivity.initView$lambda$19$lambda$18$lambda$16$lambda$15(this.f27906IL1Iii);
            }
        })).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$19$lambda$18$lambda$17(BindingAdapter.BindingViewHolder bindingViewHolder, NovelCommentActivity novelCommentActivity, Ref.ObjectRef objectRef, View view) {
        new IL1Iii.C0067IL1Iii(bindingViewHolder.getContext());
        if (LoginUtil.INSTANCE.isLogin(novelCommentActivity)) {
            ReportAllDialog.Companion companion = ReportAllDialog.INSTANCE;
            String str = novelCommentActivity.novelId;
            Intrinsics.checkNotNull(str);
            String commendId = ((ArticleCommentResponse) objectRef.element).getCommendId();
            Intrinsics.checkNotNullExpressionValue(commendId, "getCommendId(...)");
            String commendNickName = ((ArticleCommentResponse) objectRef.element).getCommendNickName();
            Intrinsics.checkNotNullExpressionValue(commendNickName, "getCommendNickName(...)");
            String commendUserId = ((ArticleCommentResponse) objectRef.element).getCommendUserId();
            Intrinsics.checkNotNullExpressionValue(commendUserId, "getCommendUserId(...)");
            companion.open(ReportAllDialog.BOOK_COMMENT_PAGE_REPORT_COMMENT, novelCommentActivity, str, commendId, commendNickName, commendUserId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$19$lambda$18$lambda$7(NovelCommentActivity novelCommentActivity, Ref.ObjectRef objectRef, View view) {
        AuthorActivity.INSTANCE.open(novelCommentActivity, String.valueOf(((ArticleCommentResponse) objectRef.element).getAuthonId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$19$lambda$18$lambda$8(NovelCommentActivity novelCommentActivity, Ref.ObjectRef objectRef, View view) {
        AuthorActivity.INSTANCE.open(novelCommentActivity, String.valueOf(((ArticleCommentResponse) objectRef.element).getAuthonId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$20(NovelCommentActivity novelCommentActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        novelCommentActivity.refreshData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$21(NovelCommentActivity novelCommentActivity, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        novelCommentActivity.loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$23(NovelCommentActivity novelCommentActivity, View view) {
        H5Activity.INSTANCE.open(novelCommentActivity, AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_COMMENT_FORBIDDEN));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$24(final NovelCommentActivity novelCommentActivity, MyRatingBar myRatingBar, float f) {
        if (LoginUtil.INSTANCE.isLogin(novelCommentActivity)) {
            CommentBookDialog commentBookDialog = new CommentBookDialog(novelCommentActivity, (int) f, novelCommentActivity.lastCommentStr, novelCommentActivity.novelId, novelCommentActivity.scoreScore, new iIl1il() { // from class: com.novelah.page.novelDetail.NovelCommentActivity$initView$6$dialog$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.novelah.widget.dialog.iIl1il
                public void add(int star) {
                    this.this$0.setScoreScore(star);
                    ((ActivityNovelCommentListBinding) this.this$0.getBinding()).f10363.setStar(this.this$0.getScoreScore());
                    this.this$0.initData();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.novelah.widget.dialog.iIl1il
                public void justClose() {
                    ((ActivityNovelCommentListBinding) this.this$0.getBinding()).f10363.setStar(this.this$0.getScoreScore());
                }
            });
            new IL1Iii.C0067IL1Iii(novelCommentActivity).iIi1(commentBookDialog).ILil(commentBookDialog).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$25(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.empty_comment));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadMore() {
        if (this.pageFlag == null) {
            return;
        }
        this.pageIndex++;
        String str = this.novelId;
        if (str != null) {
            ((NovelCommentViewModel) getMViewModel()).getCommentData(str, this.pageFlag, 10, this.pageIndex, this.hotCommentId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$31(NovelCommentActivity novelCommentActivity, NovelCommentListWithMeResp novelCommentListWithMeResp) {
        if (novelCommentListWithMeResp != null) {
            novelCommentActivity.dealRefreshData(novelCommentListWithMeResp);
            List<ArticleCommentResponse> commendList = novelCommentListWithMeResp.getCommendList();
            if (commendList != null) {
                if (commendList.isEmpty()) {
                    commendList = null;
                }
                if (commendList != null) {
                    novelCommentActivity.commentList = novelCommentListWithMeResp.getCommendList();
                    RecyclerView baseRecyclerView = ((ActivityNovelCommentListBinding) novelCommentActivity.getBinding()).f10359ill;
                    Intrinsics.checkNotNullExpressionValue(baseRecyclerView, "baseRecyclerView");
                    RecyclerUtilsKt.setModels(baseRecyclerView, novelCommentActivity.commentList);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$35(NovelCommentActivity novelCommentActivity, List list) {
        if (list != null) {
            novelCommentActivity.commentList.addAll(list);
            RecyclerView baseRecyclerView = ((ActivityNovelCommentListBinding) novelCommentActivity.getBinding()).f10359ill;
            Intrinsics.checkNotNullExpressionValue(baseRecyclerView, "baseRecyclerView");
            RecyclerUtilsKt.setModels(baseRecyclerView, novelCommentActivity.commentList);
            List<ArticleCommentResponse> list2 = novelCommentActivity.commentList;
            if (list2 != null) {
                if (list2.size() <= 0) {
                    list2 = null;
                }
                if (list2 != null) {
                    novelCommentActivity.pageFlag = ((ArticleCommentResponse) CollectionsKt.last((List) list2)).getCommendId();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final List<ArticleCommentResponse> getCommentList() {
        return this.commentList;
    }

    public final String getHotCommentId() {
        return this.hotCommentId;
    }

    public final String getLastCommentStr() {
        return this.lastCommentStr;
    }

    public final String getNovelId() {
        return this.novelId;
    }

    public final String getPageFlag() {
        return this.pageFlag;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getScoreScore() {
        return this.scoreScore;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public Class<NovelCommentViewModel> getViewModelClass() {
        return NovelCommentViewModel.class;
    }

    public final void setCommentList(List<ArticleCommentResponse> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.commentList = list;
    }

    public final void setHotCommentId(String str) {
        this.hotCommentId = str;
    }

    public final void setLastCommentStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastCommentStr = str;
    }

    public final void setNovelId(String str) {
        this.novelId = str;
    }

    public final void setPageFlag(String str) {
        this.pageFlag = str;
    }

    public final void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public final void setScoreScore(int i) {
        this.scoreScore = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ NovelCommentViewModel access$getMViewModel(NovelCommentActivity novelCommentActivity) {
        return (NovelCommentViewModel) novelCommentActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void dealRefreshData$lambda$42(NovelCommentActivity novelCommentActivity, NovelCommentListWithMeResp novelCommentListWithMeResp, View view) {
        if (AbstractC3169il.I1I(view.getId()) || !LoginUtil.INSTANCE.isLogin(novelCommentActivity)) {
            return;
        }
        Integer numValueOf = null;
        if (novelCommentListWithMeResp.focusOn == 0) {
            ((NovelCommentViewModel) novelCommentActivity.getMViewModel()).followAuthor(novelCommentListWithMeResp.authonId, 1);
            Bus bus = Bus.INSTANCE;
            NovelCommentListWithMeResp value = ((NovelCommentViewModel) novelCommentActivity.getMViewModel()).getVmNovelCommentsWithMe().getValue();
            if (value != null) {
                numValueOf = Integer.valueOf(value.authonId);
            }
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).I1I(new FollowAuthorEvent(numValueOf, true));
            return;
        }
        ((NovelCommentViewModel) novelCommentActivity.getMViewModel()).followAuthor(novelCommentListWithMeResp.authonId, 0);
        Bus bus2 = Bus.INSTANCE;
        NovelCommentListWithMeResp value2 = ((NovelCommentViewModel) novelCommentActivity.getMViewModel()).getVmNovelCommentsWithMe().getValue();
        if (value2 != null) {
            numValueOf = Integer.valueOf(value2.authonId);
        }
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).I1I(new FollowAuthorEvent(numValueOf, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$19$lambda$18$lambda$16$lambda$15(NovelCommentActivity novelCommentActivity) {
        novelCommentActivity.refreshData();
        novelCommentActivity.lastCommentStr = "";
        novelCommentActivity.scoreScore = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    public PageRefreshLayout getPageRefreshLayout() {
        PageRefreshLayout prlRoot = ((ActivityNovelCommentListBinding) getBinding()).f10355iI1iI;
        Intrinsics.checkNotNullExpressionValue(prlRoot, "prlRoot");
        return prlRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    public RecyclerView getRecycleView() {
        return ((ActivityNovelCommentListBinding) getBinding()).f10359ill;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        String stringExtra = getIntent().getStringExtra("novelId");
        this.novelId = stringExtra;
        if (stringExtra == null) {
            finish();
        } else {
            this.hotCommentId = getIntent().getStringExtra("hotCommentId");
            refreshData();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        RecyclerView baseRecyclerView = ((ActivityNovelCommentListBinding) getBinding()).f10359ill;
        Intrinsics.checkNotNullExpressionValue(baseRecyclerView, "baseRecyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(baseRecyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.novelDetail.I11L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NovelCommentActivity.initView$lambda$19(this.f9040ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityNovelCommentListBinding) getBinding()).f10359ill.setLayoutManager(new LinearLayoutManager(this));
        ((ActivityNovelCommentListBinding) getBinding()).f10355iI1iI.onRefresh(new Function1() { // from class: com.novelah.page.novelDetail.llliI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelCommentActivity.initView$lambda$20(this.f9106ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivityNovelCommentListBinding) getBinding()).f10355iI1iI.onLoadMore(new Function1() { // from class: com.novelah.page.novelDetail.丨l丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelCommentActivity.initView$lambda$21(this.f9122ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivityNovelCommentListBinding) getBinding()).f10353LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9053ill.finish();
            }
        });
        ((ActivityNovelCommentListBinding) getBinding()).f10348IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelCommentActivity.initView$lambda$23(this.f9070ill, view);
            }
        });
        ((ActivityNovelCommentListBinding) getBinding()).f10363.setOnRatingChangeListener(new MyRatingBar.IL1Iii() { // from class: com.novelah.page.novelDetail.丨il
            @Override // com.novelah.widget.MyRatingBar.IL1Iii
            public final void IL1Iii(MyRatingBar myRatingBar, float f) {
                NovelCommentActivity.initView$lambda$24(this.f27908IL1Iii, myRatingBar, f);
            }
        });
        ((ActivityNovelCommentListBinding) getBinding()).f10355iI1iI.onEmpty(new Function2() { // from class: com.novelah.page.novelDetail.ILL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NovelCommentActivity.initView$lambda$25((View) obj, obj2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        NovelCommentViewModel novelCommentViewModel = (NovelCommentViewModel) getMViewModel();
        novelCommentViewModel.getVmNovelCommentsWithMe().observe(this, new NovelCommentActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelCommentActivity.observe$lambda$36$lambda$31(this.f9067ill, (NovelCommentListWithMeResp) obj);
            }
        }));
        novelCommentViewModel.getVmLoadMoreNovelCommentsList().observe(this, new NovelCommentActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelCommentActivity.observe$lambda$36$lambda$35(this.f9098ill, (List) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.novelDetail.NovelCommentActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                MutableLiveData<NovelCommentListWithMeResp> vmNovelCommentsWithMe;
                FollowAuthorEvent followAuthorEvent = (FollowAuthorEvent) t;
                NovelCommentViewModel novelCommentViewModelAccess$getMViewModel = NovelCommentActivity.access$getMViewModel(this.this$0);
                if (novelCommentViewModelAccess$getMViewModel == null || (vmNovelCommentsWithMe = novelCommentViewModelAccess$getMViewModel.getVmNovelCommentsWithMe()) == null || vmNovelCommentsWithMe.getValue() == null) {
                    return;
                }
                Integer authorId = followAuthorEvent.getAuthorId();
                NovelCommentListWithMeResp value = NovelCommentActivity.access$getMViewModel(this.this$0).getVmNovelCommentsWithMe().getValue();
                if (Intrinsics.areEqual(authorId, value != null ? Integer.valueOf(value.authonId) : null)) {
                    NovelCommentListWithMeResp value2 = NovelCommentActivity.access$getMViewModel(this.this$0).getVmNovelCommentsWithMe().getValue();
                    if (value2 != null) {
                        value2.focusOn = followAuthorEvent.getFollowed() ? 1 : 0;
                    }
                    NovelCommentActivity.access$getMViewModel(this.this$0).getVmNovelCommentsWithMe().setValue(NovelCommentActivity.access$getMViewModel(this.this$0).getVmNovelCommentsWithMe().getValue());
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.novelDetail.NovelCommentActivity$observe$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.refreshData();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.AFTER_REPORT_REFRESH_DATA, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.novelDetail.NovelCommentActivity$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((ActivityNovelCommentListBinding) this.this$0.getBinding()).f10355iI1iI.refresh();
            }
        });
    }
}
