package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class DialogGrabGoWatchLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10824IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10825L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28433LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10826LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10827ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10828lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10829;

    public static DialogGrabGoWatchLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabGoWatchLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_go_watch_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabGoWatchLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabGoWatchLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabGoWatchLayoutBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.f10827ill = constraintLayout;
        this.f10829 = imageView;
        this.f10825L11 = textView;
        this.f10826LlIl = textView2;
        this.f10824IIiI = textView3;
        this.f10828lliiI1 = textView4;
        this.f28433LLL = textView5;
    }

    public static DialogGrabGoWatchLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabGoWatchLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_go_watch_layout, viewGroup, z, obj);
    }

    public static DialogGrabGoWatchLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabGoWatchLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_go_watch_layout);
    }

    public static DialogGrabGoWatchLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
