package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.AbstractC1805ILI;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobExtras;
import com.bytedance.sdk.openadsdk.utils.Xia;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.u3.b;
import com.smartdigimkt.w5.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class bwT {
    private pn AHb;
    private String BPf;
    private int BY;
    private com.bytedance.sdk.openadsdk.core.model.gb CJb;
    private cHk ChH;
    private com.bytedance.sdk.openadsdk.core.Is.Ofk.gb Cl;
    public long Db;
    private String Dy;
    private String ED;
    private String EIm;
    private String Ebt;
    private ZMn FB;
    private int FR;
    private String HMo;
    private String HSF;
    private String HzY;
    private int Id;

    /* JADX INFO: renamed from: Ii, reason: collision with root package name */
    private int f24972Ii;
    private int Irz;
    private boolean JCb;
    private int Joy;
    private com.bykv.vk.openvk.gb.gb.gb.ax.pFY KiD;
    private com.bykv.vk.openvk.gb.gb.gb.ax.pFY Kj;
    private JSONObject Kq;
    private int LJu;
    private int MIe;
    private int MW;
    protected int Ofk;
    private com.bytedance.sdk.openadsdk.core.Rct.gb Oft;
    private int PQ;
    private eo Pi;
    private String QLD;
    private boolean Qj;
    private int Qyb;
    private int Re;
    private boolean Rnz;
    private boolean TTY;
    private long TXb;
    private String UF;
    private String VA;
    private int VRV;
    private String VsY;
    private com.bykv.vk.openvk.gb.gb.gb.ax.pFY WM;
    private BPf WTE;
    private lw Wa;
    private boolean Wm;
    private String XBr;
    private String Xia;
    private String XlP;
    private String Xr;
    private String XuB;
    private kf ZBj;
    private rpe ZLy;
    private boolean ZMn;
    private volatile boolean ZU;
    private Ofk bv;
    private int bwT;
    private String bzC;
    private Db cP;
    private oD cTe;
    private int cfo;
    private String czc;
    private String eE;
    private Map<String, Object> eff;
    private String eo;
    private boolean fOT;
    private jK fw;
    private com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gWb;
    private int gX;
    private String hgp;
    private JSONObject ib;
    protected long id;
    private String jnv;
    private String jtD;
    private int lbW;
    private boolean lm;
    private int lw;
    private OR mK;
    private PAGBannerSize ml;
    private fw nU;
    private int oD;
    private gb osh;
    private boolean pp;
    private JSONObject pqc;
    private int pst;
    private JSONObject rQe;
    private JSONObject riD;
    private int sS;
    private boolean tEL;
    private int td;
    private Czi ts;
    private fw vA;
    private String vc;
    private String wIH;
    private int wQM;
    private String we;
    private int xQf;
    private int xRg;
    private boolean yF;
    private ixo yP;
    private AdSlot yw;
    private boolean zAq;
    private String zC;
    public static final String pFY = AbstractC1805ILI.IL1Iii("_", new CharSequence[]{"is", iwK.OR()});
    public static final String ax = AbstractC1805ILI.IL1Iii("_", new CharSequence[]{"is", iwK.OR(), "sample"});
    public static final String gq = AbstractC1805ILI.IL1Iii("_", new CharSequence[]{iwK.OR(), a.r.A});
    protected static int Is = 330;
    private long YM = 0;
    protected boolean gb = false;
    protected boolean jK = com.bytedance.sdk.openadsdk.Wm.gb.ax.gb;
    protected int cHk = com.bytedance.sdk.openadsdk.Wm.gb.ax.pFY;
    protected String Czi = com.bytedance.sdk.openadsdk.Wm.gb.ax.ax;
    protected int LQ = 0;
    private final List<fw> lK = new ArrayList();
    private final List<String> rpe = new ArrayList();
    private final List<FilterWord> ixo = new ArrayList();
    private final Xia OR = Xia.ax();
    public boolean Rct = false;
    private List<String> iwK = new ArrayList();
    private List<String> Lb = new ArrayList();
    private String Bn = "0";
    private String tR = "";
    private int sNp = 0;
    private int Ah = 2;
    private int sF = -1;
    private int Cp = 0;
    private int KY = 0;
    private int UZV = 1;
    private Is bWe = new Is();
    private int SJ = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private int PeT = 0;
    private int xw = 1;
    private int xz = 0;
    private int hZZ = 0;
    private int Bt = 0;
    private int BbD = 1;
    private int SMs = 1;
    private float EHN = 100.0f;
    private int GwD = 2;
    private int Aqy = 1;
    private int Iye = 0;
    private int lka = -1;
    private long GUg = -1;
    private int jiY = 0;
    private boolean sD = false;
    private int QU = 0;
    private int RU = 50;
    private int Rb = -1;
    private final pFY XZF = new pFY();
    private boolean hXt = false;
    private com.bytedance.sdk.openadsdk.Wm.gb.pFY OqW = null;
    protected int pn = -1;
    protected int kf = -1;
    private float SSB = -1.0f;

    public static class gb {
        private String Czi;
        private String Db;
        private String Is;
        private String LQ;
        private List<Integer> Ofk;
        private String Rct;
        private String ax;
        private String cHk;
        private String gb;
        private String gq;
        private String id;
        private String jK;
        private String pFY;
        private String pn;

        public static com.bytedance.sdk.component.adexpress.gb.ax.gq gb(gb gbVar, String str) {
            return com.bytedance.sdk.component.adexpress.gb.ax.gq.gb().gb(gbVar.gq()).pFY(gbVar.jK()).ax(gbVar.cHk()).gq(gbVar.Czi()).jK(gbVar.ax()).cHk(str);
        }

        public static com.bytedance.sdk.openadsdk.core.Is.Ofk.gb pFY(gb gbVar, String str) {
            return new com.bytedance.sdk.openadsdk.core.Is.Ofk.gb().gb(gbVar.gq()).pFY(gbVar.pn()).ax(gbVar.Db()).gq(gbVar.kf()).jK(str);
        }

        public String Czi() {
            return this.gq;
        }

        public String Db() {
            return this.Rct;
        }

        public String Is() {
            return this.LQ;
        }

        public String LQ() {
            return this.Is;
        }

        public String Ofk() {
            return this.jK;
        }

        public boolean Rct() {
            return !TextUtils.isEmpty(this.LQ) && this.LQ.equals(com.smartdigimkt.b0.a.k);
        }

        public String ax() {
            return this.cHk;
        }

        public String cHk() {
            return this.ax;
        }

        public String gq() {
            return this.gb;
        }

        public String id() {
            return this.Czi;
        }

        public String jK() {
            return this.pFY;
        }

        public void Czi(String str) {
            this.jK = str;
        }

        public void Db(String str) {
            this.pn = str;
        }

        public void Is(String str) {
            this.Rct = str;
        }

        public void LQ(String str) {
            this.LQ = str;
        }

        public void Ofk(String str) {
            this.Czi = str;
        }

        public void Rct(String str) {
            this.Db = str;
        }

        public void ax(String str) {
            this.gb = str;
        }

        public void cHk(String str) {
            this.gq = str;
        }

        public void gq(String str) {
            this.pFY = str;
        }

        public void id(String str) {
            this.Is = str;
        }

        public void jK(String str) {
            this.ax = str;
        }

        public String kf() {
            return this.pn;
        }

        public String pn() {
            return this.Db;
        }

        public String pFY() {
            return this.id;
        }

        public List<Integer> gb() {
            return this.Ofk;
        }

        public void pFY(String str) {
            this.cHk = str;
        }

        public void gb(List<Integer> list) {
            this.Ofk = list;
        }

        public void gb(String str) {
            this.id = str;
        }
    }

    public static boolean HMo(int i) {
        return i == 44 || i == 43 || i == 30 || i == 40 || i == 41 || i == 39;
    }

    private static long Ofk(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    private static double id(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public static String pFY(Context context, bwT bwt) {
        return null;
    }

    public eo BPf() {
        return this.Pi;
    }

    public void BY() {
        this.ZU = true;
    }

    public int Bn() {
        Czi czi = this.ts;
        if (czi == null) {
            return 2;
        }
        return czi.pFY();
    }

    public Ofk CJb() {
        return this.bv;
    }

    public int ChH() {
        if (lw()) {
            return 5;
        }
        return TTY() ? 4 : 1;
    }

    public JSONObject Cl() {
        JSONObject jSONObjectPp = pp();
        JSONObject jSONObjectZMn = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().ZMn(String.valueOf(ItR()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObjectPp);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put("did", 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put("request_id", "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", jSONObjectZMn);
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("MaterialMeta", "toJsonObjPlus", e.getMessage());
            return jSONObject;
        }
    }

    public long Czi() {
        return this.YM;
    }

    public int Db() {
        return this.LQ;
    }

    public String Dy() {
        JSONObject jSONObjectSSB;
        if (this.hgp == null && (jSONObjectSSB = SSB()) != null) {
            this.hgp = jSONObjectSSB.optString("cid", "");
        }
        return this.hgp;
    }

    public boolean ED() {
        return this.Rnz;
    }

    public String HzY() {
        return this.VA;
    }

    public boolean Is() {
        return this.ZMn;
    }

    public int LQ() {
        return this.bwT;
    }

    public int Lb() {
        return this.RU;
    }

    public boolean MW() {
        return this.Qj;
    }

    public com.bytedance.sdk.openadsdk.core.Is.Ofk.gb OR() {
        return this.gWb;
    }

    public boolean QLD() {
        if (this.lka <= 0) {
            this.lka = azh();
        }
        int i = this.lka;
        return (i == 7 || i == 8) && !jK(this) && jtD() != 21 && this.BY == 1;
    }

    public boolean Rct() {
        return this.Wm;
    }

    public int UF() {
        try {
            JSONObject jSONObjectSSB = SSB();
            if (jSONObjectSSB != null) {
                return jSONObjectSSB.optInt("rec_clk", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public String Wm() {
        return this.EIm;
    }

    public boolean Xia() {
        return this.TTY;
    }

    public String YM() {
        return this.XlP;
    }

    public String ZMn() {
        return this.czc;
    }

    public com.bytedance.sdk.openadsdk.core.model.gb ax() {
        return this.CJb;
    }

    public String bwT() {
        return this.wIH;
    }

    public String cHk() {
        Wm wmRct;
        com.bytedance.sdk.openadsdk.core.model.gb gbVarAx = ax();
        if (gbVarAx == null || (wmRct = gbVarAx.Rct()) == null) {
            return null;
        }
        return wmRct.Czi();
    }

    public long cP() {
        Czi czi = this.ts;
        if (czi == null) {
            return 0L;
        }
        return czi.ax();
    }

    public BPf eo() {
        return this.WTE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bwT.class == obj.getClass()) {
            bwT bwt = (bwT) obj;
            if (this.Bn.equals(bwt.yP()) && this.VsY.equals(bwt.Ii())) {
                return true;
            }
        }
        return false;
    }

    public boolean fw() {
        return (TextUtils.isEmpty(YM()) || TextUtils.isEmpty(ZMn())) ? false : true;
    }

    public int gb() {
        Czi cziTd = td();
        if (cziTd != null) {
            return cziTd.gb();
        }
        return -1;
    }

    public String gq() {
        int iQX = qX();
        return iQX != 1 ? iQX != 3 ? iQX != 5 ? iQX != 7 ? iQX != 8 ? "unknown" : "fullscreen_interstitial_ad" : "rewarded_video" : "embeded_ad" : "open_ad" : "banner_ad";
    }

    public boolean iwK() {
        return this.zAq;
    }

    public com.bytedance.sdk.openadsdk.core.Is.Ofk.gb ixo() {
        return this.Cl;
    }

    public boolean jK() {
        int iHMo = HMo();
        return ((iwK() && ixo.ax(this) && iHMo != 43 && iHMo != 44) || sF() != 2 || iHMo == 33 || iHMo == 5 || iHMo == 6 || iHMo == 19 || iHMo == 12) ? false : true;
    }

    public int jnv() {
        if (this.Rb < 0) {
            try {
                JSONObject jSONObjectSSB = SSB();
                if (jSONObjectSSB != null) {
                    this.Rb = jSONObjectSSB.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.Rb = 0;
                }
            } catch (Throwable unused) {
                this.Rb = 0;
            }
        }
        return this.Rb;
    }

    public boolean kf() {
        return this.fOT;
    }

    public boolean ksd() {
        return true;
    }

    public String lK() {
        return this.XBr;
    }

    public boolean lw() {
        List<Integer> listGb;
        return (PeT() == null || (listGb = PeT().gb()) == null || !listGb.contains(57)) ? false : true;
    }

    public void nU() {
        this.tEL = true;
    }

    public void oD() {
        this.Qj = true;
    }

    public boolean pn() {
        return this.lm;
    }

    public JSONObject pp() {
        JSONObject jSONObjectGq;
        JSONObject jSONObjectLQ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("raw_response_info", rRr());
            jSONObject.put("interaction_type", Kq());
            jSONObject.put("iv_skip_time", this.pn);
            jSONObject.put("rv_skip_time", this.kf);
            jSONObject.put(ax, Id());
            jSONObject.put("interaction_method", jtD());
            jSONObject.put("lp_click_type", HW());
            jSONObject.put("lp_click_interval", dJV());
            jSONObject.put("proportion_watching", Cp());
            jSONObject.put(pFY, bzC());
            jSONObject.put(gq, AHb());
            jSONObject.put("target_url", zC());
            jSONObject.put("app_log_url", Oft());
            jSONObject.put("settings_url", this.BPf);
            jSONObject.put("gecko_id", GUg());
            jSONObject.put(ShareConstants.MEDIA_EXTENSION, hgp());
            jSONObject.put(CreativeInfo.c, yP());
            jSONObject.put(ShareConstants.FEED_SOURCE_PARAM, Bt());
            jSONObject.put("app_name", rQe());
            jSONObject.put("screenshot", PQ());
            jSONObject.put("dislike_control", XBr());
            jSONObject.put("play_bar_show_time", osh());
            jSONObject.put("play_bar_style", gX());
            jSONObject.put("if_block_lp", TXb());
            jSONObject.put("cache_sort", Xr());
            jSONObject.put("if_sp_cache", ib());
            jSONObject.put("render_control", sF());
            jSONObject.put("mrc_report", this.f24972Ii);
            jSONObject.put("isMrcReportFinish", this.ZU);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(b.a.k, tR());
            jSONObject2.put("other", VsY());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("reward_name", sNp());
            jSONObject3.put("reward_amount", Ah());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(YM()) && !TextUtils.isEmpty(ZMn())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", YM());
                jSONObject4.put("adchoices_url", ZMn());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            fw fwVarSMs = SMs();
            if (fwVarSMs != null && !TextUtils.isEmpty(fwVarSMs.gb())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", fwVarSMs.gb());
                jSONObject5.put("height", fwVarSMs.ax());
                jSONObject5.put("width", fwVarSMs.pFY());
                jSONObject.put("icon", jSONObject5);
            }
            fw fwVarEHN = EHN();
            if (fwVarEHN != null && !TextUtils.isEmpty(fwVarEHN.gb())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", fwVarEHN.gb());
                jSONObject6.put("height", fwVarEHN.ax());
                jSONObject6.put("width", fwVarEHN.pFY());
                jSONObject.put("cover_image", jSONObject6);
            }
            JSONObject jSONObjectXlP = XlP();
            if (jSONObjectXlP != null) {
                jSONObject.put("session_params", jSONObjectXlP);
            }
            JSONObject jSONObjectCzc = czc();
            if (jSONObjectCzc != null) {
                jSONObject.put("dynamic_configs", jSONObjectCzc);
            }
            Is isJCb = JCb();
            if (isJCb != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", isJCb.gb);
                jSONObject7.put("click_upper_non_content_area", isJCb.pFY);
                jSONObject7.put("click_lower_content_area", isJCb.ax);
                jSONObject7.put("click_lower_non_content_area", isJCb.gq);
                jSONObject7.put("click_button_area", isJCb.jK);
                jSONObject7.put("click_video_area", isJCb.cHk);
                jSONObject.put(g.a.g, jSONObject7);
            }
            Ofk ofkCJb = CJb();
            if (ofkCJb != null) {
                jSONObject.put("arbitrage_interceptor_params", ofkCJb.Czi());
            }
            AdSlot adSlotMIe = MIe();
            if (adSlotMIe != null) {
                jSONObject.put("adslot", adSlotMIe.toJsonObj());
            }
            gb(this, jSONObject);
            List<String> listSS = sS();
            if (listSS != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = listSS.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("show_url", jSONArray);
            }
            List<String> listXRg = xRg();
            if (listXRg != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = listXRg.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray2);
            }
            List<String> listGwD = GwD();
            if (listGwD != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it3 = listGwD.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(it3.next());
                }
                jSONObject.put(a.r.f, jSONArray3);
            }
            jSONObject.put("phone_num", Qyb());
            jSONObject.put("title", Aqy());
            jSONObject.put("description", Iye());
            jSONObject.put("ext", Ii());
            jSONObject.put("image_mode", ZU());
            jSONObject.put("cover_click_area", KY());
            jSONObject.put("intercept_flag", eff());
            jSONObject.put("button_text", Joy());
            jSONObject.put("ad_logo", yF());
            jSONObject.put("video_adaptation", fOT());
            jSONObject.put("feed_video_opentype", Kj());
            jSONObject.put("orientation", Rnz());
            jSONObject.put(AdMobExtras.Keys.ASPECT_RATIO, wIH());
            pFY(this, jSONObject);
            Db dbFB = FB();
            if (dbFB != null) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("deeplink_url", dbFB.gb());
                jSONObject8.put("fallback_url", dbFB.pFY());
                jSONObject8.put("fallback_type", dbFB.ax());
                jSONObject.put("deep_link", jSONObject8);
            }
            jSONObject.put("is_web_jump_ip", this.LQ);
            rpe rpeVarRN = rN();
            if (rpeVarRN != null && (jSONObjectLQ = rpeVarRN.LQ()) != null) {
                jSONObject.put("oem", jSONObjectLQ);
            }
            lw lwVarTG = tG();
            if (lwVarTG != null && (jSONObjectGq = lwVarTG.gq()) != null) {
                jSONObject.put("multi_ad_scene", jSONObjectGq);
            }
            List<FilterWord> listLka = lka();
            if (listLka != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<FilterWord> it4 = listLka.iterator();
                while (it4.hasNext()) {
                    JSONObject jSONObjectPFY = pFY(it4.next());
                    if (jSONObjectPFY != null) {
                        jSONArray4.put(jSONObjectPFY);
                    }
                }
                jSONObject.put("filter_words", jSONArray4);
            }
            xQf().gb(jSONObject);
            jSONObject.put("count_down", LJu());
            jSONObject.put("expiration_time", vc());
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyXZF = XZF();
            if (pfyXZF != null) {
                jSONObject.put("video", pfyXZF.fw());
            }
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHXt = hXt();
            if (pfyHXt != null) {
                jSONObject.put("h265_video", pfyHXt.fw());
            }
            jSONObject.put("video_encode_type", mK());
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("if_send_click", xz());
            jSONObject.put("download_conf", jSONObject9);
            if (ZBj() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = ZBj().entrySet();
                if (!setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject10.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject10);
            }
            gb gbVarPeT = PeT();
            if (gbVarPeT != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("id", gbVarPeT.gq());
                jSONObject11.put("md5", gbVarPeT.jK());
                jSONObject11.put("url", gbVarPeT.cHk());
                jSONObject11.put("data", gbVarPeT.Czi());
                jSONObject11.put("diff_data", gbVarPeT.Ofk());
                jSONObject11.put("version", gbVarPeT.ax());
                jSONObject11.put("dynamic_creative", gbVarPeT.id());
                jSONObject11.put("engine_version", gbVarPeT.Is());
                jSONObject11.put("ugen_data", gbVarPeT.kf());
                jSONObject11.put("ugen_md5", gbVarPeT.pn());
                jSONObject11.put("ugen_url", gbVarPeT.Db());
                jSONObject.put("tpl_info", jSONObject11);
            }
            oD oDVar = this.cTe;
            if (oDVar != null) {
                jSONObject.put("tpl_info_v3", oDVar.Czi());
            }
            jSONObject.put("dynamic_creative", Irz());
            jSONObject.put("creative_extra", UZV());
            jSONObject.put("market_url", ts());
            jSONObject.put("auction_price", lm());
            jSONObject.put("ad_info", FR());
            jSONObject.put("is_package_open", gWb());
            jSONObject.put("playable_duration_time", cTe());
            jSONObject.put("playable_endcard_close_time", riD());
            jSONObject.put("endcard_close_time", sD());
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put("render_sequence", KiD());
            jSONObject12.put("backup_render_control", WM());
            jSONObject12.put("reserve_time", Re());
            jSONObject12.put("render_thread", cfo());
            jSONObject.put("render", jSONObject12);
            if (this.Pi == null) {
                eo eoVar = new eo();
                this.Pi = eoVar;
                eoVar.gb("");
                this.Pi.gb(10L);
                this.Pi.pFY(20L);
                this.Pi.ax(10L);
                this.Pi.gq(20L);
            }
            JSONObject jSONObject13 = new JSONObject();
            jSONObject13.put("onlylp_loading_maxtime", this.Pi.gb());
            jSONObject13.put("straight_lp_showtime", this.Pi.pFY());
            jSONObject13.put("onlyagg_loading_maxtime", this.Pi.ax());
            jSONObject13.put("straight_agg_showtime", this.Pi.gq());
            jSONObject13.put("loading_text", this.Pi.jK());
            BPf bPf = this.WTE;
            if (bPf != null) {
                jSONObject13 = bPf.gb(jSONObject13);
            }
            jSONObject.put("interaction_method_params", jSONObject13);
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("splash_clickarea", Bn());
            jSONObject14.put("splash_layout_id", ChH());
            jSONObject14.put("load_wait_time", cP());
            Czi czi = this.ts;
            jSONObject14.put("skip_time", czi != null ? czi.gb() : 0);
            jSONObject.put("splash_control", jSONObject14);
            if (TTY()) {
                jSONObject.put("dsp_html", this.Ebt);
            }
            if (QU()) {
                jSONObject.put("vast_json", this.Oft.LQ());
            }
            jSONObject.put("dsp_material_type", dk());
            jSONObject.put("deep_link_appname", this.QLD);
            jSONObject.put("landing_page_download_clicktype", this.td);
            kf kfVar = this.ZBj;
            if (kfVar != null) {
                jSONObject.put("dsp_style", kfVar.ax());
            }
            jSONObject.put("identificationOverlayContent", this.EIm);
            if (this.Cl != null) {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put("endcard", this.Cl.gb(this.gWb));
                jSONObject.put("ugen", jSONObject15);
            }
            jSONObject.put("preload_h5_type", pst());
            jSONObject.put("hasReportShow", this.TTY);
            jSONObject.put("endcard_creative", this.VA);
            jSONObject.put("image_stay", this.BY);
            jSONObject.put("ad_label", this.XZF.cHk());
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("enable", this.jK);
            jSONObject16.put("wait_time", this.cHk);
            jSONObject16.put("label", this.Czi);
            jSONObject.put("ev", jSONObject16);
            jSONObject.put("ad_label", this.XZF.cHk());
            if (this.ml != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("width", this.ml.getWidth());
                jSONObject17.put("height", this.ml.getHeight());
                jSONObject.put("banner", jSONObject17);
            }
            if (!TextUtils.isEmpty(this.wIH)) {
                jSONObject.put("gdid_encrypted", this.wIH);
            }
            jK jKVar = this.fw;
            if (jKVar != null) {
                jSONObject.put("ad_tracks", jKVar.pFY());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int pst() {
        return this.QU;
    }

    public boolean rpe() {
        return this.pp;
    }

    public Czi td() {
        return this.ts;
    }

    public boolean vA() {
        return this.tEL;
    }

    public void we() {
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy = this.Kj;
        if (pfy == null || TextUtils.isEmpty(pfy.Rct())) {
            return;
        }
        try {
            if (!this.Kj.Rct().contains("style_id")) {
                this.pp = false;
            } else {
                this.pp = true;
                this.XBr = Uri.parse(this.Kj.Rct()).getQueryParameters("style_id").get(0);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax(th.getMessage(), new Object[0]);
        }
    }

    public ixo xQf() {
        return this.yP;
    }

    public static boolean Czi(bwT bwt) {
        Object obj;
        if (bwt == null) {
            return false;
        }
        try {
            Map<String, Object> mapZBj = bwt.ZBj();
            if (mapZBj == null || (obj = mapZBj.get(TTAdConstant.SDK_BIDDING_TYPE)) == null) {
                return false;
            }
            return 2 == Integer.parseInt(obj.toString());
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public static boolean ax(bwT bwt) {
        return (bwt == null || bwt.hZZ() == null || bwt.hZZ().gq() != 7 || ixo.Czi(bwt)) ? false : true;
    }

    public int AHb() {
        return this.cfo;
    }

    public int ALz() {
        return this.cHk;
    }

    public int Ah() {
        return this.sNp;
    }

    public String Aqy() {
        return this.Dy;
    }

    public void BPf(int i) {
        this.Irz = i;
    }

    public boolean BbD() {
        return this.VRV == 1;
    }

    public void Bn(int i) {
        this.Ofk = i;
    }

    public String Bt() {
        return this.HMo;
    }

    public gq BuU() {
        gq gqVarPn;
        jK jKVar = this.fw;
        if (jKVar != null) {
            gqVarPn = jKVar.ax();
        } else {
            com.bytedance.sdk.openadsdk.core.Rct.gb gbVar = this.Oft;
            gqVarPn = gbVar != null ? gbVar.pn() : null;
        }
        if (gqVarPn != null) {
            gqVarPn.gb(this);
        }
        return gqVarPn;
    }

    public void CJb(int i) {
        this.SJ = i;
    }

    public int Cp() {
        return this.sF;
    }

    public boolean DND() {
        BPf bPf;
        if (this.yw == null || (bPf = this.WTE) == null) {
            return false;
        }
        return bPf.gb(!TextUtils.isEmpty(r0.getBidAdm()));
    }

    public void Db(String str) {
        this.zC = str;
    }

    public void ED(int i) {
        this.Id = i;
    }

    public fw EHN() {
        return this.vA;
    }

    public String Ebt() {
        return this.BPf;
    }

    public Db FB() {
        return this.cP;
    }

    public String FR() {
        return this.zC;
    }

    public String GUg() {
        return this.bzC;
    }

    public long GZH() {
        return this.Db;
    }

    public List<String> GwD() {
        return this.rpe;
    }

    public int HMo() {
        return this.oD;
    }

    public boolean HSF() {
        return this.Re == 1;
    }

    public int HW() {
        return this.Ofk;
    }

    public boolean Hb() {
        return this.hXt;
    }

    public void HzY(int i) {
        this.gX = i;
    }

    public int Id() {
        return this.VRV;
    }

    public String Ii() {
        return this.VsY;
    }

    public Xia IrV() {
        return this.OR;
    }

    public JSONObject Irz() {
        return this.riD;
    }

    public void Is(String str) {
        this.VA = str;
    }

    public String Iye() {
        return this.HzY;
    }

    public Is JCb() {
        return this.bWe;
    }

    public String Joy() {
        if (!TextUtils.isEmpty(this.jnv)) {
            return this.jnv;
        }
        Context contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        int iKq = Kq();
        if (iKq != 2 && iKq != 3) {
            if (iKq == 4) {
                return contextGb != null ? com.bytedance.sdk.component.utils.bwT.gb(contextGb, "tt_video_download_apk") : this.jnv;
            }
            if (iKq != 8) {
                return this.jnv;
            }
        }
        return contextGb != null ? com.bytedance.sdk.component.utils.bwT.gb(contextGb, "tt_video_mobile_go_detail") : this.jnv;
    }

    public int KY() {
        return this.wQM;
    }

    public int KiD() {
        return this.KY;
    }

    public int Kj() {
        return this.Bt;
    }

    public int Kq() {
        return this.pst;
    }

    public int LJu() {
        return this.FR;
    }

    public void LQ(String str) {
        this.EIm = str;
    }

    public void Lb(int i) {
        this.LJu = Math.max(0, i);
    }

    public long Lu() {
        if (this.GUg < 0) {
            JSONObject jSONObjectSSB = SSB();
            if (jSONObjectSSB != null) {
                this.GUg = jSONObjectSSB.optLong(CreativeInfo.c, 0L);
            } else {
                this.GUg = 0L;
            }
        }
        return this.GUg;
    }

    public AdSlot MIe() {
        return this.yw;
    }

    public void MW(int i) {
        this.Cp = i;
    }

    public void OR(int i) {
        this.xQf = i;
    }

    public String Ofk() {
        return this.eo;
    }

    public String Oft() {
        return this.jtD;
    }

    public jK OhY() {
        return this.fw;
    }

    public boolean OqW() {
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy = this.Kj;
        return pfy == null || pfy.BPf() != 1;
    }

    public boolean PQ() {
        return this.JCb;
    }

    public gb PeT() {
        return this.osh;
    }

    public String Pi() {
        return this.jnv;
    }

    public boolean QU() {
        int i = this.jiY;
        return (i == 1 || i == 3) && tEL() != null;
    }

    public String Qyb() {
        return this.Xia;
    }

    public int RU() {
        JSONObject jSONObject = this.pqc;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public boolean Rb() {
        return this.f24972Ii == 1;
    }

    public void Rct(String str) {
        this.tR = str;
    }

    public int Re() {
        return this.LJu;
    }

    public int Rnz() {
        if (this.SMs != 2) {
            this.SMs = 1;
        }
        return this.SMs;
    }

    public OR Rs() {
        return this.mK;
    }

    public int RuP() {
        int i = this.pn;
        return i >= 0 ? i : com.bytedance.sdk.openadsdk.core.ZMn.gq().fw(String.valueOf(ItR()));
    }

    public boolean SC() {
        return this.sD;
    }

    public int SJ() {
        return this.MIe;
    }

    public fw SMs() {
        return this.nU;
    }

    public JSONObject SSB() {
        if (this.ib == null) {
            try {
                if (!TextUtils.isEmpty(this.VsY)) {
                    this.ib = PangleNetworkBridge.jsonObjectInit(this.VsY);
                }
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.CJb.ax("MaterialMeta", e.getMessage());
            }
        }
        return this.ib;
    }

    public List<bwT> Sks() {
        return this.CJb.gq();
    }

    public boolean TTY() {
        return this.jiY == 2;
    }

    public int TXb() {
        return this.xz;
    }

    public String UZV() {
        return this.Xr;
    }

    public int Uu() {
        return this.kf;
    }

    public ZMn VA() {
        return this.FB;
    }

    public boolean VRV() {
        return this.ZU;
    }

    public int VsY() {
        return this.Aqy;
    }

    public int WM() {
        return this.UZV;
    }

    public String WTE() {
        return this.QLD;
    }

    public int Wa() {
        return this.Iye;
    }

    public void Wm(int i) {
        this.MIe = i;
    }

    public boolean WwF() {
        return this.Rct;
    }

    public int XBr() {
        return this.Cp;
    }

    public com.bykv.vk.openvk.gb.gb.gb.ax.pFY XZF() {
        return this.WM;
    }

    public void Xia(int i) {
        this.xRg = i;
    }

    public JSONObject XlP() {
        return this.rQe;
    }

    public int Xr() {
        return this.BbD;
    }

    public int XuB() {
        return this.td;
    }

    public void YM(int i) {
        this.hZZ = i;
    }

    public Map<String, Object> ZBj() {
        return this.eff;
    }

    public com.bytedance.sdk.component.id.pFY.gb ZLy() {
        com.bytedance.sdk.component.id.pFY.gb gbVar = new com.bytedance.sdk.component.id.pFY.gb();
        gbVar.gb(this.MIe);
        gbVar.pFY(this.Bn);
        gbVar.gb(Ii());
        return gbVar;
    }

    public void ZMn(int i) {
        this.xw = i;
    }

    public int ZU() {
        return this.xQf;
    }

    public PAGBannerSize aN() {
        return this.ml;
    }

    public int azh() {
        if (this.lka < 0) {
            JSONObject jSONObjectSSB = SSB();
            if (jSONObjectSSB != null) {
                this.lka = jSONObjectSSB.optInt("ad_slot_type", 0);
            } else {
                this.lka = 0;
            }
        }
        return this.lka;
    }

    public kf bv() {
        return this.ZBj;
    }

    public void bwT(int i) {
        this.wQM = i;
    }

    public int bzC() {
        return this.Re;
    }

    public void cP(int i) {
        this.pn = i;
    }

    public int cTe() {
        int i = this.Qyb;
        if (i > 0) {
            return i;
        }
        return 20;
    }

    public void ce() {
        this.OR.jK();
        cHk(false);
    }

    public int cfo() {
        return this.PQ;
    }

    public JSONObject czc() {
        return this.Kq;
    }

    public long dJV() {
        return this.id;
    }

    public int dk() {
        return this.jiY;
    }

    public int eff() {
        return this.Irz;
    }

    public void eo(int i) {
        this.BbD = i;
    }

    public int fOT() {
        return this.hZZ;
    }

    public void fw(int i) {
        this.PeT = i;
    }

    public String fx() {
        JSONObject jSONObjectSSB;
        String strOptString = this.vc;
        if (TextUtils.isEmpty(strOptString) && (jSONObjectSSB = SSB()) != null) {
            strOptString = jSONObjectSSB.optString("req_id", "");
            MW(strOptString);
        }
        return strOptString == null ? "" : strOptString;
    }

    public int gWb() {
        return this.lbW;
    }

    public com.bykv.vk.openvk.gb.gb.gb.ax.pFY hXt() {
        return this.KiD;
    }

    public com.bykv.vk.openvk.gb.gb.gb.ax.pFY hZZ() {
        return this.Kj;
    }

    public JSONObject hgp() {
        return this.pqc;
    }

    public com.bytedance.sdk.openadsdk.Wm.gb.pFY iQs() {
        return this.OqW;
    }

    public int ib() {
        return this.Id;
    }

    public String id() {
        return this.ED;
    }

    public void iwK(int i) {
        this.f24972Ii = i;
    }

    public void ixo(int i) {
        this.cfo = i;
    }

    public boolean jiY() {
        if (this.lK.isEmpty()) {
            return false;
        }
        if (this.xQf == 4 && this.lK.size() < 3) {
            return false;
        }
        Iterator<fw> it = this.lK.iterator();
        while (it.hasNext()) {
            if (!it.next().jK()) {
                return false;
            }
        }
        return true;
    }

    public int jtD() {
        return this.MW;
    }

    public int kVA() {
        Map<String, Object> map = this.eff;
        if (map == null) {
            return 0;
        }
        try {
            Object obj = map.get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null) {
                return Integer.parseInt(obj.toString());
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public String ke() {
        return this.Czi;
    }

    public void kf(int i) {
        this.UZV = i;
    }

    public void lK(int i) {
        this.pst = i;
    }

    public List<fw> lbW() {
        return this.lK;
    }

    public boolean le() {
        int i = this.MW;
        return i == 44 || i == 43;
    }

    public List<FilterWord> lka() {
        return this.ixo;
    }

    public String lm() {
        return this.HSF;
    }

    public int mK() {
        return this.Joy;
    }

    public int ml() {
        return this.gX;
    }

    public void nU(int i) {
        this.lbW = i;
    }

    public void oD(int i) {
        this.SMs = i;
    }

    public int osh() {
        return this.SJ;
    }

    public int pFY() {
        return this.lw;
    }

    public void pn(int i) {
        this.KY = i;
    }

    public cHk pqc() {
        return this.ChH;
    }

    public void pst(int i) {
        this.FR = i;
    }

    public int qX() {
        return this.lka;
    }

    public boolean qa() {
        return this.jK;
    }

    public rpe rN() {
        return this.ZLy;
    }

    public String rQe() {
        return this.we;
    }

    public String rRr() {
        return this.XuB;
    }

    public boolean rgv() {
        lw lwVar = this.Wa;
        return lwVar != null && lwVar.gb() == 1;
    }

    public int riD() {
        return this.sS;
    }

    public void rpe(int i) {
        this.Re = i;
    }

    public int sD() {
        return this.xRg;
    }

    public int sF() {
        int i = this.oD;
        if (i == 5 || i == 6 || i == 33) {
            return 1;
        }
        if (uSv()) {
            return 2;
        }
        return this.Ah;
    }

    public String sNp() {
        return this.tR;
    }

    public List<String> sS() {
        return this.iwK;
    }

    public com.bytedance.sdk.openadsdk.core.Rct.gb tEL() {
        return this.Oft;
    }

    public lw tG() {
        return this.Wa;
    }

    public float tQ() {
        float f = this.SSB;
        if (f > 0.0f) {
            return f;
        }
        oD oDVar = this.cTe;
        if (oDVar != null) {
            String strGq = oDVar.gq();
            if (TextUtils.isEmpty(strGq)) {
                strGq = com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb("adv3", this.cTe.gb(), this.cTe.pFY());
            }
            if (strGq != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = PangleNetworkBridge.jsonObjectInit(strGq).optJSONObject("body");
                    if (jSONObjectOptJSONObject != null) {
                        float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("ratio");
                        this.SSB = fOptDouble;
                        return fOptDouble;
                    }
                } catch (JSONException unused) {
                }
            }
        }
        this.SSB = 0.0f;
        return 0.0f;
    }

    public int tR() {
        return this.GwD;
    }

    public void td(int i) {
        this.jiY = i;
    }

    public String ts() {
        return this.eE;
    }

    public void vA(int i) {
        this.Qyb = i;
    }

    public long vc() {
        return this.TXb;
    }

    public float wIH() {
        if (this.EHN <= 0.0f) {
            this.EHN = 100.0f;
        }
        return (this.EHN * 1000.0f) / 1000.0f;
    }

    public pFY wIL() {
        return this.XZF;
    }

    public boolean wQM() {
        return this.xz == 1;
    }

    public boolean xLV() {
        return this.gb;
    }

    public void xQf(int i) {
        this.kf = i;
    }

    public List<String> xRg() {
        return this.Lb;
    }

    public oD xw() {
        return this.cTe;
    }

    public int xz() {
        pn pnVar = this.AHb;
        if (pnVar == null) {
            return 0;
        }
        return pnVar.gb();
    }

    public int yF() {
        return this.xw;
    }

    public String yP() {
        return this.Bn;
    }

    public boolean yw() {
        gb gbVar = this.osh;
        if (gbVar != null) {
            return !TextUtils.isEmpty(gbVar.Is());
        }
        int i = this.KY;
        return i == 9 || i == 10;
    }

    public String zAq() {
        return this.Ebt;
    }

    public String zC() {
        return this.UF;
    }

    public boolean zDC() {
        return this.OR.gb > 0;
    }

    public int zU() {
        int i = this.kf;
        return i >= 0 ? i : com.bytedance.sdk.openadsdk.core.ZMn.gq().id(String.valueOf(ItR()));
    }

    public boolean zy() {
        int i = this.oD;
        return (i == 2 || i == 1) && 3 == this.pst;
    }

    public bwT() {
        com.bytedance.sdk.openadsdk.core.model.gb gbVar = new com.bytedance.sdk.openadsdk.core.model.gb();
        this.CJb = gbVar;
        gbVar.gb(this);
    }

    private com.bytedance.sdk.openadsdk.core.Is.Ofk.gb HV() {
        oD oDVarXw = xw();
        if (oDVarXw == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.Is.Ofk.gb().gb(oDVarXw.gb()).pFY(oDVarXw.pFY()).ax(oDVarXw.ax()).gq(oDVarXw.gq()).jK(ItR() + "_v3");
    }

    private String UF(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return com.bytedance.sdk.component.utils.YM.gb(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("MaterialMeta", "generate icon key error", th.getMessage());
            return null;
        }
    }

    private com.bytedance.sdk.openadsdk.core.Is.Ofk.gb aL() {
        gb gbVarPeT = PeT();
        if (gbVarPeT == null) {
            return null;
        }
        return gb.pFY(gbVarPeT, String.valueOf(ItR()));
    }

    public static JSONObject ax(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(str);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("MaterialMeta", e.getMessage());
            return null;
        }
    }

    public static boolean pFY(bwT bwt) {
        return (gb(bwt) || ax(bwt)) ? false : true;
    }

    public void BPf(String str) {
        this.Xia = str;
    }

    public boolean BQT() {
        if (azh() == 7) {
            return true;
        }
        return false;
    }

    public void CJb(String str) {
        this.Dy = str;
    }

    public void ChH(int i) {
        if (i < 0 || i > 30) {
            i = 6;
        }
        this.cHk = i;
    }

    public void Db(int i) {
        this.Bt = i;
    }

    public void ED(String str) {
        this.jnv = str;
    }

    public boolean EIm() {
        if (QU() || XBr() != 1) {
            return false;
        }
        return true;
    }

    public double GNs() {
        return id(SSB());
    }

    public boolean GV() {
        if (azh() == 1) {
            return true;
        }
        return false;
    }

    public void Is(int i) {
        this.Ah = i;
    }

    public int ItR() {
        JSONObject jSONObjectSSB = SSB();
        if (jSONObjectSSB == null) {
            return 0;
        }
        return jSONObjectSSB.optInt("rit", 0);
    }

    public void LQ(int i) {
        this.sF = i;
    }

    public void MW(String str) {
        this.vc = str;
    }

    public void OR(String str) {
        this.Ebt = str;
    }

    public void Ofk(String str) {
        this.czc = str;
    }

    public boolean OlL() {
        kf kfVar;
        if (!QU() || zDC() || (kfVar = this.ZBj) == null || kfVar.gb() != 1) {
            return false;
        }
        return true;
    }

    public boolean Qj() {
        if (!QU() && this.fw == null) {
            return false;
        }
        return true;
    }

    public void Rct(int i) {
        this.xz = i;
    }

    public boolean UL() {
        if (azh() == 5) {
            return true;
        }
        return false;
    }

    public void Wm(String str) {
        this.jtD = str;
    }

    public void YM(String str) {
        this.HMo = str;
    }

    public String YsS() {
        cHk chkPqc = pqc();
        if (chkPqc != null && !TextUtils.isEmpty(chkPqc.gb())) {
            return chkPqc.gb();
        }
        return null;
    }

    public void ZMn(String str) {
        this.we = str;
    }

    public boolean bWe() {
        if (KY() != 100 && this.oD != 20) {
            return false;
        }
        return true;
    }

    public void bwT(String str) {
        this.Bn = str;
    }

    public boolean dr() {
        if (azh() == 8) {
            return true;
        }
        return false;
    }

    public com.bytedance.sdk.component.adexpress.gb.ax.gq eE() {
        gb gbVarPeT = PeT();
        if (gbVarPeT == null) {
            return null;
        }
        return gb.gb(gbVarPeT, String.valueOf(ItR()));
    }

    public void eo(String str) {
        this.HzY = str;
    }

    public void fw(String str) {
        this.UF = str;
    }

    public int gX() {
        if (QU()) {
            return 5;
        }
        if (wIH() == 100.0f && sF() != 2) {
            return this.PeT;
        }
        return 0;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        if (gbVar != null) {
            this.CJb = gbVar;
        }
    }

    public void id(String str) {
        this.wIH = str;
    }

    public void ixo(String str) {
        this.eE = str;
    }

    public void kf(String str) {
        this.Xr = str;
    }

    public void lK(String str) {
        this.VsY = str;
    }

    public void nU(String str) {
        this.XuB = str;
    }

    public String oD(String str) {
        JSONObject jSONObjectSSB = SSB();
        return jSONObjectSSB != null ? jSONObjectSSB.optString("rit", str) : str;
    }

    public void pn(String str) {
        this.HSF = str;
    }

    public void pst(String str) {
        this.QLD = str;
    }

    public int qam() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.gb gbVarAx = ax();
        if (gbVarAx != null && gbVarAx.Rct() != null) {
            return gbVarAx.Rct().id();
        }
        if (MIe() != null) {
            strValueOf = MIe().getCodeId();
        } else {
            int iItR = ItR();
            if (iItR != 0) {
                strValueOf = String.valueOf(iItR);
            } else {
                strValueOf = null;
            }
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.ZMn.gq().LQ(strValueOf);
        }
        return 30;
    }

    public boolean rc() {
        if (azh() != 3 && azh() != 4) {
            return false;
        }
        return true;
    }

    public void rpe(String str) {
        this.bzC = str;
    }

    public int sj() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.gb gbVarAx = ax();
        if (gbVarAx != null && gbVarAx.Rct() != null) {
            return gbVarAx.Rct().id();
        }
        if (MIe() != null) {
            strValueOf = MIe().getCodeId();
        } else {
            int iItR = ItR();
            if (iItR != 0) {
                strValueOf = String.valueOf(iItR);
            } else {
                strValueOf = null;
            }
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.ZMn.gq().fw(strValueOf);
        }
        return 5;
    }

    public boolean uSv() {
        if (MIe() == null || MIe().getDurationSlotType() != 8 || !TTY()) {
            return false;
        }
        return true;
    }

    public void vA(String str) {
        if (TextUtils.isEmpty(str)) {
            this.Czi = com.bytedance.sdk.openadsdk.Wm.gb.ax.ax;
        } else {
            this.Czi = str;
        }
    }

    public void wQh() {
        if (!TextUtils.isEmpty(lm())) {
            pn("0");
        }
        Map<String, Object> mapZBj = ZBj();
        if (mapZBj != null && mapZBj.containsKey("price")) {
            mapZBj.put("price", "0");
        }
    }

    public static boolean cHk(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        int iZU = bwt.ZU();
        return iZU == 5 || iZU == 15 || iZU == 50;
    }

    public static boolean jK(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        int iZU = bwt.ZU();
        return bwt.QU() || iZU == 5 || iZU == 15 || iZU == 50;
    }

    public static double pFY(String str) {
        return id(ax(str));
    }

    public void Db(boolean z) {
        this.hXt = z;
    }

    public void Is(boolean z) {
        this.sD = z;
    }

    public void LQ(boolean z) {
        this.Rct = z;
    }

    public void Ofk(boolean z) {
        this.zAq = z;
    }

    public void Rct(boolean z) {
        this.gb = z;
    }

    public void gb(int i) {
        this.lw = i;
    }

    public void id(int i) {
        this.sNp = i;
    }

    public void lw(int i) {
        this.VRV = i;
    }

    public void pn(boolean z) {
        this.jK = z;
    }

    public void Dy(int i) {
        this.PQ = i;
    }

    public void Ofk(int i) {
        this.oD = i;
    }

    public void cHk(String str) {
        this.ED = str;
    }

    public void gb(long j) {
        this.YM = j;
    }

    public void id(boolean z) {
        this.JCb = z;
    }

    public void lw(String str) {
        this.BPf = str;
    }

    public static boolean gb(bwT bwt, boolean z, boolean z2, boolean z3, boolean z4) {
        if (gb(bwt) || z4 || bwt == null || bwt.hZZ() == null || TextUtils.isEmpty(bwt.hZZ().Rct())) {
            return false;
        }
        return ax(bwt) ? z3 : (bwt.hZZ() == null || bwt.hZZ().gb() != 1) ? z : z2;
    }

    public void Czi(String str) {
        this.XlP = str;
    }

    public void QLD(int i) {
        this.Joy = i;
    }

    public void UF(int i) {
        this.sS = i;
    }

    public void ax(int i) {
        this.LQ = i;
    }

    public void cHk(boolean z) {
        this.Rnz = z;
    }

    public void jK(String str) {
        this.eo = str;
    }

    public void pFY(int i) {
        this.bwT = i;
    }

    public void Czi(boolean z) {
        this.TTY = z;
    }

    public void ax(boolean z) {
        this.lm = z;
    }

    public void cHk(int i) {
        this.BY = i;
    }

    public void jK(boolean z) {
        this.yF = z;
    }

    public void jnv(int i) {
        this.Iye = i;
    }

    public void pFY(boolean z) {
        this.Wm = z;
    }

    public static boolean gq(bwT bwt) {
        return (bwt == null || bwt.hZZ() == null || bwt.hZZ().gb() != 1) ? false : true;
    }

    public void Czi(int i) {
        gb(i, -1);
    }

    public void ax(fw fwVar) {
        this.lK.add(fwVar);
    }

    public void cHk(JSONObject jSONObject) {
        this.pqc = jSONObject;
    }

    public void jK(int i) {
        this.RU = i;
    }

    public void pFY(com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gbVar) {
        this.gWb = gbVar;
        com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb(gbVar, "endcard");
    }

    public void we(int i) {
        this.td = i;
    }

    public void Czi(JSONObject jSONObject) {
        this.XZF.gb(jSONObject);
    }

    public void ax(JSONObject jSONObject) {
        this.rQe = jSONObject;
    }

    public void jK(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.pst = 4;
        this.Bn = jSONObject.optString("id");
        this.HMo = jSONObject.optString(ShareConstants.FEED_SOURCE_PARAM);
        cHk chk = new cHk();
        this.ChH = chk;
        chk.ax(jSONObject.optString("pkg_name"));
        this.ChH.pFY(jSONObject.optString("name"));
        this.ChH.gb(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    public static boolean gb(bwT bwt) {
        return (bwt == null || bwt.hZZ() == null || bwt.hZZ().gq() != 1) ? false : true;
    }

    public static int gq(String str) {
        return gb(ax(str));
    }

    public void ax(com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy) {
        this.KiD = pfy;
    }

    public void pFY(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.GwD = 2;
        } else {
            this.GwD = (int) d;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.Db.gb.pFY gb(String str, bwT bwt) {
        bwt.jnv(0);
        int iAzh = bwt.azh();
        int i = 3;
        if (iAzh == 3) {
            i = 4;
        } else if (iAzh == 7) {
            i = 1;
        } else if (iAzh == 8) {
            i = 2;
        }
        com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfy = new com.bytedance.sdk.openadsdk.core.Db.gb.pFY(str, bwt.XZF(), bwt.hXt(), bwt.Wa(), bwt.mK(), i);
        pfy.gb(com.bytedance.sdk.openadsdk.eo.gb.gb("video_error_conf", 0));
        return pfy;
    }

    public void ax(long j) {
        this.Db = j;
    }

    public void gq(boolean z) {
        this.fOT = z;
    }

    public void gq(int i) {
        this.QU = i;
    }

    public void pFY(JSONObject jSONObject) {
        this.riD = jSONObject;
    }

    public void gq(JSONObject jSONObject) {
        this.Kq = jSONObject;
    }

    public void pFY(fw fwVar) {
        this.vA = fwVar;
    }

    public void gq(long j) {
        this.id = j;
    }

    public void pFY(long j) {
        this.TXb = j;
    }

    public static long gb(String str) {
        return Ofk(ax(str));
    }

    private JSONObject pFY(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(pFY(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static int gb(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static String gb(Context context, bwT bwt) {
        if (context == null || bwt == null || !((bwt.azh() == 8 || bwt.azh() == 7) && bwt.bWe())) {
            return null;
        }
        String strPFY = pFY(context, bwt);
        if (TextUtils.isEmpty(strPFY) || com.bytedance.sdk.openadsdk.core.act.gb.gb() != 1) {
            return null;
        }
        return strPFY;
    }

    public void gb(boolean z) {
        this.ZMn = z;
    }

    public void gb(Ofk ofk) {
        this.bv = ofk;
    }

    public void gb(eo eoVar) {
        this.Pi = eoVar;
    }

    public void gb(BPf bPf) {
        this.WTE = bPf;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gbVar) {
        this.Cl = gbVar;
        com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb(gbVar, "endcard");
    }

    public void pFY(com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy) {
        this.WM = pfy;
    }

    public static void pFY(bwT bwt, JSONObject jSONObject) throws JSONException {
        cHk chkPqc = bwt.pqc();
        if (chkPqc != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("app_name", chkPqc.pFY());
            jSONObject2.put("package_name", chkPqc.ax());
            jSONObject2.put(DownloadModel.DOWNLOAD_URL, chkPqc.gb());
            jSONObject2.put("score", chkPqc.gq());
            jSONObject2.put("comment_num", chkPqc.jK());
            jSONObject2.put("app_size", chkPqc.cHk());
            jSONObject2.put("app_category", chkPqc.Czi());
            jSONObject.put("app", jSONObject2);
        }
    }

    public void gb(Czi czi) {
        this.ts = czi;
    }

    public void gb(ixo ixoVar) {
        this.yP = ixoVar;
    }

    public void gb(int i, int i2) {
        this.MW = i;
        this.oD = i;
        if (this.yw == null) {
            this.oD = 0;
            return;
        }
        if (i2 <= 0) {
            i2 = azh();
        }
        if (this.yw.getDurationSlotType() != 3 && i2 != 3) {
            if (this.yw.getDurationSlotType() != 7 && this.yw.getDurationSlotType() != 8 && i2 != 7 && i2 != 8) {
                if (!this.zAq && ixo.pFY(this)) {
                    this.oD = 4;
                    return;
                }
                if (this.MW == 4 && !ixo.pFY(this)) {
                    this.oD = 0;
                }
                int i3 = this.MW;
                if (i3 == 41) {
                    this.oD = 41;
                    return;
                }
                if (i >= 5) {
                    this.oD = 0;
                    return;
                }
                if (i3 == 2 && Kq() != 3) {
                    this.oD = 0;
                    return;
                } else {
                    if (i == 0 || (i == 1 && Kq() != 3)) {
                        this.oD = 0;
                        return;
                    }
                    return;
                }
            }
            if (!this.zAq) {
                if (ixo.ax(this)) {
                    this.oD = 12;
                    return;
                } else if (ixo.pFY(this)) {
                    this.oD = 9;
                    return;
                }
            }
            if (this.MW == 5 && !CJb.gq(this)) {
                this.oD = 7;
            }
            if (this.MW == 6 && !CJb.pFY(this)) {
                this.oD = 7;
            }
            if (this.MW == 8 && KY() != 100) {
                this.oD = 7;
            }
            if (this.MW == 19 && TextUtils.isEmpty(this.UF)) {
                this.oD = 7;
            }
            if (this.MW == 20 && TextUtils.isEmpty(this.UF)) {
                this.oD = 7;
            }
            if (this.MW == 38 && !CJb.ax(this)) {
                this.oD = 7;
            }
            if (i < 5) {
                this.oD = 7;
                return;
            }
            return;
        }
        this.oD = 14;
    }

    public void gb(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.Aqy = 1;
        } else {
            this.Aqy = (int) d;
        }
    }

    public void gb(Is is) {
        this.bWe = is;
    }

    public void gb(AdSlot adSlot) {
        this.yw = adSlot;
    }

    public void gb(gb gbVar) {
        this.osh = gbVar;
        com.bytedance.sdk.component.adexpress.gb.ax.gq gqVarEE = eE();
        if (gqVarEE != null && !yw()) {
            com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gb(gqVarEE);
        }
        if (gbVar == null || TextUtils.isEmpty(gbVar.Db())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb(aL(), "ad");
    }

    public void gb(oD oDVar) {
        this.cTe = oDVar;
        if (oDVar == null || TextUtils.isEmpty(oDVar.ax())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb(HV(), "adv3");
    }

    public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy) {
        this.Kj = pfy;
    }

    public void gb(pn pnVar) {
        this.AHb = pnVar;
    }

    public void gb(fw fwVar) {
        gb(fwVar, Is);
        String strUF = UF(fwVar.gb());
        if (!TextUtils.isEmpty(strUF)) {
            fwVar.pFY(strUF);
        }
        this.nU = fwVar;
    }

    private void gb(fw fwVar, int i) {
        if (fwVar != null) {
            try {
                if (TextUtils.isEmpty(fwVar.gb())) {
                    return;
                }
                if (fwVar.pFY() == 0 && fwVar.ax() == 0) {
                    fwVar.gb(i);
                    fwVar.pFY(i);
                    return;
                }
                if (fwVar.pFY() == 0) {
                    if (fwVar.ax() > i) {
                        fwVar.pFY(i);
                        fwVar.gb(i);
                        return;
                    } else {
                        fwVar.gb(fwVar.ax());
                        return;
                    }
                }
                if (fwVar.ax() == 0) {
                    if (fwVar.pFY() > i) {
                        fwVar.pFY(i);
                        fwVar.gb(i);
                        return;
                    } else {
                        fwVar.pFY(fwVar.pFY());
                        return;
                    }
                }
                if (fwVar.pFY() > fwVar.ax()) {
                    if (fwVar.pFY() > i) {
                        fwVar.pFY((int) (i / (fwVar.pFY() / fwVar.ax())));
                        fwVar.gb(i);
                        return;
                    }
                    return;
                }
                if (fwVar.ax() > i) {
                    fwVar.gb((int) (i * (fwVar.pFY() / fwVar.ax())));
                    fwVar.pFY(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void gb(cHk chk) {
        this.ChH = chk;
    }

    public void gb(Db db) {
        this.cP = db;
    }

    public void gb(FilterWord filterWord) {
        this.ixo.add(filterWord);
    }

    public void gb(Map<String, Object> map) {
        this.eff = map;
    }

    public void gb(float f) {
        this.EHN = f;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Rct.gb gbVar) {
        this.Oft = gbVar;
    }

    public void gb(ZMn zMn) {
        this.FB = zMn;
    }

    public void gb(kf kfVar) {
        this.ZBj = kfVar;
    }

    public void gb(rpe rpeVar) {
        this.ZLy = rpeVar;
    }

    public void gb(PAGBannerSize pAGBannerSize) {
        this.ml = pAGBannerSize;
    }

    public void gb(lw lwVar) {
        this.Wa = lwVar;
    }

    public void gb(com.bytedance.sdk.openadsdk.Wm.gb.pFY pfy) {
        this.OqW = pfy;
    }

    public void gb(OR or) {
        this.mK = or;
    }

    public void gb(jK jKVar) {
        this.fw = jKVar;
    }

    public static void gb(bwT bwt, JSONObject jSONObject) throws JSONException {
        List<fw> listLbW = bwt.lbW();
        if (listLbW != null) {
            JSONArray jSONArray = new JSONArray();
            for (fw fwVar : listLbW) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", fwVar.gb());
                jSONObject2.put("height", fwVar.ax());
                jSONObject2.put("width", fwVar.pFY());
                jSONObject2.put("image_preview", fwVar.cHk());
                jSONObject2.put("image_key", fwVar.Czi());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("image", jSONArray);
        }
    }
}
