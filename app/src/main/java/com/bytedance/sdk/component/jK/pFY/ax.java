package com.bytedance.sdk.component.jK.pFY;

import com.bytedance.sdk.component.jK.Czi;
import com.bytedance.sdk.component.jK.cHk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax<T> implements cHk {
    private T ax;
    Map<String, String> gb;
    private String gq;
    private Czi jK;
    private int pFY;

    public ax(int i, T t, String str) {
        this.pFY = i;
        this.ax = t;
        this.gq = str;
    }

    @Override // com.bytedance.sdk.component.jK.cHk
    public Czi gb() {
        return this.jK;
    }

    @Override // com.bytedance.sdk.component.jK.cHk
    public T ax() {
        return this.ax;
    }

    public void gb(Czi czi) {
        this.jK = czi;
    }

    @Override // com.bytedance.sdk.component.jK.cHk
    public String gq() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.jK.cHk
    public Map<String, String> jK() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.jK.cHk
    public int pFY() {
        return this.pFY;
    }

    public ax(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.gb = map;
    }
}
