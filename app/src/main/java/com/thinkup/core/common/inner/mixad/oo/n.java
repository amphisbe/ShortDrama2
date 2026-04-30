package com.thinkup.core.common.inner.mixad.oo;

import com.thinkup.core.common.mn.on.o0;
import com.thinkup.core.common.on.oon;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class n extends oon implements Serializable {
    private final int nn;
    private final int o00;
    private boolean o0m;
    private final int o0o;

    public final boolean nmm() {
        return this.o0o == 1;
    }

    public final int nmn() {
        return this.nn;
    }

    public final int nn0() {
        return this.o00;
    }

    public final boolean nno() {
        return this.o0m;
    }

    public final String toString() {
        return "ThirdPartyAdSetting{adSourceInterType=" + this.nn + ", adSourceShakeType=" + this.o00 + ", nativeRenderingType=" + this.o0o + ", isShowCloseButton=" + this.o0m + ", probabilityForDelayShowCloseButtonInEndCard=" + this.oo + ", MinDelayTimeWhenShowCloseButton=" + this.om + ", MaxDelayTimeWhenShowCloseButton=" + this.on + ", interstitialType='" + this.m0 + "', rewardTime=" + this.mo + ", isRewardForPlayFail=" + this.mm + ", closeClickType=" + this.mn + ", splashImageScaleType=" + this.n0 + ", impressionMonitorTime=" + this.no + AbstractJsonLexerKt.END_OBJ;
    }

    public n(com.thinkup.core.common.mn.on.o oVar) {
        oom(oVar.o0());
        nn(oVar.n());
        m(oVar.m() * 1000);
        o00(oVar.o());
        om0(oVar.om());
        oon(oVar.on());
        oo(oVar.nn());
        this.o0o = oVar.mn();
        int iN0 = oVar.n0();
        this.nn = iN0;
        this.o00 = oVar.nm();
        if (oVar instanceof o0) {
            this.o0m = ((o0) oVar).o0o();
        }
        om(String.valueOf(iN0));
        o00o(oVar.o00());
        o(oVar.oo());
    }
}
