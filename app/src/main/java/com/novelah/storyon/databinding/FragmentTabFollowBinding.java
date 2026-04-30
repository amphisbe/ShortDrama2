package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$layout;
import com.ruite.ad.views.MaxHeightLinearLayout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class FragmentTabFollowBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final MaxHeightLinearLayout f11540I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11541IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f11542ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11543L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final MagicIndicator f28567LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11544LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f28568i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11545iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final ViewPager2 f28569iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11546ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11547lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11548li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11549;

    public static FragmentTabFollowBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentTabFollowBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_tab_follow, null, false, obj);
    }

    @NonNull
    public static FragmentTabFollowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentTabFollowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentTabFollowBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, LinearLayout linearLayout2, MagicIndicator magicIndicator, RelativeLayout relativeLayout, MaxHeightLinearLayout maxHeightLinearLayout, RelativeLayout relativeLayout2, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f11546ill = imageView;
        this.f11549 = imageView2;
        this.f11543L11 = imageView3;
        this.f11544LlIl = imageView4;
        this.f11541IIiI = linearLayout;
        this.f11547lliiI1 = linearLayout2;
        this.f28567LLL = magicIndicator;
        this.f11545iI1iI = relativeLayout;
        this.f11540I1L11L = maxHeightLinearLayout;
        this.f11542ILLIi = relativeLayout2;
        this.f11548li11 = textView;
        this.f28569iIilII1 = viewPager2;
    }

    public static FragmentTabFollowBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentTabFollowBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_tab_follow, viewGroup, z, obj);
    }

    public static FragmentTabFollowBinding IL1Iii(View view, Object obj) {
        return (FragmentTabFollowBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_tab_follow);
    }

    public static FragmentTabFollowBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
