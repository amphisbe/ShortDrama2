package com.tapjoy;

import com.tapjoy.internal.f2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/tapjoy/TJOfferwallDiscoverRequestListener;", "", "Lcom/tapjoy/internal/f2;", "response", "", "onContentRequestSuccess", "(Lcom/tapjoy/internal/f2;)V", "Lcom/tapjoy/TJError;", "error", "onContentRequestFailure", "(Lcom/tapjoy/TJError;)V", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface TJOfferwallDiscoverRequestListener {
    void onContentRequestFailure(@NotNull TJError error);

    void onContentRequestSuccess(@NotNull f2 response);
}
