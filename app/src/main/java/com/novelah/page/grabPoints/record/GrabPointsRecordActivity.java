package com.novelah.page.grabPoints.record;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseViewModelActivity;
import com.novelah.adapter.VP2Adapter;
import com.novelah.net.response.DailyTaskBillionPointsMyDetailResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityGrabPointsRecordLayoutBinding;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/novelah/page/grabPoints/record/GrabPointsRecordActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/grabPoints/record/GrabPointsRecordVM;", "Lcom/novelah/storyon/databinding/ActivityGrabPointsRecordLayoutBinding;", "<init>", "()V", "titleList", "", "", "getTitleList", "()Ljava/util/List;", "fragmentList", "Landroidx/fragment/app/Fragment;", "getFragmentList", "getLayoutRes", "", "initView", "", "initData", "observe", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabPointsRecordActivity extends BaseViewModelActivity<GrabPointsRecordVM, ActivityGrabPointsRecordLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int taskID;

    @NotNull
    private final List<String> titleList = new ArrayList();

    @NotNull
    private final List<Fragment> fragmentList = new ArrayList();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/novelah/page/grabPoints/record/GrabPointsRecordActivity$Companion;", "", "<init>", "()V", "taskID", "", "getTaskID", "()I", "setTaskID", "(I)V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "mTaskID", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(@NotNull Context context, int mTaskID) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) GrabPointsRecordActivity.class);
            setTaskID(mTaskID);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        public final int getTaskID() {
            return GrabPointsRecordActivity.taskID;
        }

        public final void setTaskID(int i) {
            GrabPointsRecordActivity.taskID = i;
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_grab_points_record_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$3$lambda$2(GrabPointsRecordActivity grabPointsRecordActivity, DailyTaskBillionPointsMyDetailResp dailyTaskBillionPointsMyDetailResp) {
        if (dailyTaskBillionPointsMyDetailResp != null) {
            ((ActivityGrabPointsRecordLayoutBinding) grabPointsRecordActivity.getBinding()).f10279I1L11L.setText(String.valueOf(dailyTaskBillionPointsMyDetailResp.getJoinCount()));
            ((ActivityGrabPointsRecordLayoutBinding) grabPointsRecordActivity.getBinding()).f10281ILLIi.setText(dailyTaskBillionPointsMyDetailResp.getInvestPointFormat());
            ((ActivityGrabPointsRecordLayoutBinding) grabPointsRecordActivity.getBinding()).f10287li11.setText(dailyTaskBillionPointsMyDetailResp.getReceivePointFormat());
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<Fragment> getFragmentList() {
        return this.fragmentList;
    }

    @NotNull
    public final List<String> getTitleList() {
        return this.titleList;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<GrabPointsRecordVM> getViewModelClass() {
        return GrabPointsRecordVM.class;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        getMViewModel().dailyTaskBillionPointsMyDetail();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityGrabPointsRecordLayoutBinding) getBinding()).f28274LLL.f12645LlIl.setImageResource(R$drawable.back);
        ((ActivityGrabPointsRecordLayoutBinding) getBinding()).f28274LLL.f12645LlIl.setVisibility(0);
        ((ActivityGrabPointsRecordLayoutBinding) getBinding()).f28274LLL.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.grabPoints.record.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8714ill.finish();
            }
        });
        ((ActivityGrabPointsRecordLayoutBinding) getBinding()).f28274LLL.f12643ILLIi.setText(R$string.key90_fd);
        List<String> list = this.titleList;
        String string = getString(R$string.key91_fd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        list.add(string);
        List<String> list2 = this.titleList;
        String string2 = getString(R$string.key92_fd);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        list2.add(string2);
        this.fragmentList.add(new GrabPointsRecordFragment());
        this.fragmentList.add(new GrabPointsRecordMyFragment());
        ((ActivityGrabPointsRecordLayoutBinding) getBinding()).f28275iIilII1.setAdapter(new VP2Adapter(this, this.fragmentList));
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdjustMode(false);
        commonNavigator.setAdapter(new GrabPointsRecordActivity$initView$navigatorAdapter$1(this));
        ((ActivityGrabPointsRecordLayoutBinding) getBinding()).f10283LlIl.setNavigator(commonNavigator);
        ((ActivityGrabPointsRecordLayoutBinding) getBinding()).f28275iIilII1.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.grabPoints.record.GrabPointsRecordActivity.initView.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                ((ActivityGrabPointsRecordLayoutBinding) GrabPointsRecordActivity.this.getBinding()).f10283LlIl.IL1Iii(state);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                ((ActivityGrabPointsRecordLayoutBinding) GrabPointsRecordActivity.this.getBinding()).f10283LlIl.ILil(position, positionOffset, positionOffsetPixels);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                ((ActivityGrabPointsRecordLayoutBinding) GrabPointsRecordActivity.this.getBinding()).f10283LlIl.I1I(position);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        getMViewModel().getVmDailyTaskBillionPointsMyDetailResp().observe(this, new GrabPointsRecordActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.grabPoints.record.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabPointsRecordActivity.observe$lambda$3$lambda$2(this.f8713ill, (DailyTaskBillionPointsMyDetailResp) obj);
            }
        }));
    }
}
