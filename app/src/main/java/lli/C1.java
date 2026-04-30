package llI;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.IL1Iii;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import p073L1l.ILil;

/* JADX INFO: renamed from: llI.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C1 {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final lL f17335lLi1LL = new lL();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f31488I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lL f31489IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final l f31490ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f31491Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ContentResolver f17336IL;

    public C1(List list, l lVar, ILil iLil, ContentResolver contentResolver) {
        this(list, f17335lLi1LL, lVar, iLil, contentResolver);
    }

    public int IL1Iii(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f17336IL.openInputStream(uri);
                int iILil = IL1Iii.ILil(this.f31491Ilil, inputStreamOpenInputStream, this.f31488I1I);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return iILil;
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException | NullPointerException unused3) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Objects.toString(uri);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused4) {
                return -1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String ILil(android.net.Uri r5) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            llI.丨l丨 r1 = r4.f31490ILil     // Catch: java.lang.Throwable -> L21 java.lang.SecurityException -> L23
            android.database.Cursor r1 = r1.IL1Iii(r5)     // Catch: java.lang.Throwable -> L21 java.lang.SecurityException -> L23
            if (r1 == 0) goto L1b
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L18 java.lang.SecurityException -> L24
            if (r2 == 0) goto L1b
            r2 = 0
            java.lang.String r5 = r1.getString(r2)     // Catch: java.lang.Throwable -> L18 java.lang.SecurityException -> L24
            r1.close()
            return r5
        L18:
            r5 = move-exception
            r0 = r1
            goto L36
        L1b:
            if (r1 == 0) goto L20
            r1.close()
        L20:
            return r0
        L21:
            r5 = move-exception
            goto L36
        L23:
            r1 = r0
        L24:
            java.lang.String r2 = "ThumbStreamOpener"
            r3 = 3
            boolean r2 = android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto L30
            java.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L18
        L30:
            if (r1 == 0) goto L35
            r1.close()
        L35:
            return r0
        L36:
            if (r0 == 0) goto L3b
            r0.close()
        L3b:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: llI.C1.ILil(android.net.Uri):java.lang.String");
    }

    public C1(List list, lL lLVar, l lVar, ILil iLil, ContentResolver contentResolver) {
        this.f31489IL1Iii = lLVar;
        this.f31490ILil = lVar;
        this.f31488I1I = iLil;
        this.f17336IL = contentResolver;
        this.f31491Ilil = list;
    }

    public final boolean I1I(File file) {
        return this.f31489IL1Iii.IL1Iii(file) && 0 < this.f31489IL1Iii.I1I(file);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InputStream m13460IL(Uri uri) throws Throwable {
        String strILil = ILil(uri);
        if (TextUtils.isEmpty(strILil)) {
            return null;
        }
        File fileILil = this.f31489IL1Iii.ILil(strILil);
        if (!I1I(fileILil)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileILil);
        try {
            return this.f17336IL.openInputStream(uriFromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e));
        }
    }
}
