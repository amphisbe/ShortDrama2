package com.novelah.page.follow;

import LlIILI.IL1Iii;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.novelah.page.follow.TabFollow;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentAuthorFollowBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.dialog.DeleteContentDialog;
import com.novelah.widget.dialog.FollowDialog;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0014J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/novelah/page/follow/AuthorFollowFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/follow/AuthorFollowVM;", "Lcom/novelah/storyon/databinding/FragmentAuthorFollowBinding;", "<init>", "()V", "novelBeans", "", "Lcom/novelah/net/response/AuthorFollow;", "getNovelBeans", "()Ljava/util/List;", "setNovelBeans", "(Ljava/util/List;)V", "getLayoutRes", "", "isEditFollow", "", "()Z", "setEditFollow", "(Z)V", "initView", "", "showEditState", "showNothingState", "areAllSelected", "getSelectCount", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthorFollowFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthorFollowFragment.kt\ncom/novelah/page/follow/AuthorFollowFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,311:1\n10#2,2:312\n10#2,2:314\n10#2,2:318\n19#2,4:327\n19#2,4:331\n19#2,4:335\n19#2,4:339\n19#2,4:343\n10#2,2:347\n10#2,2:349\n10#2,2:352\n10#2,2:354\n1863#3,2:316\n1734#3,3:320\n1782#3,4:323\n1863#3,2:362\n1#4:351\n243#5,6:356\n*S KotlinDebug\n*F\n+ 1 AuthorFollowFragment.kt\ncom/novelah/page/follow/AuthorFollowFragment\n*L\n181#1:312,2\n182#1:314,2\n194#1:318,2\n238#1:327,4\n249#1:331,4\n279#1:335,4\n295#1:339,4\n298#1:343,4\n116#1:347,2\n117#1:349,2\n140#1:352,2\n130#1:354,2\n190#1:316,2\n198#1:320,3\n202#1:323,4\n230#1:362,2\n64#1:356,6\n*E\n"})
public final class AuthorFollowFragment extends BaseRecyclerViewModelFragment<AuthorFollowVM, FragmentAuthorFollowBinding> {
    private boolean isEditFollow;

    @NotNull
    private List<AuthorFollow> novelBeans = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$7$lambda$4(AuthorFollowFragment authorFollowFragment, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        TextView textView;
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        Object model = onClick.getModel();
        if (authorFollowFragment.isEditFollow) {
            ((AuthorFollow) model).setSelect(!r0.isSelect());
            bindingAdapter.notifyItemChanged(onClick.getModelPosition(), "partial_update");
            int selectCount = authorFollowFragment.getSelectCount();
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) authorFollowFragment.getBinding();
            if (fragmentAuthorFollowBinding != null && (textView = fragmentAuthorFollowBinding.f11315lliiI1) != null) {
                textView.setText(authorFollowFragment.getString(R$string.key19_fd, String.valueOf(selectCount)));
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.CHANGE_SELECT_ALL_FOLLOW, Boolean.class).I1I(Boolean.valueOf(authorFollowFragment.areAllSelected()));
            p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FOLLOW_COUNT, Integer.class).I1I(Integer.valueOf(selectCount));
        } else {
            FragmentActivity activity = authorFollowFragment.getActivity();
            if (activity != null) {
                AuthorActivity.INSTANCE.open(activity, String.valueOf(((AuthorFollow) model).getAuthonId()));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$19$lambda$15(AuthorFollowFragment authorFollowFragment, Integer num) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        TextView textView;
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) authorFollowFragment.getBinding();
        if (fragmentAuthorFollowBinding != null && (textView = fragmentAuthorFollowBinding.f11315lliiI1) != null) {
            textView.setText(authorFollowFragment.getString(R$string.key16_fd, num.toString()));
        }
        if (num.intValue() > 0) {
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding2 = (FragmentAuthorFollowBinding) authorFollowFragment.getBinding();
            if (fragmentAuthorFollowBinding2 != null && (relativeLayout2 = fragmentAuthorFollowBinding2.f11312L11) != null) {
                relativeLayout2.setVisibility(0);
            }
        } else {
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding3 = (FragmentAuthorFollowBinding) authorFollowFragment.getBinding();
            if (fragmentAuthorFollowBinding3 != null && (relativeLayout = fragmentAuthorFollowBinding3.f11312L11) != null) {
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
        if (this.novelBeans.size() > 0) {
            this.isEditFollow = true;
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) getBinding();
            if (fragmentAuthorFollowBinding != null && (imageView = fragmentAuthorFollowBinding.f11314ill) != null) {
                imageView.setVisibility(4);
            }
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding2 = (FragmentAuthorFollowBinding) getBinding();
            if (fragmentAuthorFollowBinding2 != null && (textView2 = fragmentAuthorFollowBinding2.f11311IIiI) != null) {
                textView2.setVisibility(0);
            }
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding3 = (FragmentAuthorFollowBinding) getBinding();
            if (fragmentAuthorFollowBinding3 != null && (textView = fragmentAuthorFollowBinding3.f11315lliiI1) != null) {
                textView.setText(getString(R$string.key19_fd, String.valueOf(getSelectCount())));
            }
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding4 = (FragmentAuthorFollowBinding) getBinding();
            if (fragmentAuthorFollowBinding4 != null && (recyclerView = fragmentAuthorFollowBinding4.f11313LlIl) != null && (adapter = recyclerView.getAdapter()) != null) {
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
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding != null && (imageView = fragmentAuthorFollowBinding.f11314ill) != null) {
            imageView.setVisibility(0);
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding2 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding2 != null && (textView2 = fragmentAuthorFollowBinding2.f11311IIiI) != null) {
            textView2.setVisibility(4);
        }
        Iterator<T> it = this.novelBeans.iterator();
        while (it.hasNext()) {
            ((AuthorFollow) it.next()).setSelect(false);
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding3 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding3 != null && (textView = fragmentAuthorFollowBinding3.f11315lliiI1) != null) {
            AuthorFollowVM authorFollowVM = (AuthorFollowVM) getMViewModel();
            textView.setText(getString(R$string.key16_fd, (authorFollowVM == null || (vmTotalCount = authorFollowVM.getVmTotalCount()) == null || (value = vmTotalCount.getValue()) == null) ? null : value.toString()));
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding4 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding4 != null && (recyclerView = fragmentAuthorFollowBinding4.f11313LlIl) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.DISSHOW_SELECT_DELETE_VIEW, String.class).I1I("");
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_author_follow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        TextView textView;
        ImageView imageView;
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        TextView textView2;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        PageRefreshLayout pageRefreshLayout6;
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding != null && (pageRefreshLayout6 = fragmentAuthorFollowBinding.f11316) != null) {
            pageRefreshLayout6.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding2 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding2 != null && (pageRefreshLayout5 = fragmentAuthorFollowBinding2.f11316) != null) {
            pageRefreshLayout5.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding3 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding3 != null && (pageRefreshLayout4 = fragmentAuthorFollowBinding3.f11316) != null) {
            pageRefreshLayout4.setErrorLayout(R$layout.error_view_night);
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding4 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding4 != null && (textView2 = fragmentAuthorFollowBinding4.f11315lliiI1) != null) {
            textView2.setText(getString(R$string.key16_fd, "0"));
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding5 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding5 != null && (pageRefreshLayout3 = fragmentAuthorFollowBinding5.f11316) != null) {
            pageRefreshLayout3.setEnableLoadMore(false);
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding6 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding6 != null && (pageRefreshLayout2 = fragmentAuthorFollowBinding6.f11316) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.follow.llliI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AuthorFollowFragment.initView$lambda$0(this.f8685ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding7 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding7 != null && (recyclerView2 = fragmentAuthorFollowBinding7.f11313LlIl) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.follow.丨l丨
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthorFollowFragment.initView$lambda$7(this.f8695ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding8 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding8 != null && (recyclerView = fragmentAuthorFollowBinding8.f11313LlIl) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding9 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding9 != null && (pageRefreshLayout = fragmentAuthorFollowBinding9.f11316) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.follow.丨丨丨1丨
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthorFollowFragment.initView$lambda$8((View) obj, obj2);
                }
            });
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding10 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding10 != null && (imageView = fragmentAuthorFollowBinding10.f11314ill) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.LlLI1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AuthorFollowFragment.initView$lambda$9(this.f8666ill, view);
                }
            });
        }
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding11 = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding11 == null || (textView = fragmentAuthorFollowBinding11.f11311IIiI) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.ll丨L1ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthorFollowFragment.initView$lambda$10(this.f8686ill, view);
            }
        });
    }

    private final boolean areAllSelected() {
        if (this.novelBeans.isEmpty()) {
            return false;
        }
        List<AuthorFollow> list = this.novelBeans;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSelectCount() {
        List<AuthorFollow> list = this.novelBeans;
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
    public static final Unit initView$lambda$0(AuthorFollowFragment authorFollowFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((AuthorFollowVM) authorFollowFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final AuthorFollowFragment authorFollowFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(AuthorFollow.class.getModifiers());
        final int i = R$layout.view_item_follow;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(AuthorFollow.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AuthorFollowFragment$initView$lambda$7$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(AuthorFollow.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.AuthorFollowFragment$initView$lambda$7$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.follow.I11li1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorFollowFragment.initView$lambda$7$lambda$2(this.f8647ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_root, new Function2() { // from class: com.novelah.page.follow.丨lL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthorFollowFragment.initView$lambda$7$lambda$4(this.f8693ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onClick(R$id.rl_follow, new Function2() { // from class: com.novelah.page.follow.I11L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthorFollowFragment.initView$lambda$7$lambda$6(this.f8646ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$2(AuthorFollowFragment authorFollowFragment, BindingAdapter.BindingViewHolder onBind) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        AuthorFollow authorFollow = (AuthorFollow) onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_name)).setText(authorFollow.getPenName());
        ((TextView) onBind.findView(R$id.tv_funs)).setText(String.valueOf(authorFollow.getFansNum()));
        ((TextView) onBind.findView(R$id.tv_summary)).setText(authorFollow.getHomePageIntro());
        View viewFindView = onBind.findView(R$id.iv_avatar);
        RoundImageView roundImageView = (RoundImageView) viewFindView;
        if ((roundImageView.getTag() == null || !Intrinsics.areEqual(roundImageView.getTag(), authorFollow.getAuthonPhoto())) && (activity = authorFollowFragment.getActivity()) != null) {
            ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity).m4203ILl(authorFollow.getAuthonPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m14001il()).m4194iLI((ImageView) viewFindView);
            roundImageView.setTag(authorFollow.getAuthonPhoto());
        }
        if (authorFollow.isFans()) {
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setBackgroundResource(R$drawable.bg_home_follow2);
            ((TextView) onBind.findView(R$id.tv_follow)).setText(authorFollowFragment.getResources().getText(R$string.followed));
            ((TextView) onBind.findView(R$id.tv_follow)).setTextColor(authorFollowFragment.getResources().getColor(2131101245));
            ((ImageView) onBind.findView(R$id.iv)).setVisibility(8);
        } else {
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setBackgroundResource(R$drawable.bg_home_follow);
            ((TextView) onBind.findView(R$id.tv_follow)).setText(authorFollowFragment.getResources().getText(R$string.follow));
            ((TextView) onBind.findView(R$id.tv_follow)).setTextColor(authorFollowFragment.getResources().getColor(2131100057));
            ((ImageView) onBind.findView(R$id.iv)).setVisibility(0);
        }
        if (authorFollowFragment.isEditFollow) {
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setVisibility(4);
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(0);
            ((ImageView) onBind.findView(R$id.iv_select)).setImageResource(authorFollow.isSelect() ? R$drawable.icon_follow_select_yes : R$drawable.icon_follow_select_all_no);
        } else {
            ((RelativeLayout) onBind.findView(R$id.rl_follow)).setVisibility(0);
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$7$lambda$6(final AuthorFollowFragment authorFollowFragment, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        if (!authorFollowFragment.isEditFollow) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? model = onClick.getModel();
            objectRef.element = model;
            if (((AuthorFollow) model).isFans()) {
                new IL1Iii.C0067IL1Iii(onClick.getContext()).ILil(new FollowDialog(onClick.getContext(), new FollowDialog.IL1Iii() { // from class: com.novelah.page.follow.iIlLiL
                    @Override // com.novelah.widget.dialog.FollowDialog.IL1Iii
                    public final void IL1Iii() {
                        AuthorFollowFragment.initView$lambda$7$lambda$6$lambda$5(objectRef, authorFollowFragment);
                    }
                })).show();
            } else {
                ((AuthorFollow) objectRef.element).setFans(true);
                ((AuthorFollowVM) authorFollowFragment.getMViewModel()).followAuthor(((AuthorFollow) objectRef.element).getAuthonId(), 1);
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).I1I(new FollowAuthorEvent(Integer.valueOf(((AuthorFollow) objectRef.element).getAuthonId()), ((AuthorFollow) objectRef.element).isFans()));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$5(Ref.ObjectRef objectRef, AuthorFollowFragment authorFollowFragment) {
        ((AuthorFollow) objectRef.element).setFans(false);
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).I1I(new FollowAuthorEvent(Integer.valueOf(((AuthorFollow) objectRef.element).getAuthonId()), ((AuthorFollow) objectRef.element).isFans()));
        ((AuthorFollowVM) authorFollowFragment.getMViewModel()).followAuthor(((AuthorFollow) objectRef.element).getAuthonId(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.not_following_author_yet));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$19$lambda$18(AuthorFollowFragment authorFollowFragment, List list) {
        RecyclerView recyclerView;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AuthorFollow) it.next()).setFans(true);
            }
            authorFollowFragment.novelBeans.clear();
            authorFollowFragment.novelBeans.addAll(list);
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) authorFollowFragment.getBinding();
            if (fragmentAuthorFollowBinding != null && (recyclerView = fragmentAuthorFollowBinding.f11313LlIl) != null) {
                RecyclerUtilsKt.setModels(recyclerView, authorFollowFragment.novelBeans);
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<AuthorFollow> getNovelBeans() {
        return this.novelBeans;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<AuthorFollowVM> getViewModelClass() {
        return AuthorFollowVM.class;
    }

    /* JADX INFO: renamed from: isEditFollow, reason: from getter */
    public final boolean getIsEditFollow() {
        return this.isEditFollow;
    }

    public final void setEditFollow(boolean z) {
        this.isEditFollow = z;
    }

    public final void setNovelBeans(@NotNull List<AuthorFollow> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.novelBeans = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentAuthorFollowBinding access$getBinding(AuthorFollowFragment authorFollowFragment) {
        return (FragmentAuthorFollowBinding) authorFollowFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ AuthorFollowVM access$getMViewModel(AuthorFollowFragment authorFollowFragment) {
        return (AuthorFollowVM) authorFollowFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10(AuthorFollowFragment authorFollowFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        authorFollowFragment.showNothingState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$9(AuthorFollowFragment authorFollowFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        authorFollowFragment.showEditState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$19$lambda$14(AuthorFollowFragment authorFollowFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            authorFollowFragment.showEditState();
        } else {
            authorFollowFragment.showNothingState();
            FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) authorFollowFragment.getBinding();
            if (fragmentAuthorFollowBinding != null && (pageRefreshLayout = fragmentAuthorFollowBinding.f11316) != null) {
                pageRefreshLayout.autoRefresh();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding != null) {
            return fragmentAuthorFollowBinding.f11316;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentAuthorFollowBinding fragmentAuthorFollowBinding = (FragmentAuthorFollowBinding) getBinding();
        if (fragmentAuthorFollowBinding != null) {
            return fragmentAuthorFollowBinding.f11313LlIl;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((AuthorFollowVM) getMViewModel()).initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        AuthorFollowVM authorFollowVM = (AuthorFollowVM) getMViewModel();
        authorFollowVM.getVmShowSelectState().observe(getViewLifecycleOwner(), new AuthorFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorFollowFragment.observe$lambda$19$lambda$14(this.f8664ill, (Boolean) obj);
            }
        }));
        authorFollowVM.getVmTotalCount().observe(getViewLifecycleOwner(), new AuthorFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.lI丨lii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorFollowFragment.observe$lambda$19$lambda$15(this.f8683ill, (Integer) obj);
            }
        }));
        authorFollowVM.getVmFollows().observe(getViewLifecycleOwner(), new AuthorFollowFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.iIi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthorFollowFragment.observe$lambda$19$lambda$18(this.f8673ill, (List) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_ALL_FOLLOW, Boolean.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.follow.AuthorFollowFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                TextView textView;
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                boolean zBooleanValue = ((Boolean) t).booleanValue();
                TabFollow.Companion companion = TabFollow.INSTANCE;
                if (companion.getFragmentCount() == 4 && companion.getSelectPosition() == 3) {
                    Iterator<T> it = this.this$0.getNovelBeans().iterator();
                    while (it.hasNext()) {
                        ((AuthorFollow) it.next()).setSelect(zBooleanValue);
                    }
                    FragmentAuthorFollowBinding fragmentAuthorFollowBindingAccess$getBinding = AuthorFollowFragment.access$getBinding(this.this$0);
                    if (fragmentAuthorFollowBindingAccess$getBinding != null && (recyclerView = fragmentAuthorFollowBindingAccess$getBinding.f11313LlIl) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                    FragmentAuthorFollowBinding fragmentAuthorFollowBindingAccess$getBinding2 = AuthorFollowFragment.access$getBinding(this.this$0);
                    if (fragmentAuthorFollowBindingAccess$getBinding2 != null && (textView = fragmentAuthorFollowBindingAccess$getBinding2.f11315lliiI1) != null) {
                        AuthorFollowFragment authorFollowFragment = this.this$0;
                        textView.setText(authorFollowFragment.getString(R$string.key19_fd, String.valueOf(authorFollowFragment.getSelectCount())));
                    }
                    Bus bus2 = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FOLLOW_COUNT, Integer.class).I1I(Integer.valueOf(this.this$0.getSelectCount()));
                }
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.DELETE_SELECT_FOLLOW, Object.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.follow.AuthorFollowFragment$observe$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                Context context;
                TabFollow.Companion companion = TabFollow.INSTANCE;
                if (companion.getFragmentCount() == 4 && companion.getSelectPosition() == 3) {
                    List<AuthorFollow> novelBeans = this.this$0.getNovelBeans();
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : novelBeans) {
                        if (((AuthorFollow) t2).isSelect()) {
                            arrayList.add(t2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Integer.valueOf(((AuthorFollow) it.next()).getAuthonId()));
                    }
                    if (arrayList2.isEmpty() || (context = this.this$0.getContext()) == null) {
                        return;
                    }
                    IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                    Boolean bool = Boolean.FALSE;
                    IL1Iii.C0067IL1Iii c0067IL1IiiM2537IL = c0067IL1Iii.Ilil(bool).m2537IL(bool);
                    String string = this.this$0.getString(R$string.key18_fd);
                    final AuthorFollowFragment authorFollowFragment = this.this$0;
                    c0067IL1IiiM2537IL.ILil(new DeleteContentDialog(context, string, new p183lll.ILil() { // from class: com.novelah.page.follow.AuthorFollowFragment$observe$3$1$1
                        @Override // p183lll.ILil
                        public void dismiss() {
                        }

                        @Override // p183lll.ILil
                        public void nothing() {
                            AuthorFollowFragment.access$getMViewModel(authorFollowFragment).delAuthor(arrayList2);
                        }
                    })).show();
                }
            }
        });
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Follow_State, FollowAuthorEvent.class).mo15763IL(viewLifecycleOwner3, new Observer() { // from class: com.novelah.page.follow.AuthorFollowFragment$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                List<AuthorFollow> value;
                RecyclerView recyclerView;
                BindingAdapter bindingAdapter;
                List<AuthorFollow> value2;
                FollowAuthorEvent followAuthorEvent = (FollowAuthorEvent) t;
                MutableLiveData<List<AuthorFollow>> vmFollows = AuthorFollowFragment.access$getMViewModel(this.this$0).getVmFollows();
                if (vmFollows == null || (value = vmFollows.getValue()) == null) {
                    return;
                }
                AuthorFollow authorFollow = null;
                if (value.isEmpty()) {
                    value = null;
                }
                if (value != null) {
                    MutableLiveData<List<AuthorFollow>> vmFollows2 = AuthorFollowFragment.access$getMViewModel(this.this$0).getVmFollows();
                    if (vmFollows2 != null && (value2 = vmFollows2.getValue()) != null) {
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
                        authorFollow = authorFollow;
                    }
                    if (authorFollow != null) {
                        authorFollow.setFans(followAuthorEvent.getFollowed());
                        if (followAuthorEvent.getFollowed()) {
                            authorFollow.setFansNum(authorFollow.getFansNum() + 1);
                        } else {
                            authorFollow.setFansNum(authorFollow.getFansNum() - 1);
                        }
                    }
                    FragmentAuthorFollowBinding fragmentAuthorFollowBindingAccess$getBinding = AuthorFollowFragment.access$getBinding(this.this$0);
                    if (fragmentAuthorFollowBindingAccess$getBinding == null || (recyclerView = fragmentAuthorFollowBindingAccess$getBinding.f11313LlIl) == null || (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) == null) {
                        return;
                    }
                    bindingAdapter.notifyDataSetChanged();
                }
            }
        });
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner4, new Observer() { // from class: com.novelah.page.follow.AuthorFollowFragment$observe$$inlined$observe$4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                AuthorFollowFragment.access$getMViewModel(this.this$0).initData();
            }
        });
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Logout_Success, Object.class).mo15763IL(viewLifecycleOwner5, new Observer() { // from class: com.novelah.page.follow.AuthorFollowFragment$observe$$inlined$observe$5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                AuthorFollowFragment.access$getMViewModel(this.this$0).initData();
            }
        });
    }
}
