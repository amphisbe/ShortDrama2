package com.novelah.page.offerTask;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.adapter.IL;
import com.novelah.adapter.VP2Adapter;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityOffertaskLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u0004R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/novelah/page/offerTask/OfferTaskActivity;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/ActivityOffertaskLayoutBinding;", "<init>", "()V", "", "getLayoutRes", "()I", "", "initView", "initData", "", "SHOWTYPE", "Ljava/lang/String;", "getSHOWTYPE", "()Ljava/lang/String;", "", "Landroidx/fragment/app/Fragment;", "fragments", "Ljava/util/List;", "data", "Lcom/novelah/adapter/I丨L;", "navigatorAdapter", "Lcom/novelah/adapter/I丨L;", "Lcom/novelah/adapter/VP2Adapter;", "fragmentAdapter", "Lcom/novelah/adapter/VP2Adapter;", "taskID", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOfferTaskActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OfferTaskActivity.kt\ncom/novelah/page/offerTask/OfferTaskActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,138:1\n257#2,2:139\n257#2,2:141\n257#2,2:143\n*S KotlinDebug\n*F\n+ 1 OfferTaskActivity.kt\ncom/novelah/page/offerTask/OfferTaskActivity\n*L\n44#1:139,2\n46#1:141,2\n51#1:143,2\n*E\n"})
public final class OfferTaskActivity extends BaseActivity<ActivityOffertaskLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TASKID = "taskId";

    @Nullable
    private VP2Adapter fragmentAdapter;

    @Nullable
    private IL navigatorAdapter;

    @Nullable
    private String taskID;

    @NotNull
    private final String SHOWTYPE = "showtype";

    @NotNull
    private final List<Fragment> fragments = new ArrayList();

    @NotNull
    private final List<String> data = new ArrayList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/offerTask/OfferTaskActivity$Companion;", "", "<init>", "()V", "TASKID", "", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "taskId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ void open$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            companion.open(context, str);
        }

        public final void open(@NotNull Context context, @Nullable String taskId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OfferTaskActivity.class);
            intent.putExtra(OfferTaskActivity.TASKID, taskId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_offertask_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(OfferTaskActivity offerTaskActivity, View view) {
        H5Activity.INSTANCE.open(offerTaskActivity, AbstractC0675.ILil(MainConstant.APP_H5_OFFERWALL_RULE));
    }

    @NotNull
    public final String getSHOWTYPE() {
        return this.SHOWTYPE;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        Intent intent = getIntent();
        String str = TASKID;
        if (intent.hasExtra(str)) {
            this.taskID = getIntent().getStringExtra(str);
        }
        if (!TextUtils.isEmpty(this.taskID)) {
            OfferTaskFragment offerTaskFragment = new OfferTaskFragment();
            Bundle bundle = new Bundle();
            bundle.putString(str, this.taskID);
            bundle.putInt(this.SHOWTYPE, 0);
            offerTaskFragment.setArguments(bundle);
            this.fragments.add(offerTaskFragment);
        } else {
            OfferTaskFragment offerTaskFragment2 = new OfferTaskFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putInt(this.SHOWTYPE, 0);
            offerTaskFragment2.setArguments(bundle2);
            this.fragments.add(offerTaskFragment2);
        }
        OfferTaskFragment offerTaskFragment3 = new OfferTaskFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putInt(this.SHOWTYPE, 1);
        offerTaskFragment3.setArguments(bundle3);
        this.fragments.add(offerTaskFragment3);
        OfferTaskFragment offerTaskFragment4 = new OfferTaskFragment();
        Bundle bundle4 = new Bundle();
        bundle4.putInt(this.SHOWTYPE, 2);
        offerTaskFragment4.setArguments(bundle4);
        this.fragments.add(offerTaskFragment4);
        List<String> list = this.data;
        AppUtils appUtils = AppUtils.INSTANCE;
        list.add(appUtils.getString(this, R$string.offer_package));
        this.data.add(appUtils.getString(this, R$string.in_progress));
        this.data.add(appUtils.getString(this, R$string.offer_done));
        VP2Adapter vP2Adapter = this.fragmentAdapter;
        Intrinsics.checkNotNull(vP2Adapter);
        vP2Adapter.notifyDataSetChanged();
        IL il2 = this.navigatorAdapter;
        Intrinsics.checkNotNull(il2);
        il2.notifyDataSetChanged();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        getBinding().f10372L11.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.offerTask.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9135ill.finish();
            }
        });
        ImageView titleIvLeftImage = getBinding().f10372L11.f12645LlIl;
        Intrinsics.checkNotNullExpressionValue(titleIvLeftImage, "titleIvLeftImage");
        titleIvLeftImage.setVisibility(0);
        getBinding().f10372L11.f12645LlIl.setImageResource(R$drawable.back);
        View bottomLine = getBinding().f10372L11.f12650;
        Intrinsics.checkNotNullExpressionValue(bottomLine, "bottomLine");
        bottomLine.setVisibility(8);
        getBinding().f10372L11.f12643ILLIi.setText(R$string.quick_package);
        getBinding().f10372L11.f12642IIiI.setImageResource(R$drawable.icon_help);
        ImageView titleIvRightImage = getBinding().f10372L11.f12642IIiI;
        Intrinsics.checkNotNullExpressionValue(titleIvRightImage, "titleIvRightImage");
        titleIvRightImage.setVisibility(0);
        getBinding().f10372L11.f12642IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.offerTask.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OfferTaskActivity.initView$lambda$1(this.f9136ill, view);
            }
        });
        this.fragmentAdapter = new VP2Adapter(this, this.fragments);
        getBinding().f10371IIiI.setAdapter(this.fragmentAdapter);
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdjustMode(true);
        IL il2 = new IL(this, this.data, getBinding().f10371IIiI);
        this.navigatorAdapter = il2;
        commonNavigator.setAdapter(il2);
        getBinding().f10374ill.setNavigator(commonNavigator);
        getBinding().f10371IIiI.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.offerTask.OfferTaskActivity.initView.3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                OfferTaskActivity.this.getBinding().f10374ill.IL1Iii(state);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                OfferTaskActivity.this.getBinding().f10374ill.ILil(position, positionOffset, positionOffsetPixels);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                OfferTaskActivity.this.getBinding().f10374ill.I1I(position);
            }
        });
    }
}
