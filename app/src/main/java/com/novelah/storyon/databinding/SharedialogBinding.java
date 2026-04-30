package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.tickseekbar.TickSeekBar;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class SharedialogBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TickSeekBar f12627IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12628L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f12629LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12630ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12631lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12632;

    @NonNull
    public static SharedialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SharedialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.sharedialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12630ill;
    }

    public SharedialogBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, TickSeekBar tickSeekBar, TextView textView) {
        this.f12630ill = linearLayout;
        this.f12632 = linearLayout2;
        this.f12628L11 = linearLayout3;
        this.f12629LlIl = recyclerView;
        this.f12627IIiI = tickSeekBar;
        this.f12631lliiI1 = textView;
    }

    @NonNull
    public static SharedialogBinding bind(@NonNull View view) {
        int i = R$id.ll_close;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_close);
        if (linearLayout != null) {
            i = R$id.ll_textsize_set;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_textsize_set);
            if (linearLayout2 != null) {
                i = R$id.rec_share_dialog;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rec_share_dialog);
                if (recyclerView != null) {
                    i = R$id.tsb_text_seting;
                    TickSeekBar tickSeekBar = (TickSeekBar) ViewBindings.findChildViewById(view, R$id.tsb_text_seting);
                    if (tickSeekBar != null) {
                        i = R$id.tv_cancle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancle);
                        if (textView != null) {
                            return new SharedialogBinding((LinearLayout) view, linearLayout, linearLayout2, recyclerView, tickSeekBar, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
