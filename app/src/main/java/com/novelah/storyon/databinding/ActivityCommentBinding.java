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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ActivityCommentBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10219IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10220L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ViewPager2 f28260LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final MagicIndicator f10221LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f10222iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final View f10223ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f10224lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f10225;

    public static ActivityCommentBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityCommentBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_comment, null, false, obj);
    }

    @NonNull
    public static ActivityCommentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityCommentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityCommentBinding(Object obj, View view, int i, View view2, FrameLayout frameLayout, LinearLayout linearLayout, MagicIndicator magicIndicator, LinearLayout linearLayout2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f10223ill = view2;
        this.f10225 = frameLayout;
        this.f10220L11 = linearLayout;
        this.f10221LlIl = magicIndicator;
        this.f10219IIiI = linearLayout2;
        this.f10224lliiI1 = uicompTitleBarWhiteBgBinding;
        this.f28260LLL = viewPager2;
    }

    public static ActivityCommentBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityCommentBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_comment, viewGroup, z, obj);
    }

    public static ActivityCommentBinding IL1Iii(View view, Object obj) {
        return (ActivityCommentBinding) ViewDataBinding.bind(obj, view, R$layout.activity_comment);
    }

    public static ActivityCommentBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
