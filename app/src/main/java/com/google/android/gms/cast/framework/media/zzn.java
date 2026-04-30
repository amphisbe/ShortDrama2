package com.google.android.gms.cast.framework.media;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.common.images.WebImage;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class zzn {

    @Nullable
    public final Uri zza;
    public Bitmap zzb;

    public zzn(@Nullable WebImage webImage) {
        Uri url;
        if (webImage == null) {
            url = null;
        } else {
            url = webImage.getUrl();
        }
        this.zza = url;
    }
}
