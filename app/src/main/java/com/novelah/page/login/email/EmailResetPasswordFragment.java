package com.novelah.page.login.email;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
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
import androidx.webkit.ProxyConfig;
import com.example.mvvm.base.BaseViewModelFragment;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.page.common.HomeMoreActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentEmailResetPasswordLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgBinding;
import com.novelah.util.AbstractC3168lIII;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.llI;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u001fH\u0014J\b\u0010!\u001a\u00020\u001fH\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0014J\u0012\u0010$\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010'\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010(\u001a\u00020\u001fH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/novelah/page/login/email/EmailResetPasswordFragment;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "Lcom/novelah/page/login/email/EmailVM;", "Lcom/novelah/storyon/databinding/FragmentEmailResetPasswordLayoutBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "email", "", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "isShowPassword", "", "()Z", "setShowPassword", "(Z)V", "isShowPasswordAgain", "setShowPasswordAgain", "isDownTime", "setDownTime", "countDown", "Landroid/os/CountDownTimer;", "getCountDown", "()Landroid/os/CountDownTimer;", "setCountDown", "(Landroid/os/CountDownTimer;)V", "getLayoutRes", "", "initView", "", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "onClick", "v", "Landroid/view/View;", "dealEmail", "onDestroy", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmailResetPasswordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailResetPasswordFragment.kt\ncom/novelah/page/login/email/EmailResetPasswordFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,320:1\n257#2,2:321\n19#3,4:323\n37#4:327\n36#4,3:328\n*S KotlinDebug\n*F\n+ 1 EmailResetPasswordFragment.kt\ncom/novelah/page/login/email/EmailResetPasswordFragment\n*L\n48#1:321,2\n198#1:323,4\n300#1:327\n300#1:328,3\n*E\n"})
public final class EmailResetPasswordFragment extends BaseViewModelFragment<EmailVM, FragmentEmailResetPasswordLayoutBinding> implements View.OnClickListener {

    @Nullable
    private CountDownTimer countDown;

    @Nullable
    private String email = "";
    private boolean isDownTime;
    private boolean isShowPassword;
    private boolean isShowPasswordAgain;

    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_email_reset_password_layout;
    }

    private final String dealEmail(String email) {
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) email, new String[]{"@"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length != 2 || strArr[0].length() <= 3) {
            return email;
        }
        String str = strArr[0];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String strSubstring = str.substring(0, 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = strArr[0];
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        String strSubstring2 = str2.substring(3);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        int length = strSubstring2.length();
        for (int i = 0; i < length; i++) {
            stringBuffer.append(ProxyConfig.MATCH_ALL_SCHEMES);
        }
        return strSubstring + ((Object) stringBuffer) + "@" + strArr[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$8$lambda$4(EmailResetPasswordFragment emailResetPasswordFragment, BaseResponse baseResponse) {
        CountDownTimer countDownTimer;
        if (baseResponse != null && baseResponse.getCode() == 1000 && (countDownTimer = emailResetPasswordFragment.countDown) != null) {
            countDownTimer.cancel();
            countDownTimer.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$8$lambda$6(EmailResetPasswordFragment emailResetPasswordFragment, BaseResponse baseResponse) {
        if (baseResponse != null && baseResponse.getCode() == 1000) {
            safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(emailResetPasswordFragment, HomeMoreActivity.INSTANCE.getIntent(emailResetPasswordFragment.getActivity(), EmailRegistOrResetPwdSuccessFragment.class.getName(), emailResetPasswordFragment.email, MainConstant.INSTANCE.getEMAIL_BY_RESET_PASSWORD()));
            FragmentActivity activity = emailResetPasswordFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final CountDownTimer getCountDown() {
        return this.countDown;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<EmailVM> getViewModelClass() {
        return EmailVM.class;
    }

    /* JADX INFO: renamed from: isDownTime, reason: from getter */
    public final boolean getIsDownTime() {
        return this.isDownTime;
    }

    /* JADX INFO: renamed from: isShowPassword, reason: from getter */
    public final boolean getIsShowPassword() {
        return this.isShowPassword;
    }

    /* JADX INFO: renamed from: isShowPasswordAgain, reason: from getter */
    public final boolean getIsShowPasswordAgain() {
        return this.isShowPasswordAgain;
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        CountDownTimer countDownTimer = this.countDown;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.onDestroy();
    }

    public final void setCountDown(@Nullable CountDownTimer countDownTimer) {
        this.countDown = countDownTimer;
    }

    public final void setDownTime(boolean z) {
        this.isDownTime = z;
    }

    public final void setEmail(@Nullable String str) {
        this.email = str;
    }

    public final void setShowPassword(boolean z) {
        this.isShowPassword = z;
    }

    public final void setShowPasswordAgain(boolean z) {
        this.isShowPasswordAgain = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentEmailResetPasswordLayoutBinding access$getBinding(EmailResetPasswordFragment emailResetPasswordFragment) {
        return (FragmentEmailResetPasswordLayoutBinding) emailResetPasswordFragment.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(EmailResetPasswordFragment emailResetPasswordFragment, View view) {
        FragmentActivity activity = emailResetPasswordFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$8$lambda$7(EmailResetPasswordFragment emailResetPasswordFragment, Boolean bool) {
        if (!bool.booleanValue()) {
            emailResetPasswordFragment.dismissLoading();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        EditText editText;
        EditText editText2;
        TextView textView;
        TextView textView2;
        ImageView imageView;
        ImageView imageView2;
        LinearLayout linearLayout;
        EditText editText3;
        EditText editText4;
        EditText editText5;
        EditText editText6;
        EditText editText7;
        Intent intent;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding;
        View view;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding2;
        TextView textView3;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding3;
        TextView textView4;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding4;
        ImageView imageView3;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding5;
        ImageView imageView4;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding6;
        ImageView imageView5;
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding != null && (uicompTitleBarWhiteBgBinding6 = fragmentEmailResetPasswordLayoutBinding.f11405iI1iI) != null && (imageView5 = uicompTitleBarWhiteBgBinding6.f12645LlIl) != null) {
            imageView5.setImageResource(R$drawable.pssdk_icon_back);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding2 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding2 != null && (uicompTitleBarWhiteBgBinding5 = fragmentEmailResetPasswordLayoutBinding2.f11405iI1iI) != null && (imageView4 = uicompTitleBarWhiteBgBinding5.f12645LlIl) != null) {
            imageView4.setVisibility(0);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding3 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding3 != null && (uicompTitleBarWhiteBgBinding4 = fragmentEmailResetPasswordLayoutBinding3.f11405iI1iI) != null && (imageView3 = uicompTitleBarWhiteBgBinding4.f12645LlIl) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.email.丨lL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmailResetPasswordFragment.initView$lambda$0(this.f8914ill, view2);
                }
            });
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding4 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding4 != null && (uicompTitleBarWhiteBgBinding3 = fragmentEmailResetPasswordLayoutBinding4.f11405iI1iI) != null && (textView4 = uicompTitleBarWhiteBgBinding3.f12643ILLIi) != null) {
            textView4.setText(R$string.reset_password);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding5 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding5 != null && (uicompTitleBarWhiteBgBinding2 = fragmentEmailResetPasswordLayoutBinding5.f11405iI1iI) != null && (textView3 = uicompTitleBarWhiteBgBinding2.f12643ILLIi) != null) {
            textView3.setTextColor(ContextCompat.getColor(requireContext(), 2131100058));
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding6 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding6 != null && (uicompTitleBarWhiteBgBinding = fragmentEmailResetPasswordLayoutBinding6.f11405iI1iI) != null && (view = uicompTitleBarWhiteBgBinding.f12650) != null) {
            view.setVisibility(8);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.hasExtra("email")) {
            this.email = requireActivity().getIntent().getStringExtra("email");
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding7 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding7 != null && (editText7 = fragmentEmailResetPasswordLayoutBinding7.f11410) != null) {
            editText7.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding8 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding8 != null && (editText6 = fragmentEmailResetPasswordLayoutBinding8.f11402L11) != null) {
            editText6.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding9 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding9 != null && (editText5 = fragmentEmailResetPasswordLayoutBinding9.f11407ill) != null) {
            editText5.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailResetPasswordFragment.initView.2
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
                    TextView textView5;
                    LinearLayout linearLayout2;
                    TextView textView6;
                    LinearLayout linearLayout3;
                    TextView textView7;
                    LinearLayout linearLayout4;
                    EditText editText8;
                    EditText editText9;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() <= 0) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding != null && (linearLayout2 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding.f11408lliiI1) != null) {
                            linearLayout2.setBackgroundResource(R$drawable.shape_green_login_no);
                        }
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 == null || (textView5 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding2.f28527iIilII1) == null) {
                            return;
                        }
                        textView5.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), R$color.color_a1a1a1));
                        return;
                    }
                    String email = EmailResetPasswordFragment.this.getEmail();
                    Intrinsics.checkNotNull(email);
                    if (email.length() > 0) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding3 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        Editable text = null;
                        if (String.valueOf((fragmentEmailResetPasswordLayoutBindingAccess$getBinding3 == null || (editText9 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding3.f11402L11) == null) ? null : editText9.getText()).length() > 0) {
                            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding4 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                            if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding4 != null && (editText8 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding4.f11410) != null) {
                                text = editText8.getText();
                            }
                            if (String.valueOf(text).length() > 0) {
                                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding5 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding5 != null && (linearLayout4 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding5.f11408lliiI1) != null) {
                                    linearLayout4.setBackgroundResource(R$drawable.shape_green_login);
                                }
                                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding6 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding6 == null || (textView7 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding6.f28527iIilII1) == null) {
                                    return;
                                }
                                textView7.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), 2131100058));
                                return;
                            }
                        }
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding7 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                    if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding7 != null && (linearLayout3 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding7.f11408lliiI1) != null) {
                        linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding8 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                    if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding8 == null || (textView6 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding8.f28527iIilII1) == null) {
                        return;
                    }
                    textView6.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), R$color.color_a1a1a1));
                }
            });
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding10 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding10 != null && (editText4 = fragmentEmailResetPasswordLayoutBinding10.f11410) != null) {
            editText4.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailResetPasswordFragment.initView.3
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
                    TextView textView5;
                    LinearLayout linearLayout2;
                    TextView textView6;
                    LinearLayout linearLayout3;
                    TextView textView7;
                    LinearLayout linearLayout4;
                    EditText editText8;
                    EditText editText9;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() <= 0) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding != null && (linearLayout2 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding.f11408lliiI1) != null) {
                            linearLayout2.setBackgroundResource(R$drawable.shape_green_login_no);
                        }
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 == null || (textView5 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding2.f28527iIilII1) == null) {
                            return;
                        }
                        textView5.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), R$color.color_a1a1a1));
                        return;
                    }
                    String email = EmailResetPasswordFragment.this.getEmail();
                    Intrinsics.checkNotNull(email);
                    if (email.length() > 0) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding3 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        Editable text = null;
                        if (String.valueOf((fragmentEmailResetPasswordLayoutBindingAccess$getBinding3 == null || (editText9 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding3.f11407ill) == null) ? null : editText9.getText()).length() > 0) {
                            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding4 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                            if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding4 != null && (editText8 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding4.f11402L11) != null) {
                                text = editText8.getText();
                            }
                            if (String.valueOf(text).length() > 0) {
                                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding5 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding5 != null && (linearLayout4 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding5.f11408lliiI1) != null) {
                                    linearLayout4.setBackgroundResource(R$drawable.shape_green_login);
                                }
                                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding6 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding6 == null || (textView7 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding6.f28527iIilII1) == null) {
                                    return;
                                }
                                textView7.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), 2131100058));
                                return;
                            }
                        }
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding7 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                    if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding7 != null && (linearLayout3 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding7.f11408lliiI1) != null) {
                        linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding8 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                    if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding8 == null || (textView6 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding8.f28527iIilII1) == null) {
                        return;
                    }
                    textView6.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), R$color.color_a1a1a1));
                }
            });
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding11 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding11 != null && (editText3 = fragmentEmailResetPasswordLayoutBinding11.f11402L11) != null) {
            editText3.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailResetPasswordFragment.initView.4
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
                    TextView textView5;
                    LinearLayout linearLayout2;
                    TextView textView6;
                    LinearLayout linearLayout3;
                    TextView textView7;
                    LinearLayout linearLayout4;
                    EditText editText8;
                    EditText editText9;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() <= 0) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding != null && (linearLayout2 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding.f11408lliiI1) != null) {
                            linearLayout2.setBackgroundResource(R$drawable.shape_green_login_no);
                        }
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 == null || (textView5 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding2.f28527iIilII1) == null) {
                            return;
                        }
                        textView5.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), R$color.color_a1a1a1));
                        return;
                    }
                    String email = EmailResetPasswordFragment.this.getEmail();
                    Intrinsics.checkNotNull(email);
                    if (email.length() > 0) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding3 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                        Editable text = null;
                        if (String.valueOf((fragmentEmailResetPasswordLayoutBindingAccess$getBinding3 == null || (editText9 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding3.f11407ill) == null) ? null : editText9.getText()).length() > 0) {
                            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding4 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                            if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding4 != null && (editText8 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding4.f11410) != null) {
                                text = editText8.getText();
                            }
                            if (String.valueOf(text).length() > 0) {
                                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding5 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding5 != null && (linearLayout4 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding5.f11408lliiI1) != null) {
                                    linearLayout4.setBackgroundResource(R$drawable.shape_green_login);
                                }
                                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding6 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding6 == null || (textView7 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding6.f28527iIilII1) == null) {
                                    return;
                                }
                                textView7.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), 2131100058));
                                return;
                            }
                        }
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding7 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                    if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding7 != null && (linearLayout3 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding7.f11408lliiI1) != null) {
                        linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding8 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                    if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding8 == null || (textView6 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding8.f28527iIilII1) == null) {
                        return;
                    }
                    textView6.setTextColor(ContextCompat.getColor(EmailResetPasswordFragment.this.requireContext(), R$color.color_a1a1a1));
                }
            });
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding12 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding12 != null && (linearLayout = fragmentEmailResetPasswordLayoutBinding12.f11408lliiI1) != null) {
            linearLayout.setOnClickListener(this);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding13 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding13 != null && (imageView2 = fragmentEmailResetPasswordLayoutBinding13.f11404LlIl) != null) {
            imageView2.setOnClickListener(this);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding14 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding14 != null && (imageView = fragmentEmailResetPasswordLayoutBinding14.f11400IIiI) != null) {
            imageView.setOnClickListener(this);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding15 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding15 != null && (textView2 = fragmentEmailResetPasswordLayoutBinding15.f28526i1) != null) {
            textView2.setOnClickListener(this);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding16 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding16 != null && (textView = fragmentEmailResetPasswordLayoutBinding16.f11399I1L11L) != null) {
            String str = this.email;
            Intrinsics.checkNotNull(str);
            textView.setText(dealEmail(str));
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding17 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding17 != null && (editText2 = fragmentEmailResetPasswordLayoutBinding17.f11410) != null) {
            editText2.setTypeface(Typeface.DEFAULT);
        }
        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding18 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
        if (fragmentEmailResetPasswordLayoutBinding18 != null && (editText = fragmentEmailResetPasswordLayoutBinding18.f11402L11) != null) {
            editText.setTypeface(Typeface.DEFAULT);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        AbstractC3168lIII.m8545iILLL1();
        CountDownTimer countDownTimer = new CountDownTimer() { // from class: com.novelah.page.login.email.EmailResetPasswordFragment.lazyInitData.1
            {
                super(60000L, 300L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                TextView textView;
                EmailResetPasswordFragment emailResetPasswordFragment;
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding;
                TextView textView2;
                EmailResetPasswordFragment.this.setDownTime(false);
                if (EmailResetPasswordFragment.this.getActivity() != null && (fragmentEmailResetPasswordLayoutBindingAccess$getBinding = EmailResetPasswordFragment.access$getBinding((emailResetPasswordFragment = EmailResetPasswordFragment.this))) != null && (textView2 = fragmentEmailResetPasswordLayoutBindingAccess$getBinding.f28526i1) != null) {
                    FragmentActivity activity = emailResetPasswordFragment.getActivity();
                    Intrinsics.checkNotNull(activity);
                    textView2.setTextColor(ContextCompat.getColor(activity, 2131099873));
                }
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding2 == null || (textView = fragmentEmailResetPasswordLayoutBindingAccess$getBinding2.f28526i1) == null) {
                    return;
                }
                textView.setText(R$string.get_verification_code);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                TextView textView;
                EmailResetPasswordFragment.this.setDownTime(true);
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBindingAccess$getBinding = EmailResetPasswordFragment.access$getBinding(EmailResetPasswordFragment.this);
                if (fragmentEmailResetPasswordLayoutBindingAccess$getBinding == null || (textView = fragmentEmailResetPasswordLayoutBindingAccess$getBinding.f28526i1) == null) {
                    return;
                }
                EmailResetPasswordFragment emailResetPasswordFragment = EmailResetPasswordFragment.this;
                StringBuilder sb = new StringBuilder();
                sb.append(millisUntilFinished / ((long) 1000));
                textView.setText(emailResetPasswordFragment.getString(R$string.resend_email, sb.toString()));
            }
        };
        this.countDown = countDownTimer;
        countDownTimer.cancel();
        countDownTimer.start();
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        EmailVM mViewModel = getMViewModel();
        mViewModel.getCodeResp().observe(getViewLifecycleOwner(), new EmailResetPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.iIi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailResetPasswordFragment.observe$lambda$8$lambda$4(this.f8906ill, (BaseResponse) obj);
            }
        }));
        mViewModel.getEmailResetPasswordResp().observe(getViewLifecycleOwner(), new EmailResetPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.iIlLiL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailResetPasswordFragment.observe$lambda$8$lambda$6(this.f8907ill, (BaseResponse) obj);
            }
        }));
        mViewModel.getLoadStatusLiveData().observe(getViewLifecycleOwner(), new EmailResetPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.I11li1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailResetPasswordFragment.observe$lambda$8$lambda$7(this.f8894ill, (Boolean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.login.email.EmailResetPasswordFragment$observe$$inlined$observe$1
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        TextView textView;
        String str;
        ImageView imageView;
        EditText editText;
        EditText editText2;
        EditText editText3;
        ImageView imageView2;
        EditText editText4;
        EditText editText5;
        EditText editText6;
        ImageView imageView3;
        ImageView imageView4;
        EditText editText7;
        EditText editText8;
        EditText editText9;
        ImageView imageView5;
        EditText editText10;
        EditText editText11;
        EditText editText12;
        ImageView imageView6;
        LinearLayout linearLayout;
        Editable text;
        Editable text2;
        Editable text3;
        EditText editText13;
        EditText editText14;
        EditText editText15;
        Intrinsics.checkNotNull(v);
        if (!AbstractC3169il.I1I(v.getId())) {
            int id = v.getId();
            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding = (FragmentEmailResetPasswordLayoutBinding) getBinding();
            Editable text4 = null;
            if (fragmentEmailResetPasswordLayoutBinding != null && (linearLayout = fragmentEmailResetPasswordLayoutBinding.f11408lliiI1) != null && id == linearLayout.getId()) {
                String str2 = this.email;
                if (str2 != null && str2.length() != 0) {
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding2 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding2 != null && (editText15 = fragmentEmailResetPasswordLayoutBinding2.f11407ill) != null) {
                        text = editText15.getText();
                    } else {
                        text = null;
                    }
                    String strValueOf = String.valueOf(text);
                    if (!TextUtils.isEmpty(strValueOf)) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding3 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                        if (fragmentEmailResetPasswordLayoutBinding3 != null && (editText14 = fragmentEmailResetPasswordLayoutBinding3.f11410) != null) {
                            text2 = editText14.getText();
                        } else {
                            text2 = null;
                        }
                        String strValueOf2 = String.valueOf(text2);
                        if (!TextUtils.isEmpty(strValueOf2)) {
                            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding4 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                            if (fragmentEmailResetPasswordLayoutBinding4 != null && (editText13 = fragmentEmailResetPasswordLayoutBinding4.f11402L11) != null) {
                                text3 = editText13.getText();
                            } else {
                                text3 = null;
                            }
                            String strValueOf3 = String.valueOf(text3);
                            if (strValueOf3.length() == 0) {
                                return;
                            }
                            if (!Intrinsics.areEqual(strValueOf2, strValueOf3)) {
                                ILLIi.ILil(getActivity(), R$string.twice_entered);
                                return;
                            }
                            if (!llI.IL1Iii(strValueOf2)) {
                                ILLIi.I1I(getActivity(), getString(R$string.input_number));
                                return;
                            }
                            String str3 = this.email;
                            Intrinsics.checkNotNull(str3);
                            if (!StringsKt.contains$default((CharSequence) str3, (CharSequence) "@", false, 2, (Object) null)) {
                                ILLIi.I1I(getActivity(), getString(R$string.enter_email));
                                return;
                            }
                            if (!com.example.mvvm.utils.ILL.IL1Iii(getActivity())) {
                                ILLIi.ILil(getActivity(), R$string.net_no_networks_found);
                                return;
                            }
                            showLoading();
                            EmailVM mViewModel = getMViewModel();
                            String str4 = this.email;
                            Intrinsics.checkNotNull(str4);
                            mViewModel.emailResetPassword(str4, strValueOf, strValueOf2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding5 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
            if (fragmentEmailResetPasswordLayoutBinding5 != null && (imageView4 = fragmentEmailResetPasswordLayoutBinding5.f11404LlIl) != null && id == imageView4.getId()) {
                if (this.isShowPassword) {
                    this.isShowPassword = false;
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding6 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding6 != null && (imageView6 = fragmentEmailResetPasswordLayoutBinding6.f11404LlIl) != null) {
                        imageView6.setImageResource(R$drawable.icon_encryption);
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding7 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding7 != null && (editText12 = fragmentEmailResetPasswordLayoutBinding7.f11410) != null) {
                        editText12.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding8 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding8 != null && (editText10 = fragmentEmailResetPasswordLayoutBinding8.f11410) != null) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding9 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                        if (fragmentEmailResetPasswordLayoutBinding9 != null && (editText11 = fragmentEmailResetPasswordLayoutBinding9.f11410) != null) {
                            text4 = editText11.getText();
                        }
                        editText10.setSelection(String.valueOf(text4).length());
                        return;
                    }
                    return;
                }
                this.isShowPassword = true;
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding10 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                if (fragmentEmailResetPasswordLayoutBinding10 != null && (imageView5 = fragmentEmailResetPasswordLayoutBinding10.f11404LlIl) != null) {
                    imageView5.setImageResource(R$drawable.icon_show_password);
                }
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding11 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                if (fragmentEmailResetPasswordLayoutBinding11 != null && (editText9 = fragmentEmailResetPasswordLayoutBinding11.f11410) != null) {
                    editText9.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding12 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                if (fragmentEmailResetPasswordLayoutBinding12 != null && (editText7 = fragmentEmailResetPasswordLayoutBinding12.f11410) != null) {
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding13 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding13 != null && (editText8 = fragmentEmailResetPasswordLayoutBinding13.f11410) != null) {
                        text4 = editText8.getText();
                    }
                    editText7.setSelection(String.valueOf(text4).length());
                    return;
                }
                return;
            }
            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding14 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
            if (fragmentEmailResetPasswordLayoutBinding14 != null && (imageView = fragmentEmailResetPasswordLayoutBinding14.f11400IIiI) != null && id == imageView.getId()) {
                if (this.isShowPasswordAgain) {
                    this.isShowPasswordAgain = false;
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding15 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding15 != null && (imageView3 = fragmentEmailResetPasswordLayoutBinding15.f11400IIiI) != null) {
                        imageView3.setImageResource(R$drawable.icon_encryption);
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding16 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding16 != null && (editText6 = fragmentEmailResetPasswordLayoutBinding16.f11402L11) != null) {
                        editText6.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding17 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding17 != null && (editText4 = fragmentEmailResetPasswordLayoutBinding17.f11402L11) != null) {
                        FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding18 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                        if (fragmentEmailResetPasswordLayoutBinding18 != null && (editText5 = fragmentEmailResetPasswordLayoutBinding18.f11402L11) != null) {
                            text4 = editText5.getText();
                        }
                        editText4.setSelection(String.valueOf(text4).length());
                        return;
                    }
                    return;
                }
                this.isShowPasswordAgain = true;
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding19 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                if (fragmentEmailResetPasswordLayoutBinding19 != null && (imageView2 = fragmentEmailResetPasswordLayoutBinding19.f11400IIiI) != null) {
                    imageView2.setImageResource(R$drawable.icon_show_password);
                }
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding20 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                if (fragmentEmailResetPasswordLayoutBinding20 != null && (editText3 = fragmentEmailResetPasswordLayoutBinding20.f11402L11) != null) {
                    editText3.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding21 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                if (fragmentEmailResetPasswordLayoutBinding21 != null && (editText = fragmentEmailResetPasswordLayoutBinding21.f11402L11) != null) {
                    FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding22 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
                    if (fragmentEmailResetPasswordLayoutBinding22 != null && (editText2 = fragmentEmailResetPasswordLayoutBinding22.f11402L11) != null) {
                        text4 = editText2.getText();
                    }
                    editText.setSelection(String.valueOf(text4).length());
                    return;
                }
                return;
            }
            FragmentEmailResetPasswordLayoutBinding fragmentEmailResetPasswordLayoutBinding23 = (FragmentEmailResetPasswordLayoutBinding) getBinding();
            if (fragmentEmailResetPasswordLayoutBinding23 != null && (textView = fragmentEmailResetPasswordLayoutBinding23.f28526i1) != null && id == textView.getId() && !this.isDownTime && (str = this.email) != null && str.length() != 0) {
                String str5 = this.email;
                Intrinsics.checkNotNull(str5);
                if (!StringsKt.contains$default((CharSequence) str5, (CharSequence) "@", false, 2, (Object) null)) {
                    ILLIi.I1I(getActivity(), getString(R$string.enter_email));
                    return;
                }
                if (!com.example.mvvm.utils.ILL.IL1Iii(getActivity())) {
                    ILLIi.ILil(getActivity(), R$string.net_no_networks_found);
                    return;
                }
                showLoading();
                EmailVM mViewModel2 = getMViewModel();
                String str6 = this.email;
                Intrinsics.checkNotNull(str6);
                mViewModel2.sendVcodeByFind(str6);
            }
        }
    }
}
