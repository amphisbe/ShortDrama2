package p245iLL;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import com.smartdigimkt.d0.b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil extends AsyncTask {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Uri f33590I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final WeakReference f33591IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Uri f33592ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f33593Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f19820IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iLLlI.ILil f19821lLi1LL;

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(IL1Iii iL1Iii) {
        Exception exc = iL1Iii.f33594I1I;
        if (exc == null) {
            this.f19821lLi1LL.IL1Iii(iL1Iii.f33595IL1Iii, iL1Iii.f33596ILil, this.f33592ILil, this.f33590I1I);
        } else {
            this.f19821lLi1LL.onFailure(exc);
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public IL1Iii doInBackground(Void... voidArr) {
        InputStream inputStreamOpenInputStream;
        Context context = (Context) this.f33591IL1Iii.get();
        if (context == null) {
            return new IL1Iii(new NullPointerException(b.a));
        }
        if (this.f33592ILil == null) {
            return new IL1Iii(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            m16385IL();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                BitmapFactory.decodeStream(context.getContentResolver().openInputStream(this.f33592ILil), null, options);
                options.inSampleSize = p112iilIl.IL1Iii.m10520IL(options.outWidth, options.outHeight);
            } catch (Exception e) {
                e.printStackTrace();
            }
            boolean z = false;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeStream = null;
            while (!z) {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(this.f33592ILil);
                } catch (IOException e2) {
                    return new IL1Iii(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f33592ILil + "]", e2));
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                }
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    if (options.outWidth == -1 || options.outHeight == -1) {
                        return new IL1Iii(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f33592ILil + "]"));
                    }
                    p112iilIl.IL1Iii.I1I(inputStreamOpenInputStream);
                    if (!p112iilIl.IL1Iii.ILil(bitmapDecodeStream, options)) {
                        z = true;
                    }
                } finally {
                    p112iilIl.IL1Iii.I1I(inputStreamOpenInputStream);
                }
            }
            if (bitmapDecodeStream == null) {
                return new IL1Iii(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f33592ILil + "]"));
            }
            int iM10521IiL = p112iilIl.IL1Iii.m10521IiL(context, this.f33592ILil);
            int iM10525lLi1LL = p112iilIl.IL1Iii.m10525lLi1LL(iM10521IiL);
            int iM10524iILLL1 = p112iilIl.IL1Iii.m10524iILLL1(iM10521IiL);
            p007IILLi.ILil iLil = new p007IILLi.ILil(iM10521IiL, iM10525lLi1LL, iM10524iILLL1);
            Matrix matrix = new Matrix();
            if (iM10525lLi1LL != 0) {
                matrix.preRotate(iM10525lLi1LL);
            }
            if (iM10524iILLL1 != 1) {
                matrix.postScale(iM10524iILLL1, 1.0f);
            }
            return !matrix.isIdentity() ? new IL1Iii(p112iilIl.IL1Iii.m10522Ll1(bitmapDecodeStream, matrix), iLil) : new IL1Iii(bitmapDecodeStream, iLil);
        } catch (IOException | NullPointerException e3) {
            return new IL1Iii(e3);
        }
    }

    public final void ILil(Uri uri, Uri uri2) throws Throwable {
        Closeable closeable;
        Response response;
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
        Context context = (Context) this.f33591IL1Iii.get();
        if (context == null) {
            throw new NullPointerException("Context is null");
        }
        OkHttpClient okHttpClientIL1Iii = p128i1Ii11l.IL1Iii.f30706ILil.IL1Iii();
        BufferedSource bufferedSource = null;
        try {
            Response responseExecute = okHttpClientIL1Iii.newCall(new Request.Builder().url(uri.toString()).build()).execute();
            try {
                BufferedSource bufferedSourceSource = responseExecute.body().getBodySource();
                try {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri2);
                    if (outputStreamOpenOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    Sink sink = Okio.sink(outputStreamOpenOutputStream);
                    bufferedSourceSource.readAll(sink);
                    p112iilIl.IL1Iii.I1I(bufferedSourceSource);
                    p112iilIl.IL1Iii.I1I(sink);
                    p112iilIl.IL1Iii.I1I(responseExecute.body());
                    okHttpClientIL1Iii.dispatcher().cancelAll();
                    this.f33592ILil = this.f33590I1I;
                } catch (Throwable th) {
                    th = th;
                    response = responseExecute;
                    closeable = null;
                    bufferedSource = bufferedSourceSource;
                    p112iilIl.IL1Iii.I1I(bufferedSource);
                    p112iilIl.IL1Iii.I1I(closeable);
                    if (response != null) {
                        p112iilIl.IL1Iii.I1I(response.body());
                    }
                    okHttpClientIL1Iii.dispatcher().cancelAll();
                    this.f33592ILil = this.f33590I1I;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                response = responseExecute;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            response = null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m16385IL() throws Throwable {
        String scheme = this.f33592ILil.getScheme();
        if ("http".equals(scheme) || "https".equals(scheme)) {
            ILil(this.f33592ILil, this.f33590I1I);
        } else {
            if ("file".equals(scheme) || "content".equals(scheme)) {
                return;
            }
            throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
        }
    }

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Exception f33594I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Bitmap f33595IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public p007IILLi.ILil f33596ILil;

        public IL1Iii(Bitmap bitmap, p007IILLi.ILil iLil) {
            this.f33595IL1Iii = bitmap;
            this.f33596ILil = iLil;
        }

        public IL1Iii(Exception exc) {
            this.f33594I1I = exc;
        }
    }

    public ILil(Context context, Uri uri, Uri uri2, int i, int i2, iLLlI.ILil iLil) {
        this.f33591IL1Iii = new WeakReference(context);
        this.f33592ILil = uri;
        this.f33590I1I = uri2;
        this.f19820IL = i;
        this.f33593Ilil = i2;
        this.f19821lLi1LL = iLil;
    }
}
