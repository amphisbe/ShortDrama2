package androidx.media3.session;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.IL;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.util.concurrent.l;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@UnstableApi
@Deprecated
public final class SimpleBitmapLoader implements androidx.media3.common.util.BitmapLoader {
    private static final p016IiL.lL DEFAULT_EXECUTOR_SERVICE = p016IiL.I11L.IL1Iii(new p016IiL.lL() { // from class: androidx.media3.session.LI丨lil1
        @Override // p016IiL.lL
        public final Object get() {
            return l.ILil(Executors.newSingleThreadExecutor());
        }
    });
    private static final String FILE_URI_EXCEPTION_MESSAGE = "Could not read image from file";
    private final com.google.common.util.concurrent.llliI executorService;

    public SimpleBitmapLoader() {
        this((ExecutorService) Assertions.checkStateNotNull((com.google.common.util.concurrent.llliI) DEFAULT_EXECUTOR_SERVICE.get()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap decode(byte[] bArr) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        Assertions.checkArgument(bitmapDecodeByteArray != null, "Could not decode image data");
        return bitmapDecodeByteArray;
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public /* synthetic */ com.google.common.util.concurrent.lL loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        return IL.IL1Iii(this, mediaMetadata);
    }

    public SimpleBitmapLoader(ExecutorService executorService) {
        this.executorService = l.ILil(executorService);
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.lL decodeBitmap(final byte[] bArr) {
        return this.executorService.submit(new Callable() { // from class: androidx.media3.session.LII丨丨
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SimpleBitmapLoader.decode(bArr);
            }
        });
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.lL loadBitmap(final Uri uri) {
        return this.executorService.submit(new Callable() { // from class: androidx.media3.session.lli11
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SimpleBitmapLoader.load(uri);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap load(Uri uri) throws IOException {
        if ("file".equals(uri.getScheme())) {
            String path = uri.getPath();
            if (path != null) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
                if (bitmapDecodeFile != null) {
                    return bitmapDecodeFile;
                }
                throw new IllegalArgumentException(FILE_URI_EXCEPTION_MESSAGE);
            }
            throw new IllegalArgumentException(FILE_URI_EXCEPTION_MESSAGE);
        }
        URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
        if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    Bitmap bitmapDecode = decode(l1ILIl.IL1Iii.ILil(inputStream));
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return bitmapDecode;
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            throw new IOException("Invalid response status code: " + responseCode);
        }
        throw new UnsupportedOperationException("Unsupported scheme: " + uri.getScheme());
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public boolean supportsMimeType(String str) {
        return Util.isBitmapFactorySupportedMimeType(str);
    }
}
