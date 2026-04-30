package com.novelah.page.bookCity.columnWork;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.GetNovelCatalogListResp;
import com.novelah.net.response.LanguageBean;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.HomeMyColumnLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgBinding;
import com.smartdigimkt.q0.b;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0014J\b\u0010\r\u001a\u00020\nH\u0014J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/bookCity/columnWork/ColumnWorkActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/bookCity/columnWork/ColumnWorkViewModel;", "Lcom/novelah/storyon/databinding/HomeMyColumnLayoutBinding;", "<init>", "()V", "homeColumnPosition", "", "getLayoutRes", "initView", "", "updateSaveState", "initData", "observe", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColumnWorkActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColumnWorkActivity.kt\ncom/novelah/page/bookCity/columnWork/ColumnWorkActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,203:1\n257#2,2:204\n257#2,2:221\n1#3:206\n10#4,2:207\n10#4,2:223\n257#5,6:209\n257#5,6:215\n*S KotlinDebug\n*F\n+ 1 ColumnWorkActivity.kt\ncom/novelah/page/bookCity/columnWork/ColumnWorkActivity\n*L\n43#1:204,2\n167#1:221,2\n77#1:207,2\n180#1:223,2\n51#1:209,6\n85#1:215,6\n*E\n"})
public final class ColumnWorkActivity extends BaseViewModelActivity<ColumnWorkViewModel, HomeMyColumnLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int homeColumnPosition;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/bookCity/columnWork/ColumnWorkActivity$Companion;", "", "<init>", "()V", "getIntent", "Landroid/content/Intent;", AdminPermission.CONTEXT, "Landroid/content/Context;", b.b0, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context, int position) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ColumnWorkActivity.class);
            intent.putExtra("homeMyPosition", position);
            return intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$11$lambda$8(LanguageBean addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_language_select;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$6$lambda$1(GetNovelCatalogListResp addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.home_my_column_item_layout;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.home_my_column_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$11(final ColumnWorkActivity columnWorkActivity, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.bookCity.columnWork.I丨iL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ColumnWorkActivity.initView$lambda$11$lambda$8((LanguageBean) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(LanguageBean.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(LanguageBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(LanguageBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.columnWork.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColumnWorkActivity.initView$lambda$11$lambda$9(this.f8568ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(new int[]{R$id.ll_root}, new Function2() { // from class: com.novelah.page.bookCity.columnWork.丨il
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ColumnWorkActivity.initView$lambda$11$lambda$10(setup, columnWorkActivity, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$11$lambda$10(BindingAdapter bindingAdapter, ColumnWorkActivity columnWorkActivity, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        List<Object> models = bindingAdapter.getModels();
        Object obj = models != null ? models.get(onClick.getModelPosition()) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.novelah.net.response.LanguageBean");
        LanguageBean languageBean = (LanguageBean) obj;
        languageBean.setChecked(languageBean.getChecked() == 1 ? 0 : 1);
        RecyclerView rvLanguageSet = ((HomeMyColumnLayoutBinding) columnWorkActivity.getBinding()).f11618L11;
        Intrinsics.checkNotNullExpressionValue(rvLanguageSet, "rvLanguageSet");
        RecyclerUtilsKt.getBindingAdapter(rvLanguageSet).notifyItemChanged(onClick.getModelPosition());
        columnWorkActivity.updateSaveState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$11$lambda$9(ColumnWorkActivity columnWorkActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        LanguageBean languageBean = (LanguageBean) onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_language_name)).setText(languageBean.getIntro());
        if (languageBean.getChecked() == 1) {
            ((TextView) onBind.findView(R$id.tv_language_name)).setBackground(columnWorkActivity.getResources().getDrawable(R$drawable.bg_language_item));
            ((TextView) onBind.findView(R$id.tv_language_name)).setTextColor(columnWorkActivity.getResources().getColor(2131099875));
            ((TextView) onBind.findView(R$id.tv_language_name)).setTypeface(Typeface.defaultFromStyle(1));
        } else {
            ((TextView) onBind.findView(R$id.tv_language_name)).setBackground(columnWorkActivity.getResources().getDrawable(R$drawable.bg_language_un_item));
            ((TextView) onBind.findView(R$id.tv_language_name)).setTextColor(columnWorkActivity.getResources().getColor(2131099810));
            ((TextView) onBind.findView(R$id.tv_language_name)).setTypeface(Typeface.defaultFromStyle(0));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6(final ColumnWorkActivity columnWorkActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.bookCity.columnWork.IL1Iii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ColumnWorkActivity.initView$lambda$6$lambda$1((GetNovelCatalogListResp) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(GetNovelCatalogListResp.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(GetNovelCatalogListResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(GetNovelCatalogListResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.bookCity.columnWork.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColumnWorkActivity.initView$lambda$6$lambda$4(this.f8571ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.bookCity.columnWork.iI丨LLL1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ColumnWorkActivity.initView$lambda$6$lambda$5(this.f8569ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6$lambda$4(ColumnWorkActivity columnWorkActivity, BindingAdapter.BindingViewHolder onBind) {
        String catalogName;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        GetNovelCatalogListResp getNovelCatalogListResp = (GetNovelCatalogListResp) onBind.getModel();
        if (getNovelCatalogListResp != null && (catalogName = getNovelCatalogListResp.getCatalogName()) != null) {
            if (catalogName.length() <= 0) {
                catalogName = null;
            }
            if (catalogName != null) {
                ((TextView) onBind.findView(R$id.text_name)).setText(catalogName);
            }
        }
        if (onBind.getModelPosition() == columnWorkActivity.homeColumnPosition) {
            ((TextView) onBind.findView(R$id.text_name)).setTextColor(ContextCompat.getColor(onBind.getContext(), 2131101286));
            ((TextView) onBind.findView(R$id.text_name)).setBackgroundResource(2131230918);
        } else {
            ((TextView) onBind.findView(R$id.text_name)).setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100238));
            ((TextView) onBind.findView(R$id.text_name)).setBackgroundResource(2131230916);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6$lambda$5(ColumnWorkActivity columnWorkActivity, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        columnWorkActivity.finish();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Switch_Novel_Column, Integer.class).I1I(Integer.valueOf(onClick.getModelPosition()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$15(ColumnWorkActivity columnWorkActivity, List list) {
        if (list == null || list.isEmpty()) {
            return Unit.INSTANCE;
        }
        RecyclerView rvLanguageSet = ((HomeMyColumnLayoutBinding) columnWorkActivity.getBinding()).f11618L11;
        Intrinsics.checkNotNullExpressionValue(rvLanguageSet, "rvLanguageSet");
        RecyclerUtilsKt.setModels(rvLanguageSet, list);
        TextView tvSelectTip = ((HomeMyColumnLayoutBinding) columnWorkActivity.getBinding()).f11621lliiI1;
        Intrinsics.checkNotNullExpressionValue(tvSelectTip, "tvSelectTip");
        tvSelectTip.setVisibility(0);
        columnWorkActivity.updateSaveState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$16(ColumnWorkActivity columnWorkActivity, List list) {
        if (list == null || list.isEmpty()) {
            return Unit.INSTANCE;
        }
        RecyclerView recyclerView = ((HomeMyColumnLayoutBinding) columnWorkActivity.getBinding()).f11620ill;
        if (recyclerView != null) {
            RecyclerUtilsKt.setModels(recyclerView, list);
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<ColumnWorkViewModel> getViewModelClass() {
        return ColumnWorkViewModel.class;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$14(ColumnWorkActivity columnWorkActivity, View view) {
        BindingAdapter bindingAdapter;
        List<Object> models;
        RecyclerView recyclerView = ((HomeMyColumnLayoutBinding) columnWorkActivity.getBinding()).f11618L11;
        if (recyclerView != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null && (models = bindingAdapter.getModels()) != null) {
            Iterator<Object> it = models.iterator();
            String str = "";
            while (it.hasNext()) {
                LanguageBean languageBean = (LanguageBean) it.next();
                if (languageBean.getChecked() == 1) {
                    str = str + languageBean.getCode() + ",";
                }
            }
            if (str.length() == 0) {
                return;
            }
            String strSubstring = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            TextView textView = ((HomeMyColumnLayoutBinding) columnWorkActivity.getBinding()).f11617IIiI;
            if (textView != null) {
                textView.setClickable(false);
            }
            columnWorkActivity.getMViewModel().saveLanguageList(strSubstring);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$17(ColumnWorkActivity columnWorkActivity, Boolean bool) {
        if (bool.booleanValue()) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_City_Tab, String.class).I1I("");
            columnWorkActivity.finish();
        } else {
            ((HomeMyColumnLayoutBinding) columnWorkActivity.getBinding()).f11617IIiI.setClickable(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateSaveState() {
        List<Object> models;
        RecyclerView recyclerView = ((HomeMyColumnLayoutBinding) getBinding()).f11618L11;
        if (recyclerView != null && (models = RecyclerUtilsKt.getModels(recyclerView)) != null && models.isEmpty()) {
            return;
        }
        RecyclerView rvLanguageSet = ((HomeMyColumnLayoutBinding) getBinding()).f11618L11;
        Intrinsics.checkNotNullExpressionValue(rvLanguageSet, "rvLanguageSet");
        List<Object> models2 = RecyclerUtilsKt.getModels(rvLanguageSet);
        Intrinsics.checkNotNull(models2, "null cannot be cast to non-null type kotlin.collections.List<com.novelah.net.response.LanguageBean>");
        Iterator<Object> it = models2.iterator();
        while (it.hasNext()) {
            if (((LanguageBean) it.next()).getChecked() == 1) {
                ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI.setTextColor(getResources().getColor(2131101285));
                ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI.setBackground(getResources().getDrawable(R$drawable.bg_save_btn));
                ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI.setClickable(true);
                return;
            }
        }
        ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI.setClickable(false);
        ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI.setTextColor(getResources().getColor(2131099822));
        ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI.setBackground(getResources().getDrawable(R$drawable.bg_unsave_btn));
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        this.homeColumnPosition = getIntent().getIntExtra("homeMyPosition", 0);
        getMViewModel().getCatalogList();
        getMViewModel().getLanguageList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding = ((HomeMyColumnLayoutBinding) getBinding()).f11619LlIl;
        if (uicompTitleBarWhiteBgBinding != null && (imageView3 = uicompTitleBarWhiteBgBinding.f12645LlIl) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.columnWork.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8563ill.finish();
                }
            });
        }
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding2 = ((HomeMyColumnLayoutBinding) getBinding()).f11619LlIl;
        if (uicompTitleBarWhiteBgBinding2 != null && (imageView2 = uicompTitleBarWhiteBgBinding2.f12645LlIl) != null) {
            imageView2.setImageResource(R$drawable.back);
        }
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding3 = ((HomeMyColumnLayoutBinding) getBinding()).f11619LlIl;
        if (uicompTitleBarWhiteBgBinding3 != null && (imageView = uicompTitleBarWhiteBgBinding3.f12645LlIl) != null) {
            imageView.setVisibility(0);
        }
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding4 = ((HomeMyColumnLayoutBinding) getBinding()).f11619LlIl;
        if (uicompTitleBarWhiteBgBinding4 != null && (textView3 = uicompTitleBarWhiteBgBinding4.f12643ILLIi) != null) {
            textView3.setText(R$string.my_booktype);
        }
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding5 = ((HomeMyColumnLayoutBinding) getBinding()).f11619LlIl;
        if (uicompTitleBarWhiteBgBinding5 != null && (textView2 = uicompTitleBarWhiteBgBinding5.f12643ILLIi) != null) {
            textView2.setTextColor(getResources().getColor(2131099727));
        }
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding6 = ((HomeMyColumnLayoutBinding) getBinding()).f11619LlIl;
        if (uicompTitleBarWhiteBgBinding6 != null && (textView = uicompTitleBarWhiteBgBinding6.f12643ILLIi) != null) {
            textView.setTypeface(Typeface.defaultFromStyle(1));
        }
        RecyclerView homeMyColumnRecycler = ((HomeMyColumnLayoutBinding) getBinding()).f11620ill;
        Intrinsics.checkNotNullExpressionValue(homeMyColumnRecycler, "homeMyColumnRecycler");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(homeMyColumnRecycler, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookCity.columnWork.Ll丨1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ColumnWorkActivity.initView$lambda$6(this.f8567ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView recyclerView = ((HomeMyColumnLayoutBinding) getBinding()).f11620ill;
        if (recyclerView != null) {
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this, 0, 1);
            flexboxLayoutManager.m5573li11(0);
            recyclerView.setLayoutManager(flexboxLayoutManager);
        }
        RecyclerView rvLanguageSet = ((HomeMyColumnLayoutBinding) getBinding()).f11618L11;
        Intrinsics.checkNotNullExpressionValue(rvLanguageSet, "rvLanguageSet");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rvLanguageSet, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookCity.columnWork.lIi丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ColumnWorkActivity.initView$lambda$11(this.f8570ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((HomeMyColumnLayoutBinding) getBinding()).f11618L11.setLayoutManager(new GridLayoutManager(this, 3));
        ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.columnWork.IL丨丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColumnWorkActivity.initView$lambda$14(this.f8565ill, view);
            }
        });
        TextView textView4 = ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI;
        if (textView4 != null) {
            textView4.setTextColor(getResources().getColor(2131099822));
        }
        TextView textView5 = ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI;
        if (textView5 != null) {
            textView5.setClickable(false);
        }
        TextView textView6 = ((HomeMyColumnLayoutBinding) getBinding()).f11617IIiI;
        if (textView6 != null) {
            textView6.setBackground(getResources().getDrawable(R$drawable.bg_unsave_btn));
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        ColumnWorkViewModel mViewModel = getMViewModel();
        mViewModel.getLanguageBeans().observe(this, new ColumnWorkActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.columnWork.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColumnWorkActivity.observe$lambda$18$lambda$15(this.f8564ill, (List) obj);
            }
        }));
        mViewModel.getVmCatalogList().observe(this, new ColumnWorkActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.columnWork.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColumnWorkActivity.observe$lambda$18$lambda$16(this.f8562ill, (List) obj);
            }
        }));
        mViewModel.getSaveState().observe(this, new ColumnWorkActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookCity.columnWork.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColumnWorkActivity.observe$lambda$18$lambda$17(this.f8566ill, (Boolean) obj);
            }
        }));
    }
}
