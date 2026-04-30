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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ItemNewListMainGuessBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12058I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12059IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12060ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12061L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TagView f28681LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12062LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28682i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12063iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28683iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12064ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12065lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12066li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12067;

    @NonNull
    public static ItemNewListMainGuessBinding bind(@NonNull View view) {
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
                                                    return new ItemNewListMainGuessBinding(exposureLayout, exposureLayout, roundImageView, linearLayout, linearLayout2, linearLayout3, tagView, textView, textView2, textView3, textView4, textView5, textView6);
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
    public static ItemNewListMainGuessBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNewListMainGuessBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_new_list_main_guess, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12064ill;
    }

    public ItemNewListMainGuessBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TagView tagView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.f12064ill = exposureLayout;
        this.f12067 = exposureLayout2;
        this.f12061L11 = roundImageView;
        this.f12062LlIl = linearLayout;
        this.f12059IIiI = linearLayout2;
        this.f12065lliiI1 = linearLayout3;
        this.f28681LLL = tagView;
        this.f12063iI1iI = textView;
        this.f12058I1L11L = textView2;
        this.f12060ILLIi = textView3;
        this.f12066li11 = textView4;
        this.f28683iIilII1 = textView5;
        this.f28682i1 = textView6;
    }
}
