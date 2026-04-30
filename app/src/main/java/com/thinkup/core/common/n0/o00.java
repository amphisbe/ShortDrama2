package com.thinkup.core.common.n0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.mo;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class o00 extends o {
    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> m0() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void n0() {
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean no() {
        return true;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 2;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return new byte[0];
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context om() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String oo() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final com.thinkup.core.common.n0.m.o0 nn() {
        return com.thinkup.core.common.n0.m.o0.o("eu_traffic");
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strN = com.thinkup.core.common.ooo.nm.n(String.valueOf(jCurrentTimeMillis));
        StringBuilder sb = new StringBuilder();
        com.thinkup.core.common.mo.o();
        if (com.thinkup.core.common.mo.mo()) {
            str = mo.oo.ono;
        } else {
            str = mo.oo.mn;
        }
        sb.append(str);
        sb.append("?t=");
        sb.append(jCurrentTimeMillis);
        sb.append("&sign=");
        sb.append(strN);
        return sb.toString();
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }
}
