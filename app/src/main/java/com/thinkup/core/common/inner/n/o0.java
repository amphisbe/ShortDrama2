package com.thinkup.core.common.inner.n;

import com.thinkup.core.common.on.oon;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class o0 {
    long m;
    private int n;
    List<Double> o;
    private int o0;
    private long oo;

    private long oo() {
        return this.m;
    }

    public final int m() {
        return this.o0;
    }

    public final List<Double> n() {
        return this.o;
    }

    public final int o() {
        return this.n;
    }

    public final long o0() {
        return this.oo;
    }

    public final String toString() {
        return "ShakeSensorSetting{shakeWay=" + this.n + ", shakeStrength=" + this.o0 + ", shakeStrengthList=" + this.o + ", shakeDetectDurationTime=" + this.m + ", shakeTimeMs=" + this.oo + AbstractJsonLexerKt.END_OBJ;
    }

    public o0(oon oonVar) {
        this.o0 = 0;
        this.oo = 0L;
        this.n = oonVar.m00();
        this.o0 = oonVar.m0n();
        this.o = oonVar.m0m();
        this.m = oonVar.m0o();
        this.oo = oonVar.om0();
    }
}
