package com.bykv.vk.openvk.gb.gb.pFY.ax;

import com.bykv.vk.openvk.gb.gb.pFY.ax.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class gb implements ax {
    private ax.InterfaceC0187ax Czi;
    private ax.gq Ofk;
    private ax.pFY ax;
    private ax.Czi cHk;
    protected boolean gb = false;
    private ax.gb gq;
    private ax.cHk jK;
    private ax.jK pFY;

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public final void gb(ax.jK jKVar) {
        this.pFY = jKVar;
    }

    public final void pFY() {
        try {
            ax.jK jKVar = this.pFY;
            if (jKVar != null) {
                jKVar.pFY(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final void ax() {
        try {
            ax.pFY pfy = this.ax;
            if (pfy != null) {
                pfy.gb(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public final void gb(ax.pFY pfy) {
        this.ax = pfy;
    }

    public final void gq() {
        try {
            ax.cHk chk = this.jK;
            if (chk != null) {
                chk.ax(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public final void gb(ax.gb gbVar) {
        this.gq = gbVar;
    }

    public final boolean pFY(int i, int i2) {
        try {
            ax.gq gqVar = this.Ofk;
            if (gqVar != null) {
                if (gqVar.pFY(this, i, i2)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public final void gb(ax.cHk chk) {
        this.jK = chk;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public final void gb(ax.InterfaceC0187ax interfaceC0187ax) {
        this.Czi = interfaceC0187ax;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public final void gb(ax.gq gqVar) {
        this.Ofk = gqVar;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public final void gb(ax.Czi czi) {
        this.cHk = czi;
    }

    public void gb() {
        this.pFY = null;
        this.gq = null;
        this.ax = null;
        this.jK = null;
        this.cHk = null;
        this.Czi = null;
        this.Ofk = null;
    }

    public final void gb(int i) {
        try {
            ax.gb gbVar = this.gq;
            if (gbVar != null) {
                gbVar.gb(this, i);
            }
        } catch (Throwable unused) {
        }
    }

    public final void gb(int i, int i2, int i3, int i4) {
        try {
            ax.Czi czi = this.cHk;
            if (czi != null) {
                czi.gb(this, i, i2, i3, i4);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean gb(int i, int i2) {
        try {
            ax.InterfaceC0187ax interfaceC0187ax = this.Czi;
            if (interfaceC0187ax != null) {
                if (interfaceC0187ax.gb(this, i, i2)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void gb(boolean z) {
        this.gb = z;
    }
}
