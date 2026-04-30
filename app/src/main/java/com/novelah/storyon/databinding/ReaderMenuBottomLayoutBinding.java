package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ReaderMenuBottomLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12609IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12610L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28791LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12611LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12612ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12613lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12614;

    @NonNull
    public static ReaderMenuBottomLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ReaderMenuBottomLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reader_menu_bottom_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12612ill;
    }

    public ReaderMenuBottomLayoutBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4) {
        this.f12612ill = linearLayout;
        this.f12614 = imageView;
        this.f12610L11 = imageView2;
        this.f12611LlIl = imageView3;
        this.f12609IIiI = linearLayout2;
        this.f12613lliiI1 = linearLayout3;
        this.f28791LLL = linearLayout4;
    }

    @NonNull
    public static ReaderMenuBottomLayoutBinding bind(@NonNull View view) {
        int i = R$id.ivWgDpFront;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.ivWgDpFront);
        if (imageView != null) {
            i = R$id.ivWgDpLight;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.ivWgDpLight);
            if (imageView2 != null) {
                i = R$id.ivWgDpMenu;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.ivWgDpMenu);
                if (imageView3 != null) {
                    i = R$id.llWgDpFront;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.llWgDpFront);
                    if (linearLayout != null) {
                        i = R$id.llWgDpLight;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.llWgDpLight);
                        if (linearLayout2 != null) {
                            i = R$id.llWgDpMenu;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.llWgDpMenu);
                            if (linearLayout3 != null) {
                                return new ReaderMenuBottomLayoutBinding((LinearLayout) view, imageView, imageView2, imageView3, linearLayout, linearLayout2, linearLayout3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
