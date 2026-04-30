package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class DialogShortListLandLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11211IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f11212L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final FrameLayout f11213LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11214ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11215;

    @NonNull
    public static DialogShortListLandLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogShortListLandLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_short_list_land_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11214ill;
    }

    public DialogShortListLandLayoutBinding(FrameLayout frameLayout, ImageView imageView, RecyclerView recyclerView, FrameLayout frameLayout2, TextView textView) {
        this.f11214ill = frameLayout;
        this.f11215 = imageView;
        this.f11212L11 = recyclerView;
        this.f11213LlIl = frameLayout2;
        this.f11211IIiI = textView;
    }

    @NonNull
    public static DialogShortListLandLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_down;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_down);
        if (imageView != null) {
            i = R$id.recycler_video;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recycler_video);
            if (recyclerView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = R$id.tv_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                if (textView != null) {
                    return new DialogShortListLandLayoutBinding(frameLayout, imageView, recyclerView, frameLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
