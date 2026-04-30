package LIIiL;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.smartdigimkt.d2.a;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.Objects;
import org.apache.commons.io.FileUtils;

/* JADX INFO: renamed from: LIIiL.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class Ll1 {
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m1919llL1ii(InputStream inputStream, OutputStream outputStream) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                bufferedOutputStream = new BufferedOutputStream(outputStream);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = bufferedInputStream2.read(bArr);
                        if (i == -1) {
                            outputStream.flush();
                            IL1Iii(bufferedInputStream2);
                            IL1Iii(bufferedOutputStream);
                            return true;
                        }
                        outputStream.write(bArr, 0, i);
                    }
                } catch (Exception e) {
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        e.printStackTrace();
                        IL1Iii(bufferedInputStream);
                        IL1Iii(bufferedOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        IL1Iii(bufferedInputStream);
                        IL1Iii(bufferedOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    IL1Iii(bufferedInputStream);
                    IL1Iii(bufferedOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m1920lLi1LL(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
        }
        if (j < 1024) {
            Object objValueOf = String.format("%.2f", Double.valueOf(j));
            double dIL1Iii = iIlLiL.IL1Iii(objValueOf);
            long jRound = Math.round(dIL1Iii);
            StringBuilder sb = new StringBuilder();
            if (jRound - dIL1Iii == 0.0d) {
                objValueOf = Long.valueOf(jRound);
            }
            sb.append(objValueOf);
            sb.append("B");
            return sb.toString();
        }
        if (j < 1048576) {
            Object objValueOf2 = String.format("%.2f", Double.valueOf(j / 1024.0d));
            double dIL1Iii2 = iIlLiL.IL1Iii(objValueOf2);
            long jRound2 = Math.round(dIL1Iii2);
            StringBuilder sb2 = new StringBuilder();
            if (jRound2 - dIL1Iii2 == 0.0d) {
                objValueOf2 = Long.valueOf(jRound2);
            }
            sb2.append(objValueOf2);
            sb2.append("KB");
            return sb2.toString();
        }
        if (j < FileUtils.ONE_GB) {
            Object objValueOf3 = String.format("%.2f", Double.valueOf(j / 1048576.0d));
            double dIL1Iii3 = iIlLiL.IL1Iii(objValueOf3);
            long jRound3 = Math.round(dIL1Iii3);
            StringBuilder sb3 = new StringBuilder();
            if (jRound3 - dIL1Iii3 == 0.0d) {
                objValueOf3 = Long.valueOf(jRound3);
            }
            sb3.append(objValueOf3);
            sb3.append("MB");
            return sb3.toString();
        }
        Object objValueOf4 = String.format("%.2f", Double.valueOf(j / 1.073741824E9d));
        double dIL1Iii4 = iIlLiL.IL1Iii(objValueOf4);
        long jRound4 = Math.round(dIL1Iii4);
        StringBuilder sb4 = new StringBuilder();
        if (jRound4 - dIL1Iii4 == 0.0d) {
            objValueOf4 = Long.valueOf(jRound4);
        }
        sb4.append(objValueOf4);
        sb4.append("GB");
        return sb4.toString();
    }

    public static void IL1Iii(Closeable closeable) {
        if (closeable instanceof Closeable) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean ILL(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m1912ILl(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 2;
        BitmapFactory.decodeFile(str, options);
        return options.outWidth > 0 && options.outHeight > 0;
    }

    public static String Ilil(long j) {
        double d;
        String str;
        if (j < 0) {
            throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
        }
        if (j < 1000) {
            d = j;
            str = "";
        } else if (j < 1000000) {
            d = j / 1000.0d;
            str = "KB";
        } else if (j < 1000000000) {
            d = j / 1000000.0d;
            str = "MB";
        } else {
            d = j / 1.0E9d;
            str = "GB";
        }
        Object objValueOf = String.format(new Locale(a.S), "%.2f", Double.valueOf(d));
        StringBuilder sb = new StringBuilder();
        if (Math.round(iIlLiL.IL1Iii(objValueOf)) - iIlLiL.IL1Iii(objValueOf) == 0.0d) {
            objValueOf = Long.valueOf(Math.round(iIlLiL.IL1Iii(objValueOf)));
        }
        sb.append(objValueOf);
        sb.append(str);
        return sb.toString();
    }

    public static boolean Lil(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static Uri LlLI1(Context context, File file) {
        return Build.VERSION.SDK_INT > 23 ? FileProvider.getUriForFile(context, context.getPackageName() + ".luckProvider", file) : Uri.fromFile(file);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m1917iILLL1(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            } catch (IllegalArgumentException e) {
                String.format(Locale.getDefault(), "getDataColumn: _data - [%s]", e.getMessage());
                if (cursorQuery == null) {
                    return "";
                }
            }
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                cursorQuery.close();
                return string;
            }
            if (cursorQuery == null) {
                return "";
            }
            cursorQuery.close();
            return "";
        } finally {
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m1918lIiI(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m1921il(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static File I1I(Context context, int i, String str, String str2, String str3) {
        return m1913IL(context, i, str, str2, str3);
    }

    public static File ILil(Context context, int i, String str, String str2, String str3) {
        return I1I(context, i, str, str2, str3);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static File m1913IL(Context context, int i, String str, String str2, String str3) {
        File file;
        File fileM1916L11I;
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str3)) {
            if (TextUtils.equals("mounted", Environment.getExternalStorageState())) {
                fileM1916L11I = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
                StringBuilder sb = new StringBuilder();
                sb.append(fileM1916L11I.getAbsolutePath());
                String str4 = File.separator;
                sb.append(str4);
                sb.append("Camera");
                sb.append(str4);
                file = new File(sb.toString());
            } else {
                fileM1916L11I = m1916L11I(applicationContext, i);
                file = new File(fileM1916L11I.getAbsolutePath() + File.separator);
            }
            if (!fileM1916L11I.exists()) {
                fileM1916L11I.mkdirs();
            }
        } else {
            File file2 = new File(str3);
            File parentFile = file2.getParentFile();
            Objects.requireNonNull(parentFile);
            if (!parentFile.exists()) {
                file2.getParentFile().mkdirs();
            }
            file = file2;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (i != 2) {
            if (i != 3) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = BrandSafetyUtils.a;
                }
                if (zIsEmpty) {
                    str = IL.I1I("IMG_") + str2;
                }
                return new File(file, str);
            }
            if (zIsEmpty) {
                str = IL.I1I("AUD_") + ".amr";
            }
            return new File(file, str);
        }
        if (zIsEmpty) {
            str = IL.I1I("VID_") + ".mp4";
        }
        return new File(file, str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m1914IiL(Context context, Uri uri) {
        Context applicationContext = context.getApplicationContext();
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(applicationContext, uri)) {
            if (ILL(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    if (lIiI.m1928lLi1LL()) {
                        return applicationContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES) + "/" + strArrSplit[1];
                    }
                    return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                }
                return "";
            }
            if (m1921il(uri)) {
                return m1917iILLL1(applicationContext, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), iIlLiL.Ilil(DocumentsContract.getDocumentId(uri))), null, null);
            }
            if (Lil(uri)) {
                String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                String str = strArrSplit2[0];
                if ("image".equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return m1917iILLL1(applicationContext, uri2, "_id=?", new String[]{strArrSplit2[1]});
            }
            return "";
        }
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            if (m1918lIiI(uri)) {
                return uri.getLastPathSegment();
            }
            return m1917iILLL1(applicationContext, uri, null, null);
        }
        if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return "";
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m1915Ll1(String str) {
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static File m1916L11I(Context context, int i) {
        return new File(IiL.ILil(context, i));
    }
}
