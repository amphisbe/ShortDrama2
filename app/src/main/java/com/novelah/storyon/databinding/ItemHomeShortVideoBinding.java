package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ItemHomeShortVideoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f11873I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11874IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f11875ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f11876I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11877L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11878LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28619LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11879LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final ExpandTextView f11880LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28620i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28621iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ConstraintLayout f11881iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RecyclerView f28622iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final View f11882iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11883ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11884ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11885lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final StateLayout f11886li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f11887;

    public static ItemHomeShortVideoBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemHomeShortVideoBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_short_video, null, false, obj);
    }

    @NonNull
    public static ItemHomeShortVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemHomeShortVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemHomeShortVideoBinding(Object obj, View view, int i, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, ConstraintLayout constraintLayout, LinearLayout linearLayout3, LinearLayout linearLayout4, StateLayout stateLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, ExpandTextView expandTextView, TextView textView5, View view2) {
        super(obj, view, i);
        this.f11884ill = frameLayout;
        this.f11887 = frameLayout2;
        this.f11877L11 = imageView;
        this.f11879LlIl = imageView2;
        this.f11874IIiI = imageView3;
        this.f11885lliiI1 = linearLayout;
        this.f28619LLL = linearLayout2;
        this.f11881iI1iI = constraintLayout;
        this.f11873I1L11L = linearLayout3;
        this.f11875ILLIi = linearLayout4;
        this.f11886li11 = stateLayout;
        this.f28622iIilII1 = recyclerView;
        this.f28620i1 = textView;
        this.f11883ili11 = textView2;
        this.f11878LIl = textView3;
        this.f28621iI = textView4;
        this.f11880LlLiLL = expandTextView;
        this.f11876I = textView5;
        this.f11882iiIIi11 = view2;
    }

    public static ItemHomeShortVideoBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemHomeShortVideoBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_short_video, viewGroup, z, obj);
    }

    public static ItemHomeShortVideoBinding IL1Iii(View view, Object obj) {
        return (ItemHomeShortVideoBinding) ViewDataBinding.bind(obj, view, R$layout.item_home_short_video);
    }

    public static ItemHomeShortVideoBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
