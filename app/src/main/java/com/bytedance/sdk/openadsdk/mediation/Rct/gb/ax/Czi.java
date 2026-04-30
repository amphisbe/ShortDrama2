package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.OR;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Czi extends gq {
    private long Is;
    private com.bytedance.sdk.openadsdk.mediation.gq.Ofk.id LQ;
    private com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq Ofk;
    private cHk Rct;
    private AtomicBoolean id;

    private static int gb(int i) {
        if (i != 1) {
            return (i == 3 || i == 7 || i == 8) ? 5 : 3;
        }
        return 2;
    }

    private JSONObject pFY() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK());
            jSONObject.put("name", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().cHk());
            jSONObject.put("package_name", OR.gb());
            jSONObject.put("version_code", OR.pFY());
            jSONObject.put("version", OR.ax());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public Czi(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, ax axVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, gb.pFY pfy, gb gbVar) {
        super(is, chk, axVar, gqVar, pfy, gbVar);
        this.id = new AtomicBoolean(false);
    }

    private JSONObject ax() {
        String strCzi = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Czi();
        if (TextUtils.isEmpty(strCzi)) {
            return null;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(strCzi);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gq
    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar) {
        this.Ofk = gqVar;
        this.gq = gqVar.gb();
    }

    public void gb(@Nullable cHk chk) {
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "start bidding request");
        this.Rct = chk;
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(this.pFY);
        this.LQ = new com.bytedance.sdk.openadsdk.mediation.gq.Ofk.id();
        List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list = this.gq;
        if (list != null && !list.isEmpty()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.ax.gb().gb(this.Ofk);
            String strGb = gb(this.pFY, this.gq, this.Ofk);
            if (TextUtils.isEmpty(strGb)) {
                gb(2, 11);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK jKVarPFY = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().gq().pFY();
            jKVarPFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.ax.ax());
            String strPFY = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pFY();
            if (!TextUtils.isEmpty(strPFY)) {
                jKVarPFY.gb("X-Tt-Env", strPFY);
                jKVarPFY.gb("x-use-ppe", "1");
            }
            jKVarPFY.gb("User-Agent", com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb);
            jKVarPFY.pFY(strGb);
            this.LQ.gb();
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar = this.Ofk;
            if (gqVar != null) {
                this.Is = gqVar.ED();
            }
            final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.Czi.1
                @Override // java.lang.Runnable
                public void run() {
                    if (atomicInteger.compareAndSet(0, 1)) {
                        Czi.this.LQ.pFY();
                        Czi.this.gb(3, 5);
                    }
                }
            };
            if (this.Is != 0) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(runnable, this.Is);
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "start bidding net");
            jKVarPFY.gb(new com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.Czi.2
                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
                    Czi.this.gb(atomicInteger, runnable, axVar);
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, IOException iOException) {
                    Czi.this.gb(atomicInteger, runnable, iOException);
                }
            });
            return;
        }
        gb(2, 4);
    }

    public void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb gbVar) {
        if (axVar == null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding Request onResponse...response is invalid");
            gbVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(-1, "response is invalid"));
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is Is = axVar.Is();
        if (Is != null && !TextUtils.isEmpty(Is.Rct())) {
            if (Is.ZMn()) {
                Is.gq(true);
                axVar.gb(true);
                gbVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41013, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41013)));
                return;
            } else {
                Is.gq(true);
                this.jK.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk(this.pFY, axVar.jK()).gb(axVar.Is()), new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.Czi.3
                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2) {
                        axVar.gb(axVar2.pFY());
                        axVar.gb(true);
                        gbVar.gb(axVar);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void pFY(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2) {
                        axVar.gb(axVar2.pFY());
                        axVar.gb(true);
                        gbVar.pFY(axVar);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, Czi.this.pFY.jK(), "Server Bidding resolve failed..", gbVar2);
                        axVar.gb(true);
                        gbVar.gb(gbVar2);
                    }
                });
                return;
            }
        }
        axVar.gb(true);
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "server bidding winner is invalid");
        gbVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(-1, "server bidding winner is invalid"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(AtomicInteger atomicInteger, Runnable runnable, com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
        atomicInteger.compareAndSet(0, 2);
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().removeCallbacks(runnable);
        this.LQ.pFY();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LQ.ax();
        if (atomicInteger.get() == 1) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.pFY, jElapsedRealtime, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null, true, true, this.Is);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.pFY, jElapsedRealtime, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null, true, false, this.Is);
        if (axVar == null || TextUtils.isEmpty(axVar.gb())) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding Request onResponse...response is invalid");
            gb(2, 9);
            return;
        }
        try {
            String strGb = axVar.gb();
            this.LQ.gb(strGb);
            JSONObject jSONObjectPFY = com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(PangleNetworkBridge.jsonObjectInit(strGb));
            if (jSONObjectPFY == null) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding Request onResponse...data is null");
                gb(2, 7);
                return;
            }
            this.LQ.gb(jSONObjectPFY.optInt("processing_time_ms"));
            this.pFY.gb(jSONObjectPFY.optString("server_bidding_extra"));
            JSONArray jSONArrayOptJSONArray = jSONObjectPFY.optJSONArray("winners");
            ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> arrayList = new ArrayList<>();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    try {
                        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is isGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is.gb(jSONArrayOptJSONArray.optJSONObject(i), this.pFY, this.gq);
                        if (isGb == null) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding Request onResponse...invalid winner");
                        } else {
                            arrayList.add(isGb);
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding Request onResponse...success");
                gb(1, 1, gb(arrayList), (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
            } else {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding Request onResponse...no winner");
                gb(2, 6);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding Request onResponse...crash", th2);
            gb(2, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(AtomicInteger atomicInteger, Runnable runnable, IOException iOException) {
        int i;
        String string;
        atomicInteger.compareAndSet(0, 2);
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().removeCallbacks(runnable);
        this.LQ.pFY();
        if (iOException instanceof SocketTimeoutException) {
            string = iOException.toString();
            i = 44405;
        } else {
            i = 44404;
            if (iOException != null) {
                string = iOException.toString();
            } else {
                string = "No network";
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LQ.ax();
        if (atomicInteger.get() == 1) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.pFY, jElapsedRealtime, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(i, string), false, true, this.Is);
        } else {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.pFY, jElapsedRealtime, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(i, string), false, false, this.Is);
            gb(2, 10, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(i, string));
        }
    }

    private com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax gb(ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> arrayList) {
        cHk chk;
        if (!this.Ofk.jK()) {
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            this.ax.gb(arrayList);
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is = arrayList.get(0);
            if (is != null && (chk = this.Rct) != null) {
                chk.gb(is.cHk());
            }
            return com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is.gb(this.pFY, is, this.gq);
        }
        Pair<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is, ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is>> pairGb = com.bytedance.sdk.openadsdk.mediation.Rct.gq.ax.gb().gb(this.Ofk, arrayList);
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is2 = (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is) pairGb.first;
        this.ax.gb((ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is>) pairGb.second);
        if (is2 != null) {
            cHk chk2 = this.Rct;
            if (chk2 != null) {
                chk2.gb(is2.cHk());
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is.gb(this.pFY, is2, this.gq);
            if (axVarGb != null) {
                return axVarGb;
            }
        }
        return null;
    }

    private String gb(Is is, List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("msdk_session_id", com.bytedance.sdk.openadsdk.mediation.Ofk.gb.ax);
            jSONObject.putOpt("request_id", is.cHk());
            jSONObject.putOpt("sdk_version", com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.pFY());
            jSONObject.putOpt("waterfall_id", Long.valueOf(gqVar.lK()));
            jSONObject.putOpt("waterfall_version", gqVar.rpe());
            jSONObject.putOpt("req_bidding_type", 2);
            jSONObject.putOpt("segment_id", Integer.valueOf(gqVar.BPf()));
            jSONObject.putOpt("segment_version", gqVar.CJb());
            jSONObject.putOpt("transparent_params", com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().ax());
            jSONObject.putOpt("muid", com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Ofk());
            jSONObject.putOpt("union_uuid", com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().id());
            jSONObject.putOpt("union_uuid_source", com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().LQ());
            if (is.Ofk() != null) {
                jSONObject.putOpt("scenario_id", is.Ofk());
            }
            JSONObject jSONObjectAx = ax();
            if (jSONObjectAx != null) {
                jSONObject.putOpt("app_abtest", jSONObjectAx);
            }
            JSONObject jSONObjectGb = gb(gqVar.Is());
            if (jSONObjectGb != null) {
                jSONObject.putOpt("waterfall_abtest", jSONObjectGb);
            }
            jSONObject.putOpt("grouping_params", com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.jK());
            JSONObject jSONObjectCHk = com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.cHk();
            if (jSONObjectCHk != null) {
                jSONObject.putOpt("user_defined_grouping_params", jSONObjectCHk);
            }
            JSONArray jSONArray = new JSONArray();
            CountDownLatch countDownLatch = new CountDownLatch(list.size());
            gb(list, is, jSONArray, countDownLatch);
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding, errorMessage: " + e.getMessage());
            }
            jSONObject.putOpt("bidders", jSONArray);
            jSONObject.putOpt("bid_request", gb(is));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("primerit_req_type", is.Rct());
            jSONObject2.put("req_type", is.BPf().eo());
            jSONObject2.put("ad_type", is.Is());
            jSONObject2.putOpt("waterfall_extra", gqVar.fw());
            if (is.pn() == 2 && !list.isEmpty()) {
                jSONObject2.put("if_test", is.pn());
                jSONObject2.put("expect_winner", list.get(0).gb());
            }
            jSONObject2.put("is_new_mediation", true);
            jSONObject2.put("sb_cache_n", gqVar.cHk());
            jSONObject2.put("is_sb_cache", gqVar.jK());
            jSONObject2.put("is_global_cache", gqVar.QLD());
            jSONObject.putOpt("bid_request_ext", jSONObject2);
            JSONObject jSONObjectGb2 = com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(jSONObject);
            try {
                jSONObjectGb2.putOpt("token_type", 0);
            } catch (Exception unused) {
            }
            return jSONObjectGb2.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    private void gb(final List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list, final Is is, final JSONArray jSONArray, final CountDownLatch countDownLatch) {
        for (final int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new com.bytedance.sdk.component.Ofk.Ofk("pagm_sb_token") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.Czi.4
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass4 anonymousClass4;
                    try {
                        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy = (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) list.get(i);
                        if (pfy.gq() != 2) {
                            countDownLatch.countDown();
                            return;
                        }
                        final com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarPFY = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().pFY(pfy.gb());
                        int iCHk = gbVarPFY != null ? gbVarPFY.cHk() : 2000;
                        final long jElapsedRealtime = SystemClock.elapsedRealtime();
                        final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.Czi.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                Czi.this.gb("", atomicBoolean, jSONArray, is, pfy, gbVarPFY, countDownLatch);
                            }
                        };
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(runnable, iCHk);
                        anonymousClass4 = this;
                        try {
                            Czi.this.gb(is.Czi(), is, pfy, new PAGMRtbCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.Czi.4.2
                                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback
                                public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().removeCallbacks(runnable);
                                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                    Czi.this.gb("", atomicBoolean, jSONArray, is, pfy, gbVarPFY, countDownLatch);
                                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(is, pfy, SystemClock.elapsedRealtime() - jElapsedRealtime, 0, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                                }

                                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback
                                public void onSuccess(String str) {
                                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().removeCallbacks(runnable);
                                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                    Czi.this.gb(str, atomicBoolean, jSONArray, is, pfy, gbVarPFY, countDownLatch);
                                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(is, pfy, SystemClock.elapsedRealtime() - jElapsedRealtime, 1, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
                                }
                            });
                        } catch (Throwable unused) {
                            countDownLatch.countDown();
                        }
                    } catch (Throwable unused2) {
                        anonymousClass4 = this;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Context context, Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, PAGMRtbCallback pAGMRtbCallback) {
        if (is != null && pfy != null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk.gb(context, pfy, is, pAGMRtbCallback);
        } else {
            pAGMRtbCallback.onFailure(new PAGMErrorModel(70004, "requestModel is null or adPlacementConfigModel is null can not get server bidding token"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, AtomicBoolean atomicBoolean, JSONArray jSONArray, Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar, CountDownLatch countDownLatch) {
        Is is2;
        com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVarJK;
        if (atomicBoolean.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                String strGb = pfy.gb();
                if (is.Is() == 1) {
                    is2 = is;
                    JSONArray jSONArrayGb = com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.jK.gb(is2, is.Czi(), pfy);
                    if (jSONArrayGb.getJSONObject(0).optInt("width", -1) != -1) {
                        jSONObject.put("accepted_size", jSONArrayGb);
                    }
                } else {
                    is2 = is;
                }
                jSONObject.putOpt(BidResponsed.KEY_TOKEN, str);
                jSONObject.putOpt("name", pfy.gb());
                jSONObject.putOpt("show_sort", Integer.valueOf(pfy.LQ()));
                jSONObject.putOpt("load_sort", Integer.valueOf(pfy.id()));
                jSONObject.putOpt("exchange_rate", pfy.Ofk());
                jSONObject.putOpt("slot_id", pfy.pFY());
                jSONObject.putOpt("sub_adType", Integer.valueOf(pfy.Czi()));
                jSONObject.putOpt("sdk_version", gb(pfy));
                com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(strGb, jSONObject);
                if (gbVar != null) {
                    jSONObject.putOpt("app_id", gbVar.gb());
                }
                jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!is2.Db() ? 1 : 0));
                if (!com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.gb().ax(is2.jK(), pfy.pFY())) {
                    Pair<String, String> pairGb = com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.gb().gb(is2.jK(), pfy.pFY());
                    if (pairGb != null) {
                        jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(is2.Db() ? 2 : 3));
                        jSONObject.putOpt("media_req_type", 2);
                        com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy2 = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY(41041, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41041), (String) pairGb.second, (String) pairGb.first);
                        jSONObject.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(pfy2.gb));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(pfy2.gb));
                        jSONObject2.putOpt("error_msg", pfy2.pFY);
                        jSONObject2.putOpt("block_show_count", pfy2.ax());
                        jSONObject2.putOpt("adn_rit_show_rule_id", pfy2.gq());
                        jSONObject.putOpt("log_extra", jSONObject2);
                    }
                } else if (!Rct.gb().ax(is2.jK(), pfy.pFY()) && (idVarJK = Rct.gb().jK(is2.jK(), pfy.pFY())) != null) {
                    jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(is2.Db() ? 2 : 3));
                    jSONObject.putOpt("media_req_type", 2);
                    String strGb2 = com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41042);
                    StringBuilder sb = new StringBuilder();
                    sb.append(Rct.gb().gb(is2.jK(), pfy.pFY()));
                    com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq(41042, strGb2, sb.toString(), idVarJK.Rct());
                    jSONObject.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(gqVar.gb));
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putOpt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, Integer.valueOf(gqVar.gb));
                    jSONObject3.putOpt("error_msg", gqVar.pFY);
                    jSONObject3.putOpt("block_pacing", gqVar.ax());
                    jSONObject3.putOpt("adn_rit_show_rule_id", gqVar.gq());
                    jSONObject.putOpt("log_extra", jSONObject3);
                }
                jSONArray.put(jSONObject);
            } catch (Throwable unused) {
            }
            countDownLatch.countDown();
        }
    }

    private JSONObject gb(Is is) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", is.cHk());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("source_type", "app");
            jSONObject.put("app", pFY());
            JSONObject jSONObjectGq = com.bytedance.sdk.openadsdk.mediation.Is.LQ.gq(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, jSONObjectGq);
            jSONObject.put("ua", com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            try {
                int iIs = is.Is();
                jSONObject2.put("id", is.jK());
                jSONObject2.put("adtype", iIs);
                jSONObject2.put("pos", gb(iIs));
                gb(jSONObject2, "accepted_size", is.id(), is.LQ());
                jSONObjectGq.put("is_support_dpl", true);
                jSONObject2.put("ad_count", 1);
            } catch (Exception unused) {
            }
            jSONArray.put(jSONObject2);
            jSONObject.put("adslots", jSONArray);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (is.jK() != null && is.cHk() != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(is.jK()).concat(is.cHk());
            }
            jSONObject.put("req_sign", com.bytedance.sdk.openadsdk.mediation.Is.Is.gb(strConcat));
            jSONObject.put("user", com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.gq());
        } catch (Exception unused2) {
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

    private String gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy) {
        if (pfy == null) {
            return null;
        }
        try {
            PAGMAdapter pAGMAdapterBwT = pfy.bwT();
            if (pAGMAdapterBwT == null) {
                return null;
            }
            return pAGMAdapterBwT.getSDKVersionInfo();
        } catch (Throwable unused) {
            return null;
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, int i2) {
        gb(i, i2, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
    }

    private void gb(int i, int i2, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        gb(i, i2, gb((ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is>) null), gbVar);
    }

    private void gb(int i, int i2, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        this.LQ.gq();
        boolean z = this.id.get();
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.pFY, i2, z ? 1 : 0, axVar != null ? axVar.Is() : null, gbVar, this.LQ);
        gb(axVar);
        this.cHk = i;
        gb.pFY pfy = this.gb;
        if (pfy != null) {
            pfy.gb();
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        if (axVar == null) {
            return;
        }
        if (!this.Ofk.jK()) {
            this.ax.gb(axVar);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is Is = axVar.Is();
        if (Is == null) {
            return;
        }
        if (Is.fw()) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            gb(axVar, new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.Czi.5
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2) {
                    Czi.this.ax.gb(axVar2);
                    countDownLatch.countDown();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                public void pFY(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2) {
                    if (!Czi.this.Czi.Czi()) {
                        Czi.this.ax.gb(axVar2);
                    }
                    if (Czi.this.pFY.BPf().QLD()) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(axVar2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await();
                return;
            } catch (InterruptedException e) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "Server Bidding, sbAdLoaderCallbackSuccess: " + e.getMessage());
                return;
            }
        }
        this.ax.gb(axVar);
    }

    public void gb(boolean z) {
        this.id.set(z);
    }
}
