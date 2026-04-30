package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class FacebookLoginActivityLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f11300ill;

    public static FacebookLoginActivityLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FacebookLoginActivityLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.facebook_login_activity_layout, null, false, obj);
    }

    @NonNull
    public static FacebookLoginActivityLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FacebookLoginActivityLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FacebookLoginActivityLayoutBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static FacebookLoginActivityLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FacebookLoginActivityLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.facebook_login_activity_layout, viewGroup, z, obj);
    }

    public static FacebookLoginActivityLayoutBinding IL1Iii(View view, Object obj) {
        return (FacebookLoginActivityLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.facebook_login_activity_layout);
    }

    public static FacebookLoginActivityLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
