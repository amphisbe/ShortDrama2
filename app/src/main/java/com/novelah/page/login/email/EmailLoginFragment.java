package com.novelah.page.login.email;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.Editable;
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
import com.example.mvvm.base.BaseViewModelFragment;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.page.common.HomeMoreActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentEmailLoginLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgBinding;
import com.novelah.util.AbstractC3168lIII;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.AdJustUtil;
import com.novelah.util.ILLIi;
import com.novelah.util.LLL;
import com.novelah.util.OriginEventUtils;
import com.ruite.ad.ADManage;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/novelah/page/login/email/EmailLoginFragment;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "Lcom/novelah/page/login/email/EmailVM;", "Lcom/novelah/storyon/databinding/FragmentEmailLoginLayoutBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "isShowPassword", "", "()Z", "setShowPassword", "(Z)V", "getLayoutRes", "", "initView", "", "lazyInitData", "onClick", "v", "Landroid/view/View;", "observe", "getViewModelClass", "Ljava/lang/Class;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmailLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailLoginFragment.kt\ncom/novelah/page/login/email/EmailLoginFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,244:1\n257#2,2:245\n19#3,4:247\n10#3,2:251\n*S KotlinDebug\n*F\n+ 1 EmailLoginFragment.kt\ncom/novelah/page/login/email/EmailLoginFragment\n*L\n47#1:245,2\n235#1:247,4\n222#1:251,2\n*E\n"})
public final class EmailLoginFragment extends BaseViewModelFragment<EmailVM, FragmentEmailLoginLayoutBinding> implements View.OnClickListener {
    private boolean isShowPassword;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_email_login_layout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        TextView textView;
        LinearLayout linearLayout;
        ImageView imageView;
        LinearLayout linearLayout2;
        EditText editText;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding;
        View view;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding2;
        TextView textView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding3;
        TextView textView3;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding4;
        ImageView imageView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding5;
        ImageView imageView3;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding6;
        ImageView imageView4;
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding != null && (uicompTitleBarWhiteBgBinding6 = fragmentEmailLoginLayoutBinding.f28515LLL) != null && (imageView4 = uicompTitleBarWhiteBgBinding6.f12645LlIl) != null) {
            imageView4.setImageResource(R$drawable.pssdk_icon_back);
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding2 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding2 != null && (uicompTitleBarWhiteBgBinding5 = fragmentEmailLoginLayoutBinding2.f28515LLL) != null && (imageView3 = uicompTitleBarWhiteBgBinding5.f12645LlIl) != null) {
            imageView3.setVisibility(0);
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding3 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding3 != null && (uicompTitleBarWhiteBgBinding4 = fragmentEmailLoginLayoutBinding3.f28515LLL) != null && (imageView2 = uicompTitleBarWhiteBgBinding4.f12645LlIl) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.email.I丨iL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EmailLoginFragment.initView$lambda$0(this.f8901ill, view2);
                }
            });
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding4 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding4 != null && (uicompTitleBarWhiteBgBinding3 = fragmentEmailLoginLayoutBinding4.f28515LLL) != null && (textView3 = uicompTitleBarWhiteBgBinding3.f12643ILLIi) != null) {
            textView3.setText(R$string.login);
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding5 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding5 != null && (uicompTitleBarWhiteBgBinding2 = fragmentEmailLoginLayoutBinding5.f28515LLL) != null && (textView2 = uicompTitleBarWhiteBgBinding2.f12643ILLIi) != null) {
            textView2.setTextColor(ContextCompat.getColor(requireContext(), 2131100058));
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding6 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding6 != null && (uicompTitleBarWhiteBgBinding = fragmentEmailLoginLayoutBinding6.f28515LLL) != null && (view = uicompTitleBarWhiteBgBinding.f12650) != null) {
            view.setVisibility(8);
        }
        String string = getString(R$string.by_continuing_you_agree, getString(R$string.terms), getString(R$string.privacy_policy));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.terms);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$string.privacy_policy);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        FragmentActivity activity = getActivity();
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding7 = (FragmentEmailLoginLayoutBinding) getBinding();
        LLL.Ilil(activity, fragmentEmailLoginLayoutBinding7 != null ? fragmentEmailLoginLayoutBinding7.f11371li11 : null, string, string2, string3, new View.OnClickListener() { // from class: com.novelah.page.login.email.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EmailLoginFragment.initView$lambda$2(this.f8905ill, view2);
            }
        }, new View.OnClickListener() { // from class: com.novelah.page.login.email.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EmailLoginFragment.initView$lambda$4(this.f8913ill, view2);
            }
        });
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding8 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding8 != null && (editText4 = fragmentEmailLoginLayoutBinding8.f11369ill) != null) {
            editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding9 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding9 != null && (editText3 = fragmentEmailLoginLayoutBinding9.f11369ill) != null) {
            editText3.setTypeface(Typeface.DEFAULT);
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding10 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding10 != null && (editText2 = fragmentEmailLoginLayoutBinding10.f11372) != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailLoginFragment.initView.4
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
                    TextView textView4;
                    LinearLayout linearLayout3;
                    TextView textView5;
                    LinearLayout linearLayout4;
                    TextView textView6;
                    LinearLayout linearLayout5;
                    EditText editText5;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() <= 0) {
                        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                        if (fragmentEmailLoginLayoutBindingAccess$getBinding != null && (linearLayout3 = fragmentEmailLoginLayoutBindingAccess$getBinding.f11367LlIl) != null) {
                            linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                        }
                        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding2 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                        if (fragmentEmailLoginLayoutBindingAccess$getBinding2 == null || (textView4 = fragmentEmailLoginLayoutBindingAccess$getBinding2.f11365ILLIi) == null) {
                            return;
                        }
                        textView4.setTextColor(ContextCompat.getColor(EmailLoginFragment.this.requireContext(), R$color.color_a1a1a1));
                        return;
                    }
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding3 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                    if (String.valueOf((fragmentEmailLoginLayoutBindingAccess$getBinding3 == null || (editText5 = fragmentEmailLoginLayoutBindingAccess$getBinding3.f11369ill) == null) ? null : editText5.getText()).length() > 0) {
                        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding4 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                        if (fragmentEmailLoginLayoutBindingAccess$getBinding4 != null && (linearLayout5 = fragmentEmailLoginLayoutBindingAccess$getBinding4.f11367LlIl) != null) {
                            linearLayout5.setBackgroundResource(R$drawable.shape_green_login);
                        }
                        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding5 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                        if (fragmentEmailLoginLayoutBindingAccess$getBinding5 == null || (textView6 = fragmentEmailLoginLayoutBindingAccess$getBinding5.f11365ILLIi) == null) {
                            return;
                        }
                        textView6.setTextColor(ContextCompat.getColor(EmailLoginFragment.this.requireContext(), 2131100058));
                        return;
                    }
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding6 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                    if (fragmentEmailLoginLayoutBindingAccess$getBinding6 != null && (linearLayout4 = fragmentEmailLoginLayoutBindingAccess$getBinding6.f11367LlIl) != null) {
                        linearLayout4.setBackgroundResource(R$drawable.shape_green_login_no);
                    }
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding7 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                    if (fragmentEmailLoginLayoutBindingAccess$getBinding7 == null || (textView5 = fragmentEmailLoginLayoutBindingAccess$getBinding7.f11365ILLIi) == null) {
                        return;
                    }
                    textView5.setTextColor(ContextCompat.getColor(EmailLoginFragment.this.requireContext(), R$color.color_a1a1a1));
                }
            });
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding11 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding11 != null && (editText = fragmentEmailLoginLayoutBinding11.f11369ill) != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailLoginFragment.initView.5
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
                    TextView textView4;
                    LinearLayout linearLayout3;
                    TextView textView5;
                    LinearLayout linearLayout4;
                    EditText editText5;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() > 0) {
                        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                        if (String.valueOf((fragmentEmailLoginLayoutBindingAccess$getBinding == null || (editText5 = fragmentEmailLoginLayoutBindingAccess$getBinding.f11372) == null) ? null : editText5.getText()).length() > 0) {
                            FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding2 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                            if (fragmentEmailLoginLayoutBindingAccess$getBinding2 != null && (linearLayout4 = fragmentEmailLoginLayoutBindingAccess$getBinding2.f11367LlIl) != null) {
                                linearLayout4.setBackgroundResource(R$drawable.shape_green_login);
                            }
                            FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding3 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                            if (fragmentEmailLoginLayoutBindingAccess$getBinding3 == null || (textView5 = fragmentEmailLoginLayoutBindingAccess$getBinding3.f11365ILLIi) == null) {
                                return;
                            }
                            textView5.setTextColor(ContextCompat.getColor(EmailLoginFragment.this.requireContext(), 2131100058));
                            return;
                        }
                    }
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding4 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                    if (fragmentEmailLoginLayoutBindingAccess$getBinding4 != null && (linearLayout3 = fragmentEmailLoginLayoutBindingAccess$getBinding4.f11367LlIl) != null) {
                        linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                    }
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBindingAccess$getBinding5 = EmailLoginFragment.access$getBinding(EmailLoginFragment.this);
                    if (fragmentEmailLoginLayoutBindingAccess$getBinding5 == null || (textView4 = fragmentEmailLoginLayoutBindingAccess$getBinding5.f11365ILLIi) == null) {
                        return;
                    }
                    textView4.setTextColor(ContextCompat.getColor(EmailLoginFragment.this.requireContext(), R$color.color_a1a1a1));
                }
            });
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding12 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding12 != null && (linearLayout2 = fragmentEmailLoginLayoutBinding12.f11367LlIl) != null) {
            linearLayout2.setOnClickListener(this);
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding13 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding13 != null && (imageView = fragmentEmailLoginLayoutBinding13.f11366L11) != null) {
            imageView.setOnClickListener(this);
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding14 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding14 != null && (linearLayout = fragmentEmailLoginLayoutBinding14.f11364IIiI) != null) {
            linearLayout.setOnClickListener(this);
        }
        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding15 = (FragmentEmailLoginLayoutBinding) getBinding();
        if (fragmentEmailLoginLayoutBinding15 == null || (textView = fragmentEmailLoginLayoutBinding15.f11363I1L11L) == null) {
            return;
        }
        textView.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$8$lambda$6(EmailLoginFragment emailLoginFragment, BaseResponse baseResponse) {
        UserInfo userInfo;
        if (baseResponse != null && (userInfo = (UserInfo) baseResponse.getData()) != null) {
            com.example.mvvm.utils.Lil.m4428L11I(userInfo.getUserid());
            ADManage.getInstance().setUserID(userInfo.getUserid());
            String userAppToken = userInfo.getUserAppToken();
            if (userAppToken != null && userAppToken.length() != 0) {
                com.example.mvvm.utils.Lil.m4429iILLL1(userInfo.getUserAppToken());
            }
            String ggc = userInfo.getGgc();
            if (ggc != null && ggc.length() != 0) {
                com.example.mvvm.utils.Lil.m4427IiL(userInfo.getGgc());
                AdJustUtil adJustUtil = AdJustUtil.INSTANCE;
                String ggc2 = userInfo.getGgc();
                Intrinsics.checkNotNull(ggc2);
                adJustUtil.addSessionCallbackParameter(ggc2);
                AdJustUtil.postEvent$default(adJustUtil, AdJustUtil.USER_LOGIN, null, 2, null);
                OriginEventUtils.INSTANCE.sendEvent(OriginEventUtils.USER_LOGIN);
            }
            emailLoginFragment.dismissLoading();
            if (Intrinsics.areEqual("0", userInfo.getState())) {
                try {
                    H5Activity.Companion companion = H5Activity.INSTANCE;
                    App.Companion companion2 = App.INSTANCE;
                    Intent intent = companion.getIntent(companion2.getInstance(), userInfo.getRestricturl() + "?");
                    intent.setFlags(268435456);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(companion2.getInstance(), intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).I1I("");
                FragmentActivity activity = emailLoginFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<EmailVM> getViewModelClass() {
        return EmailVM.class;
    }

    /* JADX INFO: renamed from: isShowPassword, reason: from getter */
    public final boolean getIsShowPassword() {
        return this.isShowPassword;
    }

    public final void setShowPassword(boolean z) {
        this.isShowPassword = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentEmailLoginLayoutBinding access$getBinding(EmailLoginFragment emailLoginFragment) {
        return (FragmentEmailLoginLayoutBinding) emailLoginFragment.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(EmailLoginFragment emailLoginFragment, View view) {
        FragmentActivity activity = emailLoginFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(EmailLoginFragment emailLoginFragment, View view) {
        Context context = emailLoginFragment.getContext();
        if (context != null) {
            H5Activity.INSTANCE.open(context, "https://storymorph.pointsculture.com/copyright.html?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(EmailLoginFragment emailLoginFragment, View view) {
        Context context = emailLoginFragment.getContext();
        if (context != null) {
            H5Activity.INSTANCE.open(context, "https://storymorph.pointsculture.com/privacy.html?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$8$lambda$7(EmailLoginFragment emailLoginFragment, Boolean bool) {
        if (!bool.booleanValue()) {
            emailLoginFragment.dismissLoading();
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        AbstractC3168lIII.m8545iILLL1();
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        EmailVM mViewModel = getMViewModel();
        mViewModel.getUserInfo().observe(getViewLifecycleOwner(), new EmailLoginFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailLoginFragment.observe$lambda$8$lambda$6(this.f8912ill, (BaseResponse) obj);
            }
        }));
        mViewModel.getLoadStatusLiveData().observe(getViewLifecycleOwner(), new EmailLoginFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailLoginFragment.observe$lambda$8$lambda$7(this.f8908ill, (Boolean) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.login.email.EmailLoginFragment$observe$$inlined$observe$1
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
        LinearLayout linearLayout;
        ImageView imageView;
        EditText editText;
        EditText editText2;
        EditText editText3;
        ImageView imageView2;
        EditText editText4;
        EditText editText5;
        EditText editText6;
        ImageView imageView3;
        LinearLayout linearLayout2;
        Editable text;
        Editable text2;
        EditText editText7;
        EditText editText8;
        Intrinsics.checkNotNull(v);
        if (!AbstractC3169il.I1I(v.getId())) {
            int id = v.getId();
            FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding = (FragmentEmailLoginLayoutBinding) getBinding();
            Editable text3 = null;
            if (fragmentEmailLoginLayoutBinding != null && (linearLayout2 = fragmentEmailLoginLayoutBinding.f11367LlIl) != null && id == linearLayout2.getId()) {
                FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding2 = (FragmentEmailLoginLayoutBinding) getBinding();
                if (fragmentEmailLoginLayoutBinding2 != null && (editText8 = fragmentEmailLoginLayoutBinding2.f11372) != null) {
                    text = editText8.getText();
                } else {
                    text = null;
                }
                String string = StringsKt.trim((CharSequence) String.valueOf(text)).toString();
                FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding3 = (FragmentEmailLoginLayoutBinding) getBinding();
                if (fragmentEmailLoginLayoutBinding3 != null && (editText7 = fragmentEmailLoginLayoutBinding3.f11369ill) != null) {
                    text2 = editText7.getText();
                } else {
                    text2 = null;
                }
                String string2 = StringsKt.trim((CharSequence) String.valueOf(text2)).toString();
                String string3 = MMKVUtils.INSTANCE.getString(MainConstant.GOOGLE_MESSAGE_TOKEN, "");
                if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                    if (!StringsKt.contains$default((CharSequence) string, (CharSequence) "@", false, 2, (Object) null)) {
                        ILLIi.I1I(getActivity(), getString(R$string.error_email_input));
                        return;
                    } else if (!com.example.mvvm.utils.ILL.IL1Iii(getActivity())) {
                        ILLIi.ILil(getActivity(), R$string.net_no_networks_found);
                        return;
                    } else {
                        showLoading();
                        getMViewModel().emailLogin(string, string2, string3);
                        return;
                    }
                }
                return;
            }
            FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding4 = (FragmentEmailLoginLayoutBinding) getBinding();
            if (fragmentEmailLoginLayoutBinding4 != null && (imageView = fragmentEmailLoginLayoutBinding4.f11366L11) != null && id == imageView.getId()) {
                if (this.isShowPassword) {
                    this.isShowPassword = false;
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding5 = (FragmentEmailLoginLayoutBinding) getBinding();
                    if (fragmentEmailLoginLayoutBinding5 != null && (imageView3 = fragmentEmailLoginLayoutBinding5.f11366L11) != null) {
                        imageView3.setImageResource(R$drawable.icon_encryption);
                    }
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding6 = (FragmentEmailLoginLayoutBinding) getBinding();
                    if (fragmentEmailLoginLayoutBinding6 != null && (editText6 = fragmentEmailLoginLayoutBinding6.f11369ill) != null) {
                        editText6.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding7 = (FragmentEmailLoginLayoutBinding) getBinding();
                    if (fragmentEmailLoginLayoutBinding7 != null && (editText4 = fragmentEmailLoginLayoutBinding7.f11369ill) != null) {
                        FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding8 = (FragmentEmailLoginLayoutBinding) getBinding();
                        if (fragmentEmailLoginLayoutBinding8 != null && (editText5 = fragmentEmailLoginLayoutBinding8.f11369ill) != null) {
                            text3 = editText5.getText();
                        }
                        editText4.setSelection(String.valueOf(text3).length());
                        return;
                    }
                    return;
                }
                this.isShowPassword = true;
                FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding9 = (FragmentEmailLoginLayoutBinding) getBinding();
                if (fragmentEmailLoginLayoutBinding9 != null && (imageView2 = fragmentEmailLoginLayoutBinding9.f11366L11) != null) {
                    imageView2.setImageResource(R$drawable.icon_show_password);
                }
                FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding10 = (FragmentEmailLoginLayoutBinding) getBinding();
                if (fragmentEmailLoginLayoutBinding10 != null && (editText3 = fragmentEmailLoginLayoutBinding10.f11369ill) != null) {
                    editText3.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding11 = (FragmentEmailLoginLayoutBinding) getBinding();
                if (fragmentEmailLoginLayoutBinding11 != null && (editText = fragmentEmailLoginLayoutBinding11.f11369ill) != null) {
                    FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding12 = (FragmentEmailLoginLayoutBinding) getBinding();
                    if (fragmentEmailLoginLayoutBinding12 != null && (editText2 = fragmentEmailLoginLayoutBinding12.f11369ill) != null) {
                        text3 = editText2.getText();
                    }
                    editText.setSelection(String.valueOf(text3).length());
                    return;
                }
                return;
            }
            FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding13 = (FragmentEmailLoginLayoutBinding) getBinding();
            if (fragmentEmailLoginLayoutBinding13 != null && (linearLayout = fragmentEmailLoginLayoutBinding13.f11364IIiI) != null && id == linearLayout.getId()) {
                safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(this, HomeMoreActivity.INSTANCE.getIntent(getActivity(), EmailRegistFragment.class.getName()));
                return;
            }
            FragmentEmailLoginLayoutBinding fragmentEmailLoginLayoutBinding14 = (FragmentEmailLoginLayoutBinding) getBinding();
            if (fragmentEmailLoginLayoutBinding14 != null && (textView = fragmentEmailLoginLayoutBinding14.f11363I1L11L) != null && id == textView.getId()) {
                safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(this, HomeMoreActivity.INSTANCE.getIntent(getActivity(), EmailFindFragment.class.getName()));
            }
        }
    }
}
