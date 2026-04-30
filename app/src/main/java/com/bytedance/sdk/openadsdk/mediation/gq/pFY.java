package com.bytedance.sdk.openadsdk.mediation.gq;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Is.OR;
import com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    private WeakReference<Activity> BPf;
    private WeakReference<Activity> CJb;
    private String Czi;
    private int Db;
    private List<String> Is;
    private List<String> LQ;
    private JSONObject Ofk;
    private boolean Rct;
    private int YM;
    private List<String> ax;
    private ArrayList<String> cHk;
    private WeakReference<Activity> fw;
    private String gq;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.ax id;
    private long jK = -1;
    private int kf;
    private String pFY;
    private int pn;
    public static final Set<String> gb = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.pFY.1
        {
            add("8025677");
            add("5001121");
        }
    };
    private static final pFY ZMn = new pFY();

    public static pFY gq() {
        return ZMn;
    }

    public boolean ax() {
        return "com.union_test.internationad".equals(gb.gb().getPackageName()) && gb.contains(this.Czi);
    }

    public boolean eo() {
        return false;
    }

    public String pFY() {
        if (!ax()) {
            return null;
        }
        try {
            return ED.gb("pagm_ppe_info", gb.gb()).pFY("tt_ppe_content");
        } catch (Exception unused) {
            return null;
        }
    }

    public int BPf() {
        return this.kf;
    }

    public int CJb() {
        return this.YM;
    }

    public String Czi() {
        if (!TextUtils.isEmpty(this.pFY)) {
            return this.pFY;
        }
        String strGb = ED.gb((String) null, gb.gb()).gb();
        this.pFY = strGb;
        if (!TextUtils.isEmpty(strGb)) {
            return this.pFY;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        ED.gb((String) null, gb.gb()).gb(strValueOf);
        this.pFY = strValueOf;
        return strValueOf;
    }

    public ArrayList<String> Db() {
        return this.cHk;
    }

    public String ED() {
        return "";
    }

    public List<String> Is() {
        return this.ax;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gq.ax LQ() {
        return this.id;
    }

    public boolean Ofk() {
        return gb.contains(this.Czi);
    }

    public JSONObject Rct() {
        return this.Ofk;
    }

    public Activity YM() {
        Activity activity;
        Activity activity2;
        Activity activity3;
        WeakReference<Activity> weakReference = this.BPf;
        if (weakReference != null && (activity3 = weakReference.get()) != null) {
            return activity3;
        }
        WeakReference<Activity> weakReference2 = this.fw;
        if (weakReference2 != null && (activity2 = weakReference2.get()) != null) {
            return activity2;
        }
        WeakReference<Activity> weakReference3 = this.CJb;
        if (weakReference3 == null || (activity = weakReference3.get()) == null) {
            return null;
        }
        return activity;
    }

    public int ZMn() {
        return this.Db;
    }

    public void ax(int i) {
        this.kf = i;
    }

    public String cHk() {
        if (TextUtils.isEmpty(this.gq)) {
            this.gq = pFY(gb.gb());
        }
        return this.gq;
    }

    public int fw() {
        return this.pn;
    }

    public void gb(final long j) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ED edZMn = jK.gb().ax() ? jK.gb().gq().ZMn() : com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pst();
                    if (edZMn == null || edZMn.pFY("first_install_time", -1L) != -1) {
                        return;
                    }
                    pFY.this.jK = j;
                    edZMn.gb("first_install_time", j);
                } catch (Exception unused) {
                }
            }
        });
    }

    public void gq(int i) {
        this.YM = i;
    }

    public boolean id() {
        return "com.union_test.internationad".equals(OR.gb());
    }

    public String jK() {
        return this.Czi;
    }

    public List<String> kf() {
        return this.Is;
    }

    public List<String> pn() {
        return this.LQ;
    }

    private pFY() {
    }

    private String pFY(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Throwable unused) {
            return "";
        }
    }

    public long gb() {
        ED edPst;
        long j = this.jK;
        if (j != -1) {
            return j;
        }
        try {
            if (jK.gb().ax()) {
                edPst = jK.gb().gq().ZMn();
            } else {
                edPst = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pst();
            }
            if (edPst == null) {
                return 0L;
            }
            long jPFY = edPst.pFY("first_install_time", -1L);
            if (jPFY == -1) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                edPst.gb("first_install_time", jCurrentTimeMillis);
                this.jK = jCurrentTimeMillis;
                return jCurrentTimeMillis;
            }
            this.jK = jPFY;
            return jPFY;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public void pFY(String str) {
        synchronized (pFY.class) {
            try {
                if (this.cHk == null) {
                    this.cHk = new ArrayList<>();
                }
                this.cHk.add(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void gb(String str) {
        this.Czi = str;
    }

    public void pFY(List<String> list) {
        this.Is = list;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.ax axVar, boolean z) {
        boolean zEquals;
        if (!z) {
            com.bytedance.sdk.openadsdk.mediation.pFY.gq.ax axVar2 = this.id;
            if (axVar2 == null && axVar == null) {
                zEquals = true;
            } else {
                zEquals = (axVar2 == null || axVar == null) ? false : axVar2.equals(axVar);
            }
            this.id = axVar;
            if (zEquals) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.gb(gb.ax()).gb().gb(1);
            return;
        }
        this.id = axVar;
    }

    public void pFY(int i) {
        this.pn = i;
    }

    public void gb(JSONObject jSONObject) {
        this.Ofk = jSONObject;
    }

    public void gb(List<String> list) {
        this.LQ = list;
    }

    public void gb(Activity activity) {
        this.fw = new WeakReference<>(activity);
    }

    public void gb(PAGRequest pAGRequest) {
        if (pAGRequest == null) {
            return;
        }
        this.BPf = pAGRequest.getContext();
    }

    public void gb(Context context) {
        if (context instanceof Activity) {
            this.CJb = new WeakReference<>((Activity) context);
        }
    }

    public void gb(int i) {
        this.Db = i;
    }

    public void gb(boolean z) {
        this.Rct = z;
    }
}
