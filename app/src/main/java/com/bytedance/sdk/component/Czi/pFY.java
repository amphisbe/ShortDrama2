package com.bytedance.sdk.component.Czi;

import com.bytedance.sdk.component.pFY.gb.LQ;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    LQ Czi;
    final Map<String, String> ax;
    final long cHk;
    final int gb;
    final String gq;
    private final boolean id;
    final long jK;
    final String pFY;
    private File Ofk = null;
    private byte[] LQ = null;

    public int gb() {
        return this.gb;
    }

    public LQ Czi() {
        return this.Czi;
    }

    public Map<String, String> ax() {
        return this.ax;
    }

    public boolean cHk() {
        return this.id;
    }

    public void gb(File file) {
        this.Ofk = file;
    }

    public String gq() {
        return this.gq;
    }

    public File jK() {
        return this.Ofk;
    }

    public String pFY() {
        return this.pFY;
    }

    public pFY(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.id = z;
        this.gb = i;
        this.pFY = str;
        this.ax = map;
        this.gq = str2;
        this.jK = j;
        this.cHk = j2;
    }

    public void gb(byte[] bArr) {
        this.LQ = bArr;
    }

    public void gb(LQ lq) {
        this.Czi = lq;
    }
}
