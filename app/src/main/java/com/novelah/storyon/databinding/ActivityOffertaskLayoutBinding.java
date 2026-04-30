package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ActivityOffertaskLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ViewPager2 f10371IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f10372L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final View f10373LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MagicIndicator f10374ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f10375lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f10376;

    public static ActivityOffertaskLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityOffertaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_offertask_layout, null, false, obj);
    }

    @NonNull
    public static ActivityOffertaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityOffertaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityOffertaskLayoutBinding(Object obj, View view, int i, MagicIndicator magicIndicator, RelativeLayout relativeLayout, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, View view2, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f10374ill = magicIndicator;
        this.f10376 = relativeLayout;
        this.f10372L11 = uicompTitleBarWhiteBgBinding;
        this.f10373LlIl = view2;
        this.f10371IIiI = viewPager2;
    }

    public static ActivityOffertaskLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityOffertaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_offertask_layout, viewGroup, z, obj);
    }

    public static ActivityOffertaskLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityOffertaskLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_offertask_layout);
    }

    public static ActivityOffertaskLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
