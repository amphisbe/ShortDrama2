package com.lzx.starrysky.notification.imageloader;

import android.content.Context;
import com.smartdigimkt.m6.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lzx/starrysky/notification/imageloader/ImageLoader;", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mLoader", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderStrategy;", "init", "", "loader", a.r.v, "url", "", "callBack", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderCallBack;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageLoader.kt\ncom/lzx/starrysky/notification/imageloader/ImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public class ImageLoader {

    @Nullable
    private final Context context;

    @Nullable
    private ImageLoaderStrategy mLoader;

    public final void init(@NotNull ImageLoaderStrategy loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.mLoader = loader;
    }

    public final void load(@NotNull String url, @NotNull ImageLoaderCallBack callBack) {
        ImageLoaderStrategy imageLoaderStrategy;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.mLoader == null) {
            this.mLoader = new DefaultImageLoader();
        }
        Context context = this.context;
        if (context == null || (imageLoaderStrategy = this.mLoader) == null) {
            return;
        }
        imageLoaderStrategy.loadImage(context, url, callBack);
    }

    public ImageLoader(@Nullable Context context) {
        this.context = context;
    }
}
