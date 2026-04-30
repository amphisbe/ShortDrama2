package com.bytedance.sdk.openadsdk.pFY;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY extends gb {
    private int ax;
    private volatile boolean gq;
    private int pFY;

    public pFY(int i, int i2) {
        this.pFY = 15;
        this.ax = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.pFY = i;
        this.ax = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.pFY.gb
    public boolean gb(long j, int i) {
        return i <= this.pFY;
    }

    private void gq(List<File> list) {
        long jPFY;
        int size;
        boolean zGb;
        if (list != null) {
            try {
                if (list.size() != 0 && !(zGb = gb((jPFY = pFY(list)), (size = list.size())))) {
                    TreeMap treeMap = new TreeMap();
                    for (File file : list) {
                        treeMap.put(Long.valueOf(file.lastModified()), file);
                    }
                    for (Map.Entry entry : treeMap.entrySet()) {
                        if (entry != null && !zGb) {
                            ((Long) entry.getKey()).getClass();
                            File file2 = (File) entry.getValue();
                            long length = file2.length();
                            if (file2.delete()) {
                                size--;
                                jPFY -= length;
                            }
                            if (gb(file2, jPFY, size)) {
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pFY.gb
    public boolean gb(File file, long j, int i) {
        return i <= this.ax;
    }

    private void ax(List<File> list) {
        long jPFY = pFY(list);
        int size = list.size();
        if (!gb(jPFY, size)) {
            for (File file : list) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jPFY -= length;
                }
                if (gb(file, jPFY, size)) {
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pFY.gb
    public void gb(List<File> list) {
        if (this.gq) {
            gq(list);
            this.gq = false;
        } else {
            ax(list);
        }
    }

    public pFY(int i, int i2, boolean z) {
        this.pFY = 15;
        this.ax = 3;
        if (i > 0) {
            this.pFY = i;
            this.ax = i2;
            this.gq = z;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
