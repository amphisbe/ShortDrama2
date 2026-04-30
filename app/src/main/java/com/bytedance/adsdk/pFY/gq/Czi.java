package com.bytedance.adsdk.pFY.gq;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi {
    private final jK gb;

    public Pair<ax, InputStream> gb(String str) {
        try {
            File filePFY = pFY(str);
            if (filePFY == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(filePFY);
            ax axVar = filePFY.getAbsolutePath().endsWith(".zip") ? ax.ZIP : ax.JSON;
            filePFY.getAbsolutePath();
            return new Pair<>(axVar, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    private File pFY(String str) throws FileNotFoundException {
        File file = new File(gb(), gb(str, ax.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(gb(), gb(str, ax.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public Czi(jK jKVar) {
        this.gb = jKVar;
    }

    public File gb(String str, InputStream inputStream, ax axVar) throws IOException {
        File file = new File(gb(), gb(str, axVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    public void gb(String str, ax axVar) {
        File file = new File(gb(), gb(str, axVar, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        file2.toString();
        if (zRenameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }

    private File gb() {
        File fileGb = this.gb.gb();
        if (fileGb.isFile()) {
            fileGb.delete();
        }
        if (!fileGb.exists()) {
            fileGb.mkdirs();
        }
        return fileGb;
    }

    private static String gb(String str, ax axVar, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? axVar.gb() : axVar.ax);
        return sb.toString();
    }
}
