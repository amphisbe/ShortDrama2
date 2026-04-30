package com.bykv.vk.openvk.gb.gb.pFY.gb.pFY;

import android.content.Context;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.bykv.vk.openvk.gb.gb.gb.jK.gb;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.kf;
import com.bytedance.sdk.component.pFY.gb.pn;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY {
    private Context gb;
    private File gq;
    private File jK;
    private com.bykv.vk.openvk.gb.gb.gb.ax.ax pFY;
    private volatile boolean ax = false;
    private final List<gb.InterfaceC0186gb> cHk = new ArrayList();
    private volatile boolean Czi = false;

    private void ax() {
        Is.gb gbVarPFY = com.bykv.vk.openvk.gb.gb.gb.ax.gq() != null ? com.bykv.vk.openvk.gb.gb.gb.ax.gq().pFY() : new Is.gb("v_preload");
        long jBPf = this.pFY.BPf();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        gbVarPFY.gb(jBPf, timeUnit).pFY(this.pFY.CJb(), timeUnit).ax(this.pFY.eo(), timeUnit);
        Is isGb = gbVarPFY.gb();
        Rct.gb gbVar = new Rct.gb();
        final long length = this.gq.length();
        int iCHk = this.pFY.cHk();
        boolean zDb = this.pFY.Db();
        int iGq = this.pFY.gq();
        if (iGq > 0) {
            if (iGq >= this.pFY.Rct()) {
                zDb = true;
            } else {
                iCHk = iGq;
            }
        }
        gbVar.gb("videoPreload").gb(6);
        if (zDb) {
            gbVar.gb(HlsMediaPlaylist.Interstitial.TIMELINE_OCCUPIES_RANGE, "bytes=" + length + "-").pFY(this.pFY.YM()).gb().pFY();
        } else {
            gbVar.gb(HlsMediaPlaylist.Interstitial.TIMELINE_OCCUPIES_RANGE, "bytes=" + length + "-" + iCHk).pFY(this.pFY.YM()).gb().pFY();
        }
        isGb.gb(gbVar.pFY()).gb(new com.bytedance.sdk.component.pFY.gb.ax() { // from class: com.bykv.vk.openvk.gb.gb.pFY.gb.pFY.pFY.1
            @Override // com.bytedance.sdk.component.pFY.gb.ax
            public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, IOException iOException) {
                pFY pfy2 = pFY.this;
                pfy2.gb(pfy2.pFY, 601, iOException.getMessage());
                ax.gb(pFY.this.pFY);
            }

            @Override // com.bytedance.sdk.component.pFY.gb.ax
            public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, pn pnVar) throws IOException {
                InputStream inputStreamAx;
                RandomAccessFile randomAccessFile;
                kf kfVarCHk;
                long jGb;
                long j = length;
                kf kfVar = null;
                kfVar = null;
                randomAccessFile = null;
                randomAccessFile = null;
                RandomAccessFile randomAccessFile2 = null;
                try {
                } catch (Throwable th) {
                    th = th;
                    inputStreamAx = null;
                    randomAccessFile = null;
                }
                if (pnVar != null) {
                    boolean zGq = pnVar.gq();
                    if (!zGq) {
                        pFY pfy2 = pFY.this;
                        pfy2.gb(pfy2.pFY, pnVar.ax(), pnVar.jK());
                        pFY.this.gb((Closeable) null);
                        pFY.this.gb((Closeable) null);
                        pFY.this.gb(kfVar);
                        pFY.this.gb(pnVar);
                        pFY.this.pFY.YM();
                        pFY.this.pFY.cHk();
                        ax.gb(pFY.this.pFY);
                    }
                    kfVarCHk = pnVar.cHk();
                    try {
                        kfVarCHk = pnVar.cHk();
                        if (!zGq || kfVarCHk == null) {
                            inputStreamAx = null;
                            jGb = 0;
                        } else {
                            jGb = length + kfVarCHk.gb();
                            inputStreamAx = kfVarCHk.ax();
                        }
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile = randomAccessFile2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamAx = null;
                        randomAccessFile = null;
                    }
                    if (inputStreamAx == null) {
                        pFY pfy3 = pFY.this;
                        pfy3.gb(pfy3.pFY, pnVar.ax(), pnVar.jK());
                    } else {
                        randomAccessFile = new RandomAccessFile(pFY.this.gq, "rw");
                        try {
                            byte[] bArr = new byte[8192];
                            int i = 0;
                            long j2 = 0;
                            while (true) {
                                int i2 = inputStreamAx.read(bArr, i, 8192 - i);
                                if (i2 != -1) {
                                    if (pFY.this.ax) {
                                        pFY pfy4 = pFY.this;
                                        pfy4.pFY(pfy4.pFY, pnVar.ax());
                                        pFY.this.gb(randomAccessFile);
                                        break;
                                    } else {
                                        i += i2;
                                        j2 += (long) i2;
                                        if (j2 % 8192 == 0 || j2 == jGb - length) {
                                            com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.gb(randomAccessFile, bArr, Long.valueOf(j).intValue(), i, pFY.this.pFY.ZMn());
                                            j += (long) i;
                                            i = 0;
                                        }
                                    }
                                } else {
                                    if (pFY.this.pFY.Db() && jGb == pFY.this.gq.length()) {
                                        pFY.this.jK();
                                    }
                                    pFY pfy5 = pFY.this;
                                    pfy5.gb(pfy5.pFY, pnVar.ax());
                                    randomAccessFile2 = randomAccessFile;
                                }
                            }
                            pFY.this.gb(inputStreamAx);
                            pFY.this.gb(kfVarCHk);
                        } catch (Throwable th4) {
                            th = th4;
                            kfVar = kfVarCHk;
                            try {
                                pFY.this.gq();
                                pFY pfy6 = pFY.this;
                                pfy6.gb(pfy6.pFY, pnVar != null ? pnVar.ax() : 601, th.getMessage());
                                pFY.this.gb(randomAccessFile);
                                pFY.this.gb(inputStreamAx);
                                pFY.this.gb(kfVar);
                            } catch (Throwable th5) {
                                pFY.this.gb(randomAccessFile);
                                pFY.this.gb(inputStreamAx);
                                pFY.this.gb(kfVar);
                                pFY.this.gb(pnVar);
                                pFY.this.pFY.YM();
                                pFY.this.pFY.cHk();
                                ax.gb(pFY.this.pFY);
                                throw th5;
                            }
                        }
                        pFY.this.gb(pnVar);
                        pFY.this.pFY.YM();
                        pFY.this.pFY.cHk();
                        ax.gb(pFY.this.pFY);
                    }
                } else {
                    pFY pfy7 = pFY.this;
                    pfy7.gb(pfy7.pFY, 601, "Network link failed.");
                    kfVarCHk = null;
                    inputStreamAx = null;
                }
                pFY.this.gb(randomAccessFile2);
                pFY.this.gb(inputStreamAx);
                pFY.this.gb(kfVarCHk);
                pFY.this.gb(pnVar);
                pFY.this.pFY.YM();
                pFY.this.pFY.cHk();
                ax.gb(pFY.this.pFY);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        try {
            this.jK.delete();
            this.gq.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jK() {
        try {
            if (this.gq.renameTo(this.jK)) {
                return;
            }
            throw new IOException("Error renaming file " + this.gq + " to " + this.jK + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public pFY(Context context, com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        this.gq = null;
        this.jK = null;
        this.gb = context;
        this.pFY = axVar;
        this.gq = com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.pFY(axVar.jK(), axVar.ZMn());
        this.jK = com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.ax(axVar.jK(), axVar.ZMn());
    }

    private boolean pFY() {
        if (this.jK.exists()) {
            return true;
        }
        if (!this.pFY.Db()) {
            if (this.gq.length() >= this.pFY.cHk()) {
                return true;
            }
            if (this.pFY.gq() > 0 && this.gq.length() >= this.pFY.gq()) {
                return true;
            }
        }
        return false;
    }

    public void gb(gb.InterfaceC0186gb interfaceC0186gb) {
        if (this.Czi) {
            synchronized (gb.InterfaceC0186gb.class) {
                this.cHk.add(interfaceC0186gb);
            }
            return;
        }
        this.cHk.add(interfaceC0186gb);
        if (pFY()) {
            this.pFY.Ofk(1);
            gb(this.pFY, 200);
            ax.gb(this.pFY);
        } else {
            this.Czi = true;
            this.pFY.Ofk(0);
            ax();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
        synchronized (gb.InterfaceC0186gb.class) {
            try {
                for (gb.InterfaceC0186gb interfaceC0186gb : this.cHk) {
                    if (interfaceC0186gb != null) {
                        interfaceC0186gb.pFY(axVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public com.bykv.vk.openvk.gb.gb.gb.ax.ax gb() {
        return this.pFY;
    }

    public void gb(boolean z) {
        this.ax = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
        synchronized (gb.InterfaceC0186gb.class) {
            try {
                for (gb.InterfaceC0186gb interfaceC0186gb : this.cHk) {
                    if (interfaceC0186gb != null) {
                        interfaceC0186gb.gb(axVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i, String str) {
        synchronized (gb.InterfaceC0186gb.class) {
            try {
                for (gb.InterfaceC0186gb interfaceC0186gb : this.cHk) {
                    if (interfaceC0186gb != null) {
                        interfaceC0186gb.gb(axVar, i, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
