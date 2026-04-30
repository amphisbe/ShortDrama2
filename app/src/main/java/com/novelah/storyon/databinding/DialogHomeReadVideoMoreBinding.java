package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class DialogHomeReadVideoMoreBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final View f10919IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10920L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10921LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10922ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final View f10923lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f10924;

    public static DialogHomeReadVideoMoreBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogHomeReadVideoMoreBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_home_read_video_more, null, false, obj);
    }

    @NonNull
    public static DialogHomeReadVideoMoreBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogHomeReadVideoMoreBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogHomeReadVideoMoreBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, TextView textView2, View view2, View view3) {
        super(obj, view, i);
        this.f10922ill = constraintLayout;
        this.f10924 = recyclerView;
        this.f10920L11 = textView;
        this.f10921LlIl = textView2;
        this.f10919IIiI = view2;
        this.f10923lliiI1 = view3;
    }

    public static DialogHomeReadVideoMoreBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogHomeReadVideoMoreBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_home_read_video_more, viewGroup, z, obj);
    }

    public static DialogHomeReadVideoMoreBinding IL1Iii(View view, Object obj) {
        return (DialogHomeReadVideoMoreBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_home_read_video_more);
    }

    public static DialogHomeReadVideoMoreBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
