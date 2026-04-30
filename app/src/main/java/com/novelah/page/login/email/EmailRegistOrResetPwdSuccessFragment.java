package com.novelah.page.login.email;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentEmailRegistOrResetpwdSuccessLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.L11;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/novelah/page/login/email/EmailRegistOrResetPwdSuccessFragment;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "Lcom/novelah/page/login/email/EmailVM;", "Lcom/novelah/storyon/databinding/FragmentEmailRegistOrResetpwdSuccessLayoutBinding;", "<init>", "()V", "type", "", "getType", "()I", "setType", "(I)V", "email", "", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "getLayoutRes", "initView", "", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmailRegistOrResetPwdSuccessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailRegistOrResetPwdSuccessFragment.kt\ncom/novelah/page/login/email/EmailRegistOrResetPwdSuccessFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,79:1\n257#2,2:80\n19#3,4:82\n*S KotlinDebug\n*F\n+ 1 EmailRegistOrResetPwdSuccessFragment.kt\ncom/novelah/page/login/email/EmailRegistOrResetPwdSuccessFragment\n*L\n34#1:80,2\n71#1:82,4\n*E\n"})
public final class EmailRegistOrResetPwdSuccessFragment extends BaseViewModelFragment<EmailVM, FragmentEmailRegistOrResetpwdSuccessLayoutBinding> {

    @Nullable
    private String email = "";
    private int type;

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_email_regist_or_resetpwd_success_layout;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public final int getType() {
        return this.type;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<EmailVM> getViewModelClass() {
        return EmailVM.class;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.login.email.EmailRegistOrResetPwdSuccessFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
    }

    public final void setEmail(@Nullable String str) {
        this.email = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(EmailRegistOrResetPwdSuccessFragment emailRegistOrResetPwdSuccessFragment, View view) {
        FragmentActivity activity = emailRegistOrResetPwdSuccessFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(EmailRegistOrResetPwdSuccessFragment emailRegistOrResetPwdSuccessFragment, View view) {
        FragmentActivity activity;
        if (!AbstractC3169il.I1I(view.getId()) && (activity = emailRegistOrResetPwdSuccessFragment.getActivity()) != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        LinearLayout linearLayout;
        TextView textView5;
        TextView textView6;
        Intent intent;
        Intent intent2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding;
        View view;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding2;
        TextView textView7;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding3;
        ImageView imageView;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding4;
        ImageView imageView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding5;
        ImageView imageView3;
        FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
        if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding != null && (uicompTitleBarWhiteBgBinding5 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding.f11390L11) != null && (imageView3 = uicompTitleBarWhiteBgBinding5.f12645LlIl) != null) {
            imageView3.setImageResource(R$drawable.pssdk_icon_back);
        }
        FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding2 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
        if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding2 != null && (uicompTitleBarWhiteBgBinding4 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding2.f11390L11) != null && (imageView2 = uicompTitleBarWhiteBgBinding4.f12645LlIl) != null) {
            imageView2.setVisibility(0);
        }
        FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding3 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
        if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding3 != null && (uicompTitleBarWhiteBgBinding3 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding3.f11390L11) != null && (imageView = uicompTitleBarWhiteBgBinding3.f12645LlIl) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.email.ll丨L1ii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmailRegistOrResetPwdSuccessFragment.initView$lambda$0(this.f8911ill, view2);
                }
            });
        }
        FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding4 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
        if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding4 != null && (uicompTitleBarWhiteBgBinding2 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding4.f11390L11) != null && (textView7 = uicompTitleBarWhiteBgBinding2.f12643ILLIi) != null) {
            textView7.setTextColor(ContextCompat.getColor(requireContext(), 2131100058));
        }
        FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding5 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
        if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding5 != null && (uicompTitleBarWhiteBgBinding = fragmentEmailRegistOrResetpwdSuccessLayoutBinding5.f11390L11) != null && (view = uicompTitleBarWhiteBgBinding.f12650) != null) {
            view.setVisibility(8);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (intent2 = activity.getIntent()) != null && intent2.hasExtra("email")) {
            this.email = requireActivity().getIntent().getStringExtra("email");
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null && intent.hasExtra("type")) {
            this.type = requireActivity().getIntent().getIntExtra("type", 1);
        }
        String str = this.email;
        if (str == null || str.length() == 0) {
            String str2 = this.email;
            Intrinsics.checkNotNull(str2);
            if (str2.length() > 15) {
                FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding6 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
                if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding6 != null && (textView2 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding6.f11391LlIl) != null) {
                    textView2.setText(L11.IL1Iii(this.email, 4, 10));
                }
            } else {
                FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding7 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
                if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding7 != null && (textView = fragmentEmailRegistOrResetpwdSuccessLayoutBinding7.f11391LlIl) != null) {
                    textView.setText(this.email);
                }
            }
        }
        if (this.type == MainConstant.INSTANCE.getEMAIL_BY_REGIST()) {
            FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding8 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
            if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding8 != null && (textView6 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding8.f11389IIiI) != null) {
                textView6.setText(R$string.regist_success);
            }
            FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding9 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
            if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding9 != null && (textView5 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding9.f11394lliiI1) != null) {
                textView5.setText(R$string.mailbo_successfully_registered);
            }
        } else {
            FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding10 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
            if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding10 != null && (textView4 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding10.f11389IIiI) != null) {
                textView4.setText(R$string.reset_successfully);
            }
            FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding11 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
            if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding11 != null && (textView3 = fragmentEmailRegistOrResetpwdSuccessLayoutBinding11.f11394lliiI1) != null) {
                textView3.setText(R$string.mailbo_successfully_reset);
            }
        }
        FragmentEmailRegistOrResetpwdSuccessLayoutBinding fragmentEmailRegistOrResetpwdSuccessLayoutBinding12 = (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) getBinding();
        if (fragmentEmailRegistOrResetpwdSuccessLayoutBinding12 != null && (linearLayout = fragmentEmailRegistOrResetpwdSuccessLayoutBinding12.f11393ill) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.email.lI丨lii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmailRegistOrResetPwdSuccessFragment.initView$lambda$1(this.f8910ill, view2);
                }
            });
        }
    }
}
