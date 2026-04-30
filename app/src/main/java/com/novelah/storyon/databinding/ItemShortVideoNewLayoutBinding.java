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
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ItemShortVideoNewLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12235IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12236L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TagView f12237LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12238ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12239lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12240;

    @NonNull
    public static ItemShortVideoNewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortVideoNewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_short_video_new_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12238ill;
    }

    public ItemShortVideoNewLayoutBinding(LinearLayout linearLayout, RoundImageView roundImageView, LinearLayout linearLayout2, TagView tagView, TextView textView, TextView textView2) {
        this.f12238ill = linearLayout;
        this.f12240 = roundImageView;
        this.f12236L11 = linearLayout2;
        this.f12237LlIl = tagView;
        this.f12235IIiI = textView;
        this.f12239lliiI1 = textView2;
    }

    @NonNull
    public static ItemShortVideoNewLayoutBinding bind(@NonNull View view) {
        int i = R$id.bookpic_iv;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.bookpic_iv);
        if (roundImageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R$id.tagView;
            TagView tagView = (TagView) ViewBindings.findChildViewById(view, R$id.tagView);
            if (tagView != null) {
                i = R$id.tv_bookname;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                if (textView != null) {
                    i = R$id.tv_video_count;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_count);
                    if (textView2 != null) {
                        return new ItemShortVideoNewLayoutBinding(linearLayout, roundImageView, linearLayout, tagView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
