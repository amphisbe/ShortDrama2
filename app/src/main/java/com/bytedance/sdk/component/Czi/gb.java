package com.bytedance.sdk.component.Czi;

import android.os.Bundle;
import com.bytedance.sdk.component.Czi.ax.ax;
import com.bytedance.sdk.component.Czi.pFY.gq;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Ofk;
import com.bytedance.sdk.component.pFY.gb.gb.gb.jK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb {
    private static jK gb;
    private Is pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Czi.gb$gb, reason: collision with other inner class name */
    public static final class C0207gb {
        private Bundle cHk;
        private Set<String> jK;
        final List<Ofk> gq = new ArrayList();
        int gb = 10000;
        int pFY = 10000;
        int ax = 10000;

        public C0207gb gb(boolean z) {
            return this;
        }

        public C0207gb ax(long j, TimeUnit timeUnit) {
            this.ax = gb("timeout", j, timeUnit);
            return this;
        }

        public C0207gb pFY(long j, TimeUnit timeUnit) {
            this.pFY = gb("timeout", j, timeUnit);
            return this;
        }

        public C0207gb gb(long j, TimeUnit timeUnit) {
            this.gb = gb("timeout", j, timeUnit);
            return this;
        }

        public C0207gb gb(Ofk ofk) {
            this.gq.add(ofk);
            return this;
        }

        private static int gb(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                }
                if (millis != 0 || j <= 0) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(str + " too small.");
            }
            throw new NullPointerException("unit == null");
        }

        public gb gb() {
            return new gb(this);
        }
    }

    public static void gb() {
        ax.gb(ax.gb.DEBUG);
    }

    private gb(C0207gb c0207gb) {
        Is.gb gbVar = new Is.gb();
        long j = c0207gb.gb;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Is.gb gbVarPFY = gbVar.gb(j, timeUnit).ax(c0207gb.ax, timeUnit).pFY(c0207gb.pFY, timeUnit);
        List<Ofk> list = c0207gb.gq;
        if (list != null && list.size() > 0) {
            Iterator<Ofk> it = c0207gb.gq.iterator();
            while (it.hasNext()) {
                gbVarPFY.gb(it.next());
            }
        }
        if (c0207gb.cHk != null) {
            Bundle unused = c0207gb.cHk;
        }
        Set unused2 = c0207gb.jK;
        this.pFY = gbVarPFY.gb();
    }

    public static void gb(jK jKVar) {
        gb = jKVar;
    }

    public static boolean jK() {
        jK jKVar = gb;
        if (jKVar == null) {
            return false;
        }
        return jKVar.gb();
    }

    public com.bytedance.sdk.component.Czi.pFY.pFY ax() {
        return new com.bytedance.sdk.component.Czi.pFY.pFY(this.pFY);
    }

    public Is cHk() {
        return this.pFY;
    }

    public com.bytedance.sdk.component.Czi.pFY.gb gq() {
        return new com.bytedance.sdk.component.Czi.pFY.gb(this.pFY);
    }

    public gq pFY() {
        return new gq(this.pFY);
    }
}
