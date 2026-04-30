package com.bytedance.sdk.component.pFY.gb;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class Is implements Cloneable {
    public TimeUnit Czi;
    public TimeUnit ax;
    public long cHk;
    public List<Ofk> gb;
    public long gq;
    public TimeUnit jK;
    public long pFY;

    public static final class gb {
        public TimeUnit Czi;
        public TimeUnit ax;
        public long cHk;
        public final List<Ofk> gb;
        public long gq;
        public TimeUnit jK;
        public long pFY;

        public gb() {
            this.gb = new ArrayList();
            this.pFY = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.ax = timeUnit;
            this.gq = 10000L;
            this.jK = timeUnit;
            this.cHk = 10000L;
            this.Czi = timeUnit;
        }

        public gb gb(long j, TimeUnit timeUnit) {
            this.pFY = j;
            this.ax = timeUnit;
            return this;
        }

        public gb ax(long j, TimeUnit timeUnit) {
            this.cHk = j;
            this.Czi = timeUnit;
            return this;
        }

        public gb pFY(long j, TimeUnit timeUnit) {
            this.gq = j;
            this.jK = timeUnit;
            return this;
        }

        public gb gb(Ofk ofk) {
            this.gb.add(ofk);
            return this;
        }

        public Is gb() {
            return com.bytedance.sdk.component.pFY.gb.gb.gb.gb(this);
        }

        public gb(String str) {
            this.gb = new ArrayList();
            this.pFY = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.ax = timeUnit;
            this.gq = 10000L;
            this.jK = timeUnit;
            this.cHk = 10000L;
            this.Czi = timeUnit;
        }

        public gb(Is is) {
            this.gb = new ArrayList();
            this.pFY = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.ax = timeUnit;
            this.gq = 10000L;
            this.jK = timeUnit;
            this.cHk = 10000L;
            this.Czi = timeUnit;
            this.pFY = is.pFY;
            this.ax = is.ax;
            this.gq = is.gq;
            this.jK = is.jK;
            this.cHk = is.cHk;
            this.Czi = is.Czi;
        }
    }

    public abstract gq gb();

    public abstract pFY gb(Rct rct);

    public gb pFY() {
        return new gb(this);
    }

    public Is(gb gbVar) {
        this.pFY = gbVar.pFY;
        this.gq = gbVar.gq;
        this.cHk = gbVar.cHk;
        List<Ofk> list = gbVar.gb;
        this.ax = gbVar.ax;
        this.jK = gbVar.jK;
        this.Czi = gbVar.Czi;
        this.gb = list;
    }
}
