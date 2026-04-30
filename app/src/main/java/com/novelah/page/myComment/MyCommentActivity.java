package com.novelah.page.myComment;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseViewModelActivity;
import com.novelah.adapter.VP2Adapter;
import com.novelah.page.myComment.fragment.book.MyBookCommentFragment;
import com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentFragment;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityCommentBinding;
import com.safedk.android.utils.Logger;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¨\u0006\u000f"}, d2 = {"Lcom/novelah/page/myComment/MyCommentActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/myComment/MyCommentVM;", "Lcom/novelah/storyon/databinding/ActivityCommentBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "initData", "observe", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyCommentActivity extends BaseViewModelActivity<MyCommentVM, ActivityCommentBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/myComment/MyCommentActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) MyCommentActivity.class));
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_comment;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<MyCommentVM> getViewModelClass() {
        return MyCommentVM.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityCommentBinding) getBinding()).f10224lliiI1.f12645LlIl.setImageResource(R$drawable.back);
        ((ActivityCommentBinding) getBinding()).f10224lliiI1.f12645LlIl.setVisibility(0);
        ((ActivityCommentBinding) getBinding()).f10224lliiI1.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9009ill.finish();
            }
        });
        ((ActivityCommentBinding) getBinding()).f10224lliiI1.f12643ILLIi.setText(R$string.my_comments);
        List listMutableListOf = CollectionsKt.mutableListOf(getString(R$string.books), getString(R$string.paragraph));
        List listMutableListOf2 = CollectionsKt.mutableListOf(new MyBookCommentFragment(), new MyParagraphCommentFragment());
        ((ActivityCommentBinding) getBinding()).f28260LLL.setAdapter(new VP2Adapter(this, (List<? extends Fragment>) listMutableListOf2));
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new MyCommentActivity$initView$navigatorAdapter$1(listMutableListOf2, listMutableListOf, this));
        ((ActivityCommentBinding) getBinding()).f10221LlIl.setNavigator(commonNavigator);
        ((ActivityCommentBinding) getBinding()).f28260LLL.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.myComment.MyCommentActivity.initView.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                ((ActivityCommentBinding) MyCommentActivity.this.getBinding()).f10221LlIl.IL1Iii(state);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                ((ActivityCommentBinding) MyCommentActivity.this.getBinding()).f10221LlIl.ILil(position, positionOffset, positionOffsetPixels);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                ((ActivityCommentBinding) MyCommentActivity.this.getBinding()).f10221LlIl.I1I(position);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        getMViewModel();
    }
}
