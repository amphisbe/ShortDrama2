package com.bytedance.sdk.openadsdk.core.Db.gq;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.id;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.core.Db.gq.ax;
import com.bytedance.sdk.openadsdk.core.Rct.cHk;
import com.bytedance.sdk.openadsdk.core.Rct.gq;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.Czi;
import com.bytedance.sdk.openadsdk.pn.pn;
import com.bytedance.sdk.openadsdk.utils.Dy;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb extends com.bytedance.sdk.openadsdk.core.Db.gb.gb {
    private InterfaceC0249gb Bn;
    private long Dy;
    private long HzY;
    private final Czi Lb;
    private final int QLD;
    protected long UF;
    protected boolean Xia;
    final ax.pFY iwK;
    private boolean jnv;
    private final Runnable td;
    private final AtomicBoolean we;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Db.gq.gb$1, reason: invalid class name */
    public class AnonymousClass1 implements ax.pFY {
        private boolean pFY = true;

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            gq gqVarGb;
            if (gb.this.we.compareAndSet(false, true)) {
                String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR != null) {
                            try {
                                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR.gb(9);
                            } catch (Exception unused2) {
                            }
                        }
                        gb.this.td();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk.BuU();
                if (gqVarBuU != null && (gqVarGb = gqVarBuU.gb()) != null) {
                    long jCHk = gb.this.cHk();
                    gqVarGb.gq(jCHk);
                    gqVarGb.jK(jCHk);
                }
                jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 5);
                com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 5);
                if (gb.this.Bn != null) {
                    gb.this.Bn.gb(3);
                }
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void pFY(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i) {
        }

        public AnonymousClass1() {
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void ax(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gq(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            gq gqVarGb;
            com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk.BuU();
            if (gqVarBuU != null && (gqVarGb = gqVarBuU.gb()) != null) {
                gqVarGb.pFY(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).id);
            }
            jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 3);
            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR != null) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR.gb(0);
            }
            if (gb.this.Bn != null) {
                gb.this.Bn.gb(2);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void jK(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 0);
            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR != null) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR.gb(1);
            }
            if (gb.this.Bn != null) {
                gb.this.Bn.gb(1);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void pFY(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.removeCallbacks(gb.this.td);
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.pFY();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, long j) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
            if (!((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).CJb.get()) {
                gb.this.ixo();
            }
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).lw = false;
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.removeCallbacks(gb.this.td);
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.pFY();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).CJb.get()) {
                gb gbVar2 = gb.this;
                gbVar2.UF = j;
                gbVar2.gb(gbVar2.Lb);
                gb.this.vA();
            }
            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR != null) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR.ax();
            }
            jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 0);
            if (gb.this.Bn != null) {
                gb.this.Bn.gb(1);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar2) {
            gq gqVarGb;
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
            gbVar2.gb();
            gbVar2.pFY();
            gbVar2.ax();
            if (bwT.cHk(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk)) {
                com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.5
                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar3 = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                        try {
                            gbVar3.pFY("video_player");
                            gbVar3.gq(iwK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk));
                            gbVar3.gb(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused2) {
                        }
                        return gbVar3;
                    }
                });
            }
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.removeCallbacks(gb.this.td);
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.pFY();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ixo != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ixo.pFY(gb.this.HzY, com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).id, ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).nU));
                    }
                }
            });
            gb.this.gb(gbVar2);
            jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 6);
            com.bytedance.sdk.openadsdk.Wm.gb.ax.pFY(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk);
            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR != null) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR.gb(14);
            }
            if (gb.this.Bn != null) {
                gb.this.Bn.gb(4);
            }
            com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk.BuU();
            if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
                return;
            }
            gqVarGb.gb(com.bytedance.sdk.openadsdk.core.Rct.gb.gb.GENERAL_LINEAR_AD_ERROR);
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, boolean z) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.removeCallbacks(gb.this.td);
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.pFY();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i, int i2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
            id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).cHk == null) {
                        return;
                    }
                    try {
                        final float fGq = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).cHk.gq();
                        final float fJK = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).cHk.jK();
                        if (fGq == 0.0f || fJK == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!gb.this.Bn()) {
                                    gb.this.gb(fGq, fJK);
                                    return;
                                }
                                if (CJb.pFY(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk) || ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Wm.cHk == 4) {
                                    gb.this.gb(true, fGq, fJK);
                                    return;
                                }
                                if (CJb.ax(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk)) {
                                    gb.this.gb(true, fGq, fJK);
                                    return;
                                }
                                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk.fOT() == 3) {
                                    gb.this.gb(true, fGq, fJK);
                                } else if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk.fOT() == 0) {
                                    gb.this.ax(fGq, fJK);
                                } else {
                                    gb.this.pFY(fGq, fJK);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.CJb.ax(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i, int i2, int i3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).lw = true;
            gb.this.we();
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.ZMn();
                    }
                }
            });
            jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 3);
            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR != null) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR.gb(4);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb;
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).lw = false;
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.removeCallbacks(gb.this.td);
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.10
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.pFY();
                    }
                }
            });
            jK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk, 0);
            if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR != null) {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR.gb(5);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(final com.bykv.vk.openvk.gb.gb.gb.gb gbVar, long j, long j2) {
            long j3;
            long j4;
            gq gqVarGb;
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).id) < 50) {
                return;
            }
            if (!((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).CJb.get()) {
                gb.this.ixo();
            }
            gb gbVar2 = gb.this;
            gbVar2.gb(gbVar2.Lb);
            gb.this.gb(j, j2);
            gb.this.pFY(j, j2);
            com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk.BuU();
            if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
                j3 = j;
                j4 = j2;
            } else {
                j3 = j;
                j4 = j2;
                gqVarGb.gb(j3, j4, ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).OR);
            }
            if (!this.pFY || j4 - j3 >= 500) {
                return;
            }
            this.pFY = false;
            ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ax.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.1.2
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1.this.gb(gbVar);
                }
            }, 1000L);
        }

        @Override // com.bytedance.sdk.openadsdk.core.Db.gq.ax.pFY
        public void gb(int i, int i2) {
            gb.this.jnv();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Db.gq.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0249gb {
        void gb(int i);
    }

    public void YM() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gb.gb
    public boolean lw() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Bn() {
        return this.Ofk.wIH() == 100.0f;
    }

    private boolean ChH() {
        return Lb() == null || this.cHk == null || (!com.bytedance.sdk.openadsdk.core.Is.gq.gb(this.Ofk.KiD()) ? this.Ofk.PeT() != null : this.Ofk.xw() != null) || this.Ofk.gX() == 1;
    }

    private void QLD() {
        this.cHk.ax(MW());
        this.cHk.gb(this.Wm);
        this.Dy = System.currentTimeMillis();
        this.Czi.ax(8);
        this.Czi.ax(0);
        gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).cHk == null) {
                    return;
                }
                gb.this.Dy = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.gq(0);
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).cHk.gb(true, ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).id, ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).YM);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jnv() {
        pFY(this.Lb);
        this.Wm.jK = this.cHk.eo();
        if (bwT.cHk(this.Ofk)) {
            com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.2
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    try {
                        gbVar.pFY("video_player");
                        gbVar.gq(iwK.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Ofk));
                        gbVar.gb(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return gbVar;
                }
            });
        }
        oD();
        this.CJb.set(false);
        this.we.set(false);
        gb(this.Lb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void td() {
        if (this.Czi == null) {
            return;
        }
        this.ax.removeCallbacks(this.td);
        this.Czi.pFY();
        this.HzY = System.currentTimeMillis() - this.Dy;
        if (!this.jnv) {
            this.jnv = true;
            long j = this.nU;
            pFY(j, j);
            long j2 = this.nU;
            this.id = j2;
            this.LQ = j2;
            pFY(this.Lb);
        }
        ax.gb gbVar = this.ixo;
        if (gbVar != null) {
            gbVar.gb(this.HzY, com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(this.id, this.nU));
        }
        this.pn = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void we() {
        int i = this.Wm.cHk;
        int iXia = (i == 2 || i == 1) ? ZMn.gq().Xia() * 1000 : i == 4 ? ZMn.gq().Ofk(String.valueOf(this.QLD)) : 5000;
        this.ax.removeCallbacks(this.td);
        this.ax.postDelayed(this.td, iXia);
    }

    public void Dy() {
        cHk chk = this.OR;
        if (chk != null) {
            chk.gb(2);
        }
    }

    public void HzY() {
        cHk chk = this.OR;
        if (chk != null) {
            chk.gb(13);
        }
    }

    public com.bykv.vk.openvk.gb.gb.gb.cHk.pFY Lb() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar = this.Czi;
        if (jKVar != null) {
            return jKVar.Db();
        }
        return null;
    }

    public void Xia() {
        this.iwK.gb((com.bykv.vk.openvk.gb.gb.gb.gb) null, 0, 0);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gq() {
        ax axVar = this.cHk;
        if (axVar == null) {
            return;
        }
        axVar.Rct();
        this.cHk = null;
        com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.id();
        }
        this.ax.removeCallbacks(this.td);
        this.ax.removeCallbacksAndMessages(null);
        cHk chk = this.OR;
        if (chk != null) {
            chk.gq();
        }
    }

    public void iwK() {
        gq gqVarGb;
        if (this.jnv || !this.CJb.get()) {
            return;
        }
        OR();
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = this.Ofk.BuU();
        if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
            return;
        }
        gqVarGb.ax(cHk());
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void jK() {
        gq();
    }

    public gb(Context context, ViewGroup viewGroup, bwT bwt, Czi czi) {
        super(context, bwt, viewGroup);
        this.Dy = 0L;
        this.HzY = 0L;
        this.jnv = false;
        this.UF = 0L;
        this.Xia = false;
        this.we = new AtomicBoolean(false);
        this.iwK = new AnonymousClass1();
        this.td = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ixo != null) {
                    gb.this.YM();
                    ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ixo.gb();
                }
            }
        };
        this.Lb = czi;
        this.QLD = bwt.ItR();
        if (bwt.Qj() && this.lK != null) {
            if (this.OR == null) {
                this.OR = cHk.gb();
            }
            this.OR.gb(this.lK, bwt);
        }
        com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar = new com.bytedance.sdk.openadsdk.core.Db.pFY.jK(context.getApplicationContext(), new pn(context), true, 17, this.Ofk, this);
        this.Czi = jKVar;
        jKVar.gb(this);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void ax() {
        gq gqVarGb;
        com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gb();
            this.Czi.kf();
            this.Czi.fw();
        }
        ax axVar = this.cHk;
        if (axVar != null) {
            if (axVar.Czi()) {
                if (this.Db) {
                    if (com.bytedance.sdk.openadsdk.core.id.bwT()) {
                        this.cHk.pFY(3);
                        ax axVar2 = this.cHk;
                        axVar2.gb(false, axVar2.fw(), this.YM);
                    } else {
                        CJb();
                    }
                } else {
                    pFY(this.vA);
                }
            } else {
                this.cHk.gb(false, this.id, this.YM);
            }
        }
        if (this.jnv || !this.CJb.get()) {
            return;
        }
        OR();
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = this.Ofk.BuU();
        if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
            return;
        }
        gqVarGb.ax(cHk());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void pFY(float r12, float r13) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Db.gq.gb.pFY(float, float):void");
    }

    public void gb(boolean z, float f, float f2) {
        try {
            Objects.toString(this.Ofk.MIe());
            if (!ChH() || z) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (Lb() != null) {
                    if (Lb() instanceof TextureView) {
                        ((TextureView) Lb()).setLayoutParams(layoutParams);
                    } else if (Lb() instanceof SurfaceView) {
                        ((SurfaceView) Lb()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.lK.getLayoutParams();
                    if (this.lK.getHeight() > 0) {
                        float fMin = Math.min(this.lK.getWidth() / f, this.lK.getHeight() / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * fMin);
                            layoutParams.height = (int) (f2 * fMin);
                            if (Lb() instanceof TextureView) {
                                ((TextureView) Lb()).setLayoutParams(layoutParams);
                            } else if (Lb() instanceof SurfaceView) {
                                ((SurfaceView) Lb()).setLayoutParams(layoutParams);
                            }
                            if (this.Wm.cHk == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.lK.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb(this.gb, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(float f, float f2) {
        try {
            if (Lb() != null && this.cHk != null) {
                boolean z = this.Ofk.Rnz() == 1;
                int[] iArrPFY = Lb.pFY(ZMn.gb());
                gb(iArrPFY[0], iArrPFY[1], f, f2, z);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(final long j, final long j2) {
        this.Ofk.ax(j);
        this.id = j;
        this.nU = j2;
        final int iGb = com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(j, j2);
        this.ax.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Db.gq.gb.5
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.gb(j, j2);
                ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).Czi.gb(iGb);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ixo != null) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).ixo.gb(j, j2);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.gb(((com.bytedance.sdk.openadsdk.core.Db.gb.gb) gb.this).gb, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gb.gb, com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean gb(@NonNull com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        int iRuP;
        super.gb(axVar);
        if (this.cHk != null) {
            return false;
        }
        axVar.YM();
        if (TextUtils.isEmpty(axVar.YM())) {
            return false;
        }
        axVar.pFY(com.bytedance.sdk.openadsdk.eo.gb.gb("player_force_raw_url", 0) == 1);
        pFY(axVar);
        axVar.gq(1);
        this.Xia = !axVar.YM().startsWith("http");
        if (this.OR != null) {
            if (this.Wm.cHk == 1) {
                iRuP = this.Ofk.zU();
            } else {
                iRuP = this.Ofk.RuP();
            }
            if (this.lK != null) {
                try {
                    int iQX = this.Ofk.qX();
                    if (iQX == 7 || iQX == 8) {
                        View viewGb = Dy.gb(this.lK, (Class<? extends View>) com.bytedance.sdk.openadsdk.component.reward.view.id.class);
                        if (viewGb != null) {
                            View viewFindViewById = viewGb.findViewById(YM.Rct);
                            View viewFindViewById2 = viewGb.findViewById(YM.TTY);
                            View viewFindViewById3 = viewGb.findViewById(YM.LJu);
                            cHk chk = this.OR;
                            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                            chk.gb(viewFindViewById2, friendlyObstructionPurpose);
                            this.OR.gb(viewFindViewById, friendlyObstructionPurpose);
                            this.OR.gb(viewFindViewById3, friendlyObstructionPurpose);
                        }
                        Iterator<View> it = Dy.gb(this.lK, 1).iterator();
                        while (it.hasNext()) {
                            this.OR.gb(it.next(), FriendlyObstructionPurpose.OTHER);
                        }
                    } else if (iQX == 3) {
                        Iterator<View> it2 = Dy.gb(this.lK, 2).iterator();
                        while (it2.hasNext()) {
                            this.OR.gb(it2.next(), FriendlyObstructionPurpose.OTHER);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            this.OR.gb(iRuP > 0, iRuP / 1000.0f);
        }
        oD();
        if (axVar.LQ() > 0) {
            long jLQ = axVar.LQ();
            this.id = jLQ;
            this.LQ = Math.max(this.LQ, jLQ);
        }
        if (this.id == this.nU) {
            this.id = 0L;
        }
        com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar = this.Czi;
        if (jKVar != null) {
            jKVar.gb();
            this.Czi.Czi();
            this.Czi.ax(axVar.Ofk(), axVar.id());
            this.Czi.ax(this.lK);
        }
        ax axVar2 = new ax();
        this.cHk = axVar2;
        axVar2.gb(this.iwK);
        fw();
        this.HzY = 0L;
        QLD();
        return true;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(boolean z, int i) {
        gq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(float f, float f2) {
        ViewGroup viewGroup;
        try {
            if (Lb() != null && this.cHk != null && (viewGroup = this.lK) != null) {
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.lK.getHeight();
                if (f3 <= f2 / (1.0f * height)) {
                    width = f * (height / f2);
                } else {
                    height = f2 * (width / f);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (Lb() instanceof TextureView) {
                    ((TextureView) Lb()).setLayoutParams(layoutParams);
                } else if (Lb() instanceof SurfaceView) {
                    ((SurfaceView) Lb()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb(this.gb, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void gb(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = this.Ofk.hZZ().ax();
                f4 = this.Ofk.hZZ().pFY();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            if (Lb() != null) {
                if (Lb() instanceof TextureView) {
                    ((TextureView) Lb()).setLayoutParams(layoutParams);
                } else if (Lb() instanceof SurfaceView) {
                    ((SurfaceView) Lb()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.lK.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.gq.pFY.gb(ZMn.gb()) || this.lK.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.lK.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.gb
    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy, View view) {
        ax axVar = this.cHk;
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
            com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar = this.Czi;
            if (jKVar != null) {
                jKVar.ax(this.lK);
            }
            jK(this.id);
            com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar2 = this.Czi;
            if (jKVar2 != null) {
                jKVar2.pFY(false, false);
                return;
            }
            return;
        }
        ax();
        com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVar3 = this.Czi;
        if (jKVar3 != null) {
            jKVar3.pFY(false, false);
        }
    }

    public void gb(InterfaceC0249gb interfaceC0249gb) {
        this.Bn = interfaceC0249gb;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb() {
        if (this.cHk != null) {
            jnv();
            this.cHk.id();
        }
    }
}
