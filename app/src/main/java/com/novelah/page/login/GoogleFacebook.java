package com.novelah.page.login;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.page.common.HomeMoreActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.login.email.EmailLoginFragment;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentFacebookGoogleLoginBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgBinding;
import com.novelah.util.AbstractC3168lIII;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LLL;
import com.novelah.widget.dialog.FacebookNotOpenDialog;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/login/GoogleFacebook;", "Lcom/example/mvvm/base/BaseFragment;", "Lcom/novelah/storyon/databinding/FragmentFacebookGoogleLoginBinding;", "<init>", "()V", "getLayoutRes", "", "initView", "", "lazyInitData", "onDestroy", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGoogleFacebook.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoogleFacebook.kt\ncom/novelah/page/login/GoogleFacebook\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,140:1\n257#2,2:141\n19#3,4:143\n*S KotlinDebug\n*F\n+ 1 GoogleFacebook.kt\ncom/novelah/page/login/GoogleFacebook\n*L\n43#1:141,2\n121#1:143,4\n*E\n"})
public final class GoogleFacebook extends BaseFragment<FragmentFacebookGoogleLoginBinding> {
    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_facebook_google_login;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        TextView textView;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding;
        View view;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding2;
        TextView textView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding3;
        TextView textView3;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding4;
        ImageView imageView;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding5;
        ImageView imageView2;
        UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding6;
        ImageView imageView3;
        FragmentFacebookGoogleLoginBinding binding = getBinding();
        if (binding != null && (uicompTitleBarWhiteBgBinding6 = binding.f11432IIiI) != null && (imageView3 = uicompTitleBarWhiteBgBinding6.f12645LlIl) != null) {
            imageView3.setImageResource(R$drawable.pssdk_icon_back);
        }
        FragmentFacebookGoogleLoginBinding binding2 = getBinding();
        if (binding2 != null && (uicompTitleBarWhiteBgBinding5 = binding2.f11432IIiI) != null && (imageView2 = uicompTitleBarWhiteBgBinding5.f12645LlIl) != null) {
            imageView2.setVisibility(0);
        }
        FragmentFacebookGoogleLoginBinding binding3 = getBinding();
        if (binding3 != null && (uicompTitleBarWhiteBgBinding4 = binding3.f11432IIiI) != null && (imageView = uicompTitleBarWhiteBgBinding4.f12645LlIl) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GoogleFacebook.initView$lambda$0(this.f8891ill, view2);
                }
            });
        }
        FragmentFacebookGoogleLoginBinding binding4 = getBinding();
        if (binding4 != null && (uicompTitleBarWhiteBgBinding3 = binding4.f11432IIiI) != null && (textView3 = uicompTitleBarWhiteBgBinding3.f12643ILLIi) != null) {
            textView3.setText(R$string.login);
        }
        FragmentFacebookGoogleLoginBinding binding5 = getBinding();
        if (binding5 != null && (uicompTitleBarWhiteBgBinding2 = binding5.f11432IIiI) != null && (textView2 = uicompTitleBarWhiteBgBinding2.f12643ILLIi) != null) {
            textView2.setTextColor(ContextCompat.getColor(requireContext(), 2131100058));
        }
        FragmentFacebookGoogleLoginBinding binding6 = getBinding();
        if (binding6 != null && (uicompTitleBarWhiteBgBinding = binding6.f11432IIiI) != null && (view = uicompTitleBarWhiteBgBinding.f12650) != null) {
            view.setVisibility(8);
        }
        String string = getString(R$string.by_continuing_you_agree, getString(R$string.terms), getString(R$string.privacy_policy));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.terms);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$string.privacy_policy);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        FragmentActivity activity = getActivity();
        FragmentFacebookGoogleLoginBinding binding7 = getBinding();
        LLL.Ilil(activity, binding7 != null ? binding7.f28536LLL : null, string, string2, string3, new View.OnClickListener() { // from class: com.novelah.page.login.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GoogleFacebook.initView$lambda$2(this.f8892ill, view2);
            }
        }, new View.OnClickListener() { // from class: com.novelah.page.login.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GoogleFacebook.initView$lambda$4(this.f8890ill, view2);
            }
        });
        FragmentFacebookGoogleLoginBinding binding8 = getBinding();
        if (binding8 != null && (linearLayout2 = binding8.f11438) != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.I丨L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GoogleFacebook.initView$lambda$6(this.f8893ill, view2);
                }
            });
        }
        FragmentFacebookGoogleLoginBinding binding9 = getBinding();
        if (binding9 != null && (linearLayout = binding9.f11433L11) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.l丨Li1LL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GoogleFacebook.initView$lambda$7(this.f8917ill, view2);
                }
            });
        }
        FragmentFacebookGoogleLoginBinding binding10 = getBinding();
        if (binding10 != null && (textView = binding10.f11437lliiI1) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.login.iI丨LLL1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GoogleFacebook.initView$lambda$8(this.f8916ill, view2);
                }
            });
        }
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.login.GoogleFacebook$initView$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                FragmentActivity activity2 = this.this$0.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            }
        });
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        App.Companion companion = App.INSTANCE;
        if (companion.isNewUser()) {
            companion.getFireBaseInstance().IL1Iii("fb_google_login_show", new Bundle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(GoogleFacebook googleFacebook, View view) {
        FragmentActivity activity = googleFacebook.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(GoogleFacebook googleFacebook, View view) {
        Intent intent;
        Context context = googleFacebook.getContext();
        if (context != null) {
            intent = H5Activity.INSTANCE.getIntent(context, "https://storymorph.pointsculture.com/copyright.html?");
        } else {
            intent = null;
        }
        safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(googleFacebook, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(GoogleFacebook googleFacebook, View view) {
        Intent intent;
        Context context = googleFacebook.getContext();
        if (context != null) {
            intent = H5Activity.INSTANCE.getIntent(context, "https://storymorph.pointsculture.com/privacy.html?");
        } else {
            intent = null;
        }
        safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(googleFacebook, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(GoogleFacebook googleFacebook, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            if (MMKVUtils.INSTANCE.getInt(SpKeyConstantKt.LOGIN_METHOD_SELECTION, 0) == 1) {
                FragmentActivity activity = googleFacebook.getActivity();
                if (activity != null) {
                    new IL1Iii.C0067IL1Iii(googleFacebook.getActivity()).ILil(new FacebookNotOpenDialog(activity)).show();
                    return;
                }
                return;
            }
            App.Companion companion = App.INSTANCE;
            companion.getFireBaseInstance().IL1Iii("Action", companion.getAnalyticsBundle("emaillogin_googlelogin"));
            if (companion.isNewUser()) {
                companion.getFireBaseInstance().IL1Iii("fb_login_click", new Bundle());
            }
            AbstractC3168lIII.m8544IL(googleFacebook.getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(GoogleFacebook googleFacebook, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        App.Companion companion = App.INSTANCE;
        companion.getFireBaseInstance().IL1Iii("Action", companion.getAnalyticsBundle("emaillogin_googlelogin"));
        if (companion.isNewUser()) {
            companion.getFireBaseInstance().IL1Iii("google_login_click", new Bundle());
        }
        AbstractC3168lIII.Ilil(googleFacebook.getContext(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(GoogleFacebook googleFacebook, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(googleFacebook, HomeMoreActivity.INSTANCE.getIntent(googleFacebook.getActivity(), EmailLoginFragment.class.getName()));
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC3168lIII.m8546lLi1LL();
        super.onDestroy();
    }
}
