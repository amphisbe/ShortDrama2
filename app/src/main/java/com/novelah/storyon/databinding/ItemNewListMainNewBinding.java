package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ItemNewListMainNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12068I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12069IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12070ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12071L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TagView f28684LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12072LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28685i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12073iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28686iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12074ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12075lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12076li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12077;

    @NonNull
    public static ItemNewListMainNewBinding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_book;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
        if (roundImageView != null) {
            i = R$id.ll_auther;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_auther);
            if (linearLayout != null) {
                i = R$id.ll_book_item;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_book_item);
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
                                                    return new ItemNewListMainNewBinding(exposureLayout, exposureLayout, roundImageView, linearLayout, linearLayout2, linearLayout3, tagView, textView, textView2, textView3, textView4, textView5, textView6);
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
    public static ItemNewListMainNewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNewListMainNewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_new_list_main_new, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12074ill;
    }

    public ItemNewListMainNewBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TagView tagView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.f12074ill = exposureLayout;
        this.f12077 = exposureLayout2;
        this.f12071L11 = roundImageView;
        this.f12072LlIl = linearLayout;
        this.f12069IIiI = linearLayout2;
        this.f12075lliiI1 = linearLayout3;
        this.f28684LLL = tagView;
        this.f12073iI1iI = textView;
        this.f12068I1L11L = textView2;
        this.f12070ILLIi = textView3;
        this.f12076li11 = textView4;
        this.f28686iIilII1 = textView5;
        this.f28685i1 = textView6;
    }
}
