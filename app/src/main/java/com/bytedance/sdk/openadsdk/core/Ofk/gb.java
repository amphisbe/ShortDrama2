package com.bytedance.sdk.openadsdk.core.Ofk;

import android.content.Context;
import com.bytedance.sdk.component.Czi.gb;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.fw.pFY.gb;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.pn;
import com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.rpe;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private static gq Czi;
    public static com.bytedance.sdk.component.Czi.gb ax;
    private static gq cHk;
    public static com.bytedance.sdk.component.Czi.gb gb;
    public static Boolean gq;
    private static gq jK;
    public static com.bytedance.sdk.component.Czi.gb pFY;

    public static void gb() {
        if (com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY() == null) {
            synchronized (gb.class) {
                try {
                    if (com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY() == null) {
                        com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().gb(new com.bytedance.sdk.openadsdk.mediation.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.gb.4
                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public com.bytedance.sdk.openadsdk.mediation.jK.ax.gb Is() {
                                return new com.bytedance.sdk.openadsdk.core.Ofk.gb.gb();
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public com.bytedance.sdk.openadsdk.mediation.jK.gq.gb gq() {
                                return new com.bytedance.sdk.openadsdk.mediation.jK.gq.gb() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.gb.4.1
                                    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gq.gb
                                    public List<pn> gb(String str, int i) {
                                        return pFY.gb().gb(str, i);
                                    }

                                    @Override // com.bytedance.sdk.openadsdk.mediation.jK.gq.gb
                                    public void gb(pn pnVar) {
                                        pFY.gb().gb(pnVar);
                                    }
                                };
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public int Czi() {
                                return Db.pFY(ZMn.gb());
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public String LQ() {
                                return rpe.gb();
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public String Ofk() {
                                return Db.ax(ZMn.gb());
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public gq ax() {
                                return gb.Czi;
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public int cHk() {
                                return DeviceUtils.ax();
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public gq gb() {
                                return gb.jK;
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public long id() {
                                return Db.Bt().xz();
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public int jK() {
                                return Db.Bt().Lb();
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY
                            public gq pFY() {
                                return gb.cHk;
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static {
        try {
            gb.C0207gb c0207gbGb = new gb.C0207gb().gb(true);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            gb.C0207gb c0207gbAx = c0207gbGb.gb(10000L, timeUnit).pFY(10000L, timeUnit).ax(10000L, timeUnit);
            com.bytedance.sdk.openadsdk.fw.pFY pFY2 = com.bytedance.sdk.openadsdk.fw.pFY.pFY();
            pFY2.getClass();
            gb = c0207gbAx.gb(pFY2.new gb()).gb();
            jK = new gq() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.gb.1
                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb(long j) {
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb(int i) {
                    com.bytedance.sdk.component.pFY.gb.gq gqVarGb = gb.gb.cHk().gb();
                    if (gqVarGb != null) {
                        gqVarGb.gb(i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public jK pFY() {
                    return new com.bytedance.sdk.openadsdk.core.Ofk.pFY.pFY(gb.gb.pFY());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb() {
                    com.bytedance.sdk.component.Czi.gb.gb();
                }
            };
            gb.C0207gb c0207gbAx2 = new gb.C0207gb().gb(60000L, timeUnit).pFY(60000L, timeUnit).ax(60000L, timeUnit);
            com.bytedance.sdk.openadsdk.fw.pFY pFY3 = com.bytedance.sdk.openadsdk.fw.pFY.pFY();
            pFY3.getClass();
            ax = c0207gbAx2.gb(pFY3.new gb()).gb();
            Czi = new gq() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.gb.2
                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb(int i) {
                    com.bytedance.sdk.component.pFY.gb.gq gqVarGb = gb.ax.cHk().gb();
                    if (gqVarGb != null) {
                        gqVarGb.gb(i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public jK pFY() {
                    return new com.bytedance.sdk.openadsdk.core.Ofk.pFY.pFY(gb.ax.pFY());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb() {
                    com.bytedance.sdk.component.Czi.gb.gb();
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb(long j) {
                    Is isCHk = gb.ax.cHk();
                    if (isCHk != null) {
                        isCHk.pFY = j;
                        isCHk.gq = j;
                        isCHk.cHk = j;
                    }
                }
            };
            gb.C0207gb c0207gbAx3 = new gb.C0207gb().gb(10000L, timeUnit).pFY(10000L, timeUnit).ax(10000L, timeUnit);
            com.bytedance.sdk.openadsdk.fw.pFY pFY4 = com.bytedance.sdk.openadsdk.fw.pFY.pFY();
            pFY4.getClass();
            pFY = c0207gbAx3.gb(pFY4.new gb()).gb();
            cHk = new gq() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.gb.3
                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb(long j) {
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb(int i) {
                    com.bytedance.sdk.component.pFY.gb.gq gqVarGb = gb.pFY.cHk().gb();
                    if (gqVarGb != null) {
                        gqVarGb.gb(i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public jK pFY() {
                    return new com.bytedance.sdk.openadsdk.core.Ofk.pFY.pFY(gb.pFY.pFY());
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq
                public void gb() {
                    com.bytedance.sdk.component.Czi.gb.gb();
                }
            };
        } catch (Throwable unused) {
        }
    }

    public static boolean gb(Context context) {
        Boolean bool = gq;
        if (bool != null) {
            return bool.booleanValue();
        }
        gq = Boolean.TRUE;
        try {
            com.bytedance.sdk.component.pFY pfyGb = com.bytedance.sdk.component.pFY.gb(context, "tt_global_config");
            if (pfyGb != null) {
                gq = Boolean.valueOf(pfyGb.gb("mediation_switch", true));
            }
        } catch (Throwable unused) {
        }
        return gq.booleanValue();
    }
}
