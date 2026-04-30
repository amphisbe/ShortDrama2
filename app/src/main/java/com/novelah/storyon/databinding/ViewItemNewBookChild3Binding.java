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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ViewItemNewBookChild3Binding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12989I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TagView f12990IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12991ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12992L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28851LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12993LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12994iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12995ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12996lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12997;

    @NonNull
    public static ViewItemNewBookChild3Binding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_img;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_img);
        if (roundImageView != null) {
            i = R$id.ll_root;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_root);
            if (linearLayout != null) {
                i = R$id.tagView;
                TagView tagView = (TagView) ViewBindings.findChildViewById(view, R$id.tagView);
                if (tagView != null) {
                    i = R$id.tv_author;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author);
                    if (textView != null) {
                        i = R$id.tv_book_name;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_name);
                        if (textView2 != null) {
                            i = R$id.tv_state_end;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_end);
                            if (textView3 != null) {
                                i = R$id.tv_state_free;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_free);
                                if (textView4 != null) {
                                    i = R$id.tv_state_serialization;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_serialization);
                                    if (textView5 != null) {
                                        return new ViewItemNewBookChild3Binding(exposureLayout, exposureLayout, roundImageView, linearLayout, tagView, textView, textView2, textView3, textView4, textView5);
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
    public static ViewItemNewBookChild3Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewItemNewBookChild3Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_item_new_book_child3, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12995ill;
    }

    public ViewItemNewBookChild3Binding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, LinearLayout linearLayout, TagView tagView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f12995ill = exposureLayout;
        this.f12997 = exposureLayout2;
        this.f12992L11 = roundImageView;
        this.f12993LlIl = linearLayout;
        this.f12990IIiI = tagView;
        this.f12996lliiI1 = textView;
        this.f28851LLL = textView2;
        this.f12994iI1iI = textView3;
        this.f12989I1L11L = textView4;
        this.f12991ILLIi = textView5;
    }
}
