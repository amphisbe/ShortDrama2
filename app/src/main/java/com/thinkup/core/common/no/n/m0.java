package com.thinkup.core.common.no.n;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class m0 implements oom, AutoCloseable {
    private final oom o;

    @Override // com.thinkup.core.common.no.n.oom
    public void o(n nVar, long j) {
        this.o.o(nVar, j);
    }

    private oom m() {
        return this.o;
    }

    @Override // com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.o.close();
    }

    @Override // com.thinkup.core.common.no.n.oom, java.io.Flushable
    public void flush() {
        this.o.flush();
    }

    @Override // com.thinkup.core.common.no.n.oom
    public final om0 o() {
        return this.o.o();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.o.toString() + ")";
    }

    public m0(oom oomVar) {
        if (oomVar != null) {
            this.o = oomVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }
}
