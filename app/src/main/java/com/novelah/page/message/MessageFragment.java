package com.novelah.page.message;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.MessageListResponse;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0014J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/novelah/page/message/MessageFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/message/MessageViewModel;", "Lcom/novelah/storyon/databinding/LayoutOnlyRecycleBinding;", "<init>", "()V", "pageStart", "", "getLayoutRes", "initView", "", "observe", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "lazyInitData", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getViewModelClass", "Ljava/lang/Class;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFragment.kt\ncom/novelah/page/message/MessageFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,168:1\n19#2,4:169\n1#3:173\n257#4,2:174\n257#4,2:176\n257#5,6:178\n*S KotlinDebug\n*F\n+ 1 MessageFragment.kt\ncom/novelah/page/message/MessageFragment\n*L\n146#1:169,4\n91#1:174,2\n98#1:176,2\n46#1:178,6\n*E\n"})
public final class MessageFragment extends BaseRecyclerViewModelFragment<MessageViewModel, LayoutOnlyRecycleBinding> {
    private int pageStart;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$10$lambda$2(MessageListResponse addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_message_list;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.layout_only_recycle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(MessageFragment messageFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        messageFragment.pageStart = 0;
        MessageViewModel.initNoticeList$default((MessageViewModel) messageFragment.getMViewModel(), 0, 0, 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(MessageFragment messageFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        MessageViewModel.getNoticeList$default((MessageViewModel) messageFragment.getMViewModel(), messageFragment.pageStart, 0, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$10(final MessageFragment messageFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.message.丨il
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(MessageFragment.initView$lambda$10$lambda$2((MessageListResponse) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(MessageListResponse.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(MessageListResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(MessageListResponse.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.message.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MessageFragment.initView$lambda$10$lambda$9(setup, messageFragment, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0136  */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit initView$lambda$10$lambda$9(final com.drake.brv.BindingAdapter r18, final com.novelah.page.message.MessageFragment r19, final com.drake.brv.BindingAdapter.BindingViewHolder r20) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.message.MessageFragment.initView$lambda$10$lambda$9(com.drake.brv.BindingAdapter, com.novelah.page.message.MessageFragment, com.drake.brv.BindingAdapter$BindingViewHolder):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$10$lambda$9$lambda$8(Ref.ObjectRef objectRef, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder bindingViewHolder, MessageFragment messageFragment, View view) {
        String messageid;
        MessageListResponse messageListResponse = (MessageListResponse) objectRef.element;
        if (Intrinsics.areEqual(messageListResponse != null ? messageListResponse.getIsread() : null, "0")) {
            MessageListResponse messageListResponse2 = (MessageListResponse) objectRef.element;
            if (messageListResponse2 != null && (messageid = messageListResponse2.getMessageid()) != null) {
                ((MessageViewModel) messageFragment.getMViewModel()).updateMessageIsRead(messageid);
            }
            MessageListResponse messageListResponse3 = (MessageListResponse) objectRef.element;
            Intrinsics.areEqual(messageListResponse3 != null ? messageListResponse3.getIsread() : null, "1");
            bindingAdapter.notifyItemChanged(bindingViewHolder.getModelPosition());
        }
        if (Intrinsics.areEqual("20", ((MessageListResponse) objectRef.element).getJumpto()) || messageFragment.getActivity() == null) {
            return;
        }
        FragmentActivity activity = messageFragment.getActivity();
        MessageListResponse messageListResponse4 = (MessageListResponse) objectRef.element;
        String jumpto = messageListResponse4 != null ? messageListResponse4.getJumpto() : null;
        MessageListResponse messageListResponse5 = (MessageListResponse) objectRef.element;
        String jumpurl = messageListResponse5 != null ? messageListResponse5.getJumpurl() : null;
        MessageListResponse messageListResponse6 = (MessageListResponse) objectRef.element;
        llliI.m8553L11I(activity, jumpto, jumpurl, messageListResponse6 != null ? messageListResponse6.getExtra() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$11(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.message_displayed_here));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$14$lambda$13(MessageFragment messageFragment, List list) {
        RecyclerView recyclerView;
        if (list != null) {
            LayoutOnlyRecycleBinding layoutOnlyRecycleBinding = (LayoutOnlyRecycleBinding) messageFragment.getBinding();
            if (layoutOnlyRecycleBinding != null && (recyclerView = layoutOnlyRecycleBinding.f12514) != null) {
                RecyclerUtilsKt.setModels(recyclerView, list);
            }
            messageFragment.pageStart = list.size();
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<MessageViewModel> getViewModelClass() {
        return MessageViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ MessageViewModel access$getMViewModel(MessageFragment messageFragment) {
        return (MessageViewModel) messageFragment.getMViewModel();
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
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.message.l丨Li1LL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MessageFragment.initView$lambda$0(this.f9008ill, (PageRefreshLayout) obj);
                }
            });
        }
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding2 = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding2 != null && (pageRefreshLayout2 = layoutOnlyRecycleBinding2.f12513ill) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.message.iI丨LLL1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MessageFragment.initView$lambda$1(this.f9005ill, (PageRefreshLayout) obj);
                }
            });
        }
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding3 = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding3 != null && (recyclerView = layoutOnlyRecycleBinding3.f12514) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.message.I丨iL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MessageFragment.initView$lambda$10(this.f8998ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        LayoutOnlyRecycleBinding layoutOnlyRecycleBinding4 = (LayoutOnlyRecycleBinding) getBinding();
        if (layoutOnlyRecycleBinding4 != null && (pageRefreshLayout = layoutOnlyRecycleBinding4.f12513ill) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.message.L丨1丨1丨I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MessageFragment.initView$lambda$11((View) obj, obj2);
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
        ((MessageViewModel) getMViewModel()).getVmMessageList().observe(getViewLifecycleOwner(), new MessageFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.message.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MessageFragment.observe$lambda$14$lambda$13(this.f8997ill, (List) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Empty_Message, Object.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.message.MessageFragment$observe$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                App.Companion companion = App.INSTANCE;
                companion.getFireBaseInstance().IL1Iii("Action", companion.getAnalyticsBundle("me_message_delete"));
                MessageFragment.access$getMViewModel(this.this$0).emptyAllMessage();
            }
        });
    }
}
