package com.thinkup.core.common.mn.o0;

import com.thinkup.core.api.ITUBaseAdAdapter;
import com.thinkup.core.common.ooo.o00;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class m {
    public static final int o = -1;
    private Map<String, Object> m;
    private ITUBaseAdAdapter m0;
    private int mo;
    private Map<String, Object> n;
    private int o0;
    private int om;
    private String on;
    private int oo;

    public final int m() {
        return this.oo;
    }

    public final int n() {
        return this.om;
    }

    public final <T> T o(String str, T t) {
        return (T) o00.o(this.m, str, t);
    }

    private void m(int i) {
        this.om = i;
    }

    private void n(int i) {
        this.o0 = i;
    }

    public final boolean m0() {
        return String.valueOf(this.o0).equals("3");
    }

    public final boolean mm() {
        return String.valueOf(this.o0).equals("0");
    }

    public final boolean mn() {
        int i;
        int i2 = this.o0;
        return (i2 == -1 || (i = this.oo) == -1 || i2 == i) ? false : true;
    }

    public final boolean mo() {
        return String.valueOf(this.o0).equals("1");
    }

    public final Map<String, Object> o() {
        return this.m;
    }

    public final String o0() {
        return this.on;
    }

    public final int o00() {
        return this.mo;
    }

    public final ITUBaseAdAdapter o0m() {
        return this.m0;
    }

    public final Map<String, Object> o0o() {
        return this.n;
    }

    public final boolean om() {
        return String.valueOf(this.o0).equals("2");
    }

    public final boolean on() {
        return String.valueOf(this.o0).equals("4");
    }

    public final int oo() {
        return this.o0;
    }

    public m(Map<String, Object> map) {
        this.mo = 0;
        this.m = map;
        this.o0 = o00.o(map, "ad_format", -1);
        this.oo = o00.o(map, "ad_type", -1);
        this.om = o00.o(map, "onreward_type", 1);
        this.on = o00.o(map, "custom_ext", "");
        this.mo = o00.o(map, "render_type", 0);
    }

    private void o(int i) {
        this.oo = i;
    }

    public final boolean n0() {
        if (mn() && this.oo == 0) {
            return true;
        }
        return false;
    }

    public final boolean nm() {
        if (mn() && this.oo == 2) {
            return true;
        }
        return false;
    }

    public final boolean nn() {
        if (mn() && this.oo == 3) {
            return true;
        }
        return false;
    }

    public final boolean no() {
        if (mn() && this.oo == 4) {
            return true;
        }
        return false;
    }

    private void o(String str) {
        this.on = str;
    }

    public final void o(Map<String, Object> map) {
        this.n = map;
    }

    public final void o(ITUBaseAdAdapter iTUBaseAdAdapter) {
        this.m0 = iTUBaseAdAdapter;
    }
}
