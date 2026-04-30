package com.novelah.page.follow;

import LlIILI.IL1Iii;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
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
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.follow.TabFollow;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentBookRackBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.dialog.DeleteContentDialog;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0014J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0014J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006&"}, d2 = {"Lcom/novelah/page/follow/VideoFollowFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/follow/VideoFollowViewModel;", "Lcom/novelah/storyon/databinding/FragmentBookRackBinding;", "<init>", "()V", "getLayoutRes", "", "novelBeans", "", "Lcom/novelah/net/response/ShortVideoPlay;", "getNovelBeans", "()Ljava/util/List;", "setNovelBeans", "(Ljava/util/List;)V", "shouldRefresh", "", "getShouldRefresh", "()Z", "setShouldRefresh", "(Z)V", "isEditFollow", "setEditFollow", "initView", "", "showEditState", "showNothingState", "areAllSelected", "getSelectCount", "lazyInitData", "observe", "onResume", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoFollowFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFollowFragment.kt\ncom/novelah/page/follow/VideoFollowFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,314:1\n10#2,2:315\n10#2,2:317\n10#2,2:321\n19#2,4:330\n19#2,4:334\n19#2,4:338\n19#2,4:342\n19#2,4:346\n19#2,4:350\n10#2,2:354\n10#2,2:356\n1863#3,2:319\n1734#3,3:323\n1782#3,4:326\n1734#3,3:364\n243#4,6:358\n*S KotlinDebug\n*F\n+ 1 VideoFollowFragment.kt\ncom/novelah/page/follow/VideoFollowFragment\n*L\n174#1:315,2\n175#1:317,2\n190#1:321,2\n240#1:330,4\n251#1:334,4\n280#1:338,4\n284#1:342,4\n288#1:346,4\n291#1:350,4\n122#1:354,2\n123#1:356,2\n186#1:319,2\n194#1:323,3\n198#1:326,4\n229#1:364,3\n68#1:358,6\n*E\n"})
public final class VideoFollowFragment extends BaseRecyclerViewModelFragment<VideoFollowViewModel, FragmentBookRackBinding> {
    private boolean isEditFollow;

    @NotNull
    private List<ShortVideoPlay> novelBeans = new ArrayList();
    private boolean shouldRefresh;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9$lambda$3(VideoFollowFragment videoFollowFragment, BindingAdapter.BindingViewHolder onBind) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        ShortVideoPlay shortVideoPlay = (ShortVideoPlay) onBind.getModel();
        if (shortVideoPlay.getPlayletId() != -1) {
            ((FrameLayout) onBind.findView(R$id.fl_mask)).setVisibility(0);
            ((LinearLayout) onBind.findView(R$id.ll_video_count)).setVisibility(0);
            ((TextView) onBind.findView(R$id.tv_bookname)).setText(shortVideoPlay.getPlayletName());
            ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(0);
            ((TextView) onBind.findView(R$id.tv_video_count)).setText(videoFollowFragment.getString(R$string.x_episodes, String.valueOf(shortVideoPlay.getPlayletSum())));
            ((TextView) onBind.findView(R$id.tv_view_count)).setText(videoFollowFragment.getString(R$string.key15_fd, String.valueOf(shortVideoPlay.getEpisodesNo()), String.valueOf(shortVideoPlay.getPlayletSum())));
            View viewFindView = onBind.findView(R$id.bookpic_iv);
            RoundImageView roundImageView = (RoundImageView) viewFindView;
            roundImageView.m8599iILLL1(false);
            if ((roundImageView.getTag() == null || !Intrinsics.areEqual(roundImageView.getTag(), shortVideoPlay.getPhoto())) && (activity = videoFollowFragment.getActivity()) != null) {
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity).m4203ILl(shortVideoPlay.getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m14001il()).m4194iLI((ImageView) viewFindView);
                roundImageView.setTag(shortVideoPlay.getPhoto());
            }
            if (videoFollowFragment.isEditFollow) {
                ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(0);
                ((ImageView) onBind.findView(R$id.iv_select)).setImageResource(shortVideoPlay.isSelect ? R$drawable.icon_follow_select_yes : R$drawable.icon_follow_select_no);
            } else {
                ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
            }
        } else {
            ((FrameLayout) onBind.findView(R$id.fl_mask)).setVisibility(4);
            ((LinearLayout) onBind.findView(R$id.ll_video_count)).setVisibility(4);
            ((TextView) onBind.findView(R$id.tv_bookname)).setText("");
            ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(4);
            ((RoundImageView) onBind.findView(R$id.bookpic_iv)).m8599iILLL1(false);
            ((RoundImageView) onBind.findView(R$id.bookpic_iv)).setImageResource(R$drawable.icon_addbook);
            ((TextView) onBind.findView(R$id.tv_view_count)).setText("");
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$9$lambda$7(VideoFollowFragment videoFollowFragment, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        TextView textView;
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        Object model = onClick.getModel();
        if (videoFollowFragment.isEditFollow) {
            ((ShortVideoPlay) model).isSelect = !r0.isSelect;
            bindingAdapter.notifyItemChanged(onClick.getModelPosition(), "partial_update");
            int selectCount = videoFollowFragment.getSelectCount();
            FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) videoFollowFragment.getBinding();
            if (fragmentBookRackBinding != null && (textView = fragmentBookRackBinding.f11342lliiI1) != null) {
                textView.setText(videoFollowFragment.getString(R$string.key19_fd, String.valueOf(selectCount)));
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.CHANGE_SELECT_ALL_FOLLOW, Boolean.class).I1I(Boolean.valueOf(videoFollowFragment.areAllSelected()));
            p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FOLLOW_COUNT, Integer.class).I1I(Integer.valueOf(selectCount));
        } else {
            ShortVideoPlay shortVideoPlay = (ShortVideoPlay) model;
            if (shortVideoPlay.getPlayletId() == -1) {
                Context context = onClick.getContext();
                if (context != null) {
                    HomeActivity.INSTANCE.openWithTag(context, HomeActivity.Tab_Short);
                }
                return Unit.INSTANCE;
            }
            Context context2 = onClick.getContext();
            if (context2 != null && shortVideoPlay != null && Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
                VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context2, shortVideoPlay.getPlayletId(), false, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$19$lambda$16(VideoFollowFragment videoFollowFragment, Integer num) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        TextView textView;
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) videoFollowFragment.getBinding();
        if (fragmentBookRackBinding != null && (textView = fragmentBookRackBinding.f11342lliiI1) != null) {
            textView.setText(videoFollowFragment.getString(R$string.key16_fd, num.toString()));
        }
        if (num.intValue() > 0) {
            FragmentBookRackBinding fragmentBookRackBinding2 = (FragmentBookRackBinding) videoFollowFragment.getBinding();
            if (fragmentBookRackBinding2 != null && (relativeLayout2 = fragmentBookRackBinding2.f11339L11) != null) {
                relativeLayout2.setVisibility(0);
            }
        } else {
            FragmentBookRackBinding fragmentBookRackBinding3 = (FragmentBookRackBinding) videoFollowFragment.getBinding();
            if (fragmentBookRackBinding3 != null && (relativeLayout = fragmentBookRackBinding3.f11339L11) != null) {
                relativeLayout.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showEditState() {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        TextView textView;
        TextView textView2;
        ImageView imageView;
        if (this.novelBeans.size() > 1) {
            this.isEditFollow = true;
            FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) getBinding();
            if (fragmentBookRackBinding != null && (imageView = fragmentBookRackBinding.f11341ill) != null) {
                imageView.setVisibility(4);
            }
            FragmentBookRackBinding fragmentBookRackBinding2 = (FragmentBookRackBinding) getBinding();
            if (fragmentBookRackBinding2 != null && (textView2 = fragmentBookRackBinding2.f11338IIiI) != null) {
                textView2.setVisibility(0);
            }
            List<ShortVideoPlay> list = this.novelBeans;
            list.remove(list.size() - 1);
            FragmentBookRackBinding fragmentBookRackBinding3 = (FragmentBookRackBinding) getBinding();
            if (fragmentBookRackBinding3 != null && (textView = fragmentBookRackBinding3.f11342lliiI1) != null) {
                textView.setText(getString(R$string.key19_fd, String.valueOf(getSelectCount())));
            }
            FragmentBookRackBinding fragmentBookRackBinding4 = (FragmentBookRackBinding) getBinding();
            if (fragmentBookRackBinding4 != null && (recyclerView = fragmentBookRackBinding4.f11340LlIl) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.SHOW_SELECT_DELETE_VIEW, String.class).I1I("");
            p2691lIii.IL1Iii.ILil(BusKeyKt.CHANGE_SELECT_ALL_FOLLOW, Boolean.class).I1I(Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showNothingState() {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        TextView textView;
        MutableLiveData<Integer> vmTotalCount;
        Integer value;
        TextView textView2;
        ImageView imageView;
        this.isEditFollow = false;
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding != null && (imageView = fragmentBookRackBinding.f11341ill) != null) {
            imageView.setVisibility(0);
        }
        FragmentBookRackBinding fragmentBookRackBinding2 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding2 != null && (textView2 = fragmentBookRackBinding2.f11338IIiI) != null) {
            textView2.setVisibility(4);
        }
        ShortVideoPlay shortVideoPlay = new ShortVideoPlay();
        shortVideoPlay.setPlayletId(-1L);
        this.novelBeans.add(shortVideoPlay);
        Iterator<T> it = this.novelBeans.iterator();
        while (it.hasNext()) {
            ((ShortVideoPlay) it.next()).isSelect = false;
        }
        FragmentBookRackBinding fragmentBookRackBinding3 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding3 != null && (textView = fragmentBookRackBinding3.f11342lliiI1) != null) {
            VideoFollowViewModel videoFollowViewModel = (VideoFollowViewModel) getMViewModel();
            textView.setText(getString(R$string.key16_fd, (videoFollowViewModel == null || (vmTotalCount = videoFollowViewModel.getVmTotalCount()) == null || (value = vmTotalCount.getValue()) == null) ? null : value.toString()));
        }
        FragmentBookRackBinding fragmentBookRackBinding4 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding4 != null && (recyclerView = fragmentBookRackBinding4.f11340LlIl) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.DISSHOW_SELECT_DELETE_VIEW, String.class).I1I("");
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_book_rack;
    }

    private final boolean areAllSelected() {
        if (this.novelBeans.isEmpty()) {
            return false;
        }
        List<ShortVideoPlay> list = this.novelBeans;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((ShortVideoPlay) it.next()).isSelect) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSelectCount() {
        List<ShortVideoPlay> list = this.novelBeans;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ShortVideoPlay) it.next()).isSelect && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(VideoFollowFragment videoFollowFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((VideoFollowViewModel) videoFollowFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(VideoFollowFragment videoFollowFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((VideoFollowViewModel) videoFollowFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9(final VideoFollowFragment videoFollowFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i = R$layout.item_video_rack;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.VideoFollowFragment$initView$lambda$9$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.VideoFollowFragment$initView$lambda$9$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.follow.iI丨Li丨lI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoFollowFragment.initView$lambda$9$lambda$3(this.f8677ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.follow.丨i1丨1i
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VideoFollowFragment.initView$lambda$9$lambda$7(this.f8689ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onLongClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.follow.iIilII1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VideoFollowFragment.initView$lambda$9$lambda$8(this.f8674ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9$lambda$8(VideoFollowFragment videoFollowFragment, BindingAdapter.BindingViewHolder onLongClick, int i) {
        Intrinsics.checkNotNullParameter(onLongClick, "$this$onLongClick");
        if (((ShortVideoPlay) onLongClick.getModel()).getPlayletId() == -1) {
            return Unit.INSTANCE;
        }
        if (!videoFollowFragment.isEditFollow) {
            videoFollowFragment.showEditState();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$19$lambda$18(VideoFollowFragment videoFollowFragment, List list) {
        RecyclerView recyclerView;
        videoFollowFragment.novelBeans.clear();
        List<ShortVideoPlay> list2 = videoFollowFragment.novelBeans;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        if (!videoFollowFragment.isEditFollow) {
            List list3 = list;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                ShortVideoPlay shortVideoPlay = new ShortVideoPlay();
                shortVideoPlay.setPlayletId(-1L);
                videoFollowFragment.novelBeans.add(shortVideoPlay);
            } else {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    if (((ShortVideoPlay) it.next()).getPlayletId() == -1) {
                        break;
                    }
                }
                ShortVideoPlay shortVideoPlay2 = new ShortVideoPlay();
                shortVideoPlay2.setPlayletId(-1L);
                videoFollowFragment.novelBeans.add(shortVideoPlay2);
            }
        }
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) videoFollowFragment.getBinding();
        if (fragmentBookRackBinding != null && (recyclerView = fragmentBookRackBinding.f11340LlIl) != null) {
            RecyclerUtilsKt.setModels(recyclerView, videoFollowFragment.novelBeans);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<ShortVideoPlay> getNovelBeans() {
        return this.novelBeans;
    }

    public final boolean getShouldRefresh() {
        return this.shouldRefresh;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<VideoFollowViewModel> getViewModelClass() {
        return VideoFollowViewModel.class;
    }

    /* JADX INFO: renamed from: isEditFollow, reason: from getter */
    public final boolean getIsEditFollow() {
        return this.isEditFollow;
    }

    public final void setEditFollow(boolean z) {
        this.isEditFollow = z;
    }

    public final void setNovelBeans(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.novelBeans = list;
    }

    public final void setShouldRefresh(boolean z) {
        this.shouldRefresh = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentBookRackBinding access$getBinding(VideoFollowFragment videoFollowFragment) {
        return (FragmentBookRackBinding) videoFollowFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ VideoFollowViewModel access$getMViewModel(VideoFollowFragment videoFollowFragment) {
        return (VideoFollowViewModel) videoFollowFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10(VideoFollowFragment videoFollowFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        videoFollowFragment.showEditState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$11(VideoFollowFragment videoFollowFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        videoFollowFragment.showNothingState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$19$lambda$15(VideoFollowFragment videoFollowFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            videoFollowFragment.showEditState();
        } else {
            videoFollowFragment.showNothingState();
            FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) videoFollowFragment.getBinding();
            if (fragmentBookRackBinding != null && (pageRefreshLayout = fragmentBookRackBinding.f11343) != null) {
                pageRefreshLayout.autoRefresh();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding != null) {
            return fragmentBookRackBinding.f11343;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding != null) {
            return fragmentBookRackBinding.f11340LlIl;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        TextView textView;
        ImageView imageView;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        TextView textView2;
        PageRefreshLayout pageRefreshLayout3;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding != null && (pageRefreshLayout5 = fragmentBookRackBinding.f11343) != null) {
            pageRefreshLayout5.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentBookRackBinding fragmentBookRackBinding2 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding2 != null && (pageRefreshLayout4 = fragmentBookRackBinding2.f11343) != null) {
            pageRefreshLayout4.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentBookRackBinding fragmentBookRackBinding3 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding3 != null && (pageRefreshLayout3 = fragmentBookRackBinding3.f11343) != null) {
            pageRefreshLayout3.setErrorLayout(R$layout.error_view_night);
        }
        FragmentBookRackBinding fragmentBookRackBinding4 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding4 != null && (textView2 = fragmentBookRackBinding4.f11342lliiI1) != null) {
            textView2.setText(getString(R$string.key16_fd, "0"));
        }
        FragmentBookRackBinding fragmentBookRackBinding5 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding5 != null && (pageRefreshLayout2 = fragmentBookRackBinding5.f11343) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.follow.LI丨l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VideoFollowFragment.initView$lambda$0(this.f8661ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding6 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding6 != null && (pageRefreshLayout = fragmentBookRackBinding6.f11343) != null) {
            pageRefreshLayout.onLoadMore(new Function1() { // from class: com.novelah.page.follow.iI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VideoFollowFragment.initView$lambda$1(this.f8671ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding7 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding7 != null && (recyclerView2 = fragmentBookRackBinding7.f11340LlIl) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.follow.LlLiL丨L丨
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoFollowFragment.initView$lambda$9(this.f8667ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding8 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding8 != null && (recyclerView = fragmentBookRackBinding8.f11340LlIl) != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        }
        FragmentBookRackBinding fragmentBookRackBinding9 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding9 != null && (imageView = fragmentBookRackBinding9.f11341ill) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.I丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoFollowFragment.initView$lambda$10(this.f8655ill, view);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding10 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding10 != null && (textView = fragmentBookRackBinding10.f11338IIiI) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.iiIIi丨11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoFollowFragment.initView$lambda$11(this.f8678ill, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((VideoFollowViewModel) getMViewModel()).initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        VideoFollowViewModel videoFollowViewModel = (VideoFollowViewModel) getMViewModel();
        videoFollowViewModel.getVmShowSelectState().observe(getViewLifecycleOwner(), new VideoFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.l丨丨i11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoFollowFragment.observe$lambda$19$lambda$15(this.f8688ill, (Boolean) obj);
            }
        }));
        videoFollowViewModel.getVmTotalCount().observe(getViewLifecycleOwner(), new VideoFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoFollowFragment.observe$lambda$19$lambda$16(this.f8670ill, (Integer) obj);
            }
        }));
        videoFollowViewModel.getVmNovelList().observe(getViewLifecycleOwner(), new VideoFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.ili丨11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoFollowFragment.observe$lambda$19$lambda$18(this.f8679ill, (List) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_ALL_FOLLOW, Boolean.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.follow.VideoFollowFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                TextView textView;
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                boolean zBooleanValue = ((Boolean) t).booleanValue();
                TabFollow.Companion companion = TabFollow.INSTANCE;
                if (companion.getFragmentCount() == 1 || (companion.getFragmentCount() == 4 && companion.getSelectPosition() == 1)) {
                    Iterator<T> it = this.this$0.getNovelBeans().iterator();
                    while (it.hasNext()) {
                        ((ShortVideoPlay) it.next()).isSelect = zBooleanValue;
                    }
                    FragmentBookRackBinding fragmentBookRackBindingAccess$getBinding = VideoFollowFragment.access$getBinding(this.this$0);
                    if (fragmentBookRackBindingAccess$getBinding != null && (recyclerView = fragmentBookRackBindingAccess$getBinding.f11340LlIl) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                    FragmentBookRackBinding fragmentBookRackBindingAccess$getBinding2 = VideoFollowFragment.access$getBinding(this.this$0);
                    if (fragmentBookRackBindingAccess$getBinding2 != null && (textView = fragmentBookRackBindingAccess$getBinding2.f11342lliiI1) != null) {
                        VideoFollowFragment videoFollowFragment = this.this$0;
                        textView.setText(videoFollowFragment.getString(R$string.key19_fd, String.valueOf(videoFollowFragment.getSelectCount())));
                    }
                    Bus bus2 = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FOLLOW_COUNT, Integer.class).I1I(Integer.valueOf(this.this$0.getSelectCount()));
                }
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.DELETE_SELECT_FOLLOW, Object.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.follow.VideoFollowFragment$observe$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                Context context;
                TabFollow.Companion companion = TabFollow.INSTANCE;
                if (companion.getFragmentCount() == 1 || (companion.getFragmentCount() == 4 && companion.getSelectPosition() == 1)) {
                    List<ShortVideoPlay> novelBeans = this.this$0.getNovelBeans();
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : novelBeans) {
                        if (((ShortVideoPlay) t2).isSelect) {
                            arrayList.add(t2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Long.valueOf(((ShortVideoPlay) it.next()).getPlayletId()));
                    }
                    if (arrayList2.isEmpty() || (context = this.this$0.getContext()) == null) {
                        return;
                    }
                    IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                    Boolean bool = Boolean.FALSE;
                    IL1Iii.C0067IL1Iii c0067IL1IiiM2537IL = c0067IL1Iii.Ilil(bool).m2537IL(bool);
                    String string = this.this$0.getString(R$string.key18_fd);
                    final VideoFollowFragment videoFollowFragment = this.this$0;
                    c0067IL1IiiM2537IL.ILil(new DeleteContentDialog(context, string, new p183lll.ILil() { // from class: com.novelah.page.follow.VideoFollowFragment$observe$3$1$1
                        @Override // p183lll.ILil
                        public void dismiss() {
                        }

                        @Override // p183lll.ILil
                        public void nothing() {
                            VideoFollowFragment.access$getMViewModel(videoFollowFragment).removePlayletFavorites(arrayList2);
                        }
                    })).show();
                }
            }
        });
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).mo15763IL(viewLifecycleOwner3, new Observer() { // from class: com.novelah.page.follow.VideoFollowFragment$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).longValue();
                this.this$0.setShouldRefresh(true);
            }
        });
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).mo15763IL(viewLifecycleOwner4, new Observer() { // from class: com.novelah.page.follow.VideoFollowFragment$observe$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).longValue();
                this.this$0.setShouldRefresh(true);
            }
        });
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner5, new Observer() { // from class: com.novelah.page.follow.VideoFollowFragment$observe$$inlined$observe$5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                VideoFollowFragment.access$getMViewModel(this.this$0).initData();
            }
        });
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Logout_Success, Object.class).mo15763IL(viewLifecycleOwner6, new Observer() { // from class: com.novelah.page.follow.VideoFollowFragment$observe$$inlined$observe$6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                VideoFollowFragment.access$getMViewModel(this.this$0).initData();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.shouldRefresh) {
            ((VideoFollowViewModel) getMViewModel()).initData();
            this.shouldRefresh = false;
        }
    }
}
