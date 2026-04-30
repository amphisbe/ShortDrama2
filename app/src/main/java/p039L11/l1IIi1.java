package p039L11;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p143l1IIi1.lL;
import p266.IL;

/* JADX INFO: renamed from: L11丨.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class l1IIi1 implements p266.iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final iILLL1 f22046I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f22047IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p073L1l.IL f22048ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final p266.IL f940IL = p266.IL.IL1Iii("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new IL1Iii());

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final p266.IL f22045Ilil = p266.IL.IL1Iii("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new ILil());

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final iILLL1 f942lLi1LL = new iILLL1();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final List f941iILLL1 = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$I1I */
    public static final class I1I implements lLi1LL {
        public I1I() {
        }

        public /* synthetic */ I1I(IL1Iii iL1Iii) {
            this();
        }

        @Override // p039L11.l1IIi1.lLi1LL
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // p039L11.l1IIi1.lLi1LL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void ILil(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$ILil */
    public class ILil implements IL.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ByteBuffer f22050IL1Iii = ByteBuffer.allocate(4);

        @Override // p266.IL.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f22050IL1Iii) {
                this.f22050IL1Iii.position(0);
                messageDigest.update(this.f22050IL1Iii.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$I丨L, reason: invalid class name */
    public static final class IL implements lLi1LL {

        /* JADX INFO: renamed from: L11丨.l1IIi1丨$I丨L$IL1Iii */
        public class IL1Iii extends MediaDataSource implements AutoCloseable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ ByteBuffer f943ill;

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            public IL1Iii(ByteBuffer byteBuffer) {
                this.f943ill = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f943ill.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.f943ill.limit()) {
                    return -1;
                }
                this.f943ill.position((int) j);
                int iMin = Math.min(i2, this.f943ill.remaining());
                this.f943ill.get(bArr, i, iMin);
                return iMin;
            }
        }

        public final MediaDataSource I1I(ByteBuffer byteBuffer) {
            return new IL1Iii(byteBuffer);
        }

        @Override // p039L11.l1IIi1.lLi1LL
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void ILil(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(I1I(byteBuffer));
        }

        @Override // p039L11.l1IIi1.lLi1LL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void IL1Iii(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(I1I(byteBuffer));
        }
    }

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public L11I() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {
        public MediaMetadataRetriever IL1Iii() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
        @RequiresApi(16)
        void IL1Iii(MediaExtractor mediaExtractor, Object obj) throws IOException;

        void ILil(MediaMetadataRetriever mediaMetadataRetriever, Object obj);
    }

    public l1IIi1(p073L1l.IL il2, lLi1LL lli1ll) {
        this(il2, lli1ll, f942lLi1LL);
    }

    @Override // p266.iILLL1
    public boolean ILil(Object obj, p266.lLi1LL lli1ll) {
        return true;
    }

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$IL1Iii */
    public class IL1Iii implements IL.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ByteBuffer f22049IL1Iii = ByteBuffer.allocate(8);

        @Override // p266.IL.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f22049IL1Iii) {
                this.f22049IL1Iii.position(0);
                messageDigest.update(this.f22049IL1Iii.putLong(l.longValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: L11丨.l1IIi1丨$I丨iL, reason: invalid class name */
    public static final class IiL implements lLi1LL {
        @Override // p039L11.l1IIi1.lLi1LL
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // p039L11.l1IIi1.lLi1LL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void ILil(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    public l1IIi1(p073L1l.IL il2, lLi1LL lli1ll, iILLL1 iilll1) {
        this.f22048ILil = il2;
        this.f22047IL1Iii = lli1ll;
        this.f22046I1I = iilll1;
    }

    public static p266.iILLL1 I1I(p073L1l.IL il2) {
        return new l1IIi1(il2, new I1I(null));
    }

    public static boolean ILL() {
        Iterator it = f941iILLL1.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static Bitmap Ilil(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (m1293il()) {
            try {
                if (m1290L11I(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    Log.isLoggable("VideoDecoder", 3);
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                Log.isLoggable("VideoDecoder", 3);
                return bitmap;
            }
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static p266.iILLL1 m1288IL(p073L1l.IL il2) {
        return new l1IIi1(il2, new IL());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Bitmap m1289IiL(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        try {
            int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i6 == 90 || i6 == 270) {
                i5 = i4;
                i4 = i5;
            }
            float fILil = downsampleStrategy.ILil(i4, i5, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fILil), Math.round(fILil * i5));
        } catch (Throwable unused) {
            Log.isLoggable("VideoDecoder", 3);
            return null;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m1290L11I(MediaMetadataRetriever mediaMetadataRetriever) {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i = Integer.parseInt(strExtractMetadata);
        return (i == 7 || i == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static p266.iILLL1 m1292lIiI(p073L1l.IL il2) {
        return new l1IIi1(il2, new IiL());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m1293il() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return ILL();
        }
        int i = Build.VERSION.SDK_INT;
        return i >= 30 && i < 33;
    }

    @Override // p266.iILLL1
    public lL IL1Iii(Object obj, int i, int i2, p266.lLi1LL lli1ll) throws Exception {
        long jLongValue = ((Long) lli1ll.I1I(f940IL)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) lli1ll.I1I(f22045Ilil);
        if (num == null) {
            num = 2;
        }
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) lli1ll.I1I(DownsampleStrategy.f4544IiL);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.f4546iILLL1;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        MediaMetadataRetriever mediaMetadataRetrieverIL1Iii = this.f22046I1I.IL1Iii();
        try {
            this.f22047IL1Iii.ILil(mediaMetadataRetrieverIL1Iii, obj);
        } catch (Throwable th) {
            th = th;
        }
        try {
            Bitmap bitmapM1295lLi1LL = m1295lLi1LL(obj, mediaMetadataRetrieverIL1Iii, jLongValue, num.intValue(), i, i2, downsampleStrategy2);
            if (Build.VERSION.SDK_INT >= 29) {
                androidx.core.content.res.IL1Iii.IL1Iii(mediaMetadataRetrieverIL1Iii);
            } else {
                mediaMetadataRetrieverIL1Iii.release();
            }
            return p039L11.iILLL1.I1I(bitmapM1295lLi1LL, this.f22048ILil);
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            if (Build.VERSION.SDK_INT >= 29) {
                androidx.core.content.res.IL1Iii.IL1Iii(mediaMetadataRetrieverIL1Iii);
                throw th3;
            }
            mediaMetadataRetrieverIL1Iii.release();
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056 A[DONT_GENERATE] */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1294Ll1(java.lang.Object r5, android.media.MediaMetadataRetriever r6) {
        /*
            r4 = this;
            java.lang.String r0 = android.os.Build.DEVICE
            r1 = 0
            if (r0 == 0) goto L61
            java.lang.String r2 = ".+_cheets|cheets_.+"
            boolean r0 = r0.matches(r2)
            if (r0 == 0) goto L61
            r0 = 12
            r2 = 0
            java.lang.String r6 = r6.extractMetadata(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "video/webm"
            boolean r6 = r0.equals(r6)     // Catch: java.lang.Throwable -> L4e
            if (r6 != 0) goto L1d
            return r1
        L1d:
            android.media.MediaExtractor r6 = new android.media.MediaExtractor     // Catch: java.lang.Throwable -> L4e
            r6.<init>()     // Catch: java.lang.Throwable -> L4e
            L11丨.l1IIi1丨$l丨Li1LL r0 = r4.f22047IL1Iii     // Catch: java.lang.Throwable -> L48
            r0.IL1Iii(r6, r5)     // Catch: java.lang.Throwable -> L48
            int r5 = r6.getTrackCount()     // Catch: java.lang.Throwable -> L48
            r0 = r1
        L2c:
            if (r0 >= r5) goto L4a
            android.media.MediaFormat r2 = r6.getTrackFormat(r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r3 = "mime"
            java.lang.String r2 = r2.getString(r3)     // Catch: java.lang.Throwable -> L48
            java.lang.String r3 = "video/x-vnd.on2.vp8"
            boolean r2 = r3.equals(r2)     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L45
            r6.release()
            r5 = 1
            return r5
        L45:
            int r0 = r0 + 1
            goto L2c
        L48:
            r2 = r6
            goto L4e
        L4a:
            r6.release()
            goto L59
        L4e:
            java.lang.String r5 = "VideoDecoder"
            r6 = 3
            android.util.Log.isLoggable(r5, r6)     // Catch: java.lang.Throwable -> L5a
            if (r2 == 0) goto L59
            r2.release()
        L59:
            return r1
        L5a:
            r5 = move-exception
            if (r2 == 0) goto L60
            r2.release()
        L60:
            throw r5
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p039L11.l1IIi1.m1294Ll1(java.lang.Object, android.media.MediaMetadataRetriever):boolean");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Bitmap m1291iILLL1(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Bitmap m1295lLi1LL(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        Bitmap bitmapM1291iILLL1;
        if (!m1294Ll1(obj, mediaMetadataRetriever)) {
            if (Build.VERSION.SDK_INT >= 27 && i2 != Integer.MIN_VALUE && i3 != Integer.MIN_VALUE && downsampleStrategy != DownsampleStrategy.f4547lLi1LL) {
                bitmapM1291iILLL1 = m1289IiL(mediaMetadataRetriever, j, i, i2, i3, downsampleStrategy);
            } else {
                bitmapM1291iILLL1 = null;
            }
            if (bitmapM1291iILLL1 == null) {
                bitmapM1291iILLL1 = m1291iILLL1(mediaMetadataRetriever, j, i);
            }
            Bitmap bitmapIlil = Ilil(mediaMetadataRetriever, bitmapM1291iILLL1);
            if (bitmapIlil != null) {
                return bitmapIlil;
            }
            throw new L11I();
        }
        throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
    }
}
