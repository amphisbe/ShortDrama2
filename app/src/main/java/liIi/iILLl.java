package liIi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: liIi.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iILLl implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Task f17097L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final URL f17098ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public volatile Future f17099;

    public Bitmap I1I() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Objects.toString(this.f17098ill);
        }
        byte[] bArrM13151IL = m13151IL();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM13151IL, 0, bArrM13151IL.length);
        if (bitmapDecodeByteArray != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(this.f17098ill);
            }
            return bitmapDecodeByteArray;
        }
        throw new IOException("Failed to decode image: " + this.f17098ill);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final byte[] m13151IL() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f17098ill.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrM13150IL = lLi1LL.m13150IL(lLi1LL.ILil(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                int length = bArrM13150IL.length;
                Objects.toString(this.f17098ill);
            }
            if (bArrM13150IL.length <= 1048576) {
                return bArrM13150IL;
            }
            throw new IOException("Image exceeds max size of 1048576");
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f17099.cancel(true);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13152iILLL1(ExecutorService executorService) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f17099 = executorService.submit(new Runnable() { // from class: liIi.L丨1l
            @Override // java.lang.Runnable
            public final void run() {
                iILLl.ILil(this.f17075ill, taskCompletionSource);
            }
        });
        this.f17097L11 = taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Task m13153lLi1LL() {
        return (Task) Preconditions.checkNotNull(this.f17097L11);
    }

    public iILLl(URL url) {
        this.f17098ill = url;
    }

    public static /* synthetic */ void ILil(iILLl iilll, TaskCompletionSource taskCompletionSource) {
        iilll.getClass();
        try {
            taskCompletionSource.setResult(iilll.I1I());
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    public static iILLl Ilil(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new iILLl(new URL(str));
        } catch (MalformedURLException unused) {
            return null;
        }
    }
}
