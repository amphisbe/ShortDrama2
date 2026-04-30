package com.example.mvvm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.example.mvvm.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ActivityDatabindingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final EditText f4719L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ProgressBar f4720LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Button f4721ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f4722;

    @NonNull
    public static ActivityDatabindingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityDatabindingBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityDatabindingBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_databinding, viewGroup, z, obj);
    }

    public static ActivityDatabindingBinding IL1Iii(View view, Object obj) {
        return (ActivityDatabindingBinding) ViewDataBinding.bind(obj, view, R$layout.activity_databinding);
    }

    public static ActivityDatabindingBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityDatabindingBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_databinding, null, false, obj);
    }

    @NonNull
    public static ActivityDatabindingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityDatabindingBinding(Object obj, View view, int i, Button button, EditText editText, EditText editText2, ProgressBar progressBar) {
        super(obj, view, i);
        this.f4721ill = button;
        this.f4722 = editText;
        this.f4719L11 = editText2;
        this.f4720LlIl = progressBar;
    }

    public static ActivityDatabindingBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
