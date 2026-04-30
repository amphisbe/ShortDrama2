package com.bytedance.sdk.openadsdk.core.Db.gq;

import com.bykv.vk.openvk.gb.gb.gb.gb;
import com.bykv.vk.openvk.gb.gb.pFY.ax.gq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax extends gq {
    private final gb gq;
    private final List<pFY> gb = Collections.synchronizedList(new ArrayList());
    private int pFY = 1;
    private int ax = 1;

    public class gb implements gb.InterfaceC0184gb {
        private gb() {
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            ax.gb(ax.this);
            if (ax.this.ax > ax.this.pFY) {
                Iterator it = ax.this.gb.iterator();
                while (it.hasNext()) {
                    ((pFY) it.next()).gb(gbVar);
                }
            } else {
                Iterator it2 = ax.this.gb.iterator();
                while (it2.hasNext()) {
                    ((pFY) it2.next()).gb(ax.this.ax, ax.this.pFY);
                }
                ax.this.id();
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void pFY(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).pFY(gbVar);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void ax(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).ax(gbVar);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gq(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gq(gbVar);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void jK(com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).jK(gbVar);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void pFY(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).pFY(gbVar, i);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, long j) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gb(gbVar, j);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar2) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gb(gbVar, gbVar2);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, boolean z) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gb(gbVar, z);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i, int i2) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gb(gbVar, i, i2);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i, int i2, int i3) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gb(gbVar, i, i2, i3);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, int i) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gb(gbVar, i);
            }
        }

        @Override // com.bykv.vk.openvk.gb.gb.gb.gb.InterfaceC0184gb
        public void gb(com.bykv.vk.openvk.gb.gb.gb.gb gbVar, long j, long j2) {
            Iterator it = ax.this.gb.iterator();
            while (it.hasNext()) {
                ((pFY) it.next()).gb(gbVar, j, j2);
            }
        }
    }

    public interface pFY extends gb.InterfaceC0184gb {
        void gb(int i, int i2);
    }

    public static /* synthetic */ int gb(ax axVar) {
        int i = axVar.ax;
        axVar.ax = i + 1;
        return i;
    }

    public void ax(int i) {
        this.pFY = Math.max(1, i);
    }

    public int eo() {
        return this.ax;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.gq
    public void gb(gb.InterfaceC0184gb interfaceC0184gb) {
        if (!(interfaceC0184gb instanceof pFY)) {
            super.gb(interfaceC0184gb);
        } else {
            if (this.gb.contains(interfaceC0184gb)) {
                return;
            }
            this.gb.add((pFY) interfaceC0184gb);
        }
    }

    public ax() {
        gb gbVar = new gb();
        this.gq = gbVar;
        super.gb(gbVar);
        gb(500);
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.gq
    public long ZMn() {
        return super.ZMn() * ((long) this.pFY);
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.gq
    public long fw() {
        long jFw = super.fw();
        if (this.pFY == 1) {
            return jFw;
        }
        return jFw + (((long) (this.ax - 1)) * super.ZMn());
    }
}
