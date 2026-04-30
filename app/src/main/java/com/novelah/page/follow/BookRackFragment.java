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
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.follow.TabFollow;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentBookRackBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.dialog.DeleteContentDialog;
import iLl.IL;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u0007H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0014J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/novelah/page/follow/BookRackFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/follow/BookRackViewModel;", "Lcom/novelah/storyon/databinding/FragmentBookRackBinding;", "<init>", "()V", "getLayoutRes", "", "novelBeans", "", "Lcom/novelah/net/response/NovelBean;", "getNovelBeans", "()Ljava/util/List;", "setNovelBeans", "(Ljava/util/List;)V", "isEditFollow", "", "()Z", "setEditFollow", "(Z)V", "initView", "", "showEditState", "showNothingState", "areAllSelected", "getSelectCount", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookRackFragment extends BaseRecyclerViewModelFragment<BookRackViewModel, FragmentBookRackBinding> {
    private boolean isEditFollow;
    private List<NovelBean> novelBeans = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$7$lambda$5(BookRackFragment bookRackFragment, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        TextView textView;
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelBean novelBean = (NovelBean) onClick.getModel();
        if (bookRackFragment.isEditFollow) {
            novelBean.isSelect = !novelBean.isSelect;
            bindingAdapter.notifyItemChanged(onClick.getModelPosition(), "partial_update");
            int selectCount = bookRackFragment.getSelectCount();
            FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) bookRackFragment.getBinding();
            if (fragmentBookRackBinding != null && (textView = fragmentBookRackBinding.f11342lliiI1) != null) {
                textView.setText(bookRackFragment.getString(R$string.key19_fd, String.valueOf(selectCount)));
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.CHANGE_SELECT_ALL_FOLLOW, Boolean.class).I1I(Boolean.valueOf(bookRackFragment.areAllSelected()));
            p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FOLLOW_COUNT, Integer.class).I1I(Integer.valueOf(selectCount));
        } else {
            if (novelBean.novelId == -1) {
                Context context = onClick.getContext();
                if (context != null) {
                    HomeActivity.INSTANCE.openWithTag(context, HomeActivity.Tab_Book_City);
                    Bus bus2 = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.JUMP_HOME_BOOKCITY, String.class).I1I(EventUtils.NOVEL);
                }
                return Unit.INSTANCE;
            }
            ((BookRackViewModel) bookRackFragment.getMViewModel()).getNovelInfo(String.valueOf(novelBean.novelId));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$23$lambda$14(BookRackFragment bookRackFragment, Integer num) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        TextView textView;
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) bookRackFragment.getBinding();
        if (fragmentBookRackBinding != null && (textView = fragmentBookRackBinding.f11342lliiI1) != null) {
            textView.setText(bookRackFragment.getString(R$string.key16_fd, num.toString()));
        }
        if (num.intValue() > 0) {
            FragmentBookRackBinding fragmentBookRackBinding2 = (FragmentBookRackBinding) bookRackFragment.getBinding();
            if (fragmentBookRackBinding2 != null && (relativeLayout2 = fragmentBookRackBinding2.f11339L11) != null) {
                relativeLayout2.setVisibility(0);
            }
        } else {
            FragmentBookRackBinding fragmentBookRackBinding3 = (FragmentBookRackBinding) bookRackFragment.getBinding();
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
            List<NovelBean> list = this.novelBeans;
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
        NovelBean novelBean = new NovelBean();
        novelBean.novelId = -1L;
        this.novelBeans.add(novelBean);
        Iterator<T> it = this.novelBeans.iterator();
        while (it.hasNext()) {
            ((NovelBean) it.next()).isSelect = false;
        }
        FragmentBookRackBinding fragmentBookRackBinding3 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding3 != null && (textView = fragmentBookRackBinding3.f11342lliiI1) != null) {
            BookRackViewModel bookRackViewModel = (BookRackViewModel) getMViewModel();
            textView.setText(getString(R$string.key16_fd, (bookRackViewModel == null || (vmTotalCount = bookRackViewModel.getVmTotalCount()) == null || (value = vmTotalCount.getValue()) == null) ? null : value.toString()));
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
        List<NovelBean> list = this.novelBeans;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((NovelBean) it.next()).isSelect) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSelectCount() {
        List<NovelBean> list = this.novelBeans;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((NovelBean) it.next()).isSelect && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(BookRackFragment bookRackFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((BookRackViewModel) bookRackFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(BookRackFragment bookRackFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((BookRackViewModel) bookRackFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final BookRackFragment bookRackFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.item_bookrack;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.BookRackFragment$initView$lambda$7$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.follow.BookRackFragment$initView$lambda$7$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.follow.LL1IL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookRackFragment.initView$lambda$7$lambda$3(this.f8663ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.follow.l1IIi1丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookRackFragment.initView$lambda$7$lambda$5(this.f8681ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onLongClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.follow.L丨1l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookRackFragment.initView$lambda$7$lambda$6(this.f8668ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$3(BookRackFragment bookRackFragment, BindingAdapter.BindingViewHolder onBind) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        NovelBean novelBean = (NovelBean) onBind.getModel();
        if (novelBean.novelId != -1) {
            ((TextView) onBind.findView(R$id.tv_bookname)).setText(novelBean.name);
            ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(0);
            View viewFindView = onBind.findView(R$id.bookpic_iv);
            RoundImageView roundImageView = (RoundImageView) viewFindView;
            roundImageView.m8599iILLL1(novelBean.contractOnlyOne == 1);
            if ((roundImageView.getTag() == null || !Intrinsics.areEqual(roundImageView.getTag(), novelBean.getPhoto())) && (activity = bookRackFragment.getActivity()) != null) {
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity).m4203ILl(novelBean.getPhoto()).m139951(R$drawable.ic_book_list_default_night)).Lil(R$drawable.ic_book_list_default_night)).m14001il()).m4194iLI((ImageView) viewFindView);
                roundImageView.setTag(novelBean.getPhoto());
            }
            if (bookRackFragment.isEditFollow) {
                ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(0);
                ((ImageView) onBind.findView(R$id.iv_select)).setImageResource(novelBean.isSelect ? R$drawable.icon_follow_select_yes : R$drawable.icon_follow_select_no);
            } else {
                ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
            }
        } else {
            ((TextView) onBind.findView(R$id.tv_bookname)).setText("");
            ((TextView) onBind.findView(R$id.tv_bookname)).setVisibility(4);
            ((RoundImageView) onBind.findView(R$id.bookpic_iv)).m8599iILLL1(false);
            ((RoundImageView) onBind.findView(R$id.bookpic_iv)).setImageResource(R$drawable.icon_addbook);
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
        }
        if (novelBean == null || novelBean.downloaded != 1) {
            ((ImageView) onBind.findView(R$id.iv_download)).setVisibility(8);
        } else {
            ((ImageView) onBind.findView(R$id.iv_download)).setVisibility(0);
        }
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((NovelBean) onBind.getModel()).name);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$6(BookRackFragment bookRackFragment, BindingAdapter.BindingViewHolder onLongClick, int i) {
        Intrinsics.checkNotNullParameter(onLongClick, "$this$onLongClick");
        if (((NovelBean) onLongClick.getModel()).novelId == -1) {
            return Unit.INSTANCE;
        }
        if (!bookRackFragment.isEditFollow) {
            bookRackFragment.showEditState();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$23$lambda$16(BookRackFragment bookRackFragment, List list) {
        RecyclerView recyclerView;
        bookRackFragment.novelBeans.clear();
        List<NovelBean> list2 = bookRackFragment.novelBeans;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        if (!bookRackFragment.isEditFollow) {
            List list3 = list;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                NovelBean novelBean = new NovelBean();
                novelBean.novelId = -1L;
                bookRackFragment.novelBeans.add(novelBean);
            } else {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    if (((NovelBean) it.next()).novelId == -1) {
                        break;
                    }
                }
                NovelBean novelBean2 = new NovelBean();
                novelBean2.novelId = -1L;
                bookRackFragment.novelBeans.add(novelBean2);
            }
        }
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) bookRackFragment.getBinding();
        if (fragmentBookRackBinding != null && (recyclerView = fragmentBookRackBinding.f11340LlIl) != null) {
            RecyclerUtilsKt.setModels(recyclerView, bookRackFragment.novelBeans);
        }
        return Unit.INSTANCE;
    }

    public final List<NovelBean> getNovelBeans() {
        return this.novelBeans;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<BookRackViewModel> getViewModelClass() {
        return BookRackViewModel.class;
    }

    /* JADX INFO: renamed from: isEditFollow, reason: from getter */
    public final boolean getIsEditFollow() {
        return this.isEditFollow;
    }

    public final void setEditFollow(boolean z) {
        this.isEditFollow = z;
    }

    public final void setNovelBeans(List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.novelBeans = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentBookRackBinding access$getBinding(BookRackFragment bookRackFragment) {
        return (FragmentBookRackBinding) bookRackFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ BookRackViewModel access$getMViewModel(BookRackFragment bookRackFragment) {
        return (BookRackViewModel) bookRackFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(BookRackFragment bookRackFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        bookRackFragment.showEditState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$9(BookRackFragment bookRackFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        bookRackFragment.showNothingState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$23$lambda$13(BookRackFragment bookRackFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            bookRackFragment.showEditState();
        } else {
            bookRackFragment.showNothingState();
            FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) bookRackFragment.getBinding();
            if (fragmentBookRackBinding != null && (pageRefreshLayout = fragmentBookRackBinding.f11343) != null) {
                pageRefreshLayout.autoRefresh();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$23$lambda$17(BookRackFragment bookRackFragment, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        ((BookRackViewModel) bookRackFragment.getMViewModel()).doReading(String.valueOf(getNovelDetailInfoResp.getNovelInfo().novelId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$23$lambda$20(BookRackViewModel bookRackViewModel, BookRackFragment bookRackFragment, ChapterBean chapterBean) {
        List<ChapterBean> chapterList;
        NovelBean novelInfo;
        GetNovelDetailInfoResp value = bookRackViewModel.getVmNovelDetailInfoResp().getValue();
        NovelBean novelBeanI1I = null;
        if (value != null) {
            chapterList = value.getChapterList();
        } else {
            chapterList = null;
        }
        com.novelah.util.IiL.ILil().I1I("chapterBeans", chapterList);
        GetNovelDetailInfoResp value2 = bookRackViewModel.getVmNovelDetailInfoResp().getValue();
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
        Context context = bookRackFragment.getContext();
        if (context != null) {
            ReadActivity.INSTANCE.open(context, novelInfo);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$23$lambda$22(BookRackFragment bookRackFragment, NovelBean novelBean) {
        Context context = bookRackFragment.getContext();
        if (context != null) {
            ReadActivity.INSTANCE.open(context, novelBean);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentBookRackBinding fragmentBookRackBinding = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding != null) {
            return fragmentBookRackBinding.f11343;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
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
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.follow.丨iI丨丨LLl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookRackFragment.initView$lambda$0(this.f8691ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding6 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding6 != null && (pageRefreshLayout = fragmentBookRackBinding6.f11343) != null) {
            pageRefreshLayout.onLoadMore(new Function1() { // from class: com.novelah.page.follow.I丨Ii
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookRackFragment.initView$lambda$1(this.f8656ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding7 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding7 != null && (recyclerView2 = fragmentBookRackBinding7.f11340LlIl) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.follow.LI丨丨l丨l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BookRackFragment.initView$lambda$7(this.f8662ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding8 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding8 != null && (recyclerView = fragmentBookRackBinding8.f11340LlIl) != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        }
        FragmentBookRackBinding fragmentBookRackBinding9 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding9 != null && (imageView = fragmentBookRackBinding9.f11341ill) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.il丨l丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookRackFragment.initView$lambda$8(this.f8680ill, view);
                }
            });
        }
        FragmentBookRackBinding fragmentBookRackBinding10 = (FragmentBookRackBinding) getBinding();
        if (fragmentBookRackBinding10 != null && (textView = fragmentBookRackBinding10.f11338IIiI) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.丨丨丨丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookRackFragment.initView$lambda$9(this.f8699ill, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((BookRackViewModel) getMViewModel()).initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        final BookRackViewModel bookRackViewModel = (BookRackViewModel) getMViewModel();
        bookRackViewModel.getVmShowSelectState().observe(getViewLifecycleOwner(), new BookRackFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.L11丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookRackFragment.observe$lambda$23$lambda$13(this.f8659ill, (Boolean) obj);
            }
        }));
        bookRackViewModel.getVmTotalCount().observe(getViewLifecycleOwner(), new BookRackFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.LlIl丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookRackFragment.observe$lambda$23$lambda$14(this.f8665ill, (Integer) obj);
            }
        }));
        bookRackViewModel.getVmNovelList().observe(getViewLifecycleOwner(), new BookRackFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.L11丨丨丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookRackFragment.observe$lambda$23$lambda$16(this.f8660ill, (List) obj);
            }
        }));
        bookRackViewModel.getVmNovelDetailInfoResp().observe(getViewLifecycleOwner(), new BookRackFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.丨丨LLlI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookRackFragment.observe$lambda$23$lambda$17(this.f8698ill, (GetNovelDetailInfoResp) obj);
            }
        }));
        bookRackViewModel.getVmReadingChapterBean().observe(getViewLifecycleOwner(), new BookRackFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.丨丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookRackFragment.observe$lambda$23$lambda$20(bookRackViewModel, this, (ChapterBean) obj);
            }
        }));
        bookRackViewModel.getVmReadingNovelBean().observe(getViewLifecycleOwner(), new BookRackFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.follow.llI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookRackFragment.observe$lambda$23$lambda$22(this.f8684ill, (NovelBean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_ALL_FOLLOW, Boolean.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.follow.BookRackFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                TextView textView;
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                boolean zBooleanValue = ((Boolean) t).booleanValue();
                TabFollow.Companion companion = TabFollow.INSTANCE;
                if (companion.getFragmentCount() == 4 && companion.getSelectPosition() == 2) {
                    Iterator<T> it = this.this$0.getNovelBeans().iterator();
                    while (it.hasNext()) {
                        ((NovelBean) it.next()).isSelect = zBooleanValue;
                    }
                    FragmentBookRackBinding fragmentBookRackBindingAccess$getBinding = BookRackFragment.access$getBinding(this.this$0);
                    if (fragmentBookRackBindingAccess$getBinding != null && (recyclerView = fragmentBookRackBindingAccess$getBinding.f11340LlIl) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                    FragmentBookRackBinding fragmentBookRackBindingAccess$getBinding2 = BookRackFragment.access$getBinding(this.this$0);
                    if (fragmentBookRackBindingAccess$getBinding2 != null && (textView = fragmentBookRackBindingAccess$getBinding2.f11342lliiI1) != null) {
                        BookRackFragment bookRackFragment = this.this$0;
                        textView.setText(bookRackFragment.getString(R$string.key19_fd, String.valueOf(bookRackFragment.getSelectCount())));
                    }
                    Bus bus2 = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FOLLOW_COUNT, Integer.class).I1I(Integer.valueOf(this.this$0.getSelectCount()));
                }
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.DELETE_SELECT_FOLLOW, Object.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.follow.BookRackFragment$observe$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                Context context;
                TabFollow.Companion companion = TabFollow.INSTANCE;
                if (companion.getFragmentCount() == 4 && companion.getSelectPosition() == 2) {
                    List<NovelBean> novelBeans = this.this$0.getNovelBeans();
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : novelBeans) {
                        if (((NovelBean) t2).isSelect) {
                            arrayList.add(t2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Long.valueOf(((NovelBean) it.next()).novelId));
                    }
                    if (arrayList2.isEmpty() || (context = this.this$0.getContext()) == null) {
                        return;
                    }
                    IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                    Boolean bool = Boolean.FALSE;
                    IL1Iii.C0067IL1Iii c0067IL1IiiM2537IL = c0067IL1Iii.Ilil(bool).m2537IL(bool);
                    String string = this.this$0.getString(R$string.key18_fd);
                    final BookRackFragment bookRackFragment = this.this$0;
                    c0067IL1IiiM2537IL.ILil(new DeleteContentDialog(context, string, new p183lll.ILil() { // from class: com.novelah.page.follow.BookRackFragment$observe$3$1$1
                        @Override // p183lll.ILil
                        public void dismiss() {
                        }

                        @Override // p183lll.ILil
                        public void nothing() {
                            BookRackFragment.access$getMViewModel(bookRackFragment).delBookRack(arrayList2);
                        }
                    })).show();
                }
            }
        });
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, Object.class).mo15763IL(viewLifecycleOwner3, new Observer() { // from class: com.novelah.page.follow.BookRackFragment$observe$$inlined$observe$3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BookRackFragment.access$getMViewModel(this.this$0).initData();
            }
        });
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner4, new Observer() { // from class: com.novelah.page.follow.BookRackFragment$observe$$inlined$observe$4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BookRackFragment.access$getMViewModel(this.this$0).initData();
            }
        });
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Logout_Success, Object.class).mo15763IL(viewLifecycleOwner5, new Observer() { // from class: com.novelah.page.follow.BookRackFragment$observe$$inlined$observe$5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                BookRackFragment.access$getMViewModel(this.this$0).initData();
            }
        });
    }
}
