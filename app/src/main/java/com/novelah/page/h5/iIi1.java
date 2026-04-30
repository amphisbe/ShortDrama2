package com.novelah.page.h5;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.media3.common.MimeTypes;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class iIi1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static void ILil(Bitmap bitmap, String str, Context context) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("description", "This is an image" + System.currentTimeMillis());
        contentValues.put("_display_name", "Image.png" + System.currentTimeMillis());
        contentValues.put("mime_type", MimeTypes.IMAGE_PNG);
        contentValues.put("title", System.currentTimeMillis() + "");
        contentValues.put("relative_path", "DCIM/Camera");
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            Uri uriInsert = contentResolver.insert(uri, contentValues);
            int i = 2131953067;
            i = 2131953067;
            if (uriInsert == null) {
                ILLIi.ILil(context, R$string.saved_fail);
                return;
            }
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStreamOpenOutputStream);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                            ILLIi.ILil(context, R$string.saved_successfully);
                        } catch (IOException e) {
                            e = e;
                            e.printStackTrace();
                            ILLIi.ILil(context, R$string.saved_fail);
                        }
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    ILLIi.ILil(context, R$string.saved_fail);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                            ILLIi.ILil(context, R$string.saved_successfully);
                        } catch (IOException e3) {
                            e = e3;
                            e.printStackTrace();
                            ILLIi.ILil(context, R$string.saved_fail);
                        }
                    }
                }
                i = "android.intent.action.MEDIA_SCANNER_SCAN_FILE";
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriInsert));
            } finally {
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static void IL1Iii(Bitmap bitmap, String str, Context context) {
        String str2;
        if (bitmap != null && str != null && context != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                ILil(bitmap, str, context);
                return;
            }
            if (Build.BRAND.equals("Xiaomi")) {
                str2 = Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera/" + str;
            } else {
                str2 = Environment.getExternalStorageDirectory().getPath() + "/DCIM/" + str;
            }
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                if (bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream)) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    ILLIi.ILil(context, R$string.saved_successfully);
                }
            } catch (Exception e) {
                e.printStackTrace();
                ILLIi.ILil(context, R$string.saved_fail);
            }
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse(AdPayload.FILE_SCHEME + str2)));
            return;
        }
        ILLIi.ILil(context, R$string.saved_fail);
    }
}
