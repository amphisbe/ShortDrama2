package com.smartdigimkt.d8;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class b extends c {
    String j;
    int l;
    private final String i = getClass().getSimpleName();
    boolean k = true;

    @Override // com.smartdigimkt.d8.c
    public void a(String str, String str2, String str3, int i) {
    }

    @Override // com.smartdigimkt.d8.c
    public int d() {
        return 3;
    }

    @Override // com.smartdigimkt.d8.c
    public int a() {
        return this.l;
    }

    @Override // com.smartdigimkt.d8.c
    public byte[] c() {
        return !TextUtils.isEmpty(this.j) ? a(this.j) : new byte[0];
    }

    @Override // com.smartdigimkt.d8.c
    public boolean h() {
        return this.k;
    }

    public b(String str, int i) {
        this.l = 8;
        this.j = str;
        if (i == 1000) {
            this.l = 8;
        } else if (i == 1001) {
            this.l = 2;
        }
    }
}
