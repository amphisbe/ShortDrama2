package com.novelah.page.history.video;

import LlIILI.IL1Iii;
import android.content.Context;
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
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentViewHistoryBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0014J\b\u0010\u001e\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0014J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006&"}, d2 = {"Lcom/novelah/page/history/video/ViewVideoHistoryFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/history/video/ViewVideoHistoryVM;", "Lcom/novelah/storyon/databinding/FragmentViewHistoryBinding;", "<init>", "()V", "readHistoryBeanList", "", "Lcom/novelah/net/response/ShortVideoPlay;", "getReadHistoryBeanList", "()Ljava/util/List;", "setReadHistoryBeanList", "(Ljava/util/List;)V", "isEditHis", "", "()Z", "setEditHis", "(Z)V", "isHisSelectAll", "setHisSelectAll", "getLayoutRes", "", "initView", "", "showEditState", "showNothingState", "areAllSelected", "getSelectCount", "editBottomAllState", "lazyInitData", "onResume", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewVideoHistoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewVideoHistoryFragment.kt\ncom/novelah/page/history/video/ViewVideoHistoryFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,249:1\n10#2,2:250\n10#2,2:252\n19#2,4:261\n10#2,2:265\n10#2,2:267\n1734#3,3:254\n1782#3,4:257\n1863#3,2:275\n774#3:277\n865#3,2:278\n1628#3,3:280\n243#4,6:269\n*S KotlinDebug\n*F\n+ 1 ViewVideoHistoryFragment.kt\ncom/novelah/page/history/video/ViewVideoHistoryFragment\n*L\n170#1:250,2\n176#1:252,2\n229#1:261,4\n90#1:265,2\n96#1:267,2\n180#1:254,3\n184#1:257,4\n128#1:275,2\n138#1:277\n138#1:278,2\n139#1:280,3\n54#1:269,6\n*E\n"})
public final class ViewVideoHistoryFragment extends BaseRecyclerViewModelFragment<ViewVideoHistoryVM, FragmentViewHistoryBinding> {
    private boolean isEditHis;
    private boolean isHisSelectAll;

    @NotNull
    private List<ShortVideoPlay> readHistoryBeanList = new ArrayList();

    private final void showNothingState() {
        this.isEditHis = false;
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).I1I(Boolean.FALSE);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_view_history;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
    }

    private final boolean areAllSelected() {
        if (this.readHistoryBeanList.isEmpty()) {
            return false;
        }
        List<ShortVideoPlay> list = this.readHistoryBeanList;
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

    private final int getSelectCount() {
        List<ShortVideoPlay> list = this.readHistoryBeanList;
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
    public static final Unit initView$lambda$0(ViewVideoHistoryFragment viewVideoHistoryFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((ViewVideoHistoryVM) viewVideoHistoryFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(ViewVideoHistoryFragment viewVideoHistoryFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((ViewVideoHistoryVM) viewVideoHistoryFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final ViewVideoHistoryFragment viewVideoHistoryFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i = R$layout.item_short_video_his_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.history.video.ViewVideoHistoryFragment$initView$lambda$7$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.history.video.ViewVideoHistoryFragment$initView$lambda$7$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.history.video.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewVideoHistoryFragment.initView$lambda$7$lambda$4(this.f8853ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_book_item, new Function2() { // from class: com.novelah.page.history.video.iI丨LLL1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ViewVideoHistoryFragment.initView$lambda$7$lambda$6(this.f8851ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, android.view.View] */
    public static final Unit initView$lambda$7$lambda$4(final ViewVideoHistoryFragment viewVideoHistoryFragment, BindingAdapter.BindingViewHolder onBind) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((ShortVideoPlay) objectRef.element).getPlayletName());
        ((TextView) onBind.findView(R$id.tv_video_count)).setText(viewVideoHistoryFragment.getString(R$string.key15_fd, String.valueOf(((ShortVideoPlay) objectRef.element).getEpisodesNo()), String.valueOf(((ShortVideoPlay) objectRef.element).getPlayletSum())));
        View viewFindView = onBind.findView(R$id.iv_book);
        RoundImageView roundImageView = (RoundImageView) viewFindView;
        if ((roundImageView.getTag() == null || !Intrinsics.areEqual(roundImageView.getTag(), ((ShortVideoPlay) objectRef.element).getPhoto())) && (activity = viewVideoHistoryFragment.getActivity()) != null) {
            ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity).m4203ILl(((ShortVideoPlay) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) viewFindView);
            roundImageView.setTag(((ShortVideoPlay) objectRef.element).getPhoto());
        }
        roundImageView.m8599iILLL1(false);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? FindView = onBind.findView(R$id.iv_follow);
        objectRef2.element = FindView;
        ((ImageView) FindView).setImageResource(((ShortVideoPlay) objectRef.element).playletCollect == 1 ? R$drawable.icon_follow_yes_line : R$drawable.icon_follow_no_line);
        if (viewVideoHistoryFragment.isEditHis) {
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(0);
            ((ImageView) objectRef2.element).setVisibility(8);
            ((ImageView) onBind.findView(R$id.iv_select)).setImageResource(((ShortVideoPlay) objectRef.element).isSelect ? R$drawable.icon_follow_select_yes : R$drawable.icon_follow_select_all_no);
        } else {
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
            ((ImageView) objectRef2.element).setVisibility(0);
        }
        ((ImageView) objectRef2.element).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.video.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewVideoHistoryFragment.initView$lambda$7$lambda$4$lambda$3(objectRef, viewVideoHistoryFragment, objectRef2, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$4$lambda$3(Ref.ObjectRef objectRef, ViewVideoHistoryFragment viewVideoHistoryFragment, Ref.ObjectRef objectRef2, View view) {
        int i = ((ShortVideoPlay) objectRef.element).playletCollect;
        int i2 = R$drawable.icon_follow_no_line;
        if (i == 1) {
            ((ViewVideoHistoryVM) viewVideoHistoryFragment.getMViewModel()).removePlayletFavorites(((ShortVideoPlay) objectRef.element).getPlayletId());
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Long.valueOf(((ShortVideoPlay) objectRef.element).getPlayletId()));
            ILLIi.I1I(viewVideoHistoryFragment.requireContext(), viewVideoHistoryFragment.getString(R$string.key6_dg));
            T t = objectRef.element;
            ((ShortVideoPlay) t).playletCollect = 0;
            ImageView imageView = (ImageView) objectRef2.element;
            if (((ShortVideoPlay) t).playletCollect == 1) {
                i2 = 2131232131;
            }
            imageView.setImageResource(i2);
            return;
        }
        ((ViewVideoHistoryVM) viewVideoHistoryFragment.getMViewModel()).addMyCollect(((ShortVideoPlay) objectRef.element).getPlayletId());
        Bus bus2 = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).I1I(Long.valueOf(((ShortVideoPlay) objectRef.element).getPlayletId()));
        ILLIi.I1I(viewVideoHistoryFragment.requireContext(), viewVideoHistoryFragment.getString(R$string.key5_dg));
        T t2 = objectRef.element;
        ((ShortVideoPlay) t2).playletCollect = 1;
        ImageView imageView2 = (ImageView) objectRef2.element;
        if (((ShortVideoPlay) t2).playletCollect == 1) {
            i2 = 2131232131;
        }
        imageView2.setImageResource(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$6(ViewVideoHistoryFragment viewVideoHistoryFragment, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        Object model = onClick.getModel();
        if (viewVideoHistoryFragment.isEditHis) {
            ((ShortVideoPlay) model).isSelect = !r10.isSelect;
            bindingAdapter.notifyItemChanged(onClick.getModelPosition(), "partial_update");
            viewVideoHistoryFragment.editBottomAllState();
        } else {
            FragmentActivity activity = viewVideoHistoryFragment.getActivity();
            if (activity != null) {
                ShortVideoPlay shortVideoPlay = (ShortVideoPlay) model;
                if (Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
                    VideoActivity.Companion.open$default(VideoActivity.INSTANCE, activity, shortVideoPlay.getPlayletId(), false, 4, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.key101_nl));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$20$lambda$19(ViewVideoHistoryFragment viewVideoHistoryFragment, List list) {
        RecyclerView recyclerView;
        viewVideoHistoryFragment.readHistoryBeanList.clear();
        List<ShortVideoPlay> list2 = viewVideoHistoryFragment.readHistoryBeanList;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        if (viewVideoHistoryFragment.isEditHis) {
            viewVideoHistoryFragment.editBottomAllState();
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewVideoHistoryFragment.getBinding();
        if (fragmentViewHistoryBinding == null || (recyclerView = fragmentViewHistoryBinding.f28573LLL) == null) {
            return;
        }
        RecyclerUtilsKt.setModels(recyclerView, viewVideoHistoryFragment.readHistoryBeanList);
    }

    private final void showEditState() {
        if (this.readHistoryBeanList.size() > 0) {
            this.isEditHis = true;
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).I1I(Boolean.TRUE);
        }
    }

    @NotNull
    public final List<ShortVideoPlay> getReadHistoryBeanList() {
        return this.readHistoryBeanList;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<ViewVideoHistoryVM> getViewModelClass() {
        return ViewVideoHistoryVM.class;
    }

    /* JADX INFO: renamed from: isEditHis, reason: from getter */
    public final boolean getIsEditHis() {
        return this.isEditHis;
    }

    /* JADX INFO: renamed from: isHisSelectAll, reason: from getter */
    public final boolean getIsHisSelectAll() {
        return this.isHisSelectAll;
    }

    public final void setEditHis(boolean z) {
        this.isEditHis = z;
    }

    public final void setHisSelectAll(boolean z) {
        this.isHisSelectAll = z;
    }

    public final void setReadHistoryBeanList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.readHistoryBeanList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentViewHistoryBinding access$getBinding(ViewVideoHistoryFragment viewVideoHistoryFragment) {
        return (FragmentViewHistoryBinding) viewVideoHistoryFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ViewVideoHistoryVM access$getMViewModel(ViewVideoHistoryFragment viewVideoHistoryFragment) {
        return (ViewVideoHistoryVM) viewVideoHistoryFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void editBottomAllState() {
        TextView textView;
        ImageView imageView;
        int i;
        TextView textView2;
        int i2;
        ImageView imageView2;
        int i3;
        boolean zAreAllSelected = areAllSelected();
        this.isHisSelectAll = zAreAllSelected;
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding != null && (imageView2 = fragmentViewHistoryBinding.f11577) != null) {
            if (zAreAllSelected) {
                i3 = R$drawable.icon_follow_select_yes;
            } else {
                i3 = R$drawable.icon_follow_select_all_no;
            }
            imageView2.setImageResource(i3);
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding2 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding2 != null && (textView2 = fragmentViewHistoryBinding2.f11569I1L11L) != null) {
            if (zAreAllSelected) {
                i2 = R$string.key17_fd;
            } else {
                i2 = R$string.select_all;
            }
            textView2.setText(getString(i2));
        }
        int selectCount = getSelectCount();
        Context context = getContext();
        if (context != null) {
            FragmentViewHistoryBinding fragmentViewHistoryBinding3 = (FragmentViewHistoryBinding) getBinding();
            int i4 = 2131099822;
            if (fragmentViewHistoryBinding3 != null && (imageView = fragmentViewHistoryBinding3.f11575ill) != null) {
                if (selectCount > 0) {
                    i = 2131099798;
                } else {
                    i = 2131099822;
                }
                imageView.setColorFilter(ContextCompat.getColor(context, i));
            }
            FragmentViewHistoryBinding fragmentViewHistoryBinding4 = (FragmentViewHistoryBinding) getBinding();
            if (fragmentViewHistoryBinding4 != null && (textView = fragmentViewHistoryBinding4.f11574iI1iI) != null) {
                if (selectCount > 0) {
                    i4 = 2131099798;
                }
                textView.setTextColor(ContextCompat.getColor(context, i4));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$10(ViewVideoHistoryFragment viewVideoHistoryFragment, View view) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        if (AbstractC3169il.m8567IL(view.getId(), 300L)) {
            return;
        }
        viewVideoHistoryFragment.isHisSelectAll = !viewVideoHistoryFragment.isHisSelectAll;
        Iterator<T> it = viewVideoHistoryFragment.readHistoryBeanList.iterator();
        while (it.hasNext()) {
            ((ShortVideoPlay) it.next()).isSelect = viewVideoHistoryFragment.isHisSelectAll;
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewVideoHistoryFragment.getBinding();
        if (fragmentViewHistoryBinding != null && (recyclerView = fragmentViewHistoryBinding.f28573LLL) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        viewVideoHistoryFragment.editBottomAllState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$14(final ViewVideoHistoryFragment viewVideoHistoryFragment, View view) {
        Context context;
        if (!AbstractC3169il.m8567IL(view.getId(), 300L) && viewVideoHistoryFragment.readHistoryBeanList.size() > 0) {
            List<ShortVideoPlay> list = viewVideoHistoryFragment.readHistoryBeanList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ShortVideoPlay) obj).isSelect) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((ShortVideoPlay) it.next()).getPlayletId()));
            }
            if (!arrayList2.isEmpty() && (context = viewVideoHistoryFragment.getContext()) != null) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new DeleteContentDialog(context, viewVideoHistoryFragment.getString(R$string.key20_fd), new p183lll.ILil() { // from class: com.novelah.page.history.video.ViewVideoHistoryFragment$initView$6$1$1
                    @Override // p183lll.ILil
                    public void dismiss() {
                    }

                    @Override // p183lll.ILil
                    public void nothing() {
                        ViewVideoHistoryFragment.access$getMViewModel(this.this$0).batchDeletePlayletReadRecord(arrayList2);
                    }
                })).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$20$lambda$18(ViewVideoHistoryFragment viewVideoHistoryFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            viewVideoHistoryFragment.showEditState();
        } else {
            viewVideoHistoryFragment.showNothingState();
            FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewVideoHistoryFragment.getBinding();
            if (fragmentViewHistoryBinding != null && (pageRefreshLayout = fragmentViewHistoryBinding.f11570IIiI) != null) {
                pageRefreshLayout.autoRefresh();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding != null) {
            return fragmentViewHistoryBinding.f11570IIiI;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding != null) {
            return fragmentViewHistoryBinding.f28573LLL;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding != null && (pageRefreshLayout3 = fragmentViewHistoryBinding.f11570IIiI) != null) {
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.history.video.I丨iL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewVideoHistoryFragment.initView$lambda$0(this.f8848ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding2 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding2 != null && (pageRefreshLayout2 = fragmentViewHistoryBinding2.f11570IIiI) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.history.video.L丨1丨1丨I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewVideoHistoryFragment.initView$lambda$1(this.f8850ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding3 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding3 != null && (recyclerView = fragmentViewHistoryBinding3.f28573LLL) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.history.video.丨il
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewVideoHistoryFragment.initView$lambda$7(this.f8854ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding4 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding4 != null && (pageRefreshLayout = fragmentViewHistoryBinding4.f11570IIiI) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.history.video.ILL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewVideoHistoryFragment.initView$lambda$8((View) obj, obj2);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding5 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding5 != null && (linearLayout2 = fragmentViewHistoryBinding5.f11573LlIl) != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.video.Ll丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewVideoHistoryFragment.initView$lambda$10(this.f8849ill, view);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding6 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding6 != null && (linearLayout = fragmentViewHistoryBinding6.f11572L11) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.video.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewVideoHistoryFragment.initView$lambda$14(this.f8847ill, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ViewVideoHistoryVM viewVideoHistoryVM = (ViewVideoHistoryVM) getMViewModel();
        viewVideoHistoryVM.getVmShowSelectState().observe(getViewLifecycleOwner(), new ViewVideoHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.history.video.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewVideoHistoryFragment.observe$lambda$20$lambda$18(this.f8843ill, (Boolean) obj);
            }
        }));
        viewVideoHistoryVM.getMyReadHistoryBeanList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.history.video.I丨L
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ViewVideoHistoryFragment.observe$lambda$20$lambda$19(this.f27873IL1Iii, (List) obj);
            }
        });
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.history.video.ViewVideoHistoryFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                RelativeLayout relativeLayout;
                boolean zBooleanValue = ((Boolean) t).booleanValue();
                this.this$0.setEditHis(zBooleanValue);
                FragmentViewHistoryBinding fragmentViewHistoryBindingAccess$getBinding = ViewVideoHistoryFragment.access$getBinding(this.this$0);
                if (fragmentViewHistoryBindingAccess$getBinding != null && (relativeLayout = fragmentViewHistoryBindingAccess$getBinding.f11576lliiI1) != null) {
                    relativeLayout.setVisibility(zBooleanValue ? 0 : 8);
                }
                Iterator<T> it = this.this$0.getReadHistoryBeanList().iterator();
                while (it.hasNext()) {
                    ((ShortVideoPlay) it.next()).isSelect = false;
                }
                this.this$0.editBottomAllState();
                FragmentViewHistoryBinding fragmentViewHistoryBindingAccess$getBinding2 = ViewVideoHistoryFragment.access$getBinding(this.this$0);
                if (fragmentViewHistoryBindingAccess$getBinding2 == null || (recyclerView = fragmentViewHistoryBindingAccess$getBinding2.f28573LLL) == null || (adapter = recyclerView.getAdapter()) == null) {
                    return;
                }
                adapter.notifyDataSetChanged();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((ViewVideoHistoryVM) getMViewModel()).initData();
    }
}
