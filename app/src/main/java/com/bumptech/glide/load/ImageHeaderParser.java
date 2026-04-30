package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p073L1l.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);

        private final boolean hasAlpha;

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean isWebp() {
            int i = IL1Iii.f24890IL1Iii[ordinal()];
            return i == 1 || i == 2 || i == 3;
        }

        ImageType(boolean z) {
            this.hasAlpha = z;
        }
    }

    int I1I(@NonNull InputStream inputStream, @NonNull ILil iLil) throws IOException;

    int IL1Iii(@NonNull ByteBuffer byteBuffer, @NonNull ILil iLil) throws IOException;

    @NonNull
    ImageType ILil(@NonNull InputStream inputStream) throws IOException;

    @NonNull
    /* JADX INFO: renamed from: I丨L */
    ImageType mo1305IL(@NonNull ByteBuffer byteBuffer) throws IOException;

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f24890IL1Iii;

        static {
            int[] iArr = new int[ImageType.values().length];
            f24890IL1Iii = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24890IL1Iii[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24890IL1Iii[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
