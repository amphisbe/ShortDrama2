package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagRankView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ItemShortVideoPlayLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12241I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12242IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12243ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12244L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28711LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12245LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12246iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f12247ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TagRankView f12248lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12249;

    @NonNull
    public static ItemShortVideoPlayLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortVideoPlayLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_short_video_play_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f12247ill;
    }

    public ItemShortVideoPlayLayoutBinding(FrameLayout frameLayout, RoundImageView roundImageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TagRankView tagRankView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f12247ill = frameLayout;
        this.f12249 = roundImageView;
        this.f12244L11 = linearLayout;
        this.f12245LlIl = linearLayout2;
        this.f12242IIiI = linearLayout3;
        this.f12248lliiI1 = tagRankView;
        this.f28711LLL = textView;
        this.f12246iI1iI = textView2;
        this.f12241I1L11L = textView3;
        this.f12243ILLIi = textView4;
    }

    @NonNull
    public static ItemShortVideoPlayLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_video_cover;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_video_cover);
        if (roundImageView != null) {
            i = R$id.ll_auther;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_auther);
            if (linearLayout != null) {
                i = R$id.ll_book_item;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_book_item);
                if (linearLayout2 != null) {
                    i = R$id.ll_tag;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_tag);
                    if (linearLayout3 != null) {
                        i = R$id.tagView;
                        TagRankView tagRankView = (TagRankView) ViewBindings.findChildViewById(view, R$id.tagView);
                        if (tagRankView != null) {
                            i = R$id.tv_bookauthor;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookauthor);
                            if (textView != null) {
                                i = R$id.tv_bookname;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                                if (textView2 != null) {
                                    i = R$id.tv_state_end;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_end);
                                    if (textView3 != null) {
                                        i = R$id.tv_state_serialization;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_serialization);
                                        if (textView4 != null) {
                                            return new ItemShortVideoPlayLayoutBinding((FrameLayout) view, roundImageView, linearLayout, linearLayout2, linearLayout3, tagRankView, textView, textView2, textView3, textView4);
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
