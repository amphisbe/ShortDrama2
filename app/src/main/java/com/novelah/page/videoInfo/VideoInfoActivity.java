package com.novelah.page.videoInfo;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bumptech.glide.IiL;
import com.bumptech.glide.L11I;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.example.mvvm.base.DataState;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ArticleTag;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.PlayletTag;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.net.response.VideoInfoPageResp;
import com.novelah.page.video.ShortVideoFragment;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityVideoInfoLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.NovelUtils;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;
import com.novelah.widget.expandText.ExpandTextView;
import com.ruite.ad.utils.ScreenUtils;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0014J\b\u0010\u0016\u001a\u00020\u0012H\u0014J\b\u0010\u0017\u001a\u00020\u0012H\u0014J\b\u0010\u0018\u001a\u00020\u0012H\u0014J\b\u0010\u0019\u001a\u00020\u0012H\u0014J\b\u0010\u001a\u001a\u00020\u0012H\u0014J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/novelah/page/videoInfo/VideoInfoActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/videoInfo/VideoInfoViewModel;", "Lcom/novelah/storyon/databinding/ActivityVideoInfoLayoutBinding;", "<init>", "()V", "mDetailShortSeriesResp", "Lcom/novelah/net/response/DetailShortSeriesResp;", "dataList", "", "Lcom/novelah/net/response/VideoInfoPageResp;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "getLayoutRes", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initData", "observe", "onResume", "onPause", "onDestroy", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoInfoActivity extends BaseRecyclerViewModelActivity<VideoInfoViewModel, ActivityVideoInfoLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private List<VideoInfoPageResp> dataList = new ArrayList();
    private DetailShortSeriesResp mDetailShortSeriesResp;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/videoInfo/VideoInfoActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "playId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(Context context, long playId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VideoInfoActivity.class);
            intent.putExtra("playId", playId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$20$lambda$19(final VideoInfoActivity videoInfoActivity, final BindingAdapter.BindingViewHolder onBind) {
        List<PlayletTag> playletTagList;
        String playletName;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final VideoInfoPageResp videoInfoPageResp = (VideoInfoPageResp) onBind.getModel();
        String str = "";
        switch (onBind.getItemViewType()) {
            case R$layout.item_short_video_main_layout /* 2131558776 */:
                if (videoInfoPageResp.getShortVideo() == null) {
                    return Unit.INSTANCE;
                }
                TextView textView = (TextView) onBind.findView(R$id.tv_bookname);
                ShortVideoPlay shortVideo = videoInfoPageResp.getShortVideo();
                if (shortVideo != null && (playletName = shortVideo.getPlayletName()) != null) {
                    str = playletName;
                }
                textView.setText(str);
                ShortVideoPlay shortVideo2 = videoInfoPageResp.getShortVideo();
                if (shortVideo2 == null || (playletTagList = shortVideo2.getPlayletTagList()) == null || !(!playletTagList.isEmpty())) {
                    ((TagView) onBind.findView(R$id.tagView)).setVisibility(8);
                } else {
                    ((TagView) onBind.findView(R$id.tagView)).setVisibility(0);
                    TagView tagView = (TagView) onBind.findView(R$id.tagView);
                    ShortVideoPlay shortVideo3 = videoInfoPageResp.getShortVideo();
                    tagView.setPlayletTagData(shortVideo3 != null ? shortVideo3.getPlayletTagList() : null);
                }
                ((RoundImageView) onBind.findView(R$id.iv_book)).m8599iILLL1(false);
                L11I l11iLlliI = com.bumptech.glide.ILil.llliI(videoInfoActivity);
                ShortVideoPlay shortVideo4 = videoInfoPageResp.getShortVideo();
                ((IiL) ((IiL) l11iLlliI.m4203ILl(shortVideo4 != null ? shortVideo4.getPhoto() : null).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI((ImageView) onBind.findView(R$id.iv_book));
                onBind.findView(R$id.ll_book_item).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.videoInfo.Ll丨1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoInfoActivity.initView$lambda$20$lambda$19$lambda$18(onBind, videoInfoPageResp, view);
                    }
                });
                break;
                break;
            case R$layout.item_video_info_top_layout /* 2131558798 */:
                DetailShortSeriesResp detailShortSeriesResp = videoInfoPageResp.getDetailShortSeriesResp();
                if (detailShortSeriesResp != null) {
                    ExpandTextView expandTextView = (ExpandTextView) onBind.findView(R$id.video_intro);
                    TextView textView2 = (TextView) onBind.findView(R$id.tv_video_title);
                    TextView textView3 = (TextView) onBind.findView(R$id.tv_video_num);
                    RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.riv_video_cover);
                    RecyclerView recyclerView = (RecyclerView) onBind.findView(R$id.tag_recyclerview);
                    ConstraintLayout constraintLayout = (ConstraintLayout) onBind.findView(R$id.cl_novel);
                    expandTextView.setText(detailShortSeriesResp.getPlayletIntro());
                    textView2.setText(detailShortSeriesResp.getPlayletName());
                    textView3.setText(videoInfoActivity.getString(R$string.total_episode, String.valueOf(detailShortSeriesResp.getPlayletSum())));
                    ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext().getApplicationContext()).m4203ILl(detailShortSeriesResp.getPhoto()).Lil(R$drawable.ic_book_list_default)).m139951(R$drawable.ic_book_list_default)).m4194iLI(roundImageView);
                    if (!detailShortSeriesResp.getPlayletTagList().isEmpty()) {
                        RecyclerUtilsKt.setModels(recyclerView, detailShortSeriesResp.getPlayletTagList());
                    }
                    final NovelBean novelInfo = detailShortSeriesResp.getNovelInfo();
                    if (novelInfo != null) {
                        RoundImageView roundImageView2 = (RoundImageView) onBind.findView(R$id.riv_novel_cover);
                        TextView textView4 = (TextView) onBind.findView(R$id.tv_novel_title);
                        TextView textView5 = (TextView) onBind.findView(R$id.tv_novel_tag);
                        TextView textView6 = (TextView) onBind.findView(R$id.tv_go_read);
                        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext().getApplicationContext()).m4203ILl(novelInfo.getPhoto()).Lil(R$drawable.ic_book_list_default)).m139951(R$drawable.ic_book_list_default)).m4194iLI(roundImageView2);
                        textView4.setText(novelInfo.name);
                        List<ArticleTag> labelList = novelInfo.labelList;
                        Intrinsics.checkNotNullExpressionValue(labelList, "labelList");
                        if (!labelList.isEmpty()) {
                            int size = novelInfo.labelList.size();
                            for (int i = 0; i < size; i++) {
                                str = str + novelInfo.labelList.get(i).getLabelName() + "  ";
                            }
                        }
                        textView5.setText(str);
                        textView6.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.videoInfo.ILL
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                VideoInfoActivity.initView$lambda$20$lambda$19$lambda$15$lambda$13$lambda$12(this.f10095ill, novelInfo, view);
                            }
                        });
                        constraintLayout.setVisibility(0);
                    } else {
                        constraintLayout.setVisibility(8);
                    }
                }
                break;
            case R$layout.item_video_like_layout /* 2131558799 */:
                ((TextView) onBind.findView(R$id.tv_title)).setText(videoInfoActivity.getString(R$string.guess_u_like));
                break;
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_video_info_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(VideoInfoActivity videoInfoActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        VideoInfoViewModel.initData$default((VideoInfoViewModel) videoInfoActivity.getMViewModel(), videoInfoActivity.getIntent().getLongExtra("playId", 0L), 0L, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$2(VideoInfoActivity videoInfoActivity, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((VideoInfoViewModel) videoInfoActivity.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$20(final VideoInfoActivity videoInfoActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        Function2 function2 = new Function2() { // from class: com.novelah.page.videoInfo.lIi丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(VideoInfoActivity.initView$lambda$20$lambda$7((VideoInfoPageResp) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(VideoInfoPageResp.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(VideoInfoPageResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(VideoInfoPageResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onCreate(new Function2() { // from class: com.novelah.page.videoInfo.IL丨丨l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VideoInfoActivity.initView$lambda$20$lambda$10((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onBind(new Function1() { // from class: com.novelah.page.videoInfo.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.initView$lambda$20$lambda$19(this.f10100ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$20$lambda$10(BindingAdapter.BindingViewHolder onCreate, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
        ViewGroup.LayoutParams layoutParams = onCreate.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            switch (i) {
                case R$layout.item_video_info_top_layout /* 2131558798 */:
                case R$layout.item_video_like_layout /* 2131558799 */:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(z);
            onCreate.itemView.setLayoutParams(layoutParams);
        }
        if (i == 2131558798) {
            RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default((RecyclerView) onCreate.findView(R$id.tag_recyclerview), 0, false, false, false, 14, null), new Function2() { // from class: com.novelah.page.videoInfo.LlLI1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoInfoActivity.initView$lambda$20$lambda$10$lambda$9((BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$20$lambda$10$lambda$9(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(PlayletTag.class.getModifiers());
        final int i = R$layout.item_short_tag_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(PlayletTag.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.videoInfo.VideoInfoActivity$initView$lambda$20$lambda$10$lambda$9$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(PlayletTag.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.videoInfo.VideoInfoActivity$initView$lambda$20$lambda$10$lambda$9$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.videoInfo.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.initView$lambda$20$lambda$10$lambda$9$lambda$8((BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$20$lambda$10$lambda$9$lambda$8(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        PlayletTag playletTag = (PlayletTag) onBind.getModel();
        TextView textView = (TextView) onBind.findView(R$id.tv_tag);
        textView.setText(playletTag.getTagName());
        textView.setTextColor(Color.parseColor("#FF8137"));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ScreenUtils.dip2px(onBind.getContext(), 3.0f));
        gradientDrawable.setColor(Color.parseColor("#7A5640"));
        textView.setBackground(gradientDrawable);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$20$lambda$7(VideoInfoPageResp addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        int type = addType.getType();
        VideoInfoPageResp.Companion companion = VideoInfoPageResp.INSTANCE;
        if (type == companion.getVIDEO_DETAIL()) {
            return R$layout.item_video_info_top_layout;
        }
        if (type == companion.getLIKE_SHORT_LIST()) {
            return R$layout.item_video_like_layout;
        }
        companion.getSHORT_VIDEO();
        return R$layout.item_short_video_main_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$28$lambda$22(VideoInfoActivity videoInfoActivity, DataState dataState) {
        if (dataState == DataState.Error) {
            PageRefreshLayout.showError$default(videoInfoActivity.getPageRefreshLayout(), null, false, 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$28$lambda$24(VideoInfoActivity videoInfoActivity, DetailShortSeriesResp detailShortSeriesResp) {
        videoInfoActivity.mDetailShortSeriesResp = detailShortSeriesResp;
        videoInfoActivity.dataList.add(0, new VideoInfoPageResp(VideoInfoPageResp.INSTANCE.getVIDEO_DETAIL(), null, detailShortSeriesResp, 2, null));
        RecyclerView recyclerView = ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f28375LLL;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, videoInfoActivity.dataList);
        ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10543IIiI.setVisibility(0);
        ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10546LlIl.setVisibility(0);
        ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10548ill.setVisibility(0);
        ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10550.setVisibility(0);
        ImageView imageView = ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10545L11;
        if (detailShortSeriesResp.getPlayletCollect() == 0) {
            imageView.setImageResource(R$drawable.ic_video_info_unflollow);
            ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10544ILLIi.setText(videoInfoActivity.getString(R$string.save));
        } else {
            imageView.setImageResource(R$drawable.ic_video_info_flollowed);
            ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10544ILLIi.setText(videoInfoActivity.getString(R$string.saved));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$28$lambda$25(VideoInfoActivity videoInfoActivity, List list) {
        List<VideoInfoPageResp> list2 = videoInfoActivity.dataList;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        RecyclerView recyclerView = ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f28375LLL;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, videoInfoActivity.dataList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$28$lambda$27(final VideoInfoActivity videoInfoActivity, final List list) {
        if (list == null) {
            return Unit.INSTANCE;
        }
        RecyclerView recyclerView = ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f28375LLL;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        List<Object> models = RecyclerUtilsKt.getModels(recyclerView);
        Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.MutableList<com.novelah.net.response.VideoInfoPageResp>");
        List listAsMutableList = TypeIntrinsics.asMutableList(models);
        final int size = listAsMutableList.size();
        listAsMutableList.addAll(list);
        ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f28375LLL.post(new Runnable() { // from class: com.novelah.page.videoInfo.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                VideoInfoActivity.observe$lambda$28$lambda$27$lambda$26(this.f10093ill, size, list);
            }
        });
        return Unit.INSTANCE;
    }

    public final List<VideoInfoPageResp> getDataList() {
        return this.dataList;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public Class<VideoInfoViewModel> getViewModelClass() {
        return VideoInfoViewModel.class;
    }

    public final void setDataList(List<VideoInfoPageResp> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$20$lambda$19$lambda$15$lambda$13$lambda$12(VideoInfoActivity videoInfoActivity, NovelBean novelBean, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        NovelUtils.INSTANCE.goReading(videoInfoActivity, String.valueOf(novelBean.novelId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$20$lambda$19$lambda$18(BindingAdapter.BindingViewHolder bindingViewHolder, VideoInfoPageResp videoInfoPageResp, View view) {
        ShortVideoPlay shortVideo;
        Context context = bindingViewHolder.getContext();
        if (context != null && (shortVideo = videoInfoPageResp.getShortVideo()) != null && Intrinsics.areEqual(shortVideo.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, shortVideo.getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$5(VideoInfoActivity videoInfoActivity, View view) {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!AbstractC3169il.I1I(view.getId()) && (detailShortSeriesResp = videoInfoActivity.mDetailShortSeriesResp) != null) {
            if (detailShortSeriesResp.getPlayletCollect() == 0) {
                detailShortSeriesResp.setPlayletCollect(1);
                ((VideoInfoViewModel) videoInfoActivity.getMViewModel()).addMyCollect(detailShortSeriesResp.getPlayletId());
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).I1I(Long.valueOf(detailShortSeriesResp.getPlayletId()));
                ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10545L11.setImageResource(R$drawable.ic_video_info_flollowed);
                ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10544ILLIi.setText(videoInfoActivity.getString(R$string.saved));
                ILLIi.I1I(videoInfoActivity, videoInfoActivity.getString(R$string.key5_dg));
                return;
            }
            detailShortSeriesResp.setPlayletCollect(0);
            ((VideoInfoViewModel) videoInfoActivity.getMViewModel()).removePlayletFavorites(detailShortSeriesResp.getPlayletId());
            Bus bus2 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Long.valueOf(detailShortSeriesResp.getPlayletId()));
            ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10545L11.setImageResource(R$drawable.ic_video_info_unflollow);
            ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f10544ILLIi.setText(videoInfoActivity.getString(R$string.save));
            ILLIi.I1I(videoInfoActivity, videoInfoActivity.getString(R$string.key6_dg));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$28$lambda$27$lambda$26(VideoInfoActivity videoInfoActivity, int i, List list) {
        RecyclerView.Adapter adapter = ((ActivityVideoInfoLayoutBinding) videoInfoActivity.getBinding()).f28375LLL.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeInserted(i, list.size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    public PageRefreshLayout getPageRefreshLayout() {
        PageRefreshLayout prlRoot = ((ActivityVideoInfoLayoutBinding) getBinding()).f10549lliiI1;
        Intrinsics.checkNotNullExpressionValue(prlRoot, "prlRoot");
        return prlRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    public RecyclerView getRecycleView() {
        return ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        VideoInfoViewModel.initData$default((VideoInfoViewModel) getMViewModel(), getIntent().getLongExtra("playId", 0L), 0L, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10549lliiI1.setLoadingLayout(R$layout.loading_view_night);
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10549lliiI1.setEmptyLayout(R$layout.empty_view_night);
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10549lliiI1.setErrorLayout(R$layout.error_view_night);
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10549lliiI1.onRefresh(new Function1() { // from class: com.novelah.page.videoInfo.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.initView$lambda$1(this.f10091ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10549lliiI1.onLoadMore(new Function1() { // from class: com.novelah.page.videoInfo.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.initView$lambda$2(this.f10098ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10542I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.videoInfo.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10108ill.finish();
            }
        });
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10543IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.videoInfo.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoInfoActivity.initView$lambda$5(this.f10105ill, view);
            }
        });
        ((ActivityVideoInfoLayoutBinding) getBinding()).f10546LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.videoInfo.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10099ill.finish();
            }
        });
        RecyclerView recyclerView = ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.staggered$default(recyclerView, 2, 0, false, false, 14, null), new Function2() { // from class: com.novelah.page.videoInfo.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VideoInfoActivity.initView$lambda$20(this.f10103ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        }).setModels(this.dataList);
        RecyclerView.LayoutManager layoutManager = ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL.getLayoutManager();
        SimpleItemAnimator simpleItemAnimator = null;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        } else {
            staggeredGridLayoutManager = null;
        }
        if (staggeredGridLayoutManager != null) {
            staggeredGridLayoutManager.setGapStrategy(0);
            staggeredGridLayoutManager.setReverseLayout(false);
        }
        ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL.setItemAnimator(null);
        RecyclerView.ItemAnimator itemAnimator = ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        RecyclerView.ItemAnimator itemAnimator2 = ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL.getItemAnimator();
        if (itemAnimator2 instanceof SimpleItemAnimator) {
            simpleItemAnimator = (SimpleItemAnimator) itemAnimator2;
        }
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL.addItemDecoration(new ShortVideoFragment.StaggeredFixedCenterDecoration(getResources().getDimensionPixelSize(2131165474), getResources().getDimensionPixelSize(2131165765)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        VideoInfoViewModel videoInfoViewModel = (VideoInfoViewModel) getMViewModel();
        videoInfoViewModel.getVmDataState().observe(this, new VideoInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.videoInfo.ll丨L1ii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.observe$lambda$28$lambda$22(this.f10107ill, (DataState) obj);
            }
        }));
        videoInfoViewModel.getVmDetailShortSeriesResp().observe(this, new VideoInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.videoInfo.lI丨lii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.observe$lambda$28$lambda$24(this.f10106ill, (DetailShortSeriesResp) obj);
            }
        }));
        videoInfoViewModel.getVmShortVideoList().observe(this, new VideoInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.videoInfo.iIi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.observe$lambda$28$lambda$25(this.f10104ill, (List) obj);
            }
        }));
        videoInfoViewModel.getVmLoadMoreShortVideoList().observe(this, new VideoInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.videoInfo.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoInfoActivity.observe$lambda$28$lambda$27(this.f10097ill, (List) obj);
            }
        }));
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        RecyclerView recyclerView = ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL;
        recyclerView.stopScroll();
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(null);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        RecyclerView recyclerView = ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL;
        recyclerView.stopScroll();
        recyclerView.suppressLayout(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((ActivityVideoInfoLayoutBinding) getBinding()).f28375LLL.suppressLayout(false);
    }
}
