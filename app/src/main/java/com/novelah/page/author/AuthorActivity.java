package com.novelah.page.author;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.bumptech.glide.L11I;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.busEvent.FollowAuthorEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.Author;
import com.novelah.net.response.AuthorContent;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.Content;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityAuthorLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EasyBlur;
import com.novelah.util.EventUtils;
import com.novelah.util.LoginUtil;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.dialog.ReportAllDialog;
import com.novelah.widget.expandText.ExpandTextView;
import com.safedk.android.utils.Logger;
import i1.lLi1LL;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0015J\b\u0010\u0014\u001a\u00020\u000fH\u0014J\b\u0010\u0015\u001a\u00020\u000fH\u0014J\b\u0010\u0016\u001a\u00020\u000fH\u0014J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/novelah/page/author/AuthorActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/author/AuthorVM;", "Lcom/novelah/storyon/databinding/ActivityAuthorLayoutBinding;", "<init>", "()V", "authorContent", "Lcom/novelah/net/response/AuthorContent;", "authorId", "", EventUtils.AUTHOR, "Lcom/novelah/net/response/Author;", "getLayoutRes", "", "findBaseView", "", "isAppearanceLightStatusBars", "", "isJustPaddingBottom", "initView", "initData", "onResume", "observe", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthorActivity extends BaseViewModelActivity<AuthorVM, ActivityAuthorLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Author author;
    private AuthorContent authorContent;
    private String authorId;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\f"}, d2 = {"Lcom/novelah/page/author/AuthorActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "authorId", "", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final Intent getIntent(Context context, String authorId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AuthorActivity.class);
            intent.putExtra("authorId", authorId);
            return intent;
        }

        public final void open(Context context, String authorId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AuthorActivity.class);
            intent.putExtra("authorId", authorId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit observe$lambda$26$lambda$21(com.novelah.page.author.AuthorActivity r5, com.novelah.net.response.AuthorContent r6) {
        /*
            r0 = 1
            r5.authorContent = r6
            r1 = 0
            if (r6 == 0) goto L98
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.util.List r6 = r6.getNovelList()
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L98
            androidx.databinding.ViewDataBinding r6 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityAuthorLayoutBinding r6 = (com.novelah.storyon.databinding.ActivityAuthorLayoutBinding) r6
            android.widget.RelativeLayout r6 = r6.f10147iI1iI
            r6.setVisibility(r1)
            androidx.databinding.ViewDataBinding r6 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityAuthorLayoutBinding r6 = (com.novelah.storyon.databinding.ActivityAuthorLayoutBinding) r6
            android.widget.TextView r6 = r6.f28226L1iI1
            r6.setVisibility(r1)
            androidx.databinding.ViewDataBinding r6 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityAuthorLayoutBinding r6 = (com.novelah.storyon.databinding.ActivityAuthorLayoutBinding) r6
            android.widget.TextView r6 = r6.f28226L1iI1
            com.novelah.net.response.AuthorContent r2 = r5.authorContent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.util.List r2 = r2.getNovelList()
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[r0]
            r3[r1] = r2
            r2 = 2131953620(0x7f1307d4, float:1.9543716E38)
            java.lang.String r2 = r5.getString(r2, r3)
            r6.setText(r2)
            com.novelah.net.response.AuthorContent r6 = r5.authorContent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.util.List r6 = r6.getNovelList()
            java.util.Iterator r6 = r6.iterator()
        L5f:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L7f
            java.lang.Object r2 = r6.next()
            com.novelah.net.response.Content r2 = (com.novelah.net.response.Content) r2
            java.lang.String r3 = r2.getNovelChapterId()
            java.lang.String r4 = "0"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r3 == 0) goto L7b
            r2.setType(r1)
            goto L5f
        L7b:
            r2.setType(r0)
            goto L5f
        L7f:
            androidx.databinding.ViewDataBinding r6 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityAuthorLayoutBinding r6 = (com.novelah.storyon.databinding.ActivityAuthorLayoutBinding) r6
            if (r6 == 0) goto Lb0
            androidx.recyclerview.widget.RecyclerView r6 = r6.f28228i1
            if (r6 == 0) goto Lb0
            com.novelah.net.response.AuthorContent r5 = r5.authorContent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.util.List r5 = r5.getNovelList()
            com.drake.brv.utils.RecyclerUtilsKt.setModels(r6, r5)
            goto Lb0
        L98:
            androidx.databinding.ViewDataBinding r6 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityAuthorLayoutBinding r6 = (com.novelah.storyon.databinding.ActivityAuthorLayoutBinding) r6
            android.widget.RelativeLayout r6 = r6.f10144LIl
            r6.setVisibility(r1)
            androidx.databinding.ViewDataBinding r5 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityAuthorLayoutBinding r5 = (com.novelah.storyon.databinding.ActivityAuthorLayoutBinding) r5
            android.widget.LinearLayout r5 = r5.f28227LLL
            r6 = 8
            r5.setVisibility(r6)
        Lb0:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.author.AuthorActivity.observe$lambda$26$lambda$21(com.novelah.page.author.AuthorActivity, com.novelah.net.response.AuthorContent):kotlin.Unit");
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_author_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat findBaseView$lambda$1$lambda$0(AuthorActivity authorActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        layoutParams.height = (int) (insets2.f23568top + authorActivity.getResources().getDimension(2131165715));
        v.setLayoutParams(layoutParams);
        v.setPadding(0, insets2.f23568top, 0, 0);
        ViewGroup.LayoutParams layoutParams2 = ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10147iI1iI.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(0, insets2.f23568top + authorActivity.getResources().getDimensionPixelSize(2131165739), 0, 0);
        ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10151ill.setPadding(insets3.left, 0, insets3.right, insets3.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$11(final AuthorActivity authorActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        Function2 function2 = new Function2() { // from class: com.novelah.page.author.iI丨LLL1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AuthorActivity.initView$lambda$11$lambda$2((Content) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(Content.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(Content.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(Content.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.author.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorActivity.initView$lambda$11$lambda$10(this.f8531ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$11$lambda$10(final AuthorActivity authorActivity, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        switch (onBind.getItemViewType()) {
            case R$layout.view_item_author_content /* 2131559293 */:
                ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((Content) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) onBind.findView(R$id.iv_img));
                ((RoundImageView) onBind.findView(R$id.iv_img)).m8599iILLL1(((Content) objectRef.element).getContractOnlyOne() == 1);
                ((TextView) onBind.findView(R$id.tv_book_name)).setText(((Content) objectRef.element).getNovelName());
                ((TextView) onBind.findView(R$id.tv_book_summary)).setText(((Content) objectRef.element).getSummary());
                ((TextView) onBind.findView(R$id.tv_book_comment)).setText(onBind.getContext().getString(R$string.book_review, Integer.valueOf(((Content) objectRef.element).getCommentNum())));
                ((TextView) onBind.findView(R$id.tv_book_score)).setText(((Content) objectRef.element).getScoreAvg() + (Intrinsics.areEqual(MainConstant.zh_CN, AppUtils.INSTANCE.getAppLanguage()) ? " 分" : ""));
                onBind.findView(R$id.tv_book_score).setVisibility(!Intrinsics.areEqual("0", ((Content) objectRef.element).getScoreAvg()) ? 0 : 8);
                onBind.findView(R$id.tv_book_comment).setVisibility(((Content) objectRef.element).getCommentNum() != 0 ? 0 : 8);
                View viewFindView = onBind.findView(R$id.tv_book_comment);
                if (((Content) objectRef.element).getCommentNum() == 0 && Intrinsics.areEqual("0", ((Content) objectRef.element).getScoreAvg())) {
                    z = false;
                }
                viewFindView.setVisibility(z ? 0 : 8);
                onBind.findView(R$id.rl_author).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.L丨1丨1丨I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AuthorActivity.initView$lambda$11$lambda$10$lambda$3(onBind, objectRef, view);
                    }
                });
                onBind.findView(R$id.iv_item_top_more).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.丨il
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AuthorActivity.initView$lambda$11$lambda$10$lambda$5(this.f8542ill, objectRef, view);
                    }
                });
                break;
            case R$layout.view_item_author_content_read /* 2131559294 */:
                IiL iiL = (IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((Content) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default);
                View viewFindView2 = onBind.findView(R$id.iv_img);
                Intrinsics.checkNotNull(viewFindView2, "null cannot be cast to non-null type com.novelah.widget.RoundImageView");
                iiL.m4194iLI((RoundImageView) viewFindView2);
                View viewFindView3 = onBind.findView(R$id.iv_img);
                Intrinsics.checkNotNull(viewFindView3, "null cannot be cast to non-null type com.novelah.widget.RoundImageView");
                ((RoundImageView) viewFindView3).m8599iILLL1(((Content) objectRef.element).getContractOnlyOne() == 1);
                ((TextView) onBind.findView(R$id.tv_book_name)).setText(((Content) objectRef.element).getNovelName());
                ((TextView) onBind.findView(R$id.tv_book_summary)).setText(((Content) objectRef.element).getChapterTitle());
                ((TextView) onBind.findView(R$id.tv_book_comment)).setText(onBind.getContext().getString(R$string.book_review, Integer.valueOf(((Content) objectRef.element).getCommentNum())));
                onBind.findView(R$id.tv_book_comment).setVisibility(((Content) objectRef.element).getCommentNum() != 0 ? 0 : 8);
                onBind.findView(R$id.tv_book_comment).setVisibility(((Content) objectRef.element).getCommentNum() != 0 || !Intrinsics.areEqual("0", ((Content) objectRef.element).getScoreAvg()) ? 0 : 8);
                ((TextView) onBind.findView(R$id.tv_book_score)).setText(((Content) objectRef.element).getScoreAvg() + (Intrinsics.areEqual(MainConstant.zh_CN, AppUtils.INSTANCE.getAppLanguage()) ? " 分" : ""));
                onBind.findView(R$id.tv_book_read).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.ILL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AuthorActivity.initView$lambda$11$lambda$10$lambda$6(this.f8525ill, objectRef, view);
                    }
                });
                onBind.findView(R$id.tv_book_score).setVisibility(!Intrinsics.areEqual("0", ((Content) objectRef.element).getScoreAvg()) ? 0 : 8);
                onBind.findView(R$id.tv_book_read).setVisibility(((Content) objectRef.element).getCommentNum() != 0 ? 0 : 8);
                onBind.findView(R$id.rl_author).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.Ll丨1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AuthorActivity.initView$lambda$11$lambda$10$lambda$7(onBind, objectRef, view);
                    }
                });
                onBind.findView(R$id.iv_item_top_more).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.lIi丨I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AuthorActivity.initView$lambda$11$lambda$10$lambda$9(this.f8538ill, objectRef, view);
                    }
                });
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11$lambda$10$lambda$3(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        NovelDetailActivity.INSTANCE.open(bindingViewHolder.getContext(), String.valueOf(((Content) objectRef.element).getNovelId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11$lambda$10$lambda$5(AuthorActivity authorActivity, Ref.ObjectRef objectRef, View view) {
        Author author;
        if (!LoginUtil.INSTANCE.isLogin(authorActivity) || (author = authorActivity.author) == null) {
            return;
        }
        ReportAllDialog.INSTANCE.open(authorActivity, ReportAllDialog.AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR_ITEM, String.valueOf(((Content) objectRef.element).getNovelId()), ((Content) objectRef.element).getNovelName(), String.valueOf(author.getAuthonId()), TextUtils.isEmpty(author.getHomePageName()) ? author.getPenName() : author.getHomePageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11$lambda$10$lambda$7(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        NovelDetailActivity.INSTANCE.open(bindingViewHolder.getContext(), String.valueOf(((Content) objectRef.element).getNovelId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11$lambda$10$lambda$9(AuthorActivity authorActivity, Ref.ObjectRef objectRef, View view) {
        Author author;
        if (!LoginUtil.INSTANCE.isLogin(authorActivity) || (author = authorActivity.author) == null) {
            return;
        }
        ReportAllDialog.INSTANCE.open(authorActivity, ReportAllDialog.AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR_ITEM, String.valueOf(((Content) objectRef.element).getNovelId()), ((Content) objectRef.element).getNovelName(), String.valueOf(author.getAuthonId()), TextUtils.isEmpty(author.getHomePageName()) ? author.getPenName() : author.getHomePageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$11$lambda$2(Content addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return addType.getType() == 0 ? R$layout.view_item_author_content : R$layout.view_item_author_content_read;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$14(AuthorActivity authorActivity, View view) {
        if (authorActivity.author == null || AbstractC3169il.I1I(view.getId()) || !LoginUtil.INSTANCE.isLogin(authorActivity)) {
            return;
        }
        Author author = authorActivity.author;
        Intrinsics.checkNotNull(author);
        int i = author.isFans() == 0 ? 1 : 0;
        Author author2 = authorActivity.author;
        Intrinsics.checkNotNull(author2);
        author2.setFans(i);
        Bus bus = Bus.INSTANCE;
        Author author3 = authorActivity.author;
        Integer numValueOf = author3 != null ? Integer.valueOf(author3.getAuthonId()) : null;
        Author author4 = authorActivity.author;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).I1I(new FollowAuthorEvent(numValueOf, author4 != null && author4.isFans() == 1));
        String str = authorActivity.authorId;
        if (str != null) {
            authorActivity.getMViewModel().followAuthor(Integer.parseInt(str), i);
            Author author5 = authorActivity.author;
            Intrinsics.checkNotNull(author5);
            if (author5.isFans() == 0) {
                ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f28229iI.setBackgroundResource(R$drawable.bg_follow);
                ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10149iiIIi11.setText(R$string.follow);
                Author author6 = authorActivity.author;
                Intrinsics.checkNotNull(author6);
                Author author7 = authorActivity.author;
                Intrinsics.checkNotNull(author7);
                author6.setFansNum(author7.getFansNum() - 1);
                ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10155.setVisibility(0);
            } else {
                ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f28229iI.setBackgroundResource(R$drawable.bg_followed);
                ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10149iiIIi11.setText(R$string.followed);
                Author author8 = authorActivity.author;
                Intrinsics.checkNotNull(author8);
                Author author9 = authorActivity.author;
                Intrinsics.checkNotNull(author9);
                author8.setFansNum(author9.getFansNum() + 1);
                ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10155.setVisibility(8);
            }
            TextView textView = ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10148iILilI;
            Author author10 = authorActivity.author;
            Intrinsics.checkNotNull(author10);
            int fansNum = author10.getFansNum();
            StringBuilder sb = new StringBuilder();
            sb.append(fansNum);
            textView.setText(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$16(AuthorActivity authorActivity, View view) {
        Author author;
        if (!LoginUtil.INSTANCE.isLogin(authorActivity) || (author = authorActivity.author) == null) {
            return;
        }
        ReportAllDialog.INSTANCE.open(authorActivity, ReportAllDialog.AUTHOR_PAGE_REPORT_BOOK_OR_AUTHOR, "", "", String.valueOf(author.getAuthonId()), TextUtils.isEmpty(author.getHomePageName()) ? author.getPenName() : author.getHomePageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$26$lambda$20(final AuthorActivity authorActivity, Author author) {
        authorActivity.author = author;
        if (author == null) {
            return Unit.INSTANCE;
        }
        ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10147iI1iI.setVisibility(0);
        TextView textView = ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f28224I1;
        Author author2 = authorActivity.author;
        textView.setText(author2 != null ? author2.getHomePageName() : null);
        ExpandTextView expandTextView = ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f28232lL;
        Author author3 = authorActivity.author;
        expandTextView.Ilil(author3 != null ? author3.getHomePageIntro() : null);
        TextView textView2 = ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10148iILilI;
        Author author4 = authorActivity.author;
        Integer numValueOf = author4 != null ? Integer.valueOf(author4.getFansNum()) : null;
        StringBuilder sb = new StringBuilder();
        sb.append(numValueOf);
        textView2.setText(sb.toString());
        L11I l11iLlliI = com.bumptech.glide.ILil.llliI(authorActivity);
        Author author5 = authorActivity.author;
        IiL iiLM4203ILl = l11iLlliI.m4203ILl(author5 != null ? author5.getPhoto() : null);
        Author author6 = authorActivity.author;
        ((IiL) ((IiL) iiLM4203ILl.m4202l1L(author6 != null ? author6.getPhoto() : null).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4195IL1iLI(new iIilII1.I1I() { // from class: com.novelah.page.author.AuthorActivity$observe$2$1$1
            @Override // iIilII1.ILL
            public void onLoadCleared(Drawable placeholder) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // iIilII1.ILL
            public void onResourceReady(Drawable resource, lLi1LL transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                if (resource instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) resource).getBitmap();
                    ((ActivityAuthorLayoutBinding) this.this$0.getBinding()).f10143L11.setImageBitmap(bitmap);
                    Bitmap bitmapILil = EasyBlur.m8514IiL(this.this$0).IL1Iii(bitmap).Ilil(10).m8517iILLL1(9).m8516IL(EasyBlur.BlurPolicy.RS_BLUR).ILil();
                    Intrinsics.checkNotNullExpressionValue(bitmapILil, "blur(...)");
                    ((ActivityAuthorLayoutBinding) this.this$0.getBinding()).f10142I.setBackground(new BitmapDrawable(bitmapILil));
                }
            }
        });
        Author author7 = authorActivity.author;
        if (author7 == null || author7.isFans() != 0) {
            ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f28229iI.setBackgroundResource(R$drawable.bg_followed);
            ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10149iiIIi11.setText(R$string.followed);
            ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10155.setVisibility(8);
        } else {
            ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f28229iI.setBackgroundResource(R$drawable.bg_follow);
            ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10149iiIIi11.setText(R$string.follow);
            ((ActivityAuthorLayoutBinding) authorActivity.getBinding()).f10155.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$26$lambda$24(AuthorVM authorVM, AuthorActivity authorActivity, ChapterBean chapterBean) {
        GetNovelDetailInfoResp value;
        if (chapterBean != null && (value = authorVM.getVmNovelDetailInfoResp().getValue()) != null) {
            ReadActivity.INSTANCE.open(authorActivity, value.getNovelInfo());
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public Class<AuthorVM> getViewModelClass() {
        return AuthorVM.class;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.AFTER_REPORT_REFRESH_DATA, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.author.AuthorActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                String str = this.this$0.authorId;
                if (str != null) {
                    this.this$0.getMViewModel().getAuthonHomePageInfo(str);
                    this.this$0.getMViewModel().getAuthonNovelList(str);
                }
            }
        });
        final AuthorVM mViewModel = getMViewModel();
        mViewModel.getVmAuthorResp().observe(this, new AuthorActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.author.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorActivity.observe$lambda$26$lambda$20(this.f8527ill, (Author) obj);
            }
        }));
        mViewModel.getVmAuthorContentResp().observe(this, new AuthorActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.author.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorActivity.observe$lambda$26$lambda$21(this.f8524ill, (AuthorContent) obj);
            }
        }));
        mViewModel.getVmChapterBean().observe(this, new AuthorActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.author.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorActivity.observe$lambda$26$lambda$24(mViewModel, this, (ChapterBean) obj);
            }
        }));
        mViewModel.getVmNovelDetailInfoResp().observe(this, new AuthorActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.author.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorActivity.observe$lambda$26$lambda$25(this.f8541ill, (GetNovelDetailInfoResp) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11$lambda$10$lambda$6(AuthorActivity authorActivity, Ref.ObjectRef objectRef, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        authorActivity.getMViewModel().getNovelDetailInfo(String.valueOf(((Content) objectRef.element).getNovelId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$26$lambda$25(AuthorActivity authorActivity, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        authorActivity.getMViewModel().doReading(String.valueOf(getNovelDetailInfoResp.getNovelInfo().novelId), "");
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void findBaseView(boolean isAppearanceLightStatusBars, boolean isJustPaddingBottom) {
        View viewFindViewById = findViewById(R$id.rl_title);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.novelah.page.author.IL1Iii
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return AuthorActivity.findBaseView$lambda$1$lambda$0(this.f27836IL1Iii, view, windowInsetsCompat);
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
        String stringExtra = getIntent().getStringExtra("authorId");
        this.authorId = stringExtra;
        if (stringExtra != null && stringExtra.length() != 0) {
            return;
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        RecyclerView recyclerView = ((ActivityAuthorLayoutBinding) getBinding()).f28228i1;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.author.IL丨丨l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthorActivity.initView$lambda$11(this.f8528ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityAuthorLayoutBinding) getBinding()).f28228i1.setLayoutManager(new LinearLayoutManager(this));
        ((ActivityAuthorLayoutBinding) getBinding()).f10145LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.Lil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8532ill.finish();
            }
        });
        ((ActivityAuthorLayoutBinding) getBinding()).f28229iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.LlLI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthorActivity.initView$lambda$14(this.f8533ill, view);
            }
        });
        ((ActivityAuthorLayoutBinding) getBinding()).f28230iIilII1.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.novelah.page.author.AuthorActivity.initView.4
            private float toolbarHeight;

            public final float getToolbarHeight() {
                return this.toolbarHeight;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                Intrinsics.checkNotNullParameter(v, "v");
                try {
                    float bottom = ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f10146LlLiLL.getBottom();
                    this.toolbarHeight = bottom;
                    if (scrollY <= bottom) {
                        ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f10146LlLiLL.setBackgroundColor(0);
                        ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f28231l1Lll.setTextColor(ContextCompat.getColor(AuthorActivity.this, 2131101285));
                        ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f10145LlIl.setImageResource(R$drawable.icon_random_white);
                        ImageView imageView = ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f10152lliiI1;
                        if (imageView != null) {
                            imageView.setImageResource(R$drawable.ic_more_new);
                            return;
                        }
                        return;
                    }
                    ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f10146LlLiLL.setBackgroundColor(Color.parseColor("#ffffff"));
                    ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f28231l1Lll.setTextColor(ContextCompat.getColor(AuthorActivity.this, 2131101221));
                    ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f10145LlIl.setImageResource(R$drawable.back);
                    ImageView imageView2 = ((ActivityAuthorLayoutBinding) AuthorActivity.this.getBinding()).f10152lliiI1;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R$drawable.ic_more_black_new);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            public final void setToolbarHeight(float f) {
                this.toolbarHeight = f;
            }
        });
        ((ActivityAuthorLayoutBinding) getBinding()).f10141ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.author.ll丨L1ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthorActivity.initView$lambda$16(this.f8540ill, view);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        String str = this.authorId;
        if (str != null) {
            getMViewModel().getAuthonHomePageInfo(str);
            getMViewModel().getAuthonNovelList(str);
        }
    }
}
