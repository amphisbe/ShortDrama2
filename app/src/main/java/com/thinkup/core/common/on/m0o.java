package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class m0o extends m00 {
    private long m;
    private int n;
    private int o;
    private String o0;
    private List<m0m> om;
    private List<m0m> on;
    private Map<Integer, m0n> oo;

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.core.common.on.m0o o(org.json.JSONObject r17) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.m0o.o(org.json.JSONObject):com.thinkup.core.common.on.m0o");
    }

    public final boolean m() {
        return this.o == 1;
    }

    public final void m(List<m0m> list) {
        this.on = list;
    }

    public final boolean n() {
        return this.n == 1;
    }

    public final List<m0m> o0() {
        return this.om;
    }

    public final List<m0m> om() {
        return this.on;
    }

    public final String on() {
        return this.o0;
    }

    public final Map<Integer, m0n> oo() {
        return this.oo;
    }

    private m0o() {
    }

    public final boolean o() {
        return TextUtils.isEmpty(this.o0);
    }

    public final boolean o(long j) {
        return j > 0 && System.currentTimeMillis() - j < this.m;
    }

    public final void o(List<m0m> list) {
        this.om = list;
    }
}
