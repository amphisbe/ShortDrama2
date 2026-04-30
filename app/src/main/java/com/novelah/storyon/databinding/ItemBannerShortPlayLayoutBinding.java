package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.video.adapter.SampleCoverVideo;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemBannerShortPlayLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ConstraintLayout f11640IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11641L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final SampleCoverVideo f28581LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final CardView f11642LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f11643iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f11644ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final FrameLayout f11645lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11646;

    @NonNull
    public static ItemBannerShortPlayLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBannerShortPlayLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_banner_short_play_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f11644ill;
    }

    public ItemBannerShortPlayLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, RelativeLayout relativeLayout, CardView cardView, ConstraintLayout constraintLayout2, FrameLayout frameLayout, SampleCoverVideo sampleCoverVideo, View view) {
        this.f11644ill = constraintLayout;
        this.f11646 = imageView;
        this.f11641L11 = relativeLayout;
        this.f11642LlIl = cardView;
        this.f11640IIiI = constraintLayout2;
        this.f11645lliiI1 = frameLayout;
        this.f28581LLL = sampleCoverVideo;
        this.f11643iI1iI = view;
    }

    @NonNull
    public static ItemBannerShortPlayLayoutBinding bind(@NonNull View view) {
        int i = R$id.banner_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.banner_image);
        if (imageView != null) {
            i = R$id.card_image;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.card_image);
            if (relativeLayout != null) {
                i = R$id.card_short;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, R$id.card_short);
                if (cardView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R$id.fl_short;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R$id.fl_short);
                    if (frameLayout != null) {
                        i = R$id.video_item_player;
                        SampleCoverVideo sampleCoverVideo = (SampleCoverVideo) ViewBindings.findChildViewById(view, R$id.video_item_player);
                        if (sampleCoverVideo != null) {
                            i = R$id.view_root;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view_root);
                            if (viewFindChildViewById != null) {
                                return new ItemBannerShortPlayLayoutBinding(constraintLayout, imageView, relativeLayout, cardView, constraintLayout, frameLayout, sampleCoverVideo, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
