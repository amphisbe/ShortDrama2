package com.tapjoy;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/tapjoy/TJPlacementRequestListener;", "", "onCachingCompleted", "", "onContentReady", "onContentRequestFailure", "error", "Lcom/tapjoy/TJError;", "onContentRequestSuccess", "placementData", "Lcom/tapjoy/TJPlacementData;", "onPlacementRequestSuccess", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface TJPlacementRequestListener {
    void onCachingCompleted();

    void onContentReady();

    void onContentRequestFailure(@NotNull TJError error);

    void onContentRequestSuccess(@NotNull TJPlacementData placementData);

    void onPlacementRequestSuccess();
}
