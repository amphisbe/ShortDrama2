package LIIiL;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import java.io.File;
import p026I1L.lLi1LL;

/* JADX INFO: renamed from: LIIiL.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC1255il {
    public static Uri I1I(Context context, lLi1LL lli1ll) {
        String str;
        if (TextUtils.isEmpty(lli1ll.f666iI1iI)) {
            str = "";
        } else if (lli1ll.f21865ILil) {
            str = lli1ll.f666iI1iI;
        } else {
            str = System.currentTimeMillis() + "_" + lli1ll.f666iI1iI;
        }
        if (lIiI.m1928lLi1LL() && TextUtils.isEmpty(lli1ll.f688li11)) {
            Uri uriIlil = Ilil(context, str, lli1ll.f686lLi1LL);
            lli1ll.f656LIl = uriIlil != null ? uriIlil.toString() : "";
            return uriIlil;
        }
        File fileILil = Ll1.ILil(context, 1, str, lli1ll.f652IL, lli1ll.f688li11);
        lli1ll.f656LIl = fileILil.getAbsolutePath();
        return Ll1.LlLI1(context, fileILil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Uri m1938IL(Context context, lLi1LL lli1ll) {
        String str;
        if (TextUtils.isEmpty(lli1ll.f645I1L11L)) {
            str = "";
        } else if (lli1ll.f21865ILil) {
            str = lli1ll.f645I1L11L;
        } else {
            str = System.currentTimeMillis() + "_" + lli1ll.f645I1L11L;
        }
        if (lIiI.m1928lLi1LL() && TextUtils.isEmpty(lli1ll.f688li11)) {
            Uri uriM1939lLi1LL = m1939lLi1LL(context, str, lli1ll.f669iILLL1);
            lli1ll.f656LIl = uriM1939lLi1LL != null ? uriM1939lLi1LL.toString() : "";
            return uriM1939lLi1LL;
        }
        File fileILil = Ll1.ILil(context, 2, str, lli1ll.f21866Ilil, lli1ll.f688li11);
        lli1ll.f656LIl = fileILil.getAbsolutePath();
        return Ll1.LlLI1(context, fileILil);
    }

    public static ContentValues IL1Iii(String str, String str2) {
        String strM1923iILLL1 = iIlLiL.m1923iILLL1(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(mo.ono) == -1) {
            contentValues.put("_display_name", IL.I1I("IMG_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(mo.ono)), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("video")) {
            str2 = "image/jpeg";
        }
        contentValues.put("mime_type", str2);
        if (lIiI.m1928lLi1LL()) {
            contentValues.put("datetaken", strM1923iILLL1);
            contentValues.put("relative_path", "DCIM/Camera");
        }
        return contentValues;
    }

    public static ContentValues ILil(String str, String str2) {
        String strM1923iILLL1 = iIlLiL.m1923iILLL1(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(mo.ono) == -1) {
            contentValues.put("_display_name", IL.I1I("VID_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(mo.ono)), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("image")) {
            str2 = "video/mp4";
        }
        contentValues.put("mime_type", str2);
        if (lIiI.m1928lLi1LL()) {
            contentValues.put("datetaken", strM1923iILLL1);
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
        }
        return contentValues;
    }

    public static Uri Ilil(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        ContentValues contentValuesIL1Iii = IL1Iii(str, str2);
        if (externalStorageState.equals("mounted")) {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValuesIL1Iii);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.INTERNAL_CONTENT_URI, contentValuesIL1Iii);
        }
        return uriArr[0];
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Uri m1939lLi1LL(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        ContentValues contentValuesILil = ILil(str, str2);
        if (externalStorageState.equals("mounted")) {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValuesILil);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.INTERNAL_CONTENT_URI, contentValuesILil);
        }
        return uriArr[0];
    }
}
