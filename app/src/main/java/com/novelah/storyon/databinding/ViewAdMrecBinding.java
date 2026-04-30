package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.read.BookView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewAdMrecBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12697IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final BookView f12698L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12699LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12700ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12701;

    @NonNull
    public static ViewAdMrecBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdMrecBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_ad_mrec, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12700ill;
    }

    public ViewAdMrecBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, BookView bookView, RelativeLayout relativeLayout2, TextView textView) {
        this.f12700ill = relativeLayout;
        this.f12701 = linearLayout;
        this.f12698L11 = bookView;
        this.f12699LlIl = relativeLayout2;
        this.f12697IIiI = textView;
    }

    @NonNull
    public static ViewAdMrecBinding bind(@NonNull View view) {
        int i = R$id.adContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.adContainer);
        if (linearLayout != null) {
            i = R$id.bookView;
            BookView bookView = (BookView) ViewBindings.findChildViewById(view, R$id.bookView);
            if (bookView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_tips;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
                if (textView != null) {
                    return new ViewAdMrecBinding(relativeLayout, linearLayout, bookView, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
