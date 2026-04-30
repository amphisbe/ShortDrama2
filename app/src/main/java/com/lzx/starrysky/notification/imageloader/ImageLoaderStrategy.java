package com.lzx.starrysky.notification.imageloader;

import android.content.Context;
import kotlin.Metadata;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/lzx/starrysky/notification/imageloader/ImageLoaderStrategy;", "", "loadImage", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "url", "", "callBack", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderCallBack;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ImageLoaderStrategy {
    void loadImage(@NotNull Context context, @Nullable String url, @NotNull ImageLoaderCallBack callBack);
}
