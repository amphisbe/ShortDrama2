package com.bytedance.sdk.component.cHk.gb.cHk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.gb.Ofk;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax implements pFY {
    private final Context gb;
    private final jK pFY;

    public class gb extends com.bytedance.sdk.component.cHk.gb.jK.jK {
        private final String ax;
        private final Map<String, String> gq;
        private final gq pFY;

        private gb(gq gqVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.pFY = gqVar;
            this.ax = str;
            this.gq = map;
        }

        private String ax(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("{TS}") || str.contains("__TS__")) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
                }
                if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.ax)) {
                    return str.replace("{UID}", this.ax).replace("__UID__", this.ax);
                }
                return str;
            }
            return str;
        }

        public boolean gb(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith(d.v) || str.startsWith(d.u)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public String pFY(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    return str.replace("[ss_random]", String.valueOf(ax.ax().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
                } catch (Exception unused) {
                    return str;
                }
            }
            return str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.cHk.gb.jK.gq gqVarGb;
            com.bytedance.sdk.component.cHk.gb.jK jKVarYM = Ofk.Czi().YM();
            if (jKVarYM != null && Ofk.Czi().cHk() != null && jKVarYM.ax() && gb(this.pFY.pFY())) {
                if (this.pFY.gq() >= jKVarYM.ax(this.pFY.cHk())) {
                    ax.this.pFY.ax(this.pFY);
                    return;
                }
                try {
                    jKVarYM.Db();
                    if (this.pFY.Is()) {
                        ax.this.pFY.gb(this.pFY);
                    }
                    if (jKVarYM.gb(ax.this.gb())) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strPFY = this.pFY.pFY();
                        if (jKVarYM.cHk() == 0) {
                            strPFY = ax(this.pFY.pFY());
                            if (this.pFY.ax()) {
                                strPFY = pFY(strPFY);
                            }
                        }
                        com.bytedance.sdk.component.cHk.gb.jK.ax axVarLQ = jKVarYM.LQ();
                        if (axVarLQ != null) {
                            axVarLQ.gb("User-Agent", jKVarYM.id());
                            axVarLQ.gb("csj_client_source_from", "1");
                            if (this.gq != null) {
                                JSONObject jSONObject = new JSONObject();
                                for (Map.Entry<String, String> entry : this.gq.entrySet()) {
                                    jSONObject.put(entry.getKey(), entry.getValue());
                                }
                                axVarLQ.gb("csj_extra_info", jSONObject.toString());
                            }
                            axVarLQ.gb(strPFY);
                            try {
                                gqVarGb = axVarLQ.gb();
                                try {
                                    jKVarYM.gb(gqVarGb.gb());
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                                gqVarGb = null;
                            }
                            gq gqVar = this.pFY;
                            gqVar.gb(gqVar.gq() + 1);
                            if (gqVarGb != null && gqVarGb.gb()) {
                                ax.this.pFY.ax(this.pFY);
                                this.pFY.pFY();
                                jKVarYM.gb(true, 200, System.currentTimeMillis() - jCurrentTimeMillis, this.pFY);
                                return;
                            }
                            if (gqVarGb != null) {
                                this.pFY.pFY(gqVarGb.pFY());
                                this.pFY.ax(gqVarGb.ax());
                            }
                            if (gqVarGb != null && gqVarGb.pFY() == 8848) {
                                gqVarGb.ax();
                                ax.this.pFY.ax(this.pFY);
                            } else {
                                this.pFY.pFY();
                                if (this.pFY.gq() >= jKVarYM.ax(this.pFY.cHk())) {
                                    ax.this.pFY.ax(this.pFY);
                                    this.pFY.pFY();
                                } else {
                                    ax.this.pFY.pFY(this.pFY);
                                }
                            }
                            jKVarYM.gb(false, this.pFY.Ofk(), System.currentTimeMillis() - jCurrentTimeMillis, this.pFY);
                        }
                    }
                } catch (Throwable unused3) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random ax() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public ax(Context context, jK jKVar) {
        this.gb = context;
        this.pFY = jKVar;
    }

    public Context gb() {
        Context context = this.gb;
        return context == null ? Ofk.Czi().cHk() : context;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.pFY
    public void gb(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.cHk.gb.jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null || !jKVarYM.ax() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jKVarYM.gq().execute(new gb(new gq(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, i, str2), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.pFY
    public Runnable gb(final gq gqVar, final String str, final Map<String, String> map) {
        if (gqVar == null || TextUtils.isEmpty(gqVar.gb())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.cHk.gb.cHk.ax.1
            @Override // java.lang.Runnable
            public void run() {
                if (ax.this.pFY.gb(gqVar.gb()) != null) {
                    new gb(gqVar, str, map).run();
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.pFY
    public void gb(final String str, final boolean z) {
        com.bytedance.sdk.component.cHk.gb.jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || Ofk.Czi().cHk() == null || !jKVarYM.ax()) {
            return;
        }
        com.bytedance.sdk.component.cHk.gb.jK.jK jKVar = new com.bytedance.sdk.component.cHk.gb.jK.jK("trackFailedUrls") { // from class: com.bytedance.sdk.component.cHk.gb.cHk.ax.2
            @Override // java.lang.Runnable
            public void run() {
                ax.this.gb(ax.this.pFY.gb(), str, z);
            }
        };
        jKVar.gb(1);
        if (jKVarYM.gq() != null) {
            jKVarYM.gq().execute(jKVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(List<gq> list, String str, boolean z) {
        String str2;
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.cHk.gb.jK jKVarYM = Ofk.Czi().YM();
        for (gq gqVar : list) {
            if (jKVarYM == null || jKVarYM.gq() == null) {
                str2 = str;
            } else {
                gqVar.gb(z);
                str2 = str;
                jKVarYM.gq().execute(new gb(gqVar, str2, null));
            }
            str = str2;
        }
    }
}
