package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class DialogVoteSubtitleLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RecyclerView f11269IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11270L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11271LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11272ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11273lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11274;

    @NonNull
    public static DialogVoteSubtitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogVoteSubtitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_vote_subtitle_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11272ill;
    }

    public DialogVoteSubtitleLayoutBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView) {
        this.f11272ill = linearLayout;
        this.f11274 = imageView;
        this.f11270L11 = imageView2;
        this.f11271LlIl = linearLayout2;
        this.f11269IIiI = recyclerView;
        this.f11273lliiI1 = textView;
    }

    @NonNull
    public static DialogVoteSubtitleLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_close_dialog;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
        if (imageView != null) {
            i = R$id.iv_select;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
            if (imageView2 != null) {
                i = R$id.ll_select;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_select);
                if (linearLayout != null) {
                    i = R$id.recycler_view;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recycler_view);
                    if (recyclerView != null) {
                        i = R$id.tv_vote_reward;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vote_reward);
                        if (textView != null) {
                            return new DialogVoteSubtitleLayoutBinding((LinearLayout) view, imageView, imageView2, linearLayout, recyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
