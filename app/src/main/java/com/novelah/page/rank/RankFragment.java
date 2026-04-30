package com.novelah.page.rank;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentRankBinding;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.IExposureCallback;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagRankView;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\tH\u0016¨\u0006\u0012"}, d2 = {"Lcom/novelah/page/rank/RankFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/rank/RankVM;", "Lcom/novelah/storyon/databinding/FragmentRankBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "lazyInitData", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewModelClass", "Ljava/lang/Class;", "observe", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRankFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RankFragment.kt\ncom/novelah/page/rank/RankFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,184:1\n257#2,2:185\n243#3,6:187\n243#3,6:193\n*S KotlinDebug\n*F\n+ 1 RankFragment.kt\ncom/novelah/page/rank/RankFragment\n*L\n62#1:185,2\n43#1:187,6\n44#1:193,6\n*E\n"})
public final class RankFragment extends BaseRecyclerViewModelFragment<RankVM, FragmentRankBinding> {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$5$lambda$4(RankFragment rankFragment, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        switch (onBind.getItemViewType()) {
            case R$layout.item_rank_tab /* 2131558759 */:
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = onBind.getModel();
                ((TextView) onBind.findView(R$id.tv_bookname)).setText(((ShortVideoPlay) objectRef.element).getPlayletName());
                ((TextView) onBind.findView(R$id.tv_bookauthor)).setText(rankFragment.getString(R$string.x_episodes, String.valueOf(((ShortVideoPlay) objectRef.element).getPlayletSum())));
                TextView textView = (TextView) onBind.findView(R$id.tv_state_free);
                TextView textView2 = (TextView) onBind.findView(R$id.tv_number);
                RelativeLayout relativeLayout = (RelativeLayout) onBind.findView(R$id.rl_rank_top);
                TextView textView3 = (TextView) onBind.findView(R$id.tv_number_other);
                RelativeLayout relativeLayout2 = (RelativeLayout) onBind.findView(R$id.rl_rank_other);
                RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_book);
                TagRankView tagRankView = (TagRankView) onBind.findView(R$id.tagView);
                ImageView imageView = (ImageView) onBind.findView(R$id.iv_number);
                textView.setVisibility(8);
                textView2.setText(String.valueOf(onBind.getModelPosition()));
                textView3.setText(String.valueOf(onBind.getModelPosition()));
                int modelPosition = onBind.getModelPosition();
                if (modelPosition == 1) {
                    imageView.setImageResource(R$drawable.ic_number_1);
                    relativeLayout.setVisibility(0);
                    relativeLayout2.setVisibility(8);
                } else if (modelPosition == 2) {
                    imageView.setImageResource(R$drawable.ic_number_2);
                    relativeLayout.setVisibility(0);
                    relativeLayout2.setVisibility(8);
                } else if (modelPosition != 3) {
                    relativeLayout.setVisibility(8);
                    relativeLayout2.setVisibility(0);
                } else {
                    imageView.setImageResource(R$drawable.ic_number_3);
                    relativeLayout.setVisibility(0);
                    relativeLayout2.setVisibility(8);
                }
                ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((ShortVideoPlay) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m4194iLI(roundImageView);
                tagRankView.setData(((ShortVideoPlay) objectRef.element).getPlayletTagList());
                ExposureLayout exposureLayout = (ExposureLayout) onBind.findView(R$id.exposureLayout);
                exposureLayout.setTimeLimit(2000);
                exposureLayout.setShowRatio(0.5f);
                exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.rank.RankFragment$initView$2$1$1
                    @Override // com.novelah.widget.IExposureCallback
                    public void show() {
                    }
                });
                onBind.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.rank.IL1Iii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RankFragment.initView$lambda$5$lambda$4$lambda$3(onBind, objectRef, view);
                    }
                });
                break;
            case R$layout.item_rank_title /* 2131558760 */:
                ((TextView) onBind.findView(R$id.tv_title1)).setText(onBind.getContext().getString(R$string.key12_fd));
                break;
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_rank;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(RankFragment rankFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((RankVM) rankFragment.getMViewModel()).novelRankingList();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$5(final RankFragment rankFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i = R$layout.item_rank_tab;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.rank.RankFragment$initView$lambda$5$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.rank.RankFragment$initView$lambda$5$$inlined$addType$2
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
        boolean zIsInterface2 = Modifier.isInterface(String.class.getModifiers());
        final int i2 = R$layout.item_rank_title;
        if (zIsInterface2) {
            setup.getInterfacePool().put(Reflection.typeOf(String.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.rank.RankFragment$initView$lambda$5$$inlined$addType$3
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
            setup.getTypePool().put(Reflection.typeOf(String.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.rank.RankFragment$initView$lambda$5$$inlined$addType$4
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
        setup.onBind(new Function1() { // from class: com.novelah.page.rank.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RankFragment.initView$lambda$5$lambda$4(this.f9155ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<RankVM> getViewModelClass() {
        return RankVM.class;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$5$lambda$4$lambda$3(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        ShortVideoPlay shortVideoPlay;
        Context context = bindingViewHolder.getContext();
        if (context != null && (shortVideoPlay = (ShortVideoPlay) objectRef.element) != null && Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, context, shortVideoPlay.getPlayletId(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$7$lambda$6(RankFragment rankFragment, List list) {
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNull(list);
        List list2 = list;
        if (!list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, "");
            arrayList.addAll(list2);
            FragmentRankBinding fragmentRankBinding = (FragmentRankBinding) rankFragment.getBinding();
            if (fragmentRankBinding != null && (recyclerView2 = fragmentRankBinding.f11517) != null) {
                RecyclerUtilsKt.setModels(recyclerView2, arrayList);
            }
            FragmentRankBinding fragmentRankBinding2 = (FragmentRankBinding) rankFragment.getBinding();
            if (fragmentRankBinding2 != null && (recyclerView = fragmentRankBinding2.f11517) != null) {
                recyclerView.scrollToPosition(0);
            }
        } else {
            FragmentRankBinding fragmentRankBinding3 = (FragmentRankBinding) rankFragment.getBinding();
            if (fragmentRankBinding3 != null && (pageRefreshLayout = fragmentRankBinding3.f11516ill) != null) {
                PageRefreshLayout.showEmpty$default(pageRefreshLayout, null, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentRankBinding fragmentRankBinding = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding != null) {
            return fragmentRankBinding.f11516ill;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentRankBinding fragmentRankBinding = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding != null) {
            return fragmentRankBinding.f11517;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        FragmentRankBinding fragmentRankBinding = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding != null && (pageRefreshLayout5 = fragmentRankBinding.f11516ill) != null) {
            pageRefreshLayout5.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentRankBinding fragmentRankBinding2 = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding2 != null && (pageRefreshLayout4 = fragmentRankBinding2.f11516ill) != null) {
            pageRefreshLayout4.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentRankBinding fragmentRankBinding3 = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding3 != null && (pageRefreshLayout3 = fragmentRankBinding3.f11516ill) != null) {
            pageRefreshLayout3.setErrorLayout(R$layout.error_view_night);
        }
        FragmentRankBinding fragmentRankBinding4 = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding4 != null && (pageRefreshLayout2 = fragmentRankBinding4.f11516ill) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.rank.I1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RankFragment.initView$lambda$0(this.f9152ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentRankBinding fragmentRankBinding5 = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding5 != null && (pageRefreshLayout = fragmentRankBinding5.f11516ill) != null) {
            pageRefreshLayout.setEnableLoadMore(false);
        }
        FragmentRankBinding fragmentRankBinding6 = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding6 != null && (recyclerView2 = fragmentRankBinding6.f11517) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.rank.I丨L
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RankFragment.initView$lambda$5(this.f9156ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentRankBinding fragmentRankBinding7 = (FragmentRankBinding) getBinding();
        if (fragmentRankBinding7 != null && (recyclerView = fragmentRankBinding7.f11517) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((RankVM) getMViewModel()).novelRankingList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((RankVM) getMViewModel()).getData().observe(getViewLifecycleOwner(), new RankFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.rank.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RankFragment.observe$lambda$7$lambda$6(this.f9157ill, (List) obj);
            }
        }));
    }
}
