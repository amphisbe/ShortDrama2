package com.bytedance.sdk.openadsdk.mediation.adapter.banner;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class PAGMBannerUtils {

    public static class PAGMBannerCollection {
        private final boolean gb;
        private final List<PAGMBannerSize> pFY;

        public PAGMBannerCollection(@NonNull List<PAGMBannerSize> list) {
            this.gb = false;
            this.pFY = list;
        }

        public PAGMBannerCollection(@NonNull List<PAGMBannerSize> list, boolean z) {
            this.gb = z;
            this.pFY = list;
        }
    }

    @Nullable
    public static PAGMBannerSize mappingSize(@NonNull Bundle bundle, @NonNull PAGMBannerSize pAGMBannerSize, @NonNull PAGMBannerCollection pAGMBannerCollection) {
        int i;
        float f;
        float f2;
        if (pAGMBannerSize == null || pAGMBannerCollection == null) {
            return null;
        }
        int i2 = 0;
        if (bundle.containsKey("match_pattern")) {
            try {
                i = Integer.parseInt(bundle.getString("match_pattern", "0"));
            } catch (Throwable unused) {
                i = 0;
            }
            if (i >= 0 && i <= 2) {
                i2 = i;
            }
        }
        if (i2 == 0) {
            if (pAGMBannerCollection.pFY != null && !pAGMBannerCollection.pFY.isEmpty()) {
                for (PAGMBannerSize pAGMBannerSize2 : pAGMBannerCollection.pFY) {
                    if (pAGMBannerSize.getWidth() == pAGMBannerSize2.getWidth() && pAGMBannerSize.getHeight() == pAGMBannerSize2.getHeight()) {
                        return new PAGMBannerSize(pAGMBannerSize, PAGMBannerSize.MappingModel.PRECISE);
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            return new PAGMBannerSize(pAGMBannerSize, PAGMBannerSize.MappingModel.DEFAULT_PENETRATE);
        }
        try {
            if (Integer.parseInt(bundle.getString("self_adaption", "0")) == 1 && pAGMBannerCollection.gb) {
                return new PAGMBannerSize(pAGMBannerSize, PAGMBannerSize.MappingModel.ADAPTIVE);
            }
        } catch (Throwable unused2) {
        }
        if (pAGMBannerCollection.pFY == null || pAGMBannerCollection.pFY.isEmpty()) {
            return null;
        }
        float f3 = 0.7f;
        float f4 = 0.5f;
        try {
            f = Float.parseFloat(bundle.getString("min_width_multiple", "0.5"));
            try {
                f2 = Float.parseFloat(bundle.getString("min_height_multiple", "0.7"));
            } catch (Throwable unused3) {
                f2 = 0.7f;
            }
        } catch (Throwable unused4) {
            f = 0.5f;
        }
        if (f > 0.0f && f < 1.0f) {
            f4 = f;
        }
        if (f2 > 0.0f && f2 < 1.0f) {
            f3 = f2;
        }
        float width = pAGMBannerSize.getWidth() * f4;
        float height = pAGMBannerSize.getHeight() * f3;
        float width2 = pAGMBannerSize.getWidth();
        float height2 = pAGMBannerSize.getHeight();
        int width3 = pAGMBannerSize.getWidth() * pAGMBannerSize.getHeight();
        int iAbs = -1;
        PAGMBannerSize pAGMBannerSize3 = null;
        for (PAGMBannerSize pAGMBannerSize4 : pAGMBannerCollection.pFY) {
            if (pAGMBannerSize4.getWidth() >= width && pAGMBannerSize4.getWidth() <= width2 && pAGMBannerSize4.getHeight() >= height && pAGMBannerSize4.getHeight() <= height2) {
                int width4 = pAGMBannerSize4.getWidth() * pAGMBannerSize4.getHeight();
                if (iAbs == -1) {
                    iAbs = Math.abs(width4 - width3);
                } else {
                    int i3 = width4 - width3;
                    if (Math.abs(i3) < iAbs) {
                        iAbs = Math.abs(i3);
                    }
                }
                pAGMBannerSize3 = pAGMBannerSize4;
            }
        }
        if (pAGMBannerSize3 == null) {
            return null;
        }
        return new PAGMBannerSize(pAGMBannerSize3, PAGMBannerSize.MappingModel.PRECISE);
    }
}
