package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MaxHeightRelativeLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class FragmentErrorRewardedVoteLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public String f28529I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f11414I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11415IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f11416ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f11417I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FrameLayout f11418L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11419LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final MaxHeightRelativeLayout f28530LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final FrameLayout f11420LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f11421LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ImageView f28531i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28532iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11422iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final StateLayout f28533iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f11423iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f11424iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final ImageView f11425ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11426ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11427lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RecyclerView f11428li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f11429;

    public static FragmentErrorRewardedVoteLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentErrorRewardedVoteLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_error_rewarded_vote_layout, null, false, obj);
    }

    @NonNull
    public static FragmentErrorRewardedVoteLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentErrorRewardedVoteLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentErrorRewardedVoteLayoutBinding(Object obj, View view, int i, RelativeLayout relativeLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, LinearLayout linearLayout, LinearLayout linearLayout2, MaxHeightRelativeLayout maxHeightRelativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RecyclerView recyclerView, StateLayout stateLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i);
        this.f11426ill = relativeLayout;
        this.f11429 = frameLayout;
        this.f11418L11 = frameLayout2;
        this.f11420LlIl = frameLayout3;
        this.f11415IIiI = linearLayout;
        this.f11427lliiI1 = linearLayout2;
        this.f28530LLL = maxHeightRelativeLayout;
        this.f11422iI1iI = relativeLayout2;
        this.f11414I1L11L = relativeLayout3;
        this.f11416ILLIi = relativeLayout4;
        this.f11428li11 = recyclerView;
        this.f28533iIilII1 = stateLayout;
        this.f28531i1 = imageView;
        this.f11425ili11 = imageView2;
        this.f11419LIl = textView;
        this.f28532iI = textView2;
        this.f11421LlLiLL = textView3;
        this.f11417I = textView4;
        this.f11424iiIIi11 = textView5;
        this.f11423iILilI = textView6;
    }

    public static FragmentErrorRewardedVoteLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentErrorRewardedVoteLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_error_rewarded_vote_layout, viewGroup, z, obj);
    }

    public static FragmentErrorRewardedVoteLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentErrorRewardedVoteLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_error_rewarded_vote_layout);
    }

    public static FragmentErrorRewardedVoteLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
