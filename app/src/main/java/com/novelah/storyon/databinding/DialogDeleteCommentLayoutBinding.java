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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogDeleteCommentLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10748IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10749L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final View f28428LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10750LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10751ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10752lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10753;

    @NonNull
    public static DialogDeleteCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogDeleteCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_delete_comment_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10751ill;
    }

    public DialogDeleteCommentLayoutBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2, View view) {
        this.f10751ill = linearLayout;
        this.f10753 = imageView;
        this.f10749L11 = linearLayout2;
        this.f10750LlIl = linearLayout3;
        this.f10748IIiI = textView;
        this.f10752lliiI1 = textView2;
        this.f28428LLL = view;
    }

    @NonNull
    public static DialogDeleteCommentLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_delete;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_delete);
        if (imageView != null) {
            i = R$id.ll_comment_delete;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_comment_delete);
            if (linearLayout != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                i = R$id.tv_cancel_dialog;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancel_dialog);
                if (textView != null) {
                    i = R$id.tv_delete;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_delete);
                    if (textView2 != null) {
                        i = R$id.v_line;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_line);
                        if (viewFindChildViewById != null) {
                            return new DialogDeleteCommentLayoutBinding(linearLayout2, imageView, linearLayout, linearLayout2, textView, textView2, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
