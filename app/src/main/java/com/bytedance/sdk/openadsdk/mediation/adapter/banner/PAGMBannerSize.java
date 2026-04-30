package com.bytedance.sdk.openadsdk.mediation.adapter.banner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PAGMBannerSize {
    private MappingModel ax;
    private int gb;
    private int pFY;

    public enum MappingModel {
        DEFAULT_PENETRATE,
        PRECISE,
        ADAPTIVE
    }

    public PAGMBannerSize(int i, int i2) {
        this.ax = MappingModel.DEFAULT_PENETRATE;
        this.gb = i;
        this.pFY = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj != null && (obj instanceof PAGMBannerSize)) {
            PAGMBannerSize pAGMBannerSize = (PAGMBannerSize) obj;
            if (this.gb == pAGMBannerSize.gb && this.pFY == pAGMBannerSize.pFY) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.pFY;
    }

    public MappingModel getMappingModel() {
        return this.ax;
    }

    public int getWidth() {
        return this.gb;
    }

    public PAGMBannerSize(@NonNull PAGMBannerSize pAGMBannerSize, @NonNull MappingModel mappingModel) {
        this.ax = MappingModel.DEFAULT_PENETRATE;
        this.gb = pAGMBannerSize.getWidth();
        this.pFY = pAGMBannerSize.getHeight();
        this.ax = mappingModel;
    }
}
