package com.novelah.page.novelDetail;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.facebook.share.internal.ShareConstants;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.key.PurchaseConstant;
import com.novelah.net.response.ArticleCommentResponse;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetNovelRelatedPlayletsResp;
import com.novelah.net.response.GuessLikeResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.NovelDetailCommentsResp;
import com.novelah.net.response.PointsConfiguration;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.author.AuthorActivity;
import com.novelah.page.download.DownloadActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.novelDetail.NovelCommentActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityBookDetailBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.IExposureCallback;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagRankView;
import com.novelah.widget.dialog.BottomDeleteCommentDialog;
import com.novelah.widget.dialog.CommentBookDialog;
import com.novelah.widget.dialog.ContinueOrderDialog;
import com.novelah.widget.dialog.Ll1;
import com.novelah.widget.dialog.NovelPhotoDialog;
import com.novelah.widget.dialog.ReportAllDialog;
import com.novelah.widget.dialog.iIl1il;
import com.novelah.widget.dialog.reward.GiveRewardDialog;
import com.safedk.android.utils.Logger;
import iLl.IL;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0014J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0014J\b\u0010\u0016\u001a\u00020\u0011H\u0014J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0014J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0014J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/novelah/page/novelDetail/NovelDetailActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/novelDetail/NovelDetailViewModel;", "Lcom/novelah/storyon/databinding/ActivityBookDetailBinding;", "<init>", "()V", "isAutoAddToMyCollect", "", "novelId", "", "backFromGuessULike", "score", "", "addButtonStatus", "des", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "findBaseView", "", "isAppearanceLightStatusBars", "isJustPaddingBottom", "getLayoutRes", "initView", "initData", "onBackPressed", "observe", "setAddButtonStatus", "added", "dealNovelDetailInfoResp", "resp", "onResume", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NovelDetailActivity extends BaseViewModelActivity<NovelDetailViewModel, ActivityBookDetailBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int addButtonStatus;
    private boolean backFromGuessULike;
    private GetNovelDetailInfoResp des;
    private boolean isAutoAddToMyCollect;
    private String novelId = "";
    private int score;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tJ\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r¨\u0006\u0010"}, d2 = {"Lcom/novelah/page/novelDetail/NovelDetailActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "novelBeanId", "", TypedValues.TransitionType.S_FROM, ShareConstants.FEED_SOURCE_PARAM, "isAutoAddToMyCollect", "", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(Context context, String novelBeanId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelBeanId, "novelBeanId");
            Intent intent = new Intent(context, (Class<?>) NovelDetailActivity.class);
            intent.putExtra("novelId", novelBeanId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        private Companion() {
        }

        public final Intent getIntent(Context context, String novelBeanId, boolean isAutoAddToMyCollect) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelBeanId, "novelBeanId");
            Intent intent = new Intent(context, (Class<?>) NovelDetailActivity.class);
            intent.putExtra("novelId", novelBeanId);
            intent.putExtra("isAutoAddToMyCollect", isAutoAddToMyCollect);
            return intent;
        }

        public final void open(Context context, String novelBeanId, String from, String source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelBeanId, "novelBeanId");
            Intrinsics.checkNotNullParameter(from, "from");
            Intent intent = new Intent(context, (Class<?>) NovelDetailActivity.class);
            intent.putExtra("novelId", novelBeanId);
            intent.putExtra("fromWhere", from);
            intent.putExtra(ShareConstants.FEED_SOURCE_PARAM, source);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        public final void open(Context context, String novelBeanId, boolean isAutoAddToMyCollect) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelBeanId, "novelBeanId");
            Intent intent = new Intent(context, (Class<?>) NovelDetailActivity.class);
            intent.putExtra("novelId", novelBeanId);
            intent.putExtra("isAutoAddToMyCollect", isAutoAddToMyCollect);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$12$lambda$9(NovelBean addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.grid_item_bookrack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$33$lambda$13(ArticleCommentResponse addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_novel_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$8$lambda$2(ShortVideoPlay addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_short_video_play_layout;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_book_detail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0261  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void dealNovelDetailInfoResp(final com.novelah.net.response.GetNovelDetailInfoResp r18) {
        /*
            Method dump skipped, instruction units count: 1101
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailActivity.dealNovelDetailInfoResp(com.novelah.net.response.GetNovelDetailInfoResp):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealNovelDetailInfoResp$lambda$75$lambda$67(NovelDetailActivity novelDetailActivity, NovelBean novelBean, View view) {
        DownloadActivity.INSTANCE.open(novelDetailActivity, novelBean.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealNovelDetailInfoResp$lambda$76(final NovelDetailActivity novelDetailActivity, GetNovelDetailInfoResp getNovelDetailInfoResp, View view) {
        if (LoginUtil.INSTANCE.isLogin(novelDetailActivity)) {
            int novelScore = getNovelDetailInfoResp.getNovelScore();
            String commendContent = getNovelDetailInfoResp.getCommendContent();
            long j = getNovelDetailInfoResp.getNovelInfo().novelId;
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            CommentBookDialog commentBookDialog = new CommentBookDialog(novelDetailActivity, novelScore, commendContent, sb.toString(), novelDetailActivity.score, new iIl1il() { // from class: com.novelah.page.novelDetail.NovelDetailActivity$dealNovelDetailInfoResp$3$dialog$1
                @Override // com.novelah.widget.dialog.iIl1il
                public void add(int star) {
                    this.this$0.getMViewModel().getNovelDetailInfo(this.this$0.novelId);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.novelah.widget.dialog.iIl1il
                public void justClose() {
                    ((ActivityBookDetailBinding) this.this$0.getBinding()).f28243LiL1.setStar(this.this$0.score);
                }
            });
            new IL1Iii.C0067IL1Iii(novelDetailActivity).iIi1(commentBookDialog).ILil(commentBookDialog).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealNovelDetailInfoResp$lambda$77(NovelDetailActivity novelDetailActivity, GetNovelDetailInfoResp getNovelDetailInfoResp, View view) {
        NovelBean novelInfo;
        NovelCommentActivity.Companion companion = NovelCommentActivity.INSTANCE;
        Context applicationContext = novelDetailActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.open(applicationContext, String.valueOf((getNovelDetailInfoResp == null || (novelInfo = getNovelDetailInfoResp.getNovelInfo()) == null) ? null : Long.valueOf(novelInfo.novelId)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealNovelDetailInfoResp$lambda$78(final NovelDetailActivity novelDetailActivity, GetNovelDetailInfoResp getNovelDetailInfoResp, MyRatingBar myRatingBar, float f) {
        if (LoginUtil.INSTANCE.isLogin(novelDetailActivity)) {
            int i = (int) f;
            String commendContent = getNovelDetailInfoResp.getCommendContent();
            long j = getNovelDetailInfoResp.getNovelInfo().novelId;
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            CommentBookDialog commentBookDialog = new CommentBookDialog(novelDetailActivity, i, commendContent, sb.toString(), novelDetailActivity.score, new iIl1il() { // from class: com.novelah.page.novelDetail.NovelDetailActivity$dealNovelDetailInfoResp$5$dialog$1
                @Override // com.novelah.widget.dialog.iIl1il
                public void add(int star) {
                    this.this$0.getMViewModel().getNovelDetailInfo(this.this$0.novelId);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.novelah.widget.dialog.iIl1il
                public void justClose() {
                    ((ActivityBookDetailBinding) this.this$0.getBinding()).f28243LiL1.setStar(this.this$0.score);
                }
            });
            new IL1Iii.C0067IL1Iii(novelDetailActivity).iIi1(commentBookDialog).ILil(commentBookDialog).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat findBaseView$lambda$1$lambda$0(NovelDetailActivity novelDetailActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        v.getLayoutParams().height = (int) (insets2.f23568top + novelDetailActivity.getResources().getDimension(2131165715));
        v.setPadding(0, insets2.f23568top, 0, 0);
        ViewGroup.LayoutParams layoutParams = ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f28234I1.getLayoutParams();
        layoutParams.height = insets2.f23568top + novelDetailActivity.getResources().getDimensionPixelSize(2131165542);
        ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f28234I1.setLayoutParams(layoutParams);
        ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f28250l1Lll.setPadding(insets3.left, 0, insets3.right, insets3.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$12(final NovelDetailActivity novelDetailActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.novelDetail.L11丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(NovelDetailActivity.initView$lambda$12$lambda$9((NovelBean) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(NovelBean.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.novelDetail.LlIl丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.initView$lambda$12$lambda$10(this.f9065ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.novelDetail.IIi丨丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NovelDetailActivity.initView$lambda$12$lambda$11(this.f9046ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$12$lambda$10(final NovelDetailActivity novelDetailActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((NovelBean) objectRef.element).name);
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.bookpic_iv);
        TextView tvBookname = ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10177i1I1I1l;
        Intrinsics.checkNotNullExpressionValue(tvBookname, "tvBookname");
        tvBookname.setVisibility(0);
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((NovelBean) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(((NovelBean) objectRef.element).contractOnlyOne == 1);
        ExposureLayout exposureLayout = (ExposureLayout) onBind.findView(R$id.exposureLayout);
        exposureLayout.setTimeLimit(2000);
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.novelDetail.NovelDetailActivity$initView$2$2$1
            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                EventUtils.INSTANCE.sendEvent("show", "NovelDetail_like_show_" + objectRef.element.novelId, String.valueOf(objectRef.element.novelId), objectRef.element.recommend, novelDetailActivity.novelId.length() == 0 ? 0 : Integer.parseInt(novelDetailActivity.novelId));
                App.INSTANCE.getFireBaseInstance().IL1Iii("NovelDetail_like_show_" + objectRef.element.novelId, new Bundle());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$12$lambda$11(NovelDetailActivity novelDetailActivity, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelBean novelBean = (NovelBean) onClick.getModel();
        novelDetailActivity.backFromGuessULike = true;
        INSTANCE.open(novelDetailActivity, String.valueOf(novelBean.novelId), "NovelDetail_like", novelBean.recommend);
        EventUtils.INSTANCE.sendEvent("click", "NovelDetail_like_click_" + novelBean.novelId, String.valueOf(novelBean.novelId), novelBean.recommend, novelDetailActivity.novelId.length() == 0 ? 0 : Integer.parseInt(novelDetailActivity.novelId));
        App.INSTANCE.getFireBaseInstance().IL1Iii("NovelDetail_like_click_" + novelBean.novelId, new Bundle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$33(final NovelDetailActivity novelDetailActivity, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.novelDetail.iI1i丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(NovelDetailActivity.initView$lambda$33$lambda$13((ArticleCommentResponse) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ArticleCommentResponse.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(ArticleCommentResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(ArticleCommentResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.novelDetail.I1L丨11L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.initView$lambda$33$lambda$32(this.f9044ill, setup, (BindingAdapter.BindingViewHolder) obj);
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
    public static final kotlin.Unit initView$lambda$33$lambda$32(final com.novelah.page.novelDetail.NovelDetailActivity r11, final com.drake.brv.BindingAdapter r12, final com.drake.brv.BindingAdapter.BindingViewHolder r13) {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailActivity.initView$lambda$33$lambda$32(com.novelah.page.novelDetail.NovelDetailActivity, com.drake.brv.BindingAdapter, com.drake.brv.BindingAdapter$BindingViewHolder):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$33$lambda$32$lambda$20(NovelDetailActivity novelDetailActivity, Ref.ObjectRef objectRef, View view) {
        AuthorActivity.INSTANCE.open(novelDetailActivity, String.valueOf(((ArticleCommentResponse) objectRef.element).getAuthonId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$33$lambda$32$lambda$21(NovelDetailActivity novelDetailActivity, Ref.ObjectRef objectRef, View view) {
        AuthorActivity.INSTANCE.open(novelDetailActivity, String.valueOf(((ArticleCommentResponse) objectRef.element).getAuthonId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$33$lambda$32$lambda$27(NovelDetailActivity novelDetailActivity, Ref.ObjectRef objectRef, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (LoginUtil.INSTANCE.isLogin(novelDetailActivity)) {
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
            NovelDetailViewModel mViewModel = novelDetailActivity.getMViewModel();
            String commendId = ((ArticleCommentResponse) objectRef.element).getCommendId();
            Intrinsics.checkNotNullExpressionValue(commendId, "getCommendId(...)");
            String isPick = ((ArticleCommentResponse) objectRef.element).getIsPick();
            Intrinsics.checkNotNullExpressionValue(isPick, "getIsPick(...)");
            mViewModel.zan(commendId, isPick);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$33$lambda$32$lambda$29(BindingAdapter.BindingViewHolder bindingViewHolder, final NovelDetailActivity novelDetailActivity, Ref.ObjectRef objectRef, View view) {
        new IL1Iii.C0067IL1Iii(bindingViewHolder.getContext()).ILil(new BottomDeleteCommentDialog(novelDetailActivity, novelDetailActivity.novelId, ((ArticleCommentResponse) objectRef.element).getCommendId(), new p183lll.IL1Iii() { // from class: com.novelah.page.novelDetail.I1IILIIL
            @Override // p183lll.IL1Iii
            public final void IL1Iii() {
                NovelDetailActivity.initView$lambda$33$lambda$32$lambda$29$lambda$28(this.f27904IL1Iii);
            }
        })).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$33$lambda$32$lambda$31(BindingAdapter.BindingViewHolder bindingViewHolder, NovelDetailActivity novelDetailActivity, Ref.ObjectRef objectRef, View view) {
        GetNovelDetailInfoResp getNovelDetailInfoResp;
        new IL1Iii.C0067IL1Iii(bindingViewHolder.getContext());
        if (LoginUtil.INSTANCE.isLogin(novelDetailActivity) && (getNovelDetailInfoResp = novelDetailActivity.des) != null) {
            ReportAllDialog.Companion companion = ReportAllDialog.INSTANCE;
            String strValueOf = String.valueOf(getNovelDetailInfoResp.getNovelInfo().novelId);
            String commendId = ((ArticleCommentResponse) objectRef.element).getCommendId();
            Intrinsics.checkNotNullExpressionValue(commendId, "getCommendId(...)");
            String commendNickName = ((ArticleCommentResponse) objectRef.element).getCommendNickName();
            Intrinsics.checkNotNullExpressionValue(commendNickName, "getCommendNickName(...)");
            String commendUserId = ((ArticleCommentResponse) objectRef.element).getCommendUserId();
            Intrinsics.checkNotNullExpressionValue(commendUserId, "getCommendUserId(...)");
            companion.open(ReportAllDialog.BOOK_COMMENT_PAGE_REPORT_COMMENT, novelDetailActivity, strValueOf, commendId, commendNickName, commendUserId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$35(NovelDetailActivity novelDetailActivity, View view) {
        if (LoginUtil.INSTANCE.isLogin(novelDetailActivity)) {
            Ll1.m8714IL(novelDetailActivity, novelDetailActivity.novelId, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$37(NovelDetailActivity novelDetailActivity, View view) {
        GetNovelDetailInfoResp getNovelDetailInfoResp;
        String str = novelDetailActivity.novelId;
        if (str == null || str.length() == 0 || Intrinsics.areEqual(novelDetailActivity.novelId, AbstractJsonLexerKt.NULL) || !LoginUtil.INSTANCE.isLogin(novelDetailActivity) || (getNovelDetailInfoResp = novelDetailActivity.des) == null) {
            return;
        }
        ReportAllDialog.Companion companion = ReportAllDialog.INSTANCE;
        String strValueOf = String.valueOf(getNovelDetailInfoResp.getNovelInfo().novelId);
        String name = getNovelDetailInfoResp.getNovelInfo().name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        String strValueOf2 = String.valueOf(getNovelDetailInfoResp.getNovelInfo().authorId);
        String homePageName = getNovelDetailInfoResp.getNovelInfo().homePageName;
        Intrinsics.checkNotNullExpressionValue(homePageName, "homePageName");
        companion.open(novelDetailActivity, ReportAllDialog.NOVEL_DETAIL_REPORT_BOOK_OR_AUTHOR, strValueOf, name, strValueOf2, homePageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$42(NovelDetailActivity novelDetailActivity, View view) {
        GetNovelDetailInfoResp getNovelDetailInfoResp = novelDetailActivity.des;
        if (getNovelDetailInfoResp != null) {
            new IL1Iii.C0067IL1Iii(novelDetailActivity).m2545lLi1LL(false).LlLI1(PopupAnimation.TranslateAlphaFromRight).ILil(new NovelPhotoDialog(novelDetailActivity, getNovelDetailInfoResp.getNovelInfo().originalPhoto)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$43(NovelDetailActivity novelDetailActivity, Object obj) {
        if (TextUtils.isEmpty(H5Activity.INSTANCE.getFrom()) && novelDetailActivity.getIsFront()) {
            new IL1Iii.C0067IL1Iii(novelDetailActivity).iIi1(new ReadActivity.XPOPLifeCallBack()).ILil(new ContinueOrderDialog(novelDetailActivity)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(final NovelDetailActivity novelDetailActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.novelDetail.丨丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(NovelDetailActivity.initView$lambda$8$lambda$2((ShortVideoPlay) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ShortVideoPlay.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.novelDetail.llI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.initView$lambda$8$lambda$7(this.f9105ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$8$lambda$7(NovelDetailActivity novelDetailActivity, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((ShortVideoPlay) objectRef.element).getPlayletName());
        ((TextView) onBind.findView(R$id.tv_bookauthor)).setText(novelDetailActivity.getString(R$string.x_episodes, String.valueOf(((ShortVideoPlay) objectRef.element).getPlayletSum())));
        View viewFindView = onBind.findView(R$id.tv_state_serialization);
        View viewFindView2 = onBind.findView(R$id.tv_state_end);
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_video_cover);
        TagRankView tagRankView = (TagRankView) onBind.findView(R$id.tagView);
        int i = ((ShortVideoPlay) objectRef.element).playletStatus;
        if (i == 1) {
            viewFindView.setVisibility(0);
            viewFindView2.setVisibility(8);
        } else if (i == 2) {
            viewFindView.setVisibility(8);
            viewFindView2.setVisibility(0);
        }
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((ShortVideoPlay) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI(roundImageView);
        tagRankView.setData(((ShortVideoPlay) objectRef.element).getPlayletTagList());
        onBind.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.l丨liiI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelDetailActivity.initView$lambda$8$lambda$7$lambda$6(onBind, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$61$lambda$46(NovelDetailViewModel novelDetailViewModel, NovelDetailActivity novelDetailActivity, GetNovelRelatedPlayletsResp getNovelRelatedPlayletsResp) {
        if (getNovelRelatedPlayletsResp == null || getNovelRelatedPlayletsResp.getList().isEmpty()) {
            ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10187i11i.setVisibility(8);
        } else {
            ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10187i11i.setVisibility(0);
            RecyclerView rvVideo = ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f28238LI11;
            Intrinsics.checkNotNullExpressionValue(rvVideo, "rvVideo");
            RecyclerUtilsKt.setModels(rvVideo, getNovelRelatedPlayletsResp.getList());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$61$lambda$47(NovelDetailActivity novelDetailActivity, Boolean bool) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, String.class).I1I("");
        novelDetailActivity.setAddButtonStatus(true);
        ILLIi.I1I(novelDetailActivity, novelDetailActivity.getResources().getString(R$string.addToMyCollectSuccess));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$61$lambda$48(NovelDetailActivity novelDetailActivity, Boolean bool) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, String.class).I1I("");
        novelDetailActivity.setAddButtonStatus(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$61$lambda$50(NovelDetailActivity novelDetailActivity, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        if (getNovelDetailInfoResp != null) {
            novelDetailActivity.des = getNovelDetailInfoResp;
            novelDetailActivity.dealNovelDetailInfoResp(getNovelDetailInfoResp);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$61$lambda$53(final NovelDetailActivity novelDetailActivity, NovelDetailCommentsResp novelDetailCommentsResp) {
        if (novelDetailCommentsResp != null) {
            if (novelDetailCommentsResp.getCommendList().isEmpty()) {
                RecyclerView rvShuping = ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10169iIl1il;
                Intrinsics.checkNotNullExpressionValue(rvShuping, "rvShuping");
                RecyclerUtilsKt.setModels(rvShuping, null);
                ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10173iiIIi11.setVisibility(8);
                return Unit.INSTANCE;
            }
            RecyclerView rvShuping2 = ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10169iIl1il;
            Intrinsics.checkNotNullExpressionValue(rvShuping2, "rvShuping");
            RecyclerUtilsKt.setModels(rvShuping2, novelDetailCommentsResp.getCommendList());
            ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10171iILilI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.lL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NovelDetailActivity.observe$lambda$61$lambda$53$lambda$52$lambda$51(this.f9104ill, view);
                }
            });
            ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10173iiIIi11.setVisibility(0);
            ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f28253lLIL1.setText(novelDetailActivity.getResources().getString(R$string.book_review_str) + " (" + novelDetailCommentsResp.getCommentCount() + ")");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$61$lambda$53$lambda$52$lambda$51(NovelDetailActivity novelDetailActivity, View view) {
        NovelCommentActivity.Companion companion = NovelCommentActivity.INSTANCE;
        Context applicationContext = novelDetailActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.open(applicationContext, novelDetailActivity.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit observe$lambda$61$lambda$57(com.novelah.page.novelDetail.NovelDetailViewModel r1, com.novelah.page.novelDetail.NovelDetailActivity r2, com.novelah.net.response.GuessLikeResp r3) {
        /*
            java.lang.String r1 = "llGuessULike"
            if (r3 == 0) goto L37
            java.util.List r3 = r3.getGuessLikeList()
            if (r3 == 0) goto L37
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L14
            goto L15
        L14:
            r3 = 0
        L15:
            if (r3 == 0) goto L37
            androidx.databinding.ViewDataBinding r0 = r2.getBinding()
            com.novelah.storyon.databinding.ActivityBookDetailBinding r0 = (com.novelah.storyon.databinding.ActivityBookDetailBinding) r0
            android.widget.LinearLayout r0 = r0.f10175ili11
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = 0
            r0.setVisibility(r1)
            androidx.databinding.ViewDataBinding r1 = r2.getBinding()
            com.novelah.storyon.databinding.ActivityBookDetailBinding r1 = (com.novelah.storyon.databinding.ActivityBookDetailBinding) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.f10188i11LL
            java.lang.String r2 = "rvGuessULike"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            com.drake.brv.utils.RecyclerUtilsKt.setModels(r1, r3)
            goto L47
        L37:
            androidx.databinding.ViewDataBinding r2 = r2.getBinding()
            com.novelah.storyon.databinding.ActivityBookDetailBinding r2 = (com.novelah.storyon.databinding.ActivityBookDetailBinding) r2
            android.widget.LinearLayout r2 = r2.f10175ili11
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            r1 = 8
            r2.setVisibility(r1)
        L47:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailActivity.observe$lambda$61$lambda$57(com.novelah.page.novelDetail.NovelDetailViewModel, com.novelah.page.novelDetail.NovelDetailActivity, com.novelah.net.response.GuessLikeResp):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$61$lambda$58(final NovelDetailActivity novelDetailActivity, PointsConfiguration pointsConfiguration) {
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        companion.setNovelId(novelDetailActivity.novelId);
        companion.setNovelChapterId("");
        companion.setSource(PurchaseConstant.NOVEL_DETAIL_TIP);
        new IL1Iii.C0067IL1Iii(novelDetailActivity).m2545lLi1LL(false).ILil(new GiveRewardDialog(novelDetailActivity, novelDetailActivity.novelId, pointsConfiguration, new GiveRewardDialog.IL() { // from class: com.novelah.page.novelDetail.NovelDetailActivity$observe$1$7$1
            @Override // com.novelah.widget.dialog.reward.GiveRewardDialog.I1I
            public void submit() {
                if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                    return;
                }
                if (this.this$0.score == 5) {
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.Request_Try_Coupon, String.class).I1I("");
                } else if (LoginUtil.INSTANCE.isLogin(this.this$0)) {
                    NovelDetailActivity novelDetailActivity2 = this.this$0;
                    String str = novelDetailActivity2.novelId;
                    final NovelDetailActivity novelDetailActivity3 = this.this$0;
                    CommentBookDialog commentBookDialog = new CommentBookDialog(novelDetailActivity2, 5, "", str, 0, new iIl1il() { // from class: com.novelah.page.novelDetail.NovelDetailActivity$observe$1$7$1$submit$dialog$1
                        @Override // com.novelah.widget.dialog.iIl1il
                        public void add(int star) {
                            novelDetailActivity3.getMViewModel().getNovelDetailInfo(novelDetailActivity3.novelId);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.novelah.widget.dialog.iIl1il
                        public void justClose() {
                            ((ActivityBookDetailBinding) novelDetailActivity3.getBinding()).f28243LiL1.setStar(novelDetailActivity3.score);
                            Bus bus2 = Bus.INSTANCE;
                            p2691lIii.IL1Iii.ILil(BusKeyKt.Request_Try_Coupon, String.class).I1I("");
                        }
                    });
                    new IL1Iii.C0067IL1Iii(this.this$0).iIi1(commentBookDialog).ILil(commentBookDialog).show();
                }
            }
        })).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$61$lambda$60(NovelDetailViewModel novelDetailViewModel, NovelDetailActivity novelDetailActivity, ChapterBean chapterBean) {
        MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp;
        GetNovelDetailInfoResp value;
        List<ChapterBean> chapterList;
        GetNovelDetailInfoResp value2;
        if (chapterBean != null) {
            MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp2 = novelDetailViewModel.getVmNovelDetailInfoResp();
            if (((vmNovelDetailInfoResp2 == null || (value2 = vmNovelDetailInfoResp2.getValue()) == null) ? null : value2.getChapterList()) == null || !((vmNovelDetailInfoResp = novelDetailViewModel.getVmNovelDetailInfoResp()) == null || (value = vmNovelDetailInfoResp.getValue()) == null || (chapterList = value.getChapterList()) == null || !chapterList.isEmpty())) {
                return Unit.INSTANCE;
            }
            GetNovelDetailInfoResp value3 = novelDetailViewModel.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value3);
            com.novelah.util.IiL.ILil().I1I("chapterBeans", value3.getChapterList());
            NovelBean novelBeanI1I = IL.m10291IL().I1I(chapterBean.getNovelId());
            if (novelBeanI1I != null) {
                GetNovelDetailInfoResp value4 = novelDetailViewModel.getVmNovelDetailInfoResp().getValue();
                Intrinsics.checkNotNull(value4);
                value4.getNovelInfo().setLastReadPosition(novelBeanI1I.getLastReadPosition());
            }
            GetNovelDetailInfoResp value5 = novelDetailViewModel.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value5);
            value5.getNovelInfo().setHisttoryChapterNum(chapterBean.getChapterNo());
            GetNovelDetailInfoResp value6 = novelDetailViewModel.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value6);
            value6.getNovelInfo().setHistoryChapterId(chapterBean.getNovelChapterId());
            IL ilM10291IL = IL.m10291IL();
            GetNovelDetailInfoResp value7 = novelDetailViewModel.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value7);
            ilM10291IL.Ilil(value7.getNovelInfo());
            String stringExtra = novelDetailActivity.getIntent().getStringExtra("fromWhere");
            String stringExtra2 = novelDetailActivity.getIntent().getStringExtra(ShareConstants.FEED_SOURCE_PARAM);
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = "";
            }
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = "";
            }
            ReadActivity.Companion companion = ReadActivity.INSTANCE;
            GetNovelDetailInfoResp value8 = novelDetailViewModel.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value8);
            companion.open(novelDetailActivity, value8.getNovelInfo(), stringExtra, stringExtra2);
            novelDetailActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setAddButtonStatus(boolean added) {
        if (added) {
            this.addButtonStatus = 1;
            ((ActivityBookDetailBinding) getBinding()).f10180l.setText(R$string.string_is_addbookshelf);
            ((ActivityBookDetailBinding) getBinding()).f10180l.setTextColor(ContextCompat.getColor(this, 2131100012));
            ((ActivityBookDetailBinding) getBinding()).f10180l.setBackground(ContextCompat.getDrawable(this, 2131231343));
            return;
        }
        this.addButtonStatus = 2;
        ((ActivityBookDetailBinding) getBinding()).f10180l.setText(R$string.string_addBookShelf);
        ((ActivityBookDetailBinding) getBinding()).f10180l.setTextColor(ContextCompat.getColor(this, 2131099875));
        ((ActivityBookDetailBinding) getBinding()).f10180l.setBackground(ContextCompat.getDrawable(this, 2131231341));
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public Class<NovelDetailViewModel> getViewModelClass() {
        return NovelDetailViewModel.class;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        if (!companion.isOpen()) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, companion.getIntent(this, HomeActivity.Tab_Book_City));
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealNovelDetailInfoResp$lambda$75$lambda$66(GetNovelDetailInfoResp getNovelDetailInfoResp, NovelDetailActivity novelDetailActivity, NovelBean novelBean, View view) {
        com.novelah.util.IiL.ILil().I1I("chapterBeans", getNovelDetailInfoResp.getChapterList());
        String historyChapterId = getNovelDetailInfoResp.getHistoryChapterId();
        if (historyChapterId != null) {
            ChapterActivity.INSTANCE.open(novelDetailActivity, Long.parseLong(historyChapterId), novelBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void dealNovelDetailInfoResp$lambda$75$lambda$74(NovelDetailActivity novelDetailActivity, GetNovelDetailInfoResp getNovelDetailInfoResp, View view) {
        NovelBean novelInfo;
        ImageView ivMore = ((ActivityBookDetailBinding) novelDetailActivity.getBinding()).f10181lliiI1;
        Intrinsics.checkNotNullExpressionValue(ivMore, "ivMore");
        if (ivMore.getVisibility() == 0 && (novelInfo = getNovelDetailInfoResp.getNovelInfo()) != null) {
            AuthorActivity.Companion companion = AuthorActivity.INSTANCE;
            int i = novelInfo.authorId;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            companion.open(novelDetailActivity, sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$33$lambda$32$lambda$29$lambda$28(NovelDetailActivity novelDetailActivity) {
        novelDetailActivity.getMViewModel().getNovelDetailInfo(novelDetailActivity.novelId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$38(NovelDetailActivity novelDetailActivity, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            int i = novelDetailActivity.addButtonStatus;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                novelDetailActivity.getMViewModel().addCollect(novelDetailActivity.novelId);
                return;
            }
            novelDetailActivity.getMViewModel().removeCollect(novelDetailActivity.novelId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$39(NovelDetailActivity novelDetailActivity, View view) {
        if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(novelDetailActivity)) {
            novelDetailActivity.getMViewModel().getRewardConfiguration();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$40(NovelDetailActivity novelDetailActivity, View view) {
        if (AbstractC3169il.I1I(view.getId()) || novelDetailActivity.novelId.length() == 0) {
            return;
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Remove_Read_Activity, String.class).I1I(novelDetailActivity.novelId);
        novelDetailActivity.getMViewModel().doReading(novelDetailActivity.novelId, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8$lambda$7$lambda$6(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        ShortVideoPlay shortVideoPlay;
        Context context = bindingViewHolder.getContext();
        if (context != null && (shortVideoPlay = (ShortVideoPlay) objectRef.element) != null && Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, shortVideoPlay.getPlayletId(), false, 4, null);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void findBaseView(boolean isAppearanceLightStatusBars, boolean isJustPaddingBottom) {
        View viewFindViewById = findViewById(R$id.rl_title);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.novelah.page.novelDetail.LLL
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return NovelDetailActivity.findBaseView$lambda$1$lambda$0(this.f27905IL1Iii, view, windowInsetsCompat);
                }
            });
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
            if (insetsController != null) {
                insetsController.setAppearanceLightStatusBars(isAppearanceLightStatusBars);
            }
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        this.novelId = String.valueOf(getIntent().getStringExtra("novelId"));
        boolean booleanExtra = getIntent().getBooleanExtra("isAutoAddToMyCollect", false);
        this.isAutoAddToMyCollect = booleanExtra;
        if (booleanExtra) {
            getMViewModel().addCollect(this.novelId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        p254lL.ILil.Ilil().m16440Ll1(getApplicationContext(), App.INSTANCE.getHandler());
        RecyclerView rvVideo = ((ActivityBookDetailBinding) getBinding()).f28238LI11;
        Intrinsics.checkNotNullExpressionValue(rvVideo, "rvVideo");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rvVideo, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.novelDetail.ILL丨Ii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NovelDetailActivity.initView$lambda$8(this.f9047ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView rvGuessULike = ((ActivityBookDetailBinding) getBinding()).f10188i11LL;
        Intrinsics.checkNotNullExpressionValue(rvGuessULike, "rvGuessULike");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rvGuessULike, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.novelDetail.i1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NovelDetailActivity.initView$lambda$12(this.f9073ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f10188i11LL.setLayoutManager(new GridLayoutManager(this, 3));
        RecyclerView rvShuping = ((ActivityBookDetailBinding) getBinding()).f10169iIl1il;
        Intrinsics.checkNotNullExpressionValue(rvShuping, "rvShuping");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rvShuping, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.novelDetail.ili丨11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NovelDetailActivity.initView$lambda$33(this.f9086ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f10161ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.LI丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9058ill.onBackPressed();
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f28244Liil1L1l.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.novelah.page.novelDetail.NovelDetailActivity.initView.5
            private int toolbarHeight;

            public final int getToolbarHeight() {
                return this.toolbarHeight;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                Intrinsics.checkNotNullParameter(v, "v");
                int iIL1Iii = iIL.I1I.IL1Iii(NovelDetailActivity.this, 180.0f);
                this.toolbarHeight = iIL1Iii;
                if (scrollY <= iIL1Iii) {
                    ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10179lIIiIlL.setBackgroundColor(0);
                    ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10167iI1L1Ll.setTextColor(NovelDetailActivity.this.getResources().getColor(2131101285));
                    ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10190.setImageResource(R$drawable.icon_random_white);
                    ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10159I1L11L.setImageResource(R$drawable.ic_more_new);
                    ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10160IIiI.setImageResource(R$drawable.ic_download_white);
                    ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10167iI1L1Ll.setVisibility(4);
                    ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10168iI1iI.setImageResource(R$drawable.icon_share);
                    return;
                }
                ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10179lIIiIlL.setBackgroundColor(Color.parseColor("#ffffff"));
                ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10167iI1L1Ll.setTextColor(NovelDetailActivity.this.getResources().getColor(2131101221));
                ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10159I1L11L.setImageResource(R$drawable.ic_more_black_new);
                ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10160IIiI.setImageResource(R$drawable.ic_download_black);
                ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10167iI1L1Ll.setVisibility(0);
                ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10190.setImageResource(R$drawable.back);
                ((ActivityBookDetailBinding) NovelDetailActivity.this.getBinding()).f10168iI1iI.setImageResource(R$drawable.icon_share_black);
            }

            public final void setToolbarHeight(int i) {
                this.toolbarHeight = i;
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f10162I.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.iI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelDetailActivity.initView$lambda$35(this.f9074ill, view);
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f10164LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.LlLiL丨L丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelDetailActivity.initView$lambda$37(this.f9066ill, view);
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f10180l.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.I丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelDetailActivity.initView$lambda$38(this.f9049ill, view);
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f28249ill1LI1l.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.iiIIi丨11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelDetailActivity.initView$lambda$39(this.f9085ill, view);
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f10185ILI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.iI丨Li丨lI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelDetailActivity.initView$lambda$40(this.f9084ill, view);
            }
        });
        ((ActivityBookDetailBinding) getBinding()).f10165LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.丨i1丨1i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NovelDetailActivity.initView$lambda$42(this.f9116ill, view);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Show_Order_Continue_Dialog).mo15763IL(this, new Observer() { // from class: com.novelah.page.novelDetail.iIilII1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NovelDetailActivity.initView$lambda$43(this.f27907IL1Iii, obj);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        final NovelDetailViewModel mViewModel = getMViewModel();
        mViewModel.getVmGetNovelRelatedPlayletsResp().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.ill1LI1l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$46(mViewModel, this, (GetNovelRelatedPlayletsResp) obj);
            }
        }));
        mViewModel.getVmAddCollectSuccess().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.lIIiIlL丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$47(this.f9097ill, (Boolean) obj);
            }
        }));
        mViewModel.getVmRemoveCollectSuccess().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.丨i1丨1丨LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$48(this.f9117ill, (Boolean) obj);
            }
        }));
        mViewModel.getVmNovelDetailInfoResp().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.iIl1il丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$50(this.f9078ill, (GetNovelDetailInfoResp) obj);
            }
        }));
        mViewModel.getVmCommentsResp().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.lI丨II
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$53(this.f9099ill, (NovelDetailCommentsResp) obj);
            }
        }));
        mViewModel.getVmGuessLikeResp().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.LL1IL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$57(mViewModel, this, (GuessLikeResp) obj);
            }
        }));
        mViewModel.getVmPointsConfiguration().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.L11丨丨丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$58(this.f9054ill, (PointsConfiguration) obj);
            }
        }));
        mViewModel.getVmChapterBean().observe(this, new NovelDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.novelDetail.丨丨LLlI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NovelDetailActivity.observe$lambda$61$lambda$60(mViewModel, this, (ChapterBean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.AFTER_REPORT_REFRESH_DATA, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.novelDetail.NovelDetailActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.getMViewModel().initConfigIfNotExist();
                if (this.this$0.backFromGuessULike) {
                    this.this$0.backFromGuessULike = false;
                } else {
                    this.this$0.getMViewModel().getNovelDetailInfo(this.this$0.novelId);
                }
            }
        });
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getMViewModel().initConfigIfNotExist();
        if (this.backFromGuessULike) {
            this.backFromGuessULike = false;
        } else {
            getMViewModel().getNovelDetailInfo(this.novelId);
        }
    }
}
