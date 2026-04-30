package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.read.BookView;
import com.novelah.page.read.view.HorizontalAdVideoView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ViewAdVideoHorizonBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final BookView f12725L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12726LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12727ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final HorizontalAdVideoView f12728;

    @NonNull
    public static ViewAdVideoHorizonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdVideoHorizonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_ad_video_horizon, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12727ill;
    }

    public ViewAdVideoHorizonBinding(RelativeLayout relativeLayout, HorizontalAdVideoView horizontalAdVideoView, BookView bookView, RelativeLayout relativeLayout2) {
        this.f12727ill = relativeLayout;
        this.f12728 = horizontalAdVideoView;
        this.f12725L11 = bookView;
        this.f12726LlIl = relativeLayout2;
    }

    @NonNull
    public static ViewAdVideoHorizonBinding bind(@NonNull View view) {
        int i = R$id.adVideoView;
        HorizontalAdVideoView horizontalAdVideoView = (HorizontalAdVideoView) ViewBindings.findChildViewById(view, R$id.adVideoView);
        if (horizontalAdVideoView != null) {
            i = R$id.bookView;
            BookView bookView = (BookView) ViewBindings.findChildViewById(view, R$id.bookView);
            if (bookView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                return new ViewAdVideoHorizonBinding(relativeLayout, horizontalAdVideoView, bookView, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
