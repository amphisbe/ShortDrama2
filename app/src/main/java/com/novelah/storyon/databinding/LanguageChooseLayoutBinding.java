package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LanguageChooseLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RecyclerView f12487ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12488;

    public static LanguageChooseLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (LanguageChooseLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.language_choose_layout, null, false, obj);
    }

    @NonNull
    public static LanguageChooseLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LanguageChooseLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public LanguageChooseLayoutBinding(Object obj, View view, int i, RecyclerView recyclerView, LinearLayout linearLayout) {
        super(obj, view, i);
        this.f12487ill = recyclerView;
        this.f12488 = linearLayout;
    }

    public static LanguageChooseLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LanguageChooseLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.language_choose_layout, viewGroup, z, obj);
    }

    public static LanguageChooseLayoutBinding IL1Iii(View view, Object obj) {
        return (LanguageChooseLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.language_choose_layout);
    }

    public static LanguageChooseLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
