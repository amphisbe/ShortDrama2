package com.novelah.page.follow;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.FollowBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentAllFollowLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.widget.RoundImageView;
import iLl.IL;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0014J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0014J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/novelah/page/follow/AllFollowFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/follow/AllFollowViewModel;", "Lcom/novelah/storyon/databinding/FragmentAllFollowLayoutBinding;", "<init>", "()V", "getLayoutRes", "", "dateList", "", "", "getDateList", "()Ljava/util/List;", "setDateList", "(Ljava/util/List;)V", "shouldRefresh", "", "getShouldRefresh", "()Z", "setShouldRefresh", "(Z)V", "initView", "", "lazyInitData", "observe", "onResume", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAllFollowFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllFollowFragment.kt\ncom/novelah/page/follow/AllFollowFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n19#2,4:259\n19#2,4:263\n19#2,4:267\n19#2,4:271\n19#2,4:275\n10#2,2:279\n10#2,2:281\n243#3,6:283\n243#3,6:289\n243#3,6:295\n1#4:301\n*S KotlinDebug\n*F\n+ 1 AllFollowFragment.kt\ncom/novelah/page/follow/AllFollowFragment\n*L\n218#1:259,4\n223#1:263,4\n228#1:267,4\n232#1:271,4\n236#1:275,4\n74#1:279,2\n155#1:281,2\n61#1:283,6\n62#1:289,6\n63#1:295,6\n*E\n"})
public final class AllFollowFragment extends BaseRecyclerViewModelFragment<AllFollowViewModel, FragmentAllFollowLayoutBinding> {

    @NotNull
    private List<Object> dateList = new ArrayList();
    private boolean shouldRefresh;

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_all_follow_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(AllFollowFragment allFollowFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((AllFollowViewModel) allFollowFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$10(final AllFollowFragment allFollowFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(FollowBean.class.getModifiers());
        final int i = R$layout.item_follow_type_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(FollowBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AllFollowFragment$initView$lambda$10$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(FollowBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AllFollowFragment$initView$lambda$10$$inlined$addType$2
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
        boolean zIsInterface2 = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i2 = R$layout.item_video_rack;
        if (zIsInterface2) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AllFollowFragment$initView$lambda$10$$inlined$addType$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i3) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AllFollowFragment$initView$lambda$10$$inlined$addType$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i3) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        boolean zIsInterface3 = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i3 = R$layout.item_bookrack;
        if (zIsInterface3) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AllFollowFragment$initView$lambda$10$$inlined$addType$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i4) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AllFollowFragment$initView$lambda$10$$inlined$addType$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i4) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.follow.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllFollowFragment.initView$lambda$10$lambda$9(this.f8692ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v25, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v32, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$10$lambda$9(final AllFollowFragment allFollowFragment, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        int itemViewType = onBind.getItemViewType();
        if (itemViewType == 2131558688) {
            NovelBean novelBean = (NovelBean) onBind.getModel();
            if (novelBean.novelId != -1) {
                ((TextView) onBind.findView(R$id.tv_bookname)).setText(novelBean.name);
                ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(0);
                ((RoundImageView) onBind.findView(R$id.bookpic_iv)).m8599iILLL1(novelBean.contractOnlyOne == 1);
                FragmentActivity activity = allFollowFragment.getActivity();
                if (activity != null) {
                    ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity).m4203ILl(novelBean.getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI((ImageView) onBind.findView(R$id.bookpic_iv));
                }
            } else {
                ((TextView) onBind.findView(R$id.tv_bookname)).setText("");
                ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(4);
                ((RoundImageView) onBind.findView(R$id.bookpic_iv)).m8599iILLL1(false);
                ((RoundImageView) onBind.findView(R$id.bookpic_iv)).setImageResource(R$drawable.icon_addbook);
            }
            if (novelBean == null || novelBean.downloaded != 1) {
                ((ImageView) onBind.findView(R$id.iv_download)).setVisibility(8);
            } else {
                ((ImageView) onBind.findView(R$id.iv_download)).setVisibility(0);
            }
            ((TextView) onBind.findView(R$id.tv_bookname)).setText(((NovelBean) onBind.getModel()).name);
            onBind.findView(R$id.ll_root).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.I1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllFollowFragment.initView$lambda$10$lambda$9$lambda$8(onBind, allFollowFragment, view);
                }
            });
        } else if (itemViewType == 2131558711) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = onBind.getModel();
            onBind.findView(R$id.v_follow_line).setVisibility(onBind.getModelPosition() == 0 ? 8 : 0);
            ((TextView) onBind.findView(R$id.tv_follow_name)).setText(allFollowFragment.getString(((FollowBean) objectRef.element).getType() == 1 ? R$string.tab_short : R$string.books));
            ((TextView) onBind.findView(R$id.tv_follow_more)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllFollowFragment.initView$lambda$10$lambda$9$lambda$1(objectRef, view);
                }
            });
        } else if (itemViewType == 2131558800) {
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            ?? model = onBind.getModel();
            objectRef2.element = model;
            if (((ShortVideoPlay) model).getPlayletId() != -1) {
                ((TextView) onBind.findView(R$id.tv_bookname)).setText(((ShortVideoPlay) objectRef2.element).getPlayletName());
                ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(0);
                ((TextView) onBind.findView(R$id.tv_video_count)).setText(allFollowFragment.getString(R$string.x_episodes, String.valueOf(((ShortVideoPlay) objectRef2.element).getPlayletSum())));
                ((TextView) onBind.findView(R$id.tv_view_count)).setText(allFollowFragment.getString(R$string.key15_fd, String.valueOf(((ShortVideoPlay) objectRef2.element).getEpisodesNo()), String.valueOf(((ShortVideoPlay) objectRef2.element).getPlayletSum())));
                ((RoundImageView) onBind.findView(R$id.bookpic_iv)).m8599iILLL1(false);
                FragmentActivity activity2 = allFollowFragment.getActivity();
                if (activity2 != null) {
                    ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity2).m4203ILl(((ShortVideoPlay) objectRef2.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI((ImageView) onBind.findView(R$id.bookpic_iv));
                }
            } else {
                ((TextView) onBind.findView(R$id.tv_bookname)).setText("");
                ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(4);
                ((RoundImageView) onBind.findView(R$id.bookpic_iv)).m8599iILLL1(false);
                ((RoundImageView) onBind.findView(R$id.bookpic_iv)).setImageResource(R$drawable.icon_addbook);
            }
            onBind.findView(R$id.ll_root).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllFollowFragment.initView$lambda$10$lambda$9$lambda$5(onBind, objectRef2, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$17$lambda$12(AllFollowFragment allFollowFragment, List list) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        if (list != null) {
            List list2 = list;
            if (!list2.isEmpty()) {
                allFollowFragment.dateList.clear();
                allFollowFragment.dateList.addAll(list2);
                FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding = (FragmentAllFollowLayoutBinding) allFollowFragment.getBinding();
                if (fragmentAllFollowLayoutBinding != null && (recyclerView = fragmentAllFollowLayoutBinding.f11307) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<Object> getDateList() {
        return this.dateList;
    }

    public final boolean getShouldRefresh() {
        return this.shouldRefresh;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<AllFollowViewModel> getViewModelClass() {
        return AllFollowViewModel.class;
    }

    public final void setDateList(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dateList = list;
    }

    public final void setShouldRefresh(boolean z) {
        this.shouldRefresh = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ AllFollowViewModel access$getMViewModel(AllFollowFragment allFollowFragment) {
        return (AllFollowViewModel) allFollowFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$10$lambda$9$lambda$1(Ref.ObjectRef objectRef, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Follow_Tab_Change, Integer.class).I1I(Integer.valueOf(((FollowBean) objectRef.element).getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$10$lambda$9$lambda$5(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        Context context;
        ShortVideoPlay shortVideoPlay;
        if (!AbstractC3169il.I1I(view.getId()) && (context = bindingViewHolder.getContext()) != null && (shortVideoPlay = (ShortVideoPlay) objectRef.element) != null && Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, shortVideoPlay.getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$10$lambda$9$lambda$8(BindingAdapter.BindingViewHolder bindingViewHolder, AllFollowFragment allFollowFragment, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            NovelBean novelBean = (NovelBean) bindingViewHolder.getModel();
            if (novelBean.novelId == -1) {
                Context context = bindingViewHolder.getContext();
                if (context != null) {
                    HomeActivity.INSTANCE.openWithTag(context, HomeActivity.Tab_Book_City);
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.JUMP_HOME_BOOKCITY, String.class).I1I(EventUtils.NOVEL);
                    return;
                }
                return;
            }
            ((AllFollowViewModel) allFollowFragment.getMViewModel()).getNovelInfo(String.valueOf(novelBean.novelId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$17$lambda$13(AllFollowFragment allFollowFragment, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        ((AllFollowViewModel) allFollowFragment.getMViewModel()).doReading(String.valueOf(getNovelDetailInfoResp.getNovelInfo().novelId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$17$lambda$16(AllFollowViewModel allFollowViewModel, AllFollowFragment allFollowFragment, ChapterBean chapterBean) {
        List<ChapterBean> chapterList;
        NovelBean novelInfo;
        GetNovelDetailInfoResp value = allFollowViewModel.getVmNovelDetailInfoResp().getValue();
        NovelBean novelBeanI1I = null;
        if (value != null) {
            chapterList = value.getChapterList();
        } else {
            chapterList = null;
        }
        com.novelah.util.IiL.ILil().I1I("chapterBeans", chapterList);
        GetNovelDetailInfoResp value2 = allFollowViewModel.getVmNovelDetailInfoResp().getValue();
        if (value2 != null) {
            novelInfo = value2.getNovelInfo();
        } else {
            novelInfo = null;
        }
        if (novelInfo != null) {
            novelBeanI1I = IL.m10291IL().I1I(novelInfo.getNovelId());
        }
        if (novelBeanI1I != null) {
            novelInfo.setLastReadPosition(novelBeanI1I.getLastReadPosition());
            novelInfo.setHisttoryChapterNum(novelBeanI1I.getHisttoryChapterNum());
        } else if (novelInfo != null) {
            novelInfo.setHisttoryChapterNum(chapterBean.getChapterNo());
        }
        if (novelInfo != null) {
            novelInfo.setHistoryChapterId(chapterBean.getNovelChapterId());
        }
        Context context = allFollowFragment.getContext();
        if (context != null) {
            ReadActivity.INSTANCE.open(context, novelInfo);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding != null) {
            return fragmentAllFollowLayoutBinding.f11306ill;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding != null) {
            return fragmentAllFollowLayoutBinding.f11307;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewGrid$default;
        BindingAdapter upVar;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        PageRefreshLayout pageRefreshLayout4;
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding != null && (pageRefreshLayout4 = fragmentAllFollowLayoutBinding.f11306ill) != null) {
            pageRefreshLayout4.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding2 = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding2 != null && (pageRefreshLayout3 = fragmentAllFollowLayoutBinding2.f11306ill) != null) {
            pageRefreshLayout3.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding3 = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding3 != null && (pageRefreshLayout2 = fragmentAllFollowLayoutBinding3.f11306ill) != null) {
            pageRefreshLayout2.setErrorLayout(R$layout.error_view_night);
        }
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding4 = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding4 != null && (pageRefreshLayout = fragmentAllFollowLayoutBinding4.f11306ill) != null) {
            pageRefreshLayout.onRefresh(new Function1() { // from class: com.novelah.page.follow.I丨iL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AllFollowFragment.initView$lambda$0(this.f8658ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding5 = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding5 != null && (recyclerView2 = fragmentAllFollowLayoutBinding5.f11307) != null && (recyclerViewGrid$default = RecyclerUtilsKt.grid$default(recyclerView2, 3, 0, false, false, 14, null)) != null && (upVar = RecyclerUtilsKt.setup(recyclerViewGrid$default, new Function2() { // from class: com.novelah.page.follow.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AllFollowFragment.initView$lambda$10(this.f8669ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        })) != null) {
            upVar.setModels(this.dateList);
        }
        FragmentAllFollowLayoutBinding fragmentAllFollowLayoutBinding6 = (FragmentAllFollowLayoutBinding) getBinding();
        if (fragmentAllFollowLayoutBinding6 != null && (recyclerView = fragmentAllFollowLayoutBinding6.f11307) != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.novelah.page.follow.AllFollowFragment.initView.3
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                return AllFollowFragment.this.getDateList().get(position) instanceof FollowBean ? 3 : 1;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((AllFollowViewModel) getMViewModel()).initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        final AllFollowViewModel allFollowViewModel = (AllFollowViewModel) getMViewModel();
        allFollowViewModel.getVmDateList().observe(getViewLifecycleOwner(), new AllFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllFollowFragment.observe$lambda$17$lambda$12(this.f8657ill, (List) obj);
            }
        }));
        allFollowViewModel.getVmNovelDetailInfoResp().observe(getViewLifecycleOwner(), new AllFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllFollowFragment.observe$lambda$17$lambda$13(this.f8687ill, (GetNovelDetailInfoResp) obj);
            }
        }));
        allFollowViewModel.getVmReadingChapterBean().observe(getViewLifecycleOwner(), new AllFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllFollowFragment.observe$lambda$17$lambda$16(allFollowViewModel, this, (ChapterBean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.follow.AllFollowFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).longValue();
                this.this$0.setShouldRefresh(true);
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.follow.AllFollowFragment$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).longValue();
                this.this$0.setShouldRefresh(true);
            }
        });
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, Object.class).mo15763IL(viewLifecycleOwner3, new Observer() { // from class: com.novelah.page.follow.AllFollowFragment$observe$$inlined$observe$3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                AllFollowFragment.access$getMViewModel(this.this$0).initData();
            }
        });
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner4, new Observer() { // from class: com.novelah.page.follow.AllFollowFragment$observe$$inlined$observe$4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                AllFollowFragment.access$getMViewModel(this.this$0).initData();
            }
        });
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Logout_Success, Object.class).mo15763IL(viewLifecycleOwner5, new Observer() { // from class: com.novelah.page.follow.AllFollowFragment$observe$$inlined$observe$5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                AllFollowFragment.access$getMViewModel(this.this$0).initData();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.shouldRefresh) {
            ((AllFollowViewModel) getMViewModel()).initData();
            this.shouldRefresh = false;
        }
    }
}
