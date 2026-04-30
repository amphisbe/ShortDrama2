package com.novelah.page.bookCity.bookType;

import android.os.Bundle;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.NovelBean;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.FragmentTypeNovelBinding;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0014J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/novelah/page/bookCity/bookType/BookTypeFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/bookCity/bookType/BookTypeVM;", "Lcom/novelah/storyon/databinding/FragmentTypeNovelBinding;", "<init>", "()V", "getLayoutRes", "", "mCatalogid", "", "initView", "", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookTypeFragment extends BaseRecyclerViewModelFragment<BookTypeVM, FragmentTypeNovelBinding> {
    private String mCatalogid = "";

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_type_novel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(BookTypeFragment bookTypeFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((BookTypeVM) bookTypeFragment.getMViewModel()).initData(bookTypeFragment.mCatalogid);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(BookTypeFragment bookTypeFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((BookTypeVM) bookTypeFragment.getMViewModel()).loadMore(bookTypeFragment.mCatalogid);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.item_new_list_main_new;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.bookType.BookTypeFragment$initView$lambda$4$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookCity.bookType.BookTypeFragment$initView$lambda$4$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.bookType.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTypeFragment.initView$lambda$4$lambda$2((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_book_item, new Function2() { // from class: com.novelah.page.bookCity.bookType.iI丨LLL1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookTypeFragment.initView$lambda$4$lambda$3((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4$lambda$2(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        NovelBean novelBean = (NovelBean) onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(novelBean.name);
        ((TextView) onBind.findView(R$id.tv_bookauthor)).setText(novelBean.getAuthor());
        TextView textView = (TextView) onBind.findView(R$id.tv_bookdesc);
        String summary = novelBean.getSummary();
        textView.setText(summary != null ? StringsKt.trim((CharSequence) summary).toString() : null);
        TextView textView2 = (TextView) onBind.findView(R$id.tv_state_serialization);
        TextView textView3 = (TextView) onBind.findView(R$id.tv_state_free);
        TextView textView4 = (TextView) onBind.findView(R$id.tv_state_end);
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_book);
        TagView tagView = (TagView) onBind.findView(R$id.tagView);
        textView3.setVisibility(8);
        int status = novelBean.getStatus();
        if (status == 1) {
            textView2.setVisibility(0);
            textView4.setVisibility(8);
        } else if (status != 2) {
            textView2.setVisibility(8);
            textView4.setVisibility(8);
        } else {
            textView2.setVisibility(8);
            textView4.setVisibility(0);
        }
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(novelBean.getPhoto()).m139951(R$drawable.ic_book_list_default)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(novelBean.contractOnlyOne == 1);
        tagView.setData(novelBean.labelList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4$lambda$3(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(((NovelBean) onClick.getModel()).novelId));
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<BookTypeVM> getViewModelClass() {
        return BookTypeVM.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ BookTypeVM access$getMViewModel(BookTypeFragment bookTypeFragment) {
        return (BookTypeVM) bookTypeFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$6$lambda$5(BookTypeFragment bookTypeFragment, List list) {
        RecyclerView recyclerView;
        FragmentTypeNovelBinding fragmentTypeNovelBinding = (FragmentTypeNovelBinding) bookTypeFragment.getBinding();
        if (fragmentTypeNovelBinding != null && (recyclerView = fragmentTypeNovelBinding.f11563L11) != null) {
            RecyclerUtilsKt.setModels(recyclerView, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentTypeNovelBinding fragmentTypeNovelBinding = (FragmentTypeNovelBinding) getBinding();
        if (fragmentTypeNovelBinding != null) {
            return fragmentTypeNovelBinding.f11566;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public RecyclerView getRecycleView() {
        FragmentTypeNovelBinding fragmentTypeNovelBinding = (FragmentTypeNovelBinding) getBinding();
        if (fragmentTypeNovelBinding != null) {
            return fragmentTypeNovelBinding.f11563L11;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        String string;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("catalogid");
        } else {
            string = null;
        }
        this.mCatalogid = String.valueOf(string);
        FragmentTypeNovelBinding fragmentTypeNovelBinding = (FragmentTypeNovelBinding) getBinding();
        if (fragmentTypeNovelBinding != null && (pageRefreshLayout2 = fragmentTypeNovelBinding.f11566) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.bookCity.bookType.IL1Iii
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookTypeFragment.initView$lambda$0(this.f8560ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentTypeNovelBinding fragmentTypeNovelBinding2 = (FragmentTypeNovelBinding) getBinding();
        if (fragmentTypeNovelBinding2 != null && (pageRefreshLayout = fragmentTypeNovelBinding2.f11566) != null) {
            pageRefreshLayout.onLoadMore(new Function1() { // from class: com.novelah.page.bookCity.bookType.ILil
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookTypeFragment.initView$lambda$1(this.f8561ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentTypeNovelBinding fragmentTypeNovelBinding3 = (FragmentTypeNovelBinding) getBinding();
        if (fragmentTypeNovelBinding3 != null && (recyclerView2 = fragmentTypeNovelBinding3.f11563L11) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.bookCity.bookType.I1I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BookTypeFragment.initView$lambda$4((BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentTypeNovelBinding fragmentTypeNovelBinding4 = (FragmentTypeNovelBinding) getBinding();
        if (fragmentTypeNovelBinding4 != null && (recyclerView = fragmentTypeNovelBinding4.f11563L11) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((BookTypeVM) getMViewModel()).initData(this.mCatalogid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((BookTypeVM) getMViewModel()).getVmRecentlyList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.bookCity.bookType.I丨L
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BookTypeFragment.observe$lambda$6$lambda$5(this.f27838IL1Iii, (List) obj);
            }
        });
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_City_Tab, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.bookCity.bookType.BookTypeFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BookTypeFragment.access$getMViewModel(this.this$0).initData(this.this$0.mCatalogid);
            }
        });
    }
}
