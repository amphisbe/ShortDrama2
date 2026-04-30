package com.novelah.page.grabPoints.record;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.novelah.net.response.BillionPointsDetail;
import com.novelah.net.response.BillionPointsUserDetail;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailRank;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailResp;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentGrabPointsRecordLayoutBinding;
import com.novelah.util.ILLIi;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0014J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/novelah/page/grabPoints/record/GrabPointsRecordFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/grabPoints/record/GrabPointsRecordFragmentVM;", "Lcom/novelah/storyon/databinding/FragmentGrabPointsRecordLayoutBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "lazyInitData", "onResume", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabPointsRecordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsRecordFragment.kt\ncom/novelah/page/grabPoints/record/GrabPointsRecordFragment\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,235:1\n243#2,6:236\n*S KotlinDebug\n*F\n+ 1 GrabPointsRecordFragment.kt\ncom/novelah/page/grabPoints/record/GrabPointsRecordFragment\n*L\n38#1:236,6\n*E\n"})
public final class GrabPointsRecordFragment extends BaseRecyclerViewModelFragment<GrabPointsRecordFragmentVM, FragmentGrabPointsRecordLayoutBinding> {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8$lambda$7(GrabPointsRecordFragment grabPointsRecordFragment, final BindingAdapter bindingAdapter, final BindingAdapter.BindingViewHolder onBind) {
        BillionPointsUserDetail userTaskDetail;
        Context context;
        int i;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final DailyTaskBillionPointsLastDetailResp dailyTaskBillionPointsLastDetailResp = (DailyTaskBillionPointsLastDetailResp) onBind.getModel();
        TextView textView = (TextView) onBind.findView(R$id.tv_issue_number);
        Context context2 = onBind.getContext();
        BillionPointsDetail taskDetail = dailyTaskBillionPointsLastDetailResp.getTaskDetail();
        textView.setText(context2.getString(R$string.key58_fd, String.valueOf(taskDetail != null ? Integer.valueOf(taskDetail.getPeriodNo()) : null)));
        TextView textView2 = (TextView) onBind.findView(R$id.tv_share_state);
        BillionPointsUserDetail userTaskDetail2 = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
        textView2.setVisibility(((userTaskDetail2 == null || userTaskDetail2.getJoinStatus() != 0) && ((userTaskDetail = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail()) == null || userTaskDetail.getJoinStatus() != 1)) ? 0 : 8);
        BillionPointsUserDetail userTaskDetail3 = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
        if (userTaskDetail3 == null || userTaskDetail3.getJoinStatus() != 2) {
            context = onBind.getContext();
            i = R$string.key83_fd;
        } else {
            context = onBind.getContext();
            i = R$string.key82_fd;
        }
        textView2.setText(context.getString(i));
        TextView textView3 = (TextView) onBind.findView(R$id.tv_share_state);
        Context context3 = onBind.getContext();
        BillionPointsUserDetail userTaskDetail4 = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
        textView3.setBackground(ContextCompat.getDrawable(context3, (userTaskDetail4 == null || userTaskDetail4.getJoinStatus() != 3) ? R$drawable.bg_grab_share_failed : R$drawable.bg_grab_share_success));
        TextView textView4 = (TextView) onBind.findView(R$id.tv_share_state);
        Context context4 = onBind.getContext();
        BillionPointsUserDetail userTaskDetail5 = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
        textView4.setTextColor(ContextCompat.getColor(context4, (userTaskDetail5 == null || userTaskDetail5.getJoinStatus() != 3) ? R$color.color_share_failed : R$color.color_share_success));
        TextView textView5 = (TextView) onBind.findView(R$id.tv_success_number);
        BillionPointsDetail taskDetail2 = dailyTaskBillionPointsLastDetailResp.getTaskDetail();
        textView5.setText(taskDetail2 != null ? taskDetail2.getSuccessUserCountFormat() : null);
        TextView textView6 = (TextView) onBind.findView(R$id.tv_fail_number);
        BillionPointsDetail taskDetail3 = dailyTaskBillionPointsLastDetailResp.getTaskDetail();
        textView6.setText(taskDetail3 != null ? taskDetail3.getFailUserCountFormat() : null);
        TextView textView7 = (TextView) onBind.findView(R$id.tv_my_state);
        BillionPointsUserDetail userTaskDetail6 = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
        Integer numValueOf = userTaskDetail6 != null ? Integer.valueOf(userTaskDetail6.getJoinStatus()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            ((ImageView) onBind.findView(R$id.iv_my_number_info)).setVisibility(8);
            ((TextView) onBind.findView(R$id.tv_my_number)).setText("0");
            textView7.setText(onBind.getContext().getString(R$string.key84_fd));
        } else if (numValueOf == null || numValueOf.intValue() != 1) {
            if (numValueOf != null && numValueOf.intValue() == 2) {
                ((ImageView) onBind.findView(R$id.iv_my_number_info)).setVisibility(8);
                ((TextView) onBind.findView(R$id.tv_my_number)).setText("0");
                textView7.setText(onBind.getContext().getString(R$string.key85_fd));
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                ((ImageView) onBind.findView(R$id.iv_my_number_info)).setVisibility(0);
                TextView textView8 = (TextView) onBind.findView(R$id.tv_my_number);
                BillionPointsUserDetail userTaskDetail7 = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
                textView8.setText(userTaskDetail7 != null ? userTaskDetail7.getReceivePointFormat() : null);
                textView7.setText(onBind.getContext().getString(R$string.key86_fd));
            }
        }
        ((TextView) onBind.findView(R$id.tv_expand_collapse)).setText(grabPointsRecordFragment.getString(dailyTaskBillionPointsLastDetailResp.isExpand() ? R$string.key12_dg : R$string.key139_fd));
        ((ImageView) onBind.findView(R$id.iv_expand_collapse)).setImageResource(dailyTaskBillionPointsLastDetailResp.isExpand() ? R$drawable.ic_collapse : R$drawable.ic_expand);
        ((ConstraintLayout) onBind.findView(R$id.cl_item_info)).setVisibility(dailyTaskBillionPointsLastDetailResp.isExpand() ? 0 : 8);
        List<DailyTaskBillionPointsLastDetailRank> rankList = dailyTaskBillionPointsLastDetailResp.getRankList();
        if (rankList != null) {
            if (!rankList.isEmpty()) {
                DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank = rankList.get(0);
                ((TextView) onBind.findView(R$id.tv_record_number_one)).setText(dailyTaskBillionPointsLastDetailRank.getInvestPointFormat());
                ((TextView) onBind.findView(R$id.tv_record_number_name_one)).setText(dailyTaskBillionPointsLastDetailRank.getNickName());
                ((TextView) onBind.findView(R$id.tv_record_number_one_gold)).setText(dailyTaskBillionPointsLastDetailRank.getReceivePointFormat());
                try {
                    Intrinsics.checkNotNull(((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(dailyTaskBillionPointsLastDetailRank.getPhoto()).m139951(2131231472)).Lil(2131231472)).m4194iLI((ImageView) onBind.findView(R$id.civ_record_number_one)));
                } catch (Exception unused) {
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (rankList.size() >= 2) {
                DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank2 = rankList.get(1);
                ((TextView) onBind.findView(R$id.tv_record_number_two)).setText(dailyTaskBillionPointsLastDetailRank2.getInvestPointFormat());
                ((TextView) onBind.findView(R$id.tv_record_number_name_two)).setText(dailyTaskBillionPointsLastDetailRank2.getNickName());
                ((TextView) onBind.findView(R$id.tv_record_number_two_gold)).setText(dailyTaskBillionPointsLastDetailRank2.getReceivePointFormat());
                try {
                    Intrinsics.checkNotNull(((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(dailyTaskBillionPointsLastDetailRank2.getPhoto()).m139951(2131231472)).Lil(2131231472)).m4194iLI((ImageView) onBind.findView(R$id.civ_record_number_two)));
                } catch (Exception unused2) {
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            if (rankList.size() >= 3) {
                DailyTaskBillionPointsLastDetailRank dailyTaskBillionPointsLastDetailRank3 = rankList.get(2);
                ((TextView) onBind.findView(R$id.tv_record_number_three)).setText(dailyTaskBillionPointsLastDetailRank3.getInvestPointFormat());
                ((TextView) onBind.findView(R$id.tv_record_number_name_three)).setText(dailyTaskBillionPointsLastDetailRank3.getNickName());
                ((TextView) onBind.findView(R$id.tv_record_number_three_gold)).setText(dailyTaskBillionPointsLastDetailRank3.getReceivePointFormat());
                try {
                    Intrinsics.checkNotNull(((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(dailyTaskBillionPointsLastDetailRank3.getPhoto()).m139951(2131231472)).Lil(2131231472)).m4194iLI((ImageView) onBind.findView(R$id.civ_record_number_three)));
                } catch (Exception unused3) {
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        }
        ((LinearLayout) onBind.findView(R$id.ll_my_number)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.grabPoints.record.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointsRecordFragment.initView$lambda$8$lambda$7$lambda$5(dailyTaskBillionPointsLastDetailResp, onBind, view);
            }
        });
        ((LinearLayout) onBind.findView(R$id.ll_expand_collapse)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.grabPoints.record.lIi丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrabPointsRecordFragment.initView$lambda$8$lambda$7$lambda$6(dailyTaskBillionPointsLastDetailResp, bindingAdapter, onBind, view);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_grab_points_record_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(GrabPointsRecordFragment grabPointsRecordFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((GrabPointsRecordFragmentVM) grabPointsRecordFragment.getMViewModel()).initData(GrabPointsRecordActivity.INSTANCE.getTaskID());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$10(View onError, Object obj) {
        Intrinsics.checkNotNullParameter(onError, "$this$onError");
        ((LinearLayout) onError.findViewById(R$id.ll_empty_bg)).setBackgroundColor(ContextCompat.getColor(onError.getContext(), R$color.color_FFF6E5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$11(View onLoading, Object obj) {
        Intrinsics.checkNotNullParameter(onLoading, "$this$onLoading");
        ((LinearLayout) onLoading.findViewById(R$id.ll_load_bg)).setBackgroundColor(ContextCompat.getColor(onLoading.getContext(), R$color.color_FFF6E5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(final GrabPointsRecordFragment grabPointsRecordFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(DailyTaskBillionPointsLastDetailResp.class.getModifiers());
        final int i = R$layout.item_grab_points_record_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(DailyTaskBillionPointsLastDetailResp.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.grabPoints.record.GrabPointsRecordFragment$initView$lambda$8$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(DailyTaskBillionPointsLastDetailResp.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.grabPoints.record.GrabPointsRecordFragment$initView$lambda$8$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.grabPoints.record.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsRecordFragment.initView$lambda$8$lambda$7(this.f8726ill, setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((LinearLayout) onEmpty.findViewById(R$id.ll_empty_bg)).setBackgroundColor(ContextCompat.getColor(onEmpty.getContext(), R$color.color_FFF6E5));
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<GrabPointsRecordFragmentVM> getViewModelClass() {
        return GrabPointsRecordFragmentVM.class;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$7$lambda$5(DailyTaskBillionPointsLastDetailResp dailyTaskBillionPointsLastDetailResp, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        String investPointFormat;
        BillionPointsUserDetail userTaskDetail = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
        if (userTaskDetail != null && userTaskDetail.getJoinStatus() == 3) {
            Context context = bindingViewHolder.getContext();
            Context context2 = bindingViewHolder.getContext();
            BillionPointsUserDetail userTaskDetail2 = dailyTaskBillionPointsLastDetailResp.getUserTaskDetail();
            if (userTaskDetail2 != null) {
                investPointFormat = userTaskDetail2.getInvestPointFormat();
            } else {
                investPointFormat = null;
            }
            ILLIi.I1I(context, context2.getString(R$string.key87_fd, String.valueOf(investPointFormat)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$7$lambda$6(DailyTaskBillionPointsLastDetailResp dailyTaskBillionPointsLastDetailResp, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        dailyTaskBillionPointsLastDetailResp.setExpand(!dailyTaskBillionPointsLastDetailResp.isExpand());
        bindingAdapter.notifyItemChanged(bindingViewHolder.getModelPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$13$lambda$12(GrabPointsRecordFragment grabPointsRecordFragment, List list) {
        RecyclerView recyclerView;
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding = (FragmentGrabPointsRecordLayoutBinding) grabPointsRecordFragment.getBinding();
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
            pageRefreshLayout5.onRefresh(new Function1() { // from class: com.novelah.page.grabPoints.record.iI丨LLL1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GrabPointsRecordFragment.initView$lambda$0(this.f8721ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding2 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding2 != null && (pageRefreshLayout4 = fragmentGrabPointsRecordLayoutBinding2.f11441ill) != null) {
            pageRefreshLayout4.setEnableLoadMore(false);
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding3 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding3 != null && (recyclerView = fragmentGrabPointsRecordLayoutBinding3.f11442) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.grabPoints.record.I丨iL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordFragment.initView$lambda$8(this.f8716ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding4 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding4 != null && (pageRefreshLayout3 = fragmentGrabPointsRecordLayoutBinding4.f11441ill) != null) {
            pageRefreshLayout3.onEmpty(new Function2() { // from class: com.novelah.page.grabPoints.record.L丨1丨1丨I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordFragment.initView$lambda$9((View) obj, obj2);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding5 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding5 != null && (pageRefreshLayout2 = fragmentGrabPointsRecordLayoutBinding5.f11441ill) != null) {
            pageRefreshLayout2.onError(new Function2() { // from class: com.novelah.page.grabPoints.record.丨il
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordFragment.initView$lambda$10((View) obj, obj2);
                }
            });
        }
        FragmentGrabPointsRecordLayoutBinding fragmentGrabPointsRecordLayoutBinding6 = (FragmentGrabPointsRecordLayoutBinding) getBinding();
        if (fragmentGrabPointsRecordLayoutBinding6 != null && (pageRefreshLayout = fragmentGrabPointsRecordLayoutBinding6.f11441ill) != null) {
            pageRefreshLayout.onLoading(new Function2() { // from class: com.novelah.page.grabPoints.record.ILL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabPointsRecordFragment.initView$lambda$11((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((GrabPointsRecordFragmentVM) getMViewModel()).initData(GrabPointsRecordActivity.INSTANCE.getTaskID());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((GrabPointsRecordFragmentVM) getMViewModel()).getMyReadHistoryBeanList().observe(getViewLifecycleOwner(), new GrabPointsRecordFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.record.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsRecordFragment.observe$lambda$13$lambda$12(this.f8715ill, (List) obj);
            }
        }));
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
