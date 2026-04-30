package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.bus.Bus;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.RecommendCategory;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.ruite.ad.utils.ScreenUtils;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0014\u0010\u0015\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/novelah/widget/RecommendView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "recommendCategoryList", "", "Lcom/novelah/net/response/RecommendCategory;", "recycler_view_category", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycler_view_category", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecycler_view_category", "(Landroidx/recyclerview/widget/RecyclerView;)V", "setData", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendView.kt\ncom/novelah/widget/RecommendView\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,131:1\n19#2,4:132\n19#2,4:136\n10#2,2:149\n257#3,2:140\n360#4,7:142\n243#5,6:151\n*S KotlinDebug\n*F\n+ 1 RecommendView.kt\ncom/novelah/widget/RecommendView\n*L\n94#1:132,4\n103#1:136,4\n80#1:149,2\n57#1:140,2\n73#1:142,7\n46#1:151,6\n*E\n"})
public final class RecommendView extends RelativeLayout {

    @Nullable
    private List<RecommendCategory> recommendCategoryList;

    @NotNull
    private RecyclerView recycler_view_category;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3$lambda$2(RecommendView recommendView, BindingAdapter.BindingViewHolder onFastClick, int i) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(onFastClick, "$this$onFastClick");
        RecommendCategory recommendCategory = (RecommendCategory) onFastClick.getModel();
        if (recommendCategory.getHasSelect()) {
            return Unit.INSTANCE;
        }
        List<RecommendCategory> list = recommendView.recommendCategoryList;
        if (list != null) {
            Iterator<RecommendCategory> it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (it.next().getHasSelect()) {
                    break;
                }
                i2++;
            }
            numValueOf = Integer.valueOf(i2);
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() != -1) {
            List<RecommendCategory> list2 = recommendView.recommendCategoryList;
            if (list2 != null) {
                Intrinsics.checkNotNull(numValueOf);
                RecommendCategory recommendCategory2 = list2.get(numValueOf.intValue());
                if (recommendCategory2 != null) {
                    recommendCategory2.setHasSelect(false);
                }
            }
            BindingAdapter bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recommendView.recycler_view_category);
            Intrinsics.checkNotNull(numValueOf);
            bindingAdapter.notifyItemChanged(numValueOf.intValue());
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Recommend_Tag_Click, Integer.class).I1I(Integer.valueOf(onFastClick.getModelPosition()));
        recommendCategory.setHasSelect(true);
        RecyclerUtilsKt.getBindingAdapter(recommendView.recycler_view_category).notifyItemChanged(onFastClick.getModelPosition());
        recommendView.recycler_view_category.smoothScrollToPosition(onFastClick.getModelPosition());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(final Context context, final RecommendView recommendView, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(RecommendCategory.class.getModifiers());
        final int i = R$layout.view_item_category;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(RecommendCategory.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.widget.RecommendView$_init_$lambda$3$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(RecommendCategory.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.widget.RecommendView$_init_$lambda$3$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.widget.ILL丨Ii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendView._init_$lambda$3$lambda$0(context, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onFastClick(R$id.rl_container, new Function2() { // from class: com.novelah.widget.l丨丨i11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendView._init_$lambda$3$lambda$2(this.f13775ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3$lambda$0(Context context, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        RecommendCategory recommendCategory = (RecommendCategory) onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_category)).setText(recommendCategory.getCategory());
        if (recommendCategory.getHasSelect()) {
            ((RelativeLayout) onBind.findView(R$id.rl_container)).setBackgroundResource(2131231012);
            ((TextView) onBind.findView(R$id.tv_category)).setTextColor(context.getResources().getColor(2131101285));
        } else {
            ((RelativeLayout) onBind.findView(R$id.rl_container)).setBackgroundResource(2131231013);
            ((TextView) onBind.findView(R$id.tv_category)).setTextColor(context.getResources().getColor(2131099728));
        }
        onBind.findView(R$id.iv_icon).setVisibility(recommendCategory.getHasIcon() ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) onBind.findView(R$id.rl_container)).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        if (onBind.getModelPosition() == 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = ScreenUtils.dip2px(App.INSTANCE.getInstance(), 15.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = ScreenUtils.dip2px(App.INSTANCE.getInstance(), 8.0f);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final RecyclerView getRecycler_view_category() {
        return this.recycler_view_category;
    }

    public final void setData(@NotNull List<RecommendCategory> recommendCategoryList) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(recommendCategoryList, "recommendCategoryList");
        this.recommendCategoryList = recommendCategoryList;
        List<RecommendCategory> list = recommendCategoryList;
        if (!list.isEmpty() && (recyclerView = this.recycler_view_category) != null) {
            RecyclerUtilsKt.setModels(recyclerView, recommendCategoryList);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (recommendCategoryList.get(i).getHasSelect()) {
                this.recycler_view_category.smoothScrollToPosition(i);
                return;
            }
        }
    }

    public final void setRecycler_view_category(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.recycler_view_category = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullExpressionValue(LayoutInflater.from(context).inflate(R$layout.view_home_category, this), "inflate(...)");
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view_category);
        this.recycler_view_category = recyclerView;
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.widget.iIilII1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecommendView._init_$lambda$3(context, this, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        this.recycler_view_category.setLayoutManager(new LinearLayoutManager(context, 0, false));
        if (context instanceof ComponentActivity) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Recommend_Tag_Select, Integer.class).mo15763IL((LifecycleOwner) context, new Observer() { // from class: com.novelah.widget.RecommendView$special$$inlined$observe$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t) {
                    RecommendCategory recommendCategory;
                    int iIntValue = ((Number) t).intValue();
                    if (this.this$0.getVisibility() != 0 || this.this$0.recommendCategoryList == null || iIntValue < 0) {
                        return;
                    }
                    List list = this.this$0.recommendCategoryList;
                    Intrinsics.checkNotNull(list);
                    if (iIntValue >= list.size()) {
                        return;
                    }
                    List list2 = this.this$0.recommendCategoryList;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            ((RecommendCategory) it.next()).setHasSelect(false);
                        }
                    }
                    List list3 = this.this$0.recommendCategoryList;
                    if (list3 != null && (recommendCategory = (RecommendCategory) list3.get(iIntValue)) != null) {
                        recommendCategory.setHasSelect(true);
                    }
                    RecyclerUtilsKt.getBindingAdapter(this.this$0.getRecycler_view_category()).notifyDataSetChanged();
                    this.this$0.getRecycler_view_category().smoothScrollToPosition(iIntValue);
                }
            });
        }
    }
}
