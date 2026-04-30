package com.bytedance.sdk.openadsdk.component.reward;

import android.graphics.SurfaceTexture;
import android.os.CountDownTimer;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.openadsdk.core.Db.gq.gb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax implements com.bykv.vk.openvk.gb.gb.gb.gq.ax {
    private long Czi;
    private gb.InterfaceC0249gb Ofk;
    private final com.bykv.vk.openvk.gb.gb.gb.pFY.gb ax;
    private final gb gb;
    private final bwT pFY;
    private boolean gq = true;
    private long jK = 0;
    private boolean cHk = false;

    public static class gb implements com.bykv.vk.openvk.gb.gb.gb.gb {
        private ax.gb Czi;
        private long Ofk;
        private final com.bytedance.sdk.openadsdk.gq.Czi ax;
        private CountDownTimer cHk;
        private final long gb;
        private long gq;
        private long id;
        private int jK = 0;
        private final com.bykv.vk.openvk.gb.gb.gb.pFY.gb pFY;

        public void Db() {
            this.jK = 0;
            CountDownTimer countDownTimer = this.cHk;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.cHk = null;
            }
            if (this.Czi != null) {
                this.Czi = null;
            }
        }

        public void Rct() {
            this.jK = 2;
            this.gq = this.Ofk;
            CountDownTimer countDownTimer = this.cHk;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.cHk = null;
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public boolean ax() {
            return false;
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public boolean gb() {
            return false;
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public int gq() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public int jK() {
            return 0;
        }

        public int kf() {
            return 0;
        }

        public long pn() {
            return 0L;
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public boolean Czi() {
            return this.jK == 2;
        }

        public void Is() {
            if (this.jK == 1) {
                return;
            }
            this.jK = 1;
            final long jYM = YM();
            if (this.gq >= jYM) {
                this.gq = 0L;
            }
            final long j = jYM - this.gq;
            CountDownTimer countDownTimer = new CountDownTimer(j, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.ax.gb.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    if (gb.this.Czi != null) {
                        ax.gb gbVar = gb.this.Czi;
                        long j2 = jYM;
                        gbVar.gb(j2, j2);
                    }
                    gb.this.jK = 4;
                    gb.this.Ofk = jYM;
                    gb.this.gq = jYM;
                    if (gb.this.Czi != null) {
                        gb.this.Czi.gb(gb.this.ZMn(), 100);
                    }
                    kf.gb gbVar2 = new kf.gb();
                    gbVar2.pFY(jYM);
                    gbVar2.gq(jYM);
                    gbVar2.ax(gb.this.pn());
                    gbVar2.gq(gb.this.kf());
                    gbVar2.gb(gb.this.id());
                    com.bytedance.sdk.openadsdk.gq.jK.gb.gb.pFY(gb.this.pFY, gbVar2, gb.this.ax);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j2) {
                    long j3 = (j - j2) + gb.this.gq;
                    gb.this.Ofk = j3;
                    if (gb.this.Czi != null) {
                        gb.this.Czi.gb(j3, jYM);
                    }
                }
            };
            this.cHk = countDownTimer;
            countDownTimer.start();
        }

        public void LQ() {
            this.Ofk = 0L;
            Is();
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public boolean Ofk() {
            return this.jK == 0;
        }

        public long YM() {
            return this.gb;
        }

        public long ZMn() {
            return this.Ofk;
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public boolean cHk() {
            return this.jK == 1;
        }

        public long id() {
            return this.id;
        }

        public gb(long j, com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar, com.bytedance.sdk.openadsdk.gq.Czi czi) {
            this.gb = j;
            this.pFY = gbVar;
            this.ax = czi;
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb
        public boolean pFY() {
            return this.jK == 4;
        }

        public void pFY(long j) {
            this.gq = j;
        }

        public void gb(long j) {
            this.id = j;
        }

        public void gb(ax.gb gbVar) {
            this.Czi = gbVar;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public long Czi() {
        return 0L;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public int Ofk() {
        return 0;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public com.bykv.vk.openvk.gb.gb.gb.gq.pFY Rct() {
        return null;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(SurfaceTexture surfaceTexture) {
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean kf() {
        return false;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean pn() {
        return false;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean Db() {
        return this.gb.pFY();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public com.bykv.vk.openvk.gb.gb.gb.gb Is() {
        return this.gb;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public int LQ() {
        return com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(this.gb.Ofk, this.gb.gb);
    }

    public long YM() {
        return this.Czi;
    }

    public com.bykv.vk.openvk.gb.gb.gb.pFY.gb ZMn() {
        return this.ax;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void ax() {
        this.gb.Is();
        kf.gb gbVar = new kf.gb();
        gbVar.pFY(cHk());
        gbVar.gq(id());
        gbVar.ax(Czi());
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.pFY(this.ax, gbVar);
        gb.InterfaceC0249gb interfaceC0249gb = this.Ofk;
        if (interfaceC0249gb != null) {
            interfaceC0249gb.gb(1);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public long cHk() {
        return this.gb.ZMn();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean gb(float f) {
        return false;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gq() {
        this.gb.Db();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public long id() {
        return this.gb.YM();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void pFY() {
        this.gb.Rct();
        kf.gb gbVar = new kf.gb();
        gbVar.pFY(cHk());
        gbVar.gq(id());
        gbVar.ax(Czi());
        gbVar.gb(YM());
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(this.ax, gbVar);
        gb.InterfaceC0249gb interfaceC0249gb = this.Ofk;
        if (interfaceC0249gb != null) {
            interfaceC0249gb.gb(2);
        }
    }

    public ax(bwT bwt, com.bytedance.sdk.openadsdk.gq.Czi czi) {
        long jCHk;
        com.bykv.vk.openvk.gb.gb.gb.pFY.gb gbVar = new com.bykv.vk.openvk.gb.gb.gb.pFY.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ax.1
        };
        this.ax = gbVar;
        this.pFY = bwt;
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
        long j = 10;
        if (pfyHZZ != null) {
            jCHk = (long) pfyHZZ.cHk();
        } else {
            jCHk = 10;
        }
        if (jCHk <= 0) {
            pfyHZZ.gb(10.0d);
        } else {
            j = jCHk;
        }
        this.gb = new gb(j * 1000, gbVar, czi);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(long j) {
        this.Czi = j;
        gb gbVar = this.gb;
        if (gbVar != null) {
            gbVar.gb(j);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void jK() {
        gq();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(boolean z, int i) {
        gq();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public boolean gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        this.cHk = axVar.Is();
        if (axVar.LQ() > 0) {
            this.gb.pFY(axVar.LQ());
        }
        axVar.pFY(com.bytedance.sdk.openadsdk.eo.gb.gb("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(this.pFY, this.ax, axVar);
        this.gb.Is();
        gb.InterfaceC0249gb interfaceC0249gb = this.Ofk;
        if (interfaceC0249gb != null) {
            interfaceC0249gb.gb(1);
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(boolean z, String str) {
        this.cHk = z;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb(ax.gb gbVar) {
        this.gb.gb(gbVar);
    }

    public void gb(gb.InterfaceC0249gb interfaceC0249gb) {
        this.Ofk = interfaceC0249gb;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax
    public void gb() {
        this.gb.LQ();
    }
}
