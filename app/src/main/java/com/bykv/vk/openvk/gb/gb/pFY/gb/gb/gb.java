package com.bykv.vk.openvk.gb.gb.pFY.gb.gb;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb implements com.bykv.vk.openvk.gb.gb.gb.gb.pFY {
    private String gb = "video_reward_full";
    private String pFY = "video_brand";
    private String ax = "video_splash";
    private String gq = "video_default";
    private String jK = null;
    private String cHk = null;
    private String Czi = null;
    private String Ofk = null;
    private String id = null;

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb.pFY
    public void gb(String str) {
        this.jK = str;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb.pFY
    public synchronized void gq() {
        try {
            Set<String> setCzi = null;
            for (com.bykv.vk.openvk.gb.gb.gb.gb.gb gbVar : cHk()) {
                File[] fileArrGb = gbVar.gb();
                if (fileArrGb != null && fileArrGb.length >= gbVar.pFY()) {
                    if (setCzi == null) {
                        setCzi = Czi();
                    }
                    int iPFY = gbVar.pFY() - 2;
                    if (iPFY < 0) {
                        iPFY = 0;
                    }
                    gb(gbVar.gb(), iPFY, setCzi);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb.pFY
    public String pFY() {
        if (this.Ofk == null) {
            this.Ofk = this.jK + File.separator + this.ax;
            File file = new File(this.Ofk);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.Ofk;
    }

    private Set<String> Czi() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.gb.gb.pFY.gb.gb gbVar : com.bykv.vk.openvk.gb.gb.pFY.gb.gb.gb.values()) {
            if (gbVar != null && gbVar.gb() != null) {
                com.bykv.vk.openvk.gb.gb.gb.ax.ax axVarGb = gbVar.gb();
                hashSet.add(com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.pFY(axVarGb.jK(), axVarGb.ZMn()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.ax(axVarGb.jK(), axVarGb.ZMn()).getAbsolutePath());
            }
        }
        for (com.bykv.vk.openvk.gb.gb.pFY.gb.pFY.pFY pfy : com.bykv.vk.openvk.gb.gb.pFY.gb.pFY.ax.gb.values()) {
            if (pfy != null && pfy.gb() != null) {
                com.bykv.vk.openvk.gb.gb.gb.ax.ax axVarGb2 = pfy.gb();
                hashSet.add(com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.pFY(axVarGb2.jK(), axVarGb2.ZMn()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.ax(axVarGb2.jK(), axVarGb2.ZMn()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    private List<com.bykv.vk.openvk.gb.gb.gb.gb.gb> cHk() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.vk.openvk.gb.gb.gb.gb.gb(new File(gb()).listFiles(), com.bykv.vk.openvk.gb.gb.pFY.gb.ax()));
        arrayList.add(new com.bykv.vk.openvk.gb.gb.gb.gb.gb(new File(pFY()).listFiles(), com.bykv.vk.openvk.gb.gb.pFY.gb.pFY()));
        arrayList.add(new com.bykv.vk.openvk.gb.gb.gb.gb.gb(new File(jK()).listFiles(), com.bykv.vk.openvk.gb.gb.pFY.gb.gq()));
        arrayList.add(new com.bykv.vk.openvk.gb.gb.gb.gb.gb(new File(ax()).listFiles(), com.bykv.vk.openvk.gb.gb.pFY.gb.jK()));
        return arrayList;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb.pFY
    public String ax() {
        if (this.id == null) {
            this.id = this.jK + File.separator + this.gq;
            File file = new File(this.id);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.id;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb.pFY
    public String gb() {
        if (this.cHk == null) {
            this.cHk = this.jK + File.separator + this.gb;
            File file = new File(this.cHk);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.cHk;
    }

    public String jK() {
        if (this.Czi == null) {
            this.Czi = this.jK + File.separator + this.pFY;
            File file = new File(this.Czi);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.Czi;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb.pFY
    public long pFY(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        if (TextUtils.isEmpty(axVar.jK()) || TextUtils.isEmpty(axVar.ZMn())) {
            return 0L;
        }
        return com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.gb(axVar.jK(), axVar.ZMn());
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb.pFY
    public boolean gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        if (TextUtils.isEmpty(axVar.jK()) || TextUtils.isEmpty(axVar.ZMn())) {
            return false;
        }
        return new File(axVar.jK(), axVar.ZMn()).exists();
    }

    private static void gb(File[] fileArr, int i, Set<String> set) {
        if (i >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.bykv.vk.openvk.gb.gb.pFY.gb.gb.gb.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            if (jLastModified < 0) {
                                return -1;
                            }
                            return 1;
                        }
                    });
                    while (i < listAsList.size()) {
                        File file = (File) listAsList.get(i);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i)).delete();
                        }
                        i++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
