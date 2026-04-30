package com.facebook.gamingservices.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.GraphRequestAsyncTask;
import com.facebook.HttpMethod;
import com.facebook.internal.Utility;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J.\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J.\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/gamingservices/internal/GamingMediaUploader;", "", "()V", "photoUploadEdge", "", "uploadToGamingServices", "Lcom/facebook/GraphRequestAsyncTask;", "caption", "imageBitmap", "Landroid/graphics/Bitmap;", "params", "Landroid/os/Bundle;", "callback", "Lcom/facebook/GraphRequest$Callback;", "imageUri", "Landroid/net/Uri;", "imageFile", "Ljava/io/File;", "facebook-gamingservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGamingMediaUploader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GamingMediaUploader.kt\ncom/facebook/gamingservices/internal/GamingMediaUploader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class GamingMediaUploader {

    @NotNull
    public static final GamingMediaUploader INSTANCE = new GamingMediaUploader();

    @NotNull
    private static final String photoUploadEdge = "me/photos";

    @JvmStatic
    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String caption, @NotNull Bitmap imageBitmap, @Nullable Bundle params, @Nullable GraphRequest.Callback callback) {
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        return GraphRequest.INSTANCE.newUploadPhotoRequest(AccessToken.INSTANCE.getCurrentAccessToken(), photoUploadEdge, imageBitmap, caption, params, callback).executeAsync();
    }

    private GamingMediaUploader() {
    }

    @JvmStatic
    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String caption, @NotNull File imageFile, @Nullable Bundle params, @Nullable GraphRequest.Callback callback) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        return GraphRequest.INSTANCE.newUploadPhotoRequest(AccessToken.INSTANCE.getCurrentAccessToken(), photoUploadEdge, imageFile, caption, params, callback).executeAsync();
    }

    @JvmStatic
    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String caption, @NotNull Uri imageUri, @Nullable Bundle params, @Nullable GraphRequest.Callback callback) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        if (!Utility.isFileUri(imageUri) && !Utility.isContentUri(imageUri)) {
            Bundle bundle = new Bundle();
            if (params != null) {
                bundle.putAll(params);
            }
            bundle.putString("url", imageUri.toString());
            if (caption != null && caption.length() != 0) {
                bundle.putString("caption", caption);
            }
            return new GraphRequest(AccessToken.INSTANCE.getCurrentAccessToken(), photoUploadEdge, bundle, HttpMethod.POST, callback, null, 32, null).executeAsync();
        }
        return GraphRequest.INSTANCE.newUploadPhotoRequest(AccessToken.INSTANCE.getCurrentAccessToken(), photoUploadEdge, imageUri, caption, params, callback).executeAsync();
    }
}
