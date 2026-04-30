package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ActivityLanguageSelectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10333L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f10334LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10335ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f10336;

    public static ActivityLanguageSelectBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityLanguageSelectBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_language_select, null, false, obj);
    }

    @NonNull
    public static ActivityLanguageSelectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityLanguageSelectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityLanguageSelectBinding(Object obj, View view, int i, LinearLayout linearLayout, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i);
        this.f10335ill = linearLayout;
        this.f10336 = recyclerView;
        this.f10333L11 = textView;
    }

    public static ActivityLanguageSelectBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityLanguageSelectBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_language_select, viewGroup, z, obj);
    }

    public static ActivityLanguageSelectBinding IL1Iii(View view, Object obj) {
        return (ActivityLanguageSelectBinding) ViewDataBinding.bind(obj, view, R$layout.activity_language_select);
    }

    public static ActivityLanguageSelectBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
