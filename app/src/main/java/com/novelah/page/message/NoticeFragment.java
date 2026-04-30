package com.novelah.page.message;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.novelah.net.response.NoticePageListResponse;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.LayoutOnlyRecycleBinding;
import com.novelah.util.llliI;
import java.lang.reflect.Modifier;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0014J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/novelah/page/message/NoticeFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/message/NoticeViewModel;", "Lcom/novelah/storyon/databinding/LayoutOnlyRecycleBinding;", "<init>", "()V", "pageStart", "", "getLayoutRes", "", "initView", "", "observe", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "lazyInitData", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getViewModelClass", "Ljava/lang/Class;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNoticeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoticeFragment.kt\ncom/novelah/page/message/NoticeFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,165:1\n1#2:166\n257#3,2:167\n257#3,2:169\n257#3,2:171\n257#4,6:173\n*S KotlinDebug\n*F\n+ 1 NoticeFragment.kt\ncom/novelah/page/message/NoticeFragment\n*L\n63#1:167,2\n71#1:169,2\n78#1:171,2\n41#1:173,6\n*E\n"})
public final class NoticeFragment extends BaseRecyclerViewModelFragment<NoticeViewModel, LayoutOnlyRecycleBinding> {

    @NotNull
    private String pageStart = "0";

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$21$lambda$2(NoticePageListResponse addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_message_list;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.layout_only_recycle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(NoticeFragment noticeFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        noticeFragment.pageStart = "0";
        NoticeViewModel.initNoticeList$default((NoticeViewModel) noticeFragment.getMViewModel(), 0, 0, 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(NoticeFragment noticeFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        NoticeViewModel.getNoticeList$default((NoticeViewModel) noticeFragment.getMViewModel(), noticeFragment.pageStart, 0, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$21(final NoticeFragment noticeFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.message.iIlLiL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(NoticeFragment.initView$lambda$21$lambda$2((NoticePageListResponse) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(NoticePageListResponse.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(NoticePageListResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(NoticePageListResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.message.I11li1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoticeFragment.initView$lambda$21$lambda$20(setup, noticeFragment, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ae  */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit initView$lambda$21$lambda$20(final com.drake.brv.BindingAdapter r18, final com.novelah.page.message.NoticeFragment r19, final com.drake.brv.BindingAdapter.BindingViewHolder r20) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.message.NoticeFragment.initView$lambda$21$lambda$20(com.drake.brv.BindingAdapter, com.novelah.page.message.NoticeFragment, com.drake.brv.BindingAdapter$BindingViewHolder):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$21$lambda$20$lambda$19(Ref.ObjectRef objectRef, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder bindingViewHolder, NoticeFragment noticeFragment, View view) {
        String showurl;
        String enterurl;
        String articleid;
        NoticePageListResponse noticePageListResponse = (NoticePageListResponse) objectRef.element;
        if (Intrinsics.areEqual(noticePageListResponse != null ? noticePageListResponse.getIsread() : null, "0")) {
            NoticePageListResponse noticePageListResponse2 = (NoticePageListResponse) objectRef.element;
            if (noticePageListResponse2 != null && (articleid = noticePageListResponse2.getArticleid()) != null) {
                ((NoticeViewModel) noticeFragment.getMViewModel()).updateNoticeIsRead(articleid);
            }
            NoticePageListResponse noticePageListResponse3 = (NoticePageListResponse) objectRef.element;
            Intrinsics.areEqual(noticePageListResponse3 != null ? noticePageListResponse3.getIsread() : null, "1");
            bindingAdapter.notifyItemChanged(bindingViewHolder.getModelPosition());
        }
        NoticePageListResponse noticePageListResponse4 = (NoticePageListResponse) objectRef.element;
        try {
            if (noticePageListResponse4 != null && (enterurl = noticePageListResponse4.getEnterurl()) != null) {
                if (enterurl.length() <= 0) {
                    enterurl = null;
                }
                if (enterurl != null) {
                    if (noticeFragment.getActivity() != null) {
                        llliI.m8553L11I(noticeFragment.getActivity(), ((NoticePageListResponse) objectRef.element).getJumpto(), ((NoticePageListResponse) objectRef.element).getEnterurl(), ((NoticePageListResponse) objectRef.element).getExtra());
                        return;
                    }
                    return;
                }
            }
            NoticePageListResponse noticePageListResponse5 = (NoticePageListResponse) objectRef.element;
            if (noticePageListResponse5 == null || (showurl = noticePageListResponse5.getShowurl()) == null) {
                return;
            }
            if ((showurl.length() > 0 ? showurl : null) == null || noticeFragment.getActivity() == null) {
                return;
            }
            llliI.m8553L11I(noticeFragment.getActivity(), ((NoticePageListResponse) objectRef.element).getJumpto(), ((NoticePageListResponse) objectRef.element).getShowurl(), ((NoticePageListResponse) objectRef.element).getExtra());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$22(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.notice_displayed_here));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$25$lambda$24(NoticeFragment noticeFragment, List list) {
        RecyclerView recyclerView;
        if (list != null) {
            LayoutOnlyRecycleBinding layoutOnlyRecycleBinding = (LayoutOnlyRecycleBinding) noticeFragment.getBinding();
            if (layoutOnlyRecycleBinding != null && (recyclerView = layoutOnlyRecycleBinding.f12514) != null) {
                RecyclerUtilsKt.setModels(recyclerView, list);
            }
            try {
                noticeFragment.pageStart = ((NoticePageListResponse) list.get(list.size() - 1)).getArticleid();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<NoticeViewModel> getViewModelClass() {
        return NoticeViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding != null) {
            return layoutOnlyRecycleBinding.f12513ill;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding != null) {
            return layoutOnlyRecycleBinding.f12514;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding != null && (pageRefreshLayout3 = layoutOnlyRecycleBinding.f12513ill) != null) {
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.message.LlLI1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoticeFragment.initView$lambda$0(this.f9000ill, (PageRefreshLayout) obj);
                }
            });
        }
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding2 = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding2 != null && (pageRefreshLayout2 = layoutOnlyRecycleBinding2.f12513ill) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.message.ll丨L1ii
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoticeFragment.initView$lambda$1(this.f9007ill, (PageRefreshLayout) obj);
                }
            });
        }
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding3 = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding3 != null && (recyclerView = layoutOnlyRecycleBinding3.f12514) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.message.lI丨lii
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoticeFragment.initView$lambda$21(this.f9006ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding4 = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding4 != null && (pageRefreshLayout = layoutOnlyRecycleBinding4.f12513ill) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.message.iIi1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoticeFragment.initView$lambda$22((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        PageRefreshLayout pageRefreshLayout;
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding != null && (pageRefreshLayout = layoutOnlyRecycleBinding.f12513ill) != null) {
            pageRefreshLayout.autoRefresh();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((NoticeViewModel) getMViewModel()).getVmNoticeList().observe(getViewLifecycleOwner(), new NoticeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.message.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoticeFragment.observe$lambda$25$lambda$24(this.f8999ill, (List) obj);
            }
        }));
    }
}
