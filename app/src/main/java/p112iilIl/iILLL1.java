package p112iilIl;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.media3.common.MimeTypes;
import com.thinkup.core.common.n.mo;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;

/* JADX INFO: renamed from: iilI丨l丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final SimpleDateFormat f30295IL1Iii = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m10547lL(InputStream inputStream, OutputStream outputStream) throws Throwable {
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
                            IL1Iii.I1I(bufferedInputStream2);
                            IL1Iii.I1I(bufferedOutputStream);
                            return true;
                        }
                        outputStream.write(bArr, 0, i);
                    }
                } catch (Exception e) {
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        e.printStackTrace();
                        IL1Iii.I1I(bufferedInputStream);
                        IL1Iii.I1I(bufferedOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        IL1Iii.I1I(bufferedInputStream);
                        IL1Iii.I1I(bufferedOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    IL1Iii.I1I(bufferedInputStream);
                    IL1Iii.I1I(bufferedOutputStream);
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

    public static boolean ILL(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m10536ILl(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m10537IL(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L34 java.lang.IllegalArgumentException -> L37
            r6 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L34 java.lang.IllegalArgumentException -> L37
            if (r8 == 0) goto L2e
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L27 java.lang.IllegalArgumentException -> L2b
            if (r9 == 0) goto L2e
            int r9 = r8.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L27 java.lang.IllegalArgumentException -> L2b
            java.lang.String r9 = r8.getString(r9)     // Catch: java.lang.Throwable -> L27 java.lang.IllegalArgumentException -> L2b
            r8.close()
            return r9
        L27:
            r0 = move-exception
            r9 = r0
            r7 = r8
            goto L51
        L2b:
            r0 = move-exception
            r9 = r0
            goto L3a
        L2e:
            if (r8 == 0) goto L50
        L30:
            r8.close()
            goto L50
        L34:
            r0 = move-exception
            r9 = r0
            goto L51
        L37:
            r0 = move-exception
            r9 = r0
            r8 = r7
        L3a:
            java.util.Locale r10 = java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> L27
            java.lang.String r11 = "getDataColumn: _data - [%s]"
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L27
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L27
            r1 = 0
            r0[r1] = r9     // Catch: java.lang.Throwable -> L27
            java.lang.String.format(r10, r11, r0)     // Catch: java.lang.Throwable -> L27
            if (r8 == 0) goto L50
            goto L30
        L50:
            return r7
        L51:
            if (r7 == 0) goto L56
            r7.close()
        L56:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p112iilIl.iILLL1.m10537IL(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m10538IiL(Context context, boolean z, Uri uri) {
        if (!z) {
            return "";
        }
        String strM10545lLi1LL = m10545lLi1LL(context, uri);
        return m10542lIiI(strM10545lLi1LL) ? ".gif" : iIlLiL(strM10545lLi1LL) ? ".webp" : "";
    }

    public static boolean Lil(String str) {
        return str != null && str.startsWith("audio");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m10539Ll1(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m10540L11I(Context context, boolean z, Uri uri) {
        if (!z) {
            return ".jpeg";
        }
        String strM10545lLi1LL = m10545lLi1LL(context, uri);
        return m10542lIiI(strM10545lLi1LL) ? ".gif" : iIlLiL(strM10545lLi1LL) ? ".webp" : ".jpeg";
    }

    public static boolean iIlLiL(String str) {
        if (str != null) {
            return str.equals(MimeTypes.IMAGE_WEBP) || str.equals("image/WEBP");
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m10542lIiI(String str) {
        if (str != null) {
            return str.equals("image/gif") || str.equals("image/GIF");
        }
        return false;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m10543lIlii(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m10544llL1ii(String str) {
        return str != null && str.startsWith("video");
    }

    public static Uri I11li1(Context context, boolean z, Uri uri, Uri uri2) {
        String strM10538IiL;
        String path;
        try {
            strM10538IiL = m10538IiL(context, z, uri);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(strM10538IiL)) {
            if (m10546il(uri2.toString())) {
                path = uri2.toString();
            } else {
                path = uri2.getPath();
            }
            String strReplace = path.replace(path.substring(path.lastIndexOf(mo.ono)), strM10538IiL);
            if (m10546il(strReplace)) {
                return Uri.parse(strReplace);
            }
            return Uri.fromFile(new File(strReplace));
        }
        return uri2;
    }

    public static String I1I(String str) {
        return str + f30295IL1Iii.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static void IL1Iii(String str, String str2) throws Throwable {
        Throwable th;
        FileChannel channel;
        FileChannel channel2;
        if (!str.equalsIgnoreCase(str2)) {
            FileChannel fileChannel = null;
            try {
                channel2 = new FileInputStream(new File(str)).getChannel();
                try {
                    channel = new FileOutputStream(new File(str2)).getChannel();
                } catch (Throwable th2) {
                    th = th2;
                    channel = null;
                }
            } catch (Throwable th3) {
                th = th3;
                channel = null;
            }
            try {
                channel2.transferTo(0L, channel2.size(), channel);
                channel2.close();
                if (channel != null) {
                    channel.close();
                }
            } catch (Throwable th4) {
                th = th4;
                fileChannel = channel2;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                if (channel != null) {
                    channel.close();
                    throw th;
                }
                throw th;
            }
        }
    }

    public static String ILil() {
        return f30295IL1Iii.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static String Ilil(Uri uri) {
        if (!m10546il(uri.toString()) && !LlLI1(uri.toString())) {
            return uri.getPath();
        }
        return uri.toString();
    }

    public static boolean LlLI1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("http") && !str.startsWith("https") && !str.startsWith("/http") && !str.startsWith("/https")) {
            return false;
        }
        return true;
    }

    public static boolean iIi1(String str) {
        if (!TextUtils.isEmpty(str) && str.toLowerCase().endsWith(".mp4")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m10541iILLL1(Context context, Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (m10539Ll1(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                }
            } else if (ILL(uri)) {
                String documentId = DocumentsContract.getDocumentId(uri);
                if (!TextUtils.isEmpty(documentId)) {
                    try {
                        return m10537IL(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
                    } catch (NumberFormatException e) {
                        e.getMessage();
                        return null;
                    }
                }
            } else if (m10543lIlii(uri)) {
                String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                String str = strArrSplit2[0];
                if ("image".equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return m10537IL(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                if (m10536ILl(uri)) {
                    return uri.getLastPathSegment();
                }
                return m10537IL(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m10545lLi1LL(Context context, Uri uri) {
        if (uri.getScheme().equals("content")) {
            return context.getContentResolver().getType(uri);
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m10546il(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }
}
