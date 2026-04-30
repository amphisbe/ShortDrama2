package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class FragmentInviteTaskLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ViewPager2 f11457L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f11458LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MagicIndicator f11459ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgHomeBinding f11460;

    public static FragmentInviteTaskLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentInviteTaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_invite_task_layout, null, false, obj);
    }

    @NonNull
    public static FragmentInviteTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentInviteTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentInviteTaskLayoutBinding(Object obj, View view, int i, MagicIndicator magicIndicator, UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f11459ill = magicIndicator;
        this.f11460 = uicompTitleBarWhiteBgHomeBinding;
        this.f11457L11 = viewPager2;
    }

    public static FragmentInviteTaskLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentInviteTaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_invite_task_layout, viewGroup, z, obj);
    }

    public static FragmentInviteTaskLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentInviteTaskLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_invite_task_layout);
    }

    public static FragmentInviteTaskLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
