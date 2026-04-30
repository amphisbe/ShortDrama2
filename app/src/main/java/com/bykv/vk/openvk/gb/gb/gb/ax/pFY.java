package com.bykv.vk.openvk.gb.gb.gb.ax;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    private String Czi;
    private int Db;
    private double Is;
    private String LQ;
    private String Ofk;
    private int Rct;
    private long ax;
    private String cHk;
    private int gb;
    private double gq;
    private String id;
    private String jK;
    private int pFY;
    private float pn = -1.0f;
    private int kf = 0;
    private int YM = 0;
    private int ZMn = 0;
    private int fw = 0;
    private int BPf = 307200;
    private int CJb = 1;

    public double Czi() {
        return this.Is;
    }

    public String LQ() {
        return this.cHk;
    }

    public float Ofk() {
        return this.pn;
    }

    public int ax() {
        return this.pFY;
    }

    public double cHk() {
        return this.gq;
    }

    public int gb() {
        return this.Rct;
    }

    public int gq() {
        return this.Db;
    }

    public String id() {
        return this.jK;
    }

    public long jK() {
        return this.ax;
    }

    public int pFY() {
        return this.gb;
    }

    public int BPf() {
        return this.kf;
    }

    public int CJb() {
        return this.YM;
    }

    public void Czi(int i) {
        this.fw = i;
    }

    public String Db() {
        return this.id;
    }

    public int ED() {
        return this.CJb;
    }

    public String Is() {
        return this.Czi;
    }

    public void LQ(int i) {
        this.CJb = Math.min(4, Math.max(1, i));
    }

    public void Ofk(int i) {
        this.kf = i;
    }

    public String Rct() {
        return this.Ofk;
    }

    public int YM() {
        return this.ZMn;
    }

    public int ZMn() {
        return this.fw;
    }

    public void ax(int i) {
        this.pFY = i;
    }

    public void cHk(String str) {
        this.LQ = str;
    }

    public boolean eo() {
        return this.ZMn == 0;
    }

    public JSONObject fw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", pFY());
            jSONObject.put("cover_url", LQ());
            jSONObject.put("cover_width", ax());
            jSONObject.put("endcard", Rct());
            jSONObject.put("file_hash", pn());
            jSONObject.put("resolution", id());
            jSONObject.put("size", jK());
            jSONObject.put("video_duration", cHk());
            jSONObject.put("video_url", Is());
            jSONObject.put("playable_download_url", Db());
            jSONObject.put("if_playable_loading_show", BPf());
            jSONObject.put("remove_loading_page_type", CJb());
            jSONObject.put("fallback_endcard_judge", gb());
            jSONObject.put("video_preload_size", kf());
            jSONObject.put("reward_video_cached_type", YM());
            jSONObject.put("execute_cached_type", ZMn());
            jSONObject.put("endcard_render", gq());
            jSONObject.put("replay_time", ED());
            jSONObject.put("play_speed_ratio", Ofk());
            if (Czi() > 0.0d) {
                jSONObject.put("start", Czi());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void gb(int i) {
        this.Rct = i;
    }

    public void gq(int i) {
        this.Db = i;
    }

    public void id(int i) {
        this.YM = i;
    }

    public void jK(String str) {
        this.id = str;
    }

    public int kf() {
        if (this.BPf < 0) {
            this.BPf = 307200;
        }
        long j = this.BPf;
        long j2 = this.ax;
        if (j > j2) {
            this.BPf = (int) j2;
        }
        return this.BPf;
    }

    public void pFY(int i) {
        this.gb = i;
    }

    public String pn() {
        if (TextUtils.isEmpty(this.LQ)) {
            this.LQ = com.bykv.vk.openvk.gb.gb.gb.Czi.pFY.gb(this.Czi);
        }
        return this.LQ;
    }

    public void ax(String str) {
        this.Czi = str;
    }

    public void cHk(int i) {
        this.ZMn = i;
    }

    public void gb(long j) {
        this.ax = j;
    }

    public void gq(String str) {
        this.Ofk = str;
    }

    public void jK(int i) {
        this.BPf = i;
    }

    public void pFY(String str) {
        this.cHk = str;
    }

    public void gb(double d) {
        this.gq = d;
    }

    public void gb(String str) {
        this.jK = str;
    }
}
