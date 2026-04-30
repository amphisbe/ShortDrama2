package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.ui.SubtitleView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.PLayErrorView;
import com.novelah.widget.PlayLoadingView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class VideoLayoutCoverBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final PlayLoadingView f12671I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12672IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ImageView f12673ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final ImageView f12674I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12675L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final SubtitleView f12676LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28801LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ProgressBar f12677LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final RelativeLayout f12678LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final PLayErrorView f28802i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final FrameLayout f28803iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f12679iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final ImageView f28804iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f12680iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f12681iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final View f12682ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12683ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f12684lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final SeekBar f12685li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12686;

    @NonNull
    public static VideoLayoutCoverBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VideoLayoutCoverBinding bind(@NonNull View view) {
        int i = R$id.back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.back);
        if (imageView != null) {
            i = 2131361964;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, 2131361964);
            if (imageView2 != null) {
                i = R$id.bottom_progressbar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R$id.bottom_progressbar);
                if (progressBar != null) {
                    i = R$id.current;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.current);
                    if (textView != null) {
                        i = R$id.fullscreen;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.fullscreen);
                        if (imageView3 != null) {
                            i = R$id.layout_bottom;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.layout_bottom);
                            if (linearLayout != null) {
                                i = R$id.layout_top;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.layout_top);
                                if (linearLayout2 != null) {
                                    i = 2131362872;
                                    PlayLoadingView playLoadingView = (PlayLoadingView) ViewBindings.findChildViewById(view, 2131362872);
                                    if (playLoadingView != null) {
                                        i = R$id.lock_screen;
                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R$id.lock_screen);
                                        if (imageView4 != null) {
                                            i = R$id.progress;
                                            SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, R$id.progress);
                                            if (seekBar != null) {
                                                i = R$id.small_close;
                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R$id.small_close);
                                                if (imageView5 != null) {
                                                    i = 2131364095;
                                                    PLayErrorView pLayErrorView = (PLayErrorView) ViewBindings.findChildViewById(view, 2131364095);
                                                    if (pLayErrorView != null) {
                                                        i = R$id.start_View;
                                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.start_View);
                                                        if (viewFindChildViewById != null) {
                                                            i = R$id.sub_title_view;
                                                            SubtitleView subtitleView = (SubtitleView) ViewBindings.findChildViewById(view, R$id.sub_title_view);
                                                            if (subtitleView != null) {
                                                                i = R$id.surface_container;
                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R$id.surface_container);
                                                                if (frameLayout != null) {
                                                                    i = R$id.thumb;
                                                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.thumb);
                                                                    if (relativeLayout != null) {
                                                                        i = R$id.thumbImage;
                                                                        ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, R$id.thumbImage);
                                                                        if (imageView6 != null) {
                                                                            i = 2131364277;
                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131364277);
                                                                            if (textView2 != null) {
                                                                                i = R$id.total;
                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.total);
                                                                                if (textView3 != null) {
                                                                                    return new VideoLayoutCoverBinding((RelativeLayout) view, imageView, imageView2, progressBar, textView, imageView3, linearLayout, linearLayout2, playLoadingView, imageView4, seekBar, imageView5, pLayErrorView, viewFindChildViewById, subtitleView, frameLayout, relativeLayout, imageView6, textView2, textView3);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static VideoLayoutCoverBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.video_layout_cover, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12683ill;
    }

    public VideoLayoutCoverBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ProgressBar progressBar, TextView textView, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, PlayLoadingView playLoadingView, ImageView imageView4, SeekBar seekBar, ImageView imageView5, PLayErrorView pLayErrorView, View view, SubtitleView subtitleView, FrameLayout frameLayout, RelativeLayout relativeLayout2, ImageView imageView6, TextView textView2, TextView textView3) {
        this.f12683ill = relativeLayout;
        this.f12686 = imageView;
        this.f12675L11 = imageView2;
        this.f12677LlIl = progressBar;
        this.f12672IIiI = textView;
        this.f12684lliiI1 = imageView3;
        this.f28801LLL = linearLayout;
        this.f12679iI1iI = linearLayout2;
        this.f12671I1L11L = playLoadingView;
        this.f12673ILLIi = imageView4;
        this.f12685li11 = seekBar;
        this.f28804iIilII1 = imageView5;
        this.f28802i1 = pLayErrorView;
        this.f12682ili11 = view;
        this.f12676LIl = subtitleView;
        this.f28803iI = frameLayout;
        this.f12678LlLiLL = relativeLayout2;
        this.f12674I = imageView6;
        this.f12681iiIIi11 = textView2;
        this.f12680iILilI = textView3;
    }
}
