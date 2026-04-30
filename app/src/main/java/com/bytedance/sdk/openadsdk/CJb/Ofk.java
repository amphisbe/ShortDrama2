package com.bytedance.sdk.openadsdk.CJb;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.smartdigimkt.b0.a;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Ofk {
    private int AHb;
    private int Ah;
    private boolean Aqy;
    private Set<String> BPf;
    private int BbD;
    private int Bn;
    private int Bt;
    private String CJb;
    private int ChH;
    private long Cp;
    private final String Czi;
    private Runnable Db;
    private String Dy;
    private boolean ED;
    private int EHN;
    private List<JSONObject> Ebt;
    private volatile boolean FB;
    private JSONObject FR;
    private boolean GUg;
    private boolean GwD;
    private int HMo;
    private int HSF;
    private String HzY;
    private int Id;

    /* JADX INFO: renamed from: Ii, reason: collision with root package name */
    private volatile boolean f24971Ii;
    private String Irz;
    private Runnable Is;
    private String Iye;
    private ax JCb;
    private String Joy;
    private String KY;
    private gb KiD;
    private int Kj;
    private int Kq;
    private Runnable LQ;
    private String Lb;
    private int MIe;
    private long MW;
    private long OR;
    private final Handler Ofk;
    private boolean Oft;
    private String PeT;
    private String Pi;
    private int QLD;
    private boolean Qyb;
    private final Handler Rct;
    private String SJ;
    private int SMs;
    private long TXb;
    private long UF;
    private Map<String, String> UZV;
    private boolean VsY;
    private Context WM;
    private boolean Wm;
    private long Xia;
    private String Xr;
    private boolean YM;
    private boolean ZMn;
    private ViewTreeObserver.OnGlobalLayoutListener ZU;
    public final String ax;
    private JSONObject bWe;
    private boolean bwT;
    private int bzC;
    private final String cHk;
    private int cP;
    private float eE;
    private int eff;
    private String eo;
    private WeakReference<View> fOT;
    private boolean fw;
    private com.bytedance.sdk.openadsdk.CJb.gb gX;
    public final String gb;
    public final String gq;
    private float hZZ;
    private String ib;
    private Runnable id;
    private long iwK;
    private int ixo;
    public final String jK;
    private String jnv;
    private String jtD;
    private pFY kf;
    private long lK;
    private boolean lbW;
    private int lka;

    @Nullable
    private WebView lm;
    private String lw;
    private long nU;
    private long oD;
    private JSONObject osh;
    public final String pFY;
    private Runnable pn;
    private boolean pqc;
    private long pst;
    private int rQe;
    private long rpe;
    private int sF;
    private int sNp;
    private boolean sS;
    private int tR;
    private boolean td;
    private long vA;
    private int wQM;
    private int we;
    private int xQf;
    private boolean xRg;
    private JSONObject xw;
    private float xz;
    private cHk yF;
    private String yP;
    private String yw;
    private String zC;

    public enum gb {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private Ofk(Context context, WebView webView, ax axVar, com.bytedance.sdk.openadsdk.CJb.gb gbVar, gb gbVar2) {
        this.cHk = "playable_stuck_check_ping";
        this.Czi = "playable_apply_media_permission_callback";
        this.Ofk = new Handler(Looper.getMainLooper());
        this.Rct = new Handler(Looper.getMainLooper());
        this.YM = true;
        this.ZMn = true;
        this.fw = true;
        this.gb = "PL_sdk_playable_global_viewable";
        this.pFY = "PL_sdk_page_screen_blank";
        this.ax = "PL_sdk_playable_destroy_analyze_summary";
        this.gq = "PL_sdk_playable_hardware_dialog_cancel";
        this.jK = "PL_sdk_playable_hardware_dialog_setting";
        this.BPf = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.CJb = null;
        this.eo = "embeded_ad";
        this.ED = true;
        this.bwT = true;
        this.Wm = false;
        this.lw = "";
        this.lK = 10L;
        this.rpe = 10L;
        this.ixo = 700;
        this.OR = 0L;
        this.pst = 0L;
        this.oD = -1L;
        this.MW = -1L;
        this.nU = -1L;
        this.vA = -1L;
        this.UF = -1L;
        this.Xia = -1L;
        this.iwK = -1L;
        this.Lb = "";
        this.Dy = "";
        this.HzY = "";
        this.jnv = "";
        this.QLD = 0;
        this.we = 0;
        this.td = false;
        this.Bn = 0;
        this.ChH = -1;
        this.cP = 0;
        this.xQf = 0;
        this.HMo = 0;
        this.jtD = null;
        this.VsY = false;
        this.tR = 0;
        this.sNp = 0;
        this.Ah = 0;
        this.sF = 0;
        this.Cp = 0L;
        this.TXb = 0L;
        this.wQM = -2;
        this.Kj = 0;
        this.MIe = 0;
        this.eff = 0;
        this.osh = new JSONObject();
        this.UZV = new HashMap();
        this.bWe = new JSONObject();
        this.Irz = "";
        this.eE = 0.0f;
        this.xz = 0.0f;
        this.sS = false;
        this.Aqy = false;
        this.Oft = false;
        this.Ebt = new ArrayList();
        this.pqc = true;
        this.FB = true;
        this.f24971Ii = true;
        this.ZU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) Ofk.this.fOT.get();
                    if (view == null) {
                        return;
                    }
                    Ofk.this.pFY(view);
                } catch (Throwable th) {
                    Czi.gb("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.lka = -1;
        this.wQM = 0;
        this.KiD = gbVar2;
        this.lm = webView;
        id.gb(webView);
        gb(webView);
        gb(context, axVar, gbVar);
    }

    public static /* synthetic */ int Db(Ofk ofk) {
        int i = ofk.we;
        ofk.we = i + 1;
        return i;
    }

    public static /* synthetic */ int Rct(Ofk ofk) {
        int i = ofk.QLD;
        ofk.QLD = i + 1;
        return i;
    }

    public void Wm() {
        this.ChH = 2;
    }

    public void lw() {
        this.VsY = true;
    }

    public void oD() {
        this.f24971Ii = false;
        this.Ofk.removeCallbacks(this.LQ);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.nU > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.nU);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            ax("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void vA() {
        this.MIe = 0;
        this.eff = 0;
        this.hZZ = 0.0f;
        this.Bt = 0;
        this.rQe = 0;
        this.Kq = 0;
        this.BbD = 0;
        this.Id = 0;
        this.HSF = 0;
        this.bzC = 0;
        this.AHb = 0;
        this.SMs = 0;
        this.EHN = 0;
    }

    private void Dy() {
        this.kf = new pFY(this, this.ixo);
        this.id = new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.5
            @Override // java.lang.Runnable
            public void run() {
                if (Ofk.this.ED) {
                    Ofk.this.ED = false;
                    Ofk.this.Ofk.removeCallbacks(Ofk.this.LQ);
                    Ofk.this.gb(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.LQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.6
            @Override // java.lang.Runnable
            public void run() {
                if (Ofk.this.ED) {
                    Ofk.this.ED = false;
                    Ofk.this.FB = false;
                    Ofk.this.Ofk.removeCallbacks(Ofk.this.id);
                    Ofk.this.gb(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.Db = new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.7
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (Ofk.this.lm != null) {
                    Ofk.this.lm.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.7.1
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (Ofk.this.kf != null) {
                                Ofk.this.kf.gb(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (Ofk.this.Rct != null) {
                    Ofk.this.Rct.postDelayed(this, 500L);
                }
            }
        };
        this.pn = new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.8
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                Ofk.this.gb("playable_stuck_check_ping", new JSONObject());
                if (Ofk.this.Rct != null) {
                    Ofk.this.Rct.postDelayed(this, 500L);
                }
            }
        };
        this.Is = new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.9
            @Override // java.lang.Runnable
            public void run() {
                if (Ofk.this.TXb <= 0) {
                    Ofk.this.pFY(1, "Clicking on the hot zone causes the program to freeze.");
                } else {
                    if (Ofk.this.TXb - Ofk.this.Cp > Ofk.this.ixo) {
                        Ofk.this.pFY(1, "Clicking on the hot zone causes the program to freeze.");
                        return;
                    }
                    Ofk.this.MW();
                    Ofk.this.Cp = 0L;
                    Ofk.this.TXb = 0L;
                }
            }
        };
    }

    private void HzY() {
        String str;
        if (this.bWe == null || (str = this.SJ) == null || str.contains("/cid_")) {
            return;
        }
        String strOptString = this.bWe.optString("cid");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String host = Uri.parse(this.SJ).getHost();
        if (TextUtils.isEmpty(host)) {
            this.SJ += "/cid_" + strOptString;
            return;
        }
        this.SJ = this.SJ.replace(host, host + "/cid_" + strOptString);
    }

    private boolean Rct(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    private void jnv() {
        Runnable runnable;
        Runnable runnable2;
        this.kf.gb(System.currentTimeMillis());
        Handler handler = this.Rct;
        if (handler != null) {
            int i = this.wQM;
            if (i == 0 && (runnable2 = this.Db) != null) {
                handler.post(runnable2);
            } else if ((i == 1 || i == 2) && (runnable = this.pn) != null) {
                handler.post(runnable);
            }
            this.kf.gb(500);
        }
    }

    public JSONObject BPf() {
        return this.bWe;
    }

    public JSONObject CJb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.hZZ);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.Bt);
            jSONObject2.put("height", this.rQe);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.BbD);
            jSONObject3.put("y", this.Kq);
            jSONObject3.put("width", this.Id);
            jSONObject3.put("height", this.HSF);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.AHb);
            jSONObject4.put("y", this.bzC);
            jSONObject4.put("width", this.SMs);
            jSONObject4.put("height", this.EHN);
            jSONObject.put(TJAdUnitConstants.String.VISIBLE, jSONObject4);
            return jSONObject;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "getViewport error", th);
            return jSONObject;
        }
    }

    public String Czi() {
        return this.zC;
    }

    public JSONObject Db() {
        try {
            boolean zGb = jK.gb(this.WM, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zGb);
            return jSONObject;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void ED() {
        com.bytedance.sdk.openadsdk.CJb.gb gbVar = this.gX;
        if (gbVar != null) {
            gbVar.ax();
        }
    }

    public Set<String> Is() {
        return this.yF.gb();
    }

    public JSONObject LQ() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.xRg);
            return jSONObject;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public int Lb() {
        return this.lka;
    }

    public void MW() {
        if (this.bwT) {
            this.Xia = System.currentTimeMillis();
            if (this.KiD == gb.FEED_AWEME) {
                if (this.Qyb && this.Kj == 3) {
                    pFY pfy = this.kf;
                    if (pfy != null && pfy.pFY()) {
                        jnv();
                        return;
                    } else {
                        if (this.kf == null) {
                            this.kf = new pFY(this, this.ixo);
                            jnv();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.Qyb && this.Kj == 2) {
                pFY pfy2 = this.kf;
                if (pfy2 != null && pfy2.pFY()) {
                    jnv();
                } else if (this.kf == null) {
                    this.kf = new pFY(this, this.ixo);
                    jnv();
                }
            }
        }
    }

    public boolean Ofk() {
        return this.lbW;
    }

    public void UF() {
        if (this.Oft) {
            return;
        }
        this.Oft = true;
        this.pst = 0L;
        this.ZMn = true;
        vA();
        try {
            View view = this.fOT.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.ZU);
            }
        } catch (Throwable unused) {
        }
        try {
            this.yF.pFY();
        } catch (Throwable unused2) {
        }
        try {
            pFY pfy = this.kf;
            if (pfy != null) {
                pfy.gb();
                this.kf = null;
            }
            Handler handler = this.Rct;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
        try {
            if (!TextUtils.isEmpty(this.SJ)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.QLD);
                jSONObject.put("playable_hit_times", this.we);
                int i = this.QLD;
                if (i > 0) {
                    jSONObject.put("playable_hit_ratio", ((double) this.we) / (((double) i) * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                ax("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.SJ)) {
                if (this.oD != -1) {
                    this.OR += System.currentTimeMillis() - this.oD;
                    this.oD = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.OR);
                ax("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused4) {
        }
        this.FB = false;
        this.f24971Ii = false;
        this.Ofk.removeCallbacks(this.id);
        this.Ofk.removeCallbacks(this.LQ);
        this.Ofk.removeCallbacksAndMessages(null);
    }

    public int Xia() {
        return (this.MW == -1 || !this.Qyb) ? 1 : 2;
    }

    public String YM() {
        com.bytedance.sdk.openadsdk.CJb.gb gbVar;
        if (TextUtils.isEmpty(this.HzY) && (gbVar = this.gX) != null) {
            this.HzY = gbVar.gb().toString();
        }
        return this.HzY;
    }

    public com.bytedance.sdk.openadsdk.CJb.gb ZMn() {
        return this.gX;
    }

    public JSONObject ax() {
        return this.xw;
    }

    public void bwT() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.UF > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.UF);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.nU > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.nU;
                this.iwK = jCurrentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", jCurrentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            ax("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public String cHk() {
        return this.KY;
    }

    public void eo() {
        com.bytedance.sdk.openadsdk.CJb.gb gbVar = this.gX;
        if (gbVar != null) {
            gbVar.pFY();
        }
    }

    public JSONObject fw() {
        if (this.osh.isNull("width")) {
            View view = this.fOT.get();
            if (view == null) {
                return this.osh;
            }
            pFY(view);
        }
        return this.osh;
    }

    public String gq() {
        return this.ib;
    }

    public boolean id() {
        return this.Qyb;
    }

    public String iwK() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public void ixo() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.UF > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.UF);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.nU > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.nU);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            ax("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public String jK() {
        return this.Xr;
    }

    public JSONObject kf() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.KiD.ordinal());
            jSONObject.put("safe_area_top_height", this.eE);
            jSONObject.put("safe_area_bottom_height", this.xz);
            jSONObject.put("playable_enter_from", this.xQf);
            jSONObject.put("playable_retry_count", this.cP);
            jSONObject.put("playable_card_session", this.Lb);
            jSONObject.put("playable_video_session", this.Dy);
            jSONObject.put("playable_network_type", YM());
            jSONObject.put("aweme_id", this.jnv);
            return jSONObject;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public void lK() {
        if (this.gX != null) {
            gb gbVar = gb.LAND_PAGE;
        }
    }

    public void nU() {
        try {
            pFY pfy = this.kf;
            if (pfy != null) {
                pfy.gb();
            }
            Handler handler = this.Rct;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public JSONObject pn() {
        boolean zGb;
        boolean zGb2;
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33) {
                zGb = jK.gb(this.WM, "android.permission.READ_MEDIA_IMAGES");
                zGb2 = true;
            } else {
                zGb = jK.gb(this.WM, "android.permission.READ_EXTERNAL_STORAGE");
                zGb2 = jK.gb(this.WM, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", zGb);
            jSONObject.put("isHasWrite", zGb2);
            if (!zGb || !zGb2) {
                z = false;
            }
            jSONObject.put("result", z);
            return jSONObject;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void pst() {
        int i;
        int i2 = this.wQM;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            if (this.FB) {
                this.Ofk.postDelayed(this.id, this.lK * 1000);
            }
            if ((this.f24971Ii && Rct(this.SJ)) || (i = this.wQM) == 1 || i == 2) {
                this.Ofk.postDelayed(this.LQ, this.rpe * 1000);
            }
        }
    }

    public void rpe() {
        if (this.gX != null) {
            gb gbVar = gb.LAND_PAGE;
        }
    }

    public Ofk Czi(String str) {
        int iIndexOf;
        String strDecode;
        this.Irz = str;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                String host = uri.getHost();
                if (!"webview".equalsIgnoreCase(host) && (host == null || !host.contains("webview"))) {
                    if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                        if (this.wQM == -1) {
                            pFY(2);
                        } else {
                            pFY(1);
                        }
                    }
                } else {
                    pFY(0);
                    String queryParameter = uri.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (strDecode = Uri.decode(queryParameter)) != null) {
                        int iIndexOf2 = strDecode.indexOf("?");
                        str = iIndexOf2 != -1 ? strDecode.substring(0, iIndexOf2) : strDecode;
                    }
                }
            } else {
                pFY(0);
                if (str != null && (iIndexOf = str.indexOf("?")) != -1) {
                    str = str.substring(0, iIndexOf);
                }
            }
        } catch (Throwable unused) {
        }
        this.SJ = str;
        return this;
    }

    public void Is(String str) {
        this.Ofk.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.3
            @Override // java.lang.Runnable
            public void run() {
                Ofk.Db(Ofk.this);
            }
        });
    }

    public void OR() {
        pFY pfy;
        this.TXb = System.currentTimeMillis();
        int i = this.wQM;
        if ((i == 1 || i == 2) && (pfy = this.kf) != null) {
            pfy.gb(System.currentTimeMillis());
        }
    }

    public JSONObject Ofk(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (iOptInt == 1) {
                jSONObject2.put("result", jK.pFY(this.WM, "android.permission.RECORD_AUDIO"));
            } else {
                if (iOptInt == 2) {
                    jSONObject2.put("result", jK.pFY(this.WM, "android.permission.CAMERA"));
                    return jSONObject2;
                }
                if (iOptInt == 3) {
                    jSONObject2.put("result", jK.gb(this.WM));
                    return jSONObject2;
                }
            }
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public JSONObject Rct() {
        try {
            boolean zGb = jK.gb(this.WM, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zGb);
            return jSONObject;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public Ofk ax(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.xw = jSONObject;
            return this;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "setPlayableStyle error", th);
            return this;
        }
    }

    public Ofk cHk(String str) {
        this.eo = str;
        return this;
    }

    public Ofk gq(String str) {
        this.KY = str;
        return this;
    }

    public void id(String str) {
        WebView webView;
        boolean z = this.Kj == -1;
        this.Kj = 2;
        if (!z) {
            this.PeT = str;
            JSONObject jSONObject = new JSONObject();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.vA = jCurrentTimeMillis;
                long j = this.nU;
                jSONObject.put("playable_html_load_start_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
                jSONObject.put("playable_has_show", Xia());
            } catch (Throwable th) {
                Czi.gb("PlayablePlugin", "reportUrlLoadFinish error", th);
            }
            ax("PL_sdk_html_load_finish", jSONObject);
        }
        this.FB = false;
        this.Ofk.removeCallbacks(this.id);
        try {
            if (this.wQM == 0) {
                if (this.YM && (webView = this.lm) != null) {
                    this.YM = false;
                    webView.evaluateJavascript(iwK(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.11
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                MW();
            }
        } catch (Throwable th2) {
            Czi.gb("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public Ofk jK(String str) {
        this.zC = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.MIe == view.getWidth() && this.eff == view.getHeight()) {
                return;
            }
            this.MIe = view.getWidth();
            this.eff = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.MIe);
            jSONObject.put("height", this.eff);
            gb("resize", jSONObject);
            this.osh = jSONObject;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    public void cHk(JSONObject jSONObject) {
        pFY(2, jSONObject != null ? jSONObject.optString("error_msg", "The material directly invokes the exception pocket mask on the client") : "The material directly invokes the exception pocket mask on the client");
    }

    public Ofk gq(boolean z) {
        this.xRg = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.xRg);
            gb("change_playable_click", jSONObject);
            return this;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "setPlayableClick error", th);
            return this;
        }
    }

    public void jK(JSONObject jSONObject) {
        this.FR = jSONObject;
        this.HMo++;
        nU();
        this.Ofk.removeCallbacks(this.Is);
        if (this.bwT) {
            this.Xia = System.currentTimeMillis();
            this.Cp = System.currentTimeMillis();
            this.TXb = 0L;
            int i = this.wQM;
            if (i == 0) {
                WebView webView = this.lm;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.10
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            Ofk.this.TXb = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i == 1 || i == 2) {
                gb("playable_stuck_check_ping", new JSONObject());
            }
            this.Ofk.postDelayed(this.Is, this.ixo);
        }
    }

    private void gb(Context context, ax axVar, com.bytedance.sdk.openadsdk.CJb.gb gbVar) {
        this.CJb = UUID.randomUUID().toString();
        this.WM = context;
        this.gX = gbVar;
        this.JCb = axVar;
        LQ.gb(gbVar);
        this.yF = new cHk(this);
        Dy();
        if (this.lm == null) {
            this.lka = 4;
            this.Ofk.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.4
                @Override // java.lang.Runnable
                public void run() {
                    Ofk.this.gb(5, "webview is null");
                }
            });
        }
    }

    public void LQ(String str) {
        this.Ofk.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.2
            @Override // java.lang.Runnable
            public void run() {
                Ofk.Rct(Ofk.this);
            }
        });
    }

    public Ofk ax(boolean z) {
        if (this.lka != -1 && this.Qyb != z) {
            this.Qyb = z;
            JSONObject jSONObject = new JSONObject();
            try {
                if (!this.Qyb) {
                    jSONObject.put("playable_background_show_type", this.sNp);
                }
            } catch (JSONException unused) {
            }
            ax(this.Qyb ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
            if (this.MW == -1 && this.Qyb) {
                this.MW = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("render_type", this.lka == 1 ? 1 : 2);
                    int i = this.lka;
                    if (i != -1) {
                        jSONObject2.put("webview_state", i);
                    }
                } catch (JSONException unused2) {
                }
                ax("PL_sdk_page_show", jSONObject2);
            }
            if (this.MW != -1 && !this.Qyb && !this.sS) {
                this.sS = true;
            }
            if (this.Qyb) {
                this.oD = System.currentTimeMillis();
            } else if (this.oD != -1) {
                this.OR += System.currentTimeMillis() - this.oD;
                this.oD = -1L;
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("viewStatus", this.Qyb);
                gb("viewableChange", jSONObject3);
            } catch (Throwable th) {
                Czi.gb("PlayablePlugin", "setViewable error", th);
            }
            if (this.Qyb) {
                MW();
            } else {
                nU();
            }
        }
        return this;
    }

    public void cHk(boolean z) {
        this.GUg = z;
    }

    public void gq(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.jtD = jSONObject.optString("section");
        }
    }

    private String gq(String str, String str2) {
        String str3 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.SJ = str3;
        return str3;
    }

    public void Ofk(String str) {
        this.Kj = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.nU = jCurrentTimeMillis;
            long j = this.MW;
            jSONObject.put("playable_page_show_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        ax("PL_sdk_html_load_start", jSONObject);
        this.FB = true;
        this.f24971Ii = true;
        if (this.pqc) {
            pst();
            this.FB = false;
            this.f24971Ii = false;
        }
        if (this.ZMn) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (jK.gb(this.WM, jK.Rct)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (jK.pFY(this.WM, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (jK.gb(this.WM, jK.Is)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (jK.gb(this.WM, jK.LQ)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (jK.gb(this.WM, jK.id)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (jK.gb(this.WM, jK.Ofk)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (jK.pFY(this.WM, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (jK.gb(this.WM, jK.Czi)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (jK.gb(this.WM)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                ax("PL_sdk_hardware_detect", jSONObject2);
                this.ZMn = false;
            } catch (Throwable th2) {
                Czi.gb("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    public JSONObject gq(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        if (Czi.gb() && jSONObject != null) {
            jSONObject.toString();
        }
        JSONObject jSONObjectGb = this.yF.gb(str, jSONObject);
        if (Czi.gb()) {
            System.currentTimeMillis();
            if (jSONObjectGb != null) {
                jSONObjectGb.toString();
            }
        }
        return jSONObjectGb;
    }

    public Map<String, String> pFY() {
        return this.UZV;
    }

    public Ofk pFY(String str) {
        this.ib = str;
        return this;
    }

    public void gb(View view) {
        if (view == null) {
            return;
        }
        try {
            this.fOT = new WeakReference<>(view);
            pFY(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.ZU);
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    public Ofk pFY(boolean z) {
        this.GwD = z;
        return this;
    }

    public Ofk pFY(long j) {
        if (j <= 0) {
            this.rpe = 10L;
            return this;
        }
        this.rpe = j;
        return this;
    }

    private void jK(String str, JSONObject jSONObject) {
        try {
            int i = this.wQM;
            if (i == 0) {
                if (this.KiD != gb.LAND_PAGE && !Rct(this.SJ)) {
                    HzY();
                }
                jSONObject.put("playable_url", this.SJ);
            } else if (i == 3 || i == 4) {
                jSONObject.put("playable_url", gq(this.Pi, this.yP));
            } else if (i == 1 || i == 2) {
                jSONObject.put("playable_url", ax(this.Iye, this.Joy));
            }
            jSONObject.put("playable_render_type", this.wQM);
            if (this.gX != null) {
                if (this.wQM == 0 && (this.KiD != gb.LAND_PAGE || Rct(this.SJ))) {
                    this.gX.gb(jSONObject);
                } else if (this.wQM != 0) {
                    this.gX.gb(jSONObject);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public void pFY(JSONObject jSONObject) {
        if (this.gX != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception unused) {
            }
        }
    }

    public Context gb() {
        return this.WM;
    }

    public Ofk gb(String str, String str2) {
        this.UZV.put(str, str2);
        return this;
    }

    public void pFY(String str, String str2) {
        Bitmap bitmapGb;
        if (TextUtils.isEmpty(str2) || (bitmapGb = jK.gb(str2)) == null) {
            return;
        }
        MediaStore.Images.Media.insertImage(this.WM.getContentResolver(), bitmapGb, str, "");
    }

    public Ofk gb(String str) {
        this.Xr = str;
        return this;
    }

    public Ofk gb(boolean z) {
        this.lbW = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.lbW);
            gb("volumeChange", jSONObject);
            return this;
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "setIsMute error", th);
            return this;
        }
    }

    public void id(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("success", true);
            if (zOptBoolean) {
                this.Kj = 3;
                MW();
            } else {
                this.Kj = -2;
            }
            if (zOptBoolean || !this.ED) {
                return;
            }
            this.ED = false;
            this.FB = false;
            this.f24971Ii = false;
            this.Ofk.removeCallbacks(this.id);
            this.Ofk.removeCallbacks(this.LQ);
            gb(4, "CaseRenderFail");
        }
    }

    public JSONObject Czi(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            return Rct();
        }
        if (iOptInt != 2) {
            return iOptInt != 3 ? jSONObject2 : pn();
        }
        return Db();
    }

    public Ofk pFY(int i) {
        this.wQM = i;
        return this;
    }

    public void pFY(int i, String str) {
        this.ChH = i;
        if (this.FR == null) {
            this.FR = new JSONObject();
        }
        try {
            this.FR.put("playable_stuck_type", i);
            this.FR.put("playable_stuck_reason", str);
            if (this.Xia > 0) {
                this.FR.put("playable_stuck_duration", System.currentTimeMillis() - this.Xia);
            } else {
                this.FR.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        ax("PL_sdk_page_stuck", this.FR);
        nU();
        if (this.gX == null || i != 2) {
            return;
        }
        this.FR = new JSONObject();
    }

    public Ofk gb(long j) {
        if (j <= 0) {
            this.lK = 10L;
            return this;
        }
        this.lK = j;
        return this;
    }

    public void gb(int i) {
        this.lka = i;
    }

    public Ofk jK(boolean z) {
        this.pqc = z;
        return this;
    }

    public void gb(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.CJb.gb gbVar = this.gX;
        if (gbVar == null || gbVar.pFY(jSONObject) || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        int iOptInt = jSONObject.optInt("resource_type", -1);
        String strOptString2 = jSONObject.optString("resource_name", "playable_media");
        if (iOptInt == 1) {
            pFY(strOptString2, strOptString);
        }
    }

    public Ofk ax(JSONObject jSONObject) {
        this.bWe = jSONObject;
        return this;
    }

    private void ax(int i, String str) {
        com.bytedance.sdk.openadsdk.CJb.gb gbVar = this.gX;
        if (gbVar != null) {
            gbVar.gb(i, str);
        }
    }

    public void gb(String str, JSONObject jSONObject) {
        if (Czi.gb() && jSONObject != null) {
            jSONObject.toString();
        }
        ax axVar = this.JCb;
        if (axVar != null) {
            axVar.gb(str, jSONObject);
        }
    }

    public void pFY(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        jK(str, jSONObject);
    }

    private String ax(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.yw) && !TextUtils.isEmpty(this.Irz)) {
            Uri uri = Uri.parse(this.Irz);
            String host = uri.getHost();
            if (!"lynxview".equalsIgnoreCase(host) && (host == null || !host.contains("lynxview"))) {
                queryParameter = "";
                queryParameter2 = "";
            } else {
                queryParameter = uri.getQueryParameter("surl");
                queryParameter2 = uri.getQueryParameter("playable_hash");
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.yw = builderAppendQueryParameter.toString();
        }
        return this.yw;
    }

    public Ofk gb(float f) {
        this.hZZ = f;
        return this;
    }

    public void gb(int i, String str) {
        nU();
        ax(i, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "reportRenderFatal error", th);
        }
        ax("PL_sdk_global_faild", jSONObject);
    }

    public void gb(int i, String str, String str2) {
        this.Kj = -1;
        this.PeT = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            jSONObject.put("playable_has_show", Xia());
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "onWebReceivedError error", th);
        }
        ax("PL_sdk_html_load_error", jSONObject);
        if (this.ED) {
            this.ED = false;
            this.FB = false;
            this.f24971Ii = false;
            this.Ofk.removeCallbacks(this.id);
            this.Ofk.removeCallbacks(this.LQ);
            gb(1, "ContainerLoadFail");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void ax(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.td && this.we > 0) {
                this.td = true;
            }
            if ("PL_sdk_html_load_start".equals(str) || "PL_sdk_html_load_finish".equals(str) || "PL_sdk_html_load_error".equals(str)) {
                jSONObject.put("usecache", this.GUg ? 1 : 0);
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.Qyb);
            jSONObject.put("playable_session_id", this.CJb);
            int i = this.wQM;
            if (i == 0) {
                if (this.KiD != gb.LAND_PAGE && !Rct(this.SJ)) {
                    HzY();
                }
                jSONObject.put("playable_url", this.SJ);
            } else if (i == 3 || i == 4) {
                jSONObject.put("playable_url", gq(this.Pi, this.yP));
            } else if (i == 1 || i == 2) {
                jSONObject.put("playable_url", ax(this.Iye, this.Joy));
            }
            jSONObject.put("playable_full_url", this.Irz);
            jSONObject.put("playable_replay_count", this.Bn);
            jSONObject.put("playable_is_prerender", this.GwD);
            jSONObject.put("playable_is_preload", this.td);
            jSONObject.put("playable_render_type", this.wQM);
            jSONObject.put("playable_scenes_type", this.KiD.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.Iye) ? "" : this.Iye);
            if (!TextUtils.isEmpty(this.Joy)) {
                str2 = this.Joy;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.Pi);
            jSONObject.put("playable_minigamelite_schema", this.yP);
            jSONObject.put("playable_is_debug", this.Aqy);
            jSONObject.put("playable_retry_count", this.cP);
            jSONObject.put("playable_enter_from", this.xQf);
            jSONObject.put("playable_sequence", this.HMo);
            jSONObject.put("playable_current_section", this.jtD);
            jSONObject.put("is_playable_finish", this.VsY);
            jSONObject.put("playable_card_session", this.Lb);
            jSONObject.put("playable_video_session", this.Dy);
            jSONObject.put("playable_network_type", YM());
            jSONObject.put("playable_lynx_version", this.lw);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put(ViewHierarchyConstants.TAG_KEY, this.eo);
            jSONObject2.put(a.W, 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, "playable");
            jSONObject2.put("value", this.bWe.opt("cid"));
            jSONObject2.put("log_extra", this.bWe.opt("log_extra"));
            int i2 = this.wQM;
            if (i2 != -1 && i2 != -2) {
                if (this.gX != null) {
                    List<JSONObject> list = this.Ebt;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.Ebt.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = it.next().optJSONObject("ad_extra_data");
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.put("playable_render_type", this.wQM);
                                jSONObjectOptJSONObject.put("playable_url", this.SJ);
                            }
                            this.gX.gb(jSONObjectOptJSONObject);
                        }
                        this.Ebt.clear();
                    }
                    if (this.wQM == 0 && (this.KiD != gb.LAND_PAGE || Rct(this.SJ))) {
                        this.gX.gb(jSONObject);
                        return;
                    } else {
                        if (this.wQM != 0) {
                            this.gX.gb(jSONObject);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.Ebt == null) {
                this.Ebt = new ArrayList();
            }
            this.Ebt.add(jSONObject2);
        } catch (Throwable th) {
            Czi.gb("PlayablePlugin", "reportEvent error", th);
        }
    }

    public void gb(boolean z, String str, int i) {
        if (z) {
            this.Kj = -1;
            this.PeT = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
                jSONObject.put("playable_has_show", Xia());
            } catch (Throwable th) {
                Czi.gb("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            ax("PL_sdk_html_load_error", jSONObject);
            if (this.ED) {
                this.ED = false;
                this.FB = false;
                this.f24971Ii = false;
                this.Ofk.removeCallbacks(this.id);
                this.Ofk.removeCallbacks(this.LQ);
                gb(1, "ContainerLoadFail");
            }
        }
    }

    private Ofk(Context context, int i, ax axVar, com.bytedance.sdk.openadsdk.CJb.gb gbVar) {
        this.cHk = "playable_stuck_check_ping";
        this.Czi = "playable_apply_media_permission_callback";
        this.Ofk = new Handler(Looper.getMainLooper());
        this.Rct = new Handler(Looper.getMainLooper());
        this.YM = true;
        this.ZMn = true;
        this.fw = true;
        this.gb = "PL_sdk_playable_global_viewable";
        this.pFY = "PL_sdk_page_screen_blank";
        this.ax = "PL_sdk_playable_destroy_analyze_summary";
        this.gq = "PL_sdk_playable_hardware_dialog_cancel";
        this.jK = "PL_sdk_playable_hardware_dialog_setting";
        this.BPf = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.CJb = null;
        this.eo = "embeded_ad";
        this.ED = true;
        this.bwT = true;
        this.Wm = false;
        this.lw = "";
        this.lK = 10L;
        this.rpe = 10L;
        this.ixo = 700;
        this.OR = 0L;
        this.pst = 0L;
        this.oD = -1L;
        this.MW = -1L;
        this.nU = -1L;
        this.vA = -1L;
        this.UF = -1L;
        this.Xia = -1L;
        this.iwK = -1L;
        this.Lb = "";
        this.Dy = "";
        this.HzY = "";
        this.jnv = "";
        this.QLD = 0;
        this.we = 0;
        this.td = false;
        this.Bn = 0;
        this.ChH = -1;
        this.cP = 0;
        this.xQf = 0;
        this.HMo = 0;
        this.jtD = null;
        this.VsY = false;
        this.tR = 0;
        this.sNp = 0;
        this.Ah = 0;
        this.sF = 0;
        this.Cp = 0L;
        this.TXb = 0L;
        this.wQM = -2;
        this.Kj = 0;
        this.MIe = 0;
        this.eff = 0;
        this.osh = new JSONObject();
        this.UZV = new HashMap();
        this.bWe = new JSONObject();
        this.Irz = "";
        this.eE = 0.0f;
        this.xz = 0.0f;
        this.sS = false;
        this.Aqy = false;
        this.Oft = false;
        this.Ebt = new ArrayList();
        this.pqc = true;
        this.FB = true;
        this.f24971Ii = true;
        this.ZU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.CJb.Ofk.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) Ofk.this.fOT.get();
                    if (view == null) {
                        return;
                    }
                    Ofk.this.pFY(view);
                } catch (Throwable th) {
                    Czi.gb("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.lka = -1;
        this.wQM = i;
        this.KiD = gb.LAND_PAGE;
        gb(context, axVar, gbVar);
    }

    public static Ofk gb(Context context, @Nullable WebView webView, ax axVar, com.bytedance.sdk.openadsdk.CJb.gb gbVar) {
        if (axVar == null || gbVar == null) {
            return null;
        }
        if (webView == null) {
            return new Ofk(context, 0, axVar, gbVar);
        }
        return new Ofk(context, webView, axVar, gbVar, gb.LAND_PAGE);
    }
}
