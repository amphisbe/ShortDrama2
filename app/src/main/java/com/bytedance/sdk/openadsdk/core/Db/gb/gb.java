package com.bytedance.sdk.openadsdk.core.Db.gb;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.gb.gb.gb.cHk.gq;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.Db.pFY.jK;
import com.bytedance.sdk.openadsdk.core.Rct.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.BPf;
import com.bytedance.sdk.openadsdk.gq.Czi;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class gb implements ax, rpe.gb, com.bytedance.sdk.openadsdk.core.Db.pFY.gb {
    protected jK Czi;
    protected boolean ED;

    @NonNull
    protected final Context Is;
    protected cHk OR;

    @NonNull
    protected final bwT Ofk;
    private long UF;
    protected pFY Wm;
    protected boolean YM;
    protected com.bytedance.sdk.openadsdk.core.Db.gq.ax cHk;
    protected SurfaceHolder gq;
    protected ax.gb ixo;
    protected SurfaceTexture jK;
    protected final ViewGroup lK;
    protected boolean lw;
    protected long nU;
    protected long oD;
    protected boolean pst;
    protected WeakReference<ax.pFY> rpe;
    protected String gb = "TTAD.VideoController";
    protected final int pFY = 100;
    protected final rpe ax = new rpe(Looper.getMainLooper(), this);
    protected long id = 0;
    protected long LQ = 0;
    protected final List<Runnable> Rct = new ArrayList();
    protected boolean Db = false;
    protected boolean pn = false;
    protected boolean kf = true;
    protected boolean ZMn = false;
    protected boolean fw = false;
    protected boolean BPf = false;
    protected AtomicBoolean CJb = new AtomicBoolean(false);
    protected AtomicBoolean eo = new AtomicBoolean(false);
    protected boolean bwT = true;
    protected boolean MW = false;
    protected Runnable vA = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gb.gb.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z = gb.this.Db;
            gb.this.CJb();
        }
    };
    private long Xia = 0;
    private boolean iwK = true;
    private int Lb = 1;
    private final AtomicBoolean Dy = new AtomicBoolean(false);

    public final void OR() {
        this.MW = true;
        kf.gb gbVar = new kf.gb();
        gbVar.pFY(cHk());
        gbVar.gq(id() / ((long) MW()));
        gbVar.ax(Czi());
        gbVar.ax(this.pst);
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.pFY(Rct(), gbVar);
    }

    public void ax(long j) {
        this.Xia = j;
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
    }

    public void gq(long j) {
        this.nU = j;
    }

    public void jK(boolean z) {
        this.bwT = z;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean kf() {
        return true;
    }

    public final void oD() {
        this.MW = true;
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(this.Ofk, this.Czi, this.Wm);
    }

    public void pFY(long j) {
        this.id = j;
        this.LQ = Math.max(this.LQ, j);
    }

    public final void pst() {
        this.MW = true;
        kf.gb gbVar = new kf.gb();
        gbVar.pFY(cHk());
        gbVar.gq(id() / ((long) MW()));
        gbVar.ax(Czi());
        gbVar.gb(ZMn());
        gbVar.ax(this.pst);
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(this.Czi, gbVar);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Db.gb.gb$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[BPf.gb.values().length];
            gb = iArr;
            try {
                iArr[BPf.gb.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[BPf.gb.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[BPf.gb.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void Xia() {
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gq(0);
            this.Czi.gb(false, false);
            this.Czi.ax(false);
            this.Czi.jK();
            this.Czi.Czi();
        }
    }

    private boolean YM() {
        jK jKVar = this.Czi;
        if (jKVar != null) {
            return jKVar.Db() instanceof gq;
        }
        return false;
    }

    public void BPf() {
        if (this.Rct.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.Rct).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.Rct.clear();
    }

    public void CJb() {
        this.ax.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gb.gb.3
            @Override // java.lang.Runnable
            public void run() {
                gb gbVar = gb.this;
                if (gbVar.cHk != null) {
                    boolean z = gbVar.Db;
                    gb.this.cHk.LQ();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final long Czi() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar == null) {
            return 0L;
        }
        return axVar.kf();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean Db() {
        return this.pn;
    }

    public boolean ED() {
        return this.kf;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public com.bykv.vk.openvk.gb.gb.gb.gb Is() {
        return this.cHk;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final int LQ() {
        return com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(this.LQ, this.nU);
    }

    public int MW() {
        return this.Lb;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final int Ofk() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar == null) {
            return 0;
        }
        return axVar.YM();
    }

    public boolean UF() {
        return this.pst;
    }

    public boolean Wm() {
        return this.YM;
    }

    public long ZMn() {
        return this.oD;
    }

    public void ax(boolean z) {
        this.BPf = z;
    }

    public boolean bwT() {
        return this.ZMn;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public long cHk() {
        return this.id;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    /* JADX INFO: renamed from: eo, reason: merged with bridge method [inline-methods] */
    public final jK Rct() {
        return this.Czi;
    }

    public void fw() {
        if (this.cHk == null) {
            return;
        }
        if (YM()) {
            SurfaceTexture surfaceTexture = this.jK;
            if (surfaceTexture == null || surfaceTexture == this.cHk.CJb()) {
                return;
            }
            this.cHk.gb(this.jK);
            return;
        }
        SurfaceHolder surfaceHolder = this.gq;
        if (surfaceHolder == null || surfaceHolder == this.cHk.BPf()) {
            return;
        }
        this.cHk.gb(this.gq);
    }

    public void gb(ax.gq gqVar) {
    }

    public final void gq(boolean z) {
        this.iwK = z;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final long id() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar == null) {
            return 0L;
        }
        return axVar.ZMn();
    }

    public final void ixo() {
        if (bwT.cHk(this.Ofk) && this.eo.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Db.gb.gb.5
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    try {
                        gbVar.pFY("video_player");
                        gbVar.gq(iwK.gb(gb.this.Ofk));
                        gbVar.gb(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return gbVar;
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void jK(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view) {
        gb(pfy, view, false);
    }

    public final boolean lK() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        return axVar == null || axVar.pFY();
    }

    public boolean lw() {
        return this.iwK;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final boolean pn() {
        return this.lw;
    }

    public final boolean rpe() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        return axVar != null && axVar.cHk();
    }

    public final void vA() {
        com.bytedance.sdk.openadsdk.gq.gb.gq.gb(com.bytedance.sdk.openadsdk.Wm.gb.gb(this.Ofk.GwD(), true, this.Ofk), 5, this.Ofk.yP());
    }

    public gb(Context context, @NonNull bwT bwt, ViewGroup viewGroup) {
        this.Ofk = bwt;
        this.Is = context;
        this.lK = viewGroup;
        this.gb += hashCode();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void ax(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view) {
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.id();
        }
        gb(true, 3);
    }

    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view, boolean z) {
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void gq(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view) {
        if (this.BPf) {
            ax(false);
            jK jKVar = this.Czi;
            if (jKVar != null) {
                jKVar.pFY(this.lK);
            }
            gb(1);
            return;
        }
        gb(true, 3);
    }

    public final void jK(long j) {
        this.id = j;
        this.LQ = Math.max(this.LQ, j);
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gb();
        }
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.gb(true, this.id, this.YM);
        }
    }

    public final long nU() {
        return cHk() + Czi();
    }

    public void pFY(Runnable runnable) {
        this.Rct.add(runnable);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        if (!bwT.cHk(this.Ofk)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Db.gb.gb.2
            @Override // com.bytedance.sdk.openadsdk.ZMn.gq
            public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                try {
                    gbVar.pFY("video_player");
                    gbVar.gq(iwK.gb(gb.this.Ofk));
                    gbVar.gb(BuildConfig.VERSION_NAME);
                } catch (Throwable unused) {
                }
                return gbVar;
            }
        });
        return false;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public void pFY(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, SurfaceHolder surfaceHolder) {
        this.Db = false;
        this.gq = null;
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.gb(false);
        }
    }

    private boolean ax(int i) {
        return this.Czi.pFY(i);
    }

    public void gb(Runnable runnable) {
        if (this.Czi.ED() && this.Db) {
            runnable.run();
        } else {
            pFY(runnable);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public void pFY(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, SurfaceTexture surfaceTexture) {
        this.Db = false;
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.gb(false);
        }
        this.jK = null;
        BPf();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, SurfaceHolder surfaceHolder) {
        this.Db = true;
        this.gq = surfaceHolder;
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar == null) {
            return;
        }
        axVar.gb(surfaceHolder);
        BPf();
    }

    public final void pFY(boolean z) {
        this.pn = z;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, SurfaceTexture surfaceTexture) {
        this.Db = true;
        this.jK = surfaceTexture;
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.gb(surfaceTexture);
            this.cHk.gb(this.Db);
        }
        BPf();
    }

    public void pFY(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        pFY pfy = (pFY) axVar;
        this.Wm = pfy;
        this.YM = pfy.Is();
        axVar.gq(String.valueOf(this.Ofk.ItR()));
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void pFY(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view) {
        pFY(pfy, view, false, false);
    }

    public final void pFY(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view, boolean z, boolean z2) {
        ax(!this.BPf);
        Context context = this.Is;
        if (context != null && (context instanceof Activity)) {
            if (this.BPf) {
                gb(z ? 8 : 0);
                jK jKVar = this.Czi;
                if (jKVar != null) {
                    jKVar.gb(this.lK);
                    this.Czi.ax(false);
                }
            } else {
                gb(1);
                jK jKVar2 = this.Czi;
                if (jKVar2 != null) {
                    jKVar2.pFY(this.lK);
                    this.Czi.ax(false);
                }
            }
            WeakReference<ax.pFY> weakReference = this.rpe;
            ax.pFY pfy2 = weakReference != null ? weakReference.get() : null;
            if (pfy2 != null) {
                pfy2.gb(this.BPf);
            }
        }
    }

    public void gb(boolean z) {
        this.kf = z;
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gq(z);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final void gb(final boolean z, String str) {
        this.YM = z;
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.pFY(z);
            com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(this.Czi, z, str);
        }
        if (this.OR != null) {
            if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
                this.OR.gb(z);
            } else {
                this.ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gb.gb.4
                    @Override // java.lang.Runnable
                    public void run() {
                        gb.this.OR.gb(z);
                    }
                });
            }
        }
    }

    public final void gb(ax.pFY pfy) {
        this.rpe = new WeakReference<>(pfy);
    }

    public final void gb(int i) {
        Context context = this.Is;
        if (context == null) {
            return;
        }
        boolean z = i == 0 || i == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
            if (!z) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void pFY(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, int i) {
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.cHk();
        }
    }

    public final void pFY(Czi czi) {
        this.MW = true;
        kf.gb gbVar = new kf.gb();
        gbVar.pFY(cHk());
        gbVar.gq(id() / ((long) MW()));
        gbVar.ax(Czi());
        gbVar.gq(Ofk());
        gbVar.gb(ZMn());
        gbVar.ax(this.pst);
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.pFY(this.Czi, gbVar, czi);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view, boolean z, boolean z2) {
        if (this.kf) {
            pFY();
        }
        if (z && !this.kf && !lK()) {
            this.Czi.pFY(!rpe(), false);
            this.Czi.gb(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null && axVar.cHk()) {
            this.Czi.cHk();
            this.Czi.jK();
        } else {
            this.Czi.cHk();
        }
    }

    public void pFY(int i) {
        this.Lb = i;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final void pFY() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.Is();
        }
        if (this.ED || !this.CJb.get()) {
            return;
        }
        pst();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, int i, boolean z) {
        if (this.Is == null) {
            return;
        }
        long j = (long) (((((long) i) * r0) * 1.0f) / 100.0f);
        if (this.nU > 0) {
            this.UF = (int) j;
        } else {
            this.UF = 0L;
        }
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gb(this.UF);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public final void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, int i) {
        if (this.cHk == null) {
            return;
        }
        gb(this.UF, ax(i));
    }

    private void gb(long j, boolean z) {
        if (this.cHk == null) {
            return;
        }
        if (z) {
            Xia();
        }
        this.cHk.gb(j);
    }

    public final void gb(Czi czi) {
        boolean z = false;
        if (this.CJb.compareAndSet(false, true)) {
            this.MW = true;
            cHk chk = this.OR;
            if (chk != null) {
                chk.gb(id(), Wm());
            }
            kf.gb gbVar = new kf.gb();
            gbVar.gb(lw());
            gbVar.gq(id());
            com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
            if (axVar != null && axVar.pn()) {
                z = true;
            }
            gbVar.pFY(z);
            gbVar.ax(this.pst);
            com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(ZMn.gb(), this.Czi, gbVar, czi);
        }
    }

    public final void gb(com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar) {
        this.MW = true;
        kf.gb gbVar2 = new kf.gb();
        gbVar2.ax(Czi());
        gbVar2.gq(id() / ((long) MW()));
        gbVar2.pFY(cHk());
        gbVar2.gb(gbVar);
        gbVar2.ax(this.pst);
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.ax(Rct(), gbVar2);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public final void gb(ax.gb gbVar) {
        this.ixo = gbVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.gb
    public final void gb(BPf.gb gbVar, String str) {
        int i = AnonymousClass6.gb[gbVar.ordinal()];
        if (i == 1) {
            pFY();
            return;
        }
        if (i == 2) {
            gq();
        } else {
            if (i != 3) {
                return;
            }
            ax();
            this.ZMn = false;
            this.fw = true;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(long j) {
        this.oD = j;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean gb(float f) {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.gb(f);
        }
        return false;
    }

    public void gb(long j, long j2) {
        if (!this.Dy.get() && com.bytedance.sdk.openadsdk.cHk.gb.gb().ax() && (j * 1.0d) / j2 > 0.3d) {
            this.Dy.set(true);
            if (this.Ofk != null) {
                com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("videoPercent30", this.Ofk);
            }
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(SurfaceTexture surfaceTexture) {
        this.pst = true;
    }
}
