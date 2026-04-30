package com.bytedance.sdk.component.jK.gq.ax.gb;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY implements com.bytedance.sdk.component.jK.pFY, Cloneable {
    private static volatile com.bytedance.sdk.component.jK.pFY id;
    private boolean Czi;
    private File Ofk;
    private int ax;
    private boolean cHk;
    private long gb;
    private int gq;
    private boolean jK;
    private int pFY;

    public pFY(int i, int i2, int i3, long j, File file) {
        this(i, i2, i3, j, i2 != 0, j != 0, file);
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public long gb() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean id() {
        return true;
    }

    public pFY(int i, int i2, int i3, long j, boolean z, boolean z2, File file) {
        this.gb = j;
        this.pFY = i;
        this.ax = i2;
        this.gq = i3;
        this.jK = z;
        this.cHk = z2;
        this.Ofk = file;
        this.Czi = i3 != 0;
    }

    public static com.bytedance.sdk.component.jK.pFY LQ() {
        return id;
    }

    public static void gb(Context context, com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy != null) {
            id = pfy;
        } else {
            id = gb(new File(context.getCacheDir(), "image"));
        }
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean Czi() {
        return this.cHk;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public File Ofk() {
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public int ax() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean cHk() {
        return this.Czi;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public int gq() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public boolean jK() {
        return this.jK;
    }

    @Override // com.bytedance.sdk.component.jK.pFY
    public int pFY() {
        return this.pFY;
    }

    public static com.bytedance.sdk.component.jK.pFY gb(File file) {
        long jGb;
        int iAx;
        int iGq;
        file.mkdirs();
        if (id == null) {
            iAx = 10;
            iGq = 14;
            jGb = 20;
        } else {
            jGb = id.gb();
            iAx = id.ax();
            iGq = id.gq();
        }
        return new pFY(0, iAx, iGq, jGb, file);
    }
}
