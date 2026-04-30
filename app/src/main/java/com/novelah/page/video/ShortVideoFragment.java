package com.novelah.page.video;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bumptech.glide.IiL;
import com.bumptech.glide.L11I;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.ext.ConvertExtKt;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.Banner;
import com.novelah.net.response.GetHomePageFloatInfoResp;
import com.novelah.net.response.GetHomePageTaskListResp;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.PlayletTag;
import com.novelah.net.response.ShortPageResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.net.response.TaskInfo;
import com.novelah.net.response.TaskModule;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.offerTask.OfferTaskActivity;
import com.novelah.page.video.ShortVideoFragment;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentShortVideoLayoutBinding;
import com.novelah.util.AbstractC3166Lil;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.LoginUtil;
import com.novelah.util.llL1ii;
import com.novelah.widget.BannerVideoView;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;
import com.novelah.widget.dialog.TaskInfoListDialog;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0007J\u001a\u0010\u0013\u001a\u00020\u000b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u001d\u001a\u00020\u000bH\u0014J\b\u0010\u001e\u001a\u00020\u000bH\u0014J\b\u0010\u001f\u001a\u00020\u000bH\u0016J\b\u0010 \u001a\u00020\u000bH\u0016J\b\u0010!\u001a\u00020\u000bH\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0014J\n\u0010%\u001a\u0004\u0018\u00010&H\u0016J\n\u0010'\u001a\u0004\u0018\u00010(H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/novelah/page/video/ShortVideoFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/video/ShortVideoVM;", "Lcom/novelah/storyon/databinding/FragmentShortVideoLayoutBinding;", "<init>", "()V", "onBannerChangeListener", "Lcom/novelah/page/video/ShortVideoFragment$OnBannerChangeListener;", "onScrollListener", "Lkotlin/Function1;", "", "", "accumulatedScrollY", "currentBannerUrl", "", "hasBannerData", "", "setOnBannerChangeListener", "listener", "setOnScrollListener", "getCurrentBannerUrl", "offerTaskList", "", "Lcom/novelah/net/response/TaskModule;", "getLayoutRes", "isCloseLaseView", "()Z", "setCloseLaseView", "(Z)V", "initView", "lazyInitData", "onResume", "onPause", "onDestroyView", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "OnBannerChangeListener", "StaggeredFixedCenterDecoration", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShortVideoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortVideoFragment.kt\ncom/novelah/page/video/ShortVideoFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,893:1\n19#2,4:894\n10#2,2:922\n10#2,2:924\n243#3,6:898\n243#3,6:904\n243#3,6:910\n243#3,6:916\n257#3,6:926\n360#4,7:932\n360#4,7:939\n1#5:946\n257#6,2:947\n257#6,2:949\n257#6,2:951\n*S KotlinDebug\n*F\n+ 1 ShortVideoFragment.kt\ncom/novelah/page/video/ShortVideoFragment\n*L\n671#1:894,4\n360#1:922,2\n523#1:924,2\n205#1:898,6\n280#1:904,6\n308#1:910,6\n337#1:916,6\n144#1:926,6\n713#1:932,7\n722#1:939,7\n816#1:947,2\n800#1:949,2\n803#1:951,2\n*E\n"})
public final class ShortVideoFragment extends BaseRecyclerViewModelFragment<ShortVideoVM, FragmentShortVideoLayoutBinding> {
    private int accumulatedScrollY;

    @Nullable
    private String currentBannerUrl;
    private boolean hasBannerData;

    @Nullable
    private OnBannerChangeListener onBannerChangeListener;

    @Nullable
    private Function1<? super Integer, Unit> onScrollListener;

    @NotNull
    private List<TaskModule> offerTaskList = new ArrayList();
    private boolean isCloseLaseView = true;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/novelah/page/video/ShortVideoFragment$OnBannerChangeListener;", "", "onBannerChanged", "", "bannerUrl", "", "hasBannerData", "", "onBannerAvailable", "hasData", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnBannerChangeListener {
        void onBannerAvailable(boolean hasData);

        void onBannerChanged(@Nullable String bannerUrl, boolean hasBannerData);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/video/ShortVideoFragment$StaggeredFixedCenterDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "itemWidth", "", "middleSpace", "<init>", "(II)V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StaggeredFixedCenterDecoration extends RecyclerView.ItemDecoration {
        private final int itemWidth;
        private final int middleSpace;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(2131165698);
            int i = this.middleSpace / 2;
            int i2 = (int) (((dimensionPixelSize - (this.itemWidth * 2)) - r6) / 2.0f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            if (layoutParams2.isFullSpan()) {
                outRect.left = 0;
                outRect.right = 0;
                return;
            }
            int spanIndex = layoutParams2.getSpanIndex();
            if (view.getLayoutDirection() != 1 ? spanIndex != 0 : spanIndex != 1) {
                outRect.left = i;
                outRect.right = i2;
            } else {
                outRect.left = i2;
                outRect.right = i;
            }
        }

        public StaggeredFixedCenterDecoration(int i, int i2) {
            this.itemWidth = i;
            this.middleSpace = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$67$lambda$51(ShortVideoFragment shortVideoFragment, List list) {
        RecyclerView recyclerView;
        OnBannerChangeListener onBannerChangeListener;
        List<Banner> bannerList;
        shortVideoFragment.accumulatedScrollY = 0;
        ShortPageResp shortPageResp = null;
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ShortPageResp) next).getType() == ShortPageResp.INSTANCE.getBANANER()) {
                    obj = next;
                    break;
                }
            }
            shortPageResp = (ShortPageResp) obj;
        }
        boolean z = (shortPageResp == null || (bannerList = shortPageResp.getBannerList()) == null || bannerList.isEmpty()) ? false : true;
        OnBannerChangeListener onBannerChangeListener2 = shortVideoFragment.onBannerChangeListener;
        if (onBannerChangeListener2 != null) {
            onBannerChangeListener2.onBannerAvailable(z);
        }
        if (z) {
            Intrinsics.checkNotNull(shortPageResp);
            if (!shortPageResp.getBannerList().isEmpty() && (onBannerChangeListener = shortVideoFragment.onBannerChangeListener) != null) {
                onBannerChangeListener.onBannerChanged(shortPageResp.getBannerList().get(0).getImageUrl(), true);
            }
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding == null || (recyclerView = fragmentShortVideoLayoutBinding.f28566LLL) == null) {
            return;
        }
        RecyclerUtilsKt.setModels(recyclerView, list);
    }

    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_short_video_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(ShortVideoFragment shortVideoFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((ShortVideoVM) shortVideoFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(ShortVideoFragment shortVideoFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((ShortVideoVM) shortVideoFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40(final ShortVideoFragment shortVideoFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        Function2 function2 = new Function2() { // from class: com.novelah.page.video.丨iI丨丨LLl
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ShortVideoFragment.initView$lambda$40$lambda$2((ShortPageResp) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ShortPageResp.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortPageResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(ShortPageResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onCreate(new Function2() { // from class: com.novelah.page.video.I丨Ii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ShortVideoFragment.initView$lambda$40$lambda$21(this.f9958ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onBind(new Function1() { // from class: com.novelah.page.video.LI丨丨l丨l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.initView$lambda$40$lambda$39(this.f9967ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$40$lambda$2(ShortPageResp addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        int type = addType.getType();
        ShortPageResp.Companion companion = ShortPageResp.INSTANCE;
        return type == companion.getBANANER() ? R$layout.view_short_banner_layout : type == companion.getHomeTask() ? R$layout.item_home_task_layout : type == companion.getHOT_SHORT_LIST() ? R$layout.view_item_hot_short_layout : type == companion.getNEW_SHORT_LIST() ? R$layout.view_item_new_short_layout : type == companion.getHOT_NOVEL_LIST() ? R$layout.view_item_hot_book : type == companion.getPOPULAR_SHORT_LIST() ? R$layout.view_video_item_like : (type != companion.getSHORT_VIDEO() && type == companion.getRANK_SHORT_LIST()) ? R$layout.item_short_video_rank_layout : R$layout.item_short_video_main_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40$lambda$21(final ShortVideoFragment shortVideoFragment, BindingAdapter.BindingViewHolder onCreate, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
        ViewGroup.LayoutParams layoutParams = onCreate.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            switch (i) {
                case R$layout.item_home_task_layout /* 2131558721 */:
                case R$layout.view_item_hot_book /* 2131559303 */:
                case R$layout.view_item_hot_short_layout /* 2131559304 */:
                case R$layout.view_item_new_short_layout /* 2131559310 */:
                case R$layout.view_short_banner_layout /* 2131559320 */:
                case R$layout.view_video_item_like /* 2131559330 */:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(z);
            onCreate.itemView.setLayoutParams(layoutParams);
        }
        switch (i) {
            case R$layout.item_home_task_layout /* 2131558721 */:
                RecyclerUtilsKt.setup(RecyclerUtilsKt.grid$default((RecyclerView) onCreate.findView(R$id.recycler_task), 4, 0, false, false, 14, null), new Function2() { // from class: com.novelah.page.video.LLL
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$5(this.f9969ill, (BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                break;
            case R$layout.view_item_hot_book /* 2131559303 */:
                RecyclerView recyclerView = (RecyclerView) onCreate.findView(R$id.recycler_view_hot);
                View viewFindView = onCreate.findView(R$id.ll_more);
                RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 14, null), new Function2() { // from class: com.novelah.page.video.IL丨丨l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$19((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                viewFindView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.Lil
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ShortVideoFragment.initView$lambda$40$lambda$21$lambda$20(view);
                    }
                });
                break;
            case R$layout.view_item_hot_short_layout /* 2131559304 */:
                RecyclerUtilsKt.setup(RecyclerUtilsKt.grid$default((RecyclerView) onCreate.findView(R$id.recycler_view_hot), 3, 0, false, false, 14, null), new Function2() { // from class: com.novelah.page.video.Ll丨1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$10((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                break;
            case R$layout.view_item_new_short_layout /* 2131559310 */:
                RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default((RecyclerView) onCreate.findView(R$id.recycler_view_hot), 0, false, false, false, 14, null), new Function2() { // from class: com.novelah.page.video.lIi丨I
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$15((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                });
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40$lambda$21$lambda$10(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i = R$layout.item_short_video_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$10$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$10$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.video.丨丨丨丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$10$lambda$9((BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$40$lambda$21$lambda$10$lambda$9(final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((ShortVideoPlay) objectRef.element).getPlayletName());
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((ShortVideoPlay) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).m4194iLI((RoundImageView) onBind.findView(R$id.bookpic_iv));
        ((TagView) onBind.findView(R$id.tagView)).setPlayletTagData(((ShortVideoPlay) objectRef.element).getPlayletTagList());
        onBind.findView(R$id.ll_root).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.LlLI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoFragment.initView$lambda$40$lambda$21$lambda$10$lambda$9$lambda$8(onBind, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40$lambda$21$lambda$15(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i = R$layout.item_short_video_new_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$15$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$15$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.video.l丨liiI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$15$lambda$14((BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$40$lambda$21$lambda$15$lambda$14(final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((ShortVideoPlay) objectRef.element).getPlayletName());
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((ShortVideoPlay) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).m4194iLI((RoundImageView) onBind.findView(R$id.bookpic_iv));
        ((TagView) onBind.findView(R$id.tagView)).setPlayletTagData(((ShortVideoPlay) objectRef.element).getPlayletTagList());
        onBind.findView(R$id.ll_root).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.ILL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoFragment.initView$lambda$40$lambda$21$lambda$15$lambda$14$lambda$13(onBind, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40$lambda$21$lambda$19(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.item_novel_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$19$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$19$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.video.丨l丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$19$lambda$18((BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$40$lambda$21$lambda$19$lambda$18(final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((NovelBean) objectRef.element).name);
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.bookpic_iv);
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((NovelBean) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(((NovelBean) objectRef.element).contractOnlyOne == 1);
        onBind.findView(R$id.ll_root).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.丨lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoFragment.initView$lambda$40$lambda$21$lambda$19$lambda$18$lambda$17(onBind, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40$lambda$21$lambda$5(final ShortVideoFragment shortVideoFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(TaskModule.class.getModifiers());
        final int i = R$layout.item_offertask_main_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(TaskModule.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$5$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(TaskModule.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.ShortVideoFragment$initView$lambda$40$lambda$21$lambda$5$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.video.llI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$5$lambda$3((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_root, new Function2() { // from class: com.novelah.page.video.il丨l丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ShortVideoFragment.initView$lambda$40$lambda$21$lambda$5$lambda$4(this.f10066ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40$lambda$21$lambda$5$lambda$3(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        TaskModule taskModule = (TaskModule) onBind.getModel();
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_task_icon);
        AppCompatTextView appCompatTextView = (AppCompatTextView) onBind.findView(R$id.tv_task_tag);
        TextView textView = (TextView) onBind.findView(R$id.tv_task_name);
        if (!TextUtils.isEmpty(taskModule.getTaskName())) {
            textView.setText(taskModule.getTaskName());
        }
        if (TextUtils.isEmpty(taskModule.getTaskTag())) {
            appCompatTextView.setVisibility(8);
        } else {
            appCompatTextView.setText(taskModule.getTaskTag());
            appCompatTextView.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.shape_offertask_tag));
            appCompatTextView.setVisibility(0);
        }
        if (TextUtils.isEmpty(taskModule.getTaskImage())) {
            imageView.setImageResource(2131231472);
        } else if (onBind.getContext() != null) {
            ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(taskModule.getTaskImage()).m139951(2131231472)).Lil(2131231472)).m13976L11I(p143l1IIi1.ILL.f30919IL1Iii)).m4194iLI(imageView);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$40$lambda$21$lambda$5$lambda$4(ShortVideoFragment shortVideoFragment, BindingAdapter.BindingViewHolder onClick, int i) {
        String taskId;
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        TaskModule taskModule = (TaskModule) onClick.getModel();
        if (!Intrinsics.areEqual("1", taskModule.getJumpMode()) && !Intrinsics.areEqual("2", taskModule.getJumpMode()) && !Intrinsics.areEqual("40", taskModule.getJumpMode()) && !LoginUtil.INSTANCE.isLogin(onClick.getContext())) {
            return Unit.INSTANCE;
        }
        if (taskModule.isIntegralWall() == 1) {
            OfferTaskActivity.INSTANCE.open(onClick.getContext(), taskModule.getTaskId());
        } else {
            try {
                safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(shortVideoFragment, com.novelah.util.llliI.ILil(onClick.getContext(), taskModule.getJumpMode(), taskModule.getDownloadUrl(), taskModule.getExtra()));
                EventUtils eventUtils = EventUtils.INSTANCE;
                String jumpMode = taskModule.getJumpMode();
                if (taskModule.getTaskId() == null) {
                    taskId = "";
                } else {
                    taskId = taskModule.getTaskId();
                    Intrinsics.checkNotNull(taskId);
                }
                eventUtils.postJumpEvent(jumpMode, taskId, "Home_task");
            } catch (Exception unused) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Unit initView$lambda$40$lambda$39(final ShortVideoFragment shortVideoFragment, final BindingAdapter.BindingViewHolder onBind) {
        String str;
        List<PlayletTag> playletTagList;
        String playletName;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        str = "";
        switch (onBind.getItemViewType()) {
            case R$layout.item_home_task_layout /* 2131558721 */:
                ((RecyclerView) onBind.findView(R$id.recycler_task)).setLayoutManager(new GridLayoutManager(onBind.getContext(), shortVideoFragment.offerTaskList.isEmpty() ? 1 : shortVideoFragment.offerTaskList.size()));
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_task), shortVideoFragment.offerTaskList);
                ((RecyclerView) onBind.findView(R$id.recycler_task)).setVisibility(shortVideoFragment.offerTaskList.isEmpty() ? 8 : 0);
                break;
            case R$layout.item_short_video_main_layout /* 2131558776 */:
                if (((ShortPageResp) objectRef.element).getShortVideo() == null) {
                    return Unit.INSTANCE;
                }
                TextView textView = (TextView) onBind.findView(R$id.tv_bookname);
                ShortVideoPlay shortVideo = ((ShortPageResp) objectRef.element).getShortVideo();
                if (shortVideo != null && (playletName = shortVideo.getPlayletName()) != null) {
                    str = playletName;
                }
                textView.setText(str);
                ShortVideoPlay shortVideo2 = ((ShortPageResp) objectRef.element).getShortVideo();
                if (shortVideo2 == null || (playletTagList = shortVideo2.getPlayletTagList()) == null || !(!playletTagList.isEmpty())) {
                    ((TagView) onBind.findView(R$id.tagView)).setVisibility(8);
                } else {
                    ((TagView) onBind.findView(R$id.tagView)).setVisibility(0);
                    TagView tagView = (TagView) onBind.findView(R$id.tagView);
                    ShortVideoPlay shortVideo3 = ((ShortPageResp) objectRef.element).getShortVideo();
                    tagView.setPlayletTagData(shortVideo3 != null ? shortVideo3.getPlayletTagList() : null);
                }
                ((RoundImageView) onBind.findView(R$id.iv_book)).m8599iILLL1(false);
                FragmentActivity activity = shortVideoFragment.getActivity();
                if (activity != null) {
                    L11I l11iLlliI = com.bumptech.glide.ILil.llliI(activity);
                    ShortVideoPlay shortVideo4 = ((ShortPageResp) objectRef.element).getShortVideo();
                    ((IiL) ((IiL) l11iLlliI.m4203ILl(shortVideo4 != null ? shortVideo4.getPhoto() : null).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI((ImageView) onBind.findView(R$id.iv_book));
                }
                onBind.findView(R$id.ll_book_item).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.L丨1l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ShortVideoFragment.initView$lambda$40$lambda$39$lambda$38(onBind, objectRef, view);
                    }
                });
                break;
            case R$layout.item_short_video_rank_layout /* 2131558779 */:
                onBind.itemView.getLayoutParams().height = shortVideoFragment.getResources().getDimensionPixelSize(2131165577);
                if (((ShortPageResp) objectRef.element).getHotShortList().size() >= 1) {
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = ((ShortPageResp) objectRef.element).getHotShortList().get(0);
                    FragmentActivity activity2 = shortVideoFragment.getActivity();
                    if (activity2 != null) {
                        ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity2).m4203ILl(((ShortVideoPlay) objectRef2.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI((ImageView) onBind.findView(R$id.iv_video_cover1));
                    }
                    ((TextView) onBind.findView(R$id.tv_name)).setText(((ShortVideoPlay) objectRef2.element).getPlayletName());
                    if (((ShortVideoPlay) objectRef2.element).getPlayletTagList() != null) {
                        TextView textView2 = (TextView) onBind.findView(R$id.tv_tag);
                        List<PlayletTag> playletTagList2 = ((ShortVideoPlay) objectRef2.element).getPlayletTagList();
                        Intrinsics.checkNotNullExpressionValue(playletTagList2, "getPlayletTagList(...)");
                        textView2.setText(!playletTagList2.isEmpty() ? ((ShortVideoPlay) objectRef2.element).getPlayletTagList().get(0).getTagName() : "");
                    }
                    ((LinearLayout) onBind.findView(R$id.ll_video)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.L11丨丨丨1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ShortVideoFragment.initView$lambda$40$lambda$39$lambda$25(onBind, objectRef2, view);
                        }
                    });
                }
                if (((ShortPageResp) objectRef.element).getHotShortList().size() >= 2) {
                    final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    objectRef3.element = ((ShortPageResp) objectRef.element).getHotShortList().get(1);
                    FragmentActivity activity3 = shortVideoFragment.getActivity();
                    if (activity3 != null) {
                        ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity3).m4203ILl(((ShortVideoPlay) objectRef3.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI((ImageView) onBind.findView(R$id.iv_video_cover2));
                    }
                    ((TextView) onBind.findView(R$id.tv_name2)).setText(((ShortVideoPlay) objectRef3.element).getPlayletName());
                    if (((ShortVideoPlay) objectRef3.element).getPlayletTagList() != null) {
                        TextView textView3 = (TextView) onBind.findView(R$id.tv_tag2);
                        List<PlayletTag> playletTagList3 = ((ShortVideoPlay) objectRef3.element).getPlayletTagList();
                        Intrinsics.checkNotNullExpressionValue(playletTagList3, "getPlayletTagList(...)");
                        textView3.setText(!playletTagList3.isEmpty() ? ((ShortVideoPlay) objectRef3.element).getPlayletTagList().get(0).getTagName() : "");
                    }
                    ((LinearLayout) onBind.findView(R$id.ll_video2)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.丨丨LLlI1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ShortVideoFragment.initView$lambda$40$lambda$39$lambda$29(onBind, objectRef3, view);
                        }
                    });
                }
                if (((ShortPageResp) objectRef.element).getHotShortList().size() >= 3) {
                    final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    objectRef4.element = ((ShortPageResp) objectRef.element).getHotShortList().get(2);
                    FragmentActivity activity4 = shortVideoFragment.getActivity();
                    if (activity4 != null) {
                        ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity4).m4203ILl(((ShortVideoPlay) objectRef4.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI((ImageView) onBind.findView(R$id.iv_video_cover3));
                    }
                    ((TextView) onBind.findView(R$id.tv_name3)).setText(((ShortVideoPlay) objectRef4.element).getPlayletName());
                    if (((ShortVideoPlay) objectRef4.element).getPlayletTagList() != null) {
                        TextView textView4 = (TextView) onBind.findView(R$id.tv_tag3);
                        List<PlayletTag> playletTagList4 = ((ShortVideoPlay) objectRef4.element).getPlayletTagList();
                        Intrinsics.checkNotNullExpressionValue(playletTagList4, "getPlayletTagList(...)");
                        textView4.setText(playletTagList4.isEmpty() ? "" : ((ShortVideoPlay) objectRef4.element).getPlayletTagList().get(0).getTagName());
                    }
                    ((LinearLayout) onBind.findView(R$id.ll_video3)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.丨丨
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ShortVideoFragment.initView$lambda$40$lambda$39$lambda$33(onBind, objectRef4, view);
                        }
                    });
                }
                ((TextView) onBind.findView(R$id.tv_view_more)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.l1IIi1丨
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ShortVideoFragment.initView$lambda$40$lambda$39$lambda$34(view);
                    }
                });
                break;
            case R$layout.view_item_hot_book /* 2131559303 */:
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_view_hot), ((ShortPageResp) objectRef.element).getHotNovelList());
                break;
            case R$layout.view_item_hot_short_layout /* 2131559304 */:
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_view_hot), ((ShortPageResp) objectRef.element).getHotShortList());
                ((TextView) onBind.findView(R$id.tv_title)).setText(shortVideoFragment.getString(R$string.key96_nl));
                break;
            case R$layout.view_item_new_short_layout /* 2131559310 */:
                RecyclerUtilsKt.setModels((RecyclerView) onBind.findView(R$id.recycler_view_hot), ((ShortPageResp) objectRef.element).getNewShortList());
                ((TextView) onBind.findView(R$id.tv_title)).setText(shortVideoFragment.getString(R$string.key97_nl));
                break;
            case R$layout.view_short_banner_layout /* 2131559320 */:
                final BannerVideoView bannerVideoView = (BannerVideoView) onBind.findView(R$id.bannerView);
                bannerVideoView.Ilil(8, 8, 1.0f);
                List<Banner> bannerList = ((ShortPageResp) objectRef.element).getBannerList();
                List<Banner> list = bannerList;
                if (list != null && !list.isEmpty()) {
                    i = 0;
                }
                boolean z = i ^ 1;
                if (i == 0) {
                    Intrinsics.checkNotNull(bannerList);
                    if (!list.isEmpty()) {
                        imageUrl = bannerList.get(0).getImageUrl();
                    }
                }
                shortVideoFragment.currentBannerUrl = imageUrl;
                shortVideoFragment.hasBannerData = z;
                OnBannerChangeListener onBannerChangeListener = shortVideoFragment.onBannerChangeListener;
                if (onBannerChangeListener != null) {
                    onBannerChangeListener.onBannerChanged(imageUrl, z);
                }
                OnBannerChangeListener onBannerChangeListener2 = shortVideoFragment.onBannerChangeListener;
                if (onBannerChangeListener2 != null) {
                    onBannerChangeListener2.onBannerAvailable(z);
                }
                bannerVideoView.setOnBannerChangeListener(new BannerVideoView.I1I() { // from class: com.novelah.page.video.ShortVideoFragment$initView$4$3$1
                    @Override // com.novelah.widget.BannerVideoView.I1I
                    public void onBannerChanged(String imageUrl, int position) {
                        ShortVideoFragment.OnBannerChangeListener onBannerChangeListener3 = this.this$0.onBannerChangeListener;
                        if (onBannerChangeListener3 != null) {
                            onBannerChangeListener3.onBannerChanged(imageUrl, true);
                        }
                    }
                });
                bannerVideoView.m8573lLi1LL(((ShortPageResp) objectRef.element).getBannerList(), 0);
                shortVideoFragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.novelah.page.video.ShortVideoFragment$initView$4$3$2

                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Lifecycle.Event.values().length];
                            try {
                                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        BannerVideoView bannerVideoView2;
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                        if (i == 1) {
                            BannerVideoView bannerVideoView3 = bannerVideoView;
                            if (bannerVideoView3 != null) {
                                bannerVideoView3.I1I();
                                return;
                            }
                            return;
                        }
                        if (i != 2) {
                            if (i == 3 && (bannerVideoView2 = bannerVideoView) != null) {
                                bannerVideoView2.m8571IiL();
                                return;
                            }
                            return;
                        }
                        BannerVideoView bannerVideoView4 = bannerVideoView;
                        if (bannerVideoView4 != null) {
                            bannerVideoView4.m8572iILLL1();
                        }
                    }
                });
                break;
            case R$layout.view_video_item_like /* 2131559330 */:
                ((TextView) onBind.findView(R$id.tv_title)).setText(shortVideoFragment.getString(R$string.key98_nl));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$40$lambda$39$lambda$34(View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.SHOW_RANK, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$67$lambda$49(ShortVideoFragment shortVideoFragment, GetHomePageTaskListResp getHomePageTaskListResp) {
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView2;
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding2;
        RecyclerView recyclerView3;
        RecyclerView.Adapter adapter2;
        RecyclerView recyclerView4;
        if (getHomePageTaskListResp != null && getHomePageTaskListResp.isShowTaskModule() == 1 && getHomePageTaskListResp.getTaskInfoList() != null && getHomePageTaskListResp.getTaskInfoList().size() > 0) {
            shortVideoFragment.offerTaskList.clear();
            shortVideoFragment.offerTaskList.addAll(getHomePageTaskListResp.getTaskInfoList());
            Iterator<TaskModule> it = shortVideoFragment.offerTaskList.iterator();
            while (it.hasNext()) {
                TaskModule next = it.next();
                if (!TextUtils.isEmpty(next.getTaskPackageName()) && next.getTaskStatus() != 1 && AbstractC3166Lil.I1I(shortVideoFragment.getContext(), next.getTaskPackageName())) {
                    it.remove();
                }
            }
            List<Object> models = null;
            int i = -1;
            int i2 = 0;
            if (shortVideoFragment.offerTaskList.size() > 1) {
                if (shortVideoFragment.offerTaskList.size() > 4) {
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < 4; i3++) {
                        arrayList.add(shortVideoFragment.offerTaskList.remove(0));
                    }
                    shortVideoFragment.offerTaskList.clear();
                    shortVideoFragment.offerTaskList.addAll(arrayList);
                }
                FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding3 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
                if (fragmentShortVideoLayoutBinding3 != null && (recyclerView4 = fragmentShortVideoLayoutBinding3.f28566LLL) != null) {
                    models = RecyclerUtilsKt.getModels(recyclerView4);
                }
                Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.MutableList<com.novelah.net.response.ShortPageResp>");
                List listAsMutableList = TypeIntrinsics.asMutableList(models);
                if (listAsMutableList != null) {
                    Iterator it2 = listAsMutableList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (((ShortPageResp) it2.next()).getType() == ShortPageResp.INSTANCE.getHomeTask()) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                }
                if (i >= 0 && (fragmentShortVideoLayoutBinding2 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding()) != null && (recyclerView3 = fragmentShortVideoLayoutBinding2.f28566LLL) != null && (adapter2 = recyclerView3.getAdapter()) != null) {
                    adapter2.notifyItemChanged(i);
                }
            } else {
                shortVideoFragment.offerTaskList.clear();
                FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding4 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
                if (fragmentShortVideoLayoutBinding4 != null && (recyclerView2 = fragmentShortVideoLayoutBinding4.f28566LLL) != null) {
                    models = RecyclerUtilsKt.getModels(recyclerView2);
                }
                Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.MutableList<com.novelah.net.response.ShortPageResp>");
                List listAsMutableList2 = TypeIntrinsics.asMutableList(models);
                if (listAsMutableList2 != null) {
                    Iterator it3 = listAsMutableList2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (((ShortPageResp) it3.next()).getType() == ShortPageResp.INSTANCE.getHomeTask()) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                }
                if (i >= 0 && (fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding()) != null && (recyclerView = fragmentShortVideoLayoutBinding.f28566LLL) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyItemChanged(i);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$67$lambda$53(final ShortVideoFragment shortVideoFragment, final List list) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (list == null) {
            return Unit.INSTANCE;
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        List<Object> models = (fragmentShortVideoLayoutBinding == null || (recyclerView2 = fragmentShortVideoLayoutBinding.f28566LLL) == null) ? null : RecyclerUtilsKt.getModels(recyclerView2);
        Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.MutableList<com.novelah.net.response.ShortPageResp>");
        List listAsMutableList = TypeIntrinsics.asMutableList(models);
        final int size = listAsMutableList.size();
        listAsMutableList.addAll(list);
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding2 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding2 != null && (recyclerView = fragmentShortVideoLayoutBinding2.f28566LLL) != null) {
            recyclerView.post(new Runnable() { // from class: com.novelah.page.video.ll丨L1ii
                @Override // java.lang.Runnable
                public final void run() {
                    ShortVideoFragment.observe$lambda$67$lambda$53$lambda$52(this.f10076ill, size, list);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$67$lambda$58(final ShortVideoFragment shortVideoFragment, final ShortVideoPlay shortVideoPlay) {
        GuideBookHistoryView guideBookHistoryView;
        GuideBookHistoryView guideBookHistoryView2;
        GuideBookHistoryView guideBookHistoryView3;
        GuideBookHistoryView guideBookHistoryView4;
        GuideBookHistoryView guideBookHistoryView5;
        GuideBookHistoryView guideBookHistoryView6;
        if (shortVideoPlay == null || shortVideoPlay.getPlayletId() <= 0) {
            return;
        }
        shortVideoFragment.isCloseLaseView = false;
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding != null && (guideBookHistoryView6 = fragmentShortVideoLayoutBinding.f11536) != null) {
            guideBookHistoryView6.setVisibility(0);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding2 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding2 != null && (guideBookHistoryView5 = fragmentShortVideoLayoutBinding2.f11536) != null) {
            guideBookHistoryView5.setTitle(shortVideoPlay.getPlayletName());
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding3 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding3 != null && (guideBookHistoryView4 = fragmentShortVideoLayoutBinding3.f11536) != null) {
            guideBookHistoryView4.setVideoNo(String.valueOf(shortVideoPlay.getEpisodesNo()));
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding4 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding4 != null && (guideBookHistoryView3 = fragmentShortVideoLayoutBinding4.f11536) != null) {
            guideBookHistoryView3.setBookPhoto(shortVideoPlay.getPhoto());
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding5 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding5 != null && (guideBookHistoryView2 = fragmentShortVideoLayoutBinding5.f11536) != null) {
            guideBookHistoryView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.video.丨丨丨1丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShortVideoFragment.observe$lambda$67$lambda$58$lambda$56(this.f10089ill, shortVideoPlay, view);
                }
            });
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding6 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding6 == null || (guideBookHistoryView = fragmentShortVideoLayoutBinding6.f11536) == null) {
            return;
        }
        guideBookHistoryView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.video.L丨lLLL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoFragment.observe$lambda$67$lambda$58$lambda$57(this.f9984ill, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$67$lambda$62(final ShortVideoFragment shortVideoFragment, GetHomePageFloatInfoResp getHomePageFloatInfoResp) {
        GuideTaskView guideTaskView;
        GuideTaskView guideTaskView2;
        GuideTaskView guideTaskView3;
        GuideTaskView guideTaskView4;
        GuideTaskView guideTaskView5;
        GuideTaskView guideTaskView6;
        if (getHomePageFloatInfoResp == null) {
            FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
            if (fragmentShortVideoLayoutBinding != null && (guideTaskView6 = fragmentShortVideoLayoutBinding.f11534ill) != null) {
                guideTaskView6.setVisibility(8);
            }
            return Unit.INSTANCE;
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding2 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding2 != null && (guideTaskView5 = fragmentShortVideoLayoutBinding2.f11534ill) != null) {
            guideTaskView5.setVisibility(0);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding3 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding3 != null && (guideTaskView4 = fragmentShortVideoLayoutBinding3.f11534ill) != null) {
            guideTaskView4.setTitle(getHomePageFloatInfoResp.getTaskTitle());
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding4 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding4 != null && (guideTaskView3 = fragmentShortVideoLayoutBinding4.f11534ill) != null) {
            guideTaskView3.setGold("+" + getHomePageFloatInfoResp.getRewardGold());
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding5 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding5 != null && (guideTaskView2 = fragmentShortVideoLayoutBinding5.f11534ill) != null) {
            guideTaskView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.video.lI丨II
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShortVideoFragment.observe$lambda$67$lambda$62$lambda$60(this.f10071ill, view);
                }
            });
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding6 = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding6 != null && (guideTaskView = fragmentShortVideoLayoutBinding6.f11534ill) != null) {
            guideTaskView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.video.LL1IL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShortVideoFragment.observe$lambda$67$lambda$62$lambda$61(this.f9968ill, view);
                }
            });
        }
        if (!llL1ii.ILil().equals(MMKVUtils.INSTANCE.getString(MainConstant.APP_TASK_DIALOG_SHOW_DATA, ""))) {
            ((ShortVideoVM) shortVideoFragment.getMViewModel()).getUserFirstInfo();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$67$lambda$66(ShortVideoFragment shortVideoFragment, GetUserFirstTaskInfoResp getUserFirstTaskInfoResp) {
        List<TaskInfo> taskInfo;
        if (getUserFirstTaskInfoResp != null && (taskInfo = getUserFirstTaskInfoResp.getTaskInfo()) != null) {
            if (taskInfo.isEmpty()) {
                taskInfo = null;
            }
            if (taskInfo != null) {
                MMKVUtils.INSTANCE.putString(MainConstant.APP_TASK_DIALOG_SHOW_DATA, llL1ii.ILil());
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(shortVideoFragment.getActivity());
                FragmentActivity activity = shortVideoFragment.getActivity();
                c0067IL1Iii.ILil(activity != null ? new TaskInfoListDialog(activity, getUserFirstTaskInfoResp) : null).show();
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final String getCurrentBannerUrl() {
        return this.currentBannerUrl;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<ShortVideoVM> getViewModelClass() {
        return ShortVideoVM.class;
    }

    /* JADX INFO: renamed from: hasBannerData, reason: from getter */
    public final boolean getHasBannerData() {
        return this.hasBannerData;
    }

    /* JADX INFO: renamed from: isCloseLaseView, reason: from getter */
    public final boolean getIsCloseLaseView() {
        return this.isCloseLaseView;
    }

    public final void setCloseLaseView(boolean z) {
        this.isCloseLaseView = z;
    }

    public final void setOnBannerChangeListener(@NotNull OnBannerChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onBannerChangeListener = listener;
    }

    public final void setOnScrollListener(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onScrollListener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentShortVideoLayoutBinding access$getBinding(ShortVideoFragment shortVideoFragment) {
        return (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ShortVideoVM access$getMViewModel(ShortVideoFragment shortVideoFragment) {
        return (ShortVideoVM) shortVideoFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$40$lambda$21$lambda$10$lambda$9$lambda$8(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        ShortVideoPlay shortVideoPlay;
        Context context = bindingViewHolder.getContext();
        if (context != null && (shortVideoPlay = (ShortVideoPlay) objectRef.element) != null && Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, shortVideoPlay.getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$40$lambda$21$lambda$15$lambda$14$lambda$13(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        ShortVideoPlay shortVideoPlay;
        Context context = bindingViewHolder.getContext();
        if (context != null && (shortVideoPlay = (ShortVideoPlay) objectRef.element) != null && Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, shortVideoPlay.getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$40$lambda$21$lambda$19$lambda$18$lambda$17(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        Context context = bindingViewHolder.getContext();
        if (context != null) {
            NovelDetailActivity.INSTANCE.open(context, String.valueOf(((NovelBean) objectRef.element).novelId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$40$lambda$21$lambda$20(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.SHORT_OR_NOVEL, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$40$lambda$39$lambda$25(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        Context context = bindingViewHolder.getContext();
        if (context != null && Intrinsics.areEqual(((ShortVideoPlay) objectRef.element).getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, ((ShortVideoPlay) objectRef.element).getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$40$lambda$39$lambda$29(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        Context context = bindingViewHolder.getContext();
        if (context != null && Intrinsics.areEqual(((ShortVideoPlay) objectRef.element).getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, ((ShortVideoPlay) objectRef.element).getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$40$lambda$39$lambda$33(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        Context context = bindingViewHolder.getContext();
        if (context != null && Intrinsics.areEqual(((ShortVideoPlay) objectRef.element).getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, ((ShortVideoPlay) objectRef.element).getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$40$lambda$39$lambda$38(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        ShortVideoPlay shortVideo;
        Context context = bindingViewHolder.getContext();
        if (context != null && (shortVideo = ((ShortPageResp) objectRef.element).getShortVideo()) != null && Intrinsics.areEqual(shortVideo.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, shortVideo.getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$67$lambda$53$lambda$52(ShortVideoFragment shortVideoFragment, int i, List list) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding != null && (recyclerView = fragmentShortVideoLayoutBinding.f28566LLL) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemRangeInserted(i, list.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$67$lambda$58$lambda$56(ShortVideoFragment shortVideoFragment, ShortVideoPlay shortVideoPlay, View view) {
        Context context;
        if (!AbstractC3169il.I1I(view.getId()) && (context = shortVideoFragment.getContext()) != null && Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.INSTANCE.open(context, shortVideoPlay.getPlayletId(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$67$lambda$58$lambda$57(ShortVideoFragment shortVideoFragment, View view) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding != null && (guideBookHistoryView = fragmentShortVideoLayoutBinding.f11536) != null) {
            guideBookHistoryView.setVisibility(4);
        }
        shortVideoFragment.isCloseLaseView = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$67$lambda$62$lambda$60(ShortVideoFragment shortVideoFragment, View view) {
        Context context;
        if (!AbstractC3169il.I1I(view.getId()) && (context = shortVideoFragment.getContext()) != null && LoginUtil.INSTANCE.isLogin(context)) {
            ((ShortVideoVM) shortVideoFragment.getMViewModel()).getUserFirstInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$67$lambda$62$lambda$61(ShortVideoFragment shortVideoFragment, View view) {
        GuideTaskView guideTaskView;
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) shortVideoFragment.getBinding();
        if (fragmentShortVideoLayoutBinding != null && (guideTaskView = fragmentShortVideoLayoutBinding.f11534ill) != null) {
            guideTaskView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding != null) {
            return fragmentShortVideoLayoutBinding.f11530IIiI;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding != null) {
            return fragmentShortVideoLayoutBinding.f28566LLL;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        RecyclerView.LayoutManager layoutManager;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        RecyclerView.ItemAnimator itemAnimator;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView.ItemAnimator itemAnimator2;
        RecyclerView recyclerView5;
        RecyclerView recyclerView6;
        RecyclerView recyclerView7;
        RecyclerView recyclerViewStaggered$default;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        RecyclerView recyclerView8;
        PageRefreshLayout pageRefreshLayout3;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding != null && (pageRefreshLayout5 = fragmentShortVideoLayoutBinding.f11530IIiI) != null) {
            pageRefreshLayout5.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding2 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding2 != null && (pageRefreshLayout4 = fragmentShortVideoLayoutBinding2.f11530IIiI) != null) {
            pageRefreshLayout4.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding3 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding3 != null && (pageRefreshLayout3 = fragmentShortVideoLayoutBinding3.f11530IIiI) != null) {
            pageRefreshLayout3.setErrorLayout(R$layout.error_view_night);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding4 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding4 != null && (recyclerView8 = fragmentShortVideoLayoutBinding4.f28566LLL) != null) {
            recyclerView8.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.novelah.page.video.ShortVideoFragment.initView.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView9, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView9, "recyclerView");
                    super.onScrolled(recyclerView9, dx, dy);
                    ShortVideoFragment.this.accumulatedScrollY += dy;
                    if (ShortVideoFragment.this.accumulatedScrollY > 0) {
                        Function1 function1 = ShortVideoFragment.this.onScrollListener;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(ShortVideoFragment.this.accumulatedScrollY));
                            return;
                        }
                        return;
                    }
                    Function1 function12 = ShortVideoFragment.this.onScrollListener;
                    if (function12 != null) {
                        function12.invoke(0);
                    }
                }
            });
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding5 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding5 != null && (pageRefreshLayout2 = fragmentShortVideoLayoutBinding5.f11530IIiI) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.video.L11丨
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShortVideoFragment.initView$lambda$0(this.f9961ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding6 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding6 != null && (pageRefreshLayout = fragmentShortVideoLayoutBinding6.f11530IIiI) != null) {
            pageRefreshLayout.onLoadMore(new Function1() { // from class: com.novelah.page.video.LlIl丨
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShortVideoFragment.initView$lambda$1(this.f9972ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding7 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding7 != null && (recyclerView7 = fragmentShortVideoLayoutBinding7.f28566LLL) != null && (recyclerViewStaggered$default = RecyclerUtilsKt.staggered$default(recyclerView7, 2, 0, false, false, 14, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewStaggered$default, new Function2() { // from class: com.novelah.page.video.IIi丨丨I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShortVideoFragment.initView$lambda$40(this.f9951ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding8 = (FragmentShortVideoLayoutBinding) getBinding();
        SimpleItemAnimator simpleItemAnimator = null;
        if (fragmentShortVideoLayoutBinding8 != null && (recyclerView6 = fragmentShortVideoLayoutBinding8.f28566LLL) != null) {
            layoutManager = recyclerView6.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        } else {
            staggeredGridLayoutManager = null;
        }
        if (staggeredGridLayoutManager != null) {
            staggeredGridLayoutManager.setGapStrategy(0);
            staggeredGridLayoutManager.setReverseLayout(false);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding9 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding9 != null && (recyclerView5 = fragmentShortVideoLayoutBinding9.f28566LLL) != null) {
            recyclerView5.setItemAnimator(null);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding10 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding10 != null && (recyclerView4 = fragmentShortVideoLayoutBinding10.f28566LLL) != null && (itemAnimator2 = recyclerView4.getItemAnimator()) != null) {
            itemAnimator2.setChangeDuration(0L);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding11 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding11 != null && (recyclerView3 = fragmentShortVideoLayoutBinding11.f28566LLL) != null) {
            itemAnimator = recyclerView3.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        if (itemAnimator instanceof SimpleItemAnimator) {
            simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
        }
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding12 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding12 != null && (recyclerView2 = fragmentShortVideoLayoutBinding12.f28566LLL) != null) {
            recyclerView2.addItemDecoration(new StaggeredFixedCenterDecoration(getResources().getDimensionPixelSize(2131165474), getResources().getDimensionPixelSize(2131165765)));
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding13 = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding13 != null && (recyclerView = fragmentShortVideoLayoutBinding13.f28566LLL) != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.novelah.page.video.ShortVideoFragment.initView.6
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView9, int newState) {
                    FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBindingAccess$getBinding;
                    GuideBookHistoryView guideBookHistoryView;
                    FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBindingAccess$getBinding2;
                    GuideBookHistoryView guideBookHistoryView2;
                    Intrinsics.checkNotNullParameter(recyclerView9, "recyclerView");
                    super.onScrollStateChanged(recyclerView9, newState);
                    if (newState == 0) {
                        if (ShortVideoFragment.this.getIsCloseLaseView() || (fragmentShortVideoLayoutBindingAccess$getBinding = ShortVideoFragment.access$getBinding(ShortVideoFragment.this)) == null || (guideBookHistoryView = fragmentShortVideoLayoutBindingAccess$getBinding.f11536) == null) {
                            return;
                        }
                        ConvertExtKt.animateShowRightFull(guideBookHistoryView);
                        return;
                    }
                    if ((newState != 1 && newState != 2) || ShortVideoFragment.this.getIsCloseLaseView() || (fragmentShortVideoLayoutBindingAccess$getBinding2 = ShortVideoFragment.access$getBinding(ShortVideoFragment.this)) == null || (guideBookHistoryView2 = fragmentShortVideoLayoutBindingAccess$getBinding2.f11536) == null) {
                        return;
                    }
                    ConvertExtKt.animateHideLeftFull(guideBookHistoryView2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((ShortVideoVM) getMViewModel()).initData();
        ((ShortVideoVM) getMViewModel()).getLastRead();
        ((ShortVideoVM) getMViewModel()).getHomePageTaskList();
        ((ShortVideoVM) getMViewModel()).getHomePageFloatInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.ShortVideoFragment$observe$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ShortVideoFragment.access$getMViewModel(this.this$0).initData();
                ShortVideoFragment.access$getMViewModel(this.this$0).getHomePageTaskList();
                ShortVideoFragment.access$getMViewModel(this.this$0).getHomePageFloatInfo();
            }
        });
        ShortVideoVM shortVideoVM = (ShortVideoVM) getMViewModel();
        shortVideoVM.getVmGetHomePageTaskListResp().observe(getViewLifecycleOwner(), new ShortVideoFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.lI丨lii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.observe$lambda$67$lambda$49(this.f10072ill, (GetHomePageTaskListResp) obj);
            }
        }));
        shortVideoVM.getVmShortVideoList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.video.iIi1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShortVideoFragment.observe$lambda$67$lambda$51(this.f28204IL1Iii, (List) obj);
            }
        });
        shortVideoVM.getVmloadMoreShortVideoList().observe(getViewLifecycleOwner(), new ShortVideoFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.iIlLiL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.observe$lambda$67$lambda$53(this.f10058ill, (List) obj);
            }
        }));
        shortVideoVM.getVmLastReadResp().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.video.I11li1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShortVideoFragment.observe$lambda$67$lambda$58(this.f28195IL1Iii, (ShortVideoPlay) obj);
            }
        });
        shortVideoVM.getVmHomePageFloatInfoResp().observe(getViewLifecycleOwner(), new ShortVideoFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.I11L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.observe$lambda$67$lambda$62(this.f9948ill, (GetHomePageFloatInfoResp) obj);
            }
        }));
        shortVideoVM.getVmUserFirstTaskInfoResp().observe(getViewLifecycleOwner(), new ShortVideoFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.llliI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortVideoFragment.observe$lambda$67$lambda$66(this.f10074ill, (GetUserFirstTaskInfoResp) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding != null && (recyclerView = fragmentShortVideoLayoutBinding.f28566LLL) != null) {
            recyclerView.stopScroll();
            recyclerView.setItemAnimator(null);
            recyclerView.setAdapter(null);
        }
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        RecyclerView recyclerView;
        super.onPause();
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding != null && (recyclerView = fragmentShortVideoLayoutBinding.f28566LLL) != null) {
            recyclerView.stopScroll();
            recyclerView.suppressLayout(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        RecyclerView recyclerView;
        super.onResume();
        if (!this.isCloseLaseView) {
            ((ShortVideoVM) getMViewModel()).getLastRead();
        }
        FragmentShortVideoLayoutBinding fragmentShortVideoLayoutBinding = (FragmentShortVideoLayoutBinding) getBinding();
        if (fragmentShortVideoLayoutBinding != null && (recyclerView = fragmentShortVideoLayoutBinding.f28566LLL) != null) {
            recyclerView.suppressLayout(false);
        }
    }
}
