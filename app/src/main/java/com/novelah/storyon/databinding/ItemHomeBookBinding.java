package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.page.recommend.widget.CustomRelativeLayout;
import com.novelah.page.recommend.widget.VerticalScrollView;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.CollectView;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.LikeView;
import com.novelah.widget.MusicView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ItemHomeBookBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final ConstraintLayout f11854I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11855IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f11856ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ExposureLayout f11857L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28614LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final CircleImageView f11858LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final VerticalScrollView f28615i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ImageView f11859iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28616iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final MusicView f11860ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LikeView f11861ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final CollectView f11862lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11863li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CustomRelativeLayout f11864;

    public static ItemHomeBookBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemHomeBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_book, null, false, obj);
    }

    @NonNull
    public static ItemHomeBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemHomeBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemHomeBookBinding(Object obj, View view, int i, LikeView likeView, CustomRelativeLayout customRelativeLayout, ExposureLayout exposureLayout, CircleImageView circleImageView, ImageView imageView, CollectView collectView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2, VerticalScrollView verticalScrollView, MusicView musicView) {
        super(obj, view, i);
        this.f11861ill = likeView;
        this.f11864 = customRelativeLayout;
        this.f11857L11 = exposureLayout;
        this.f11858LlIl = circleImageView;
        this.f11855IIiI = imageView;
        this.f11862lliiI1 = collectView;
        this.f28614LLL = imageView2;
        this.f11859iI1iI = imageView3;
        this.f11854I1L11L = constraintLayout;
        this.f11856ILLIi = relativeLayout;
        this.f11863li11 = textView;
        this.f28616iIilII1 = textView2;
        this.f28615i1 = verticalScrollView;
        this.f11860ili11 = musicView;
    }

    public static ItemHomeBookBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemHomeBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_book, viewGroup, z, obj);
    }

    public static ItemHomeBookBinding IL1Iii(View view, Object obj) {
        return (ItemHomeBookBinding) ViewDataBinding.bind(obj, view, R$layout.item_home_book);
    }

    public static ItemHomeBookBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
