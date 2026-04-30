package com.thinkup.core.common.inner.oo;

import com.thinkup.core.common.oo0.o;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class m {
    public static final String o = "m";
    private Map<String, AbstractC0929m> m;

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.oo.m$m, reason: collision with other inner class name */
    public static abstract class AbstractC0929m implements Serializable {
        private int m;
        private volatile boolean n = false;
        private Map<String, Object> o;

        public AbstractC0929m() {
        }

        public abstract void m();

        public abstract void m(oo ooVar);

        public abstract void n();

        public abstract void o();

        public abstract void o(com.thinkup.core.common.inner.m.o oVar);

        public abstract void o(oo ooVar);

        public abstract void o(boolean z);

        public final void o(int i) {
            this.m = i;
        }

        public void o0() {
            if (this.n) {
                return;
            }
            this.n = true;
            Map<String, Object> map = this.o;
            if (map != null) {
                map.put("close_scene", Integer.valueOf(this.m));
            }
        }

        public final int oo() {
            return this.m;
        }

        private AbstractC0929m(Map<String, Object> map, final String str) {
            this.o = map;
            com.thinkup.core.common.oo0.o.o().o(str, new o.InterfaceC0954o() { // from class: com.thinkup.core.common.inner.oo.m.m.1
                @Override // com.thinkup.core.common.oo0.o.InterfaceC0954o
                public final void o(String str2) {
                    if (!str.equals(str2) || AbstractC0929m.this.n) {
                        return;
                    }
                    AbstractC0929m.this.o(3);
                    AbstractC0929m.this.o0();
                }
            });
        }
    }

    public static class o {
        private static final m o = new m(0);

        private o() {
        }
    }

    public /* synthetic */ m(byte b) {
        this();
    }

    public static m o() {
        return o.o;
    }

    private m() {
        this.m = new HashMap(2);
    }

    public final void m(String str) {
        this.m.remove(str);
    }

    public final void o(String str, AbstractC0929m abstractC0929m) {
        this.m.put(str, abstractC0929m);
    }

    public final AbstractC0929m o(String str) {
        return this.m.get(str);
    }
}
