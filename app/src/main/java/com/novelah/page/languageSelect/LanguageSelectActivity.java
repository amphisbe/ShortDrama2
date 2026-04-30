package com.novelah.page.languageSelect;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.LanguageBean;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ActivityLanguageSelectBinding;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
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
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0014J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014¨\u0006\u0012"}, d2 = {"Lcom/novelah/page/languageSelect/LanguageSelectActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/languageSelect/LanguageSelectVM;", "Lcom/novelah/storyon/databinding/ActivityLanguageSelectBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "initData", "observe", "onBackPressed", "updateSaveState", "setDefaultLanguage", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLanguageSelectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectActivity.kt\ncom/novelah/page/languageSelect/LanguageSelectActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 4 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,155:1\n1755#2,3:156\n243#3,6:159\n10#4,2:165\n10#4,2:167\n*S KotlinDebug\n*F\n+ 1 LanguageSelectActivity.kt\ncom/novelah/page/languageSelect/LanguageSelectActivity\n*L\n114#1:156,3\n31#1:159,6\n97#1:165,2\n98#1:167,2\n*E\n"})
public final class LanguageSelectActivity extends BaseViewModelActivity<LanguageSelectVM, ActivityLanguageSelectBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/languageSelect/LanguageSelectActivity$Companion;", "", "<init>", "()V", "getIntent", "Landroid/content/Intent;", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final Intent getIntent(@Nullable Context context) {
            return new Intent(context, (Class<?>) LanguageSelectActivity.class);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_language_select;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(final LanguageSelectActivity languageSelectActivity, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(LanguageBean.class.getModifiers());
        final int i = R$layout.item_language_select;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(LanguageBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.languageSelect.LanguageSelectActivity$initView$lambda$2$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(LanguageBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.languageSelect.LanguageSelectActivity$initView$lambda$2$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.languageSelect.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LanguageSelectActivity.initView$lambda$2$lambda$0(this.f8883ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.tv_language_name, new Function2() { // from class: com.novelah.page.languageSelect.I丨L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LanguageSelectActivity.initView$lambda$2$lambda$1(this.f8886ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2$lambda$0(LanguageSelectActivity languageSelectActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        LanguageBean languageBean = (LanguageBean) onBind.getModel();
        TextView textView = (TextView) onBind.findView(R$id.tv_language_name);
        if (textView != null) {
            textView.setText(languageBean.getIntro());
        }
        if (languageBean.getChecked() == 1) {
            textView.setBackground(languageSelectActivity.getResources().getDrawable(R$drawable.bg_language_item));
            textView.setTextColor(languageSelectActivity.getResources().getColor(2131099875));
            textView.setTypeface(Typeface.defaultFromStyle(1));
        } else {
            textView.setBackground(languageSelectActivity.getResources().getDrawable(R$drawable.bg_language_un_item));
            textView.setTextColor(languageSelectActivity.getResources().getColor(2131099810));
            textView.setTypeface(Typeface.defaultFromStyle(0));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2$lambda$1(LanguageSelectActivity languageSelectActivity, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        LanguageBean languageBean = (LanguageBean) onClick.getModel();
        languageBean.setChecked(languageBean.getChecked() == 1 ? 0 : 1);
        languageSelectActivity.updateSaveState();
        bindingAdapter.notifyItemChanged(onClick.getModelPosition());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$8$lambda$6(LanguageSelectActivity languageSelectActivity, List list) {
        if (list == null || list.isEmpty()) {
            languageSelectActivity.setDefaultLanguage();
            return Unit.INSTANCE;
        }
        RecyclerView rvLanguageSet = ((ActivityLanguageSelectBinding) languageSelectActivity.getBinding()).f10336;
        Intrinsics.checkNotNullExpressionValue(rvLanguageSet, "rvLanguageSet");
        RecyclerUtilsKt.setModels(rvLanguageSet, list);
        languageSelectActivity.updateSaveState();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setDefaultLanguage() {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(new LanguageBean(MainConstant.en_US, "English", 0));
        arrayList.add(new LanguageBean(MainConstant.id_ID, "Bahasa Indonesia", 0));
        arrayList.add(new LanguageBean(MainConstant.tl_PH, "Filipino", 0));
        arrayList.add(new LanguageBean(MainConstant.th_TH, "ภาษาไทย", 0));
        RecyclerView rvLanguageSet = ((ActivityLanguageSelectBinding) getBinding()).f10336;
        Intrinsics.checkNotNullExpressionValue(rvLanguageSet, "rvLanguageSet");
        RecyclerUtilsKt.setModels(rvLanguageSet, arrayList);
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<LanguageSelectVM> getViewModelClass() {
        return LanguageSelectVM.class;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$5(LanguageSelectActivity languageSelectActivity, View view) {
        BindingAdapter bindingAdapter;
        List<Object> models;
        RecyclerView recyclerView = ((ActivityLanguageSelectBinding) languageSelectActivity.getBinding()).f10336;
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
            TextView textView = ((ActivityLanguageSelectBinding) languageSelectActivity.getBinding()).f10333L11;
            if (textView != null) {
                textView.setClickable(false);
            }
            languageSelectActivity.getMViewModel().saveLanguageList(strSubstring);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$8$lambda$7(LanguageSelectActivity languageSelectActivity, Boolean bool) {
        if (bool.booleanValue()) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_City_Tab, String.class).I1I("");
            p2691lIii.IL1Iii.ILil(BusKeyKt.Show_Language_Guide, String.class).I1I("");
            languageSelectActivity.finish();
        } else {
            ((ActivityLanguageSelectBinding) languageSelectActivity.getBinding()).f10333L11.setClickable(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void updateSaveState() {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.languageSelect.LanguageSelectActivity.updateSaveState():void");
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        getMViewModel().getLanguageList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        RecyclerView rvLanguageSet = ((ActivityLanguageSelectBinding) getBinding()).f10336;
        Intrinsics.checkNotNullExpressionValue(rvLanguageSet, "rvLanguageSet");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rvLanguageSet, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.languageSelect.l丨Li1LL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LanguageSelectActivity.initView$lambda$2(this.f8889ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityLanguageSelectBinding) getBinding()).f10336.setLayoutManager(new GridLayoutManager(this, 3));
        ((ActivityLanguageSelectBinding) getBinding()).f10333L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.languageSelect.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguageSelectActivity.initView$lambda$5(this.f8888ill, view);
            }
        });
        TextView textView = ((ActivityLanguageSelectBinding) getBinding()).f10333L11;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(2131099822));
        }
        TextView textView2 = ((ActivityLanguageSelectBinding) getBinding()).f10333L11;
        if (textView2 != null) {
            textView2.setClickable(false);
        }
        TextView textView3 = ((ActivityLanguageSelectBinding) getBinding()).f10333L11;
        if (textView3 != null) {
            textView3.setBackground(getResources().getDrawable(R$drawable.bg_unsave_btn));
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        LanguageSelectVM mViewModel = getMViewModel();
        mViewModel.getBeans().observe(this, new LanguageSelectActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.languageSelect.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LanguageSelectActivity.observe$lambda$8$lambda$6(this.f8884ill, (List) obj);
            }
        }));
        mViewModel.getSaveState().observe(this, new LanguageSelectActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.languageSelect.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LanguageSelectActivity.observe$lambda$8$lambda$7(this.f8885ill, (Boolean) obj);
            }
        }));
    }
}
