package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.TagView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemBookOverRecommendBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TagView f11660I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11661IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11662ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11663L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11664LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28585LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11665LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28586i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final View f28587iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11666iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28588iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11667ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f11668ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11669lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11670li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f11671;

    @NonNull
    public static ItemBookOverRecommendBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBookOverRecommendBinding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_book;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
        if (imageView != null) {
            i = R$id.iv_exclusive;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_exclusive);
            if (imageView2 != null) {
                i = R$id.iv_person_icon;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_person_icon);
                if (imageView3 != null) {
                    i = R$id.ll_auther;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_auther);
                    if (linearLayout != null) {
                        i = R$id.ll_root;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_root);
                        if (linearLayout2 != null) {
                            i = R$id.ll_tag;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_tag);
                            if (linearLayout3 != null) {
                                i = R$id.tagView;
                                TagView tagView = (TagView) ViewBindings.findChildViewById(view, R$id.tagView);
                                if (tagView != null) {
                                    i = R$id.tv_bookauthor;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookauthor);
                                    if (textView != null) {
                                        i = R$id.tv_bookdesc;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookdesc);
                                        if (textView2 != null) {
                                            i = R$id.tv_bookname;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                                            if (textView3 != null) {
                                                i = R$id.tv_state_end;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_end);
                                                if (textView4 != null) {
                                                    i = R$id.tv_state_free;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_free);
                                                    if (textView5 != null) {
                                                        i = R$id.tv_state_serialization;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_serialization);
                                                        if (textView6 != null) {
                                                            i = R$id.v_half_transparent;
                                                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_half_transparent);
                                                            if (viewFindChildViewById != null) {
                                                                return new ItemBookOverRecommendBinding(exposureLayout, exposureLayout, imageView, imageView2, imageView3, linearLayout, linearLayout2, linearLayout3, tagView, textView, textView2, textView3, textView4, textView5, textView6, viewFindChildViewById);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBookOverRecommendBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_book_over_recommend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f11668ill;
    }

    public ItemBookOverRecommendBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TagView tagView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view) {
        this.f11668ill = exposureLayout;
        this.f11671 = exposureLayout2;
        this.f11663L11 = imageView;
        this.f11665LlIl = imageView2;
        this.f11661IIiI = imageView3;
        this.f11669lliiI1 = linearLayout;
        this.f28585LLL = linearLayout2;
        this.f11666iI1iI = linearLayout3;
        this.f11660I1L11L = tagView;
        this.f11662ILLIi = textView;
        this.f11670li11 = textView2;
        this.f28588iIilII1 = textView3;
        this.f28586i1 = textView4;
        this.f11667ili11 = textView5;
        this.f11664LIl = textView6;
        this.f28587iI = view;
    }
}
