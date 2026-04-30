package LIIiL;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.safedk.android.analytics.events.RedirectEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLConnection;
import liliiL1.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ILL {

    public class IL1Iii extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ String f22440LLL;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final /* synthetic */ LliLiLl.ILil f1320iI1iI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ Context f1321lliiI1;

        public IL1Iii(Context context, String str, LliLiLl.ILil iLil) {
            this.f1321lliiI1 = context;
            this.f22440LLL = str;
            this.f1320iI1iI = iLil;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public p095iIlI.ILil mo1902IL() {
            return ILL.m1900lLi1LL(this.f1321lliiI1, this.f22440LLL);
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(p095iIlI.ILil iLil) {
            liliiL1.IL1Iii.Ilil(this);
            LliLiLl.ILil iLil2 = this.f1320iI1iI;
            if (iLil2 != null) {
                iLil2.IL1Iii(iLil);
            }
        }
    }

    public class ILil extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ String f22441LLL;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final /* synthetic */ LliLiLl.ILil f1322iI1iI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ Context f1323lliiI1;

        public ILil(Context context, String str, LliLiLl.ILil iLil) {
            this.f1323lliiI1 = context;
            this.f22441LLL = str;
            this.f1322iI1iI = iLil;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public p095iIlI.ILil mo1902IL() {
            return ILL.m1896Ll1(this.f1323lliiI1, this.f22441LLL);
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(p095iIlI.ILil iLil) {
            liliiL1.IL1Iii.Ilil(this);
            LliLiLl.ILil iLil2 = this.f1322iI1iI;
            if (iLil2 != null) {
                iLil2.IL1Iii(iLil);
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m1893ILl(int i, int i2) {
        return i > 0 && i2 > 0 && i2 > i * 3;
    }

    public static String I1I(String str) {
        File file = new File(str);
        return file.getParentFile() != null ? file.getParentFile().getName() : "Camera";
    }

    public static Bundle IL1Iii(String str, String[] strArr, int i, int i2, String str2) {
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 26) {
            bundle.putString("android:query-arg-sql-selection", str);
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
            bundle.putString("android:query-arg-sql-sort-order", str2);
            if (lIiI.m1927iILLL1()) {
                bundle.putString("android:query-arg-sql-limit", i + " offset " + i2);
            }
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int Ilil(android.content.Context r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "%"
            r1 = -1
            r2 = 0
            java.lang.String r6 = "_data like ?"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r3.<init>()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r3.append(r0)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r3.append(r10)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r3.append(r0)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            java.lang.String r10 = r3.toString()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            java.lang.String[] r7 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            boolean r10 = LIIiL.lIiI.m1927iILLL1()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r0 = 1
            if (r10 == 0) goto L40
            java.lang.String r10 = "_id DESC"
            r3 = 0
            android.os.Bundle r10 = IL1Iii(r6, r7, r0, r3, r10)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            android.content.Context r9 = r9.getApplicationContext()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            android.database.Cursor r9 = p052LLIl11l.I1I.IL1Iii(r9, r3, r2, r10, r2)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
        L38:
            r2 = r9
            goto L52
        L3a:
            r0 = move-exception
            r9 = r0
            goto L8e
        L3d:
            r0 = move-exception
            r9 = r0
            goto L85
        L40:
            java.lang.String r8 = "_id DESC limit 1 offset 0"
            android.content.Context r9 = r9.getApplicationContext()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            android.content.ContentResolver r3 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            android.net.Uri r4 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r5 = 0
            android.database.Cursor r9 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            goto L38
        L52:
            if (r2 == 0) goto L7f
            int r9 = r2.getCount()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            if (r9 <= 0) goto L7f
            boolean r9 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            if (r9 == 0) goto L7f
            java.lang.String r9 = "_id"
            int r9 = r2.getColumnIndex(r9)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            int r9 = r2.getInt(r9)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            java.lang.String r10 = "date_added"
            int r10 = r2.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            long r3 = r2.getLong(r10)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            int r10 = LIIiL.IL.IL1Iii(r3)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            if (r10 > r0) goto L7b
            r1 = r9
        L7b:
            r2.close()
            return r1
        L7f:
            if (r2 == 0) goto L84
            r2.close()
        L84:
            return r1
        L85:
            r9.printStackTrace()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L8d
            r2.close()
        L8d:
            return r1
        L8e:
            if (r2 == 0) goto L93
            r2.close()
        L93:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: LIIiL.ILL.Ilil(android.content.Context, java.lang.String):int");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static p095iIlI.ILil m1894IL(Context context, String str) {
        p095iIlI.ILil iLil = new p095iIlI.ILil();
        if (!p026I1L.I1I.m1092iILLL1(str)) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    try {
                        if (p026I1L.I1I.I1I(str)) {
                            mediaMetadataRetriever.setDataSource(context, Uri.parse(str));
                        } else {
                            mediaMetadataRetriever.setDataSource(str);
                        }
                        iLil.m10167IL(iIlLiL.Ilil(mediaMetadataRetriever.extractMetadata(9)));
                        mediaMetadataRetriever.release();
                        return iLil;
                    } catch (Throwable th) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    mediaMetadataRetriever.release();
                    return iLil;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return iLil;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static p095iIlI.ILil m1896Ll1(Context context, String str) {
        int iI1I;
        int iI1I2;
        p095iIlI.ILil iLil = new p095iIlI.ILil();
        if (!p026I1L.I1I.m1092iILLL1(str)) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    try {
                        if (p026I1L.I1I.I1I(str)) {
                            mediaMetadataRetriever.setDataSource(context, Uri.parse(str));
                        } else {
                            mediaMetadataRetriever.setDataSource(str);
                        }
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
                        if (TextUtils.equals("90", strExtractMetadata) || TextUtils.equals("270", strExtractMetadata)) {
                            int iI1I3 = iIlLiL.I1I(mediaMetadataRetriever.extractMetadata(18));
                            iI1I = iI1I3;
                            iI1I2 = iIlLiL.I1I(mediaMetadataRetriever.extractMetadata(19));
                        } else {
                            iI1I2 = iIlLiL.I1I(mediaMetadataRetriever.extractMetadata(18));
                            iI1I = iIlLiL.I1I(mediaMetadataRetriever.extractMetadata(19));
                        }
                        iLil.m10168iILLL1(iI1I2);
                        iLil.Ilil(iI1I);
                        iLil.m10169lLi1LL(strExtractMetadata);
                        iLil.m10167IL(iIlLiL.Ilil(mediaMetadataRetriever.extractMetadata(9)));
                        mediaMetadataRetriever.release();
                        return iLil;
                    } catch (Exception e) {
                        e.printStackTrace();
                        mediaMetadataRetriever.release();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        }
        return iLil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1898iILLL1(Context context, String str, LliLiLl.ILil iLil) {
        liliiL1.IL1Iii.m13196IiL(new IL1Iii(context, str, iLil));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m1899lIiI(Context context, String str, LliLiLl.ILil iLil) {
        liliiL1.IL1Iii.m13196IiL(new ILil(context, str, iLil));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static p095iIlI.ILil m1900lLi1LL(Context context, String str) {
        p095iIlI.ILil iLil = new p095iIlI.ILil();
        if (!p026I1L.I1I.m1092iILLL1(str)) {
            InputStream inputStream = null;
            try {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    InputStream inputStreamIL1Iii = p026I1L.I1I.I1I(str) ? p159liIlil.ILil.IL1Iii(context, Uri.parse(str)) : new FileInputStream(str);
                    try {
                        BitmapFactory.decodeStream(inputStreamIL1Iii, null, options);
                        iLil.m10168iILLL1(options.outWidth);
                        iLil.Ilil(options.outHeight);
                        Ll1.IL1Iii(inputStreamIL1Iii);
                        return iLil;
                    } catch (Exception e) {
                        inputStream = inputStreamIL1Iii;
                        e = e;
                        e.printStackTrace();
                        Ll1.IL1Iii(inputStream);
                        return iLil;
                    } catch (Throwable th) {
                        inputStream = inputStreamIL1Iii;
                        th = th;
                        Ll1.IL1Iii(inputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return iLil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Long[] m1901il(Context context, String str) {
        Long[] lArr = {0L, 0L};
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {"%" + str + "%"};
                cursorQuery = lIiI.m1927iILLL1() ? context.getContentResolver().query(MediaStore.Files.getContentUri(RedirectEvent.h), null, IL1Iii("_data like ?", strArr, 1, 0, "_id DESC"), null) : context.getContentResolver().query(MediaStore.Files.getContentUri(RedirectEvent.h), null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    lArr[0] = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                    lArr[1] = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id")));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return lArr;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return lArr;
        } finally {
        }
    }

    public static String ILL(long j, String str) {
        Uri contentUri;
        if (p026I1L.I1I.m1089IiL(str)) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (p026I1L.I1I.m1091L11I(str)) {
            contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else if (p026I1L.I1I.m1088IL(str)) {
            contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MediaStore.Files.getContentUri(RedirectEvent.h);
        }
        return ContentUris.withAppendedId(contentUri, j).toString();
    }

    public static void ILil(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && p026I1L.I1I.I1I(str)) {
                context.getContentResolver().delete(Uri.parse(str), null, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m1895IiL(File file) {
        return URLConnection.getFileNameMap().getContentTypeFor(file.getName());
    }

    public static void Lil(Context context, int i) {
        try {
            context.getApplicationContext().getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{Long.toString(i)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m1897L11I(String str) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str).toLowerCase());
        if (TextUtils.isEmpty(mimeTypeFromExtension)) {
            mimeTypeFromExtension = m1895IiL(new File(str));
        }
        if (TextUtils.isEmpty(mimeTypeFromExtension)) {
            return "image/jpeg";
        }
        return mimeTypeFromExtension;
    }
}
