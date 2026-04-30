package com.bytedance.sdk.component.jK.gq.ax;

import com.bytedance.sdk.component.jK.Is;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gq<T> implements Is {
    private Map<String, String> Czi;
    private int Is;
    private com.bytedance.sdk.component.jK.Czi LQ;
    private boolean Ofk;
    private T ax;
    private int cHk;
    private String gb;
    private T gq;
    private boolean id;
    private int jK;
    private String pFY;

    public gq gb(ax axVar, T t) {
        this.ax = t;
        this.gb = axVar.LQ();
        this.pFY = axVar.gb();
        this.jK = axVar.pFY();
        this.cHk = axVar.ax();
        this.id = axVar.Db();
        this.LQ = axVar.kf();
        this.Is = axVar.YM();
        return this;
    }

    @Override // com.bytedance.sdk.component.jK.Is
    public int Czi() {
        return this.Is;
    }

    @Override // com.bytedance.sdk.component.jK.Is
    public T ax() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.jK.Is
    public boolean cHk() {
        return this.id;
    }

    @Override // com.bytedance.sdk.component.jK.Is
    public Map<String, String> gq() {
        return this.Czi;
    }

    @Override // com.bytedance.sdk.component.jK.Is
    public boolean jK() {
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.component.jK.Is
    public T pFY() {
        return this.ax;
    }

    public gq gb(ax axVar, T t, Map<String, String> map, boolean z) {
        this.Czi = map;
        this.Ofk = z;
        return gb(axVar, t);
    }

    @Override // com.bytedance.sdk.component.jK.Is
    public String gb() {
        return this.pFY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.jK.Is
    public void gb(Object obj) {
        this.gq = this.ax;
        this.ax = obj;
    }
}
