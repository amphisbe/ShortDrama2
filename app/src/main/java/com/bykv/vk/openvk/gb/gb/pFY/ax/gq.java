package com.bykv.vk.openvk.gb.gb.pFY.ax;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bykv.vk.openvk.gb.gb.gb.gb;
import com.bykv.vk.openvk.gb.gb.pFY.ax.ax;
import com.bytedance.sdk.component.Ofk.id;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.rpe;
import com.google.logging.type.LogSeverity;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gq implements com.bykv.vk.openvk.gb.gb.gb.gb, ax.Czi, ax.InterfaceC0187ax, ax.cHk, ax.gb, ax.gq, ax.jK, ax.pFY, rpe.gb {
    private static final SparseIntArray gb = new SparseIntArray();
    private boolean Db;
    private boolean Dy;
    private boolean Rct;
    private ArrayList<Runnable> Wm;
    private rpe YM;
    private boolean bwT;
    private SurfaceHolder cHk;
    private SurfaceTexture jK;
    private boolean rpe;
    private volatile boolean vA;
    private final boolean pFY = false;
    private final List<WeakReference<gb.InterfaceC0184gb>> ax = new CopyOnWriteArrayList();
    private final gb gq = new gb();
    private int Czi = 0;
    private int Ofk = 3;
    private boolean id = false;
    private volatile ax LQ = null;
    private boolean Is = false;
    private volatile int pn = 201;
    private long kf = -1;
    private boolean ZMn = false;
    private long fw = 0;
    private long BPf = Long.MIN_VALUE;
    private long CJb = 0;
    private long eo = 0;
    private long ED = 0;
    private int lw = 0;
    private String lK = "0";
    private com.bykv.vk.openvk.gb.gb.gb.ax.ax ixo = null;
    private boolean OR = false;
    private CountDownLatch pst = new CountDownLatch(1);
    private volatile int oD = 200;
    private AtomicBoolean MW = new AtomicBoolean(false);
    private Surface nU = null;
    private long UF = 0;
    private long Xia = 0;
    private boolean iwK = false;
    private final Runnable Lb = new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.1
        @Override // java.lang.Runnable
        public void run() {
            if (gq.this.LQ == null) {
                return;
            }
            long jFw = gq.this.fw();
            if (jFw > 0 && gq.this.cHk() && gq.this.BPf != Long.MIN_VALUE) {
                try {
                    if (gq.this.BPf == jFw) {
                        if (!gq.this.ZMn && gq.this.CJb >= 400) {
                            gq.this.pFY(TypedValues.TransitionType.TYPE_FROM, LogSeverity.EMERGENCY_VALUE);
                            gq.this.ZMn = true;
                        }
                        gq.this.CJb += (long) gq.this.oD;
                    } else {
                        if (gq.this.ZMn) {
                            gq.this.fw += gq.this.CJb;
                            gq.this.pFY(TypedValues.TransitionType.TYPE_TO, LogSeverity.EMERGENCY_VALUE);
                            long unused = gq.this.fw;
                            int unused2 = gq.this.Czi;
                        }
                        gq.this.CJb = 0L;
                        gq.this.ZMn = false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (gq.this.ZMn() > 0) {
                if (gq.this.BPf != jFw) {
                    if (com.bykv.vk.openvk.gb.gb.gb.ax.jK()) {
                        long unused3 = gq.this.BPf;
                    }
                    gq gqVar = gq.this;
                    gqVar.gb(jFw, gqVar.ZMn());
                }
                gq.this.BPf = jFw;
            }
            if (gq.this.pFY()) {
                gq gqVar2 = gq.this;
                gqVar2.gb(gqVar2.ZMn(), gq.this.ZMn());
            } else if (gq.this.YM != null) {
                gq.this.YM.postDelayed(this, gq.this.oD);
            }
        }
    };

    public class gb implements Runnable {
        private boolean ax;
        private long pFY;

        public void gb(boolean z) {
            this.ax = z;
        }

        public gb() {
        }

        public void gb(long j) {
            this.pFY = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (gq.this.LQ != null) {
                try {
                    if (!this.ax) {
                        long jLQ = gq.this.LQ.LQ();
                        gq.this.kf = Math.max(this.pFY, jLQ);
                    }
                    long unused = gq.this.kf;
                } catch (Throwable th) {
                    th.toString();
                }
            }
            if (gq.this.YM != null) {
                gq.this.YM.sendEmptyMessageDelayed(100, 0L);
            }
        }
    }

    private boolean gb(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    private void rpe() {
        this.id = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.ED;
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().gb(this, jElapsedRealtime);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ED() {
        rpe rpeVar = this.YM;
        if (rpeVar != null) {
            rpeVar.post(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.10
                @Override // java.lang.Runnable
                public void run() {
                    if (gq.this.LQ == null) {
                        try {
                            gq.this.LQ = new pFY();
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        if (gq.this.LQ == null) {
                            return;
                        }
                        ax unused = gq.this.LQ;
                        gq.this.lK = "0";
                        gq.this.LQ.gb((ax.jK) gq.this);
                        gq.this.LQ.gb((ax.pFY) gq.this);
                        gq.this.LQ.gb((ax.InterfaceC0187ax) gq.this);
                        gq.this.LQ.gb((ax.gb) gq.this);
                        gq.this.LQ.gb((ax.cHk) gq.this);
                        gq.this.LQ.gb((ax.gq) gq.this);
                        gq.this.LQ.gb((ax.Czi) gq.this);
                        try {
                            gq.this.LQ.ax(false);
                        } catch (Throwable unused2) {
                        }
                        gq.this.Is = false;
                    }
                }
            });
        }
    }

    private void OR() {
        if (this.Rct) {
            return;
        }
        this.Rct = true;
        Iterator it = new ArrayList(this.Wm).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.Wm.clear();
        this.Rct = false;
    }

    private void Wm() {
        if (this.LQ == null) {
            return;
        }
        try {
            this.LQ.Db();
        } catch (Throwable unused) {
        }
        this.LQ.gb((ax.pFY) null);
        this.LQ.gb((ax.Czi) null);
        this.LQ.gb((ax.gb) null);
        this.LQ.gb((ax.gq) null);
        this.LQ.gb((ax.InterfaceC0187ax) null);
        this.LQ.gb((ax.jK) null);
        this.LQ.gb((ax.cHk) null);
        try {
            this.LQ.Rct();
        } catch (Throwable unused2) {
        }
    }

    private void bwT() {
        pFY(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.14
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.YM != null) {
                    gq.this.YM.sendEmptyMessage(104);
                }
            }
        });
    }

    private void eo() {
        this.fw = 0L;
        this.Czi = 0;
        this.CJb = 0L;
        this.ZMn = false;
        this.BPf = Long.MIN_VALUE;
    }

    private void ixo() {
        rpe rpeVar = this.YM;
        if (rpeVar != null) {
            rpeVar.post(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        gq.this.LQ.Ofk();
                        gq.this.pn = 207;
                        gq.this.vA = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void lK() {
        SparseIntArray sparseIntArray = gb;
        sparseIntArray.put(this.lw, sparseIntArray.get(this.lw) + 1);
    }

    private void lw() {
        rpe rpeVar = this.YM;
        if (rpeVar == null || rpeVar.getLooper() == null) {
            return;
        }
        try {
            this.YM.post(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.6
                @Override // java.lang.Runnable
                public void run() {
                    if (gq.this.YM == null || gq.this.YM.getLooper() == null) {
                        return;
                    }
                    try {
                        com.bytedance.sdk.component.Ofk.gb.gb.gb().gb(gq.this.YM);
                        gq.this.YM = null;
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private void oD() {
        ArrayList<Runnable> arrayList = this.Wm;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.Wm.clear();
    }

    private void pst() {
        ArrayList<Runnable> arrayList = this.Wm;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        OR();
    }

    public SurfaceHolder BPf() {
        return this.cHk;
    }

    public SurfaceTexture CJb() {
        return this.jK;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public boolean Czi() {
        rpe rpeVar;
        return ((this.pn != 207 && !this.vA) || (rpeVar = this.YM) == null || rpeVar.hasMessages(100)) ? false : true;
    }

    public boolean Db() {
        return this.pn == 205;
    }

    public void Is() {
        rpe rpeVar;
        if (Ofk() || (rpeVar = this.YM) == null) {
            return;
        }
        rpeVar.removeMessages(100);
        this.vA = true;
        if (this.iwK) {
            if (!this.id && !pFY(this.ixo)) {
                gb(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.13
                    @Override // java.lang.Runnable
                    public void run() {
                        if (gq.this.YM != null) {
                            gq.this.YM.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            }
            rpe rpeVar2 = this.YM;
            if (rpeVar2 != null) {
                rpeVar2.sendEmptyMessage(101);
                return;
            }
            return;
        }
        if (!this.bwT && !pFY(this.ixo)) {
            gb(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.12
                @Override // java.lang.Runnable
                public void run() {
                    if (gq.this.YM != null) {
                        gq.this.YM.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        rpe rpeVar3 = this.YM;
        if (rpeVar3 != null) {
            rpeVar3.sendEmptyMessage(101);
        }
    }

    public void LQ() {
        if (Ofk() || this.YM == null) {
            return;
        }
        this.MW.set(true);
        this.YM.post(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.11
            @Override // java.lang.Runnable
            public void run() {
                if (!gq.this.Czi() || gq.this.LQ == null) {
                    return;
                }
                try {
                    gq.this.LQ.cHk();
                    for (WeakReference weakReference : gq.this.ax) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((gb.InterfaceC0184gb) weakReference.get()).jK(gq.this);
                        }
                    }
                    gq.this.pn = 206;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public boolean Ofk() {
        return this.Db;
    }

    public int YM() {
        return this.Czi;
    }

    public long ZMn() {
        long j = this.eo;
        if (j != 0) {
            return j;
        }
        if (this.pn == 206 || this.pn == 207) {
            try {
                this.eo = this.LQ.Is();
            } catch (Throwable unused) {
            }
        }
        return this.eo;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public boolean cHk() {
        rpe rpeVar;
        return (this.pn == 206 || ((rpeVar = this.YM) != null && rpeVar.hasMessages(100))) && !this.vA;
    }

    public void id() {
        if (Ofk() || this.LQ == null) {
            return;
        }
        this.MW.set(true);
        if (this.pn != 206) {
            eo();
            this.vA = false;
            this.gq.gb(true);
            pFY(0L);
            rpe rpeVar = this.YM;
            if (rpeVar != null) {
                rpeVar.removeCallbacks(this.Lb);
                this.YM.postDelayed(this.Lb, this.oD);
            }
        }
        this.pst.countDown();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public int jK() {
        if (this.LQ == null || Ofk()) {
            return 0;
        }
        return this.LQ.kf();
    }

    public long kf() {
        if (this.ZMn) {
            long j = this.CJb;
            if (j > 0) {
                return this.fw + j;
            }
        }
        return this.fw;
    }

    public boolean pn() {
        return this.Dy;
    }

    public gq() {
        gb("SSMediaPlayerWrapper");
    }

    public void Rct() {
        if (!Ofk()) {
            this.Db = true;
            oD();
            rpe rpeVar = this.YM;
            if (rpeVar != null) {
                try {
                    rpeVar.removeCallbacksAndMessages(null);
                    if (this.LQ != null) {
                        this.YM.sendEmptyMessage(103);
                    }
                    lw();
                } catch (Throwable unused) {
                    lw();
                }
            }
        }
    }

    public long fw() {
        if (Ofk()) {
            return 0L;
        }
        if (this.pn == 206 || this.pn == 207) {
            try {
                return this.LQ.LQ();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    private void pFY(long j) {
        this.gq.gb(j);
        if (this.rpe) {
            pFY(this.gq);
        } else if (pFY(this.ixo)) {
            pFY(this.gq);
        } else {
            gb(this.gq);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public boolean ax() {
        return Db() || cHk() || Czi();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public int gq() {
        if (this.LQ == null || Ofk()) {
            return 0;
        }
        return this.LQ.pn();
    }

    private void ax(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) throws Throwable {
        axVar.YM();
        this.LQ.gb(axVar);
        axVar.YM();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax.cHk
    public void ax(ax axVar) {
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().gb((com.bykv.vk.openvk.gb.gb.gb.gb) this, true);
            }
        }
    }

    private boolean pFY(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        return axVar != null && axVar.Czi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(long j, long j2) {
        long j3;
        long j4;
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference == null || weakReference.get() == null) {
                j3 = j;
                j4 = j2;
            } else {
                j3 = j;
                j4 = j2;
                weakReference.get().gb(this, j3, j4);
            }
            j = j3;
            j2 = j4;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public boolean pFY() {
        return this.pn == 209;
    }

    private void pFY(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, File file) {
        try {
            String strGb = com.bykv.vk.openvk.gb.gb.gb.Czi.gb.gb(file);
            if (axVar.ZMn().equals(strGb)) {
                gb(file);
                return;
            }
            JSONObject jSONObjectAx = axVar.ax();
            boolean zPFY = axVar.pFY();
            if (jSONObjectAx != null) {
                jSONObjectAx.put("file_hash", axVar.ZMn());
                jSONObjectAx.put("file_real_hash", strGb);
                jSONObjectAx.put("is_change_play_type", zPFY ? 1 : 0);
                jSONObjectAx.put("error_real_code", 309);
                jSONObjectAx.put("error_real_msg", "md5_not_match");
            }
            if (zPFY) {
                boolean zDelete = file.delete();
                if (jSONObjectAx != null) {
                    jSONObjectAx.put("delete_cache_file", zDelete ? 1 : 0);
                }
                if (zDelete) {
                    ax(axVar);
                    return;
                }
            }
            gb(file);
        } catch (Throwable unused) {
        }
    }

    private void gb(String str) {
        this.lw = 0;
        this.YM = com.bytedance.sdk.component.Ofk.gb.gb.gb().gb(this, id.THREAD_NAME_PRE.concat(String.valueOf(str)));
        this.iwK = true;
        ED();
    }

    public void gb(final boolean z) {
        if (Ofk()) {
            return;
        }
        this.rpe = z;
        if (this.LQ != null) {
            this.LQ.gb(z);
            return;
        }
        rpe rpeVar = this.YM;
        if (rpeVar != null) {
            rpeVar.post(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.9
                @Override // java.lang.Runnable
                public void run() {
                    if (gq.this.LQ != null) {
                        gq.this.LQ.gb(z);
                    }
                }
            });
        }
    }

    public void gb(boolean z, long j, boolean z2) {
        if (Ofk()) {
            return;
        }
        ED();
        this.OR = z2;
        this.MW.set(true);
        this.vA = false;
        pFY(z2);
        if (z) {
            this.kf = j;
            bwT();
        } else {
            pFY(j);
        }
        rpe rpeVar = this.YM;
        if (rpeVar != null) {
            rpeVar.removeCallbacks(this.Lb);
            this.YM.postDelayed(this.Lb, this.oD);
        }
        this.pst.countDown();
    }

    private void pFY(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.LQ.gb(fileInputStream.getFD());
        fileInputStream.close();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax.gq
    public boolean pFY(ax axVar, int i, int i2) {
        if (this.LQ != axVar) {
            return false;
        }
        if (i2 == -1004) {
            com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar = new com.bykv.vk.openvk.gb.gb.gb.ax.gb(i, i2);
            for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().gb(this, gbVar);
                }
            }
        }
        pFY(i, i2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(int i, int i2) {
        if (i == 701) {
            this.UF = SystemClock.elapsedRealtime();
            this.Czi++;
            for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().gb(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            return;
        }
        if (i == 702) {
            if (this.UF > 0) {
                this.Xia += SystemClock.elapsedRealtime() - this.UF;
                this.UF = 0L;
            }
            for (WeakReference<gb.InterfaceC0184gb> weakReference2 : this.ax) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().gb((com.bykv.vk.openvk.gb.gb.gb.gb) this, Integer.MAX_VALUE);
                }
            }
            return;
        }
        if (this.iwK && i == 3) {
            pst();
            rpe();
            pFY(this.OR);
        } else if (i == 805) {
            this.Dy = true;
        }
    }

    public void gb(final long j) {
        if (Ofk()) {
            return;
        }
        if (this.pn == 207 || this.pn == 206 || this.pn == 209) {
            pFY(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.2
                @Override // java.lang.Runnable
                public void run() {
                    if (gq.this.YM != null) {
                        gq.this.YM.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gb
    public boolean gb() {
        return this.id;
    }

    public void gb(final SurfaceTexture surfaceTexture) {
        if (Ofk()) {
            return;
        }
        this.jK = surfaceTexture;
        gb(true);
        pFY(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.3
            @Override // java.lang.Runnable
            public void run() {
                gq.this.ED();
                if (gq.this.YM != null) {
                    gq.this.YM.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void gb(final SurfaceHolder surfaceHolder) {
        if (Ofk()) {
            return;
        }
        this.cHk = surfaceHolder;
        gb(true);
        pFY(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.4
            @Override // java.lang.Runnable
            public void run() {
                gq.this.ED();
                if (gq.this.YM != null) {
                    gq.this.YM.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void gb(final com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        if (Ofk()) {
            return;
        }
        this.ixo = axVar;
        if (axVar != null) {
            this.iwK = this.iwK && !axVar.Czi();
        }
        pFY(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.5
            @Override // java.lang.Runnable
            public void run() {
                gq.this.ED();
                if (gq.this.YM != null) {
                    gq.this.YM.obtainMessage(107, axVar).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax.jK
    public void pFY(ax axVar) {
        if (Ofk()) {
            return;
        }
        this.pn = 205;
        try {
            com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar2 = this.ixo;
            if (axVar2 != null) {
                float fKf = axVar2.kf();
                if (fKf > 0.0f) {
                    com.bykv.vk.openvk.gb.gb.gb.pFY pfy = new com.bykv.vk.openvk.gb.gb.gb.pFY();
                    pfy.gb(fKf);
                    this.LQ.gb(pfy);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.YM != null) {
            if (this.vA) {
                ixo();
            } else {
                rpe rpeVar = this.YM;
                rpeVar.sendMessage(rpeVar.obtainMessage(100, -1, -1));
            }
        }
        gb.delete(this.lw);
        boolean z = this.iwK;
        boolean z2 = this.bwT;
        if (!z && !z2) {
            rpe();
            this.bwT = true;
        }
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().pFY(this);
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        int i = this.pn;
        int i2 = message.what;
        if (this.LQ != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.pn == 205 || this.pn == 207 || this.pn == 209) {
                            this.LQ.cHk();
                            this.ED = SystemClock.elapsedRealtime();
                            this.pn = 206;
                            if (this.kf > 0) {
                                this.LQ.gb(this.kf, this.Ofk);
                                this.kf = -1L;
                            }
                            if (this.ixo != null) {
                                pFY(this.OR);
                                return;
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.ZMn) {
                            this.fw += this.CJb;
                        }
                        this.ZMn = false;
                        this.CJb = 0L;
                        this.BPf = Long.MIN_VALUE;
                        if (this.pn == 206 || this.pn == 207 || this.pn == 209) {
                            this.LQ.Ofk();
                            this.pn = 207;
                            this.vA = false;
                            for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().gq(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.LQ.Db();
                        this.pn = 201;
                        return;
                    case 103:
                        try {
                            Wm();
                            break;
                        } catch (Throwable unused) {
                        }
                        for (WeakReference<gb.InterfaceC0184gb> weakReference2 : this.ax) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().ax(this);
                            }
                        }
                        this.pn = 203;
                        return;
                    case 104:
                        if (this.pn == 202 || this.pn == 208) {
                            this.LQ.id();
                            return;
                        }
                        break;
                    case 105:
                        if (this.pn == 205 || this.pn == 206 || this.pn == 208 || this.pn == 207 || this.pn == 209) {
                            this.LQ.Czi();
                            this.pn = 208;
                            return;
                        }
                        break;
                    case 106:
                        if (this.pn == 206 || this.pn == 207 || this.pn == 209) {
                            this.LQ.gb(((Long) message.obj).longValue(), this.Ofk);
                            return;
                        }
                        break;
                    case 107:
                        eo();
                        if (this.pn == 201 || this.pn == 203) {
                            com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar = (com.bykv.vk.openvk.gb.gb.gb.ax.ax) message.obj;
                            if (TextUtils.isEmpty(axVar.jK())) {
                                axVar.gb(com.bykv.vk.openvk.gb.gb.gb.ax.pFY());
                            }
                            if (axVar.lw()) {
                                this.LQ.gb(axVar.YM());
                                axVar.YM();
                            } else {
                                File file = new File(axVar.jK(), axVar.ZMn());
                                if (file.exists()) {
                                    gb(axVar, file);
                                } else {
                                    ax(axVar);
                                }
                            }
                            this.pn = 202;
                            return;
                        }
                        break;
                    case 108:
                    case 109:
                    default:
                        return;
                    case 110:
                        this.LQ.gb((SurfaceHolder) message.obj);
                        this.LQ.pFY(true);
                        this.pst.await(1L, TimeUnit.SECONDS);
                        pst();
                        return;
                    case 111:
                        this.nU = new Surface((SurfaceTexture) message.obj);
                        this.LQ.gb(this.nU);
                        this.LQ.pFY(true);
                        this.pst.await(1L, TimeUnit.SECONDS);
                        pst();
                        return;
                }
                this.pn = 200;
                if (this.Is) {
                    return;
                }
                com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar = new com.bykv.vk.openvk.gb.gb.gb.ax.gb(308, i2);
                gbVar.gb(i + "," + i2);
                for (WeakReference<gb.InterfaceC0184gb> weakReference3 : this.ax) {
                    if (weakReference3 != null && weakReference3.get() != null) {
                        weakReference3.get().gb(this, gbVar);
                    }
                }
                this.Is = true;
            } catch (Throwable unused2) {
            }
        }
    }

    private void pFY(Runnable runnable) {
        if (runnable == null || Ofk()) {
            return;
        }
        if (!this.Db) {
            runnable.run();
        } else {
            gb(runnable);
        }
    }

    public void pFY(final boolean z) {
        rpe rpeVar;
        if (Ofk() || (rpeVar = this.YM) == null) {
            return;
        }
        rpeVar.post(new Runnable() { // from class: com.bykv.vk.openvk.gb.gb.pFY.ax.gq.8
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.Ofk() || gq.this.LQ == null) {
                    return;
                }
                try {
                    gq.this.OR = z;
                    gq.this.LQ.gq(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void pFY(int i) {
        this.Ofk = i;
    }

    private void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, File file) {
        if (axVar.gb()) {
            pFY(axVar, file);
        } else {
            gb(file);
        }
    }

    private void gb(File file) {
        file.getAbsolutePath();
        try {
            if (com.bykv.vk.openvk.gb.gb.gb.ax.ax()) {
                pFY(file.getAbsolutePath());
            } else {
                this.LQ.gb(file.getAbsolutePath());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax.gb
    public void gb(ax axVar, int i) {
        if (this.LQ != axVar) {
            return;
        }
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().pFY(this, i);
            }
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax.pFY
    public void gb(ax axVar) {
        this.pn = 209;
        gb.delete(this.lw);
        rpe rpeVar = this.YM;
        if (rpeVar != null) {
            rpeVar.removeCallbacks(this.Lb);
        }
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().gb(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax.InterfaceC0187ax
    public boolean gb(ax axVar, int i, int i2) {
        lK();
        this.pn = 200;
        rpe rpeVar = this.YM;
        if (rpeVar != null) {
            rpeVar.removeCallbacks(this.Lb);
        }
        if (gb(i, i2)) {
            lw();
        }
        if (!this.MW.get()) {
            return true;
        }
        this.MW.set(false);
        com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar = new com.bykv.vk.openvk.gb.gb.gb.ax.gb(i, i2);
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().gb(this, gbVar);
            }
        }
        return true;
    }

    private void gb(Runnable runnable) {
        try {
            if (this.Wm == null) {
                this.Wm = new ArrayList<>();
            }
            this.Wm.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax.Czi
    public void gb(ax axVar, int i, int i2, int i3, int i4) {
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().gb((com.bykv.vk.openvk.gb.gb.gb.gb) this, i, i2);
            }
        }
    }

    public void gb(gb.InterfaceC0184gb interfaceC0184gb) {
        if (interfaceC0184gb == null) {
            return;
        }
        for (WeakReference<gb.InterfaceC0184gb> weakReference : this.ax) {
            if (weakReference != null && weakReference.get() == interfaceC0184gb) {
                return;
            }
        }
        this.ax.add(new WeakReference<>(interfaceC0184gb));
    }

    public void gb(int i) {
        if (Ofk()) {
            return;
        }
        this.oD = i;
    }

    public boolean gb(float f) {
        PlaybackParams playbackParamsJK;
        if (f <= 0.0f) {
            return false;
        }
        try {
            if (this.LQ == null || !ax()) {
                return false;
            }
            try {
                playbackParamsJK = this.LQ.jK();
            } catch (Throwable th) {
                CJb.ax("CSJ_VIDEO_MEDIA", "getPlaybackParams error:" + th.getMessage());
                playbackParamsJK = null;
            }
            if ((playbackParamsJK != null ? playbackParamsJK.getSpeed() : 0.0f) == f) {
                return true;
            }
            com.bykv.vk.openvk.gb.gb.gb.pFY pfy = new com.bykv.vk.openvk.gb.gb.gb.pFY();
            pfy.gb(f);
            this.LQ.gb(pfy);
            return true;
        } catch (Throwable th2) {
            CJb.gb("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th2);
            return false;
        }
    }
}
