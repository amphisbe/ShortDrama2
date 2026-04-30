package com.bytedance.adsdk.ugeno.core;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Db {
    private JSONObject ax;
    private com.bytedance.adsdk.ugeno.pFY.ax gb;
    private Db gq;
    private Db jK;
    private int pFY;

    public com.bytedance.adsdk.ugeno.pFY.ax gb() {
        return this.gb;
    }

    public int pFY() {
        return this.pFY;
    }

    public JSONObject ax() {
        return this.ax;
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        this.gb = axVar;
    }

    public Db gq() {
        return this.gq;
    }

    public void pFY(Db db) {
        this.jK = db;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.gb + ", mEventType=" + this.pFY + ", mEvent=" + this.ax + AbstractJsonLexerKt.END_OBJ;
    }

    public void gb(int i) {
        this.pFY = i;
    }

    public void gb(JSONObject jSONObject) {
        this.ax = jSONObject;
    }

    public void gb(Db db) {
        this.gq = db;
    }
}
