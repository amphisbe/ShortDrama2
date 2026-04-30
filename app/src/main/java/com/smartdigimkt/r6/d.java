package com.smartdigimkt.r6;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class d implements e {
    static final int e = 1;
    static final int f = 2;
    static final int g = 3;
    protected String a;
    protected Context b;
    protected String c;
    protected long d;

    @Override // com.smartdigimkt.r6.e
    public String b() {
        return this.a;
    }

    public long d() {
        return this.d;
    }

    public String e() {
        return this.c;
    }

    public d(Context context, String str, String str2, long j) {
        this.a = str;
        this.b = context;
        this.c = str2;
        this.d = j;
    }
}
