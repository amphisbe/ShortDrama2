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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.page.video.FullscreenLandscapeVideo;
import com.novelah.storyon.R$layout;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ItemHomeVideoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final ExpandTextView f28624I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final ConstraintLayout f11892I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11893IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f11894ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f11895I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FullscreenLandscapeVideo f11896L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final View f28625L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11897LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28626LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11898LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f11899LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final StateLayout f28627i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28628iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11900iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RelativeLayout f28629iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f11901iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final View f11902iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final RecyclerView f11903ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11904ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final View f28630lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f11905lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LinearLayout f11906li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f11907i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f11908;

    public static ItemHomeVideoBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemHomeVideoBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_video, null, false, obj);
    }

    @NonNull
    public static ItemHomeVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemHomeVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemHomeVideoBinding(Object obj, View view, int i, FrameLayout frameLayout, FrameLayout frameLayout2, FullscreenLandscapeVideo fullscreenLandscapeVideo, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, ConstraintLayout constraintLayout, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout, StateLayout stateLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2, TextView textView5, ExpandTextView expandTextView, TextView textView6, View view3, View view4) {
        super(obj, view, i);
        this.f11904ill = frameLayout;
        this.f11908 = frameLayout2;
        this.f11896L11 = fullscreenLandscapeVideo;
        this.f11898LlIl = imageView;
        this.f11893IIiI = imageView2;
        this.f11905lliiI1 = imageView3;
        this.f28626LLL = linearLayout;
        this.f11900iI1iI = linearLayout2;
        this.f11892I1L11L = constraintLayout;
        this.f11894ILLIi = linearLayout3;
        this.f11906li11 = linearLayout4;
        this.f28629iIilII1 = relativeLayout;
        this.f28627i1 = stateLayout;
        this.f11903ili11 = recyclerView;
        this.f11897LIl = textView;
        this.f28628iI = textView2;
        this.f11899LlLiLL = textView3;
        this.f11895I = textView4;
        this.f11902iiIIi11 = view2;
        this.f11901iILilI = textView5;
        this.f28624I1 = expandTextView;
        this.f11907i11i = textView6;
        this.f28625L1iI1 = view3;
        this.f28630lL = view4;
    }

    public static ItemHomeVideoBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemHomeVideoBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_video, viewGroup, z, obj);
    }

    public static ItemHomeVideoBinding IL1Iii(View view, Object obj) {
        return (ItemHomeVideoBinding) ViewDataBinding.bind(obj, view, R$layout.item_home_video);
    }

    public static ItemHomeVideoBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
