package com.safedk.android.analytics.brandsafety;

import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Parcelable;
import com.safedk.android.SafeDK;
import com.safedk.android.a.g;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class x {
    private static final String a = "VideoFrameManager";
    private static x b = null;
    private static final String d = "video/";
    private static final int e = 2000000;
    private static final String f = "ve";
    private static final String g = "vurl";
    private static final String h = "sam";
    private static final String i = "ft";
    private static final String j = "tt";
    private static final String k = "w";
    private static final String l = "h";
    private static final String m = "cq";
    private static final String n = "siok";
    private static final String o = "rp";
    private static final String p = "sz";
    private static final String q = "iurl";
    private static final String r = "key_prefix";
    private static final String s = "key";
    private static final String t = "gcs_params";
    private static final String u = "headers";
    private static final String v = "upload_url";
    private final ScheduledExecutorService c = Executors.newScheduledThreadPool(1);

    private x() {
        b();
    }

    public static x a() {
        if (b == null) {
            b = new x();
        }
        return b;
    }

    private void b() {
        AppLovinBridge.registerListener(AppLovinBridge.b, new com.safedk.android.analytics.b() { // from class: com.safedk.android.analytics.brandsafety.x.1
            @Override // com.safedk.android.analytics.b
            public void a(String str, final Bundle bundle) {
                Logger.d(x.a, "response received");
                x.this.c.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.x.1.1
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        if (bundle.containsKey(x.f)) {
                            new File(SafeDK.getInstance().ah()).mkdirs();
                            x.b(bundle, false, "");
                            x.b(new File(SafeDK.getInstance().af()));
                        }
                    }
                });
            }
        });
    }

    public void a(final String str, final String str2) {
        this.c.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.x.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                new File(SafeDK.getInstance().ah()).mkdirs();
                Bundle bundleB = x.b(str);
                Logger.d(x.a, "shake menu simulation - start date= ", new Date(System.currentTimeMillis()));
                x.b(bundleB, true, str2);
                Logger.d(x.a, "shake menu simulation - end date= ", new Date(System.currentTimeMillis()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle b(String str) {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle.putBundle(f, bundle2);
        bundle2.putString(g, str);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(a(0.0d, -1.0d, 667, 667, 0.8d, false));
        bundle2.putParcelableArrayList(h, arrayList);
        return bundle;
    }

    private static Bundle a(double d2, double d3, int i2, int i3, double d4, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putDouble(i, d2);
        bundle.putDouble("tt", d3);
        bundle.putInt(k, i2);
        bundle.putInt("h", i3);
        bundle.putDouble(m, d4);
        bundle.putBoolean(n, z);
        bundle.putBundle(o, new Bundle());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01dd, code lost:
    
        com.safedk.android.utils.Logger.d(com.safedk.android.analytics.brandsafety.x.a, "handle stats reported response - stop if okay set to true. stopping process, discard next frames.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.os.Bundle r29, boolean r30, java.lang.String r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.x.b(android.os.Bundle, boolean, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                b(file2);
            }
        }
        file.delete();
    }

    private static String a(long j2, String str) {
        return SafeDK.getInstance().ah() + "videoFrameImage_" + str + "_" + j2 + BrandSafetyUtils.a;
    }

    private static void a(String str, Bundle bundle, Bundle bundle2) {
        Logger.d(a, "report video frame upload event - frame file path= ", str);
        String string = bundle.getString(r);
        String string2 = bundle.getString("key");
        Bundle bundle3 = bundle.getBundle(t);
        g.a aVarA = null;
        Bundle bundle4 = bundle3 != null ? bundle3.getBundle(u) : null;
        String string3 = bundle3 != null ? bundle3.getString(v) : null;
        bundle2.putString(q, string + string2);
        try {
            aVarA = new com.safedk.android.a.c(str, (String) null, SafeDK.getInstance().L(), new FileUploadManager.b(string, string2, bundle4, string3)).a();
            Logger.d(a, "report video frame upload event - image upload response= ", aVarA);
        } catch (IOException e2) {
            Logger.d(a, "report video frame upload event - exception= ", e2);
        }
        if (aVarA != null) {
            AppLovinBridge.reportVideoFrameUploadEvent(bundle2, g.a());
        }
    }

    private static Bundle a(String str, String str2, Bundle bundle, double d2, int i2, int i3) {
        Bundle bundle2 = new Bundle();
        try {
            bundle2.putLong(p, BrandSafetyUtils.c(str));
            bundle2.putString(g, str2);
            bundle2.putBundle(o, bundle);
            bundle2.putDouble(i, d2);
            bundle2.putInt(k, i2);
            bundle2.putInt("h", i3);
            return bundle2;
        } catch (Exception e2) {
            Logger.d(a, "generate report bundle - exception= ", e2);
            return null;
        }
    }

    private static Bitmap a(Bitmap bitmap, int i2, int i3) {
        if (bitmap == null || i2 <= 0 || i3 <= 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= i2 && height <= i3) {
            return bitmap;
        }
        float f2 = width;
        float f3 = height;
        float fMin = Math.min(i2 / f2, i3 / f3);
        return Bitmap.createScaledBitmap(bitmap, Math.round(f2 * fMin), Math.round(f3 * fMin), true);
    }

    private static int a(MediaExtractor mediaExtractor) {
        for (int i2 = 0; i2 < mediaExtractor.getTrackCount(); i2++) {
            String string = mediaExtractor.getTrackFormat(i2).getString("mime");
            if (string != null && string.startsWith(d)) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[LOOP:0: B:3:0x0006->B:21:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long a(android.media.MediaExtractor r12, long r13) {
        /*
            r0 = -1
            r2 = 0
            r3 = r0
        L6:
            long r5 = r12.getSampleTime()
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 >= 0) goto L13
            r10 = r0
            r8 = r3
            goto L2f
        L13:
            boolean r7 = b(r12)
            if (r7 == 0) goto L23
            int r7 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r7 > 0) goto L1f
            r3 = r5
            goto L23
        L1f:
            r8 = r3
            r10 = r5
            goto L2f
        L23:
            r12.advance()
            int r2 = r2 + 1
            r5 = 2000000(0x1e8480, float:2.802597E-39)
            if (r2 <= r5) goto L35
            r10 = r0
            r8 = r3
        L2f:
            r6 = r13
            long r12 = a(r6, r8, r10)
            return r12
        L35:
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.x.a(android.media.MediaExtractor, long):long");
    }

    private static boolean b(MediaExtractor mediaExtractor) {
        int sampleFlags = mediaExtractor.getSampleFlags() & 1;
        return (sampleFlags == 0 && sampleFlags == 0) ? false : true;
    }

    private static long a(long j2, long j3, long j4) {
        if (j3 >= 0 || j4 >= 0) {
            return j3 < 0 ? j4 : (j4 >= 0 && Math.abs(j2 - j3) > Math.abs(j4 - j2)) ? j4 : j3;
        }
        return -1L;
    }

    private static MediaMetadataRetriever c(File file) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            return mediaMetadataRetriever;
        } catch (Exception e2) {
            Logger.d(a, "get media metadata retriever - exception= ", e2);
            return null;
        }
    }

    private static Bitmap a(MediaMetadataRetriever mediaMetadataRetriever, long j2) {
        try {
            return mediaMetadataRetriever.getFrameAtTime(j2, 2);
        } catch (Exception e2) {
            Logger.d(a, "get closest key frame bitmap - exception= ", e2);
            return null;
        }
    }

    private static long a(double d2) {
        return (long) (d2 * 1000000.0d);
    }

    private static void c(MediaExtractor mediaExtractor) {
        if (mediaExtractor == null) {
            return;
        }
        try {
            mediaExtractor.release();
        } catch (Exception e2) {
        }
    }
}
