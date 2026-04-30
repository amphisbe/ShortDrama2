package com.novelah.page.offerTask;

import LlIILI.IL1Iii;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.novelah.net.response.GetHomePageTaskInfoResp;
import com.novelah.net.response.GetOwnWallTaskInfoResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentOfferTaskLayoutBinding;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0014J\b\u0010\u001c\u001a\u00020\u001aH\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/novelah/page/offerTask/OfferTaskFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/offerTask/OfferTaskViewModel;", "Lcom/novelah/storyon/databinding/FragmentOfferTaskLayoutBinding;", "<init>", "()V", "SHOWTYPE", "", "getSHOWTYPE", "()Ljava/lang/String;", "TASKID", "getTASKID", "mState", "", "mTaskID", "getMTaskID", "setMTaskID", "(Ljava/lang/String;)V", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewModelClass", "Ljava/lang/Class;", "getLayoutRes", "initView", "", "lazyInitData", "observe", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOfferTaskFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OfferTaskFragment.kt\ncom/novelah/page/offerTask/OfferTaskFragment\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,187:1\n243#2,6:188\n*S KotlinDebug\n*F\n+ 1 OfferTaskFragment.kt\ncom/novelah/page/offerTask/OfferTaskFragment\n*L\n73#1:188,6\n*E\n"})
public final class OfferTaskFragment extends BaseRecyclerViewModelFragment<OfferTaskViewModel, FragmentOfferTaskLayoutBinding> {

    @NotNull
    private final String SHOWTYPE = "showtype";

    @NotNull
    private final String TASKID = "taskId";
    private int mState;

    @Nullable
    private String mTaskID;

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_offer_task_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(OfferTaskFragment offerTaskFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((OfferTaskViewModel) offerTaskFragment.getMViewModel()).initData(offerTaskFragment.mState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(OfferTaskFragment offerTaskFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((OfferTaskViewModel) offerTaskFragment.getMViewModel()).loadMore(offerTaskFragment.mState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4(final OfferTaskFragment offerTaskFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(GetOwnWallTaskInfoResp.class.getModifiers());
        final int i = R$layout.item_offertask_list_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(GetOwnWallTaskInfoResp.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.offerTask.OfferTaskFragment$initView$lambda$4$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(GetOwnWallTaskInfoResp.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.offerTask.OfferTaskFragment$initView$lambda$4$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.offerTask.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfferTaskFragment.initView$lambda$4$lambda$2((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_offer, new Function2() { // from class: com.novelah.page.offerTask.Ll丨1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return OfferTaskFragment.initView$lambda$4$lambda$3(this.f9139ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4$lambda$2(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        GetOwnWallTaskInfoResp getOwnWallTaskInfoResp = (GetOwnWallTaskInfoResp) onBind.getModel();
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_offertask);
        TextView textView = (TextView) onBind.findView(R$id.tv_offertask_gold);
        TextView textView2 = (TextView) onBind.findView(R$id.tv_offertask_info);
        TextView textView3 = (TextView) onBind.findView(R$id.tv_offer_tag);
        TextView textView4 = (TextView) onBind.findView(R$id.tv_offertask_state);
        if (!TextUtils.isEmpty(getOwnWallTaskInfoResp.getRewardGold())) {
            textView.setText("+" + getOwnWallTaskInfoResp.getRewardGold());
        }
        if (getOwnWallTaskInfoResp.getStatus() == 1) {
            textView4.setVisibility(0);
            textView4.setText(R$string.in_progress);
        } else {
            textView4.setVisibility(8);
        }
        if (!TextUtils.isEmpty(getOwnWallTaskInfoResp.getTaskTitle())) {
            textView2.setText(Html.fromHtml(getOwnWallTaskInfoResp.getTaskTitle()));
        }
        if (TextUtils.isEmpty(getOwnWallTaskInfoResp.getTag())) {
            textView3.setVisibility(8);
        } else {
            String tag = getOwnWallTaskInfoResp.getTag();
            if (Intrinsics.areEqual(tag, "hot")) {
                textView3.setText("Hot");
                textView3.setVisibility(0);
                textView3.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.shape_offertask_gold_tag_hot_left));
            } else if (Intrinsics.areEqual(tag, "new")) {
                textView3.setText("New");
                textView3.setVisibility(0);
                textView3.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.shape_offertask_gold_left));
            } else {
                textView3.setVisibility(8);
            }
        }
        int status = getOwnWallTaskInfoResp.getStatus();
        if (status == 1) {
            textView4.setVisibility(0);
            textView4.setText(R$string.in_progress);
        } else if (status != 2) {
            textView4.setVisibility(8);
        } else {
            textView4.setVisibility(0);
            textView4.setText(R$string.offer_done);
        }
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(TextUtils.isEmpty(getOwnWallTaskInfoResp.getTaskImage()) ? "" : getOwnWallTaskInfoResp.getTaskImage()).m139951(2131231472)).Lil(2131231472)).m4194iLI(imageView);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$4$lambda$3(OfferTaskFragment offerTaskFragment, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        ((OfferTaskViewModel) offerTaskFragment.getMViewModel()).loadTaskInfo(((GetOwnWallTaskInfoResp) onClick.getModel()).getTaskId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$5(OfferTaskFragment offerTaskFragment, View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        TextView textView = (TextView) onEmpty.findViewById(R$id.tv_null);
        int i = offerTaskFragment.mState;
        textView.setText(i != 1 ? i != 2 ? onEmpty.getResources().getString(R$string.there_no_package_present) : onEmpty.getResources().getString(R$string.completed_package_shown_here) : onEmpty.getResources().getString(R$string.in_progress_package_shown_here));
        return Unit.INSTANCE;
    }

    @Nullable
    public final String getMTaskID() {
        return this.mTaskID;
    }

    @NotNull
    public final String getSHOWTYPE() {
        return this.SHOWTYPE;
    }

    @NotNull
    public final String getTASKID() {
        return this.TASKID;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<OfferTaskViewModel> getViewModelClass() {
        return OfferTaskViewModel.class;
    }

    public final void setMTaskID(@Nullable String str) {
        this.mTaskID = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$10(OfferTaskFragment offerTaskFragment, String str) {
        ((OfferTaskViewModel) offerTaskFragment.getMViewModel()).changState(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$9$lambda$6(OfferTaskFragment offerTaskFragment, List list) {
        RecyclerView recyclerView;
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding = (FragmentOfferTaskLayoutBinding) offerTaskFragment.getBinding();
        if (fragmentOfferTaskLayoutBinding != null && (recyclerView = fragmentOfferTaskLayoutBinding.f11488L11) != null) {
            RecyclerUtilsKt.setModels(recyclerView, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$9$lambda$8(OfferTaskFragment offerTaskFragment, GetHomePageTaskInfoResp getHomePageTaskInfoResp) {
        FragmentActivity activity = offerTaskFragment.getActivity();
        if (activity != null) {
            new IL1Iii.C0067IL1Iii(activity).ILil(new OfferTaskInfoDialog(activity, getHomePageTaskInfoResp, getHomePageTaskInfoResp.getTaskId())).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding = (FragmentOfferTaskLayoutBinding) getBinding();
        if (fragmentOfferTaskLayoutBinding != null) {
            return fragmentOfferTaskLayoutBinding.f11491;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding = (FragmentOfferTaskLayoutBinding) getBinding();
        if (fragmentOfferTaskLayoutBinding != null) {
            return fragmentOfferTaskLayoutBinding.f11488L11;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        Integer numValueOf;
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        Bundle arguments = getArguments();
        String string = null;
        if (arguments != null) {
            numValueOf = Integer.valueOf(arguments.getInt(this.SHOWTYPE, 0));
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        this.mState = iIntValue;
        if (iIntValue == 0) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string = arguments2.getString(this.TASKID);
            }
            this.mTaskID = string;
        }
        if (!TextUtils.isEmpty(this.mTaskID)) {
            OfferTaskViewModel offerTaskViewModel = (OfferTaskViewModel) getMViewModel();
            String str = this.mTaskID;
            Intrinsics.checkNotNull(str);
            offerTaskViewModel.loadTaskInfo(str);
        }
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding = (FragmentOfferTaskLayoutBinding) getBinding();
        if (fragmentOfferTaskLayoutBinding != null && (pageRefreshLayout3 = fragmentOfferTaskLayoutBinding.f11491) != null) {
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.offerTask.I1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OfferTaskFragment.initView$lambda$0(this.f9134ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding2 = (FragmentOfferTaskLayoutBinding) getBinding();
        if (fragmentOfferTaskLayoutBinding2 != null && (pageRefreshLayout2 = fragmentOfferTaskLayoutBinding2.f11491) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.offerTask.I丨L
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OfferTaskFragment.initView$lambda$1(this.f9138ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding3 = (FragmentOfferTaskLayoutBinding) getBinding();
        if (fragmentOfferTaskLayoutBinding3 != null && (recyclerView2 = fragmentOfferTaskLayoutBinding3.f11488L11) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.offerTask.l丨Li1LL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OfferTaskFragment.initView$lambda$4(this.f9147ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding4 = (FragmentOfferTaskLayoutBinding) getBinding();
        if (fragmentOfferTaskLayoutBinding4 != null && (recyclerView = fragmentOfferTaskLayoutBinding4.f11488L11) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        FragmentOfferTaskLayoutBinding fragmentOfferTaskLayoutBinding5 = (FragmentOfferTaskLayoutBinding) getBinding();
        if (fragmentOfferTaskLayoutBinding5 != null && (pageRefreshLayout = fragmentOfferTaskLayoutBinding5.f11491) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.offerTask.iI丨LLL1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OfferTaskFragment.initView$lambda$5(this.f9145ill, (View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((OfferTaskViewModel) getMViewModel()).initData(this.mState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        OfferTaskViewModel offerTaskViewModel = (OfferTaskViewModel) getMViewModel();
        offerTaskViewModel.getVmRecentlyList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.offerTask.I丨iL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OfferTaskFragment.observe$lambda$9$lambda$6(this.f27914IL1Iii, (List) obj);
            }
        });
        offerTaskViewModel.getVmTaskInfo().observe(getViewLifecycleOwner(), new Observer() { // from class: com.novelah.page.offerTask.L丨1丨1丨I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OfferTaskFragment.observe$lambda$9$lambda$8(this.f27915IL1Iii, (GetHomePageTaskInfoResp) obj);
            }
        });
        if (this.mState == 0) {
            p2691lIii.IL1Iii.IL1Iii("ChangTaskState").mo15763IL(this, new Observer() { // from class: com.novelah.page.offerTask.丨il
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    OfferTaskFragment.observe$lambda$10(this.f27916IL1Iii, (String) obj);
                }
            });
        }
    }
}
