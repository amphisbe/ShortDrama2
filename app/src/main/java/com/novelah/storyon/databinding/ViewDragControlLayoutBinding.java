package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.floatVideoAward.FloatVideoAwardView;
import com.novelah.widget.videodragview.VideoDragView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewDragControlLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FloatVideoAwardView f12786L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final VideoDragView f12787LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12788ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f12789;

    @NonNull
    public static ViewDragControlLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewDragControlLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_drag_control_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12788ill;
    }

    public ViewDragControlLayoutBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, FloatVideoAwardView floatVideoAwardView, VideoDragView videoDragView) {
        this.f12788ill = relativeLayout;
        this.f12789 = frameLayout;
        this.f12786L11 = floatVideoAwardView;
        this.f12787LlIl = videoDragView;
    }

    @NonNull
    public static ViewDragControlLayoutBinding bind(@NonNull View view) {
        int i = R$id.fl_bottom;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R$id.fl_bottom);
        if (frameLayout != null) {
            i = R$id.floatVideoAwardView;
            FloatVideoAwardView floatVideoAwardView = (FloatVideoAwardView) ViewBindings.findChildViewById(view, R$id.floatVideoAwardView);
            if (floatVideoAwardView != null) {
                i = R$id.video_drag_View;
                VideoDragView videoDragView = (VideoDragView) ViewBindings.findChildViewById(view, R$id.video_drag_View);
                if (videoDragView != null) {
                    return new ViewDragControlLayoutBinding((RelativeLayout) view, frameLayout, floatVideoAwardView, videoDragView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
