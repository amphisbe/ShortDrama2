package com.thinkup.core.oo;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class on {
    private static final String o = "on";
    private long m = System.currentTimeMillis();
    private long n = 86400000;
    private List<com.thinkup.core.common.m0.m> o0 = new ArrayList();
    private int oo = 1;
    private long om = 28800000;

    private List<com.thinkup.core.common.m0.m> o() {
        return this.o0;
    }

    private long n() {
        return this.m;
    }

    private void o(long j) {
        this.m = j;
    }

    private int o0() {
        return this.oo;
    }

    private long oo() {
        return this.om;
    }

    private on() {
    }

    private boolean m() {
        if (System.currentTimeMillis() >= this.m + this.n) {
            return true;
        }
        return false;
    }
}
