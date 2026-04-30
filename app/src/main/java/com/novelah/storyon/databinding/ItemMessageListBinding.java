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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ItemMessageListBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11956I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11957IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11958ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11959L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28654LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11960LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11961iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28655iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11962ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11963lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11964li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f11965;

    @NonNull
    public static ItemMessageListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemMessageListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_message_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11962ill;
    }

    public ItemMessageListBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f11962ill = linearLayout;
        this.f11965 = linearLayout2;
        this.f11959L11 = imageView;
        this.f11960LlIl = imageView2;
        this.f11957IIiI = imageView3;
        this.f11963lliiI1 = linearLayout3;
        this.f28654LLL = linearLayout4;
        this.f11961iI1iI = textView;
        this.f11956I1L11L = textView2;
        this.f11958ILLIi = textView3;
        this.f11964li11 = textView4;
        this.f28655iIilII1 = textView5;
    }

    @NonNull
    public static ItemMessageListBinding bind(@NonNull View view) {
        int i = R$id.item_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.item_container);
        if (linearLayout != null) {
            i = R$id.iv_check_now;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_check_now);
            if (imageView != null) {
                i = R$id.iv_message_photo;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_message_photo);
                if (imageView2 != null) {
                    i = R$id.iv_newest;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_newest);
                    if (imageView3 != null) {
                        i = R$id.ll_cardView;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_cardView);
                        if (linearLayout2 != null) {
                            LinearLayout linearLayout3 = (LinearLayout) view;
                            i = R$id.tv_check_now;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_check_now);
                            if (textView != null) {
                                i = R$id.tv_content;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_content);
                                if (textView2 != null) {
                                    i = R$id.tv_message_time;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_message_time);
                                    if (textView3 != null) {
                                        i = R$id.tv_time;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_time);
                                        if (textView4 != null) {
                                            i = R$id.tv_title;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                            if (textView5 != null) {
                                                return new ItemMessageListBinding(linearLayout3, linearLayout, imageView, imageView2, imageView3, linearLayout2, linearLayout3, textView, textView2, textView3, textView4, textView5);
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
