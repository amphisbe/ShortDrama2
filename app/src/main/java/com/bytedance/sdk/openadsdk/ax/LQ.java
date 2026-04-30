package com.bytedance.sdk.openadsdk.ax;

import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.ax.Czi;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class LQ {
    private int BPf;
    private FilterWord CJb;
    private String Db;
    private String Is;
    private String Rct;
    private String YM;
    private bwT ZMn;
    protected IListenerManager cHk;
    private int fw;
    private JSONObject kf;
    private String pn;
    public static FilterWord gb = new FilterWord("", "");
    public static int pFY = 1;
    public static int ax = 2;
    public static int gq = 3;
    public static int jK = 4;
    private final Set<ax> Czi = new HashSet();
    private final Set<pFY> Ofk = new HashSet();
    private final Set<gq> id = new HashSet();
    private final Set<gb> LQ = new HashSet();

    public interface ax {
        void gb(FilterWord filterWord);
    }

    public interface gb {
        void gb(List<FilterWord> list);
    }

    public interface gq {
        void gb(String str);
    }

    public interface pFY {
        void gb(int i);
    }

    public boolean ax() {
        FilterWord filterWord = this.CJb;
        return (filterWord == null || filterWord.equals(gb)) ? false : true;
    }

    public void gq() {
        if (!ax() && !TextUtils.isEmpty(this.pn)) {
            this.CJb = new FilterWord("0:00", this.pn);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.CJb);
        if (!TextUtils.isEmpty(this.Is)) {
            if (TextUtils.isEmpty(this.pn)) {
                com.bytedance.sdk.openadsdk.ax.pFY.gb().gb(this.Is, arrayList, this.Rct);
            } else {
                if (this.kf == null) {
                    bwT bwt = this.ZMn;
                    if (bwt != null) {
                        this.kf = bwt.pp();
                    } else {
                        try {
                            this.kf = PangleNetworkBridge.jsonObjectInit(this.YM);
                        } catch (Throwable th) {
                            CJb.gb("TTDislikeManager", "creative info to json exception", th);
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.ax.pFY.gb().gb(this.Is, arrayList, this.kf, this.pn, this.Rct);
            }
        }
        if (!TextUtils.isEmpty(this.Db)) {
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                gq("onItemClickClosed");
            } else {
                Czi.gb gbVarJK = com.bytedance.sdk.openadsdk.core.id.pFY().jK(this.Db);
                if (gbVarJK != null) {
                    gbVarJK.gb();
                    com.bytedance.sdk.openadsdk.core.id.pFY().cHk(this.Db);
                }
            }
        }
        Iterator<pFY> it = this.Ofk.iterator();
        while (it.hasNext()) {
            it.next().gb(pFY);
        }
        gb(gb);
        ax("");
    }

    public void pFY(String str) {
        this.Rct = str;
    }

    private void LQ() {
        Iterator<ax> it = this.Czi.iterator();
        while (it.hasNext()) {
            it.next().gb(this.CJb);
        }
    }

    public String Czi() {
        return this.pn;
    }

    public int Ofk() {
        return this.fw;
    }

    public void ax(String str) {
        this.pn = str;
        Iterator<gq> it = this.id.iterator();
        while (it.hasNext()) {
            it.next().gb(this.pn);
        }
    }

    public void cHk() {
        Iterator<pFY> it = this.Ofk.iterator();
        while (it.hasNext()) {
            it.next().gb(jK);
        }
    }

    public void gb() {
        this.Czi.clear();
        this.Ofk.clear();
        this.id.clear();
        this.LQ.clear();
    }

    public boolean id() {
        return this.fw < this.BPf;
    }

    public void jK() {
        Iterator<pFY> it = this.Ofk.iterator();
        while (it.hasNext()) {
            it.next().gb(ax);
        }
    }

    public FilterWord pFY() {
        return this.CJb;
    }

    public void gb(String str) {
        this.Is = str;
    }

    public void gb(FilterWord filterWord) {
        this.CJb = filterWord;
        LQ();
    }

    public void gb(ax axVar) {
        this.Czi.add(axVar);
    }

    public void gb(pFY pfy) {
        this.Ofk.add(pfy);
    }

    public void gb(gq gqVar) {
        this.id.add(gqVar);
    }

    public void gb(gb gbVar) {
        this.LQ.add(gbVar);
    }

    public void gb(List<FilterWord> list) {
        Iterator<gb> it = this.LQ.iterator();
        while (it.hasNext()) {
            it.next().gb(list);
        }
    }

    public IListenerManager gb(int i) {
        if (this.cHk == null) {
            this.cHk = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb().gb(i));
        }
        return this.cHk;
    }

    public static void gb(final int i, final String str, final Czi.gb gbVar) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("DislikeClosed_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.ax.LQ.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.gb gbVarGb = com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb();
                    if (i == 6 && gbVar != null) {
                        try {
                            com.bytedance.sdk.openadsdk.multipro.aidl.pFY.pFY pfy = new com.bytedance.sdk.openadsdk.multipro.aidl.pFY.pFY(str, gbVar);
                            IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(gbVarGb.gb(6));
                            if (iListenerManagerAsInterface != null) {
                                iListenerManagerAsInterface.registerDisLikeClosedListener(str, pfy);
                            }
                        } catch (RemoteException e) {
                            CJb.ax("TTDislikeManager", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    public static void gb(final int i, final String str) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("DislikeClosed_unregisterMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.ax.LQ.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.gb gbVarGb = com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb();
                    if (i == 6) {
                        try {
                            IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(gbVarGb.gb(6));
                            if (iListenerManagerAsInterface != null) {
                                iListenerManagerAsInterface.unregisterDisLikeClosedListener(str);
                            }
                        } catch (RemoteException unused) {
                        }
                    }
                }
            }, 5);
        }
    }

    private void gq(final String str) {
        UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.ax.LQ.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (TextUtils.isEmpty(LQ.this.Db)) {
                        return;
                    }
                    LQ.this.gb(6).executeDisLikeClosedCallback(LQ.this.Db, str);
                } catch (Throwable th) {
                    CJb.gb("TTDislikeManager", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void gb(String str, bwT bwt) {
        this.YM = str;
        this.ZMn = bwt;
    }

    public void gb(int i, int i2) {
        this.fw = i;
        this.BPf = i2;
    }
}
