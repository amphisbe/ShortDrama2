package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class DialogGrabCheckInReviveLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10805IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10806L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28431LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10807LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f10808ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10809lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10810;

    public static DialogGrabCheckInReviveLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabCheckInReviveLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_check_in_revive_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabCheckInReviveLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabCheckInReviveLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabCheckInReviveLayoutBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f10808ill = imageView;
        this.f10810 = imageView2;
        this.f10806L11 = linearLayout;
        this.f10807LlIl = textView;
        this.f10805IIiI = textView2;
        this.f10809lliiI1 = textView3;
        this.f28431LLL = textView4;
    }

    public static DialogGrabCheckInReviveLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabCheckInReviveLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_check_in_revive_layout, viewGroup, z, obj);
    }

    public static DialogGrabCheckInReviveLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabCheckInReviveLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_check_in_revive_layout);
    }

    public static DialogGrabCheckInReviveLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
