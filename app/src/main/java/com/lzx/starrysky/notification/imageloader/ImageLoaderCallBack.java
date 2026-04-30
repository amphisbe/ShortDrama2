package com.lzx.starrysky.notification.imageloader;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/lzx/starrysky/notification/imageloader/ImageLoaderCallBack;", "", "onBitmapLoaded", "", "bitmap", "Landroid/graphics/Bitmap;", "onBitmapFailed", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ImageLoaderCallBack {
    void onBitmapFailed(@Nullable Drawable errorDrawable);

    void onBitmapLoaded(@Nullable Bitmap bitmap);
}
