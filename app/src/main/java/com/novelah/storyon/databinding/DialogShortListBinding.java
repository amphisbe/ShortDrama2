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
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogShortListBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11201I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11202IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11203ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11204L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final MagicIndicator f28490LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11205LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ViewPager2 f28491i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11206iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28492iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11207ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11208lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11209li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f11210;

    @NonNull
    public static DialogShortListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogShortListBinding bind(@NonNull View view) {
        int i = R$id.iv_book;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
        if (roundImageView != null) {
            i = R$id.iv_down;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_down);
            if (imageView != null) {
                i = R$id.iv_follow;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_follow);
                if (imageView2 != null) {
                    i = R$id.ll_follow;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_follow);
                    if (linearLayout != null) {
                        i = R$id.ll_novel;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_novel);
                        if (linearLayout2 != null) {
                            i = R$id.magic_indicator;
                            MagicIndicator magicIndicator = (MagicIndicator) ViewBindings.findChildViewById(view, R$id.magic_indicator);
                            if (magicIndicator != null) {
                                LinearLayout linearLayout3 = (LinearLayout) view;
                                i = R$id.tv_episode;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_episode);
                                if (textView != null) {
                                    i = R$id.tv_follow;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_follow);
                                    if (textView2 != null) {
                                        i = R$id.tv_novel_title;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_novel_title);
                                        if (textView3 != null) {
                                            i = R$id.tv_title;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                            if (textView4 != null) {
                                                i = R$id.vp_video;
                                                ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, R$id.vp_video);
                                                if (viewPager2 != null) {
                                                    return new DialogShortListBinding(linearLayout3, roundImageView, imageView, imageView2, linearLayout, linearLayout2, magicIndicator, linearLayout3, textView, textView2, textView3, textView4, viewPager2);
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
    public static DialogShortListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_short_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11207ill;
    }

    public DialogShortListBinding(LinearLayout linearLayout, RoundImageView roundImageView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, LinearLayout linearLayout3, MagicIndicator magicIndicator, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, ViewPager2 viewPager2) {
        this.f11207ill = linearLayout;
        this.f11210 = roundImageView;
        this.f11204L11 = imageView;
        this.f11205LlIl = imageView2;
        this.f11202IIiI = linearLayout2;
        this.f11208lliiI1 = linearLayout3;
        this.f28490LLL = magicIndicator;
        this.f11206iI1iI = linearLayout4;
        this.f11201I1L11L = textView;
        this.f11203ILLIi = textView2;
        this.f11209li11 = textView3;
        this.f28492iIilII1 = textView4;
        this.f28491i1 = viewPager2;
    }
}
