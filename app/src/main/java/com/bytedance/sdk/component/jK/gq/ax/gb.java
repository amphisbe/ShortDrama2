package com.bytedance.sdk.component.jK.gq.ax;

import com.bytedance.sdk.component.jK.BPf;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.YM;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb<T> {
    private ax gb;
    private BPf pFY;

    public void gb(Is<T> is) {
        try {
            BPf bPf = this.pFY;
            if (bPf != null) {
                bPf.gb("success", this.gb);
            }
            String strCJb = this.gb.CJb();
            Map<String, List<ax>> mapId = this.gb.ZMn().id();
            List<ax> list = mapId.get(strCJb);
            if (list == null) {
                YM ymOfk = this.gb.Ofk();
                if (ymOfk != null) {
                    ymOfk.toString();
                    this.gb.LQ();
                    ymOfk.gb(is);
                }
            } else {
                synchronized (list) {
                    try {
                        list.size();
                        for (ax axVar : list) {
                            YM ymOfk2 = axVar.Ofk();
                            if (ymOfk2 != null) {
                                ymOfk2.toString();
                                axVar.LQ();
                                ymOfk2.gb(is);
                            }
                        }
                        list.clear();
                        mapId.remove(strCJb);
                    } finally {
                    }
                }
            }
            BPf bPf2 = this.pFY;
            if (bPf2 != null) {
                bPf2.pFY("success", this.gb);
            }
        } catch (Throwable unused) {
        }
    }

    public gb(ax axVar, BPf bPf) {
        this.gb = axVar;
        this.pFY = bPf;
    }

    public void gb(int i, String str, Throwable th) {
        try {
            BPf bPf = this.pFY;
            if (bPf != null) {
                bPf.gb("failed", this.gb);
            }
            String strCJb = this.gb.CJb();
            Map<String, List<ax>> mapId = this.gb.ZMn().id();
            List<ax> list = mapId.get(strCJb);
            if (list == null) {
                YM ymOfk = this.gb.Ofk();
                if (ymOfk != null) {
                    ymOfk.gb(i, str, th);
                }
            } else {
                synchronized (list) {
                    try {
                        Iterator<ax> it = list.iterator();
                        while (it.hasNext()) {
                            YM ymOfk2 = it.next().Ofk();
                            if (ymOfk2 != null) {
                                ymOfk2.toString();
                                ymOfk2.gb(i, str, th);
                            }
                        }
                        list.clear();
                        mapId.remove(strCJb);
                    } finally {
                    }
                }
            }
            BPf bPf2 = this.pFY;
            if (bPf2 != null) {
                bPf2.pFY("failed", this.gb);
            }
        } catch (Throwable unused) {
        }
    }
}
