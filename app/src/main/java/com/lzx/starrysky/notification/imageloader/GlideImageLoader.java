package com.lzx.starrysky.notification.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ILil;
import i1.lLi1LL;
import iIilII1.I1I;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/lzx/starrysky/notification/imageloader/GlideImageLoader;", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderStrategy;", "<init>", "()V", "loadImage", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "url", "", "callBack", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderCallBack;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlideImageLoader implements ImageLoaderStrategy {
    @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderStrategy
    public void loadImage(@NotNull Context context, @Nullable String url, @NotNull final ImageLoaderCallBack callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ILil.I11li1(context).ILil().m4202l1L(url).m4195IL1iLI(new I1I() { // from class: com.lzx.starrysky.notification.imageloader.GlideImageLoader.loadImage.1
            @Override // iIilII1.ILL
            public void onLoadCleared(Drawable placeholder) {
            }

            @Override // iIilII1.ILL
            public void onResourceReady(Bitmap resource, lLi1LL transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                callBack.onBitmapLoaded(resource);
            }

            @Override // iIilII1.I1I, iIilII1.ILL
            public void onLoadFailed(Drawable errorDrawable) {
                super.onLoadFailed(errorDrawable);
                callBack.onBitmapFailed(errorDrawable);
            }
        });
    }
}
