package com.bytedance.sdk.component.jK.gq.ax.gb.gb;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Czi;
import com.bytedance.sdk.component.utils.LQ;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private int gb;
    private File pFY;

    private void ax(File file) {
        if (file == null) {
            return;
        }
        try {
            Czi.pFY(file);
        } catch (Throwable unused) {
        }
    }

    public static gb gb(int i, File file) {
        try {
            gb gbVar = new gb(i, file);
            if (file != null) {
                file.mkdirs();
            }
            return gbVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private List<File> pFY(File file) {
        List<File> listGb = gb(file);
        if (listGb == null || listGb.isEmpty()) {
            return null;
        }
        final HashMap map = new HashMap();
        for (File file2 : listGb) {
            map.put(file2, Long.valueOf(file2.lastModified()));
        }
        Collections.sort(listGb, new Comparator<File>() { // from class: com.bytedance.sdk.component.jK.gq.ax.gb.gb.gb.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public int compare(File file3, File file4) {
                if (file3 == null && file4 == null) {
                    return 0;
                }
                if (file3 == null) {
                    return 1;
                }
                if (file4 == null) {
                    return -1;
                }
                return Long.compare(((Long) map.get(file4)).longValue(), ((Long) map.get(file3)).longValue());
            }
        });
        return listGb;
    }

    private File ax(String str) {
        return new File(this.pFY, str + ".temp");
    }

    private gb(int i, File file) {
        this.gb = i;
        this.pFY = file;
    }

    private static void gq(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public synchronized InputStream gb(String str) {
        FileInputStream fileInputStream;
        if (this.gb <= 0) {
            return null;
        }
        File filePFY = pFY(str);
        try {
            try {
                fileInputStream = new FileInputStream(filePFY);
                try {
                    ax(filePFY);
                    return fileInputStream;
                } catch (FileNotFoundException unused) {
                    LQ.gb(fileInputStream);
                    return null;
                }
            } catch (FileNotFoundException unused2) {
                fileInputStream = null;
            }
        } catch (Throwable unused3) {
            return null;
        }
    }

    private File pFY(String str) {
        return new File(this.pFY, str);
    }

    public synchronized boolean gb(String str, byte[] bArr) {
        if (this.gb > 0 && str != null && bArr != null) {
            File fileAx = ax(str);
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(fileAx);
                try {
                    fileOutputStreamFileOutputStreamCtor.write(bArr);
                    if (fileAx.exists()) {
                        gb(fileAx, pFY(str), true);
                    }
                    LQ.gb(fileOutputStreamFileOutputStreamCtor);
                    List<File> listGb = gb(this.pFY);
                    if (listGb != null) {
                        int size = listGb.size();
                        int i = this.gb;
                        if (size > i) {
                            gb((int) (((double) i) * 0.7d));
                        }
                    }
                    return true;
                } catch (FileNotFoundException unused) {
                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                    try {
                        File file = this.pFY;
                        if (file != null) {
                            file.mkdirs();
                        }
                        LQ.gb(fileOutputStream);
                        List<File> listGb2 = gb(this.pFY);
                        if (listGb2 != null) {
                            int size2 = listGb2.size();
                            int i2 = this.gb;
                            if (size2 > i2) {
                                gb((int) (((double) i2) * 0.7d));
                            }
                        }
                        return false;
                    } finally {
                        LQ.gb(fileOutputStream);
                        List<File> listGb3 = gb(this.pFY);
                        if (listGb3 != null) {
                            int size3 = listGb3.size();
                            int i3 = this.gb;
                            if (size3 > i3) {
                                gb((int) (((double) i3) * 0.7d));
                            }
                        }
                    }
                } catch (Throwable unused2) {
                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                    return false;
                }
            } catch (FileNotFoundException unused3) {
            } catch (Throwable unused4) {
            }
        }
        return false;
    }

    private List<File> gb(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                    List<File> listAsList = Arrays.asList(fileArrListFiles);
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : listAsList) {
                        if (file2 != null && file2.isFile() && !TextUtils.isEmpty(file2.getName()) && !file2.getName().endsWith(".temp")) {
                            arrayList.add(file2);
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public synchronized void gb(int i) {
        try {
            if (i > this.gb) {
                return;
            }
            List<File> listPFY = pFY(this.pFY);
            if (listPFY != null && listPFY.size() > i) {
                while (i < listPFY.size()) {
                    File file = listPFY.get(i);
                    if (file != null && file.exists()) {
                        file.delete();
                    }
                    i++;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void gb(File file, File file2, boolean z) throws IOException {
        if (z) {
            gq(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }
}
