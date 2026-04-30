package com.bytedance.sdk.component.cHk.pFY.gb.gb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.Czi;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax implements gq {
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Czi;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Is;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb LQ;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Ofk;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Rct;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.pFY ax;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.jK cHk;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gq gb;
    private Czi gq;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb id;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.cHk jK;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gb pFY;

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, int i) {
        if (gbVar == null) {
            return;
        }
        try {
            gbVar.pFY(System.currentTimeMillis());
            if (gbVar.gq() == 0 && gbVar.jK() == 1) {
                if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
                    this.gb.gb(gbVar);
                    return;
                }
                return;
            }
            if (gbVar.gq() == 3 && gbVar.jK() == 2) {
                if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
                    this.ax.gb(gbVar);
                    return;
                }
                return;
            }
            if (gbVar.gq() == 0 && gbVar.jK() == 2) {
                if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
                    this.pFY.gb(gbVar);
                    return;
                }
                return;
            }
            if (gbVar.gq() == 1 && gbVar.jK() == 2) {
                if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
                    this.gq.gb(gbVar);
                }
            } else if (gbVar.gq() == 1 && gbVar.jK() == 3) {
                if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
                    this.jK.gb(gbVar);
                }
            } else if (gbVar.gq() == 2 && gbVar.jK() == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk()) {
                this.cHk.gb(gbVar);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.nU(), 1);
        }
    }

    public ax() {
        Context contextCHk = Ofk.Czi().cHk();
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarRct = Ofk.Czi().Rct();
            this.Czi = gbVarRct;
            this.gb = new com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gq(contextCHk, gbVarRct);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
            if (Ofk.Czi().LQ() != null) {
                this.id = Ofk.Czi().LQ();
            } else {
                this.id = Ofk.Czi().Db();
            }
            this.ax = new com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.pFY(contextCHk, this.id);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarDb = Ofk.Czi().Db();
            this.Ofk = gbVarDb;
            this.pFY = new com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gb(contextCHk, gbVarDb);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarDb2 = Ofk.Czi().Db();
            this.LQ = gbVarDb2;
            this.gq = new Czi(contextCHk, gbVarDb2);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarPn = Ofk.Czi().pn();
            this.Is = gbVarPn;
            this.jK = new com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.cHk(contextCHk, gbVarPn);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarKf = Ofk.Czi().kf();
            this.Rct = gbVarKf;
            this.cHk = new com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.jK(contextCHk, gbVarKf);
        }
    }

    public List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> pFY(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, int i) {
        if (gbVar.gq() == 0 && gbVar.jK() == 1 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
            if (this.Czi.pFY() <= i) {
                return null;
            }
            List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb = this.gb.gb(this.Czi.pFY() - i, "_id");
            if (listGb != null && listGb.size() != 0) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.rpe(), 1);
            }
            return listGb;
        }
        if (gbVar.gq() == 3 && gbVar.jK() == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
            if (this.id.pFY() > i) {
                return this.ax.gb(this.id.pFY() - i, "_id");
            }
        } else if (gbVar.gq() == 0 && gbVar.jK() == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
            if (this.Ofk.pFY() > i) {
                List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb2 = this.pFY.gb(this.Ofk.pFY() - i, "_id");
                if (listGb2 != null && listGb2.size() != 0) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.ixo(), 1);
                }
                return listGb2;
            }
        } else if (gbVar.gq() == 1 && gbVar.jK() == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
            if (this.LQ.pFY() > i) {
                List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb3 = this.gq.gb(this.LQ.pFY() - i, "_id");
                if (listGb3 != null && listGb3.size() != 0) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.OR(), 1);
                }
                return listGb3;
            }
        } else if (gbVar.gq() == 1 && gbVar.jK() == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
            if (this.Is.pFY() > i) {
                List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb4 = this.jK.gb(this.Is.pFY() - i, "_id");
                if (listGb4 != null && listGb4.size() != 0) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.pst(), 1);
                }
                return listGb4;
            }
        } else if (gbVar.gq() == 2 && gbVar.jK() == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk() && this.Rct.pFY() > i) {
            return this.cHk.gb(this.Rct.pFY() - i, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public void gb(int i, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("dbCache handleResult start");
        if (list != null && list.size() != 0 && list.get(0) != null) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar = list.get(0);
            if (i == 200 || i == -1) {
                com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar2 = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq;
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar2.jtD(), list.size());
                if (i != 200) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar2.tR(), list.size());
                }
                if (gbVar.gq() == 0 && gbVar.jK() == 1) {
                    if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
                        this.gb.pFY(list);
                    }
                } else if (gbVar.gq() == 3 && gbVar.jK() == 2) {
                    if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
                        this.ax.pFY(list);
                    }
                } else if (gbVar.gq() == 0 && gbVar.jK() == 2) {
                    if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
                        this.pFY.pFY(list);
                    }
                } else if (gbVar.gq() == 1 && gbVar.jK() == 2) {
                    if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
                        this.gq.pFY(list);
                    }
                } else if (gbVar.gq() == 1 && gbVar.jK() == 3) {
                    if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
                        this.jK.pFY(list);
                    }
                } else if (gbVar.gq() == 2 && gbVar.jK() == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk()) {
                    this.cHk.pFY(list);
                }
            }
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("dbCache handleResult end");
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb(int i, int i2, List<String> list) {
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
            List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb = this.gb.gb("_id");
            if (gb(listGb, list)) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("high db get size:" + listGb.size());
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.bwT(), 1);
                return listGb;
            }
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
            List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb2 = this.ax.gb("_id");
            if (gb(listGb2, list)) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("v3ad db get :" + listGb2.size());
                return listGb2;
            }
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
            List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb3 = this.pFY.gb("_id");
            if (gb(listGb3, list)) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("adevent db get :" + listGb3.size());
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.Wm(), 1);
                return listGb3;
            }
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
            List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listPFY = this.gq.pFY("_id");
            if (gb(listPFY, list)) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("real stats db get :" + listPFY.size());
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.lw(), 1);
                return listPFY;
            }
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
            List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listPFY2 = this.jK.pFY("_id");
            if (gb(listPFY2, list)) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("batch db get :" + listPFY2.size());
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.lK(), 1);
                return listPFY2;
            }
        }
        if (!com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk()) {
            return null;
        }
        List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listPFY3 = this.cHk.pFY("_id");
        if (!gb(listPFY3, list)) {
            return null;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("other db get :" + listPFY3.size());
        return listPFY3;
    }

    private boolean gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.cHk.pFY.gb.gq.gb next = it.next();
                    if (next != null) {
                        String strAx = next.ax();
                        if (!TextUtils.isEmpty(strAx) && list2.contains(strAx)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("DBCacheStrategy", "deleteMemList: " + th.getMessage());
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public boolean gb(int i, boolean z) {
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.jK jKVar;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.cHk chk;
        Czi czi;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gb gbVar;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.pFY pfy;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gq gqVar;
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb() && (gqVar = this.gb) != null && gqVar.gb(i)) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.pn(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK() && (pfy = this.ax) != null && pfy.gb(i)) {
            return true;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY() && (gbVar = this.pFY) != null && gbVar.gb(i)) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.kf(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax() && (czi = this.gq) != null && czi.gb(i)) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.YM(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq() || (chk = this.jK) == null || !chk.gb(i)) {
            return com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk() && (jKVar = this.cHk) != null && jKVar.gb(i);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.ZMn(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public void gb(int i, long j) {
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.gb(i, j);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.pFY pfy = this.ax;
        if (pfy != null) {
            pfy.gb(i, j);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gb gbVar = this.pFY;
        if (gbVar != null) {
            gbVar.gb(i, j);
        }
        Czi czi = this.gq;
        if (czi != null) {
            czi.gb(i, j);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.cHk chk = this.jK;
        if (chk != null) {
            chk.gb(i, j);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.jK jKVar = this.cHk;
        if (jKVar != null) {
            jKVar.gb(i, j);
        }
    }
}
