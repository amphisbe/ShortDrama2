package com.novelah.page.login.email;

import android.content.Context;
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
import com.example.mvvm.base.BaseViewModelFragment;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.page.common.HomeMoreActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentEmailRegistLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgBinding;
import com.novelah.util.AbstractC3168lIII;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LLL;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0014J\u0012\u0010\u001e\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0019H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/novelah/page/login/email/EmailRegistFragment;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "Lcom/novelah/page/login/email/EmailVM;", "Lcom/novelah/storyon/databinding/FragmentEmailRegistLayoutBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "isDownTime", "", "()Z", "setDownTime", "(Z)V", "isShowPassword", "setShowPassword", "isShowPasswordAgain", "setShowPasswordAgain", "countDown", "Landroid/os/CountDownTimer;", "getCountDown", "()Landroid/os/CountDownTimer;", "setCountDown", "(Landroid/os/CountDownTimer;)V", "getLayoutRes", "", "initView", "", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "onClick", "v", "Landroid/view/View;", "onDestroy", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmailRegistFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailRegistFragment.kt\ncom/novelah/page/login/email/EmailRegistFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,375:1\n19#2,4:376\n*S KotlinDebug\n*F\n+ 1 EmailRegistFragment.kt\ncom/novelah/page/login/email/EmailRegistFragment\n*L\n259#1:376,4\n*E\n"})
public final class EmailRegistFragment extends BaseViewModelFragment<EmailVM, FragmentEmailRegistLayoutBinding> implements View.OnClickListener {

    @Nullable
    private CountDownTimer countDown;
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
        return R$layout.fragment_email_regist_layout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        LinearLayout linearLayout;
        EditText editText;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        EditText editText5;
        EditText editText6;
        EditText editText7;
        EditText editText8;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding;
        TextView textView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding2;
        ImageView imageView3;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding3;
        ImageView imageView4;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding4;
        ImageView imageView5;
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding != null && (uicompTitleBarWhiteBgBinding4 = fragmentEmailRegistLayoutBinding.f11375I1L11L) != null && (imageView5 = uicompTitleBarWhiteBgBinding4.f12645LlIl) != null) {
            imageView5.setImageResource(R$drawable.back);
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding2 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding2 != null && (uicompTitleBarWhiteBgBinding3 = fragmentEmailRegistLayoutBinding2.f11375I1L11L) != null && (imageView4 = uicompTitleBarWhiteBgBinding3.f12645LlIl) != null) {
            imageView4.setVisibility(0);
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding3 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding3 != null && (uicompTitleBarWhiteBgBinding2 = fragmentEmailRegistLayoutBinding3.f11375I1L11L) != null && (imageView3 = uicompTitleBarWhiteBgBinding2.f12645LlIl) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.email.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmailRegistFragment.initView$lambda$0(this.f8897ill, view);
                }
            });
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding4 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding4 != null && (uicompTitleBarWhiteBgBinding = fragmentEmailRegistLayoutBinding4.f11375I1L11L) != null && (textView2 = uicompTitleBarWhiteBgBinding.f12643ILLIi) != null) {
            textView2.setText(R$string.registration);
        }
        String string = getString(R$string.by_continuing_you_agree, getString(R$string.terms), getString(R$string.privacy_policy));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.terms);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$string.privacy_policy);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        FragmentActivity activity = getActivity();
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding5 = (FragmentEmailRegistLayoutBinding) getBinding();
        LLL.Ilil(activity, fragmentEmailRegistLayoutBinding5 != null ? fragmentEmailRegistLayoutBinding5.f28520i1 : null, string, string2, string3, new View.OnClickListener() { // from class: com.novelah.page.login.email.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailRegistFragment.initView$lambda$2(this.f8904ill, view);
            }
        }, new View.OnClickListener() { // from class: com.novelah.page.login.email.lIi丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailRegistFragment.initView$lambda$4(this.f8909ill, view);
            }
        });
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding6 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding6 != null && (editText8 = fragmentEmailRegistLayoutBinding6.f11382ill) != null) {
            editText8.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailRegistFragment.initView.4
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void afterTextChanged(android.text.Editable r7) {
                    /*
                        Method dump skipped, instruction units count: 286
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.login.email.EmailRegistFragment.AnonymousClass4.afterTextChanged(android.text.Editable):void");
                }
            });
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding7 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding7 != null && (editText7 = fragmentEmailRegistLayoutBinding7.f11385) != null) {
            editText7.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailRegistFragment.initView.5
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
                    LinearLayout linearLayout2;
                    LinearLayout linearLayout3;
                    LinearLayout linearLayout4;
                    EditText editText9;
                    EditText editText10;
                    EditText editText11;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() <= 0) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                        if (fragmentEmailRegistLayoutBindingAccess$getBinding == null || (linearLayout2 = fragmentEmailRegistLayoutBindingAccess$getBinding.f28519LLL) == null) {
                            return;
                        }
                        linearLayout2.setBackgroundResource(R$drawable.shape_green_login_no);
                        return;
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding2 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                    Editable text = null;
                    if (String.valueOf((fragmentEmailRegistLayoutBindingAccess$getBinding2 == null || (editText11 = fragmentEmailRegistLayoutBindingAccess$getBinding2.f11382ill) == null) ? null : editText11.getText()).length() > 0) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding3 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                        if (String.valueOf((fragmentEmailRegistLayoutBindingAccess$getBinding3 == null || (editText10 = fragmentEmailRegistLayoutBindingAccess$getBinding3.f11378L11) == null) ? null : editText10.getText()).length() > 0) {
                            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding4 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                            if (fragmentEmailRegistLayoutBindingAccess$getBinding4 != null && (editText9 = fragmentEmailRegistLayoutBindingAccess$getBinding4.f11379LlIl) != null) {
                                text = editText9.getText();
                            }
                            if (String.valueOf(text).length() > 0) {
                                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding5 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                                if (fragmentEmailRegistLayoutBindingAccess$getBinding5 == null || (linearLayout4 = fragmentEmailRegistLayoutBindingAccess$getBinding5.f28519LLL) == null) {
                                    return;
                                }
                                linearLayout4.setBackgroundResource(R$drawable.shape_green_login);
                                return;
                            }
                        }
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding6 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                    if (fragmentEmailRegistLayoutBindingAccess$getBinding6 == null || (linearLayout3 = fragmentEmailRegistLayoutBindingAccess$getBinding6.f28519LLL) == null) {
                        return;
                    }
                    linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                }
            });
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding8 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding8 != null && (editText6 = fragmentEmailRegistLayoutBinding8.f11379LlIl) != null) {
            editText6.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailRegistFragment.initView.6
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
                    LinearLayout linearLayout2;
                    LinearLayout linearLayout3;
                    LinearLayout linearLayout4;
                    EditText editText9;
                    EditText editText10;
                    EditText editText11;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() <= 0) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                        if (fragmentEmailRegistLayoutBindingAccess$getBinding == null || (linearLayout2 = fragmentEmailRegistLayoutBindingAccess$getBinding.f28519LLL) == null) {
                            return;
                        }
                        linearLayout2.setBackgroundResource(R$drawable.shape_green_login_no);
                        return;
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding2 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                    Editable text = null;
                    if (String.valueOf((fragmentEmailRegistLayoutBindingAccess$getBinding2 == null || (editText11 = fragmentEmailRegistLayoutBindingAccess$getBinding2.f11382ill) == null) ? null : editText11.getText()).length() > 0) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding3 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                        if (String.valueOf((fragmentEmailRegistLayoutBindingAccess$getBinding3 == null || (editText10 = fragmentEmailRegistLayoutBindingAccess$getBinding3.f11385) == null) ? null : editText10.getText()).length() > 0) {
                            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding4 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                            if (fragmentEmailRegistLayoutBindingAccess$getBinding4 != null && (editText9 = fragmentEmailRegistLayoutBindingAccess$getBinding4.f11378L11) != null) {
                                text = editText9.getText();
                            }
                            if (String.valueOf(text).length() > 0) {
                                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding5 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                                if (fragmentEmailRegistLayoutBindingAccess$getBinding5 == null || (linearLayout4 = fragmentEmailRegistLayoutBindingAccess$getBinding5.f28519LLL) == null) {
                                    return;
                                }
                                linearLayout4.setBackgroundResource(R$drawable.shape_green_login);
                                return;
                            }
                        }
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding6 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                    if (fragmentEmailRegistLayoutBindingAccess$getBinding6 == null || (linearLayout3 = fragmentEmailRegistLayoutBindingAccess$getBinding6.f28519LLL) == null) {
                        return;
                    }
                    linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                }
            });
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding9 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding9 != null && (editText5 = fragmentEmailRegistLayoutBinding9.f11378L11) != null) {
            editText5.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.login.email.EmailRegistFragment.initView.7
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
                    LinearLayout linearLayout2;
                    LinearLayout linearLayout3;
                    LinearLayout linearLayout4;
                    EditText editText9;
                    EditText editText10;
                    EditText editText11;
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (s.toString().length() <= 0) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                        if (fragmentEmailRegistLayoutBindingAccess$getBinding == null || (linearLayout2 = fragmentEmailRegistLayoutBindingAccess$getBinding.f28519LLL) == null) {
                            return;
                        }
                        linearLayout2.setBackgroundResource(R$drawable.shape_green_login_no);
                        return;
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding2 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                    Editable text = null;
                    if (String.valueOf((fragmentEmailRegistLayoutBindingAccess$getBinding2 == null || (editText11 = fragmentEmailRegistLayoutBindingAccess$getBinding2.f11382ill) == null) ? null : editText11.getText()).length() > 0) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding3 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                        if (String.valueOf((fragmentEmailRegistLayoutBindingAccess$getBinding3 == null || (editText10 = fragmentEmailRegistLayoutBindingAccess$getBinding3.f11385) == null) ? null : editText10.getText()).length() > 0) {
                            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding4 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                            if (fragmentEmailRegistLayoutBindingAccess$getBinding4 != null && (editText9 = fragmentEmailRegistLayoutBindingAccess$getBinding4.f11379LlIl) != null) {
                                text = editText9.getText();
                            }
                            if (String.valueOf(text).length() > 0) {
                                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding5 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                                if (fragmentEmailRegistLayoutBindingAccess$getBinding5 == null || (linearLayout4 = fragmentEmailRegistLayoutBindingAccess$getBinding5.f28519LLL) == null) {
                                    return;
                                }
                                linearLayout4.setBackgroundResource(R$drawable.shape_green_login);
                                return;
                            }
                        }
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding6 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                    if (fragmentEmailRegistLayoutBindingAccess$getBinding6 == null || (linearLayout3 = fragmentEmailRegistLayoutBindingAccess$getBinding6.f28519LLL) == null) {
                        return;
                    }
                    linearLayout3.setBackgroundResource(R$drawable.shape_green_login_no);
                }
            });
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding10 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding10 != null && (editText4 = fragmentEmailRegistLayoutBinding10.f11379LlIl) != null) {
            editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding11 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding11 != null && (editText3 = fragmentEmailRegistLayoutBinding11.f11378L11) != null) {
            editText3.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding12 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding12 != null && (editText2 = fragmentEmailRegistLayoutBinding12.f11379LlIl) != null) {
            editText2.setTypeface(Typeface.DEFAULT);
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding13 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding13 != null && (editText = fragmentEmailRegistLayoutBinding13.f11378L11) != null) {
            editText.setTypeface(Typeface.DEFAULT);
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding14 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding14 != null && (linearLayout = fragmentEmailRegistLayoutBinding14.f28519LLL) != null) {
            linearLayout.setOnClickListener(this);
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding15 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding15 != null && (imageView2 = fragmentEmailRegistLayoutBinding15.f11376IIiI) != null) {
            imageView2.setOnClickListener(this);
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding16 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding16 != null && (imageView = fragmentEmailRegistLayoutBinding16.f11383lliiI1) != null) {
            imageView.setOnClickListener(this);
        }
        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding17 = (FragmentEmailRegistLayoutBinding) getBinding();
        if (fragmentEmailRegistLayoutBinding17 == null || (textView = fragmentEmailRegistLayoutBinding17.f28521iIilII1) == null) {
            return;
        }
        textView.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$11$lambda$10(EmailRegistFragment emailRegistFragment, BaseResponse baseResponse) {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (baseResponse != null) {
            if (baseResponse.getCode() == 1000) {
                HomeMoreActivity.Companion companion = HomeMoreActivity.INSTANCE;
                FragmentActivity activity = emailRegistFragment.getActivity();
                String name = EmailRegistOrResetPwdSuccessFragment.class.getName();
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding = (FragmentEmailRegistLayoutBinding) emailRegistFragment.getBinding();
                safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(emailRegistFragment, companion.getIntent(activity, name, String.valueOf((fragmentEmailRegistLayoutBinding == null || (editText2 = fragmentEmailRegistLayoutBinding.f11382ill) == null) ? null : editText2.getText()), MainConstant.INSTANCE.getEMAIL_BY_REGIST()));
                FragmentActivity activity2 = emailRegistFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            } else if (baseResponse.getCode() == 5004) {
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding2 = (FragmentEmailRegistLayoutBinding) emailRegistFragment.getBinding();
                if (fragmentEmailRegistLayoutBinding2 != null && (editText = fragmentEmailRegistLayoutBinding2.f11382ill) != null) {
                    editText.setText("");
                }
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding3 = (FragmentEmailRegistLayoutBinding) emailRegistFragment.getBinding();
                if (fragmentEmailRegistLayoutBinding3 != null && (textView = fragmentEmailRegistLayoutBinding3.f11377ILLIi) != null) {
                    textView.setVisibility(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$11$lambda$7(EmailRegistFragment emailRegistFragment, BaseResponse baseResponse) {
        CountDownTimer countDownTimer;
        if (baseResponse != null && baseResponse.getCode() == 1000 && (countDownTimer = emailRegistFragment.countDown) != null) {
            countDownTimer.cancel();
            countDownTimer.start();
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final CountDownTimer getCountDown() {
        return this.countDown;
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

    public final void setShowPassword(boolean z) {
        this.isShowPassword = z;
    }

    public final void setShowPasswordAgain(boolean z) {
        this.isShowPasswordAgain = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentEmailRegistLayoutBinding access$getBinding(EmailRegistFragment emailRegistFragment) {
        return (FragmentEmailRegistLayoutBinding) emailRegistFragment.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(EmailRegistFragment emailRegistFragment, View view) {
        FragmentActivity activity = emailRegistFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(EmailRegistFragment emailRegistFragment, View view) {
        Context context = emailRegistFragment.getContext();
        if (context != null) {
            H5Activity.INSTANCE.open(context, "https://storymorph.pointsculture.com/copyright.html?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(EmailRegistFragment emailRegistFragment, View view) {
        Context context = emailRegistFragment.getContext();
        if (context != null) {
            H5Activity.INSTANCE.open(context, "https://storymorph.pointsculture.com/privacy.html?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$11$lambda$8(EmailRegistFragment emailRegistFragment, Boolean bool) {
        if (!bool.booleanValue()) {
            emailRegistFragment.dismissLoading();
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        AbstractC3168lIII.m8545iILLL1();
        this.countDown = new CountDownTimer() { // from class: com.novelah.page.login.email.EmailRegistFragment.lazyInitData.1
            {
                super(60000L, 300L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                TextView textView;
                EmailRegistFragment emailRegistFragment;
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding;
                TextView textView2;
                EmailRegistFragment.this.setDownTime(false);
                if (EmailRegistFragment.this.getActivity() != null && (fragmentEmailRegistLayoutBindingAccess$getBinding = EmailRegistFragment.access$getBinding((emailRegistFragment = EmailRegistFragment.this))) != null && (textView2 = fragmentEmailRegistLayoutBindingAccess$getBinding.f28521iIilII1) != null) {
                    FragmentActivity activity = emailRegistFragment.getActivity();
                    Intrinsics.checkNotNull(activity);
                    textView2.setTextColor(ContextCompat.getColor(activity, 2131099873));
                }
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding2 = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                if (fragmentEmailRegistLayoutBindingAccess$getBinding2 == null || (textView = fragmentEmailRegistLayoutBindingAccess$getBinding2.f28521iIilII1) == null) {
                    return;
                }
                textView.setText(R$string.get_verification_code);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                TextView textView;
                EmailRegistFragment.this.setDownTime(true);
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBindingAccess$getBinding = EmailRegistFragment.access$getBinding(EmailRegistFragment.this);
                if (fragmentEmailRegistLayoutBindingAccess$getBinding == null || (textView = fragmentEmailRegistLayoutBindingAccess$getBinding.f28521iIilII1) == null) {
                    return;
                }
                EmailRegistFragment emailRegistFragment = EmailRegistFragment.this;
                StringBuilder sb = new StringBuilder();
                sb.append(millisUntilFinished / ((long) 1000));
                textView.setText(emailRegistFragment.getString(R$string.resend_email, sb.toString()));
            }
        };
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        EmailVM mViewModel = getMViewModel();
        mViewModel.getCodeResp().observe(getViewLifecycleOwner(), new EmailRegistFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.IL丨丨l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailRegistFragment.observe$lambda$11$lambda$7(this.f8899ill, (BaseResponse) obj);
            }
        }));
        mViewModel.getLoadStatusLiveData().observe(getViewLifecycleOwner(), new EmailRegistFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailRegistFragment.observe$lambda$11$lambda$8(this.f8902ill, (Boolean) obj);
            }
        }));
        mViewModel.getEmailRegisterResp().observe(getViewLifecycleOwner(), new EmailRegistFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.login.email.LlLI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmailRegistFragment.observe$lambda$11$lambda$10(this.f8903ill, (BaseResponse) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.login.email.EmailRegistFragment$observe$$inlined$observe$1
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
        Editable text;
        EditText editText;
        ImageView imageView;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        ImageView imageView2;
        EditText editText5;
        EditText editText6;
        EditText editText7;
        ImageView imageView3;
        ImageView imageView4;
        EditText editText8;
        EditText editText9;
        EditText editText10;
        ImageView imageView5;
        EditText editText11;
        EditText editText12;
        EditText editText13;
        ImageView imageView6;
        LinearLayout linearLayout;
        Editable text2;
        Editable text3;
        Editable text4;
        Editable text5;
        EditText editText14;
        EditText editText15;
        EditText editText16;
        EditText editText17;
        Intrinsics.checkNotNull(v);
        if (!AbstractC3169il.I1I(v.getId())) {
            int id = v.getId();
            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding = (FragmentEmailRegistLayoutBinding) getBinding();
            Editable text6 = null;
            if (fragmentEmailRegistLayoutBinding != null && (linearLayout = fragmentEmailRegistLayoutBinding.f28519LLL) != null && id == linearLayout.getId()) {
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding2 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding2 != null && (editText17 = fragmentEmailRegistLayoutBinding2.f11382ill) != null) {
                    text2 = editText17.getText();
                } else {
                    text2 = null;
                }
                String strValueOf = String.valueOf(text2);
                if (!TextUtils.isEmpty(strValueOf)) {
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding3 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding3 != null && (editText16 = fragmentEmailRegistLayoutBinding3.f11385) != null) {
                        text3 = editText16.getText();
                    } else {
                        text3 = null;
                    }
                    String strValueOf2 = String.valueOf(text3);
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding4 = (FragmentEmailRegistLayoutBinding) getBinding();
                        if (fragmentEmailRegistLayoutBinding4 != null && (editText15 = fragmentEmailRegistLayoutBinding4.f11379LlIl) != null) {
                            text4 = editText15.getText();
                        } else {
                            text4 = null;
                        }
                        String strValueOf3 = String.valueOf(text4);
                        if (!TextUtils.isEmpty(strValueOf3)) {
                            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding5 = (FragmentEmailRegistLayoutBinding) getBinding();
                            if (fragmentEmailRegistLayoutBinding5 != null && (editText14 = fragmentEmailRegistLayoutBinding5.f11378L11) != null) {
                                text5 = editText14.getText();
                            } else {
                                text5 = null;
                            }
                            String strValueOf4 = String.valueOf(text5);
                            if (strValueOf4.length() == 0) {
                                return;
                            }
                            if (!Intrinsics.areEqual(strValueOf3, strValueOf4)) {
                                ILLIi.ILil(getActivity(), R$string.twice_entered);
                                return;
                            }
                            if (!llI.IL1Iii(strValueOf3)) {
                                ILLIi.I1I(getActivity(), getString(R$string.input_number));
                                return;
                            }
                            if (!StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "@", false, 2, (Object) null)) {
                                ILLIi.I1I(getActivity(), getString(R$string.enter_email));
                                return;
                            }
                            if (!com.example.mvvm.utils.ILL.IL1Iii(getActivity())) {
                                ILLIi.ILil(getActivity(), R$string.net_no_networks_found);
                                return;
                            }
                            String strIL1Iii = com.novelah.util.I11L.IL1Iii();
                            String string = MMKVUtils.INSTANCE.getString(MainConstant.GOOGLE_MESSAGE_TOKEN, "");
                            showLoading();
                            EmailVM mViewModel = getMViewModel();
                            Intrinsics.checkNotNull(strIL1Iii);
                            mViewModel.emailRegisterByCheckCode(strValueOf, strValueOf2, strValueOf3, strIL1Iii, string);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding6 = (FragmentEmailRegistLayoutBinding) getBinding();
            if (fragmentEmailRegistLayoutBinding6 != null && (imageView4 = fragmentEmailRegistLayoutBinding6.f11376IIiI) != null && id == imageView4.getId()) {
                if (this.isShowPassword) {
                    this.isShowPassword = false;
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding7 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding7 != null && (imageView6 = fragmentEmailRegistLayoutBinding7.f11376IIiI) != null) {
                        imageView6.setImageResource(R$drawable.icon_encryption);
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding8 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding8 != null && (editText13 = fragmentEmailRegistLayoutBinding8.f11379LlIl) != null) {
                        editText13.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding9 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding9 != null && (editText11 = fragmentEmailRegistLayoutBinding9.f11379LlIl) != null) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding10 = (FragmentEmailRegistLayoutBinding) getBinding();
                        if (fragmentEmailRegistLayoutBinding10 != null && (editText12 = fragmentEmailRegistLayoutBinding10.f11379LlIl) != null) {
                            text6 = editText12.getText();
                        }
                        editText11.setSelection(String.valueOf(text6).length());
                        return;
                    }
                    return;
                }
                this.isShowPassword = true;
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding11 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding11 != null && (imageView5 = fragmentEmailRegistLayoutBinding11.f11376IIiI) != null) {
                    imageView5.setImageResource(R$drawable.icon_show_password);
                }
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding12 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding12 != null && (editText10 = fragmentEmailRegistLayoutBinding12.f11379LlIl) != null) {
                    editText10.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding13 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding13 != null && (editText8 = fragmentEmailRegistLayoutBinding13.f11379LlIl) != null) {
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding14 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding14 != null && (editText9 = fragmentEmailRegistLayoutBinding14.f11379LlIl) != null) {
                        text6 = editText9.getText();
                    }
                    editText8.setSelection(String.valueOf(text6).length());
                    return;
                }
                return;
            }
            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding15 = (FragmentEmailRegistLayoutBinding) getBinding();
            if (fragmentEmailRegistLayoutBinding15 != null && (imageView = fragmentEmailRegistLayoutBinding15.f11383lliiI1) != null && id == imageView.getId()) {
                if (this.isShowPasswordAgain) {
                    this.isShowPasswordAgain = false;
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding16 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding16 != null && (imageView3 = fragmentEmailRegistLayoutBinding16.f11383lliiI1) != null) {
                        imageView3.setImageResource(R$drawable.icon_encryption);
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding17 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding17 != null && (editText7 = fragmentEmailRegistLayoutBinding17.f11378L11) != null) {
                        editText7.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding18 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding18 != null && (editText5 = fragmentEmailRegistLayoutBinding18.f11378L11) != null) {
                        FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding19 = (FragmentEmailRegistLayoutBinding) getBinding();
                        if (fragmentEmailRegistLayoutBinding19 != null && (editText6 = fragmentEmailRegistLayoutBinding19.f11378L11) != null) {
                            text6 = editText6.getText();
                        }
                        editText5.setSelection(String.valueOf(text6).length());
                        return;
                    }
                    return;
                }
                this.isShowPasswordAgain = true;
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding20 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding20 != null && (imageView2 = fragmentEmailRegistLayoutBinding20.f11383lliiI1) != null) {
                    imageView2.setImageResource(R$drawable.icon_show_password);
                }
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding21 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding21 != null && (editText4 = fragmentEmailRegistLayoutBinding21.f11378L11) != null) {
                    editText4.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding22 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding22 != null && (editText2 = fragmentEmailRegistLayoutBinding22.f11378L11) != null) {
                    FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding23 = (FragmentEmailRegistLayoutBinding) getBinding();
                    if (fragmentEmailRegistLayoutBinding23 != null && (editText3 = fragmentEmailRegistLayoutBinding23.f11378L11) != null) {
                        text6 = editText3.getText();
                    }
                    editText2.setSelection(String.valueOf(text6).length());
                    return;
                }
                return;
            }
            FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding24 = (FragmentEmailRegistLayoutBinding) getBinding();
            if (fragmentEmailRegistLayoutBinding24 != null && (textView = fragmentEmailRegistLayoutBinding24.f28521iIilII1) != null && id == textView.getId() && !this.isDownTime) {
                FragmentEmailRegistLayoutBinding fragmentEmailRegistLayoutBinding25 = (FragmentEmailRegistLayoutBinding) getBinding();
                if (fragmentEmailRegistLayoutBinding25 != null && (editText = fragmentEmailRegistLayoutBinding25.f11382ill) != null) {
                    text = editText.getText();
                } else {
                    text = null;
                }
                String strValueOf5 = String.valueOf(text);
                if (strValueOf5.length() == 0) {
                    return;
                }
                if (!StringsKt.contains$default((CharSequence) strValueOf5, (CharSequence) "@", false, 2, (Object) null)) {
                    ILLIi.I1I(getActivity(), getString(R$string.enter_email));
                } else if (!com.example.mvvm.utils.ILL.IL1Iii(getActivity())) {
                    ILLIi.ILil(getActivity(), R$string.net_no_networks_found);
                } else {
                    showLoading();
                    getMViewModel().sendVcode(strValueOf5);
                }
            }
        }
    }
}
