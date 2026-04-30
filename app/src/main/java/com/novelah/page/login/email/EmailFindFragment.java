package com.novelah.page.login.email;

import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseViewModelFragment;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.page.common.HomeMoreActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentEmailFindLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\tH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¨\u0006\u000e"}, d2 = {"Lcom/novelah/page/login/email/EmailFindFragment;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "Lcom/novelah/page/login/email/EmailVM;", "Lcom/novelah/storyon/databinding/FragmentEmailFindLayoutBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmailFindFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailFindFragment.kt\ncom/novelah/page/login/email/EmailFindFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,104:1\n257#2,2:105\n19#3,4:107\n*S KotlinDebug\n*F\n+ 1 EmailFindFragment.kt\ncom/novelah/page/login/email/EmailFindFragment\n*L\n35#1:105,2\n96#1:107,4\n*E\n"})
public final class EmailFindFragment extends BaseViewModelFragment<EmailVM, FragmentEmailFindLayoutBinding> {
    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_email_find_layout;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$5$lambda$3(EmailFindFragment emailFindFragment, BaseResponse baseResponse) {
        EditText editText;
        if (baseResponse != null && baseResponse.getCode() == 1000) {
            HomeMoreActivity.Companion companion = HomeMoreActivity.INSTANCE;
            FragmentActivity activity = emailFindFragment.getActivity();
            String name = EmailResetPasswordFragment.class.getName();
            FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding = (FragmentEmailFindLayoutBinding) emailFindFragment.getBinding();
            safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(emailFindFragment, companion.getIntentByEmail(activity, name, String.valueOf((fragmentEmailFindLayoutBinding == null || (editText = fragmentEmailFindLayoutBinding.f11357ill) == null) ? null : editText.getText())));
            FragmentActivity activity2 = emailFindFragment.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<EmailVM> getViewModelClass() {
        return EmailVM.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentEmailFindLayoutBinding access$getBinding(EmailFindFragment emailFindFragment) {
        return (FragmentEmailFindLayoutBinding) emailFindFragment.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(EmailFindFragment emailFindFragment, View view) {
        FragmentActivity activity = emailFindFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$1(EmailFindFragment emailFindFragment, View view) {
        Editable text;
        EditText editText;
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding = (FragmentEmailFindLayoutBinding) emailFindFragment.getBinding();
        if (fragmentEmailFindLayoutBinding != null && (editText = fragmentEmailFindLayoutBinding.f11357ill) != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        if (!StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "@", false, 2, (Object) null)) {
            ILLIi.I1I(emailFindFragment.getActivity(), emailFindFragment.getString(R$string.enter_email));
        } else if (!com.example.mvvm.utils.ILL.IL1Iii(emailFindFragment.getActivity())) {
            ILLIi.ILil(emailFindFragment.getActivity(), R$string.net_no_networks_found);
        } else {
            emailFindFragment.showLoading();
            emailFindFragment.getMViewModel().checkIsEmailRegister(strValueOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$5$lambda$4(EmailFindFragment emailFindFragment, Boolean bool) {
        if (!bool.booleanValue()) {
            emailFindFragment.dismissLoading();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        LinearLayout linearLayout;
        EditText editText;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding;
        View view;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding2;
        TextView textView;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding3;
        TextView textView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding4;
        ImageView imageView;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding5;
        ImageView imageView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding6;
        ImageView imageView3;
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding != null && (uicompTitleBarWhiteBgBinding6 = fragmentEmailFindLayoutBinding.f11356LlIl) != null && (imageView3 = uicompTitleBarWhiteBgBinding6.f12645LlIl) != null) {
            imageView3.setImageResource(R$drawable.pssdk_icon_back);
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding2 = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding2 != null && (uicompTitleBarWhiteBgBinding5 = fragmentEmailFindLayoutBinding2.f11356LlIl) != null && (imageView2 = uicompTitleBarWhiteBgBinding5.f12645LlIl) != null) {
            imageView2.setVisibility(0);
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding3 = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding3 != null && (uicompTitleBarWhiteBgBinding4 = fragmentEmailFindLayoutBinding3.f11356LlIl) != null && (imageView = uicompTitleBarWhiteBgBinding4.f12645LlIl) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.email.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmailFindFragment.initView$lambda$0(this.f8896ill, view2);
                }
            });
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding4 = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding4 != null && (uicompTitleBarWhiteBgBinding3 = fragmentEmailFindLayoutBinding4.f11356LlIl) != null && (textView2 = uicompTitleBarWhiteBgBinding3.f12643ILLIi) != null) {
            textView2.setText(R$string.reset_password);
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding5 = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding5 != null && (uicompTitleBarWhiteBgBinding2 = fragmentEmailFindLayoutBinding5.f11356LlIl) != null && (textView = uicompTitleBarWhiteBgBinding2.f12643ILLIi) != null) {
            textView.setTextColor(ContextCompat.getColor(requireContext(), 2131100058));
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding6 = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding6 != null && (uicompTitleBarWhiteBgBinding = fragmentEmailFindLayoutBinding6.f11356LlIl) != null && (view = uicompTitleBarWhiteBgBinding.f12650) != null) {
            view.setVisibility(8);
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding7 = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding7 != null && (editText = fragmentEmailFindLayoutBinding7.f11357ill) != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailFindFragment.initView.2
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    TextView textView3;
                    LinearLayout linearLayout2;
                    TextView textView4;
                    LinearLayout linearLayout3;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() > 0) {
                        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBindingAccess$getBinding = EmailFindFragment.access$getBinding(EmailFindFragment.this);
                        if (fragmentEmailFindLayoutBindingAccess$getBinding != null && (linearLayout3 = fragmentEmailFindLayoutBindingAccess$getBinding.f11359) != null) {
                            linearLayout3.setBackgroundResource(R$drawable.shape_green_login);
                        }
                        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBindingAccess$getBinding2 = EmailFindFragment.access$getBinding(EmailFindFragment.this);
                        if (fragmentEmailFindLayoutBindingAccess$getBinding2 == null || (textView4 = fragmentEmailFindLayoutBindingAccess$getBinding2.f11354IIiI) == null) {
                            return;
                        }
                        textView4.setTextColor(ContextCompat.getColor(EmailFindFragment.this.requireContext(), 2131100058));
                        return;
                    }
                    FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBindingAccess$getBinding3 = EmailFindFragment.access$getBinding(EmailFindFragment.this);
                    if (fragmentEmailFindLayoutBindingAccess$getBinding3 != null && (linearLayout2 = fragmentEmailFindLayoutBindingAccess$getBinding3.f11359) != null) {
                        linearLayout2.setBackgroundResource(R$drawable.shape_green_login_no);
                    }
                    FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBindingAccess$getBinding4 = EmailFindFragment.access$getBinding(EmailFindFragment.this);
                    if (fragmentEmailFindLayoutBindingAccess$getBinding4 == null || (textView3 = fragmentEmailFindLayoutBindingAccess$getBinding4.f11354IIiI) == null) {
                        return;
                    }
                    textView3.setTextColor(ContextCompat.getColor(EmailFindFragment.this.requireContext(), R$color.color_a1a1a1));
                }
            });
        }
        FragmentEmailFindLayoutBinding fragmentEmailFindLayoutBinding8 = (FragmentEmailFindLayoutBinding) getBinding();
        if (fragmentEmailFindLayoutBinding8 != null && (linearLayout = fragmentEmailFindLayoutBinding8.f11359) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.email.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmailFindFragment.initView$lambda$1(this.f8898ill, view2);
                }
            });
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        EmailVM mViewModel = getMViewModel();
        mViewModel.getCodeResp().observe(getViewLifecycleOwner(), new EmailFindFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailFindFragment.observe$lambda$5$lambda$3(this.f8895ill, (BaseResponse) obj);
            }
        }));
        mViewModel.getLoadStatusLiveData().observe(getViewLifecycleOwner(), new EmailFindFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailFindFragment.observe$lambda$5$lambda$4(this.f8900ill, (Boolean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.login.email.EmailFindFragment$observe$$inlined$observe$1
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
}
