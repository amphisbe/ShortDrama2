package com.bytedance.adsdk.ugeno.gb;

import java.util.Map;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax {
    private String Czi;
    private JSONObject LQ;
    private String Ofk;
    private int ax;
    private gb cHk;
    private Map<String, TreeMap<Float, String>> gb;
    private String gq;
    private int id = 1;
    private long jK;
    private long pFY;

    public static class gb {
        public String gb;
        public String pFY;
    }

    public long ax() {
        return this.pFY;
    }

    public JSONObject gb() {
        return this.LQ;
    }

    public Map<String, TreeMap<Float, String>> pFY() {
        return this.gb;
    }

    public gb Czi() {
        return this.cHk;
    }

    public int LQ() {
        return this.id;
    }

    public String Ofk() {
        return this.Czi;
    }

    public void ax(String str) {
        this.Ofk = str;
    }

    public long cHk() {
        return this.jK;
    }

    public void gb(JSONObject jSONObject) {
        this.LQ = jSONObject;
    }

    public int gq() {
        return this.ax;
    }

    public String id() {
        return this.Ofk;
    }

    public String jK() {
        return this.gq;
    }

    public void pFY(long j) {
        this.jK = j;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.gb + ", mDuration=" + this.pFY + ", mPlayCount=" + this.ax + ", mPlayDirection=" + this.gq + ", mDelay=" + this.jK + ", mName=" + this.Ofk + ", mPlayState=" + this.id + ", mTransformOrigin='" + this.cHk + "', mTimingFunction='" + this.Czi + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void gb(Map<String, TreeMap<Float, String>> map) {
        this.gb = map;
    }

    public void pFY(String str) {
        this.Czi = str;
    }

    public void gb(long j) {
        this.pFY = j;
    }

    public void pFY(int i) {
        this.id = i;
    }

    public void gb(int i) {
        this.ax = i;
    }

    public void gb(String str) {
        this.gq = str;
    }

    public void gb(gb gbVar) {
        this.cHk = gbVar;
    }
}
