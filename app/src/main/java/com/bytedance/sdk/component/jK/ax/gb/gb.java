package com.bytedance.sdk.component.jK.ax.gb;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import androidx.media3.exoplayer.DefaultLoadControl;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb implements com.bytedance.sdk.component.jK.pFY, Cloneable {
    private static volatile com.bytedance.sdk.component.jK.pFY cHk;
    private boolean ax;
    private long gb;
    private boolean gq;
    private File jK;
    private int pFY;

    public gb(int i, long j, File file) {
        this(i, j, i != 0, j != 0, file);
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public int ax() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean cHk() {
        return false;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public long gb() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public int gq() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean id() {
        return true;
    }

    public gb(int i, long j, boolean z, boolean z2, File file) {
        this.gb = j;
        this.pFY = i;
        this.ax = z;
        this.gq = z2;
        this.jK = file;
    }

    public static com.bytedance.sdk.component.jK.pFY LQ() {
        return cHk;
    }

    public static void gb(Context context, com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy != null) {
            cHk = pfy;
        } else {
            cHk = gb(new File(context.getCacheDir(), "image"));
        }
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean Czi() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public File Ofk() {
        return this.jK;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean jK() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public int pFY() {
        return this.pFY;
    }

    private static long Is() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static com.bytedance.sdk.component.jK.pFY gb(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (cHk == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            jMin = Math.min(Is() / 16, 41943040L);
        } else {
            iMin = Math.min(cHk.pFY() / 2, 31457280);
            jMin = Math.min(cHk.gb() / 2, 41943040L);
        }
        return new gb(Math.max(iMin, DefaultLoadControl.DEFAULT_IMAGE_BUFFER_SIZE), Math.max(jMin, 20971520L), file);
    }
}
