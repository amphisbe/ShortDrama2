package com.novelah.page.read.commentAndErrorDialog;

import LlIILI.IL1Iii;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.base.DataState;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelParagraphCommentListResp;
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
import com.novelah.net.response.Paragraph;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.errorRewarded.ErrorRewardedActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$mipmap;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentParagraphRecommendBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.dialog.ReportAllDialog;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 &2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020%H\u0014R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0018\u00010\u0010R\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ParagraphCommentFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/read/commentAndErrorDialog/ParagraphCommentViewModel;", "Lcom/novelah/storyon/databinding/FragmentParagraphRecommendBinding;", "<init>", "()V", "getLayoutRes", "", "mIndex", "mChapterBean", "Lcom/novelah/net/response/ChapterBean;", "mParagraph", "Lcom/novelah/net/response/Paragraph;", "openCommentParagraphDialog", "", "forbiddenInfo", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp$ForbiddenInfo;", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp;", "hotCommentId", "", "pageIndex", "pageSize", "initView", "", "setCommentContent", "toSetSendColor", "lazyInitData", "toOpenCommentParagraphDialog", "sendComment", "changeTheme", "isNight", "observe", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParagraphCommentFragment extends BaseRecyclerViewModelFragment<ParagraphCommentViewModel, FragmentParagraphRecommendBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo;
    private ChapterBean mChapterBean;
    private Paragraph mParagraph;
    private boolean openCommentParagraphDialog;
    private int mIndex = -1;
    private String hotCommentId = "";
    private int pageIndex = 1;
    private final int pageSize = 10;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0018\u00010\rR\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ParagraphCommentFragment$Companion;", "", "<init>", "()V", "getInstance", "Lcom/novelah/page/read/commentAndErrorDialog/ParagraphCommentFragment;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", ErrorRewardedActivity.CHAPTERBEAN, "Lcom/novelah/net/response/ChapterBean;", "openCommentParagraphDialog", "", "forbiddenInfo", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp$ForbiddenInfo;", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp;", "hotCommentId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ParagraphCommentFragment getInstance(int index, ChapterBean chapterBean, boolean openCommentParagraphDialog, GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo, String hotCommentId) {
            Intrinsics.checkNotNullParameter(chapterBean, "chapterBean");
            Bundle bundle = new Bundle();
            bundle.putInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, index);
            bundle.putSerializable(ErrorRewardedActivity.CHAPTERBEAN, chapterBean);
            bundle.putBoolean("openCommentParagraphDialog", openCommentParagraphDialog);
            bundle.putSerializable("forbiddenInfo", forbiddenInfo);
            bundle.putString("hotCommentId", hotCommentId);
            ParagraphCommentFragment paragraphCommentFragment = new ParagraphCommentFragment();
            paragraphCommentFragment.setArguments(bundle);
            return paragraphCommentFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$11$lambda$4(GetNovelParagraphCommentListResp.ListInfo addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_paragraph_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$11$lambda$5(String addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_para_title;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_paragraph_recommend;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(ParagraphCommentFragment paragraphCommentFragment, PageRefreshLayout onRefresh) {
        ChapterBean chapterBean;
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        paragraphCommentFragment.pageIndex = 1;
        if (paragraphCommentFragment.mParagraph != null && (chapterBean = paragraphCommentFragment.mChapterBean) != null) {
            ParagraphCommentViewModel paragraphCommentViewModel = (ParagraphCommentViewModel) paragraphCommentFragment.getMViewModel();
            long novelId = chapterBean.getNovelId();
            long novelChapterId = chapterBean.getNovelChapterId();
            Paragraph paragraph = paragraphCommentFragment.mParagraph;
            paragraphCommentViewModel.initData(novelId, novelChapterId, String.valueOf(paragraph != null ? Integer.valueOf(paragraph.getParagraphId()) : null), paragraphCommentFragment.pageIndex, paragraphCommentFragment.pageSize, paragraphCommentFragment.hotCommentId);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$11(final ParagraphCommentFragment paragraphCommentFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.iI1i丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ParagraphCommentFragment.initView$lambda$11$lambda$4((GetNovelParagraphCommentListResp.ListInfo) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(GetNovelParagraphCommentListResp.ListInfo.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(GetNovelParagraphCommentListResp.ListInfo.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(GetNovelParagraphCommentListResp.ListInfo.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        Function2 function22 = new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.l1IIi1丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ParagraphCommentFragment.initView$lambda$11$lambda$5((String) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(String.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(String.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function22, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(String.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function22, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.L丨1l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParagraphCommentFragment.initView$lambda$11$lambda$10(this.f9408ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$11$lambda$10(final ParagraphCommentFragment paragraphCommentFragment, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        switch (onBind.getItemViewType()) {
            case R$layout.item_para_title /* 2131558755 */:
                TextView textView = (TextView) onBind.findView(R$id.tv_title);
                if (ReadSettingUtil.INSTANCE.isDay()) {
                    textView.setTextColor(onBind.getContext().getResources().getColor(R$color.color333333));
                } else {
                    textView.setTextColor(onBind.getContext().getResources().getColor(2131099924));
                }
                if (!Intrinsics.areEqual(onBind.getModel(), "hotComment")) {
                    textView.setText(paragraphCommentFragment.getString(R$string.all_comments));
                } else {
                    textView.setText(paragraphCommentFragment.getString(R$string.dialog_hot_comment));
                }
                break;
            case R$layout.item_paragraph_comment_layout /* 2131558756 */:
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = onBind.getModel();
                RelativeLayout relativeLayout = (RelativeLayout) onBind.findView(R$id.rl_root);
                TextView textView2 = (TextView) onBind.findView(R$id.tv_comment_nickname);
                TextView textView3 = (TextView) onBind.findView(R$id.tv_comment_content);
                TextView textView4 = (TextView) onBind.findView(2131364437);
                TextView textView5 = (TextView) onBind.findView(R$id.tv_goodCount);
                ImageView imageView = (ImageView) onBind.findView(R$id.iv_comment_praise);
                ImageView imageView2 = (ImageView) onBind.findView(R$id.iv_comment_report_or_delete);
                View viewFindView = onBind.findView(R$id.v_comment_bottom_line);
                CircleImageView circleImageView = (CircleImageView) onBind.findView(R$id.civ_comment_pic);
                LinearLayout linearLayout = (LinearLayout) onBind.findView(R$id.ll_give_a_like);
                textView2.setText(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommendNickName());
                textView3.setText(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommentContent());
                textView4.setText(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommentTime());
                int zanNum = ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getZanNum();
                StringBuilder sb = new StringBuilder();
                sb.append(zanNum);
                textView5.setText(sb.toString());
                textView5.setVisibility(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getZanNum() > 0 ? 0 : 8);
                ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
                if (readSettingUtil.isDay()) {
                    relativeLayout.setBackgroundColor(onBind.getContext().getResources().getColor(2131101285));
                    textView2.setTextColor(onBind.getContext().getResources().getColor(2131099907));
                    textView3.setTextColor(onBind.getContext().getResources().getColor(R$color.color333333));
                    textView4.setTextColor(onBind.getContext().getResources().getColor(2131099822));
                    viewFindView.setBackgroundColor(onBind.getContext().getResources().getColor(2131100024));
                    ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).commentPic).Lil(2131231472)).m139951(2131231472)).m4194iLI(circleImageView);
                } else {
                    relativeLayout.setBackgroundColor(onBind.getContext().getResources().getColor(2131099889));
                    textView2.setTextColor(onBind.getContext().getResources().getColor(2131099907));
                    textView3.setTextColor(onBind.getContext().getResources().getColor(2131099924));
                    textView4.setTextColor(onBind.getContext().getResources().getColor(2131099899));
                    viewFindView.setBackgroundColor(onBind.getContext().getResources().getColor(R$color.color333333));
                    ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).commentPic).Lil(R$drawable.default_photo_night)).m139951(R$drawable.default_photo_night)).m4194iLI(circleImageView);
                }
                if (TextUtils.isEmpty(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommentUserSex())) {
                    textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                } else if (Intrinsics.areEqual("1", ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommentUserSex())) {
                    textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(onBind.getContext(), R$drawable.icon_man_small), (Drawable) null);
                } else if (Intrinsics.areEqual("2", ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommentUserSex())) {
                    textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(onBind.getContext(), R$drawable.icon_woman_small), (Drawable) null);
                } else {
                    textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                if (((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getIsZan()) {
                    textView5.setTextColor(readSettingUtil.isDay() ? onBind.getContext().getResources().getColor(2131099875) : onBind.getContext().getResources().getColor(2131099877));
                    imageView.setImageResource(readSettingUtil.isDay() ? R$mipmap.icon_givealike : R$mipmap.icon_givealike_night);
                } else {
                    textView5.setTextColor(onBind.getContext().getResources().getColor(2131100012));
                    imageView.setImageResource(R$mipmap.icon_dis_givealike);
                }
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.丨iI丨丨LLl
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ParagraphCommentFragment.initView$lambda$11$lambda$10$lambda$7(onBind, objectRef, paragraphCommentFragment, view);
                    }
                });
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.I丨Ii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ParagraphCommentFragment.initView$lambda$11$lambda$10$lambda$9(onBind, objectRef, paragraphCommentFragment, view);
                    }
                });
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11$lambda$10$lambda$7(BindingAdapter.BindingViewHolder bindingViewHolder, final Ref.ObjectRef objectRef, final ParagraphCommentFragment paragraphCommentFragment, View view) {
        if (LoginUtil.INSTANCE.isLogin(bindingViewHolder.getContext())) {
            if (((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommentUserId() != null && Intrinsics.areEqual(com.example.mvvm.utils.Lil.m4426IL(), ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommentUserId())) {
                new IL1Iii.C0067IL1Iii(bindingViewHolder.getContext()).ILil(new ParagraphCommentReportDialog(paragraphCommentFragment.requireActivity(), (GetNovelParagraphCommentListResp.ListInfo) objectRef.element, ReadSettingUtil.INSTANCE.isDay(), new Callback() { // from class: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentFragment$initView$3$3$1$1
                    @Override // com.novelah.page.read.commentAndErrorDialog.Callback
                    public void toDelete() {
                        ParagraphCommentViewModel paragraphCommentViewModelAccess$getMViewModel = ParagraphCommentFragment.access$getMViewModel(this.this$0);
                        ChapterBean chapterBean = this.this$0.mChapterBean;
                        Intrinsics.checkNotNull(chapterBean);
                        long novelId = chapterBean.getNovelId();
                        ChapterBean chapterBean2 = this.this$0.mChapterBean;
                        Intrinsics.checkNotNull(chapterBean2);
                        String strValueOf = String.valueOf(chapterBean2.getNovelChapterId());
                        Paragraph paragraph = this.this$0.mParagraph;
                        Intrinsics.checkNotNull(paragraph);
                        String strValueOf2 = String.valueOf(paragraph.getParagraphId());
                        String commentId = objectRef.element.commentId;
                        Intrinsics.checkNotNullExpressionValue(commentId, "commentId");
                        paragraphCommentViewModelAccess$getMViewModel.deleteComment(novelId, strValueOf, strValueOf2, commentId);
                    }
                })).show();
                return;
            }
            FragmentActivity activity = paragraphCommentFragment.getActivity();
            if (activity != null) {
                ReportAllDialog.Companion companion = ReportAllDialog.INSTANCE;
                ChapterBean chapterBean = paragraphCommentFragment.mChapterBean;
                Intrinsics.checkNotNull(chapterBean);
                String strValueOf = String.valueOf(chapterBean.getNovelId());
                String commentId = ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).commentId;
                Intrinsics.checkNotNullExpressionValue(commentId, "commentId");
                String commendNickName = ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).getCommendNickName();
                Intrinsics.checkNotNullExpressionValue(commendNickName, "getCommendNickName(...)");
                String commentUserId = ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).commentUserId;
                Intrinsics.checkNotNullExpressionValue(commentUserId, "commentUserId");
                companion.open(ReportAllDialog.PARAGRAPH_COMMENT_PAGE_REPORT_COMMENT, activity, strValueOf, commentId, commendNickName, commentUserId);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11$lambda$10$lambda$9(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, ParagraphCommentFragment paragraphCommentFragment, View view) {
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        RecyclerView recyclerView2;
        if (LoginUtil.INSTANCE.isLogin(bindingViewHolder.getContext())) {
            ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).setIsZan(!((GetNovelParagraphCommentListResp.ListInfo) r7).isZan);
            T t = objectRef.element;
            if (((GetNovelParagraphCommentListResp.ListInfo) t).isZan) {
                ((GetNovelParagraphCommentListResp.ListInfo) t).setZanNum(((GetNovelParagraphCommentListResp.ListInfo) t).getZanNum() + 1);
            } else {
                ((GetNovelParagraphCommentListResp.ListInfo) t).setZanNum(((GetNovelParagraphCommentListResp.ListInfo) t).zanNum - 1);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
            List<Object> models = (fragmentParagraphRecommendBinding == null || (recyclerView2 = fragmentParagraphRecommendBinding.f28558LLL) == null) ? null : RecyclerUtilsKt.getModels(recyclerView2);
            Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
            List listAsMutableList = TypeIntrinsics.asMutableList(models);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsMutableList, 10));
            for (Object obj : listAsMutableList) {
                if (obj instanceof GetNovelParagraphCommentListResp.ListInfo) {
                    GetNovelParagraphCommentListResp.ListInfo listInfo = (GetNovelParagraphCommentListResp.ListInfo) obj;
                    if (Intrinsics.areEqual(listInfo.commentId, ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).commentId)) {
                        listInfo.setZanNum(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).zanNum);
                        listInfo.setIsZan(((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).isZan);
                    }
                }
                arrayList.add(Unit.INSTANCE);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding2 = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
            if (fragmentParagraphRecommendBinding2 != null && (recyclerView = fragmentParagraphRecommendBinding2.f28558LLL) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                bindingAdapter.notifyDataSetChanged();
            }
            if (((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).isZan) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                T t2 = objectRef.element;
                if (jCurrentTimeMillis - ((GetNovelParagraphCommentListResp.ListInfo) t2).lastClickTime < 3000) {
                    ((GetNovelParagraphCommentListResp.ListInfo) t2).lastClickTime = System.currentTimeMillis();
                    return;
                }
            }
            ParagraphCommentViewModel paragraphCommentViewModel = (ParagraphCommentViewModel) paragraphCommentFragment.getMViewModel();
            ChapterBean chapterBean = paragraphCommentFragment.mChapterBean;
            Intrinsics.checkNotNull(chapterBean);
            long novelId = chapterBean.getNovelId();
            ChapterBean chapterBean2 = paragraphCommentFragment.mChapterBean;
            Intrinsics.checkNotNull(chapterBean2);
            String strValueOf = String.valueOf(chapterBean2.getNovelChapterId());
            Paragraph paragraph = paragraphCommentFragment.mParagraph;
            Intrinsics.checkNotNull(paragraph);
            String strValueOf2 = String.valueOf(paragraph.getParagraphId());
            String commentId = ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).commentId;
            Intrinsics.checkNotNullExpressionValue(commentId, "commentId");
            paragraphCommentViewModel.zan(novelId, strValueOf, strValueOf2, commentId, ((GetNovelParagraphCommentListResp.ListInfo) objectRef.element).isZan);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$14(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.no_comments_yet));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$3(ParagraphCommentFragment paragraphCommentFragment, PageRefreshLayout onLoadMore) {
        ChapterBean chapterBean;
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        paragraphCommentFragment.pageIndex++;
        if (paragraphCommentFragment.mParagraph != null && (chapterBean = paragraphCommentFragment.mChapterBean) != null) {
            ParagraphCommentViewModel paragraphCommentViewModel = (ParagraphCommentViewModel) paragraphCommentFragment.getMViewModel();
            long novelId = chapterBean.getNovelId();
            long novelChapterId = chapterBean.getNovelChapterId();
            Paragraph paragraph = paragraphCommentFragment.mParagraph;
            paragraphCommentViewModel.loadMoreData(novelId, novelChapterId, String.valueOf(paragraph != null ? Integer.valueOf(paragraph.getParagraphId()) : null), paragraphCommentFragment.pageIndex, paragraphCommentFragment.pageSize, paragraphCommentFragment.hotCommentId);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$26$lambda$24(ParagraphCommentFragment paragraphCommentFragment, List list) {
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding;
        RecyclerView recyclerView;
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null && (fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding()) != null && (recyclerView = fragmentParagraphRecommendBinding.f28558LLL) != null) {
                RecyclerUtilsKt.setModels(recyclerView, list);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sendComment() {
        Paragraph paragraph;
        String str;
        if (this.mChapterBean == null || (paragraph = this.mParagraph) == null) {
            return;
        }
        if (paragraph == null || (str = paragraph.lastComment) == null || str.length() != 0) {
            GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo = this.forbiddenInfo;
            if ((forbiddenInfo != null ? Integer.valueOf(forbiddenInfo.forbiddenState) : null) != 0) {
                toOpenCommentParagraphDialog();
                return;
            }
            ParagraphCommentViewModel paragraphCommentViewModel = (ParagraphCommentViewModel) getMViewModel();
            ChapterBean chapterBean = this.mChapterBean;
            Intrinsics.checkNotNull(chapterBean);
            long novelId = chapterBean.getNovelId();
            ChapterBean chapterBean2 = this.mChapterBean;
            Intrinsics.checkNotNull(chapterBean2);
            long novelChapterId = chapterBean2.getNovelChapterId();
            StringBuilder sb = new StringBuilder();
            sb.append(novelChapterId);
            String string = sb.toString();
            Paragraph paragraph2 = this.mParagraph;
            Intrinsics.checkNotNull(paragraph2);
            int paragraphId = paragraph2.getParagraphId();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(paragraphId);
            String string2 = sb2.toString();
            Paragraph paragraph3 = this.mParagraph;
            Intrinsics.checkNotNull(paragraph3);
            String lastComment = paragraph3.lastComment;
            Intrinsics.checkNotNullExpressionValue(lastComment, "lastComment");
            paragraphCommentViewModel.sendComment(novelId, string, string2, lastComment);
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<ParagraphCommentViewModel> getViewModelClass() {
        return ParagraphCommentViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentParagraphRecommendBinding access$getBinding(ParagraphCommentFragment paragraphCommentFragment) {
        return (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ParagraphCommentViewModel access$getMViewModel(ParagraphCommentFragment paragraphCommentFragment) {
        return (ParagraphCommentViewModel) paragraphCommentFragment.getMViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void changeTheme(boolean isNight) {
        ImageView imageView;
        RelativeLayout relativeLayout;
        TextView textView;
        ImageView imageView2;
        RelativeLayout relativeLayout2;
        TextView textView2;
        if (getActivity() != null) {
            if (isNight) {
                FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) getBinding();
                if (fragmentParagraphRecommendBinding != null && (textView2 = fragmentParagraphRecommendBinding.f11499iI1iI) != null) {
                    textView2.setTextColor(requireActivity().getResources().getColor(2131100069));
                }
                FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding2 = (FragmentParagraphRecommendBinding) getBinding();
                if (fragmentParagraphRecommendBinding2 != null && (relativeLayout2 = fragmentParagraphRecommendBinding2.f11498LlIl) != null) {
                    relativeLayout2.setBackgroundResource(R$drawable.bg_search_night);
                }
                FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding3 = (FragmentParagraphRecommendBinding) getBinding();
                if (fragmentParagraphRecommendBinding3 != null && (imageView2 = fragmentParagraphRecommendBinding3.f11502) != null) {
                    imageView2.setImageResource(R$drawable.icon_comment_edit_night);
                    return;
                }
                return;
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding4 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding4 != null && (textView = fragmentParagraphRecommendBinding4.f11499iI1iI) != null) {
                textView.setTextColor(requireActivity().getResources().getColor(2131099813));
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding5 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding5 != null && (relativeLayout = fragmentParagraphRecommendBinding5.f11498LlIl) != null) {
                relativeLayout.setBackgroundResource(R$drawable.bg_search);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding6 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding6 != null && (imageView = fragmentParagraphRecommendBinding6.f11502) != null) {
                imageView.setImageResource(R$drawable.icon_comment_edit);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$13(ParagraphCommentFragment paragraphCommentFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        paragraphCommentFragment.sendComment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$26$lambda$21(ParagraphCommentFragment paragraphCommentFragment, ParagraphCommentViewModel paragraphCommentViewModel, String str) {
        List<Object> models;
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding;
        boolean z;
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        List<Object> models2;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding2 = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
        List<Object> models3 = null;
        if (fragmentParagraphRecommendBinding2 != null && (recyclerView5 = fragmentParagraphRecommendBinding2.f28558LLL) != null) {
            models = RecyclerUtilsKt.getModels(recyclerView5);
        } else {
            models = null;
        }
        if (models != null && ((fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding()) == null || (recyclerView4 = fragmentParagraphRecommendBinding.f28558LLL) == null || recyclerView4.getChildCount() != 0)) {
            ILLIi.ILil(paragraphCommentFragment.getContext(), R$string.delete_success);
            ArrayList arrayList = new ArrayList();
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding3 = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
            if (fragmentParagraphRecommendBinding3 != null && (recyclerView3 = fragmentParagraphRecommendBinding3.f28558LLL) != null && (models2 = RecyclerUtilsKt.getModels(recyclerView3)) != null) {
                List<Object> list = models2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Object obj : list) {
                    if ((obj instanceof GetNovelParagraphCommentListResp.ListInfo) && Intrinsics.areEqual(((GetNovelParagraphCommentListResp.ListInfo) obj).commentId, paragraphCommentViewModel.getVmDeleteCommentId().getValue())) {
                        arrayList.add(obj);
                    }
                    arrayList2.add(Unit.INSTANCE);
                }
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding4 = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
            if (fragmentParagraphRecommendBinding4 != null && (recyclerView2 = fragmentParagraphRecommendBinding4.f28558LLL) != null) {
                models3 = RecyclerUtilsKt.getModels(recyclerView2);
            }
            Intrinsics.checkNotNull(models3, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
            List listAsMutableList = TypeIntrinsics.asMutableList(models3);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(Boolean.valueOf(listAsMutableList.remove(it.next())));
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Paragraph_Comment_Number_Reduce, String.class).I1I("");
            List list2 = listAsMutableList;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            boolean z2 = false;
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if ((next instanceof String) && Intrinsics.areEqual("hotComment", next)) {
                    z2 = true;
                }
                arrayList4.add(Unit.INSTANCE);
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            boolean z3 = false;
            for (Object obj2 : list2) {
                if ((obj2 instanceof String) && Intrinsics.areEqual("allComment", obj2)) {
                    z3 = true;
                }
                arrayList5.add(Unit.INSTANCE);
            }
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            boolean z4 = true;
            for (Object obj3 : list2) {
                if ((obj3 instanceof GetNovelParagraphCommentListResp.ListInfo) && ((GetNovelParagraphCommentListResp.ListInfo) obj3).isHot) {
                    z4 = false;
                }
                arrayList6.add(Unit.INSTANCE);
            }
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (Object obj4 : list2) {
                if ((obj4 instanceof GetNovelParagraphCommentListResp.ListInfo) && !((GetNovelParagraphCommentListResp.ListInfo) obj4).isHot) {
                    z = false;
                }
                arrayList7.add(Unit.INSTANCE);
            }
            if (z4 && z2) {
                listAsMutableList.remove("hotComment");
            }
            if (z && z3) {
                listAsMutableList.remove("allComment");
            }
            if (listAsMutableList.size() == 0) {
                paragraphCommentViewModel.setDataState(DataState.Empty);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding5 = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
            if (fragmentParagraphRecommendBinding5 != null && (recyclerView = fragmentParagraphRecommendBinding5.f28558LLL) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                bindingAdapter.notifyDataSetChanged();
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$26$lambda$25(ParagraphCommentFragment paragraphCommentFragment, Boolean bool) {
        int i;
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            Context context = paragraphCommentFragment.getContext();
            ChapterBean chapterBean = paragraphCommentFragment.mChapterBean;
            Intrinsics.checkNotNull(chapterBean);
            if (chapterBean.commentSwitch == 1) {
                i = R$string.send_successfully;
            } else {
                i = R$string.send_successfully_more;
            }
            ILLIi.ILil(context, i);
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Paragraph_Comment_Number, String.class).I1I("");
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) paragraphCommentFragment.getBinding();
            if (fragmentParagraphRecommendBinding != null && (pageRefreshLayout = fragmentParagraphRecommendBinding.f11497L11) != null) {
                pageRefreshLayout.autoRefresh();
            }
            Paragraph paragraph = paragraphCommentFragment.mParagraph;
            Intrinsics.checkNotNull(paragraph);
            paragraph.lastComment = "";
            paragraphCommentFragment.setCommentContent();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setCommentContent() {
        /*
            r3 = this;
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 == 0) goto Lac
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            r1 = 1
            if (r0 == 0) goto L14
            boolean r0 = r0.isFinishing()
            if (r0 != r1) goto L14
            return
        L14:
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 == 0) goto L21
            boolean r0 = r0.isDestroyed()
            if (r0 != r1) goto L21
            return
        L21:
            com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp$ForbiddenInfo r0 = r3.forbiddenInfo
            if (r0 == 0) goto L4a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.forbiddenState
            if (r0 == 0) goto L4a
            androidx.databinding.ViewDataBinding r0 = r3.getBinding()
            com.novelah.storyon.databinding.FragmentParagraphRecommendBinding r0 = (com.novelah.storyon.databinding.FragmentParagraphRecommendBinding) r0
            if (r0 == 0) goto L46
            android.widget.TextView r0 = r0.f11499iI1iI
            if (r0 == 0) goto L46
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131951779(0x7f1300a3, float:1.9539982E38)
            java.lang.CharSequence r1 = r1.getText(r2)
            r0.setText(r1)
        L46:
            r3.toSetSendColor()
            return
        L4a:
            com.novelah.net.response.Paragraph r0 = r3.mParagraph
            if (r0 != 0) goto L4f
            goto Lac
        L4f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.lastComment
            if (r0 == 0) goto L80
            com.novelah.net.response.Paragraph r0 = r3.mParagraph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.lastComment
            java.lang.String r1 = "lastComment"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.length()
            if (r0 != 0) goto L69
            goto L80
        L69:
            androidx.databinding.ViewDataBinding r0 = r3.getBinding()
            com.novelah.storyon.databinding.FragmentParagraphRecommendBinding r0 = (com.novelah.storyon.databinding.FragmentParagraphRecommendBinding) r0
            if (r0 == 0) goto La9
            android.widget.TextView r0 = r0.f11499iI1iI
            if (r0 == 0) goto La9
            com.novelah.net.response.Paragraph r1 = r3.mParagraph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r1 = r1.lastComment
            r0.setText(r1)
            goto La9
        L80:
            com.novelah.net.response.Paragraph r0 = r3.mParagraph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = ""
            r0.lastComment = r1
            androidx.databinding.ViewDataBinding r0 = r3.getBinding()
            com.novelah.storyon.databinding.FragmentParagraphRecommendBinding r0 = (com.novelah.storyon.databinding.FragmentParagraphRecommendBinding) r0
            if (r0 == 0) goto La9
            android.widget.TextView r0 = r0.f11499iI1iI
            if (r0 == 0) goto La9
            boolean r2 = r3.isAdded()
            if (r2 == 0) goto La6
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131952037(0x7f1301a5, float:1.9540505E38)
            java.lang.CharSequence r1 = r1.getText(r2)
        La6:
            r0.setText(r1)
        La9:
            r3.toSetSendColor()
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentFragment.setCommentContent():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void toOpenCommentParagraphDialog() {
        TextView textView;
        if (getActivity() != null) {
            LoginUtil loginUtil = LoginUtil.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (loginUtil.isLogin(fragmentActivityRequireActivity)) {
                GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo = this.forbiddenInfo;
                if (forbiddenInfo != null) {
                    Intrinsics.checkNotNull(forbiddenInfo);
                    if (forbiddenInfo.forbiddenState != 0) {
                        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) getBinding();
                        if (fragmentParagraphRecommendBinding != null && (textView = fragmentParagraphRecommendBinding.f11499iI1iI) != null) {
                            textView.setText(getResources().getText(R$string.being_banned));
                        }
                        new IL1Iii.C0067IL1Iii(getActivity()).ILil(new BeingBannedWithNightDialog(requireActivity(), this.forbiddenInfo, ReadSettingUtil.INSTANCE.isDay())).show();
                        return;
                    }
                }
                CommentParagraphDialog commentParagraphDialog = new CommentParagraphDialog(requireActivity(), this.mChapterBean, this.mParagraph, new i1() { // from class: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentFragment$toOpenCommentParagraphDialog$dialog$1
                    @Override // com.novelah.page.read.commentAndErrorDialog.i1
                    public void commitSuccess() {
                        PageRefreshLayout pageRefreshLayout;
                        FragmentActivity activity = this.this$0.getActivity();
                        ChapterBean chapterBean = this.this$0.mChapterBean;
                        Intrinsics.checkNotNull(chapterBean);
                        ILLIi.ILil(activity, chapterBean.commentSwitch == 1 ? R$string.send_successfully : R$string.send_successfully_more);
                        Bus bus = Bus.INSTANCE;
                        p2691lIii.IL1Iii.ILil(BusKeyKt.Paragraph_Comment_Number, String.class).I1I("");
                        Paragraph paragraph = this.this$0.mParagraph;
                        Intrinsics.checkNotNull(paragraph);
                        paragraph.lastComment = "";
                        this.this$0.setCommentContent();
                        FragmentParagraphRecommendBinding fragmentParagraphRecommendBindingAccess$getBinding = ParagraphCommentFragment.access$getBinding(this.this$0);
                        if (fragmentParagraphRecommendBindingAccess$getBinding == null || (pageRefreshLayout = fragmentParagraphRecommendBindingAccess$getBinding.f11497L11) == null) {
                            return;
                        }
                        pageRefreshLayout.autoRefresh();
                    }

                    @Override // com.novelah.page.read.commentAndErrorDialog.i1
                    public void saveComment(String content) {
                        if (content == null) {
                            Paragraph paragraph = this.this$0.mParagraph;
                            Intrinsics.checkNotNull(paragraph);
                            paragraph.lastComment = "";
                        } else {
                            Paragraph paragraph2 = this.this$0.mParagraph;
                            Intrinsics.checkNotNull(paragraph2);
                            paragraph2.lastComment = content;
                        }
                        this.this$0.setCommentContent();
                        this.this$0.toSetSendColor();
                    }
                });
                new IL1Iii.C0067IL1Iii(getActivity()).iIi1(new ReadActivity.XPOPLifeCallBack()).iIi1(commentParagraphDialog).ILil(commentParagraphDialog).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void toSetSendColor() {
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
        TextView textView12;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && activity2.isDestroyed()) {
                return;
            }
            GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo = this.forbiddenInfo;
            if (forbiddenInfo != null) {
                Intrinsics.checkNotNull(forbiddenInfo);
                if (forbiddenInfo.forbiddenState != 0) {
                    if (ReadSettingUtil.INSTANCE.isDay()) {
                        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) getBinding();
                        if (fragmentParagraphRecommendBinding != null && (textView12 = fragmentParagraphRecommendBinding.f11494I1L11L) != null) {
                            textView12.setTextColor(requireActivity().getResources().getColor(2131101285));
                        }
                        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding2 = (FragmentParagraphRecommendBinding) getBinding();
                        if (fragmentParagraphRecommendBinding2 != null && (textView11 = fragmentParagraphRecommendBinding2.f11494I1L11L) != null) {
                            textView11.setBackgroundResource(R$drawable.button_gray_5);
                            return;
                        }
                        return;
                    }
                    FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding3 = (FragmentParagraphRecommendBinding) getBinding();
                    if (fragmentParagraphRecommendBinding3 != null && (textView10 = fragmentParagraphRecommendBinding3.f11494I1L11L) != null) {
                        textView10.setTextColor(requireActivity().getResources().getColor(2131100069));
                    }
                    FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding4 = (FragmentParagraphRecommendBinding) getBinding();
                    if (fragmentParagraphRecommendBinding4 != null && (textView9 = fragmentParagraphRecommendBinding4.f11494I1L11L) != null) {
                        textView9.setBackgroundResource(R$drawable.button_gray_5_night);
                        return;
                    }
                    return;
                }
            }
            Paragraph paragraph = this.mParagraph;
            Intrinsics.checkNotNull(paragraph);
            if (paragraph.lastComment != null) {
                Paragraph paragraph2 = this.mParagraph;
                Intrinsics.checkNotNull(paragraph2);
                String lastComment = paragraph2.lastComment;
                Intrinsics.checkNotNullExpressionValue(lastComment, "lastComment");
                if (lastComment.length() != 0) {
                    if (ReadSettingUtil.INSTANCE.isDay()) {
                        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding5 = (FragmentParagraphRecommendBinding) getBinding();
                        if (fragmentParagraphRecommendBinding5 != null && (textView8 = fragmentParagraphRecommendBinding5.f11494I1L11L) != null) {
                            textView8.setTextColor(requireActivity().getResources().getColor(2131101285));
                        }
                        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding6 = (FragmentParagraphRecommendBinding) getBinding();
                        if (fragmentParagraphRecommendBinding6 != null && (textView7 = fragmentParagraphRecommendBinding6.f11494I1L11L) != null) {
                            textView7.setBackgroundResource(R$drawable.button_green_5);
                            return;
                        }
                        return;
                    }
                    FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding7 = (FragmentParagraphRecommendBinding) getBinding();
                    if (fragmentParagraphRecommendBinding7 != null && (textView6 = fragmentParagraphRecommendBinding7.f11494I1L11L) != null) {
                        textView6.setTextColor(requireActivity().getResources().getColor(2131099939));
                    }
                    FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding8 = (FragmentParagraphRecommendBinding) getBinding();
                    if (fragmentParagraphRecommendBinding8 != null && (textView5 = fragmentParagraphRecommendBinding8.f11494I1L11L) != null) {
                        textView5.setBackgroundResource(R$drawable.button_green_5_night);
                        return;
                    }
                    return;
                }
            }
            if (ReadSettingUtil.INSTANCE.isDay()) {
                FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding9 = (FragmentParagraphRecommendBinding) getBinding();
                if (fragmentParagraphRecommendBinding9 != null && (textView4 = fragmentParagraphRecommendBinding9.f11494I1L11L) != null) {
                    textView4.setTextColor(requireActivity().getResources().getColor(2131101285));
                }
                FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding10 = (FragmentParagraphRecommendBinding) getBinding();
                if (fragmentParagraphRecommendBinding10 != null && (textView3 = fragmentParagraphRecommendBinding10.f11494I1L11L) != null) {
                    textView3.setBackgroundResource(R$drawable.button_gray_5);
                    return;
                }
                return;
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding11 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding11 != null && (textView2 = fragmentParagraphRecommendBinding11.f11494I1L11L) != null) {
                textView2.setTextColor(requireActivity().getResources().getColor(2131100069));
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding12 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding12 != null && (textView = fragmentParagraphRecommendBinding12.f11494I1L11L) != null) {
                textView.setBackgroundResource(R$drawable.button_gray_5_night);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding != null) {
            return fragmentParagraphRecommendBinding.f11497L11;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public RecyclerView getRecycleView() {
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding != null) {
            return fragmentParagraphRecommendBinding.f28558LLL;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        PageRefreshLayout pageRefreshLayout6;
        PageRefreshLayout pageRefreshLayout7;
        TextView textView;
        TextView textView2;
        RecyclerView recyclerView;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout8;
        PageRefreshLayout pageRefreshLayout9;
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding != null && (pageRefreshLayout9 = fragmentParagraphRecommendBinding.f11497L11) != null) {
            pageRefreshLayout9.onRefresh(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.丨丨丨丨
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ParagraphCommentFragment.initView$lambda$1(this.f9438ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding2 = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding2 != null && (pageRefreshLayout8 = fragmentParagraphRecommendBinding2.f11497L11) != null) {
            pageRefreshLayout8.onLoadMore(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.L11丨
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ParagraphCommentFragment.initView$lambda$3(this.f9399ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding3 = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding3 != null && (recyclerView = fragmentParagraphRecommendBinding3.f28558LLL) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.LlIl丨
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ParagraphCommentFragment.initView$lambda$11(this.f9404ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding4 = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding4 != null && (textView2 = fragmentParagraphRecommendBinding4.f11499iI1iI) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.IIi丨丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9390ill.toOpenCommentParagraphDialog();
                }
            });
        }
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding5 = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding5 != null && (textView = fragmentParagraphRecommendBinding5.f11494I1L11L) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.l丨liiI1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ParagraphCommentFragment.initView$lambda$13(this.f9429ill, view);
                }
            });
        }
        if (ReadSettingUtil.INSTANCE.isDay()) {
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding6 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding6 != null && (pageRefreshLayout7 = fragmentParagraphRecommendBinding6.f11497L11) != null) {
                pageRefreshLayout7.setEmptyLayout(R$layout.empty_view);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding7 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding7 != null && (pageRefreshLayout6 = fragmentParagraphRecommendBinding7.f11497L11) != null) {
                pageRefreshLayout6.setErrorLayout(R$layout.error_view);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding8 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding8 != null && (pageRefreshLayout5 = fragmentParagraphRecommendBinding8.f11497L11) != null) {
                pageRefreshLayout5.setLoadingLayout(R$layout.loading_view);
            }
        } else {
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding9 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding9 != null && (pageRefreshLayout3 = fragmentParagraphRecommendBinding9.f11497L11) != null) {
                pageRefreshLayout3.setEmptyLayout(R$layout.empty_view_night);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding10 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding10 != null && (pageRefreshLayout2 = fragmentParagraphRecommendBinding10.f11497L11) != null) {
                pageRefreshLayout2.setErrorLayout(R$layout.error_view_night);
            }
            FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding11 = (FragmentParagraphRecommendBinding) getBinding();
            if (fragmentParagraphRecommendBinding11 != null && (pageRefreshLayout = fragmentParagraphRecommendBinding11.f11497L11) != null) {
                pageRefreshLayout.setLoadingLayout(R$layout.loading_view_night);
            }
        }
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding12 = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding12 != null && (pageRefreshLayout4 = fragmentParagraphRecommendBinding12.f11497L11) != null) {
            pageRefreshLayout4.onEmpty(new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.LLL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ParagraphCommentFragment.initView$lambda$14((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        PageRefreshLayout pageRefreshLayout;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mIndex = arguments.getInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
            Serializable serializable = arguments.getSerializable(ErrorRewardedActivity.CHAPTERBEAN);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.novelah.net.response.ChapterBean");
            this.mChapterBean = (ChapterBean) serializable;
            this.openCommentParagraphDialog = arguments.getBoolean("openCommentParagraphDialog");
            this.forbiddenInfo = (GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo) arguments.getSerializable("forbiddenInfo");
            this.hotCommentId = arguments.getString("hotCommentId", "");
        }
        ChapterBean chapterBean = this.mChapterBean;
        if (chapterBean != null) {
            Intrinsics.checkNotNull(chapterBean);
            this.mParagraph = chapterBean.getParagraphList().get(this.mIndex);
            changeTheme(!ReadSettingUtil.INSTANCE.isDay());
            toSetSendColor();
            if (this.openCommentParagraphDialog) {
                toOpenCommentParagraphDialog();
            }
        }
        FragmentParagraphRecommendBinding fragmentParagraphRecommendBinding = (FragmentParagraphRecommendBinding) getBinding();
        if (fragmentParagraphRecommendBinding != null && (pageRefreshLayout = fragmentParagraphRecommendBinding.f11497L11) != null) {
            pageRefreshLayout.autoRefresh();
        }
        setCommentContent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        final ParagraphCommentViewModel paragraphCommentViewModel = (ParagraphCommentViewModel) getMViewModel();
        paragraphCommentViewModel.getVmDeleteCommentId().observe(getViewLifecycleOwner(), new ParagraphCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.llI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParagraphCommentFragment.observe$lambda$26$lambda$21(this.f9421ill, paragraphCommentViewModel, (String) obj);
            }
        }));
        paragraphCommentViewModel.getVmListInfo2().observe(getViewLifecycleOwner(), new ParagraphCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.LI丨丨l丨l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParagraphCommentFragment.observe$lambda$26$lambda$24(this.f9401ill, (List) obj);
            }
        }));
        paragraphCommentViewModel.getVmSendState().observe(getViewLifecycleOwner(), new ParagraphCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.il丨l丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParagraphCommentFragment.observe$lambda$26$lambda$25(this.f9416ill, (Boolean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentFragment$observe$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ChapterBean chapterBean;
                this.this$0.pageIndex = 1;
                if (this.this$0.mParagraph == null || (chapterBean = this.this$0.mChapterBean) == null) {
                    return;
                }
                ParagraphCommentViewModel paragraphCommentViewModelAccess$getMViewModel = ParagraphCommentFragment.access$getMViewModel(this.this$0);
                long novelId = chapterBean.getNovelId();
                long novelChapterId = chapterBean.getNovelChapterId();
                Paragraph paragraph = this.this$0.mParagraph;
                paragraphCommentViewModelAccess$getMViewModel.initData(novelId, novelChapterId, String.valueOf(paragraph != null ? Integer.valueOf(paragraph.getParagraphId()) : null), this.this$0.pageIndex, this.this$0.pageSize, this.this$0.hotCommentId);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.AFTER_REPORT_REFRESH_DATA, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentFragment$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                PageRefreshLayout pageRefreshLayout;
                FragmentParagraphRecommendBinding fragmentParagraphRecommendBindingAccess$getBinding = ParagraphCommentFragment.access$getBinding(this.this$0);
                if (fragmentParagraphRecommendBindingAccess$getBinding == null || (pageRefreshLayout = fragmentParagraphRecommendBindingAccess$getBinding.f11497L11) == null) {
                    return;
                }
                pageRefreshLayout.refresh();
            }
        });
    }
}
