package com.thinkup.core.common.inner.m;

import com.thinkup.core.common.on.oom;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class o0 {
    public String m;
    public int m0;
    public Map<String, Object> mo;
    public String n;
    public oom o;
    public String o0;
    public int om;
    public int on;
    public int oo;

    private o0(String str, String str2) {
        this.m = str;
        this.n = str2;
    }

    private o0(oom oomVar, String str) {
        if (oomVar != null) {
            this.o = oomVar;
            this.m = oomVar.om;
            this.n = oomVar.o;
        }
        this.o0 = str;
    }
}
