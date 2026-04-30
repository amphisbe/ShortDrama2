package com.google.android.exoplayer2.transformer;

import IlILI.ILil;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.transformer.Muxer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class FrameworkMuxer implements Muxer {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f26232I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MediaMuxer f26233IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final MediaCodec.BufferInfo f26234ILil;

    public static final class Factory implements Muxer.Factory {
        @Override // com.google.android.exoplayer2.transformer.Muxer.Factory
        public FrameworkMuxer create(String str, String str2) throws IOException {
            return new FrameworkMuxer(new MediaMuxer(str, FrameworkMuxer.Ilil(str2)));
        }

        @Override // com.google.android.exoplayer2.transformer.Muxer.Factory
        public boolean supportsOutputMimeType(String str) {
            try {
                FrameworkMuxer.Ilil(str);
                return true;
            } catch (IllegalStateException unused) {
                return false;
            }
        }

        @Override // com.google.android.exoplayer2.transformer.Muxer.Factory
        public boolean supportsSampleMimeType(@Nullable String str, String str2) {
            int i;
            boolean zIsAudio = MimeTypes.isAudio(str);
            boolean zIsVideo = MimeTypes.isVideo(str);
            if (str2.equals("video/mp4")) {
                if (zIsVideo) {
                    if ("video/3gpp".equals(str) || "video/avc".equals(str) || "video/mp4v-es".equals(str) || (Util.SDK_INT >= 24 && "video/hevc".equals(str))) {
                        return true;
                    }
                    return false;
                }
                if (zIsAudio) {
                    if ("audio/mp4a-latm".equals(str) || "audio/3gpp".equals(str) || "audio/amr-wb".equals(str)) {
                        return true;
                    }
                    return false;
                }
            } else if (str2.equals("video/webm") && (i = Util.SDK_INT) >= 21) {
                if (zIsVideo) {
                    if ("video/x-vnd.on2.vp8".equals(str) || (i >= 24 && "video/x-vnd.on2.vp9".equals(str))) {
                        return true;
                    }
                    return false;
                }
                if (zIsAudio) {
                    return "audio/vorbis".equals(str);
                }
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.transformer.Muxer.Factory
        @RequiresApi(26)
        public FrameworkMuxer create(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException {
            ILil.IL1Iii();
            return new FrameworkMuxer(IlILI.IL1Iii.IL1Iii(parcelFileDescriptor.getFileDescriptor(), FrameworkMuxer.Ilil(str)));
        }
    }

    public FrameworkMuxer(MediaMuxer mediaMuxer) {
        this.f26233IL1Iii = mediaMuxer;
        this.f26234ILil = new MediaCodec.BufferInfo();
    }

    public static int Ilil(String str) {
        if (str.equals("video/mp4")) {
            return 0;
        }
        if (Util.SDK_INT < 21 || !str.equals("video/webm")) {
            throw new IllegalArgumentException(str.length() != 0 ? "Unsupported output MIME type: ".concat(str) : new String("Unsupported output MIME type: "));
        }
        return 1;
    }

    @Override // com.google.android.exoplayer2.transformer.Muxer
    public int I1I(Format format) {
        MediaFormat mediaFormatCreateVideoFormat;
        String str = (String) Assertions.checkNotNull(format.sampleMimeType);
        if (MimeTypes.isAudio(str)) {
            mediaFormatCreateVideoFormat = MediaFormat.createAudioFormat((String) Util.castNonNull(str), format.sampleRate, format.channelCount);
        } else {
            mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat((String) Util.castNonNull(str), format.width, format.height);
            this.f26233IL1Iii.setOrientationHint(format.rotationDegrees);
        }
        MediaFormatUtil.setCsdBuffers(mediaFormatCreateVideoFormat, format.initializationData);
        return this.f26233IL1Iii.addTrack(mediaFormatCreateVideoFormat);
    }

    @Override // com.google.android.exoplayer2.transformer.Muxer
    public void IL1Iii(boolean z) {
        if (this.f26232I1I) {
            this.f26232I1I = false;
            try {
                this.f26233IL1Iii.stop();
            } catch (IllegalStateException e) {
                if (Util.SDK_INT < 30) {
                    try {
                        Field declaredField = MediaMuxer.class.getDeclaredField("MUXER_STATE_STOPPED");
                        declaredField.setAccessible(true);
                        Integer num = (Integer) Util.castNonNull((Integer) declaredField.get(this.f26233IL1Iii));
                        num.intValue();
                        Field declaredField2 = MediaMuxer.class.getDeclaredField("mState");
                        declaredField2.setAccessible(true);
                        declaredField2.set(this.f26233IL1Iii, num);
                    } catch (Exception unused) {
                    }
                }
                if (!z) {
                    throw e;
                }
            } finally {
                this.f26233IL1Iii.release();
            }
        }
    }

    @Override // com.google.android.exoplayer2.transformer.Muxer
    public void ILil(int i, ByteBuffer byteBuffer, boolean z, long j) {
        if (!this.f26232I1I) {
            this.f26232I1I = true;
            this.f26233IL1Iii.start();
        }
        int iPosition = byteBuffer.position();
        this.f26234ILil.set(iPosition, byteBuffer.limit() - iPosition, j, z ? 1 : 0);
        this.f26233IL1Iii.writeSampleData(i, byteBuffer, this.f26234ILil);
    }
}
