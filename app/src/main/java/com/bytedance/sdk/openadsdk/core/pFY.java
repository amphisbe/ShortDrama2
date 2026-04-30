package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.Rct.gb.pFY;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY {
    private static com.bytedance.sdk.openadsdk.core.Is.Ofk.gb ax(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gbVar = new com.bytedance.sdk.openadsdk.core.Is.Ofk.gb();
        gbVar.gb(jSONObject.optString("id"));
        gbVar.pFY(jSONObject.optString("md5"));
        gbVar.ax(jSONObject.optString("url"));
        return gbVar;
    }

    private static boolean gb(int i) {
        return i == 2 || i == 3 || i == 8;
    }

    private static com.bytedance.sdk.openadsdk.core.model.Czi gq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("splash_clickarea", 2);
        int iOptInt2 = jSONObject.optInt("splash_layout_id", 1);
        long jOptLong = jSONObject.optLong("load_wait_time", 0L);
        long j = jOptLong >= 0 ? jOptLong : 0L;
        int iOptInt3 = jSONObject.optInt("skip_time", -1);
        com.bytedance.sdk.openadsdk.core.model.Czi czi = new com.bytedance.sdk.openadsdk.core.model.Czi();
        czi.pFY(iOptInt);
        czi.ax(iOptInt2);
        czi.gb(j);
        czi.gb(iOptInt3);
        return czi;
    }

    private static FilterWord jK(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    FilterWord filterWordJK = jK(jSONArrayOptJSONArray.optJSONObject(i));
                    if (filterWordJK != null && filterWordJK.isValid()) {
                        filterWord.addOption(filterWordJK);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static AdSlot pFY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int iOptInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String strOptString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setNativeAdType(iOptInt5).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(strOptString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    public static class gb {
        public String gb;
        public int pFY;

        public gb(String str, int i) {
            this.gb = str;
            this.pFY = i;
        }
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.eo Czi(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.eo eoVar = new com.bytedance.sdk.openadsdk.core.model.eo();
        if (jSONObject == null) {
            eoVar.gb(10L);
            eoVar.pFY(20L);
            eoVar.ax(10L);
            eoVar.gq(20L);
            eoVar.gb("");
            return eoVar;
        }
        eoVar.gb(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        eoVar.pFY(jSONObject.optLong("straight_lp_showtime", 20L));
        eoVar.ax(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        eoVar.gq(jSONObject.optLong("straight_agg_showtime", 20L));
        eoVar.gb(jSONObject.optString("loading_text", ""));
        return eoVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.Db Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.Db db = new com.bytedance.sdk.openadsdk.core.model.Db();
        db.gb(jSONObject.optString("deeplink_url"));
        db.pFY(jSONObject.optString("fallback_url"));
        db.gb(jSONObject.optInt("fallback_type"));
        return db;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.pn LQ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.pn pnVar = new com.bytedance.sdk.openadsdk.core.model.pn();
        pnVar.gb(jSONObject.optInt("if_send_click", 0));
        return pnVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.BPf Ofk(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.BPf bPf = new com.bytedance.sdk.openadsdk.core.model.BPf();
        if (jSONObject == null) {
            bPf.gq(5);
            bPf.jK(30);
            bPf.cHk(70);
            bPf.Czi(1);
            bPf.Ofk(com.bytedance.sdk.openadsdk.core.model.BPf.gb);
            bPf.ax(0);
            bPf.pFY(0);
            bPf.gb(3);
            return bPf;
        }
        bPf.gq(jSONObject.optInt("ceiling_time", 5));
        bPf.jK(jSONObject.optInt("ceiling_ratio", 30));
        bPf.cHk(jSONObject.optInt("expand_ratio", 70));
        bPf.Czi(jSONObject.optInt("back_type", 1));
        bPf.Ofk(jSONObject.optInt("boc_return_type", com.bytedance.sdk.openadsdk.core.model.BPf.gb));
        bPf.ax(jSONObject.optInt("pre_render_status", 0));
        bPf.pFY(jSONObject.optInt("pre_render_use_gecko", 0));
        bPf.gb(jSONObject.optInt("pre_render_add_type", 3));
        return bPf;
    }

    private static Map<String, Object> Rct(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.cHk cHk(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.cHk chk = new com.bytedance.sdk.openadsdk.core.model.cHk();
        chk.pFY(jSONObject.optString("app_name"));
        chk.ax(jSONObject.optString("package_name"));
        chk.gb(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        chk.gb(jSONObject.optDouble("score", -1.0d));
        chk.gb(jSONObject.optInt("comment_num", -1));
        chk.pFY(jSONObject.optInt("app_size", 0));
        chk.gq(jSONObject.optString("app_category"));
        return chk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [android.util.Pair<com.bytedance.sdk.openadsdk.core.model.gb, java.util.ArrayList<java.lang.Integer>>] */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.gb, ArrayList<Integer>> gb(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.lK lKVar) {
        ?? r17;
        com.bytedance.sdk.openadsdk.core.model.bwT bwt;
        com.bytedance.sdk.openadsdk.core.model.bwT bwt2;
        com.bytedance.sdk.openadsdk.core.model.bwT bwt3 = null;
        bwt3 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.gb gbVar = new com.bytedance.sdk.openadsdk.core.model.gb();
            gbVar.gb(jSONObject.optString("request_id"));
            gbVar.gb(jSONObject.optInt("ret"));
            gbVar.pFY(jSONObject.optInt("multi_ad_style", 0));
            gbVar.pFY(jSONObject.optString("message"));
            String strOptString = jSONObject.optString("gdid_encrypted");
            gbVar.gb(com.bytedance.sdk.openadsdk.core.model.ED.gb(jSONObject.optJSONObject("loop_config")));
            String strOptString2 = jSONObject.optString("auction_price");
            if (gbVar.ax() != 0) {
                return null;
            }
            gbVar.gb(com.bytedance.sdk.openadsdk.core.model.Wm.gb(jSONObject.optString("multi_ad_config")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                jSONArrayOptJSONArray.length();
                int i = 0;
                ?? arrayList2 = gbVar.LQ() ? new ArrayList() : null;
                while (i < jSONArrayOptJSONArray.length()) {
                    com.bytedance.sdk.openadsdk.core.model.bwT bwtGb = gb(jSONArrayOptJSONArray.optJSONObject(i), adSlot, lKVar, gbVar, i);
                    ?? r9 = arrayList2;
                    if (!gbVar.LQ()) {
                        r9 = bwt3;
                    }
                    int iGb = gb(bwtGb);
                    if (iGb != 200) {
                        if (bwtGb != null) {
                            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwtGb, iwK.ax(bwtGb.qX()), iGb);
                        } else {
                            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt3, "", iGb);
                        }
                        arrayList.add(Integer.valueOf(iGb));
                        if (r9 == 0 || bwtGb == null) {
                            bwt2 = bwt3;
                        } else {
                            bwt = bwt3;
                            try {
                                r9.add(new gb(bwtGb.Dy(), iGb));
                                bwt2 = bwt;
                            } catch (Throwable th) {
                                th = th;
                                r17 = bwt;
                            }
                        }
                        if (bwtGb != null && (bwtGb.HMo() == 39 || bwtGb.HMo() == 41)) {
                            gbVar.pFY(0);
                        }
                        jSONArrayOptJSONArray.remove(i);
                        i--;
                    } else {
                        bwt2 = bwt3;
                        bwtGb.pn(strOptString2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            bwtGb.id(strOptString);
                        }
                        gbVar.gb(bwtGb);
                    }
                    i++;
                    bwt3 = bwt2;
                    arrayList2 = r9;
                }
                bwt = bwt3;
                List<com.bytedance.sdk.openadsdk.core.model.bwT> listGq = gbVar.gq();
                gb(listGq, gbVar);
                if (listGq != null) {
                    if (gbVar.LQ() && listGq.size() == 1) {
                        gbVar.pFY(0);
                        listGq.get(0).Ofk(false);
                    }
                    int size = listGq.size();
                    jSONObject.put("creatives", jSONArrayOptJSONArray);
                    for (int i2 = 0; i2 < size; i2++) {
                        com.bytedance.sdk.openadsdk.core.model.bwT bwt4 = listGq.get(i2);
                        if (bwt4 != null) {
                            bwt4.nU(jSONObject.toString());
                        }
                    }
                }
                if (arrayList2 != 0 && !arrayList2.isEmpty()) {
                    gb((ArrayList<gb>) arrayList2);
                }
            } else {
                bwt = null;
            }
            return new Pair<>(gbVar, arrayList);
        } catch (Throwable th2) {
            th = th2;
            r17 = bwt3;
        }
        com.bytedance.sdk.component.utils.CJb.ax("TTAD.AdInfoFactory", th.getMessage());
        return r17;
    }

    private static com.bytedance.sdk.openadsdk.core.model.Ofk id(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.Ofk ofk = new com.bytedance.sdk.openadsdk.core.model.Ofk();
        if (jSONObject == null) {
            ofk.ax(0);
            ofk.gq(0);
            ofk.pFY(new ArrayList());
            ofk.jK(0);
            ofk.gb(new ArrayList());
            ofk.pFY(0);
            ofk.gb(0);
            return ofk;
        }
        ofk.ax(jSONObject.optInt("interceptor_x", 0));
        ofk.gq(jSONObject.optInt("interceptor_y", 0));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
            }
        }
        ofk.pFY(arrayList);
        ofk.jK(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
            }
        }
        ofk.gb(arrayList2);
        ofk.pFY(jSONObject.optInt("boc_index", 0));
        ofk.gb(jSONObject.optInt("is_act", 0));
        return ofk;
    }

    private static int ax(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        int iGb;
        String strAx = iwK.ax(bwt.qX());
        if (bwt.dk() == 0) {
            iGb = gb(bwt.FB());
            if (iGb != 200) {
                com.bytedance.sdk.openadsdk.gq.ax.ax(bwt, strAx, iGb);
                return iGb;
            }
        } else {
            iGb = 200;
        }
        int iKq = bwt.Kq();
        if (iKq != 2 && iKq != 3) {
            if (iKq == 4) {
                int iGb2 = gb(bwt.pqc());
                if (iGb2 != 200) {
                    com.bytedance.sdk.openadsdk.gq.ax.ax(bwt, strAx, iGb2);
                }
                return iGb2;
            }
            if (iKq != 8) {
                return iGb;
            }
        }
        if (!gq(bwt) || !TextUtils.isEmpty(bwt.zC())) {
            return iGb;
        }
        com.bytedance.sdk.openadsdk.gq.ax.ax(bwt, strAx, TTAdConstant.LANDING_PAGE_TYPE_CODE);
        return TTAdConstant.LANDING_PAGE_TYPE_CODE;
    }

    private static boolean gq(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        return (bwt.QU() || bwt.TTY()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int pFY(com.bytedance.sdk.openadsdk.core.model.bwT r8) {
        /*
            int r0 = r8.qX()
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.iwK.ax(r0)
            int r1 = r8.dk()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != 0) goto L1c
            com.bytedance.sdk.openadsdk.core.model.Db r1 = r8.FB()
            int r1 = gb(r1)
            com.bytedance.sdk.openadsdk.gq.ax.ax(r8, r0, r1)
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r3 = r8.Kq()
            r4 = 2
            r5 = 406(0x196, float:5.69E-43)
            r6 = 417(0x1a1, float:5.84E-43)
            r7 = 407(0x197, float:5.7E-43)
            if (r3 == r4) goto L79
            r4 = 3
            if (r3 == r4) goto L79
            r4 = 4
            if (r3 == r4) goto L35
            r4 = 8
            if (r3 == r4) goto L79
            goto L8d
        L35:
            com.bytedance.sdk.openadsdk.core.model.cHk r3 = r8.pqc()
            if (r3 != 0) goto L40
            com.bytedance.sdk.openadsdk.gq.ax.ax(r8, r0, r7)
            r1 = r7
            goto L8d
        L40:
            java.lang.String r4 = r3.ax()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            java.lang.String r4 = r3.gb()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            com.bytedance.sdk.openadsdk.gq.ax.ax(r8, r0, r6)
            r1 = r6
            goto L8d
        L59:
            java.lang.String r4 = r3.ax()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L69
            r1 = 416(0x1a0, float:5.83E-43)
            com.bytedance.sdk.openadsdk.gq.ax.ax(r8, r0, r1)
            goto L8d
        L69:
            java.lang.String r3 = r3.gb()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            r1 = 408(0x198, float:5.72E-43)
            com.bytedance.sdk.openadsdk.gq.ax.ax(r8, r0, r1)
            goto L8d
        L79:
            boolean r3 = gq(r8)
            if (r3 == 0) goto L8d
            java.lang.String r3 = r8.zC()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            com.bytedance.sdk.openadsdk.gq.ax.ax(r8, r0, r5)
            r1 = r5
        L8d:
            if (r1 == r6) goto L9a
            if (r1 == r7) goto L9a
            if (r1 != r5) goto L94
            goto L9a
        L94:
            if (r1 == r2) goto L99
            com.bytedance.sdk.openadsdk.gq.ax.pFY(r8, r0, r1)
        L99:
            return r2
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.pFY.pFY(com.bytedance.sdk.openadsdk.core.model.bwT):int");
    }

    private static void gb(List<com.bytedance.sdk.openadsdk.core.model.bwT> list, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = list.get(0);
        if (!gbVar.LQ() || bwt == null || !bwt.le() || iwK.pst() == 0) {
            return;
        }
        gbVar.pFY(0);
        bwt.Ofk(false);
    }

    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.bwT gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return gb(jSONObject, null, null, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0698 A[PHI: r0
  0x0698: PHI (r0v84 int) = (r0v83 int), (r0v132 int) binds: [B:168:0x0684, B:173:0x0695] A[DONT_GENERATE, DONT_INLINE]] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.openadsdk.core.model.bwT gb(org.json.JSONObject r17, com.bytedance.sdk.openadsdk.AdSlot r18, com.bytedance.sdk.openadsdk.core.model.lK r19, com.bytedance.sdk.openadsdk.core.model.gb r20, int r21) {
        /*
            Method dump skipped, instruction units count: 2059
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.pFY.gb(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.lK, com.bytedance.sdk.openadsdk.core.model.gb, int):com.bytedance.sdk.openadsdk.core.model.bwT");
    }

    private static void gb(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("iv_skip_time", -1);
            int iOptInt2 = jSONObject.optInt("rv_skip_time", -1);
            if (iOptInt != -1) {
                bwt.cP(iOptInt);
            }
            if (iOptInt2 != -1) {
                bwt.xQf(iOptInt2);
            }
        }
    }

    private static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, -1);
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.Rct.gb, pFY.gb> gb(String str, int i, int i2) {
        int iAx;
        int iJK;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i2 == 1 || i2 == 5) {
            iAx = 0;
            iJK = 0;
        } else {
            iAx = Lb.ax(ZMn.gb());
            iJK = Lb.jK(ZMn.gb());
            if (i == 2) {
                iJK = iAx;
                iAx = iJK;
            }
        }
        com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK(ZMn.gb(), iAx, iJK);
        return new Pair<>(jKVar.gb(str, (File) null, new ArrayList()), jKVar.cHk);
    }

    private static void gb(com.bytedance.sdk.openadsdk.core.Rct.gb gbVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        gbVar.gb(bwt);
        if (!gb(bwt.Kq())) {
            bwt.lK(2);
        }
        bwt.Is(1);
        bwt.gb(gbVar);
        if (!TextUtils.isEmpty(gbVar.gq())) {
            bwt.CJb(gbVar.gq());
        }
        if (!TextUtils.isEmpty(gbVar.jK())) {
            bwt.eo(gbVar.jK());
        }
        bwt.fw(gbVar.cHk());
        bwt.gb((com.bytedance.sdk.openadsdk.core.model.cHk) null);
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
        if (pfyHZZ == null) {
            pfyHZZ = new com.bykv.vk.openvk.gb.gb.gb.ax.pFY();
        }
        pfyHZZ.ax(gbVar.Czi());
        pfyHZZ.gb(gbVar.Ofk());
        pfyHZZ.cHk((String) null);
        pfyHZZ.pFY((String) null);
        pfyHZZ.gq((String) null);
        bwt.gb(pfyHZZ);
        if (gbVar.pFY() != null && !TextUtils.isEmpty(gbVar.pFY().jK())) {
            com.bytedance.sdk.openadsdk.core.model.fw fwVar = new com.bytedance.sdk.openadsdk.core.model.fw();
            fwVar.gb(gbVar.pFY().jK());
            fwVar.gb(gbVar.pFY().pFY());
            fwVar.pFY(gbVar.pFY().ax());
            bwt.gb(fwVar);
            return;
        }
        if (bwt.SMs() == null) {
            com.bytedance.sdk.openadsdk.core.model.fw fwVar2 = new com.bytedance.sdk.openadsdk.core.model.fw();
            fwVar2.gb("https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/static/images/2023620white.jpeg");
            fwVar2.gb(98);
            fwVar2.pFY(98);
            bwt.gb(fwVar2);
        }
    }

    @Nullable
    private static com.bykv.vk.openvk.gb.gb.gb.ax.pFY gb(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.bwT bwt, boolean z) {
        int iOptInt;
        if (jSONObject == null) {
            return null;
        }
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy = new com.bykv.vk.openvk.gb.gb.gb.ax.pFY();
        pfy.pFY(jSONObject.optInt("cover_height"));
        pfy.ax(jSONObject.optInt("cover_width"));
        pfy.gb(jSONObject.optString("resolution"));
        pfy.gb(jSONObject.optLong("size"));
        double dOptDouble = jSONObject.optDouble("video_duration", 0.0d);
        pfy.gb(dOptDouble);
        int i = 1;
        int iOptInt2 = jSONObject.optInt("replay_time", 1);
        if (dOptDouble <= 15.0d && bwt.sF() != 1 && com.bytedance.sdk.openadsdk.core.model.bwT.jK(bwt)) {
            i = iOptInt2;
        }
        pfy.LQ(i);
        pfy.pFY(jSONObject.optString("cover_url"));
        pfy.ax(jSONObject.optString("video_url"));
        pfy.gq(jSONObject.optString("endcard"));
        pfy.jK(jSONObject.optString("playable_download_url"));
        pfy.cHk(jSONObject.optString("file_hash"));
        pfy.Ofk(jSONObject.optInt("if_playable_loading_show", 0));
        pfy.id(jSONObject.optInt("remove_loading_page_type", 0));
        pfy.gb(jSONObject.optInt("fallback_endcard_judge", 0));
        pfy.jK(jSONObject.optInt("video_preload_size", 307200));
        pfy.cHk(jSONObject.optInt("reward_video_cached_type", 0));
        pfy.Czi(jSONObject.optInt("execute_cached_type", 0));
        if (z) {
            iOptInt = jSONObject.optInt("endcard_render", 0);
        } else {
            iOptInt = jSONObject.optInt("endcard_render", -1);
        }
        pfy.gq(iOptInt);
        return pfy;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int gb(com.bytedance.sdk.openadsdk.core.model.bwT r5) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            r1 = 0
            if (r5 != 0) goto Lb
            java.lang.String r5 = ""
            com.bytedance.sdk.openadsdk.gq.ax.ax(r1, r5, r0)
            return r0
        Lb:
            int r2 = r5.qX()
            java.lang.String r2 = com.bytedance.sdk.openadsdk.utils.iwK.ax(r2)
            java.lang.String r3 = r5.yP()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Lbd
            java.lang.String r3 = r5.yP()
            int r3 = r3.length()
            r4 = 1
            if (r3 > r4) goto L2a
            goto Lbd
        L2a:
            boolean r3 = r5.TTY()
            if (r3 == 0) goto L64
            int r3 = r5.qX()
            if (r3 >= 0) goto L47
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.MIe()
            if (r3 == 0) goto L44
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.MIe()
            r3.getDurationSlotType()
            goto L47
        L44:
            r5.azh()
        L47:
            boolean r3 = r5.uSv()
            if (r3 == 0) goto L4f
            java.lang.String r2 = "fullscreen_interstitial_ad"
        L4f:
            java.lang.String r3 = r5.zAq()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L5f
            java.lang.String r3 = "load_html_fail"
            com.bytedance.sdk.openadsdk.gq.ax.pFY(r5, r2, r3, r1)
            return r0
        L5f:
            java.lang.String r0 = "load_html_success"
            com.bytedance.sdk.openadsdk.gq.ax.pFY(r5, r2, r0, r1)
        L64:
            int r0 = r5.dk()
            if (r0 != 0) goto La9
            int r0 = r5.ZU()
            r1 = 2
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto L9b
            r1 = 3
            if (r0 == r1) goto L9b
            r1 = 4
            if (r0 == r1) goto L9b
            r1 = 5
            if (r0 == r1) goto L89
            r1 = 15
            if (r0 == r1) goto L89
            r1 = 16
            if (r0 == r1) goto L9b
            r1 = 50
            if (r0 == r1) goto L89
            goto La9
        L89:
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY r0 = r5.hZZ()
            boolean r1 = r5.QU()
            int r0 = gb(r0, r1)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.gq.ax.ax(r5, r2, r0)
            return r0
        L9b:
            java.util.List r0 = r5.lbW()
            int r0 = gb(r0)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.gq.ax.ax(r5, r2, r0)
            return r0
        La9:
            com.bytedance.sdk.openadsdk.core.settings.cHk r0 = com.bytedance.sdk.openadsdk.core.settings.Db.Bt()
            boolean r0 = r0.ib()
            if (r0 == 0) goto Lb8
            int r5 = ax(r5)
            return r5
        Lb8:
            int r5 = pFY(r5)
            return r5
        Lbd:
            r0 = 402(0x192, float:5.63E-43)
            com.bytedance.sdk.openadsdk.gq.ax.ax(r5, r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.pFY.gb(com.bytedance.sdk.openadsdk.core.model.bwT):int");
    }

    private static int gb(com.bytedance.sdk.openadsdk.core.model.Db db) {
        if (db == null) {
            return 200;
        }
        if (TextUtils.isEmpty(db.gb())) {
            return 403;
        }
        if (TextUtils.isEmpty(db.pFY())) {
            return 404;
        }
        if (db.ax() == 1 || db.ax() == 2) {
            return 200;
        }
        return TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE;
    }

    private static int gb(com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy, boolean z) {
        if (pfy == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(pfy.Is())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z || !TextUtils.isEmpty(pfy.LQ())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    private static int gb(com.bytedance.sdk.openadsdk.core.model.cHk chk) {
        return chk == null ? TTAdConstant.DOWNLOAD_APP_INFO_CODE : TextUtils.isEmpty(chk.gb()) ? TTAdConstant.DOWNLOAD_URL_CODE : TextUtils.isEmpty(chk.ax()) ? 416 : 200;
    }

    private static int gb(List<com.bytedance.sdk.openadsdk.core.model.fw> list) {
        if (list == null) {
            return TTAdConstant.IMAGE_LIST_CODE;
        }
        if (list.size() <= 0) {
            return TTAdConstant.IMAGE_LIST_SIZE_CODE;
        }
        for (com.bytedance.sdk.openadsdk.core.model.fw fwVar : list) {
            if (fwVar == null) {
                return 411;
            }
            if (TextUtils.isEmpty(fwVar.gb())) {
                return 412;
            }
        }
        return 200;
    }

    private static void gb(final ArrayList<gb> arrayList) {
        com.bytedance.sdk.openadsdk.kf.ax.gb("multiple_ads_parsing_error", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.pFY.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            @Nullable
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                for (gb gbVar : arrayList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cid", gbVar.gb);
                    jSONObject2.put("error_msg", gbVar.pFY);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("multiple_ads_parsing_error").pFY(jSONObject.toString());
            }
        });
    }
}
