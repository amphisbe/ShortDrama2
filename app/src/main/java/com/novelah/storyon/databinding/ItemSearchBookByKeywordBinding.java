package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ItemSearchBookByKeywordBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12166I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TagView f12167IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12168ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12169L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28704LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12170LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ShortVideoPlay f28705i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12171iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28706iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RoundImageView f12172ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12173lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12174li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12175;

    public static ItemSearchBookByKeywordBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemSearchBookByKeywordBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_search_book_by_keyword, null, false, obj);
    }

    @NonNull
    public static ItemSearchBookByKeywordBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchBookByKeywordBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemSearchBookByKeywordBinding(Object obj, View view, int i, RoundImageView roundImageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TagView tagView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i);
        this.f12172ill = roundImageView;
        this.f12175 = linearLayout;
        this.f12169L11 = linearLayout2;
        this.f12170LlIl = linearLayout3;
        this.f12167IIiI = tagView;
        this.f12173lliiI1 = textView;
        this.f28704LLL = textView2;
        this.f12171iI1iI = textView3;
        this.f12166I1L11L = textView4;
        this.f12168ILLIi = textView5;
        this.f12174li11 = textView6;
        this.f28706iIilII1 = textView7;
    }

    public static ItemSearchBookByKeywordBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemSearchBookByKeywordBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_search_book_by_keyword, viewGroup, z, obj);
    }

    public static ItemSearchBookByKeywordBinding IL1Iii(View view, Object obj) {
        return (ItemSearchBookByKeywordBinding) ViewDataBinding.bind(obj, view, R$layout.item_search_book_by_keyword);
    }

    public static ItemSearchBookByKeywordBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
