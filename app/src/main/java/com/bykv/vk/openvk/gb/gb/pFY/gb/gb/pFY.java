package com.bykv.vk.openvk.gb.gb.pFY.gb.gb;

import android.content.Context;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.kf;
import com.bytedance.sdk.component.pFY.gb.pn;
import com.bytedance.sdk.component.utils.CJb;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY implements ax {
    private final com.bykv.vk.openvk.gb.gb.gb.ax.ax Is;
    private RandomAccessFile LQ;
    private File ax;
    private File gq;
    private long jK;
    private volatile long gb = -2147483648L;
    private final Object pFY = new Object();
    private volatile long cHk = -1;
    private volatile int Czi = -100;
    private volatile boolean Ofk = false;
    private volatile boolean id = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void cHk() throws IOException {
        synchronized (this.pFY) {
            if (gq()) {
                this.Is.YM();
                this.Is.ZMn();
                return;
            }
            try {
            } finally {
            }
            if (!this.ax.renameTo(this.gq)) {
                throw new IOException("Error renaming file " + this.ax + " to " + this.gq + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.LQ;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.LQ = new RandomAccessFile(this.gq, "rw");
            this.Is.ZMn();
            this.Is.YM();
        }
    }

    private boolean gq() {
        return this.gq.exists();
    }

    private long jK() {
        return gq() ? this.gq.length() : this.ax.length();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.gb.gb.ax
    public long ax() throws IOException {
        if (gq()) {
            this.gb = this.gq.length();
        } else {
            synchronized (this.pFY) {
                int i = 0;
                while (this.gb == -2147483648L) {
                    try {
                        i += 15;
                        try {
                            this.pFY.wait(5L);
                            if (i > 20000) {
                                return -1L;
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("total length InterruptException");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return this.gb;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.gb.gb.ax
    public void pFY() {
        try {
            if (!this.Ofk) {
                this.LQ.close();
            }
            File file = this.ax;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.gq;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.Ofk = true;
    }

    public pFY(Context context, com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        this.jK = 0L;
        this.LQ = null;
        this.Is = axVar;
        try {
            this.ax = com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.pFY(axVar.jK(), axVar.ZMn());
            this.gq = com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.ax(axVar.jK(), axVar.ZMn());
            if (gq()) {
                this.LQ = new RandomAccessFile(this.gq, "r");
            } else {
                this.LQ = new RandomAccessFile(this.ax, "rw");
            }
            if (!gq()) {
                this.jK = this.ax.length();
                gb();
            }
        } catch (Throwable unused) {
            axVar.YM();
        }
    }

    public void gb() {
        Is.gb gbVar;
        if (com.bykv.vk.openvk.gb.gb.gb.ax.gq() != null) {
            gbVar = com.bykv.vk.openvk.gb.gb.gb.ax.gq().pFY();
        } else {
            gbVar = new Is.gb("v_cache");
        }
        long jBPf = this.Is.BPf();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        gbVar.gb(jBPf, timeUnit).pFY(this.Is.CJb(), timeUnit).ax(this.Is.eo(), timeUnit);
        Is isGb = gbVar.gb();
        this.Is.ZMn();
        isGb.gb(new Rct.gb().gb(HlsMediaPlaylist.Interstitial.TIMELINE_OCCUPIES_RANGE, "bytes=" + this.jK + "-").pFY(this.Is.YM()).gb().gb("videoLoadWhenPlaying").gb(9).pFY()).gb(new com.bytedance.sdk.component.pFY.gb.ax() { // from class: com.bykv.vk.openvk.gb.gb.pFY.gb.gb.pFY.1
            @Override // com.bytedance.sdk.component.pFY.gb.ax
            public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, IOException iOException) {
                pFY.this.gb(30000, iOException.getMessage());
            }

            @Override // com.bytedance.sdk.component.pFY.gb.ax
            public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, pn pnVar) throws IOException {
                kf kfVarCHk;
                boolean z;
                if (pnVar == null) {
                    pFY.this.gb(Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE, "response is empty");
                    return;
                }
                InputStream inputStreamAx = null;
                try {
                    try {
                        pFY.this.id = pnVar.gq();
                        if (pFY.this.id) {
                            kfVarCHk = pnVar.cHk();
                            try {
                                if (pFY.this.id && kfVarCHk != null) {
                                    pFY.this.gb = kfVarCHk.gb() + pFY.this.jK;
                                    inputStreamAx = kfVarCHk.ax();
                                }
                                if (inputStreamAx == null) {
                                    pFY.this.gb(Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, "input_stream is empty");
                                    if (inputStreamAx != null) {
                                        inputStreamAx.close();
                                    }
                                    if (kfVarCHk != null) {
                                        kfVarCHk.close();
                                    }
                                    pnVar.close();
                                    if (!pFY.this.id || pFY.this.ax.length() != pFY.this.gb) {
                                        return;
                                    }
                                    pFY.this.cHk();
                                }
                                byte[] bArr = new byte[8192];
                                long j = pFY.this.jK;
                                long j2 = 0;
                                loop0: while (true) {
                                    int i = 0;
                                    do {
                                        int i2 = inputStreamAx.read(bArr, i, 8192 - i);
                                        if (i2 == -1) {
                                            break loop0;
                                        }
                                        i += i2;
                                        j2 += (long) i2;
                                        z = j2 % 8192 == 0 || j2 == pFY.this.gb - pFY.this.jK;
                                        long unused = pFY.this.gb;
                                        long unused2 = pFY.this.jK;
                                        pFY.this.Is.ZMn();
                                        pFY.this.Is.YM();
                                    } while (!z);
                                    synchronized (pFY.this.pFY) {
                                        com.bykv.vk.openvk.gb.gb.pFY.gq.pFY.gb(pFY.this.LQ, bArr, Long.valueOf(j).intValue(), i, pFY.this.Is.ZMn());
                                    }
                                    j += (long) i;
                                }
                                long unused3 = pFY.this.jK;
                                long unused4 = pFY.this.gb;
                                long unused5 = pFY.this.gb;
                                long unused6 = pFY.this.jK;
                                pFY.this.Is.YM();
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    pFY.this.gb(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, th.getMessage());
                                    if (inputStreamAx != null) {
                                        inputStreamAx.close();
                                    }
                                    if (kfVarCHk != null) {
                                        kfVarCHk.close();
                                    }
                                    pnVar.close();
                                    if (pFY.this.id && pFY.this.ax.length() == pFY.this.gb) {
                                        pFY.this.cHk();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    if (inputStreamAx != null) {
                                        try {
                                            inputStreamAx.close();
                                        } catch (Throwable unused7) {
                                            throw th2;
                                        }
                                    }
                                    if (kfVarCHk != null) {
                                        kfVarCHk.close();
                                    }
                                    pnVar.close();
                                    if (pFY.this.id && pFY.this.ax.length() == pFY.this.gb) {
                                        pFY.this.cHk();
                                    }
                                    throw th2;
                                }
                            }
                        } else {
                            pFY.this.gb(pnVar.ax(), pnVar.jK());
                            kfVarCHk = null;
                        }
                        if (inputStreamAx != null) {
                            inputStreamAx.close();
                        }
                        if (kfVarCHk != null) {
                            kfVarCHk.close();
                        }
                        pnVar.close();
                        if (!pFY.this.id || pFY.this.ax.length() != pFY.this.gb) {
                            return;
                        }
                        pFY.this.cHk();
                    } catch (Throwable th3) {
                        th = th3;
                        kfVarCHk = null;
                    }
                } catch (Throwable unused8) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, String str) {
        JSONObject jSONObjectAx;
        this.id = false;
        this.Czi = i;
        this.gb = this.cHk;
        CJb.pFY("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i), " ", str);
        com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar = this.Is;
        if (axVar == null || !axVar.gb() || (jSONObjectAx = this.Is.ax()) == null) {
            return;
        }
        try {
            jSONObjectAx.put("error_real_code", i);
            jSONObjectAx.put("error_real_msg", str);
        } catch (Throwable th) {
            CJb.gb("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.gb.gb.ax
    public int gb(long j, byte[] bArr, int i, int i2) throws IOException {
        try {
            if (j == this.gb) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.Ofk) {
                synchronized (this.pFY) {
                    try {
                        if (j < jK()) {
                            this.LQ.seek(j);
                            i4 = this.LQ.read(bArr, i, i2);
                        } else {
                            i3 += 33;
                            this.pFY.wait(33L);
                        }
                    } finally {
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar = this.Is;
                if (axVar != null && axVar.gb() && this.Czi != -100 && (!this.id || this.gb == this.cHk)) {
                    throw new IOException();
                }
                if (i3 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }
}
