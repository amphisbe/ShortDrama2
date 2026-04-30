package androidx.media3.session;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.IL;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@UnstableApi
public final class CacheBitmapLoader implements androidx.media3.common.util.BitmapLoader {
    private final androidx.media3.common.util.BitmapLoader bitmapLoader;
    private BitmapLoadRequest lastBitmapLoadRequest;

    public static class BitmapLoadRequest {

        @Nullable
        private final byte[] data;

        @Nullable
        private final com.google.common.util.concurrent.lL future;

        @Nullable
        private final Uri uri;

        public BitmapLoadRequest(byte[] bArr, com.google.common.util.concurrent.lL lLVar) {
            this.data = bArr;
            this.uri = null;
            this.future = lLVar;
        }

        public boolean matches(@Nullable byte[] bArr) {
            byte[] bArr2 = this.data;
            return bArr2 != null && Arrays.equals(bArr2, bArr);
        }

        public com.google.common.util.concurrent.lL getFuture() {
            return (com.google.common.util.concurrent.lL) Assertions.checkStateNotNull(this.future);
        }

        public boolean matches(@Nullable Uri uri) {
            Uri uri2 = this.uri;
            return uri2 != null && uri2.equals(uri);
        }

        public BitmapLoadRequest(Uri uri, com.google.common.util.concurrent.lL lLVar) {
            this.data = null;
            this.uri = uri;
            this.future = lLVar;
        }
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public /* synthetic */ com.google.common.util.concurrent.lL loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        return IL.IL1Iii(this, mediaMetadata);
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.lL decodeBitmap(byte[] bArr) {
        BitmapLoadRequest bitmapLoadRequest = this.lastBitmapLoadRequest;
        if (bitmapLoadRequest != null && bitmapLoadRequest.matches(bArr)) {
            return this.lastBitmapLoadRequest.getFuture();
        }
        com.google.common.util.concurrent.lL lLVarDecodeBitmap = this.bitmapLoader.decodeBitmap(bArr);
        this.lastBitmapLoadRequest = new BitmapLoadRequest(bArr, lLVarDecodeBitmap);
        return lLVarDecodeBitmap;
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.lL loadBitmap(Uri uri) {
        BitmapLoadRequest bitmapLoadRequest = this.lastBitmapLoadRequest;
        if (bitmapLoadRequest != null && bitmapLoadRequest.matches(uri)) {
            return this.lastBitmapLoadRequest.getFuture();
        }
        com.google.common.util.concurrent.lL lLVarLoadBitmap = this.bitmapLoader.loadBitmap(uri);
        this.lastBitmapLoadRequest = new BitmapLoadRequest(uri, lLVarLoadBitmap);
        return lLVarLoadBitmap;
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public boolean supportsMimeType(String str) {
        return this.bitmapLoader.supportsMimeType(str);
    }

    public CacheBitmapLoader(androidx.media3.common.util.BitmapLoader bitmapLoader) {
        this.bitmapLoader = bitmapLoader;
    }
}
