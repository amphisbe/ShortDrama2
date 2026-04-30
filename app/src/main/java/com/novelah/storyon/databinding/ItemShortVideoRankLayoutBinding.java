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
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemShortVideoRankLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12250I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12251IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12252ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12253L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28712LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RoundImageView f12254LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28713i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12255iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28714iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12256ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12257ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12258lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12259li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12260;

    @NonNull
    public static ItemShortVideoRankLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortVideoRankLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_video_cover1;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_video_cover1);
        if (roundImageView != null) {
            i = R$id.iv_video_cover2;
            RoundImageView roundImageView2 = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_video_cover2);
            if (roundImageView2 != null) {
                i = R$id.iv_video_cover3;
                RoundImageView roundImageView3 = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_video_cover3);
                if (roundImageView3 != null) {
                    i = R$id.ll_video;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_video);
                    if (linearLayout != null) {
                        i = R$id.ll_video2;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_video2);
                        if (linearLayout2 != null) {
                            i = R$id.ll_video3;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_video3);
                            if (linearLayout3 != null) {
                                i = R$id.tv_name;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_name);
                                if (textView != null) {
                                    i = R$id.tv_name2;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_name2);
                                    if (textView2 != null) {
                                        i = R$id.tv_name3;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_name3);
                                        if (textView3 != null) {
                                            i = R$id.tv_tag;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tag);
                                            if (textView4 != null) {
                                                i = R$id.tv_tag2;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tag2);
                                                if (textView5 != null) {
                                                    i = R$id.tv_tag3;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tag3);
                                                    if (textView6 != null) {
                                                        i = R$id.tv_view_more;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_view_more);
                                                        if (textView7 != null) {
                                                            return new ItemShortVideoRankLayoutBinding((RelativeLayout) view, roundImageView, roundImageView2, roundImageView3, linearLayout, linearLayout2, linearLayout3, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemShortVideoRankLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_short_video_rank_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12257ill;
    }

    public ItemShortVideoRankLayoutBinding(RelativeLayout relativeLayout, RoundImageView roundImageView, RoundImageView roundImageView2, RoundImageView roundImageView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.f12257ill = relativeLayout;
        this.f12260 = roundImageView;
        this.f12253L11 = roundImageView2;
        this.f12254LlIl = roundImageView3;
        this.f12251IIiI = linearLayout;
        this.f12258lliiI1 = linearLayout2;
        this.f28712LLL = linearLayout3;
        this.f12255iI1iI = textView;
        this.f12250I1L11L = textView2;
        this.f12252ILLIi = textView3;
        this.f12259li11 = textView4;
        this.f28714iIilII1 = textView5;
        this.f28713i1 = textView6;
        this.f12256ili11 = textView7;
    }
}
