package com.bytedance.adsdk.ugeno.gq.pFY;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class gb {
    public static final HashSet<String> gb = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    protected String Czi;
    protected String Ofk;
    protected com.bytedance.adsdk.ugeno.pFY.ax ax;
    protected Map<String, String> cHk;
    protected String gq;
    protected String jK;
    protected cHk.gb pFY;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.gq.pFY.gb$gb, reason: collision with other inner class name */
    public static class C0200gb {
        public static gb gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
            if (gbVar == null) {
                return null;
            }
            com.bytedance.adsdk.ugeno.gq.pFY pfyGb = com.bytedance.adsdk.ugeno.gq.gq.gb(gbVar.pFY());
            if (pfyGb == null) {
                return new ax(axVar, str, gbVar);
            }
            gb gbVarGb = pfyGb.gb(axVar, str, gbVar);
            return gbVarGb == null ? new ax(axVar, str, gbVar) : gbVarGb;
        }
    }

    public abstract void gb();

    private void jK() {
        cHk.gb gbVar = this.pFY;
        if (gbVar == null) {
            return;
        }
        this.gq = gbVar.gb();
        this.jK = this.pFY.pFY();
        Map<String, String> mapAx = this.pFY.ax();
        this.cHk = mapAx;
        if (mapAx == null || mapAx.isEmpty() || !this.cHk.containsKey("emitCustomEvent")) {
            return;
        }
        this.Ofk = this.cHk.get("emitCustomEvent");
    }

    public boolean gq() {
        return !TextUtils.isEmpty(this.Ofk);
    }

    public gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
        this.ax = axVar;
        this.pFY = gbVar;
        this.Czi = str;
        jK();
    }

    public void ax() {
        if (gq()) {
            cHk.gb gbVar = new cHk.gb();
            gbVar.gb("custom");
            gbVar.pFY("emit");
            HashMap map = new HashMap();
            map.put("name", this.Ofk);
            gbVar.gb(map);
            new pFY(this.ax, this.jK, gbVar).gb();
        }
    }

    public void pFY() {
        ax();
    }
}
