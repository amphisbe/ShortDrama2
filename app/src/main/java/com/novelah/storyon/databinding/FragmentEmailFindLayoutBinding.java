package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class FragmentEmailFindLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11354IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final View f11355L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f11356LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final EditText f11357ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f11358lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f11359;

    public static FragmentEmailFindLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmailFindLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_find_layout, null, false, obj);
    }

    @NonNull
    public static FragmentEmailFindLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentEmailFindLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentEmailFindLayoutBinding(Object obj, View view, int i, EditText editText, LinearLayout linearLayout, View view2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView) {
        super(obj, view, i);
        this.f11357ill = editText;
        this.f11359 = linearLayout;
        this.f11355L11 = view2;
        this.f11356LlIl = uicompTitleBarWhiteBgBinding;
        this.f11354IIiI = textView;
    }

    public static FragmentEmailFindLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEmailFindLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_find_layout, viewGroup, z, obj);
    }

    public static FragmentEmailFindLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentEmailFindLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_email_find_layout);
    }

    public static FragmentEmailFindLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
