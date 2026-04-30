package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ListItemChaperBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f12525L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final View f12526LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12527ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12528;

    @NonNull
    public static ListItemChaperBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ListItemChaperBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.list_item_chaper, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12527ill;
    }

    public ListItemChaperBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, View view) {
        this.f12527ill = relativeLayout;
        this.f12528 = imageView;
        this.f12525L11 = textView;
        this.f12526LlIl = view;
    }

    @NonNull
    public static ListItemChaperBinding bind(@NonNull View view) {
        int i = R$id.iv_lock;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_lock);
        if (imageView != null) {
            i = R$id.tv_chaptername;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_chaptername);
            if (textView != null) {
                i = R$id.v_line_book;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_line_book);
                if (viewFindChildViewById != null) {
                    return new ListItemChaperBinding((RelativeLayout) view, imageView, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
