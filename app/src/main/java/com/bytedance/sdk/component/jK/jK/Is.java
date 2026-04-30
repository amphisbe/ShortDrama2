package com.bytedance.sdk.component.jK.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Is extends gb {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        com.bytedance.sdk.component.jK.ax.ax axVar2;
        final com.bytedance.sdk.component.jK.ax.cHk chkFw = axVar.fw();
        com.bytedance.sdk.component.jK.gq gqVarGq = chkFw.gq();
        axVar.gb(false);
        try {
            com.bytedance.sdk.component.jK.cHk chkGb = gqVarGq.gb(new com.bytedance.sdk.component.jK.pFY.pFY(axVar.gb(), axVar.Db(), axVar.pn(), axVar.eo()));
            int iPFY = chkGb.pFY();
            axVar.gb(chkGb.gb());
            axVar2 = 200;
            try {
                if (chkGb.pFY() != 200) {
                    String.valueOf(chkGb);
                    Object objAx = chkGb.ax();
                    gb(iPFY, chkGb.gq(), objAx instanceof Throwable ? (Throwable) objAx : null, axVar);
                    return;
                }
                final byte[] bArr = (byte[]) chkGb.ax();
                axVar.gb(new pFY(bArr, chkGb));
                final String strId = axVar.id();
                final com.bytedance.sdk.component.jK.pFY pfyBPf = axVar.BPf();
                if (pfyBPf.jK()) {
                    chkFw.pFY(axVar.BPf()).gb(strId, bArr);
                }
                final com.bytedance.sdk.component.jK.ax.ax axVar3 = axVar;
                try {
                    chkFw.Czi().submit(new Runnable() { // from class: com.bytedance.sdk.component.jK.jK.Is.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (pfyBPf.Czi()) {
                                chkFw.ax(axVar3.BPf()).gb(strId, bArr);
                            }
                        }
                    });
                    return;
                } catch (Throwable th) {
                    th = th;
                    axVar2 = axVar3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            axVar2 = axVar;
        }
        gb(1004, "net request failed!", th, axVar2);
    }

    private void gb(int i, String str, Throwable th, com.bytedance.sdk.component.jK.ax.ax axVar) {
        axVar.gb(new Ofk(i, str, th));
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "net_request";
    }
}
