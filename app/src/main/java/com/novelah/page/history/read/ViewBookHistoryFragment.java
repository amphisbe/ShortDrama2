package com.novelah.page.history.read;

import LlIILI.IL1Iii;
import android.content.Context;
import android.text.TextUtils;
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
import com.novelah.net.response.MyReadHistoryBean;
import com.novelah.net.response.NovelBean;
import com.novelah.page.read.ReadActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentViewHistoryBinding;
import com.novelah.util.AbstractC3169il;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u0014H\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0014J\b\u0010$\u001a\u00020\u001dH\u0016J\b\u0010%\u001a\u00020\u001dH\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020'H\u0014J\n\u0010(\u001a\u0004\u0018\u00010)H\u0016J\n\u0010*\u001a\u0004\u0018\u00010+H\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006,"}, d2 = {"Lcom/novelah/page/history/read/ViewBookHistoryFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/history/read/ViewBookHistoryVM;", "Lcom/novelah/storyon/databinding/FragmentViewHistoryBinding;", "<init>", "()V", "readHistoryBeanList", "", "Lcom/novelah/net/response/MyReadHistoryBean;", "getReadHistoryBeanList", "()Ljava/util/List;", "setReadHistoryBeanList", "(Ljava/util/List;)V", "tempNovelId", "", "getTempNovelId", "()J", "setTempNovelId", "(J)V", "isEditHis", "", "()Z", "setEditHis", "(Z)V", "isHisSelectAll", "setHisSelectAll", "getLayoutRes", "", "initView", "", "showEditState", "showNothingState", "areAllSelected", "getSelectCount", "editBottomAllState", "lazyInitData", "onResume", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewBookHistoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBookHistoryFragment.kt\ncom/novelah/page/history/read/ViewBookHistoryFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n10#2,2:302\n10#2,2:304\n19#2,4:313\n10#2,2:331\n1734#3,3:306\n1782#3,4:309\n1863#3,2:323\n774#3:325\n865#3,2:326\n1628#3,3:328\n243#4,6:317\n1#5:333\n*S KotlinDebug\n*F\n+ 1 ViewBookHistoryFragment.kt\ncom/novelah/page/history/read/ViewBookHistoryFragment\n*L\n177#1:302,2\n183#1:304,2\n281#1:313,4\n239#1:331,2\n187#1:306,3\n191#1:309,4\n135#1:323,2\n145#1:325\n145#1:326,2\n146#1:328,3\n61#1:317,6\n*E\n"})
public final class ViewBookHistoryFragment extends BaseRecyclerViewModelFragment<ViewBookHistoryVM, FragmentViewHistoryBinding> {
    private boolean isEditHis;
    private boolean isHisSelectAll;

    @NotNull
    private List<MyReadHistoryBean> readHistoryBeanList = new ArrayList();
    private long tempNovelId = -1;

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
        List<MyReadHistoryBean> list = this.readHistoryBeanList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((MyReadHistoryBean) it.next()).isSelect()) {
                return false;
            }
        }
        return true;
    }

    private final int getSelectCount() {
        List<MyReadHistoryBean> list = this.readHistoryBeanList;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((MyReadHistoryBean) it.next()).isSelect() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(ViewBookHistoryFragment viewBookHistoryFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((ViewBookHistoryVM) viewBookHistoryFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(ViewBookHistoryFragment viewBookHistoryFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((ViewBookHistoryVM) viewBookHistoryFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final ViewBookHistoryFragment viewBookHistoryFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(MyReadHistoryBean.class.getModifiers());
        final int i = R$layout.item_new_list;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(MyReadHistoryBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.history.read.ViewBookHistoryFragment$initView$lambda$7$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(MyReadHistoryBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.history.read.ViewBookHistoryFragment$initView$lambda$7$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.history.read.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewBookHistoryFragment.initView$lambda$7$lambda$5(this.f8837ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.history.read.丨il
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ViewBookHistoryFragment.initView$lambda$7$lambda$6(this.f8841ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$7$lambda$5(final ViewBookHistoryFragment viewBookHistoryFragment, BindingAdapter.BindingViewHolder onBind) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((MyReadHistoryBean) objectRef.element).getName());
        ((TextView) onBind.findView(R$id.tv_bookdesc)).setText(((MyReadHistoryBean) objectRef.element).getTitle());
        ((TextView) onBind.findView(R$id.tv_bookauthor)).setText(((MyReadHistoryBean) objectRef.element).getAuthor());
        if (TextUtils.isEmpty(((MyReadHistoryBean) objectRef.element).isCollect()) || !Intrinsics.areEqual(((MyReadHistoryBean) objectRef.element).isCollect(), "1")) {
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setText(viewBookHistoryFragment.getString(R$string.string_addBookShelf));
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setTextColor(viewBookHistoryFragment.getResources().getColor(2131099873));
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setBackground(viewBookHistoryFragment.getResources().getDrawable(2131233161));
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.read.I丨iL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewBookHistoryFragment.initView$lambda$7$lambda$5$lambda$3(this.f8832ill, objectRef, view);
                }
            });
        } else {
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setText(viewBookHistoryFragment.getString(R$string.continue_reading));
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setTextColor(viewBookHistoryFragment.getResources().getColor(2131100244));
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setBackground(viewBookHistoryFragment.getResources().getDrawable(2131233158));
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.read.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewBookHistoryFragment.initView$lambda$7$lambda$5$lambda$2(this.f8827ill, objectRef, view);
                }
            });
        }
        View viewFindView = onBind.findView(R$id.iv_book);
        RoundImageView roundImageView = (RoundImageView) viewFindView;
        if ((roundImageView.getTag() == null || !Intrinsics.areEqual(roundImageView.getTag(), ((MyReadHistoryBean) objectRef.element).getPhoto())) && (activity = viewBookHistoryFragment.getActivity()) != null) {
            ((IiL) ((IiL) com.bumptech.glide.ILil.llliI(activity).m4203ILl(((MyReadHistoryBean) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) viewFindView);
            roundImageView.setTag(((MyReadHistoryBean) objectRef.element).getPhoto());
        }
        roundImageView.m8599iILLL1(((MyReadHistoryBean) objectRef.element).getContractOnlyOne() == 1);
        if (viewBookHistoryFragment.isEditHis) {
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(0);
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setVisibility(8);
            ((ImageView) onBind.findView(R$id.iv_select)).setImageResource(((MyReadHistoryBean) objectRef.element).isSelect() ? R$drawable.icon_follow_select_yes : R$drawable.icon_follow_select_all_no);
        } else {
            ((ImageView) onBind.findView(R$id.iv_select)).setVisibility(8);
            ((TextView) onBind.findView(R$id.tv_addBookshelf)).setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$7$lambda$6(ViewBookHistoryFragment viewBookHistoryFragment, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        MyReadHistoryBean myReadHistoryBean = (MyReadHistoryBean) onClick.getModel();
        if (viewBookHistoryFragment.isEditHis) {
            myReadHistoryBean.setSelect(!myReadHistoryBean.isSelect());
            bindingAdapter.notifyItemChanged(onClick.getModelPosition(), "partial_update");
            viewBookHistoryFragment.editBottomAllState();
        } else {
            viewBookHistoryFragment.tempNovelId = myReadHistoryBean.getNovelId();
            ((ViewBookHistoryVM) viewBookHistoryFragment.getMViewModel()).getNovelDetail(String.valueOf(myReadHistoryBean.getNovelId()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.read_novels_will_show_here));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$27$lambda$19(ViewBookHistoryFragment viewBookHistoryFragment, List list) {
        RecyclerView recyclerView;
        viewBookHistoryFragment.readHistoryBeanList.clear();
        List<MyReadHistoryBean> list2 = viewBookHistoryFragment.readHistoryBeanList;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        if (viewBookHistoryFragment.isEditHis) {
            viewBookHistoryFragment.editBottomAllState();
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewBookHistoryFragment.getBinding();
        if (fragmentViewHistoryBinding == null || (recyclerView = fragmentViewHistoryBinding.f28573LLL) == null) {
            return;
        }
        RecyclerUtilsKt.setModels(recyclerView, viewBookHistoryFragment.readHistoryBeanList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$27$lambda$23(ViewBookHistoryFragment viewBookHistoryFragment, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        if (getNovelDetailInfoResp != null) {
            ((ViewBookHistoryVM) viewBookHistoryFragment.getMViewModel()).doReading(String.valueOf(viewBookHistoryFragment.tempNovelId), "");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$27$lambda$26(ViewBookHistoryVM viewBookHistoryVM, ViewBookHistoryFragment viewBookHistoryFragment, ChapterBean chapterBean) {
        MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp;
        GetNovelDetailInfoResp value;
        List<ChapterBean> chapterList;
        GetNovelDetailInfoResp value2;
        if (chapterBean != null) {
            MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp2 = viewBookHistoryVM.getVmNovelDetailInfoResp();
            if (((vmNovelDetailInfoResp2 == null || (value2 = vmNovelDetailInfoResp2.getValue()) == null) ? null : value2.getChapterList()) == null || !((vmNovelDetailInfoResp = viewBookHistoryVM.getVmNovelDetailInfoResp()) == null || (value = vmNovelDetailInfoResp.getValue()) == null || (chapterList = value.getChapterList()) == null || !chapterList.isEmpty())) {
                return Unit.INSTANCE;
            }
            GetNovelDetailInfoResp value3 = viewBookHistoryVM.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value3);
            com.novelah.util.IiL.ILil().I1I("chapterBeans", value3.getChapterList());
            NovelBean novelBeanI1I = IL.m10291IL().I1I(chapterBean.getNovelId());
            if (novelBeanI1I != null) {
                GetNovelDetailInfoResp value4 = viewBookHistoryVM.getVmNovelDetailInfoResp().getValue();
                Intrinsics.checkNotNull(value4);
                value4.getNovelInfo().setLastReadPosition(novelBeanI1I.getLastReadPosition());
            }
            GetNovelDetailInfoResp value5 = viewBookHistoryVM.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value5);
            value5.getNovelInfo().setHisttoryChapterNum(chapterBean.getChapterNo());
            GetNovelDetailInfoResp value6 = viewBookHistoryVM.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value6);
            value6.getNovelInfo().setHistoryChapterId(chapterBean.getNovelChapterId());
            IL ilM10291IL = IL.m10291IL();
            GetNovelDetailInfoResp value7 = viewBookHistoryVM.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value7);
            ilM10291IL.Ilil(value7.getNovelInfo());
            Context context = viewBookHistoryFragment.getContext();
            if (context != null) {
                ReadActivity.Companion companion = ReadActivity.INSTANCE;
                GetNovelDetailInfoResp value8 = viewBookHistoryVM.getVmNovelDetailInfoResp().getValue();
                Intrinsics.checkNotNull(value8);
                companion.open(context, value8.getNovelInfo());
            }
        }
        return Unit.INSTANCE;
    }

    private final void showEditState() {
        if (this.readHistoryBeanList.size() > 0) {
            this.isEditHis = true;
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).I1I(Boolean.TRUE);
        }
    }

    @NotNull
    public final List<MyReadHistoryBean> getReadHistoryBeanList() {
        return this.readHistoryBeanList;
    }

    public final long getTempNovelId() {
        return this.tempNovelId;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<ViewBookHistoryVM> getViewModelClass() {
        return ViewBookHistoryVM.class;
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

    public final void setReadHistoryBeanList(@NotNull List<MyReadHistoryBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.readHistoryBeanList = list;
    }

    public final void setTempNovelId(long j) {
        this.tempNovelId = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentViewHistoryBinding access$getBinding(ViewBookHistoryFragment viewBookHistoryFragment) {
        return (FragmentViewHistoryBinding) viewBookHistoryFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ViewBookHistoryVM access$getMViewModel(ViewBookHistoryFragment viewBookHistoryFragment) {
        return (ViewBookHistoryVM) viewBookHistoryFragment.getMViewModel();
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
    public static final void initView$lambda$10(ViewBookHistoryFragment viewBookHistoryFragment, View view) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        if (AbstractC3169il.m8567IL(view.getId(), 300L)) {
            return;
        }
        viewBookHistoryFragment.isHisSelectAll = !viewBookHistoryFragment.isHisSelectAll;
        Iterator<T> it = viewBookHistoryFragment.readHistoryBeanList.iterator();
        while (it.hasNext()) {
            ((MyReadHistoryBean) it.next()).setSelect(viewBookHistoryFragment.isHisSelectAll);
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewBookHistoryFragment.getBinding();
        if (fragmentViewHistoryBinding != null && (recyclerView = fragmentViewHistoryBinding.f28573LLL) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        viewBookHistoryFragment.editBottomAllState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$14(final ViewBookHistoryFragment viewBookHistoryFragment, View view) {
        Context context;
        if (!AbstractC3169il.m8567IL(view.getId(), 300L) && viewBookHistoryFragment.readHistoryBeanList.size() > 0) {
            List<MyReadHistoryBean> list = viewBookHistoryFragment.readHistoryBeanList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((MyReadHistoryBean) obj).isSelect()) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((MyReadHistoryBean) it.next()).getNovelId()));
            }
            if (!arrayList2.isEmpty() && (context = viewBookHistoryFragment.getContext()) != null) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new DeleteContentDialog(context, viewBookHistoryFragment.getString(R$string.key20_fd), new p183lll.ILil() { // from class: com.novelah.page.history.read.ViewBookHistoryFragment$initView$6$1$1
                    @Override // p183lll.ILil
                    public void dismiss() {
                    }

                    @Override // p183lll.ILil
                    public void nothing() {
                        ViewBookHistoryFragment.access$getMViewModel(this.this$0).batchDeleteNovelReadRecord(arrayList2);
                    }
                })).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$5$lambda$2(ViewBookHistoryFragment viewBookHistoryFragment, Ref.ObjectRef objectRef, View view) {
        if (!AbstractC3169il.I1I(R$id.tv_addBookshelf)) {
            viewBookHistoryFragment.tempNovelId = ((MyReadHistoryBean) objectRef.element).getNovelId();
            ((ViewBookHistoryVM) viewBookHistoryFragment.getMViewModel()).getNovelDetail(String.valueOf(((MyReadHistoryBean) objectRef.element).getNovelId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$5$lambda$3(ViewBookHistoryFragment viewBookHistoryFragment, Ref.ObjectRef objectRef, View view) {
        if (!AbstractC3169il.I1I(R$id.tv_addBookshelf)) {
            viewBookHistoryFragment.tempNovelId = ((MyReadHistoryBean) objectRef.element).getNovelId();
            ((ViewBookHistoryVM) viewBookHistoryFragment.getMViewModel()).addCollect(String.valueOf(((MyReadHistoryBean) objectRef.element).getNovelId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$27$lambda$18(ViewBookHistoryFragment viewBookHistoryFragment, Boolean bool) {
        PageRefreshLayout pageRefreshLayout;
        if (bool.booleanValue()) {
            viewBookHistoryFragment.showEditState();
        } else {
            viewBookHistoryFragment.showNothingState();
            FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewBookHistoryFragment.getBinding();
            if (fragmentViewHistoryBinding != null && (pageRefreshLayout = fragmentViewHistoryBinding.f11570IIiI) != null) {
                pageRefreshLayout.autoRefresh();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$27$lambda$21(ViewBookHistoryFragment viewBookHistoryFragment, Boolean bool) {
        Object next;
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        if (bool.booleanValue()) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, String.class).I1I("");
            Iterator<T> it = viewBookHistoryFragment.readHistoryBeanList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((MyReadHistoryBean) next).getNovelId() == viewBookHistoryFragment.tempNovelId) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MyReadHistoryBean myReadHistoryBean = (MyReadHistoryBean) next;
            if (myReadHistoryBean != null) {
                myReadHistoryBean.setCollect("1");
            }
            FragmentViewHistoryBinding fragmentViewHistoryBinding = (FragmentViewHistoryBinding) viewBookHistoryFragment.getBinding();
            if (fragmentViewHistoryBinding != null && (recyclerView = fragmentViewHistoryBinding.f28573LLL) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                bindingAdapter.notifyDataSetChanged();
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
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.history.read.LlLI1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewBookHistoryFragment.initView$lambda$0(this.f8836ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding2 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding2 != null && (pageRefreshLayout2 = fragmentViewHistoryBinding2.f11570IIiI) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.history.read.ILil
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewBookHistoryFragment.initView$lambda$1(this.f8830ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding3 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding3 != null && (recyclerView = fragmentViewHistoryBinding3.f28573LLL) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.history.read.I1I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewBookHistoryFragment.initView$lambda$7(this.f8826ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding4 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding4 != null && (pageRefreshLayout = fragmentViewHistoryBinding4.f11570IIiI) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.history.read.I丨L
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewBookHistoryFragment.initView$lambda$8((View) obj, obj2);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding5 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding5 != null && (linearLayout2 = fragmentViewHistoryBinding5.f11573LlIl) != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.read.l丨Li1LL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewBookHistoryFragment.initView$lambda$10(this.f8840ill, view);
                }
            });
        }
        FragmentViewHistoryBinding fragmentViewHistoryBinding6 = (FragmentViewHistoryBinding) getBinding();
        if (fragmentViewHistoryBinding6 != null && (linearLayout = fragmentViewHistoryBinding6.f11572L11) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.read.iI丨LLL1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewBookHistoryFragment.initView$lambda$14(this.f8838ill, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        final ViewBookHistoryVM viewBookHistoryVM = (ViewBookHistoryVM) getMViewModel();
        viewBookHistoryVM.getVmShowSelectState().observe(getViewLifecycleOwner(), new ViewBookHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.history.read.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewBookHistoryFragment.observe$lambda$27$lambda$18(this.f8829ill, (Boolean) obj);
            }
        }));
        viewBookHistoryVM.getMyReadHistoryBeanList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.history.read.Ll丨1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ViewBookHistoryFragment.observe$lambda$27$lambda$19(this.f27872IL1Iii, (List) obj);
            }
        });
        viewBookHistoryVM.getVmAddCollectSuccess().observe(getViewLifecycleOwner(), new ViewBookHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.history.read.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewBookHistoryFragment.observe$lambda$27$lambda$21(this.f8839ill, (Boolean) obj);
            }
        }));
        viewBookHistoryVM.getVmNovelDetailInfoResp().observe(getViewLifecycleOwner(), new ViewBookHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.history.read.IL丨丨l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewBookHistoryFragment.observe$lambda$27$lambda$23(this.f8831ill, (GetNovelDetailInfoResp) obj);
            }
        }));
        viewBookHistoryVM.getVmChapterBean().observe(getViewLifecycleOwner(), new ViewBookHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.history.read.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewBookHistoryFragment.observe$lambda$27$lambda$26(viewBookHistoryVM, this, (ChapterBean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.history.read.ViewBookHistoryFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                RelativeLayout relativeLayout;
                boolean zBooleanValue = ((Boolean) t).booleanValue();
                this.this$0.setEditHis(zBooleanValue);
                FragmentViewHistoryBinding fragmentViewHistoryBindingAccess$getBinding = ViewBookHistoryFragment.access$getBinding(this.this$0);
                if (fragmentViewHistoryBindingAccess$getBinding != null && (relativeLayout = fragmentViewHistoryBindingAccess$getBinding.f11576lliiI1) != null) {
                    relativeLayout.setVisibility(zBooleanValue ? 0 : 8);
                }
                Iterator<T> it = this.this$0.getReadHistoryBeanList().iterator();
                while (it.hasNext()) {
                    ((MyReadHistoryBean) it.next()).setSelect(false);
                }
                this.this$0.editBottomAllState();
                FragmentViewHistoryBinding fragmentViewHistoryBindingAccess$getBinding2 = ViewBookHistoryFragment.access$getBinding(this.this$0);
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
        ((ViewBookHistoryVM) getMViewModel()).initData();
    }
}
