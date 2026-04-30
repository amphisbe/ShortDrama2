package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.widget.ResizableImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ItemNativeAdBigImageBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12010I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ResizableImageView f12011IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12012ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ConstraintLayout f12013L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28671LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12014LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f12015iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final View f28672iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12016ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12017lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12018li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f12019;

    @NonNull
    public static ItemNativeAdBigImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNativeAdBigImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558736, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12016ill;
    }

    public ItemNativeAdBigImageBinding(LinearLayout linearLayout, TextView textView, ConstraintLayout constraintLayout, ImageView imageView, ResizableImageView resizableImageView, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.f12016ill = linearLayout;
        this.f12019 = textView;
        this.f12013L11 = constraintLayout;
        this.f12014LlIl = imageView;
        this.f12011IIiI = resizableImageView;
        this.f12017lliiI1 = linearLayout2;
        this.f28671LLL = linearLayout3;
        this.f12015iI1iI = relativeLayout;
        this.f12010I1L11L = textView2;
        this.f12012ILLIi = textView3;
        this.f12018li11 = textView4;
        this.f28672iIilII1 = view;
    }

    @NonNull
    public static ItemNativeAdBigImageBinding bind(@NonNull View view) {
        int i = 2131361884;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131361884);
        if (textView != null) {
            i = 2131362430;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, 2131362430);
            if (constraintLayout != null) {
                i = 2131362450;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, 2131362450);
                if (imageView != null) {
                    i = 2131362458;
                    ResizableImageView resizableImageView = (ResizableImageView) ViewBindings.findChildViewById(view, 2131362458);
                    if (resizableImageView != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        i = 2131362811;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, 2131362811);
                        if (linearLayout2 != null) {
                            i = 2131363425;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, 2131363425);
                            if (relativeLayout != null) {
                                i = 2131364355;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131364355);
                                if (textView2 != null) {
                                    i = 2131364361;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, 2131364361);
                                    if (textView3 != null) {
                                        i = 2131364438;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, 2131364438);
                                        if (textView4 != null) {
                                            i = 2131364917;
                                            View viewFindChildViewById = ViewBindings.findChildViewById(view, 2131364917);
                                            if (viewFindChildViewById != null) {
                                                return new ItemNativeAdBigImageBinding(linearLayout, textView, constraintLayout, imageView, resizableImageView, linearLayout, linearLayout2, relativeLayout, textView2, textView3, textView4, viewFindChildViewById);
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
}
