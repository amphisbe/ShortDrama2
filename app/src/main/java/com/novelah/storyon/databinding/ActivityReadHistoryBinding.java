package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ActivityReadHistoryBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10406IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10407L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ViewPager2 f28323LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final MagicIndicator f10408LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f10409iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final View f10410ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f10411lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f10412;

    public static ActivityReadHistoryBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityReadHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_read_history, null, false, obj);
    }

    @NonNull
    public static ActivityReadHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityReadHistoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityReadHistoryBinding(Object obj, View view, int i, View view2, FrameLayout frameLayout, LinearLayout linearLayout, MagicIndicator magicIndicator, LinearLayout linearLayout2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f10410ill = view2;
        this.f10412 = frameLayout;
        this.f10407L11 = linearLayout;
        this.f10408LlIl = magicIndicator;
        this.f10406IIiI = linearLayout2;
        this.f10411lliiI1 = uicompTitleBarWhiteBgBinding;
        this.f28323LLL = viewPager2;
    }

    public static ActivityReadHistoryBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityReadHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_read_history, viewGroup, z, obj);
    }

    public static ActivityReadHistoryBinding IL1Iii(View view, Object obj) {
        return (ActivityReadHistoryBinding) ViewDataBinding.bind(obj, view, R$layout.activity_read_history);
    }

    public static ActivityReadHistoryBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
