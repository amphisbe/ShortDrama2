package com.bytedance.adsdk.pFY.gb.pFY;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class gb<K, A> {
    protected com.bytedance.adsdk.pFY.Czi.pFY<A> ax;
    private final ax<K> jK;
    final List<InterfaceC0192gb> gb = new ArrayList(1);
    private boolean gq = false;
    protected float pFY = 0.0f;
    private A cHk = null;
    private float Czi = -1.0f;
    private float Ofk = -1.0f;

    public interface ax<T> {
        float ax();

        boolean gb();

        boolean gb(float f);

        float gq();

        com.bytedance.adsdk.pFY.Czi.gb<T> pFY();

        boolean pFY(float f);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.gb.pFY.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0192gb {
        void gb();
    }

    public static final class gq<T> implements ax<T> {
        private final List<? extends com.bytedance.adsdk.pFY.Czi.gb<T>> gb;
        private com.bytedance.adsdk.pFY.Czi.gb<T> ax = null;
        private float gq = -1.0f;
        private com.bytedance.adsdk.pFY.Czi.gb<T> pFY = ax(0.0f);

        private com.bytedance.adsdk.pFY.Czi.gb<T> ax(float f) {
            com.bytedance.adsdk.pFY.Czi.gb<T> gbVar = this.gb.get(r0.size() - 1);
            if (f >= gbVar.ax()) {
                return gbVar;
            }
            for (int size = this.gb.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.pFY.Czi.gb<T> gbVar2 = this.gb.get(size);
                if (this.pFY != gbVar2 && gbVar2.gb(f)) {
                    return gbVar2;
                }
            }
            return this.gb.get(0);
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean gb() {
            return false;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public com.bytedance.adsdk.pFY.Czi.gb<T> pFY() {
            return this.pFY;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean gb(float f) {
            if (this.pFY.gb(f)) {
                return !this.pFY.jK();
            }
            this.pFY = ax(f);
            return true;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public float gq() {
            return this.gb.get(r0.size() - 1).gq();
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean pFY(float f) {
            com.bytedance.adsdk.pFY.Czi.gb<T> gbVar = this.ax;
            com.bytedance.adsdk.pFY.Czi.gb<T> gbVar2 = this.pFY;
            if (gbVar == gbVar2 && this.gq == f) {
                return true;
            }
            this.ax = gbVar2;
            this.gq = f;
            return false;
        }

        public gq(List<? extends com.bytedance.adsdk.pFY.Czi.gb<T>> list) {
            this.gb = list;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public float ax() {
            return this.gb.get(0).ax();
        }
    }

    public static final class jK<T> implements ax<T> {
        private final com.bytedance.adsdk.pFY.Czi.gb<T> gb;
        private float pFY = -1.0f;

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean gb() {
            return false;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public com.bytedance.adsdk.pFY.Czi.gb<T> pFY() {
            return this.gb;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public float ax() {
            return this.gb.ax();
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean gb(float f) {
            return !this.gb.jK();
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public float gq() {
            return this.gb.gq();
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean pFY(float f) {
            if (this.pFY == f) {
                return true;
            }
            this.pFY = f;
            return false;
        }

        public jK(List<? extends com.bytedance.adsdk.pFY.Czi.gb<T>> list) {
            this.gb = list.get(0);
        }
    }

    public static final class pFY<T> implements ax<T> {
        private pFY() {
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public float ax() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean gb() {
            return true;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public float gq() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public com.bytedance.adsdk.pFY.Czi.gb<T> pFY() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean gb(float f) {
            return false;
        }

        @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.ax
        public boolean pFY(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    public abstract A gb(com.bytedance.adsdk.pFY.Czi.gb<K> gbVar, float f);

    public void gb() {
        this.gq = true;
    }

    public void pFY() {
        for (int i = 0; i < this.gb.size(); i++) {
            this.gb.get(i).gb();
        }
    }

    private float id() {
        if (this.Czi == -1.0f) {
            this.Czi = this.jK.ax();
        }
        return this.Czi;
    }

    public float Ofk() {
        return this.pFY;
    }

    public com.bytedance.adsdk.pFY.Czi.gb<K> ax() {
        com.bytedance.adsdk.pFY.jK.gb("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.pFY.Czi.gb<K> gbVarPFY = this.jK.pFY();
        com.bytedance.adsdk.pFY.jK.pFY("BaseKeyframeAnimation#getCurrentKeyframe");
        return gbVarPFY;
    }

    public float cHk() {
        if (this.Ofk == -1.0f) {
            this.Ofk = this.jK.gq();
        }
        return this.Ofk;
    }

    public void gb(InterfaceC0192gb interfaceC0192gb) {
        this.gb.add(interfaceC0192gb);
    }

    public float gq() {
        if (this.gq) {
            return 0.0f;
        }
        com.bytedance.adsdk.pFY.Czi.gb<K> gbVarAx = ax();
        if (gbVarAx.jK()) {
            return 0.0f;
        }
        return (this.pFY - gbVarAx.ax()) / (gbVarAx.gq() - gbVarAx.ax());
    }

    public gb(List<? extends com.bytedance.adsdk.pFY.Czi.gb<K>> list) {
        this.jK = gb(list);
    }

    public A Czi() {
        A aGb;
        float fGq = gq();
        if (this.ax == null && this.jK.pFY(fGq)) {
            return this.cHk;
        }
        com.bytedance.adsdk.pFY.Czi.gb<K> gbVarAx = ax();
        Interpolator interpolator = gbVarAx.gq;
        if (interpolator != null && gbVarAx.jK != null) {
            aGb = gb(gbVarAx, fGq, interpolator.getInterpolation(fGq), gbVarAx.jK.getInterpolation(fGq));
        } else {
            aGb = gb(gbVarAx, jK());
        }
        this.cHk = aGb;
        return aGb;
    }

    public void gb(float f) {
        if (this.jK.gb()) {
            return;
        }
        if (f < id()) {
            f = id();
        } else if (f > cHk()) {
            f = cHk();
        }
        if (f == this.pFY) {
            return;
        }
        this.pFY = f;
        if (this.jK.gb(f)) {
            pFY();
        }
    }

    public float jK() {
        com.bytedance.adsdk.pFY.Czi.gb<K> gbVarAx = ax();
        if (gbVarAx != null && !gbVarAx.jK()) {
            return gbVarAx.ax.getInterpolation(gq());
        }
        return 0.0f;
    }

    public A gb(com.bytedance.adsdk.pFY.Czi.gb<K> gbVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> ax<T> gb(List<? extends com.bytedance.adsdk.pFY.Czi.gb<T>> list) {
        if (list.isEmpty()) {
            return new pFY();
        }
        if (list.size() == 1) {
            return new jK(list);
        }
        return new gq(list);
    }
}
