package com.bytedance.sdk.openadsdk.mediation.gq.LQ;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.OR;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.gb.ax.gq;
import com.bytedance.sdk.openadsdk.mediation.gb.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.LQ;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.id;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.pFY;
import com.bytedance.sdk.openadsdk.mediation.pFY.ax;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb {
    private static volatile gb gb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0338gb {
        void gb(LQ lq);

        void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar);
    }

    public static int gb(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
        }
        return 4;
    }

    private JSONObject pFY() {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().bwT())) {
            return null;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().bwT());
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject ax() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", pFY.gq().jK());
            jSONObject.put("name", pFY.gq().cHk());
            gb(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject pFY(ax axVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            int iIxo = axVar.ixo();
            jSONObject.put("id", axVar.kf());
            jSONObject.put("adtype", iIxo);
            jSONObject.put("pos", gb(iIxo));
            gb(jSONObject, "accepted_size", axVar.fw(), axVar.BPf());
            jSONObject.put("is_support_dpl", axVar.CJb());
            int iEo = axVar.eo();
            int i = 1;
            if (iEo <= 0) {
                iEo = 1;
            }
            if (iEo > 3) {
                iEo = 3;
            }
            if (iIxo != 7 && iIxo != 8) {
                i = iEo;
            }
            jSONObject.put("ad_count", i);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Context context, ax axVar, kf kfVar, Map<String, Object> map, PAGMRtbCallback pAGMRtbCallback) {
        if (axVar != null && kfVar != null) {
            com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(context, kfVar, map, pAGMRtbCallback);
        } else {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("serverBiddingRequest", "adSlot is null or waterFallConfig is null can not get server bidding token");
            pAGMRtbCallback.onFailure(new PAGMErrorModel(70004, "adSlot is null or waterFallConfig is null can not get server bidding token"));
        }
    }

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PAGMAdapter pAGMAdapterGb = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(str);
            if (pAGMAdapterGb == null) {
                return null;
            }
            return pAGMAdapterGb.getSDKVersionInfo();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_SDK_Init", "GDT SDK initialization failed ... e =" + th.toString());
            return null;
        }
    }

    public void gb(Map<String, jK> map, Context context, final ax axVar, List<kf> list, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar, int i, boolean z, final id idVar, final InterfaceC0338gb interfaceC0338gb) {
        if (list != null && list.size() != 0) {
            String strGb = gb(map, context, axVar, list, list2, jKVar, i, z);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("serverBiddingRequest", "serverBiddingRequest-encryptBody=".concat(String.valueOf(strGb)));
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK jKVarPFY = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().gq().pFY();
            jKVarPFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.ax.ax());
            String strPFY = pFY.gq().pFY();
            if (!TextUtils.isEmpty(strPFY)) {
                jKVarPFY.gb("X-Tt-Env", strPFY);
                jKVarPFY.gb("x-use-ppe", "1");
            }
            jKVarPFY.gb("User-Agent", com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb);
            jKVarPFY.pFY(strGb);
            idVar.gb();
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            final long jPst = jKVar != null ? jKVar.pst() : 10000L;
            final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    if (atomicInteger.compareAndSet(0, 1)) {
                        idVar.pFY();
                        gb.this.gb(interfaceC0338gb, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(44407, "server bidding business timeout"), idVar);
                    }
                }
            };
            gq.gq().postDelayed(runnable, jPst);
            jKVarPFY.gb(new com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.2
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:103:0x032c  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x01e7  */
                /* JADX WARN: Type inference failed for: r2v10 */
                /* JADX WARN: Type inference failed for: r2v2 */
                /* JADX WARN: Type inference failed for: r2v4 */
                /* JADX WARN: Type inference failed for: r2v9 */
                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY r20, com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax r21) {
                    /*
                        Method dump skipped, instruction units count: 856
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.AnonymousClass2.gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY, com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax):void");
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, IOException iOException) {
                    String string;
                    int i2;
                    String string2;
                    atomicInteger.compareAndSet(0, 2);
                    gq.gq().removeCallbacks(runnable);
                    idVar.pFY();
                    if (iOException instanceof SocketTimeoutException) {
                        string2 = iOException.toString();
                        i2 = 44405;
                    } else {
                        if (iOException != null) {
                            string = iOException.toString();
                        } else {
                            string = "No network";
                        }
                        String str = string;
                        i2 = 44404;
                        string2 = str;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - idVar.ax();
                    if (atomicInteger.get() == 1) {
                        cHk.gb(axVar, jElapsedRealtime, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(i2, string2), false, true, jPst);
                        return;
                    }
                    cHk.gb(axVar, jElapsedRealtime, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(i2, string2), false, false, jPst);
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("ServerBiddingHelper", "Server Bidding Request onError...errorCode=".concat(String.valueOf(i2)));
                    InterfaceC0338gb interfaceC0338gb2 = interfaceC0338gb;
                    if (interfaceC0338gb2 != null) {
                        gb.this.gb(interfaceC0338gb2, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(i2, string2), idVar);
                    }
                }
            });
            return;
        }
        gb(interfaceC0338gb, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(-1, "list is zero"), idVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final InterfaceC0338gb interfaceC0338gb, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, id idVar) {
        idVar.gq();
        gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0338gb interfaceC0338gb2 = interfaceC0338gb;
                if (interfaceC0338gb2 != null) {
                    interfaceC0338gb2.gb(gbVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final InterfaceC0338gb interfaceC0338gb, id idVar, final LQ lq) {
        idVar.gq();
        gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.4
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0338gb interfaceC0338gb2 = interfaceC0338gb;
                if (interfaceC0338gb2 != null) {
                    interfaceC0338gb2.gb(lq);
                }
            }
        });
    }

    private JSONObject gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private String gb(Map<String, jK> map, Context context, ax axVar, List<kf> list, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar, int i, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarAx;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("msdk_session_id", com.bytedance.sdk.openadsdk.mediation.Ofk.gb.ax);
            jSONObject.putOpt("request_id", axVar.Xia());
            jSONObject.putOpt("sdk_version", com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.pFY());
            jSONObject.putOpt("waterfall_id", Long.valueOf(jKVar.fw()));
            jSONObject.putOpt("waterfall_version", jKVar.bwT());
            jSONObject.putOpt("req_bidding_type", 2);
            jSONObject.putOpt("segment_id", Integer.valueOf(jKVar.BPf()));
            jSONObject.putOpt("segment_version", jKVar.CJb());
            jSONObject.putOpt("transparent_params", axVar.MW());
            jSONObject.putOpt("muid", com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().oD());
            jSONObject.putOpt("union_uuid", com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().MW());
            jSONObject.putOpt("union_uuid_source", com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().nU());
            if (axVar.gb() != null) {
                jSONObject.putOpt("scenario_id", axVar.gb());
            }
            Object objPFY = pFY();
            if (objPFY != null) {
                jSONObject.putOpt("app_abtest", objPFY);
            }
            Object objGb = gb(jKVar.UF());
            if (objGb != null) {
                jSONObject.putOpt("waterfall_abtest", objGb);
            }
            jSONObject.putOpt("grouping_params", com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.ax());
            Object objGq = com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.gq();
            if (objGq != null) {
                jSONObject.putOpt("user_defined_grouping_params", objGq);
            }
            JSONArray jSONArray = new JSONArray();
            Map<String, Object> map2 = new HashMap<>();
            map2.put(com.bytedance.sdk.openadsdk.mediation.gb.gb.gb, axVar);
            map2.put(com.bytedance.sdk.openadsdk.mediation.gb.gb.gq, jKVar.UF());
            CountDownLatch countDownLatch = new CountDownLatch(list.size());
            gb(context, list, axVar, map2, z, jSONArray, countDownLatch);
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("ServerBiddingHelper", "Server Bidding, errorMessage: " + e.getMessage());
            }
            jSONObject.putOpt("bidders", jSONArray);
            jSONObject.putOpt("bid_request", gb(axVar));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("primerit_req_type", i);
            jSONObject2.put("req_type", axVar.Lb());
            jSONObject2.put("ad_type", axVar.ixo());
            jSONObject2.putOpt("waterfall_extra", axVar.oD());
            if (axVar.nU() == 2 && list.size() > 0) {
                jSONObject2.put("if_test", axVar.nU());
                jSONObject2.put("expect_winner", list.get(0).pn());
            }
            Map<String, Object> mapGb = axVar.Db().gb();
            int[] iArr = null;
            if (mapGb != null) {
                try {
                    iArr = (int[]) mapGb.get("pangle_vid");
                } catch (Throwable unused) {
                }
            }
            if (iArr != null && iArr.length > 0) {
                String strGb = com.bytedance.sdk.openadsdk.mediation.Is.kf.gb(iArr);
                if (!TextUtils.isEmpty(strGb)) {
                    jSONObject2.put("external_vid", strGb);
                }
            }
            jSONObject.putOpt("bid_request_ext", jSONObject2);
            JSONArray jSONArray2 = new JSONArray();
            if (!Wm.gb(list2)) {
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 : list2) {
                    if (axVar2 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        String strBPf = axVar2.BPf();
                        jSONObject3.put("name", strBPf);
                        if (axVar2.wQM()) {
                            gbVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gq(strBPf);
                        } else {
                            gbVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ax(strBPf);
                        }
                        if (gbVarAx != null) {
                            jSONObject3.putOpt("app_id", gbVarAx.gb());
                        }
                        jSONObject3.put("slot_id", axVar2.lw());
                        jSONObject3.put("req_bidding_type", axVar2.QLD());
                        jSONObject3.put("level_tag", axVar2.pn());
                        jSONObject3.put("load_sort", axVar2.td());
                        jSONObject3.put("show_sort", axVar2.we());
                        jSONObject3.put("exchange_rate", axVar2.fw());
                        if (!TextUtils.isEmpty(axVar2.sNp())) {
                            jSONObject3.put("req_id", axVar2.sNp());
                        }
                        jSONObject3.put("cpm", String.valueOf(axVar2.ixo()));
                        jSONArray2.put(jSONObject3);
                    }
                }
                jSONObject.putOpt("non_server_bidding_results", jSONArray2);
            }
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("tt_server_bidding", "ServerBiddingHelper#serverBiddingRequest getParam() error:" + e2.toString());
        }
        return gb(jSONObject, false);
    }

    private void gb(final Context context, final List<kf> list, final ax axVar, final Map<String, Object> map, final boolean z, final JSONArray jSONArray, final CountDownLatch countDownLatch) {
        for (final int i = 0; i < list.size(); i++) {
            gq.Ofk().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.5
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass5 anonymousClass5;
                    String str;
                    final com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarAx;
                    int iCHk;
                    gb gbVar;
                    Context context2;
                    ax axVar2;
                    Map map2;
                    PAGMRtbCallback pAGMRtbCallback;
                    String str2 = null;
                    try {
                        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        final kf kfVar = (kf) list.get(i);
                        if (!kfVar.ixo()) {
                            countDownLatch.countDown();
                            return;
                        }
                        final JSONObject jSONObject = new JSONObject();
                        final String strPn = kfVar.pn();
                        try {
                            if (axVar.ixo() == 1) {
                                try {
                                    JSONArray jSONArrayGb = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(axVar, context, kfVar);
                                    if (jSONArrayGb.getJSONObject(0).optInt("width", -1) != -1) {
                                        jSONObject.put("accepted_size", jSONArrayGb);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    anonymousClass5 = this;
                                    str2 = strPn;
                                    countDownLatch.countDown();
                                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + str2 + "]-error:" + th.toString());
                                }
                            }
                            map.put(com.bytedance.sdk.openadsdk.mediation.gb.gb.pFY, Integer.valueOf(kfVar.id()));
                            map.put(com.bytedance.sdk.openadsdk.mediation.gb.gb.ax, Integer.valueOf(kfVar.jK()));
                            map.put(com.bytedance.sdk.openadsdk.mediation.gb.gb.cHk, gb.this.gb(axVar, kfVar));
                            map.put("slot_id", kfVar.YM());
                            gbVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ax(strPn);
                            iCHk = gbVarAx != null ? gbVarAx.cHk() : 2000;
                            anonymousClass5 = this;
                        } catch (Throwable th2) {
                            th = th2;
                            anonymousClass5 = this;
                        }
                        try {
                            final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                    gb.this.gb("", atomicBoolean, strPn, jSONArray, jSONObject, axVar, kfVar, gbVarAx, z, countDownLatch);
                                }
                            };
                            gq.gq().postDelayed(runnable, iCHk);
                            map.put(PAGMConst.KEY_SCENARIO, axVar.gb());
                            final long jElapsedRealtime = SystemClock.elapsedRealtime();
                            gbVar = gb.this;
                            context2 = context;
                            axVar2 = axVar;
                            map2 = map;
                            try {
                                pAGMRtbCallback = new PAGMRtbCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.5.2
                                    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback
                                    public void onFailure(PAGMErrorModel pAGMErrorModel) {
                                        gq.gq().removeCallbacks(runnable);
                                        AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                        gb.this.gb("", atomicBoolean, strPn, jSONArray, jSONObject, axVar, kfVar, gbVarAx, z, countDownLatch);
                                        cHk.gb(axVar, kfVar, SystemClock.elapsedRealtime() - jElapsedRealtime, 1, pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage(), gb.this.pFY(strPn));
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback
                                    public void onSuccess(String str3) {
                                        gq.gq().removeCallbacks(runnable);
                                        AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                        gb.this.gb(str3, atomicBoolean, strPn, jSONArray, jSONObject, axVar, kfVar, gbVarAx, z, countDownLatch);
                                        cHk.gb(axVar, kfVar, SystemClock.elapsedRealtime() - jElapsedRealtime, 0, 0, "", gb.this.pFY(strPn));
                                    }
                                };
                                str = strPn;
                            } catch (Throwable th3) {
                                th = th3;
                                str = strPn;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str = strPn;
                            str2 = str;
                            countDownLatch.countDown();
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + str2 + "]-error:" + th.toString());
                        }
                        try {
                            gbVar.gb(context2, axVar2, kfVar, map2, pAGMRtbCallback);
                        } catch (Throwable th5) {
                            th = th5;
                            str2 = str;
                            countDownLatch.countDown();
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + str2 + "]-error:" + th.toString());
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        anonymousClass5 = this;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, AtomicBoolean atomicBoolean, String str2, JSONArray jSONArray, JSONObject jSONObject, ax axVar, kf kfVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar, boolean z, CountDownLatch countDownLatch) {
        if (atomicBoolean.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("tt_server_bidding", "adnName:" + str2 + "token=" + str);
            gb(str, jSONArray, jSONObject, axVar, str2, kfVar, gbVar, z);
            countDownLatch.countDown();
        }
    }

    private void gb(String str, JSONArray jSONArray, JSONObject jSONObject, ax axVar, String str2, kf kfVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVarJK;
        Object objPFY = pFY(str2);
        try {
            jSONObject.putOpt(BidResponsed.KEY_TOKEN, str);
            jSONObject.putOpt("name", str2);
            jSONObject.putOpt("show_sort", Integer.valueOf(kfVar.bwT()));
            jSONObject.putOpt("load_sort", Integer.valueOf(kfVar.ED()));
            jSONObject.putOpt("exchange_rate", kfVar.Db());
            jSONObject.putOpt("slot_id", kfVar.YM());
            jSONObject.putOpt("sub_adType", Integer.valueOf(kfVar.jK()));
            jSONObject.putOpt("sdk_version", objPFY);
            jSONObject.putOpt("initialized", Boolean.valueOf(com.bytedance.sdk.openadsdk.mediation.id.gb.gb(str2)));
            if (kfVar.MW()) {
                com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarGq = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gq(str2);
                if (gbVarGq != null) {
                    jSONObject.putOpt("app_id", gbVarGq.gb());
                }
            } else if (gbVar != null) {
                jSONObject.putOpt("app_id", gbVar.gb());
            }
            jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0));
            if (!Is.gb().ax(axVar.kf(), kfVar.YM())) {
                Pair<String, String> pairGb = Is.gb().gb(axVar.kf(), kfVar.YM());
                if (pairGb != null) {
                    jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(z ? 2 : 3));
                    jSONObject.putOpt("media_req_type", 2);
                    com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY(41041, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41041), (String) pairGb.second, (String) pairGb.first);
                    jSONObject.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(pfy.gb));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(pfy.gb));
                    jSONObject2.putOpt("error_msg", pfy.pFY);
                    jSONObject2.putOpt("block_show_count", pfy.ax());
                    jSONObject2.putOpt("adn_rit_show_rule_id", pfy.gq());
                    jSONObject.putOpt("log_extra", jSONObject2);
                }
            } else if (!Rct.gb().ax(axVar.kf(), kfVar.YM()) && (idVarJK = Rct.gb().jK(axVar.kf(), kfVar.YM())) != null) {
                jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(z ? 2 : 3));
                jSONObject.putOpt("media_req_type", 2);
                String strGb = com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41042);
                StringBuilder sb = new StringBuilder();
                sb.append(Rct.gb().gb(axVar.kf(), kfVar.YM()));
                com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq(41042, strGb, sb.toString(), idVarJK.Rct());
                jSONObject.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(gqVar.gb));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(gqVar.gb));
                jSONObject3.putOpt("error_msg", gqVar.pFY);
                jSONObject3.putOpt("block_pacing", gqVar.ax());
                jSONObject3.putOpt("adn_rit_show_rule_id", gqVar.gq());
                jSONObject.putOpt("log_extra", jSONObject3);
            }
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gb(ax axVar, kf kfVar) {
        String strXia = axVar != null ? axVar.Xia() : null;
        if (kfVar == null) {
            return strXia;
        }
        return (strXia + "_") + kfVar.YM();
    }

    private String gb(JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectGb = com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(jSONObject);
        if (jSONObjectGb == null) {
            return null;
        }
        try {
            jSONObjectGb.putOpt("token_type", Integer.valueOf(z ? 1 : 0));
        } catch (Exception unused) {
        }
        return jSONObjectGb.toString();
    }

    private JSONObject gb(ax axVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", axVar.Xia());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("source_type", "app");
            jSONObject.put("app", ax());
            JSONObject jSONObjectGq = com.bytedance.sdk.openadsdk.mediation.Is.LQ.gq(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
            if (jSONObjectGq != null && axVar.rpe() > 0) {
                jSONObjectGq.put("orientation", axVar.rpe());
            }
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, jSONObjectGq);
            jSONObject.put("ua", com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(pFY(axVar));
            jSONObject.put("adslots", jSONArray);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (axVar.kf() != null && axVar.Xia() != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(axVar.kf()).concat(axVar.Xia());
            }
            jSONObject.put("req_sign", com.bytedance.sdk.openadsdk.mediation.Is.Is.gb(strConcat));
            jSONObject.put("user", com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.pFY());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void gb(JSONObject jSONObject, String str, int i, int i2) {
        if (i > 0 || i2 > 0) {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                jSONObject2.put("width", i);
                jSONObject2.put("height", i2);
                jSONArray.put(jSONObject2);
                jSONObject.put(str, jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    private void gb(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", OR.gb());
            jSONObject.put("version_code", OR.pFY());
            jSONObject.put("version", OR.ax());
        } catch (Exception unused) {
        }
    }
}
