package com.bytedance.sdk.component.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class gq<P, R> extends com.bytedance.sdk.component.gb.pFY<P, R> {
    private cHk ax;
    private boolean gb = true;
    private gb pFY;

    public interface gb {
        void gb(Object obj);

        void gb(Throwable th);
    }

    public interface pFY {
        gq gb();
    }

    public final void ax() {
        gb((Throwable) null);
    }

    @Override // com.bytedance.sdk.component.gb.pFY
    public /* bridge */ /* synthetic */ String gb() {
        return super.gb();
    }

    public abstract void gb(P p, cHk chk) throws Exception;

    public void gq() {
        this.gb = false;
        this.ax = null;
    }

    private boolean cHk() {
        if (this.gb) {
            return true;
        }
        id.gb(new IllegalStateException("Jsb async call already finished: " + gb() + ", hashcode: " + hashCode()));
        return false;
    }

    public final void gb(R r) {
        if (cHk()) {
            this.pFY.gb(r);
            gq();
        }
    }

    public void jK() {
        gq();
    }

    public final void gb(Throwable th) {
        if (cHk()) {
            this.pFY.gb(th);
            gq();
        }
    }

    public void gb(P p, cHk chk, gb gbVar) throws Exception {
        this.ax = chk;
        this.pFY = gbVar;
        gb(p, chk);
    }
}
