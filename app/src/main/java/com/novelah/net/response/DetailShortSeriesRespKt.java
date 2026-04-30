package com.novelah.net.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0015\u0010\u0007\u001a\u00020\b*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0015\u0010\u000b\u001a\u00020\f*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"supportLandscape", "", "Lcom/novelah/net/response/DetailShortSeriesResp;", "getSupportLandscape", "(Lcom/novelah/net/response/DetailShortSeriesResp;)Z", "isLandscapeVideo", "isPortraitVideo", "orientationDescription", "", "getOrientationDescription", "(Lcom/novelah/net/response/DetailShortSeriesResp;)Ljava/lang/String;", "defaultVideoAspectRatio", "", "getDefaultVideoAspectRatio", "(Lcom/novelah/net/response/DetailShortSeriesResp;)F", "app_StoryMorphOnlineRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DetailShortSeriesRespKt {
    public static final float getDefaultVideoAspectRatio(@NotNull DetailShortSeriesResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "<this>");
        return isLandscapeVideo(detailShortSeriesResp) ? 1.7777778f : 0.5625f;
    }

    @NotNull
    public static final String getOrientationDescription(@NotNull DetailShortSeriesResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "<this>");
        return isLandscapeVideo(detailShortSeriesResp) ? "横屏" : "竖屏";
    }

    public static final boolean getSupportLandscape(@NotNull DetailShortSeriesResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "<this>");
        return detailShortSeriesResp.getPresentationStyle() == 0;
    }

    public static final boolean isLandscapeVideo(@NotNull DetailShortSeriesResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "<this>");
        return detailShortSeriesResp.getPresentationStyle() == 0;
    }

    public static final boolean isPortraitVideo(@NotNull DetailShortSeriesResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "<this>");
        return detailShortSeriesResp.getPresentationStyle() == 1;
    }
}
