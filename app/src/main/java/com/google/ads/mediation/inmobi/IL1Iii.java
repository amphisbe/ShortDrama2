package com.google.ads.mediation.inmobi;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii extends AsyncTask {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lIiI f25173I1I = new lIiI();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f25174IL1Iii = 10;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f25175ILil;

    /* JADX INFO: renamed from: com.google.ads.mediation.inmobi.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class CallableC0359IL1Iii implements Callable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ URL f4941ill;

        public CallableC0359IL1Iii(URL url) {
            this.f4941ill = url;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Drawable call() {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.f4941ill.openStream());
            bitmapDecodeStream.setDensity(160);
            return new BitmapDrawable(Resources.getSystem(), bitmapDecodeStream);
        }
    }

    public interface ILil {
        void IL1Iii(HashMap<String, Drawable> map);

        void ILil();
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public HashMap doInBackground(Object... objArr) {
        Drawable drawableILil;
        HashMap map = (HashMap) objArr[0];
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        try {
            if (this.f25173I1I.ILil(String.valueOf(map.get("icon_key"))) != null) {
                drawableILil = this.f25173I1I.ILil(String.valueOf(map.get("icon_key")));
            } else {
                Drawable drawable = (Drawable) ILil((URL) map.get("icon_key"), executorServiceNewCachedThreadPool).get(this.f25174IL1Iii, TimeUnit.SECONDS);
                this.f25173I1I.m4509IL(String.valueOf(map.get("icon_key")), drawable);
                drawableILil = drawable;
            }
            HashMap map2 = new HashMap();
            map2.put("icon_key", drawableILil);
            return map2;
        } catch (InterruptedException e) {
            e = e;
            e.printStackTrace();
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            e.printStackTrace();
            return null;
        } catch (TimeoutException e3) {
            e = e3;
            e.printStackTrace();
            return null;
        }
    }

    public final Future ILil(URL url, ExecutorService executorService) {
        return executorService.submit(new CallableC0359IL1Iii(url));
    }

    public IL1Iii(ILil iLil) {
        this.f25175ILil = iLil;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(HashMap map) {
        super.onPostExecute(map);
        if (map != null) {
            this.f25175ILil.IL1Iii(map);
        } else {
            this.f25175ILil.ILil();
        }
    }
}
