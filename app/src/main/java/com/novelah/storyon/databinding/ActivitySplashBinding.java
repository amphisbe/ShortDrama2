package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.example.mvvm.widget.ResizableImageView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ActivitySplashBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f10502IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FrameLayout f10503L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10504LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ProgressBar f10505ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ResizableImageView f10506;

    public static ActivitySplashBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivitySplashBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_splash, null, false, obj);
    }

    @NonNull
    public static ActivitySplashBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivitySplashBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivitySplashBinding(Object obj, View view, int i, ProgressBar progressBar, ResizableImageView resizableImageView, FrameLayout frameLayout, TextView textView) {
        super(obj, view, i);
        this.f10505ill = progressBar;
        this.f10506 = resizableImageView;
        this.f10503L11 = frameLayout;
        this.f10504LlIl = textView;
    }

    public static ActivitySplashBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivitySplashBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_splash, viewGroup, z, obj);
    }

    public static ActivitySplashBinding IL1Iii(View view, Object obj) {
        return (ActivitySplashBinding) ViewDataBinding.bind(obj, view, R$layout.activity_splash);
    }

    public static ActivitySplashBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
