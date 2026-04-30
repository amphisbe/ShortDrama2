package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class PAGViewBinder {
    public final View callToActionButtonView;
    public final ViewGroup containerViewGroup;
    public final View descriptionTextView;
    public final View dislikeView;

    @NonNull
    public final Map<String, View> extras;
    public final View iconImageView;
    public final View logoViewGroup;
    public final View mediaContentViewGroup;
    public final View titleTextView;

    public static class Builder {
        protected View Czi;
        protected View Ofk;
        protected View ax;
        protected View cHk;
        protected ViewGroup gb;
        protected View gq;

        @NonNull
        protected Map<String, View> id;
        protected View jK;
        protected View pFY;

        @NonNull
        public Builder addExtra(String str, View view) {
            this.id.put(str, view);
            return this;
        }

        @NonNull
        public Builder addExtras(Map<String, View> map) {
            this.id = new HashMap(map);
            return this;
        }

        @NonNull
        public PAGViewBinder build() {
            return new PAGViewBinder(this);
        }

        @NonNull
        public Builder callToActionButtonView(Button button) {
            this.gq = button;
            return this;
        }

        @NonNull
        public Builder descriptionTextView(TextView textView) {
            this.ax = textView;
            return this;
        }

        @NonNull
        public Builder dislikeView(View view) {
            this.Ofk = view;
            return this;
        }

        @NonNull
        public Builder iconImageView(ImageView imageView) {
            this.jK = imageView;
            return this;
        }

        @NonNull
        public Builder logoViewGroup(ViewGroup viewGroup) {
            this.Czi = viewGroup;
            return this;
        }

        @NonNull
        public Builder mediaContentViewGroup(ViewGroup viewGroup) {
            this.cHk = viewGroup;
            return this;
        }

        @NonNull
        public Builder titleTextView(View view) {
            this.pFY = view;
            return this;
        }

        public Builder(@NonNull ViewGroup viewGroup) {
            this.id = Collections.EMPTY_MAP;
            this.gb = viewGroup;
            this.id = new HashMap();
        }
    }

    private PAGViewBinder(@NonNull Builder builder) {
        this.containerViewGroup = builder.gb;
        this.titleTextView = builder.pFY;
        this.descriptionTextView = builder.ax;
        this.callToActionButtonView = builder.gq;
        this.iconImageView = builder.jK;
        this.mediaContentViewGroup = builder.cHk;
        this.extras = builder.id;
        this.logoViewGroup = builder.Czi;
        this.dislikeView = builder.Ofk;
    }
}
