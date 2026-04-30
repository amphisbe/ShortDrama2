package com.google.android.gms.internal.cast;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.CastMediaOptions;
import com.google.android.gms.cast.framework.media.ImageHints;
import com.google.android.gms.cast.framework.media.ImagePicker;
import com.google.android.gms.cast.framework.media.MediaUtils;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.cast.framework.media.uicontroller.UIController;
import com.google.android.gms.common.images.WebImage;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzca extends UIController {
    private final ImageView zza;
    private final ImageHints zzb;

    @Nullable
    private final Bitmap zzc;

    @Nullable
    private final View zzd;

    @Nullable
    private final ImagePicker zze;

    @Nullable
    private final zzbz zzf;
    private final com.google.android.gms.cast.framework.media.internal.zzb zzg;

    private final void zzd() {
        View view = this.zzd;
        if (view != null) {
            view.setVisibility(0);
            this.zza.setVisibility(4);
        }
        Bitmap bitmap = this.zzc;
        if (bitmap != null) {
            this.zza.setImageBitmap(bitmap);
        }
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionEnded() {
        this.zzg.zza();
        zzd();
        super.onSessionEnded();
    }

    public zzca(ImageView imageView, Context context, ImageHints imageHints, int i, @Nullable View view, @Nullable zzbz zzbzVar) {
        Bitmap bitmapDecodeResource;
        CastMediaOptions castMediaOptions;
        this.zza = imageView;
        this.zzb = imageHints;
        this.zzf = zzbzVar;
        ImagePicker imagePicker = null;
        if (i != 0) {
            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        } else {
            bitmapDecodeResource = null;
        }
        this.zzc = bitmapDecodeResource;
        this.zzd = view;
        CastContext castContextZza = CastContext.zza(context);
        if (castContextZza != null && (castMediaOptions = castContextZza.getCastOptions().getCastMediaOptions()) != null) {
            imagePicker = castMediaOptions.getImagePicker();
        }
        this.zze = imagePicker;
        this.zzg = new com.google.android.gms.cast.framework.media.internal.zzb(context.getApplicationContext());
    }

    private final void zze() {
        Uri imageUri;
        WebImage webImageOnPickImage;
        RemoteMediaClient remoteMediaClient = getRemoteMediaClient();
        if (remoteMediaClient != null && remoteMediaClient.hasMediaSession()) {
            MediaInfo mediaInfo = remoteMediaClient.getMediaInfo();
            if (mediaInfo == null) {
                imageUri = null;
            } else {
                ImagePicker imagePicker = this.zze;
                MediaMetadata metadata = mediaInfo.getMetadata();
                if (imagePicker != null && metadata != null && (webImageOnPickImage = this.zze.onPickImage(metadata, this.zzb)) != null && webImageOnPickImage.getUrl() != null) {
                    imageUri = webImageOnPickImage.getUrl();
                } else {
                    imageUri = MediaUtils.getImageUri(mediaInfo, 0);
                }
            }
            if (imageUri == null) {
                zzd();
                return;
            } else {
                this.zzg.zzd(imageUri);
                return;
            }
        }
        zzd();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onMediaStatusUpdated() {
        zze();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionConnected(CastSession castSession) {
        super.onSessionConnected(castSession);
        this.zzg.zzc(new zzby(this));
        zzd();
        zze();
    }
}
