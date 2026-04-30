package com.bytedance.sdk.component.jK.gq.pFY;

import com.bytedance.sdk.component.jK.BPf;
import com.bytedance.sdk.component.jK.fw;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax implements cHk {
    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public boolean gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar, BPf bPf, com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        com.bytedance.sdk.component.jK.pFY pfyFw = axVar.fw();
        com.bytedance.sdk.component.jK.gq.ax.cHk chkZMn = axVar.ZMn();
        if (pfyFw != null && chkZMn != null) {
            if (pfyFw.cHk()) {
                if (bPf != null) {
                    bPf.gb("data_cache", axVar);
                }
                fw fwVarPFY = chkZMn.pFY(pfyFw);
                bArrGb = fwVarPFY != null ? fwVarPFY.gb(axVar.id()) : null;
                if (bPf != null) {
                    bPf.pFY("data_cache", axVar);
                }
                axVar.id();
                axVar.gb();
            }
            if (pfyFw.Czi() && bArrGb == null) {
                if (bPf != null) {
                    bPf.gb("disk_cache", axVar);
                }
                byte[] bArrGb = gb(pfyFw, chkZMn, axVar.id());
                if (bArrGb != null) {
                    gb(axVar.fw(), chkZMn, axVar.id(), bArrGb);
                }
                if (bPf != null) {
                    bPf.pFY("disk_cache", axVar);
                }
                axVar.id();
                axVar.gb();
                bArrGb = bArrGb;
            }
        }
        if (chkZMn != null && bArrGb == null) {
            if (bPf != null) {
                bPf.gb("net_request", axVar);
            }
            bArrGb = gb(chkZMn, axVar, gbVar);
            axVar.id();
            axVar.gb();
            if (bPf != null) {
                bPf.pFY("net_request", axVar);
            }
        }
        if (bArrGb != null) {
            axVar.gb(bArrGb);
            return true;
        }
        axVar.id();
        axVar.gb();
        return false;
    }

    private void pFY(final com.bytedance.sdk.component.jK.pFY pfy, final com.bytedance.sdk.component.jK.gq.ax.cHk chk, final String str, final byte[] bArr) {
        if (pfy == null || !pfy.Czi()) {
            return;
        }
        chk.Ofk().submit(new Runnable() { // from class: com.bytedance.sdk.component.jK.gq.pFY.ax.1
            @Override // java.lang.Runnable
            public void run() {
                chk.ax(pfy).gb(str, bArr);
            }
        });
    }

    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public String gb() {
        return "data_intercept";
    }

    private byte[] gb(com.bytedance.sdk.component.jK.gq.ax.cHk chk, com.bytedance.sdk.component.jK.gq.ax.ax axVar, com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        com.bytedance.sdk.component.jK.gq gqVarGq = chk.gq();
        axVar.gb(false);
        try {
            com.bytedance.sdk.component.jK.cHk chkGb = gqVarGq.gb(new com.bytedance.sdk.component.jK.pFY.pFY(axVar.gb(), false, false, axVar.BPf()));
            if (chkGb == null) {
                gbVar.gb(1004, "call is empty", new Exception("call is empty"));
                return null;
            }
            int iPFY = chkGb.pFY();
            if (iPFY == 200) {
                byte[] bArr = (byte[]) chkGb.ax();
                if (bArr == null) {
                    gbVar.gb(iPFY, chkGb.gq(), new Exception("net data is empty"));
                    return null;
                }
                gb(axVar.fw(), chk, axVar.id(), bArr);
                pFY(axVar.fw(), chk, axVar.id(), bArr);
                return bArr;
            }
            Object objAx = chkGb.ax();
            gbVar.gb(iPFY, chkGb.gq(), objAx instanceof Throwable ? (Throwable) objAx : null);
            return null;
        } catch (Throwable th) {
            gbVar.gb(1004, "net request failed!", th);
            return null;
        }
    }

    private byte[] gb(com.bytedance.sdk.component.jK.pFY pfy, com.bytedance.sdk.component.jK.gq.ax.cHk chk, String str) {
        chk.ax(pfy);
        Collection<com.bytedance.sdk.component.jK.ax> collectionAx = chk.ax();
        if (collectionAx == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.jK.ax> it = collectionAx.iterator();
        while (it.hasNext()) {
            byte[] bArrGb = it.next().gb(str);
            if (bArrGb != null) {
                return bArrGb;
            }
        }
        return null;
    }

    private void gb(com.bytedance.sdk.component.jK.pFY pfy, com.bytedance.sdk.component.jK.gq.ax.cHk chk, String str, byte[] bArr) {
        if (pfy == null || !pfy.cHk()) {
            return;
        }
        chk.pFY(pfy).gb(str, bArr);
    }
}
