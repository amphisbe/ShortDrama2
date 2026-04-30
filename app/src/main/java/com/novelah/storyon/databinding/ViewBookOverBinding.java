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
import com.novelah.page.read.view.BookOverRecommend;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewBookOverBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final View f12759I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12760IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final View f12761ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ExposureLayout f12762L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28809LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12763LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12764iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12765ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12766lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final BookOverRecommend f12767;

    @NonNull
    public static ViewBookOverBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewBookOverBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_book_over, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12765ill;
    }

    public ViewBookOverBinding(ExposureLayout exposureLayout, BookOverRecommend bookOverRecommend, ExposureLayout exposureLayout2, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, View view, View view2) {
        this.f12765ill = exposureLayout;
        this.f12767 = bookOverRecommend;
        this.f12762L11 = exposureLayout2;
        this.f12763LlIl = imageView;
        this.f12760IIiI = linearLayout;
        this.f12766lliiI1 = textView;
        this.f28809LLL = textView2;
        this.f12764iI1iI = textView3;
        this.f12759I1L11L = view;
        this.f12761ILLIi = view2;
    }

    @NonNull
    public static ViewBookOverBinding bind(@NonNull View view) {
        int i = R$id.bookOverRecommend;
        BookOverRecommend bookOverRecommend = (BookOverRecommend) ViewBindings.findChildViewById(view, R$id.bookOverRecommend);
        if (bookOverRecommend != null) {
            ExposureLayout exposureLayout = (ExposureLayout) view;
            i = R$id.iv_end;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_end);
            if (imageView != null) {
                i = R$id.rl;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.rl);
                if (linearLayout != null) {
                    i = R$id.tv_more_book;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_more_book);
                    if (textView != null) {
                        i = R$id.tv_over;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_over);
                        if (textView2 != null) {
                            i = R$id.tv_recommend_for_u;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_recommend_for_u);
                            if (textView3 != null) {
                                i = R$id.v_left_line;
                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_left_line);
                                if (viewFindChildViewById != null) {
                                    i = R$id.v_right_line;
                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.v_right_line);
                                    if (viewFindChildViewById2 != null) {
                                        return new ViewBookOverBinding(exposureLayout, bookOverRecommend, exposureLayout, imageView, linearLayout, textView, textView2, textView3, viewFindChildViewById, viewFindChildViewById2);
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
}
