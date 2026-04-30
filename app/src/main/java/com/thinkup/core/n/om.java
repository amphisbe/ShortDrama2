package com.thinkup.core.n;

import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.common.on.mmm;
import com.thinkup.core.common.on.nm;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.ooo.m0m;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.ooo.oo0;
import com.thinkup.core.oo.n0;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class om {
    public static String o = "om";
    o0om m;
    Map<String, Object> n;
    o o0;

    /* JADX INFO: renamed from: com.thinkup.core.n.om$2, reason: invalid class name */
    public class AnonymousClass2 implements TUBidRequestInfoListener {
        final /* synthetic */ o0mm o;

        public AnonymousClass2(o0mm o0mmVar) {
            this.o = o0mmVar;
        }

        @Override // com.thinkup.core.api.TUBidRequestInfoListener
        public final void onFailed(String str) {
            o oVar = om.this.o0;
            if (oVar != null) {
                oVar.onBidTokenObtainFail(str, this.o);
            }
        }

        @Override // com.thinkup.core.api.TUBidRequestInfoListener
        public final void onSuccess(TUBidRequestInfo tUBidRequestInfo) {
            om.o(om.this, this.o, tUBidRequestInfo);
        }
    }

    /* JADX INFO: renamed from: com.thinkup.core.n.om$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ o0mm m;
        final /* synthetic */ TUBidRequestInfo o;

        public AnonymousClass3(TUBidRequestInfo tUBidRequestInfo, o0mm o0mmVar) {
            this.o = tUBidRequestInfo;
            this.m = o0mmVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x009f A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:2:0x0000, B:4:0x0004, B:7:0x000c, B:14:0x0043, B:16:0x004c, B:19:0x0056, B:21:0x0062, B:23:0x006a, B:25:0x0074, B:27:0x007a, B:28:0x007c, B:30:0x008e, B:34:0x0098, B:36:0x009f, B:38:0x00a9, B:59:0x0108, B:61:0x010d, B:31:0x0090, B:33:0x0094, B:72:0x013c, B:74:0x0147, B:13:0x0040, B:75:0x014d, B:77:0x0153, B:44:0x00b6, B:46:0x00d1, B:47:0x00d7, B:49:0x00dd, B:52:0x00ed, B:54:0x00f1, B:55:0x00f8, B:57:0x00fc, B:10:0x0031), top: B:84:0x0000, inners: #1, #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x010d A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:2:0x0000, B:4:0x0004, B:7:0x000c, B:14:0x0043, B:16:0x004c, B:19:0x0056, B:21:0x0062, B:23:0x006a, B:25:0x0074, B:27:0x007a, B:28:0x007c, B:30:0x008e, B:34:0x0098, B:36:0x009f, B:38:0x00a9, B:59:0x0108, B:61:0x010d, B:31:0x0090, B:33:0x0094, B:72:0x013c, B:74:0x0147, B:13:0x0040, B:75:0x014d, B:77:0x0153, B:44:0x00b6, B:46:0x00d1, B:47:0x00d7, B:49:0x00dd, B:52:0x00ed, B:54:0x00f1, B:55:0x00f8, B:57:0x00fc, B:10:0x0031), top: B:84:0x0000, inners: #1, #3 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 366
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.n.om.AnonymousClass3.run():void");
        }
    }

    public interface o {
        void onBidTokenObtainFail(String str, o0mm o0mmVar);

        void onBidTokenObtainStart(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter);

        void onBidTokenObtainSuccess(o0mm o0mmVar, JSONObject jSONObject);
    }

    public final void o(final o0mm o0mmVar, o oVar) {
        this.o0 = oVar;
        nm nmVarO = oo0.o(o0mmVar);
        final TUBaseAdAdapter tUBaseAdAdapter = nmVarO != null ? nmVarO.o : null;
        if (tUBaseAdAdapter != null) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.n.om.1
                @Override // java.lang.Runnable
                public final void run() {
                    om.o(om.this, tUBaseAdAdapter, o0mmVar);
                }
            });
            return;
        }
        String strO = TUBidRequestInfo.NO_ADAPTER_ERROR_TYPE;
        if (nmVarO != null) {
            strO = nmVarO.o(TUBidRequestInfo.NO_ADAPTER_ERROR_TYPE);
        }
        oVar.onBidTokenObtainFail(strO, o0mmVar);
    }

    private static void m(JSONObject jSONObject, o0mm o0mmVar) {
        if (o0mmVar == null || jSONObject == null || o0mmVar.nm() != 2) {
            return;
        }
        try {
            jSONObject.put("admob_bid_type", o0mmVar.om0o());
            jSONObject.put("network_id", o0mmVar.om00());
        } catch (Throwable unused) {
        }
    }

    public om(o0om o0omVar) {
        this.m = o0omVar;
        this.n = o0omVar.o0o;
    }

    private void o(TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar) {
        try {
            mmm mmmVar = this.m.n;
            TUAdRequest tUAdRequestM = mmmVar != null ? mmmVar.m() : null;
            n0 n0VarO = this.m.nm.o();
            o0om o0omVar = this.m;
            Map<String, Object> mapO = n0VarO.o(o0omVar.oo, o0omVar.o0, o0mmVar, tUAdRequestM);
            com.thinkup.core.common.on.n0 n0VarNmm = this.m.o0n.nmm();
            m0m.o(n0VarNmm, o0mmVar, 0, false);
            nn.o(mapO, n0VarNmm);
            if (o0mmVar.nm() == 66) {
                o0mmVar.o(tUBaseAdAdapter);
            }
            tUBaseAdAdapter.internalGetBidRequestInfo(this.m.m, mapO, this.n, new AnonymousClass2(o0mmVar));
            o oVar = this.o0;
            if (oVar != null) {
                oVar.onBidTokenObtainStart(o0mmVar, tUBaseAdAdapter);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            o oVar2 = this.o0;
            if (oVar2 != null) {
                oVar2.onBidTokenObtainFail(th.getMessage(), o0mmVar);
            }
        }
    }

    private void o(o0mm o0mmVar, TUBidRequestInfo tUBidRequestInfo) {
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass3(tUBidRequestInfo, o0mmVar));
    }

    public static /* synthetic */ void o(om omVar, TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar) {
        try {
            mmm mmmVar = omVar.m.n;
            TUAdRequest tUAdRequestM = mmmVar != null ? mmmVar.m() : null;
            n0 n0VarO = omVar.m.nm.o();
            o0om o0omVar = omVar.m;
            Map<String, Object> mapO = n0VarO.o(o0omVar.oo, o0omVar.o0, o0mmVar, tUAdRequestM);
            com.thinkup.core.common.on.n0 n0VarNmm = omVar.m.o0n.nmm();
            m0m.o(n0VarNmm, o0mmVar, 0, false);
            nn.o(mapO, n0VarNmm);
            if (o0mmVar.nm() == 66) {
                o0mmVar.o(tUBaseAdAdapter);
            }
            tUBaseAdAdapter.internalGetBidRequestInfo(omVar.m.m, mapO, omVar.n, omVar.new AnonymousClass2(o0mmVar));
            o oVar = omVar.o0;
            if (oVar != null) {
                oVar.onBidTokenObtainStart(o0mmVar, tUBaseAdAdapter);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            o oVar2 = omVar.o0;
            if (oVar2 != null) {
                oVar2.onBidTokenObtainFail(th.getMessage(), o0mmVar);
            }
        }
    }

    public static /* synthetic */ void o(om omVar, o0mm o0mmVar, TUBidRequestInfo tUBidRequestInfo) {
        com.thinkup.core.common.ooo.m.m.o().o(omVar.new AnonymousClass3(tUBidRequestInfo, o0mmVar));
    }

    public static /* synthetic */ void o(JSONObject jSONObject, o0mm o0mmVar) {
        if (o0mmVar == null || jSONObject == null || o0mmVar.nm() != 2) {
            return;
        }
        try {
            jSONObject.put("admob_bid_type", o0mmVar.om0o());
            jSONObject.put("network_id", o0mmVar.om00());
        } catch (Throwable unused) {
        }
    }
}
