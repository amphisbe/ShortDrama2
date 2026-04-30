package com.bytedance.sdk.component.adexpress.gb.pFY;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.gb.ax.gb;
import com.bytedance.sdk.component.utils.eo;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class jK extends ax {
    private static File gb;
    private static volatile jK pFY;
    private AtomicBoolean ax = new AtomicBoolean(true);
    private AtomicBoolean gq = new AtomicBoolean(false);
    private boolean jK = false;
    private AtomicBoolean cHk = new AtomicBoolean(false);
    private AtomicInteger Czi = new AtomicInteger(0);
    private AtomicLong Ofk = new AtomicLong();

    public static jK pFY() {
        if (pFY == null) {
            synchronized (jK.class) {
                try {
                    if (pFY == null) {
                        pFY = new jK();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public void Czi() {
        gb(false);
    }

    private void Is() {
        if (this.Czi.getAndSet(0) <= 0 || System.currentTimeMillis() - this.Ofk.get() <= 600000) {
            return;
        }
        Czi();
    }

    private void LQ() {
        com.bytedance.sdk.component.adexpress.gq.gq.pFY(new com.bytedance.sdk.component.Ofk.Ofk("init") { // from class: com.bytedance.sdk.component.adexpress.gb.pFY.jK.1
            @Override // java.lang.Runnable
            public void run() {
                Ofk.gb();
                jK.this.ax.set(false);
                jK.this.gq();
                jK.this.Czi();
                if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() != null && eo.gb(com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().pFY()) && com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() != null) {
                    com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().gq();
                }
            }
        }, 10);
    }

    public static File Ofk() {
        if (gb == null) {
            try {
                File file = new File(new File(gq.gb(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                gb = file;
            } catch (Throwable unused) {
            }
        }
        return gb;
    }

    public boolean gb(com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar) {
        if (gbVar == null) {
            return false;
        }
        return gb(gbVar.gb()) || gb(gbVar.jK()) || gb(gbVar.cHk());
    }

    public void id() {
        this.cHk.set(true);
        this.jK = false;
        this.gq.set(false);
    }

    public boolean jK() {
        return this.jK;
    }

    private jK() {
        LQ();
    }

    public void ax() {
        LQ();
    }

    public com.bytedance.sdk.component.adexpress.gb.ax.gb cHk() {
        return Ofk.pFY();
    }

    @Override // com.bytedance.sdk.component.adexpress.gb.pFY.ax
    public File gb() {
        return Ofk();
    }

    public void gq() {
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarPFY = Ofk.pFY();
        if (gbVarPFY != null && gbVarPFY.Ofk()) {
            boolean zGb = gb(gbVarPFY);
            if (!zGb) {
                Ofk.gq();
            }
            this.jK = zGb;
        }
    }

    public void gb(boolean z) {
        List<gb.C0217gb> listGb;
        boolean z2;
        if (this.ax.get()) {
            return;
        }
        try {
            if (this.gq.get()) {
                if (z) {
                    this.Czi.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z3 = true;
            this.gq.set(true);
            com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarJK = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().jK();
            com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarPFY = Ofk.pFY();
            if (gbVarJK != null && gbVarJK.Ofk()) {
                if (!Ofk.pFY(gbVarJK)) {
                    this.gq.set(false);
                    this.Ofk.set(System.currentTimeMillis());
                    return;
                }
                if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() != null) {
                    com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().ax().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.gb.pFY.jK.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.jK.jK.gb().pFY();
                        }
                    });
                }
                Ofk.gb(gbVarJK);
                boolean zGb = (gbVarJK.jK() == null || TextUtils.isEmpty(gbVarJK.jK().gb())) ? false : gb(gbVarJK.jK().gb());
                if (gbVarJK.gb().size() != 0) {
                    listGb = gb(gbVarJK, gbVarPFY);
                    z2 = listGb != null;
                } else {
                    listGb = null;
                    z2 = zGb;
                }
                if (!zGb) {
                    List<gb.C0217gb> listPFY = pFY(gbVarJK, gbVarPFY);
                    if (listGb == null || listPFY == null) {
                        listGb = listPFY;
                    } else {
                        listGb.addAll(listPFY);
                    }
                    if (listPFY == null) {
                        z3 = false;
                    }
                    if (listPFY == null) {
                        this.gq.set(false);
                    }
                    z2 = z3;
                }
                if (z2 && gb(gbVarJK)) {
                    Ofk.gb(gbVarJK);
                    Ofk.ax();
                    pFY(listGb);
                }
                gq();
                this.gq.set(false);
                this.Ofk.set(System.currentTimeMillis());
                Is();
                return;
            }
            this.gq.set(false);
            gb(109);
        } catch (Throwable unused) {
        }
    }

    public void pFY(boolean z) {
        this.cHk.set(z);
    }
}
