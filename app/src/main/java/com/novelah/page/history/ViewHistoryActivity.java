package com.novelah.page.history;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.adapter.VP2Adapter;
import com.novelah.key.AppConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.page.history.author.ViewAuthorHistoryFragment;
import com.novelah.page.history.read.ViewBookHistoryFragment;
import com.novelah.page.history.video.ViewVideoHistoryFragment;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityReadHistoryBinding;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/novelah/page/history/ViewHistoryActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/history/ViewHistoryVM;", "Lcom/novelah/storyon/databinding/ActivityReadHistoryBinding;", "<init>", "()V", "titleList", "", "", "getTitleList", "()Ljava/util/List;", "fragmentList", "Landroidx/fragment/app/Fragment;", "getFragmentList", "getLayoutRes", "", "initView", "", "initData", "observe", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewHistoryActivity.kt\ncom/novelah/page/history/ViewHistoryActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,178:1\n19#2,4:179\n10#2,2:183\n10#2,2:185\n*S KotlinDebug\n*F\n+ 1 ViewHistoryActivity.kt\ncom/novelah/page/history/ViewHistoryActivity\n*L\n145#1:179,4\n53#1:183,2\n57#1:185,2\n*E\n"})
public final class ViewHistoryActivity extends BaseViewModelActivity<ViewHistoryVM, ActivityReadHistoryBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isEditHis;

    @NotNull
    private final List<String> titleList = new ArrayList();

    @NotNull
    private final List<Fragment> fragmentList = new ArrayList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/novelah/page/history/ViewHistoryActivity$Companion;", "", "<init>", "()V", "isEditHis", "", "()Z", "setEditHis", "(Z)V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) ViewHistoryActivity.class));
        }

        public final boolean isEditHis() {
            return ViewHistoryActivity.isEditHis;
        }

        public final void setEditHis(boolean z) {
            ViewHistoryActivity.isEditHis = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(View view) {
        isEditHis = true;
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).I1I(Boolean.valueOf(isEditHis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(View view) {
        isEditHis = false;
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).I1I(Boolean.valueOf(isEditHis));
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_read_history;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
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
    public Class<ViewHistoryVM> getViewModelClass() {
        return ViewHistoryVM.class;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.IS_EDIT_HIS_STATE, Boolean.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.history.ViewHistoryActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (((Boolean) t).booleanValue()) {
                    ViewHistoryActivity.isEditHis = true;
                    ((ActivityReadHistoryBinding) this.this$0.getBinding()).f10411lliiI1.f12642IIiI.setVisibility(8);
                    ((ActivityReadHistoryBinding) this.this$0.getBinding()).f10411lliiI1.f12641I1L11L.setVisibility(0);
                    ((ActivityReadHistoryBinding) this.this$0.getBinding()).f28323LLL.setUserInputEnabled(false);
                    ((ActivityReadHistoryBinding) this.this$0.getBinding()).f10407L11.setVisibility(8);
                    return;
                }
                ViewHistoryActivity.isEditHis = false;
                ((ActivityReadHistoryBinding) this.this$0.getBinding()).f10411lliiI1.f12642IIiI.setVisibility(0);
                ((ActivityReadHistoryBinding) this.this$0.getBinding()).f10411lliiI1.f12641I1L11L.setVisibility(8);
                ((ActivityReadHistoryBinding) this.this$0.getBinding()).f28323LLL.setUserInputEnabled(true);
                if (this.this$0.getFragmentList().size() > 1) {
                    ((ActivityReadHistoryBinding) this.this$0.getBinding()).f10407L11.setVisibility(0);
                } else {
                    ((ActivityReadHistoryBinding) this.this$0.getBinding()).f10407L11.setVisibility(8);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12645LlIl.setImageResource(R$drawable.back);
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12645LlIl.setVisibility(0);
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8813ill.finish();
            }
        });
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12643ILLIi.setText(R$string.key9_fd);
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12642IIiI.setImageResource(R$drawable.icon_edit_follow);
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12642IIiI.setVisibility(0);
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12641I1L11L.setText(getString(2131951815));
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12641I1L11L.setTextColor(ContextCompat.getColor(this, 2131099822));
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12641I1L11L.setVisibility(8);
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12642IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHistoryActivity.initView$lambda$1(view);
            }
        });
        ((ActivityReadHistoryBinding) getBinding()).f10411lliiI1.f12641I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.history.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHistoryActivity.initView$lambda$2(view);
            }
        });
        if (MMKVUtils.INSTANCE.getInt(AppConstant.NOVEL_IS_SHOW, 0) == 1) {
            List<String> list = this.titleList;
            String string = getString(R$string.tab_short);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            list.add(string);
            List<String> list2 = this.titleList;
            String string2 = getString(R$string.books);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            list2.add(string2);
            List<String> list3 = this.titleList;
            String string3 = getString(R$string.author);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            list3.add(string3);
            this.fragmentList.add(new ViewVideoHistoryFragment());
            this.fragmentList.add(new ViewBookHistoryFragment());
            this.fragmentList.add(new ViewAuthorHistoryFragment());
            ((ActivityReadHistoryBinding) getBinding()).f10407L11.setVisibility(0);
        } else {
            List<String> list4 = this.titleList;
            String string4 = getString(R$string.tab_short);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            list4.add(string4);
            this.fragmentList.add(new ViewVideoHistoryFragment());
            ((ActivityReadHistoryBinding) getBinding()).f10407L11.setVisibility(8);
        }
        ((ActivityReadHistoryBinding) getBinding()).f28323LLL.setAdapter(new VP2Adapter(this, this.fragmentList));
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new ViewHistoryActivity$initView$navigatorAdapter$1(this));
        ((ActivityReadHistoryBinding) getBinding()).f10408LlIl.setNavigator(commonNavigator);
        ((ActivityReadHistoryBinding) getBinding()).f28323LLL.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.history.ViewHistoryActivity.initView.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                ((ActivityReadHistoryBinding) ViewHistoryActivity.this.getBinding()).f10408LlIl.IL1Iii(state);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                ((ActivityReadHistoryBinding) ViewHistoryActivity.this.getBinding()).f10408LlIl.ILil(position, positionOffset, positionOffsetPixels);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                ((ActivityReadHistoryBinding) ViewHistoryActivity.this.getBinding()).f10408LlIl.I1I(position);
            }
        });
    }
}
