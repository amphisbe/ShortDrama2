package com.novelah.page.history.author;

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
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.novelah.busEvent.FollowAuthorEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.AuthorFollow;
import com.novelah.page.author.AuthorActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentViewHistoryBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0014J\b\u0010\u001e\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0014J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006&"}, d2 = {"Lcom/novelah/page/history/author/ViewAuthorHistoryFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/history/author/ViewAuthorHistoryVM;", "Lcom/novelah/storyon/databinding/FragmentViewHistoryBinding;", "<init>", "()V", "authorFollows", "", "Lcom/novelah/net/response/AuthorFollow;", "getAuthorFollows", "()Ljava/util/List;", "setAuthorFollows", "(Ljava/util/List;)V", "isEditHis", "", "()Z", "setEditHis", "(Z)V", "isHisSelectAll", "setHisSelectAll", "getLayoutRes", "", "initView", "", "showEditState", "showNothingState", "areAllSelected", "getSelectCount", "editBottomAllState", "lazyInitData", "onResume", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewAuthorHistoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAuthorHistoryFragment.kt\ncom/novelah/page/history/author/ViewAuthorHistoryFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,261:1\n10#2,2:262\n10#2,2:264\n19#2,4:273\n19#2,4:277\n1734#3,3:266\n1782#3,4:269\n1863#3,2:288\n774#3:290\n865#3,2:291\n1628#3,3:293\n1#4:281\n243#5,6:282\n*S KotlinDebug\n*F\n+ 1 ViewAuthorHistoryFragment.kt\ncom/novelah/page/history/author/ViewAuthorHistoryFragment\n*L\n173#1:262,2\n179#1:264,2\n233#1:273,4\n241#1:277,4\n183#1:266,3\n187#1:269,4\n131#1:288,2\n141#1:290\n141#1:291,2\n142#1:293,3\n59#1:282,6\n*E\n"})
public final class ViewAuthorHistoryFragment extends BaseRecyclerViewModelFragment<ViewAuthorHistoryVM, FragmentViewHistoryBinding> {

    @NotNull
    private List<AuthorFollow> authorFollows = new ArrayList();
    private boolean isEditHis;
    private boolean isHisSelectAll;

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
        if (this.authorFollows.isEmpty()) {
            return false;
        }
        List<AuthorFollow> list = this.authorFollows;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((AuthorFollow) it.next()).isSelect()) {
                return false;
            }
        }
        return true;
    }

    private final int getSelectCount() {
        List<AuthorFollow> list = this.authorFollows;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((AuthorFollow) it.next()).isSelect() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(ViewAuthorHistoryFragment viewAuthorHistoryFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((ViewAuthorHistoryVM) viewAuthorHistoryFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(ViewAuthorHistoryFragment viewAuthorHistoryFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((ViewAuthorHistoryVM) viewAuthorHistoryFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final ViewAuthorHistoryFragment viewAuthorHistoryFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(AuthorFollow.class.getModifiers());
        final int i = R$layout.view_item_author;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(AuthorFollow.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.history.author.ViewAuthorHistoryFragment$initView$lambda$7$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(AuthorFollow.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.history.author.ViewAuthorHistoryFragment$initView$lambda$7$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.history.author.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewAuthorHistoryFragment.initView$lambda$7$lambda$3(this.f8817ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_root, new Function2() { // from class: com.novelah.page.history.author.Ll丨1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ViewAuthorHistoryFragment.initView$lambda$7$lambda$5(this.f8820ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onClick(R$id.rl_follow, new Function2() { // from class: com.novelah.page.history.author.ILil
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ViewAuthorHistoryFragment.initView$lambda$7$lambda$6(this.f8818ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$3(ViewAuthorHistoryFragment viewAuthorHistoryFragment, BindingAdapter.BindingViewHolder onBind) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        AuthorFollow authorFollow = (AuthorFollow) onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_name)).setText(authorFollow.getPenName());
        ((TextView) onBind.findView(R$id.tv_summary)).setText(authorFollow.getHomePageIntro());
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_avatar);
        if ((roundImageView.getTag() == null || !Intrinsics.areEqual(roundImageView.getTag(), authorFollow.getAuthonPhoto())) && (activity = viewAuthorHistoryFragment.getActivity()) != null) {
            ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity).m4203ILl(authorFollow.getAuthonPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) onBind.findView(R$id.iv_avatar));
            roundImageView.setTag(authorFollow.getAuthonPhoto());
        }
        if (authorFollow.isFans()) {
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setBackgroundResource(R$drawable.bg_follow2);
            ((TextView) onBind.findView(R$id.tv_follow)).setText(viewAuthorHistoryFragment.getResources().getText(R$string.followed));
            ((TextView) onBind.findView(R$id.tv_follow)).setTextColor(viewAuthorHistoryFragment.getResources().getColor(2131100006));
            ((ImageView) onBind.findView(R$id.iv)).setVisibility(8);
        } else {
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setBackgroundResource(R$drawable.bg_follow);
            ((TextView) onBind.findView(R$id.tv_follow)).setText(viewAuthorHistoryFragment.getResources().getText(R$string.follow));
            ((TextView) onBind.findView(R$id.tv_follow)).setTextColor(viewAuthorHistoryFragment.getResources().getColor(2131100057));
            ((ImageView) onBind.findView(R$id.iv)).setVisibility(0);
        }
        if (viewAuthorHistoryFragment.isEditHis) {
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(0);
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setVisibility(8);
            ((ImageView) onBind.findView(R$id.iv_select)).setImageResource(authorFollow.isSelect() ? R$drawable.icon_follow_select_yes : R$drawable.icon_follow_select_all_no);
        } else {
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$5(ViewAuthorHistoryFragment viewAuthorHistoryFragment, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        Object model = onClick.getModel();
        if (viewAuthorHistoryFragment.isEditHis) {
            ((AuthorFollow) model).setSelect(!r4.isSelect());
            bindingAdapter.notifyItemChanged(onClick.getModelPosition(), "partial_update");
            viewAuthorHistoryFragment.editBottomAllState();
        } else {
            FragmentActivity activity = viewAuthorHistoryFragment.getActivity();
            if (activity != null) {
                AuthorFollow authorFollow = (AuthorFollow) model;
                AuthorActivity.INSTANCE.open(activity, String.valueOf(authorFollow != null ? Integer.valueOf(authorFollow.getAuthonId()) : null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$7$lambda$6(ViewAuthorHistoryFragment viewAuthorHistoryFragment, BindingAdapter.BindingViewHolder onClick, int i) {
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        if (LoginUtil.INSTANCE.isLogin(onClick.getContext())) {
            AuthorFollow authorFollow = (AuthorFollow) onClick.getModel();
            authorFollow.setFans(!authorFollow.isFans());
            FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewAuthorHistoryFragment.getBinding();
            if (fragmentViewHistoryBinding != null && (recyclerView = fragmentViewHistoryBinding.f28573LLL) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                bindingAdapter.notifyItemChanged(onClick.getModelPosition());
            }
            ((ViewAuthorHistoryVM) viewAuthorHistoryFragment.getMViewModel()).followAuthor(authorFollow.getAuthonId(), authorFollow.isFans() ? 1 : 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.view_author));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$20$lambda$19(ViewAuthorHistoryFragment viewAuthorHistoryFragment, List list) {
        RecyclerView recyclerView;
        viewAuthorHistoryFragment.authorFollows.clear();
        List<AuthorFollow> list2 = viewAuthorHistoryFragment.authorFollows;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        if (viewAuthorHistoryFragment.isEditHis) {
            viewAuthorHistoryFragment.editBottomAllState();
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewAuthorHistoryFragment.getBinding();
        if (fragmentViewHistoryBinding == null || (recyclerView = fragmentViewHistoryBinding.f28573LLL) == null) {
            return;
        }
        RecyclerUtilsKt.setModels(recyclerView, viewAuthorHistoryFragment.authorFollows);
    }

    private final void showEditState() {
        if (this.authorFollows.size() > 0) {
            this.isEditHis = true;
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).I1I(Boolean.TRUE);
        }
    }

    @NotNull
    public final List<AuthorFollow> getAuthorFollows() {
        return this.authorFollows;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<ViewAuthorHistoryVM> getViewModelClass() {
        return ViewAuthorHistoryVM.class;
    }

    /* JADX INFO: renamed from: isEditHis, reason: from getter */
    public final boolean getIsEditHis() {
        return this.isEditHis;
    }

    /* JADX INFO: renamed from: isHisSelectAll, reason: from getter */
    public final boolean getIsHisSelectAll() {
        return this.isHisSelectAll;
    }

    public final void setAuthorFollows(@NotNull List<AuthorFollow> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.authorFollows = list;
    }

    public final void setEditHis(boolean z) {
        this.isEditHis = z;
    }

    public final void setHisSelectAll(boolean z) {
        this.isHisSelectAll = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentViewHistoryBinding access$getBinding(ViewAuthorHistoryFragment viewAuthorHistoryFragment) {
        return (FragmentViewHistoryBinding) viewAuthorHistoryFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ViewAuthorHistoryVM access$getMViewModel(ViewAuthorHistoryFragment viewAuthorHistoryFragment) {
        return (ViewAuthorHistoryVM) viewAuthorHistoryFragment.getMViewModel();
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
    public static final void initView$lambda$10(ViewAuthorHistoryFragment viewAuthorHistoryFragment, View view) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        if (AbstractC3169il.m8567IL(view.getId(), 300L)) {
            return;
        }
        viewAuthorHistoryFragment.isHisSelectAll = !viewAuthorHistoryFragment.isHisSelectAll;
        Iterator<T> it = viewAuthorHistoryFragment.authorFollows.iterator();
        while (it.hasNext()) {
            ((AuthorFollow) it.next()).setSelect(viewAuthorHistoryFragment.isHisSelectAll);
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewAuthorHistoryFragment.getBinding();
        if (fragmentViewHistoryBinding != null && (recyclerView = fragmentViewHistoryBinding.f28573LLL) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        viewAuthorHistoryFragment.editBottomAllState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$14(final ViewAuthorHistoryFragment viewAuthorHistoryFragment, View view) {
        Context context;
        if (!AbstractC3169il.m8567IL(view.getId(), 300L) && viewAuthorHistoryFragment.authorFollows.size() > 0) {
            List<AuthorFollow> list = viewAuthorHistoryFragment.authorFollows;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AuthorFollow) obj).isSelect()) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((AuthorFollow) it.next()).getAuthonId()));
            }
            if (!arrayList2.isEmpty() && (context = viewAuthorHistoryFragment.getContext()) != null) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new DeleteContentDialog(context, viewAuthorHistoryFragment.getString(R$string.key20_fd), new p183lll.ILil() { // from class: com.novelah.page.history.author.ViewAuthorHistoryFragment$initView$6$1$1
                    @Override // p183lll.ILil
                    public void dismiss() {
                    }

                    @Override // p183lll.ILil
                    public void nothing() {
                        ViewAuthorHistoryFragment.access$getMViewModel(this.this$0).batchDeleteAuthorReadRecord(arrayList2);
                    }
                })).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$20$lambda$18(ViewAuthorHistoryFragment viewAuthorHistoryFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            viewAuthorHistoryFragment.showEditState();
        } else {
            viewAuthorHistoryFragment.showNothingState();
            FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewAuthorHistoryFragment.getBinding();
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
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding != null && (pageRefreshLayout3 = fragmentViewHistoryBinding.f11570IIiI) != null) {
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.history.author.I丨L
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewAuthorHistoryFragment.initView$lambda$0(this.f8819ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding2 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding2 != null && (pageRefreshLayout2 = fragmentViewHistoryBinding2.f11570IIiI) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.history.author.l丨Li1LL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewAuthorHistoryFragment.initView$lambda$1(this.f8824ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding3 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding3 != null && (recyclerView2 = fragmentViewHistoryBinding3.f28573LLL) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.history.author.iI丨LLL1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewAuthorHistoryFragment.initView$lambda$7(this.f8823ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding4 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding4 != null && (recyclerView = fragmentViewHistoryBinding4.f28573LLL) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding5 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding5 != null && (pageRefreshLayout = fragmentViewHistoryBinding5.f11570IIiI) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.history.author.I丨iL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewAuthorHistoryFragment.initView$lambda$8((View) obj, obj2);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding6 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding6 != null && (linearLayout2 = fragmentViewHistoryBinding6.f11573LlIl) != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.author.L丨1丨1丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewAuthorHistoryFragment.initView$lambda$10(this.f8822ill, view);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding7 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding7 != null && (linearLayout = fragmentViewHistoryBinding7.f11572L11) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.author.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewAuthorHistoryFragment.initView$lambda$14(this.f8825ill, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ViewAuthorHistoryVM viewAuthorHistoryVM = (ViewAuthorHistoryVM) getMViewModel();
        viewAuthorHistoryVM.getVmShowSelectState().observe(getViewLifecycleOwner(), new ViewAuthorHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.history.author.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewAuthorHistoryFragment.observe$lambda$20$lambda$18(this.f8816ill, (Boolean) obj);
            }
        }));
        viewAuthorHistoryVM.getFollowList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.history.author.I1I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ViewAuthorHistoryFragment.observe$lambda$20$lambda$19(this.f27871IL1Iii, (List) obj);
            }
        });
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.history.author.ViewAuthorHistoryFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                List<AuthorFollow> value;
                RecyclerView recyclerView;
                BindingAdapter bindingAdapter;
                List<AuthorFollow> value2;
                FollowAuthorEvent followAuthorEvent = (FollowAuthorEvent) t;
                MutableLiveData<List<AuthorFollow>> followList = ViewAuthorHistoryFragment.access$getMViewModel(this.this$0).getFollowList();
                if (followList == null || (value = followList.getValue()) == null) {
                    return;
                }
                AuthorFollow authorFollow = null;
                if (value.isEmpty()) {
                    value = null;
                }
                if (value != null) {
                    MutableLiveData<List<AuthorFollow>> followList2 = ViewAuthorHistoryFragment.access$getMViewModel(this.this$0).getFollowList();
                    if (followList2 != null && (value2 = followList2.getValue()) != null) {
                        Iterator<T> it = value2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            T next = it.next();
                            int authonId = ((AuthorFollow) next).getAuthonId();
                            Integer authorId = followAuthorEvent.getAuthorId();
                            if (authorId != null && authonId == authorId.intValue()) {
                                authorFollow = next;
                                break;
                            }
                        }
                        AuthorFollow authorFollow2 = authorFollow;
                        if (authorFollow2 != null) {
                            authorFollow2.setFans(followAuthorEvent.getFollowed());
                        }
                    }
                    FragmentViewHistoryBinding fragmentViewHistoryBindingAccess$getBinding = ViewAuthorHistoryFragment.access$getBinding(this.this$0);
                    if (fragmentViewHistoryBindingAccess$getBinding == null || (recyclerView = fragmentViewHistoryBindingAccess$getBinding.f28573LLL) == null || (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) == null) {
                        return;
                    }
                    bindingAdapter.notifyDataSetChanged();
                }
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.history.author.ViewAuthorHistoryFragment$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                RelativeLayout relativeLayout;
                boolean zBooleanValue = ((Boolean) t).booleanValue();
                this.this$0.setEditHis(zBooleanValue);
                FragmentViewHistoryBinding fragmentViewHistoryBindingAccess$getBinding = ViewAuthorHistoryFragment.access$getBinding(this.this$0);
                if (fragmentViewHistoryBindingAccess$getBinding != null && (relativeLayout = fragmentViewHistoryBindingAccess$getBinding.f11576lliiI1) != null) {
                    relativeLayout.setVisibility(zBooleanValue ? 0 : 8);
                }
                Iterator<T> it = this.this$0.getAuthorFollows().iterator();
                while (it.hasNext()) {
                    ((AuthorFollow) it.next()).setSelect(false);
                }
                this.this$0.editBottomAllState();
                FragmentViewHistoryBinding fragmentViewHistoryBindingAccess$getBinding2 = ViewAuthorHistoryFragment.access$getBinding(this.this$0);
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
        ((ViewAuthorHistoryVM) getMViewModel()).initData();
    }
}
