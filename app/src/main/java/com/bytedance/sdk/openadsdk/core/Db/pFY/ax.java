package com.bytedance.sdk.openadsdk.core.Db.pFY;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.WorkerThread;
import com.bykv.vk.openvk.gb.gb.gb.gb;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.component.utils.id;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Db.pFY.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.Wm;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.Czi;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;
import com.bytedance.sdk.openadsdk.pn.Db;
import com.bytedance.sdk.openadsdk.pn.pn;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax extends com.bytedance.sdk.openadsdk.core.Db.gb.gb {
    private boolean Ah;
    private int Bn;
    private Czi ChH;
    private final boolean Dy;
    private final gb.InterfaceC0184gb HMo;
    private final boolean HzY;
    private final String Lb;
    private WeakReference<ax.gq> QLD;
    private long UF;
    private final Runnable VsY;
    private long Xia;
    private pFY cP;
    private final boolean iwK;
    private boolean jnv;
    private int jtD;
    private int sNp;
    private final lK.gb tR;
    private int td;
    private WeakReference<gb> we;
    private int xQf;

    public interface gb {
        void cHk();

        void gb(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gq(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HzY() {
        this.jtD++;
        jK jKVar = this.Czi;
        if (jKVar == null) {
            return;
        }
        jKVar.pFY();
        ax.gb gbVar = this.ixo;
        if (gbVar != null) {
            gbVar.gb(this.Xia, com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(this.id, this.nU));
        }
        this.Xia = System.currentTimeMillis() - this.UF;
        if (this.jnv) {
            this.Czi.gb(this.Ofk, (WeakReference<Context>) null, true);
        }
        if (!this.ED) {
            this.ED = true;
            long j = this.nU;
            pFY(j, j);
            long j2 = this.nU;
            this.id = j2;
            this.LQ = j2;
            pFY(this.ChH);
        }
        if (!this.kf && this.BPf) {
            jK(this.Czi, null);
        }
        this.pn = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QLD() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar;
        int i;
        int i2;
        try {
            if (we() != null && (axVar = this.cHk) != null && this.lK != null) {
                int iGq = axVar.gq();
                int iJK = this.cHk.jK();
                final int width = this.lK.getWidth();
                final int height = this.lK.getHeight();
                if (width > 0 && height > 0 && iJK > 0 && iGq > 0) {
                    if (iGq == iJK) {
                        i2 = width > height ? height : width;
                        i = i2;
                    } else if (iGq > iJK) {
                        i2 = (int) ((((double) width) * 1.0d) / ((double) ((iGq * 1.0f) / iJK)));
                        i = width;
                    } else {
                        i = (int) ((((double) height) * 1.0d) / ((double) ((iJK * 1.0f) / iGq)));
                        i2 = height;
                    }
                    if (i2 <= height && i2 > 0) {
                        height = i2;
                    }
                    if (i <= width && i > 0) {
                        width = i;
                    }
                    this.ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                if (ax.this.we() instanceof TextureView) {
                                    ((TextureView) ax.this.we()).setLayoutParams(layoutParams);
                                    String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).gb;
                                } else if (ax.this.we() instanceof SurfaceView) {
                                    ((SurfaceView) ax.this.we()).setLayoutParams(layoutParams);
                                    String unused2 = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).gb;
                                }
                            } catch (Throwable unused3) {
                                String unused4 = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).gb;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Objects.toString(this.Is);
            Objects.toString(we());
        } catch (Throwable th) {
            th.toString();
        }
    }

    private void jnv() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            if (!axVar.Czi()) {
                this.cHk.gb(false, this.id, this.YM);
            } else if (this.Db) {
                CJb();
            } else {
                pFY(this.vA);
            }
        }
        if (this.CJb.get()) {
            OR();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.gb.gb.gb.cHk.pFY we() {
        jK jKVar;
        if (this.Is.getResources().getConfiguration().orientation != 1 || (jKVar = this.Czi) == null) {
            return null;
        }
        return jKVar.Db();
    }

    public void Czi(boolean z) {
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gb();
        }
        jK jKVar2 = this.Czi;
        if (jKVar2 != null && z) {
            jKVar2.fw();
        }
        jnv();
    }

    public int Dy() {
        return this.xQf;
    }

    public void Lb() {
        if (this.cHk != null) {
            pFY(false);
            oD();
            this.CJb.set(false);
            this.ED = false;
            gb(this.ChH);
            this.cHk.id();
        }
    }

    public void Xia() {
        if (this.Ah && this.bwT) {
            this.Ah = false;
            lK.gb(this.tR);
        }
    }

    public void YM() {
        if (this.Ah || !this.bwT) {
            return;
        }
        Context applicationContext = ZMn.gb().getApplicationContext();
        this.Ah = true;
        lK.gb(this.tR, applicationContext);
    }

    public void cHk(boolean z) {
        this.jnv = z;
    }

    public void iwK() {
        com.bytedance.sdk.openadsdk.core.Rct.cHk chk = this.OR;
        if (chk != null) {
            chk.gb(13);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void jK() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.Rct();
            this.cHk = null;
        }
        if (this.jnv) {
            if ("embeded_ad".equals(this.Lb)) {
                this.Czi.CJb();
            } else {
                this.Czi.gb(this.Ofk, (WeakReference<Context>) null, true);
            }
            this.ax.removeCallbacksAndMessages(null);
            this.Rct.clear();
            if (this.kf) {
                Xia();
            }
        }
    }

    public ax(Context context, ViewGroup viewGroup, bwT bwt, String str, boolean z, boolean z2, boolean z3, Czi czi) {
        super(context, bwt, viewGroup);
        this.UF = 0L;
        this.Xia = 0L;
        this.jnv = true;
        this.td = 0;
        this.Bn = 0;
        this.HMo = new gb.InterfaceC0184gb() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1
            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void ax(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, 5);
                            com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, 5);
                            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR != null) {
                                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR.gb(9);
                            }
                        } catch (Exception unused) {
                        }
                        ax.this.HzY();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk.BuU();
                if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
                    return;
                }
                gqVarGb.gq(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).id);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void pFY(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i) {
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gq(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk.BuU();
                if (gqVarBuU != null && (gqVarGb = gqVarBuU.gb()) != null) {
                    gqVarGb.pFY(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).id);
                }
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, 3);
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR != null) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR.gb(0);
                }
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void jK(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk.BuU();
                if (gqVarBuU != null && (gqVarGb = gqVarBuU.gb()) != null) {
                    gqVarGb.ax(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).id);
                }
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR != null) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR.gb(1);
                }
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void pFY(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.removeCallbacks(ax.this.VsY);
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ax.this.QLD != null && ax.this.QLD.get() != null) {
                            ax.this.QLD.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi != null) {
                            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.pFY();
                        }
                    }
                });
                if (ax.this.iwK) {
                    return;
                }
                ax axVar = ax.this;
                axVar.gb(axVar.ChH);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, long j) {
                if (!((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).eo.get()) {
                    ax.this.ixo();
                }
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).lw = false;
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.removeCallbacks(ax.this.VsY);
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi != null) {
                            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.pFY();
                        }
                        if (!((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).kf || ax.this.we == null || ax.this.we.get() == null) {
                            return;
                        }
                        ((gb) ax.this.we.get()).cHk();
                    }
                });
                ax.this.vA();
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, 0);
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR != null) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR.ax();
                }
                ax axVar = ax.this;
                axVar.gb(axVar.ChH);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, final com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar2) {
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                if (bwT.cHk(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk)) {
                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.5
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            try {
                                gbVar3.pFY("video_player");
                                gbVar3.gq(iwK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk));
                                gbVar3.gb(BuildConfig.VERSION_NAME);
                            } catch (Throwable unused) {
                            }
                            return gbVar3;
                        }
                    });
                }
                String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).gb;
                gbVar2.gb();
                gbVar2.pFY();
                gbVar2.ax();
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        int iGb = gbVar2.gb();
                        int iPFY = gbVar2.pFY();
                        if (!ax.this.rpe() || iPFY == -1004) {
                            if (ax.this.gq(iGb, iPFY)) {
                                String unused2 = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).gb;
                                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, (WeakReference<Context>) null, false);
                                ax.this.pFY(true);
                                ax.this.jK();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi != null) {
                                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.pFY();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ixo != null) {
                                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ixo.pFY(ax.this.Xia, com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).id, ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).nU));
                            }
                            if (ax.this.QLD == null || ax.this.QLD.get() == null || ax.this.rpe()) {
                                return;
                            }
                            ((ax.gq) ax.this.QLD.get()).gb(iGb, iPFY);
                        }
                    }
                });
                ax.this.gb(gbVar2);
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk.BuU();
                if (gqVarBuU != null && (gqVarGb = gqVarBuU.gb()) != null) {
                    gqVarGb.gb(com.bytedance.sdk.openadsdk.core.Rct.gb.gb.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, 6);
                com.bytedance.sdk.openadsdk.Wm.gb.ax.pFY(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk);
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR != null) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR.gb(14);
                }
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, boolean z4) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi != null) {
                            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.pFY();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i, int i2) {
                id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ax.this.QLD();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i, int i2, int i3) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).lw = true;
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi != null) {
                            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.ZMn();
                            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.postDelayed(ax.this.VsY, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, 2);
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR != null) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR.gb(4);
                }
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).lw = false;
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.removeCallbacks(ax.this.VsY);
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.pFY();
                    }
                });
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, 0);
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR != null) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).OR.gb(5);
                }
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, final long j, final long j2) {
                if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).id) < 50) {
                    return;
                }
                if (!((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).eo.get()) {
                    ax.this.ixo();
                }
                ax axVar = ax.this;
                axVar.gb(axVar.ChH);
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ax.this.gb(j, j2);
                        ax.this.pFY(j, j2);
                    }
                });
            }
        };
        this.jtD = 0;
        this.VsY = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi != null) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Ofk, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.pFY();
                    ax.this.pFY(true);
                    String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).gb;
                }
            }
        };
        this.tR = new lK.gb() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.6
            @Override // com.bytedance.sdk.component.utils.lK.gb
            @WorkerThread
            public void gb(Context context2, Intent intent, boolean z4, final int i) {
                UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ax.this.cHk(i);
                    }
                });
            }
        };
        this.Ah = false;
        this.sNp = fw.ax(context);
        gb(z);
        this.Lb = str;
        try {
            this.td = viewGroup.getWidth();
            this.Bn = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        gb(context);
        this.iwK = true;
        this.Dy = z2;
        this.HzY = z3;
        if (czi != null) {
            this.ChH = czi;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cHk(int i) {
        jK(i);
        if (i == 4) {
            this.ZMn = false;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gq() {
        gb(true, 3);
    }

    private void ax(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        axVar.gq(0);
        this.cHk.gb(axVar);
        this.UF = System.currentTimeMillis();
        this.Czi.ax(8);
        this.Czi.ax(0);
        gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).cHk == null) {
                    return;
                }
                ax.this.UF = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).Czi.gq(0);
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).cHk.gb(true, ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).id, ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) ax.this).YM);
            }
        });
        if (this.kf) {
            YM();
        }
    }

    public void gq(int i) {
        this.xQf = i;
    }

    public void pFY(int i, int i2) {
        gb(i, i2);
        jK jKVar = this.Czi;
        if (jKVar == null || i <= 0 || i2 <= 0) {
            return;
        }
        jKVar.ax(i, i2);
        this.Czi.gb(i, i2);
        QLD();
    }

    public void gb(final cHk.gb gbVar) {
        jK jKVar;
        if (!this.kf || (jKVar = this.Czi) == null) {
            return;
        }
        jKVar.gb(new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.ax.2
            @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.gb
            public void gb(View view, int i) {
                cHk.gb gbVar2 = gbVar;
                if (gbVar2 != null) {
                    gbVar2.gb(view, i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(long j, long j2) {
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        this.Ofk.ax(j);
        this.id = j;
        this.nU = j2;
        this.Czi.gb(j, j2);
        this.Czi.gb(com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(j, j2));
        try {
            ax.gb gbVar = this.ixo;
            if (gbVar != null) {
                gbVar.gb(j, j2);
            }
        } catch (Throwable th) {
            CJb.gb(this.gb, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = this.Ofk.BuU();
        if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
            return;
        }
        gqVarGb.gb(j, j2, this.OR);
    }

    public void gb(PAGNativeAd pAGNativeAd) {
        jK jKVar;
        if (!this.kf || (jKVar = this.Czi) == null) {
            return;
        }
        jKVar.gb(pAGNativeAd);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void ax() {
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gb();
        }
        jK jKVar2 = this.Czi;
        if (jKVar2 != null) {
            jKVar2.fw();
        }
        jnv();
    }

    private void jK(int i) {
        if (this.sNp == i) {
            return;
        }
        this.sNp = i;
        if (i != 4 && i != 0) {
            this.fw = false;
        }
        if (!this.fw && !Db() && this.Dy) {
            ax(2, i);
        }
        WeakReference<gb> weakReference = this.we;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.we.get().gb(this.sNp);
    }

    public void gb(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.td = i;
        this.Bn = i2;
    }

    public void gb(pFY pfy) {
        this.cP = pfy;
    }

    private void gb(Context context) {
        ViewGroup db;
        ax axVar;
        if (this.kf) {
            db = new pn(context);
        } else {
            db = new Db(context);
        }
        ViewGroup viewGroup = db;
        if (this.kf) {
            axVar = this;
            axVar.Czi = new jK(context, viewGroup, true, 17, this.Ofk, axVar, ED());
        } else {
            axVar = this;
            axVar.Czi = new gq(context, viewGroup, true, 17, axVar.Ofk, axVar, false);
        }
        axVar.Czi.gb(this);
    }

    private boolean ax(int i, int i2) {
        if (i2 == 0) {
            pFY();
            this.ZMn = true;
            jK jKVar = this.Czi;
            if (jKVar != null) {
                jKVar.gb(this.Ofk, (WeakReference<Context>) null, false);
            }
        }
        if (i2 != 4 && i2 != 0) {
            jK jKVar2 = this.Czi;
            if (jKVar2 != null) {
                jKVar2.gb();
            }
            pFY();
            this.ZMn = true;
            this.fw = false;
            jK jKVar3 = this.Czi;
            if (jKVar3 != null) {
                return jKVar3.gb(i, this.Ofk.hZZ(), this.HzY);
            }
        } else if (i2 == 4) {
            this.ZMn = false;
            jK jKVar4 = this.Czi;
            if (jKVar4 != null) {
                jKVar4.kf();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.Rct.cHk gb(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.Ofk.Qj()) {
            return null;
        }
        if (this.OR == null) {
            this.OR = com.bytedance.sdk.openadsdk.core.Rct.cHk.gb();
        }
        this.OR.gb(view, this.Ofk);
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    Object obj = pair.second;
                    this.OR.gb((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return this.OR;
    }

    public void ax(int i) {
        jK(i);
        if (i == 4) {
            this.ZMn = false;
            ax();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gb.gb
    public void gb(ax.gq gqVar) {
        this.QLD = new WeakReference<>(gqVar);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb() {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.id();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gb.gb, com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        super.gb(axVar);
        if (this.cHk != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(axVar.YM())) {
            return false;
        }
        pFY(false);
        axVar.YM();
        axVar.pFY(com.bytedance.sdk.openadsdk.eo.gb.gb("player_force_raw_url", 0) == 1);
        int i = this.xQf + 1;
        this.xQf = i;
        axVar.jK = i;
        pFY(axVar);
        oD();
        com.bytedance.sdk.openadsdk.core.Rct.cHk chk = this.OR;
        if (chk != null) {
            chk.gb(false, 0.0f);
        }
        if (!Wm.pFY(this.Lb) || this.id <= 0) {
            this.id = axVar.LQ();
        }
        if (Wm.pFY(this.Lb) && this.id == this.nU) {
            this.id = 0L;
        }
        if (axVar.LQ() <= 0) {
            this.ED = false;
            this.CJb.set(false);
        } else {
            long jLQ = axVar.LQ();
            this.id = jLQ;
            this.LQ = Math.max(this.LQ, jLQ);
        }
        jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gb();
            if (this.jtD == 0) {
                this.Czi.Czi();
            }
            this.Czi.ax(axVar.Ofk(), axVar.id());
            this.Czi.ax(this.lK);
            this.Czi.gb(axVar.Ofk(), axVar.id());
        }
        if (this.cHk == null) {
            com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar2 = new com.bytedance.sdk.openadsdk.core.Db.gq.ax();
            this.cHk = axVar2;
            axVar2.gb(this.HMo);
        }
        fw();
        this.Xia = 0L;
        try {
            ax(axVar);
            return true;
        } catch (Exception e) {
            gb(new com.bykv.vk.openvk.gb.gb.gb.ax.gb(-10, 0, e.getMessage()));
            CJb.ax(this.gb, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(boolean z, int i) {
        if (!this.ED && this.CJb.get()) {
            if (z) {
                gb(i, false);
                this.ED = false;
            } else {
                pst();
            }
        }
        jK();
        com.bytedance.sdk.openadsdk.core.Rct.cHk chk = this.OR;
        if (chk != null) {
            chk.gq();
        }
    }

    public final void gb(int i, boolean z) {
        if (z || this.MW) {
            if (z) {
                this.MW = false;
            }
            if (this.ED || !this.CJb.get()) {
                return;
            }
            kf.gb gbVar = new kf.gb();
            gbVar.pFY(cHk());
            gbVar.gq(id());
            gbVar.ax(Czi());
            gbVar.ax(i);
            gbVar.gq(Ofk());
            gbVar.ax(this.pst);
            com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(this.Czi, gbVar, this.ChH);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view) {
        com.bytedance.sdk.openadsdk.core.Db.gq.ax axVar = this.cHk;
        if (axVar == null) {
            return;
        }
        if (axVar.cHk()) {
            pFY();
            this.Czi.pFY(true, false);
            this.Czi.cHk();
            return;
        }
        if (!this.cHk.Czi()) {
            jK jKVar = this.Czi;
            if (jKVar != null) {
                jKVar.ax(this.lK);
            }
            jK(this.id);
            jK jKVar2 = this.Czi;
            if (jKVar2 != null) {
                jKVar2.pFY(false, false);
                return;
            }
            return;
        }
        Czi(false);
        jK jKVar3 = this.Czi;
        if (jKVar3 != null) {
            jKVar3.pFY(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gb.gb
    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view, boolean z) {
        ax(!this.BPf);
        if (this.Is instanceof Activity) {
            jK jKVar = this.Czi;
            if (jKVar != null) {
                jKVar.pFY(this.lK);
                this.Czi.ax(false);
            }
            gb(1);
            WeakReference<ax.pFY> weakReference = this.rpe;
            ax.pFY pfy2 = weakReference != null ? weakReference.get() : null;
            if (pfy2 != null) {
                pfy2.gb(this.BPf);
            }
        }
    }

    public void gb(gb gbVar) {
        this.we = new WeakReference<>(gbVar);
    }
}
