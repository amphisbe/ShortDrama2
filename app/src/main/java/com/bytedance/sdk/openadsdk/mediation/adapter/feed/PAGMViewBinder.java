package com.bytedance.sdk.openadsdk.mediation.adapter.feed;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PAGMViewBinder {
    private final View Czi;
    private final View Ofk;
    private final View ax;
    private final View cHk;

    @NonNull
    public final Map<String, View> extras;
    private final ViewGroup gb;
    private final View gq;
    private final View jK;
    private final View pFY;

    public static class Builder {
        protected View Czi;

        @NonNull
        protected Map<String, View> Ofk;
        protected View ax;
        protected View cHk;
        protected ViewGroup gb;
        protected View gq;
        private View id;
        protected View jK;
        protected View pFY;

        @NonNull
        public Builder addExtra(String str, View view) {
            this.Ofk.put(str, view);
            return this;
        }

        @NonNull
        public Builder addExtras(Map<String, View> map) {
            this.Ofk = new HashMap(map);
            return this;
        }

        @NonNull
        public PAGMViewBinder build() {
            return new PAGMViewBinder(this);
        }

        @NonNull
        public Builder callToActionId(View view) {
            this.gq = view;
            return this;
        }

        @NonNull
        public Builder descriptionTextId(View view) {
            this.ax = view;
            return this;
        }

        public Builder dislikeViewId(View view) {
            this.id = view;
            return this;
        }

        @NonNull
        public Builder iconImageId(View view) {
            this.jK = view;
            return this;
        }

        @NonNull
        public Builder logoLayoutId(View view) {
            this.Czi = view;
            return this;
        }

        @NonNull
        public Builder mediaViewIdId(View view) {
            this.cHk = view;
            return this;
        }

        @NonNull
        public Builder titleId(View view) {
            this.pFY = view;
            return this;
        }

        public Builder(@NonNull ViewGroup viewGroup) {
            this.Ofk = Collections.EMPTY_MAP;
            this.gb = viewGroup;
            this.Ofk = new HashMap();
        }
    }

    public View getCallToActionButtonView() {
        return this.gq;
    }

    public ViewGroup getContainerViewGroup() {
        return this.gb;
    }

    public View getDescriptionTextView() {
        return this.ax;
    }

    public View getDislikeView() {
        return this.Ofk;
    }

    @NonNull
    public Map<String, View> getExtras() {
        return this.extras;
    }

    public View getIconImageView() {
        return this.jK;
    }

    public View getLogoLayout() {
        return this.Czi;
    }

    public View getMediaContentViewGroup() {
        return this.cHk;
    }

    public View getTitleTextView() {
        return this.pFY;
    }

    public PAGMViewBinder(@NonNull Builder builder) {
        this.gb = builder.gb;
        this.pFY = builder.pFY;
        this.ax = builder.ax;
        this.gq = builder.gq;
        this.jK = builder.jK;
        this.cHk = builder.cHk;
        this.extras = builder.Ofk;
        this.Czi = builder.Czi;
        this.Ofk = builder.id;
    }
}
