package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class SimpleRedDotBadgeLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f12633ill;

    @NonNull
    public static SimpleRedDotBadgeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SimpleRedDotBadgeLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new SimpleRedDotBadgeLayoutBinding((ImageView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static SimpleRedDotBadgeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.simple_red_dot_badge_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ImageView getRoot() {
        return this.f12633ill;
    }

    public SimpleRedDotBadgeLayoutBinding(ImageView imageView) {
        this.f12633ill = imageView;
    }
}
