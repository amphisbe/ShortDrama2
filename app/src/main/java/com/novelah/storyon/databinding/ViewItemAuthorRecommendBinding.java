package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.net.response.GetFindRecommendAuthorListResp;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ViewItemAuthorRecommendBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12912I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12913IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12914ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12915L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28847LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12916LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12917iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public GetFindRecommendAuthorListResp.AuthorBean f28848iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12918ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12919lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final View f12920li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12921;

    public static ViewItemAuthorRecommendBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewItemAuthorRecommendBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_item_author_recommend, null, false, obj);
    }

    @NonNull
    public static ViewItemAuthorRecommendBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewItemAuthorRecommendBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewItemAuthorRecommendBinding(Object obj, View view, int i, ExposureLayout exposureLayout, ImageView imageView, RoundImageView roundImageView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view2) {
        super(obj, view, i);
        this.f12918ill = exposureLayout;
        this.f12921 = imageView;
        this.f12915L11 = roundImageView;
        this.f12916LlIl = relativeLayout;
        this.f12913IIiI = relativeLayout2;
        this.f12919lliiI1 = textView;
        this.f28847LLL = textView2;
        this.f12917iI1iI = textView3;
        this.f12912I1L11L = textView4;
        this.f12914ILLIi = textView5;
        this.f12920li11 = view2;
    }

    public static ViewItemAuthorRecommendBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewItemAuthorRecommendBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_item_author_recommend, viewGroup, z, obj);
    }

    public static ViewItemAuthorRecommendBinding IL1Iii(View view, Object obj) {
        return (ViewItemAuthorRecommendBinding) ViewDataBinding.bind(obj, view, R$layout.view_item_author_recommend);
    }

    public static ViewItemAuthorRecommendBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
