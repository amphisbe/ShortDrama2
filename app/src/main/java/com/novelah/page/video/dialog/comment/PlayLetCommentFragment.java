package com.novelah.page.video.dialog.comment;

import LlIILI.IL1Iii;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
import com.novelah.net.response.PlayLetComment;
import com.novelah.net.response.QueryCommentNumResp;
import com.novelah.page.read.commentAndErrorDialog.BeingBannedWithNightDialog;
import com.novelah.page.read.commentAndErrorDialog.i1;
import com.novelah.page.video.dialog.comment.ReportPlayLetCommentDialog;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentPlayletCommentLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.widget.CircleImageView;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 '2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0014J\u0016\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006("}, d2 = {"Lcom/novelah/page/video/dialog/comment/PlayLetCommentFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/video/dialog/comment/PlayLetCommentViewModel;", "Lcom/novelah/storyon/databinding/FragmentPlayletCommentLayoutBinding;", "<init>", "()V", "forbiddenInfo", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp$ForbiddenInfo;", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp;", "playletId", "", "playletEpisodesId", "commentStr", "", "getCommentStr", "()Ljava/lang/String;", "setCommentStr", "(Ljava/lang/String;)V", "getLayoutRes", "", "initView", "", "setCommentContent", "toSetSendColor", "lazyInitData", "toOpenCommentParagraphDialog", "sendComment", "observe", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewModelClass", "Ljava/lang/Class;", "setLayoutPosition", "linearLayout", "Landroid/widget/RelativeLayout;", "center", "", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayLetCommentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayLetCommentFragment.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1#2:408\n19#3,4:409\n10#3,2:428\n10#3,2:430\n257#4,6:413\n48#5:419\n1557#6:420\n1628#6,3:421\n1557#6:424\n1628#6,3:425\n*S KotlinDebug\n*F\n+ 1 PlayLetCommentFragment.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentFragment\n*L\n357#1:409,4\n323#1:428,2\n345#1:430,2\n63#1:413,6\n309#1:419\n312#1:420\n312#1:421,3\n320#1:424\n320#1:425,3\n*E\n"})
public final class PlayLetCommentFragment extends BaseRecyclerViewModelFragment<PlayLetCommentViewModel, FragmentPlayletCommentLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private String commentStr = "";

    @Nullable
    private GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo;
    private long playletEpisodesId;
    private long playletId;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/novelah/page/video/dialog/comment/PlayLetCommentFragment$Companion;", "", "<init>", "()V", "getInstance", "Lcom/novelah/page/video/dialog/comment/PlayLetCommentFragment;", "playletId", "", "playletEpisodesId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final PlayLetCommentFragment getInstance(long playletId, long playletEpisodesId) {
            Bundle bundle = new Bundle();
            bundle.putLong("playletId", playletId);
            bundle.putLong("playletEpisodesId", playletEpisodesId);
            PlayLetCommentFragment playLetCommentFragment = new PlayLetCommentFragment();
            playLetCommentFragment.setArguments(bundle);
            return playLetCommentFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$6$lambda$2(PlayLetComment addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_playlet_comment_layout;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_playlet_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(PlayLetCommentFragment playLetCommentFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((PlayLetCommentViewModel) playLetCommentFragment.getMViewModel()).initData(playLetCommentFragment.playletId, playLetCommentFragment.playletEpisodesId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(PlayLetCommentFragment playLetCommentFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((PlayLetCommentViewModel) playLetCommentFragment.getMViewModel()).loadMoreData(playLetCommentFragment.playletId, playLetCommentFragment.playletEpisodesId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6(final PlayLetCommentFragment playLetCommentFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.video.dialog.comment.lI丨lii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(PlayLetCommentFragment.initView$lambda$6$lambda$2((PlayLetComment) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(PlayLetComment.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(PlayLetComment.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(PlayLetComment.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.video.dialog.comment.iIi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayLetCommentFragment.initView$lambda$6$lambda$5(this.f10030ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$6$lambda$5(final PlayLetCommentFragment playLetCommentFragment, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        if (onBind.getItemViewType() == 2131558757) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = onBind.getModel();
            RelativeLayout relativeLayout = (RelativeLayout) onBind.findView(R$id.rl_root);
            TextView textView = (TextView) onBind.findView(R$id.tv_comment_nickname);
            TextView textView2 = (TextView) onBind.findView(R$id.tv_comment_content);
            TextView textView3 = (TextView) onBind.findView(2131364437);
            TextView textView4 = (TextView) onBind.findView(R$id.tv_goodCount);
            TextView textView5 = (TextView) onBind.findView(R$id.tv_my);
            ImageView imageView = (ImageView) onBind.findView(R$id.iv_comment_praise);
            onBind.findView(R$id.v_comment_bottom_line);
            CircleImageView circleImageView = (CircleImageView) onBind.findView(R$id.civ_comment_pic);
            LinearLayout linearLayout = (LinearLayout) onBind.findView(R$id.ll_give_a_like);
            textView.setText(((PlayLetComment) objectRef.element).getNickName());
            textView2.setText(((PlayLetComment) objectRef.element).getContent());
            textView3.setText(((PlayLetComment) objectRef.element).getCommendTime());
            textView4.setText(String.valueOf(((PlayLetComment) objectRef.element).getZanNum()));
            textView4.setVisibility(((PlayLetComment) objectRef.element).getZanNum() > 0 ? 0 : 8);
            ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((PlayLetComment) objectRef.element).getPhoto()).Lil(2131231472)).m139951(2131231472)).m4194iLI(circleImageView);
            if (((PlayLetComment) objectRef.element).isZan()) {
                textView4.setTextColor(onBind.getContext().getResources().getColor(2131099875));
                imageView.setImageResource(R$drawable.icon_playlet_like);
            } else {
                textView4.setTextColor(onBind.getContext().getResources().getColor(2131100012));
                imageView.setImageResource(R$drawable.icon_playlet_like_no);
            }
            if (((PlayLetComment) objectRef.element).isSelf()) {
                textView5.setVisibility(0);
            } else {
                textView5.setVisibility(4);
            }
            relativeLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.novelah.page.video.dialog.comment.ILL
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return PlayLetCommentFragment.initView$lambda$6$lambda$5$lambda$3(onBind, playLetCommentFragment, objectRef, view);
                }
            });
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.Ll丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayLetCommentFragment.initView$lambda$6$lambda$5$lambda$4(onBind, objectRef, playLetCommentFragment, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean initView$lambda$6$lambda$5$lambda$3(BindingAdapter.BindingViewHolder bindingViewHolder, final PlayLetCommentFragment playLetCommentFragment, final Ref.ObjectRef objectRef, View view) {
        if (!LoginUtil.INSTANCE.isLogin(bindingViewHolder.getContext())) {
            return true;
        }
        ReportPlayLetCommentDialog.Companion companion = ReportPlayLetCommentDialog.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = playLetCommentFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        companion.open(fragmentActivityRequireActivity, (PlayLetComment) objectRef.element, new Callback() { // from class: com.novelah.page.video.dialog.comment.PlayLetCommentFragment$initView$3$2$1$1
            @Override // com.novelah.page.video.dialog.comment.Callback
            public void toDelete() {
                PlayLetCommentFragment.access$getMViewModel(this.this$0).deleteComment(objectRef.element.getEpisodesCommentId());
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$6$lambda$5$lambda$4(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, PlayLetCommentFragment playLetCommentFragment, View view) {
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        if (LoginUtil.INSTANCE.isLogin(bindingViewHolder.getContext())) {
            ((PlayLetComment) objectRef.element).setZan(!((PlayLetComment) r4).isZan());
            if (((PlayLetComment) objectRef.element).isZan()) {
                T t = objectRef.element;
                ((PlayLetComment) t).setZanNum(((PlayLetComment) t).getZanNum() + 1);
            } else {
                ((PlayLetComment) objectRef.element).setZanNum(((PlayLetComment) r4).getZanNum() - 1);
            }
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
            if (fragmentPlayletCommentLayoutBinding != null && (recyclerView = fragmentPlayletCommentLayoutBinding.f28561LLL) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                bindingAdapter.notifyDataSetChanged();
            }
            if (!((PlayLetComment) objectRef.element).isZan() || System.currentTimeMillis() - ((PlayLetComment) objectRef.element).getLastClickTime() >= 3000) {
                ((PlayLetCommentViewModel) playLetCommentFragment.getMViewModel()).zan(((PlayLetComment) objectRef.element).getEpisodesCommentId(), ((PlayLetComment) objectRef.element).isZan() ? 1 : 0);
            } else {
                ((PlayLetComment) objectRef.element).setLastClickTime(System.currentTimeMillis());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.no_comments_yet));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$25$lambda$13(PlayLetCommentFragment playLetCommentFragment, Integer num) {
        TextView textView;
        String string;
        if (num != null) {
            int iIntValue = num.intValue();
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
            if (fragmentPlayletCommentLayoutBinding != null && (textView = fragmentPlayletCommentLayoutBinding.f11504I1L11L) != null) {
                if (iIntValue > 0) {
                    string = iIntValue + " " + playLetCommentFragment.getString(R$string.key13_fd);
                } else {
                    string = playLetCommentFragment.getString(R$string.comment);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                textView.setText(string);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$25$lambda$15(PlayLetCommentFragment playLetCommentFragment, QueryCommentNumResp queryCommentNumResp) {
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding;
        TextView textView;
        String string;
        if (queryCommentNumResp != null && (fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding()) != null && (textView = fragmentPlayletCommentLayoutBinding.f11504I1L11L) != null) {
            if (queryCommentNumResp.getCommentNum() > 0) {
                string = queryCommentNumResp.getCommentNum() + " " + playLetCommentFragment.getString(R$string.key13_fd);
            } else {
                string = playLetCommentFragment.getString(R$string.comment);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$25$lambda$21(PlayLetCommentFragment playLetCommentFragment, List list) {
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding;
        RecyclerView recyclerView;
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null && (fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding()) != null && (recyclerView = fragmentPlayletCommentLayoutBinding.f28561LLL) != null) {
                RecyclerUtilsKt.setModels(recyclerView, list);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$25$lambda$24(PlayLetCommentFragment playLetCommentFragment, GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo) {
        if (forbiddenInfo != null) {
            playLetCommentFragment.forbiddenInfo = forbiddenInfo;
            playLetCommentFragment.setCommentContent();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sendComment() {
        GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo forbiddenInfo = this.forbiddenInfo;
        if (forbiddenInfo == null || forbiddenInfo.forbiddenState != 0) {
            toOpenCommentParagraphDialog();
        } else {
            ((PlayLetCommentViewModel) getMViewModel()).sendComment(this.playletId, this.playletEpisodesId, this.commentStr);
        }
    }

    @NotNull
    public final String getCommentStr() {
        return this.commentStr;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<PlayLetCommentViewModel> getViewModelClass() {
        return PlayLetCommentViewModel.class;
    }

    public final void setCommentStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commentStr = str;
    }

    public final void setLayoutPosition(@NotNull RelativeLayout linearLayout, boolean center) {
        Intrinsics.checkNotNullParameter(linearLayout, "linearLayout");
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (center) {
            layoutParams2.addRule(13);
            layoutParams2.removeRule(20);
        } else {
            layoutParams2.addRule(20);
            layoutParams2.removeRule(13);
        }
        linearLayout.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentPlayletCommentLayoutBinding access$getBinding(PlayLetCommentFragment playLetCommentFragment) {
        return (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ PlayLetCommentViewModel access$getMViewModel(PlayLetCommentFragment playLetCommentFragment) {
        return (PlayLetCommentViewModel) playLetCommentFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(PlayLetCommentFragment playLetCommentFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        playLetCommentFragment.sendComment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$25$lambda$18(PlayLetCommentFragment playLetCommentFragment, PlayLetCommentViewModel playLetCommentViewModel, Integer num) {
        List<Object> models;
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding;
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        List<Object> models2;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding2 = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
        List<Object> models3 = null;
        if (fragmentPlayletCommentLayoutBinding2 != null && (recyclerView5 = fragmentPlayletCommentLayoutBinding2.f28561LLL) != null) {
            models = RecyclerUtilsKt.getModels(recyclerView5);
        } else {
            models = null;
        }
        if (models != null && ((fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding()) == null || (recyclerView4 = fragmentPlayletCommentLayoutBinding.f28561LLL) == null || recyclerView4.getChildCount() != 0)) {
            ILLIi.ILil(playLetCommentFragment.getContext(), R$string.delete_success);
            ArrayList arrayList = new ArrayList();
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding3 = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
            if (fragmentPlayletCommentLayoutBinding3 != null && (recyclerView3 = fragmentPlayletCommentLayoutBinding3.f28561LLL) != null && (models2 = RecyclerUtilsKt.getModels(recyclerView3)) != null) {
                List<Object> list = models2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Object obj : list) {
                    if (obj instanceof PlayLetComment) {
                        int episodesCommentId = ((PlayLetComment) obj).getEpisodesCommentId();
                        Integer value = playLetCommentViewModel.getVmDeleteCommentId().getValue();
                        if (value != null && episodesCommentId == value.intValue()) {
                            arrayList.add(obj);
                        }
                    }
                    arrayList2.add(Unit.INSTANCE);
                }
            }
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding4 = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
            if (fragmentPlayletCommentLayoutBinding4 != null && (recyclerView2 = fragmentPlayletCommentLayoutBinding4.f28561LLL) != null) {
                models3 = RecyclerUtilsKt.getModels(recyclerView2);
            }
            Intrinsics.checkNotNull(models3, "null cannot be cast to non-null type kotlin.collections.MutableList<com.novelah.net.response.PlayLetComment>");
            List listAsMutableList = TypeIntrinsics.asMutableList(models3);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(Boolean.valueOf(listAsMutableList.remove((PlayLetComment) it.next())));
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.PLAYLET_COMMENT_COUNT, Long.class).I1I(Long.valueOf(playLetCommentFragment.playletId));
            if (listAsMutableList.size() == 0) {
                playLetCommentViewModel.setDataState(DataState.Empty);
            }
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding5 = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
            if (fragmentPlayletCommentLayoutBinding5 != null && (recyclerView = fragmentPlayletCommentLayoutBinding5.f28561LLL) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                bindingAdapter.notifyDataSetChanged();
            }
            ((PlayLetCommentViewModel) playLetCommentFragment.getMViewModel()).queryCommentNum(playLetCommentFragment.playletId, playLetCommentFragment.playletEpisodesId);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$25$lambda$22(PlayLetCommentFragment playLetCommentFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            ILLIi.ILil(playLetCommentFragment.getContext(), R$string.send_successfully);
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) playLetCommentFragment.getBinding();
            if (fragmentPlayletCommentLayoutBinding != null && (pageRefreshLayout = fragmentPlayletCommentLayoutBinding.f11513) != null) {
                pageRefreshLayout.refresh();
            }
            playLetCommentFragment.commentStr = "";
            playLetCommentFragment.setCommentContent();
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.PLAYLET_COMMENT_COUNT, Long.class).I1I(Long.valueOf(playLetCommentFragment.playletId));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setCommentContent() {
        TextView textView;
        TextView textView2;
        CharSequence text;
        ImageView imageView;
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        TextView textView3;
        ImageView imageView2;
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
            if (forbiddenInfo != null && (forbiddenInfo == null || forbiddenInfo.forbiddenState != 0)) {
                FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) getBinding();
                if (fragmentPlayletCommentLayoutBinding != null && (imageView2 = fragmentPlayletCommentLayoutBinding.f11510ill) != null) {
                    imageView2.setImageResource(R$drawable.icon_playlet_comment_muted);
                }
                FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding2 = (FragmentPlayletCommentLayoutBinding) getBinding();
                if (fragmentPlayletCommentLayoutBinding2 != null && (textView3 = fragmentPlayletCommentLayoutBinding2.f11509iI1iI) != null) {
                    textView3.setText(getResources().getText(R$string.being_banned));
                }
                FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding3 = (FragmentPlayletCommentLayoutBinding) getBinding();
                if (fragmentPlayletCommentLayoutBinding3 != null && (relativeLayout2 = fragmentPlayletCommentLayoutBinding3.f11505IIiI) != null) {
                    setLayoutPosition(relativeLayout2, true);
                }
                toSetSendColor();
                return;
            }
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding4 = (FragmentPlayletCommentLayoutBinding) getBinding();
            if (fragmentPlayletCommentLayoutBinding4 != null && (relativeLayout = fragmentPlayletCommentLayoutBinding4.f11505IIiI) != null) {
                setLayoutPosition(relativeLayout, false);
            }
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding5 = (FragmentPlayletCommentLayoutBinding) getBinding();
            if (fragmentPlayletCommentLayoutBinding5 != null && (imageView = fragmentPlayletCommentLayoutBinding5.f11510ill) != null) {
                imageView.setImageResource(R$drawable.icon_playlet_comment_edit);
            }
            if (this.commentStr.length() == 0) {
                FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding6 = (FragmentPlayletCommentLayoutBinding) getBinding();
                if (fragmentPlayletCommentLayoutBinding6 != null && (textView2 = fragmentPlayletCommentLayoutBinding6.f11509iI1iI) != null) {
                    if (isAdded()) {
                        text = getResources().getText(R$string.enter_comment);
                    } else {
                        text = "";
                    }
                    textView2.setText(text);
                }
            } else {
                FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding7 = (FragmentPlayletCommentLayoutBinding) getBinding();
                if (fragmentPlayletCommentLayoutBinding7 != null && (textView = fragmentPlayletCommentLayoutBinding7.f11509iI1iI) != null) {
                    textView.setText(this.commentStr);
                }
            }
            toSetSendColor();
        }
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
                if (forbiddenInfo != null && (forbiddenInfo == null || forbiddenInfo.forbiddenState != 0)) {
                    FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) getBinding();
                    if (fragmentPlayletCommentLayoutBinding != null && (textView = fragmentPlayletCommentLayoutBinding.f11509iI1iI) != null) {
                        textView.setText(getResources().getText(R$string.being_banned));
                    }
                    new IL1Iii.C0067IL1Iii(getActivity()).ILil(new BeingBannedWithNightDialog(requireActivity(), this.forbiddenInfo, true)).show();
                    return;
                }
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                new IL1Iii.C0067IL1Iii(getActivity()).ILil(new PlayLetCommentEditDialog(fragmentActivityRequireActivity2, this.playletId, this.playletEpisodesId, this.commentStr, new i1() { // from class: com.novelah.page.video.dialog.comment.PlayLetCommentFragment$toOpenCommentParagraphDialog$dialog$1
                    @Override // com.novelah.page.read.commentAndErrorDialog.i1
                    public void commitSuccess() {
                        PageRefreshLayout pageRefreshLayout;
                        ILLIi.ILil(this.this$0.getActivity(), R$string.send_successfully);
                        this.this$0.setCommentStr("");
                        this.this$0.setCommentContent();
                        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBindingAccess$getBinding = PlayLetCommentFragment.access$getBinding(this.this$0);
                        if (fragmentPlayletCommentLayoutBindingAccess$getBinding != null && (pageRefreshLayout = fragmentPlayletCommentLayoutBindingAccess$getBinding.f11513) != null) {
                            pageRefreshLayout.refresh();
                        }
                        Bus bus = Bus.INSTANCE;
                        p2691lIii.IL1Iii.ILil(BusKeyKt.PLAYLET_COMMENT_COUNT, Long.class).I1I(Long.valueOf(this.this$0.playletId));
                    }

                    @Override // com.novelah.page.read.commentAndErrorDialog.i1
                    public void saveComment(String content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        this.this$0.setCommentStr(content);
                        this.this$0.setCommentContent();
                        this.this$0.toSetSendColor();
                    }
                })).show();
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
                    FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) getBinding();
                    if (fragmentPlayletCommentLayoutBinding != null && (textView6 = fragmentPlayletCommentLayoutBinding.f11506ILLIi) != null) {
                        textView6.setTextColor(requireActivity().getResources().getColor(2131101285));
                    }
                    FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding2 = (FragmentPlayletCommentLayoutBinding) getBinding();
                    if (fragmentPlayletCommentLayoutBinding2 != null && (textView5 = fragmentPlayletCommentLayoutBinding2.f11506ILLIi) != null) {
                        textView5.setBackgroundResource(R$drawable.button_gray_5);
                        return;
                    }
                    return;
                }
            }
            if (this.commentStr.length() == 0) {
                FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding3 = (FragmentPlayletCommentLayoutBinding) getBinding();
                if (fragmentPlayletCommentLayoutBinding3 != null && (textView4 = fragmentPlayletCommentLayoutBinding3.f11506ILLIi) != null) {
                    textView4.setTextColor(requireActivity().getResources().getColor(2131101285));
                }
                FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding4 = (FragmentPlayletCommentLayoutBinding) getBinding();
                if (fragmentPlayletCommentLayoutBinding4 != null && (textView3 = fragmentPlayletCommentLayoutBinding4.f11506ILLIi) != null) {
                    textView3.setBackgroundResource(R$drawable.button_gray_5);
                    return;
                }
                return;
            }
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding5 = (FragmentPlayletCommentLayoutBinding) getBinding();
            if (fragmentPlayletCommentLayoutBinding5 != null && (textView2 = fragmentPlayletCommentLayoutBinding5.f11506ILLIi) != null) {
                textView2.setTextColor(requireActivity().getResources().getColor(2131101285));
            }
            FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding6 = (FragmentPlayletCommentLayoutBinding) getBinding();
            if (fragmentPlayletCommentLayoutBinding6 != null && (textView = fragmentPlayletCommentLayoutBinding6.f11506ILLIi) != null) {
                textView.setBackgroundResource(R$drawable.button_green_5);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding != null) {
            return fragmentPlayletCommentLayoutBinding.f11513;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding != null) {
            return fragmentPlayletCommentLayoutBinding.f28561LLL;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        PageRefreshLayout pageRefreshLayout;
        TextView textView;
        RelativeLayout relativeLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding != null && (pageRefreshLayout3 = fragmentPlayletCommentLayoutBinding.f11513) != null) {
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.video.dialog.comment.iIlLiL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayLetCommentFragment.initView$lambda$0(this.f10031ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding2 = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding2 != null && (pageRefreshLayout2 = fragmentPlayletCommentLayoutBinding2.f11513) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.video.dialog.comment.I11li1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayLetCommentFragment.initView$lambda$1(this.f10013ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding3 = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding3 != null && (recyclerView = fragmentPlayletCommentLayoutBinding3.f28561LLL) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.video.dialog.comment.iI丨LLL1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlayLetCommentFragment.initView$lambda$6(this.f10032ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding4 = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding4 != null && (relativeLayout = fragmentPlayletCommentLayoutBinding4.f11507L11) != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.I丨iL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f10023ill.toOpenCommentParagraphDialog();
                }
            });
        }
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding5 = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding5 != null && (textView = fragmentPlayletCommentLayoutBinding5.f11506ILLIi) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.L丨1丨1丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayLetCommentFragment.initView$lambda$8(this.f10029ill, view);
                }
            });
        }
        FragmentPlayletCommentLayoutBinding fragmentPlayletCommentLayoutBinding6 = (FragmentPlayletCommentLayoutBinding) getBinding();
        if (fragmentPlayletCommentLayoutBinding6 != null && (pageRefreshLayout = fragmentPlayletCommentLayoutBinding6.f11513) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.video.dialog.comment.丨il
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlayLetCommentFragment.initView$lambda$9((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.playletId = arguments.getLong("playletId");
            this.playletEpisodesId = arguments.getLong("playletEpisodesId");
        }
        ((PlayLetCommentViewModel) getMViewModel()).initData(this.playletId, this.playletEpisodesId);
        ((PlayLetCommentViewModel) getMViewModel()).queryUserCommentStatus();
        ((PlayLetCommentViewModel) getMViewModel()).queryCommentNum(this.playletId, this.playletEpisodesId);
        setCommentContent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        final PlayLetCommentViewModel playLetCommentViewModel = (PlayLetCommentViewModel) getMViewModel();
        playLetCommentViewModel.getVmCommentCount().observe(getViewLifecycleOwner(), new PlayLetCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.dialog.comment.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayLetCommentFragment.observe$lambda$25$lambda$13(this.f10036ill, (Integer) obj);
            }
        }));
        playLetCommentViewModel.getVmQueryCommentNumResp().observe(getViewLifecycleOwner(), new PlayLetCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.dialog.comment.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayLetCommentFragment.observe$lambda$25$lambda$15(this.f10033ill, (QueryCommentNumResp) obj);
            }
        }));
        playLetCommentViewModel.getVmDeleteCommentId().observe(getViewLifecycleOwner(), new PlayLetCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.dialog.comment.IL丨丨l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayLetCommentFragment.observe$lambda$25$lambda$18(this.f10020ill, playLetCommentViewModel, (Integer) obj);
            }
        }));
        playLetCommentViewModel.getVmListInfo2().observe(getViewLifecycleOwner(), new PlayLetCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.dialog.comment.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayLetCommentFragment.observe$lambda$25$lambda$21(this.f10024ill, (List) obj);
            }
        }));
        playLetCommentViewModel.getVmSendState().observe(getViewLifecycleOwner(), new PlayLetCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.dialog.comment.LlLI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayLetCommentFragment.observe$lambda$25$lambda$22(this.f10025ill, (Boolean) obj);
            }
        }));
        playLetCommentViewModel.getVmForbiddenInfo().observe(getViewLifecycleOwner(), new PlayLetCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.dialog.comment.ll丨L1ii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayLetCommentFragment.observe$lambda$25$lambda$24(this.f10035ill, (GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.video.dialog.comment.PlayLetCommentFragment$observe$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                PlayLetCommentFragment.access$getMViewModel(this.this$0).initData(this.this$0.playletId, this.this$0.playletEpisodesId);
                PlayLetCommentFragment.access$getMViewModel(this.this$0).queryUserCommentStatus();
            }
        });
    }
}
