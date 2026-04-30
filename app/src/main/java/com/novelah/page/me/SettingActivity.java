package com.novelah.page.me;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.sdk.AppLovinCmpError;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.example.mvvm.utils.AppUtils;
import com.novelah.net.response.CheckVersionRes;
import com.novelah.net.response.GetMyPageMenuItemBean;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivitySettingLayoutBinding;
import com.novelah.util.CacheUtilKt;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\u000bH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/novelah/page/me/SettingActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/me/SettingVM;", "Lcom/novelah/storyon/databinding/ActivitySettingLayoutBinding;", "<init>", "()V", "mCheckVersionResponse", "Lcom/novelah/net/response/CheckVersionRes;", "getLayoutRes", "", "initView", "", "OpenOrCloseSub", "subscribeState", "initData", "observe", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingActivity.kt\ncom/novelah/page/me/SettingActivity\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,340:1\n257#2,6:341\n*S KotlinDebug\n*F\n+ 1 SettingActivity.kt\ncom/novelah/page/me/SettingActivity\n*L\n60#1:341,6\n*E\n"})
public final class SettingActivity extends BaseRecyclerViewModelActivity<SettingVM, ActivitySettingLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private CheckVersionRes mCheckVersionResponse;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/me/SettingActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) SettingActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012c, code lost:
    
        if (r5.equals("app_facebookpage") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0136, code lost:
    
        if (r5.equals("app_out_page") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013a, code lost:
    
        com.example.mvvm.utils.AppUtils.INSTANCE.startBrowser(((com.novelah.net.response.GetMyPageMenuItemBean) r2.element).getLinkurl(), r3.getContext());
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0179, code lost:
    
        if (r5.equals("app_common_problems") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b1, code lost:
    
        if (r5.equals("app_in_page_logout") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f2, code lost:
    
        com.novelah.page.h5.H5Activity.INSTANCE.open(r3.getContext(), ((com.novelah.net.response.GetMyPageMenuItemBean) r2.element).getLinkurl());
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void initView$lambda$7$lambda$6$lambda$3(kotlin.jvm.internal.Ref.ObjectRef r2, com.drake.brv.BindingAdapter.BindingViewHolder r3, com.novelah.page.me.SettingActivity r4, android.view.View r5) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.SettingActivity.initView$lambda$7$lambda$6$lambda$3(kotlin.jvm.internal.Ref$ObjectRef, com.drake.brv.BindingAdapter$BindingViewHolder, com.novelah.page.me.SettingActivity, android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$6$lambda$3$lambda$2(AppLovinCmpError appLovinCmpError) {
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_setting_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final SettingActivity settingActivity, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.me.llI
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SettingActivity.initView$lambda$7$lambda$1((GetMyPageMenuItemBean) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(GetMyPageMenuItemBean.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(GetMyPageMenuItemBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(GetMyPageMenuItemBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.me.l1IIi1丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingActivity.initView$lambda$7$lambda$6(setup, settingActivity, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int initView$lambda$7$lambda$1(GetMyPageMenuItemBean addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        String menustyle = addType.getMenustyle();
        switch (menustyle.hashCode()) {
            case 49:
                return !menustyle.equals("1") ? R$layout.item_setting_my_split_layout : R$layout.item_setting_my_supertextview_layout;
            case 50:
                return !menustyle.equals("2") ? R$layout.item_setting_my_split_layout : R$layout.item_setting_my_about_layout;
            case 51:
                menustyle.equals("3");
                return R$layout.item_setting_my_split_layout;
            case 52:
                return !menustyle.equals("4") ? R$layout.item_setting_my_split_layout : R$layout.item_setting_my_tip_layout;
            case 53:
                return menustyle.equals("5") ? R$layout.item_setting_my_supertextview_layout : R$layout.item_setting_my_split_layout;
            default:
                return R$layout.item_setting_my_split_layout;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$7$lambda$6(final BindingAdapter bindingAdapter, final SettingActivity settingActivity, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        switch (onBind.getItemViewType()) {
            case R$layout.item_setting_my_about_layout /* 2131558764 */:
                ((TextView) onBind.findView(R$id.tv_about_this_app)).setText(((GetMyPageMenuItemBean) objectRef.element).getMenuname());
                break;
            case R$layout.item_setting_my_supertextview_layout /* 2131558766 */:
                List<Object> models = bindingAdapter.getModels();
                Intrinsics.checkNotNull(models);
                if (models.size() <= onBind.getModelPosition() + 1 || Intrinsics.areEqual(((GetMyPageMenuItemBean) bindingAdapter.getModel(onBind.getModelPosition() + 1)).getMenustyle(), "2") || Intrinsics.areEqual(((GetMyPageMenuItemBean) bindingAdapter.getModel(onBind.getModelPosition() + 1)).getMenustyle(), "3")) {
                    onBind.findView(R$id.view_home_line).setVisibility(8);
                } else {
                    onBind.findView(R$id.view_home_line).setVisibility(0);
                }
                ((TextView) onBind.findView(R$id.tv_mune_name)).setText(((GetMyPageMenuItemBean) objectRef.element).getMenuname());
                ((TextView) onBind.findView(R$id.tv_mune_right)).setText(((GetMyPageMenuItemBean) objectRef.element).getMenuintro());
                if (((GetMyPageMenuItemBean) objectRef.element).getFontstyle().length() > 0) {
                    try {
                        ((TextView) onBind.findView(R$id.tv_mune_right)).setTextColor(Color.parseColor("#" + ((GetMyPageMenuItemBean) objectRef.element).getFontstyle()));
                        break;
                    } catch (Exception unused) {
                    }
                }
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((GetMyPageMenuItemBean) objectRef.element).getMenuicon()).m14001il()).Lil(R$drawable.icon_default_menu)).m139951(R$drawable.icon_default_menu)).m4194iLI((ImageView) onBind.findView(R$id.iv_left_menu));
                List<Object> models2 = bindingAdapter.getModels();
                Intrinsics.checkNotNull(models2);
                if (!models2.isEmpty()) {
                    int modelPosition = onBind.getModelPosition();
                    List<Object> models3 = bindingAdapter.getModels();
                    Intrinsics.checkNotNull(models3);
                    if (modelPosition == models3.size() - 1) {
                        onBind.findView(R$id.view_home_line).setVisibility(8);
                    }
                }
                String menucode = ((GetMyPageMenuItemBean) objectRef.element).getMenucode();
                if (Intrinsics.areEqual(menucode, "app_clearcache")) {
                    ((TextView) onBind.findView(R$id.tv_mune_right)).setText(CacheUtilKt.getCacheSize(onBind.getContext()));
                } else if (!Intrinsics.areEqual(menucode, "app_appversion")) {
                    ((ImageView) onBind.findView(R$id.iv_mune_right)).setImageResource(R$drawable.home_right_arrow);
                    ((ImageView) onBind.findView(R$id.iv_mune_dot)).setVisibility(8);
                    ImageView imageView = (ImageView) onBind.findView(R$id.iv_mune_right);
                    if (!Intrinsics.areEqual(((GetMyPageMenuItemBean) objectRef.element).getMenustyle(), "5")) {
                        imageView.setImageResource(R$drawable.home_right_arrow);
                    } else if (((GetMyPageMenuItemBean) objectRef.element).getSubscribeState() == 1) {
                        imageView.setImageResource(R$drawable.ic_open);
                    } else {
                        imageView.setImageResource(R$drawable.ic_open_day);
                    }
                } else if (settingActivity.mCheckVersionResponse == null) {
                    ((TextView) onBind.findView(R$id.tv_mune_right)).setText(AppUtils.INSTANCE.appVersionName(onBind.getContext()));
                    ((ImageView) onBind.findView(R$id.iv_mune_dot)).setVisibility(8);
                } else {
                    ((TextView) onBind.findView(R$id.tv_mune_right)).setText(R$string.new_version);
                    ((ImageView) onBind.findView(R$id.iv_mune_dot)).setVisibility(0);
                }
                onBind.findView(R$id.rl_mune).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.丨丨丨丨
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SettingActivity.initView$lambda$7$lambda$6$lambda$3(objectRef, onBind, settingActivity, view);
                    }
                });
                onBind.findView(R$id.iv_mune_right).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.L11丨
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SettingActivity.initView$lambda$7$lambda$6$lambda$4(objectRef, onBind, bindingAdapter, settingActivity, view);
                    }
                });
                break;
            case R$layout.item_setting_my_tip_layout /* 2131558767 */:
                ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((GetMyPageMenuItemBean) objectRef.element).getMenuicon()).Lil(R$drawable.delete_remind)).m139951(R$drawable.delete_remind)).m4194iLI((ImageView) onBind.findView(R$id.iv_left_tip));
                ((TextView) onBind.findView(R$id.tv_item_tip)).setText(((GetMyPageMenuItemBean) objectRef.element).getMenuname());
                ((TextView) onBind.findView(R$id.tv_open)).setText(((GetMyPageMenuItemBean) objectRef.element).getMenuintro());
                ((TextView) onBind.findView(R$id.tv_open)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.LlIl丨
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SettingActivity.initView$lambda$7$lambda$6$lambda$5(onBind, objectRef, view);
                    }
                });
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$4(Ref.ObjectRef objectRef, BindingAdapter.BindingViewHolder bindingViewHolder, BindingAdapter bindingAdapter, SettingActivity settingActivity, View view) {
        if (Intrinsics.areEqual(((GetMyPageMenuItemBean) objectRef.element).getMenustyle(), "5")) {
            if (((GetMyPageMenuItemBean) objectRef.element).getSubscribeState() == 1) {
                ((GetMyPageMenuItemBean) bindingViewHolder.getModel()).setSubscribeState(0);
            } else {
                ((GetMyPageMenuItemBean) bindingViewHolder.getModel()).setSubscribeState(1);
            }
            bindingAdapter.notifyItemChanged(bindingViewHolder.getModelPosition());
            settingActivity.OpenOrCloseSub(((GetMyPageMenuItemBean) bindingViewHolder.getModel()).getSubscribeState());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$5(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        H5Activity.INSTANCE.open(bindingViewHolder.getContext(), ((GetMyPageMenuItemBean) objectRef.element).getLinkurl(), ((GetMyPageMenuItemBean) objectRef.element).getMenucode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$10$lambda$9(SettingActivity settingActivity, CheckVersionRes checkVersionRes) {
        settingActivity.mCheckVersionResponse = checkVersionRes;
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<SettingVM> getViewModelClass() {
        return SettingVM.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void OpenOrCloseSub(int subscribeState) {
        ((SettingVM) getMViewModel()).OpenOrCloseSub(subscribeState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$10$lambda$8(SettingActivity settingActivity, List list) {
        RecyclerView recycler = ((ActivitySettingLayoutBinding) settingActivity.getBinding()).f10475L11;
        Intrinsics.checkNotNullExpressionValue(recycler, "recycler");
        RecyclerUtilsKt.setModels(recycler, list);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @NotNull
    public PageRefreshLayout getPageRefreshLayout() {
        PageRefreshLayout prlRoot = ((ActivitySettingLayoutBinding) getBinding()).f10479;
        Intrinsics.checkNotNullExpressionValue(prlRoot, "prlRoot");
        return prlRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @Nullable
    public RecyclerView getRecycleView() {
        return ((ActivitySettingLayoutBinding) getBinding()).f10475L11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        ((SettingVM) getMViewModel()).checkVersion();
        ((SettingVM) getMViewModel()).getMenuBeans();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivitySettingLayoutBinding) getBinding()).f10474IIiI.f12645LlIl.setImageResource(R$drawable.back);
        ((ActivitySettingLayoutBinding) getBinding()).f10474IIiI.f12645LlIl.setVisibility(0);
        ((ActivitySettingLayoutBinding) getBinding()).f10474IIiI.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.LI丨丨l丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8945ill.finish();
            }
        });
        ((ActivitySettingLayoutBinding) getBinding()).f10474IIiI.f12643ILLIi.setText(R$string.notification_open_setting_me);
        RecyclerView recycler = ((ActivitySettingLayoutBinding) getBinding()).f10475L11;
        Intrinsics.checkNotNullExpressionValue(recycler, "recycler");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recycler, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.me.il丨l丨
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SettingActivity.initView$lambda$7(this.f8962ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivitySettingLayoutBinding) getBinding()).f10475L11.setLayoutManager(new LinearLayoutManager(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        SettingVM settingVM = (SettingVM) getMViewModel();
        settingVM.getVmMenuBeans().observe(this, new SettingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.丨iI丨丨LLl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingActivity.observe$lambda$10$lambda$8(this.f8974ill, (List) obj);
            }
        }));
        settingVM.getVmVersionInfo().observe(this, new SettingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.I丨Ii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingActivity.observe$lambda$10$lambda$9(this.f8938ill, (CheckVersionRes) obj);
            }
        }));
    }
}
