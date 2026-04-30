package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ItemVideoInfoTopLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12429I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RecyclerView f12430IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12431ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12432L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28762LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RoundImageView f12433LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ExpandTextView f28763i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12434iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28764iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final View f12435ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f12436ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12437lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12438li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ConstraintLayout f12439;

    @NonNull
    public static ItemVideoInfoTopLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemVideoInfoTopLayoutBinding bind(@NonNull View view) {
        int i = R$id.cl_novel;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R$id.cl_novel);
        if (constraintLayout != null) {
            i = R$id.riv_novel_cover;
            RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.riv_novel_cover);
            if (roundImageView != null) {
                i = R$id.riv_video_cover;
                RoundImageView roundImageView2 = (RoundImageView) ViewBindings.findChildViewById(view, R$id.riv_video_cover);
                if (roundImageView2 != null) {
                    i = R$id.tag_recyclerview;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.tag_recyclerview);
                    if (recyclerView != null) {
                        i = R$id.tv_go_read;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_go_read);
                        if (textView != null) {
                            i = R$id.tv_novel_tag;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_novel_tag);
                            if (textView2 != null) {
                                i = R$id.tv_novel_title;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_novel_title);
                                if (textView3 != null) {
                                    i = R$id.tv_video_introduction;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_introduction);
                                    if (textView4 != null) {
                                        i = R$id.tv_video_novel;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_novel);
                                        if (textView5 != null) {
                                            i = R$id.tv_video_num;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_num);
                                            if (textView6 != null) {
                                                i = R$id.tv_video_title;
                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_title);
                                                if (textView7 != null) {
                                                    i = R$id.video_intro;
                                                    ExpandTextView expandTextView = (ExpandTextView) ViewBindings.findChildViewById(view, R$id.video_intro);
                                                    if (expandTextView != null) {
                                                        i = R$id.view_line;
                                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view_line);
                                                        if (viewFindChildViewById != null) {
                                                            return new ItemVideoInfoTopLayoutBinding((ConstraintLayout) view, constraintLayout, roundImageView, roundImageView2, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, expandTextView, viewFindChildViewById);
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
    public static ItemVideoInfoTopLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_video_info_top_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f12436ill;
    }

    public ItemVideoInfoTopLayoutBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RoundImageView roundImageView, RoundImageView roundImageView2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ExpandTextView expandTextView, View view) {
        this.f12436ill = constraintLayout;
        this.f12439 = constraintLayout2;
        this.f12432L11 = roundImageView;
        this.f12433LlIl = roundImageView2;
        this.f12430IIiI = recyclerView;
        this.f12437lliiI1 = textView;
        this.f28762LLL = textView2;
        this.f12434iI1iI = textView3;
        this.f12429I1L11L = textView4;
        this.f12431ILLIi = textView5;
        this.f12438li11 = textView6;
        this.f28764iIilII1 = textView7;
        this.f28763i1 = expandTextView;
        this.f12435ili11 = view;
    }
}
