package com.novelah.page.grabPoints.record;

import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.novelah.net.response.DailyTaskBillionPointsHistoryJoinList;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.FragmentGrabPointsRecordLayoutBinding;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0014J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/novelah/page/grabPoints/record/GrabPointsRecordMyFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/grabPoints/record/GrabPointsRecordMyFragmentVM;", "Lcom/novelah/storyon/databinding/FragmentGrabPointsRecordLayoutBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "lazyInitData", "onResume", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabPointsRecordMyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsRecordMyFragment.kt\ncom/novelah/page/grabPoints/record/GrabPointsRecordMyFragment\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,107:1\n243#2,6:108\n*S KotlinDebug\n*F\n+ 1 GrabPointsRecordMyFragment.kt\ncom/novelah/page/grabPoints/record/GrabPointsRecordMyFragment\n*L\n34#1:108,6\n*E\n"})
public final class GrabPointsRecordMyFragment extends BaseRecyclerViewModelFragment<GrabPointsRecordMyFragmentVM, FragmentGrabPointsRecordLayoutBinding> {
    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_grab_points_record_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(GrabPointsRecordMyFragment grabPointsRecordMyFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((GrabPointsRecordMyFragmentVM) grabPointsRecordMyFragment.getMViewModel()).initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(GrabPointsRecordMyFragment grabPointsRecordMyFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((GrabPointsRecordMyFragmentVM) grabPointsRecordMyFragment.getMViewModel()).loadMore();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(DailyTaskBillionPointsHistoryJoinList.class.getModifiers());
        final int i = R$layout.item_grab_points_my_record_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(DailyTaskBillionPointsHistoryJoinList.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.grabPoints.record.GrabPointsRecordMyFragment$initView$lambda$3$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(DailyTaskBillionPointsHistoryJoinList.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.grabPoints.record.GrabPointsRecordMyFragment$initView$lambda$3$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.grabPoints.record.IL丨丨l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsRecordMyFragment.initView$lambda$3$lambda$2((BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit initView$lambda$3$lambda$2(com.drake.brv.BindingAdapter.BindingViewHolder r6) {
        /*
            java.lang.String r0 = "$this$onBind"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r6.getModel()
            com.novelah.net.response.DailyTaskBillionPointsHistoryJoinList r0 = (com.novelah.net.response.DailyTaskBillionPointsHistoryJoinList) r0
            r1 = 2131364568(0x7f0a0ad8, float:1.8348977E38)
            android.view.View r1 = r6.findView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.content.Context r2 = r6.getContext()
            int r3 = r0.getPeriodNo()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r5 = 0
            r4[r5] = r3
            r3 = 2131952473(0x7f130359, float:1.954139E38)
            java.lang.String r2 = r2.getString(r3, r4)
            r1.setText(r2)
            r1 = 2131364563(0x7f0a0ad3, float:1.8348967E38)
            android.view.View r1 = r6.findView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r2 = r0.getInvestPointFormat()
            r1.setText(r2)
            r1 = 2131364490(0x7f0a0a8a, float:1.8348819E38)
            android.view.View r1 = r6.findView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r2 = r0.getReceivePointFormat()
            r1.setText(r2)
            r1 = 2131364737(0x7f0a0b81, float:1.834932E38)
            android.view.View r2 = r6.findView(r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            int r3 = r0.getJoinStatus()
            r4 = 2
            r5 = 3
            if (r3 != r4) goto L6d
            android.content.Context r3 = r6.getContext()
            r4 = 2131952523(0x7f13038b, float:1.9541491E38)
        L68:
            java.lang.String r3 = r3.getString(r4)
            goto L86
        L6d:
            int r3 = r0.getJoinStatus()
            if (r3 != r5) goto L7b
            android.content.Context r3 = r6.getContext()
            r4 = 2131952524(0x7f13038c, float:1.9541493E38)
            goto L68
        L7b:
            android.content.Context r3 = r6.getContext()
            r4 = 2131952344(0x7f1302d8, float:1.9541128E38)
            java.lang.String r3 = r3.getString(r4)
        L86:
            r2.setText(r3)
            android.view.View r2 = r6.findView(r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            android.content.Context r3 = r6.getContext()
            int r4 = r0.getJoinStatus()
            if (r4 != r5) goto L9d
            r4 = 2131231091(0x7f080173, float:1.8078253E38)
            goto La0
        L9d:
            r4 = 2131231090(0x7f080172, float:1.8078251E38)
        La0:
            android.graphics.drawable.Drawable r3 = androidx.core.content.ContextCompat.getDrawable(r3, r4)
            r2.setBackground(r3)
            android.view.View r1 = r6.findView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.content.Context r6 = r6.getContext()
            int r0 = r0.getJoinStatus()
            if (r0 != r5) goto Lbb
            r0 = 2131100051(0x7f060193, float:1.7812473E38)
            goto Lbe
        Lbb:
            r0 = 2131100050(0x7f060192, float:1.781247E38)
        Lbe:
            int r6 = androidx.core.content.ContextCompat.getColor(r6, r0)
            r1.setTextColor(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.grabPoints.record.GrabPointsRecordMyFragment.initView$lambda$3$lambda$2(com.drake.brv.BindingAdapter$BindingViewHolder):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((LinearLayout) onEmpty.findViewById(R$id.ll_empty_bg)).setBackgroundColor(ContextCompat.getColor(onEmpty.getContext(), R$color.color_FFF6E5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$5(View onError, Object obj) {
        Intrinsics.checkNotNullParameter(onError, "$this$onError");
        ((LinearLayout) onError.findViewById(R$id.ll_empty_bg)).setBackgroundColor(ContextCompat.getColor(onError.getContext(), R$color.color_FFF6E5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6(View onLoading, Object obj) {
        Intrinsics.checkNotNullParameter(onLoading, "$this$onLoading");
        ((LinearLayout) onLoading.findViewById(R$id.ll_load_bg)).setBackgroundColor(ContextCompat.getColor(onLoading.getContext(), R$color.color_FFF6E5));
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<GrabPointsRecordMyFragmentVM> getViewModelClass() {
        return GrabPointsRecordMyFragmentVM.class;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$8$lambda$7(GrabPointsRecordMyFragment grabPointsRecordMyFragment, List list) {
        RecyclerView recyclerView;
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding = (FragmentGrabPointsRecordLayoutBinding) grabPointsRecordMyFragment.getBinding();
        if (fragmentGrabPointsRecordLayoutBinding != null && (recyclerView = fragmentGrabPointsRecordLayoutBinding.f11442) != null) {
            RecyclerUtilsKt.setModels(recyclerView, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding != null) {
            return fragmentGrabPointsRecordLayoutBinding.f11441ill;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding != null) {
            return fragmentGrabPointsRecordLayoutBinding.f11442;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        RecyclerView recyclerView;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding != null && (pageRefreshLayout5 = fragmentGrabPointsRecordLayoutBinding.f11441ill) != null) {
            pageRefreshLayout5.onRefresh(new Function1() { // from class: com.novelah.page.grabPoints.record.LlLI1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GrabPointsRecordMyFragment.initView$lambda$0(this.f8718ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding2 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding2 != null && (pageRefreshLayout4 = fragmentGrabPointsRecordLayoutBinding2.f11441ill) != null) {
            pageRefreshLayout4.onLoadMore(new Function1() { // from class: com.novelah.page.grabPoints.record.ll丨L1ii
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GrabPointsRecordMyFragment.initView$lambda$1(this.f8725ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding3 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding3 != null && (recyclerView = fragmentGrabPointsRecordLayoutBinding3.f11442) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.grabPoints.record.lI丨lii
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordMyFragment.initView$lambda$3((BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding4 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding4 != null && (pageRefreshLayout3 = fragmentGrabPointsRecordLayoutBinding4.f11441ill) != null) {
            pageRefreshLayout3.onEmpty(new Function2() { // from class: com.novelah.page.grabPoints.record.iIi1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordMyFragment.initView$lambda$4((View) obj, obj2);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding5 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding5 != null && (pageRefreshLayout2 = fragmentGrabPointsRecordLayoutBinding5.f11441ill) != null) {
            pageRefreshLayout2.onError(new Function2() { // from class: com.novelah.page.grabPoints.record.iIlLiL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordMyFragment.initView$lambda$5((View) obj, obj2);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding6 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding6 != null && (pageRefreshLayout = fragmentGrabPointsRecordLayoutBinding6.f11441ill) != null) {
            pageRefreshLayout.onLoading(new Function2() { // from class: com.novelah.page.grabPoints.record.I11li1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordMyFragment.initView$lambda$6((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((GrabPointsRecordMyFragmentVM) getMViewModel()).initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((GrabPointsRecordMyFragmentVM) getMViewModel()).getMyDailyTaskBillionPointsHistoryJoinList().observe(getViewLifecycleOwner(), new GrabPointsRecordMyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.record.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsRecordMyFragment.observe$lambda$8$lambda$7(this.f8717ill, (List) obj);
            }
        }));
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
