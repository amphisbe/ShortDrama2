package com.bytedance.sdk.component.gb;

import com.bytedance.sdk.component.gb.BPf;
import com.bytedance.sdk.component.gb.ED;
import com.bytedance.sdk.component.gb.eo;
import com.bytedance.sdk.component.gb.gq;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
class Czi implements ED.gb {
    private final Db Czi;
    private final com.bytedance.sdk.component.gb.gb LQ;
    private final boolean Ofk;
    private final Ofk gb;
    private final boolean id;
    private final CJb pFY;
    private final Map<String, pFY> ax = new HashMap();
    private final Map<String, gq.pFY> gq = new HashMap();
    private final List<YM> jK = new ArrayList();
    private final Set<gq> cHk = new HashSet();

    public static final class gb {
        boolean gb;
        String pFY;

        private gb(boolean z, String str) {
            this.gb = z;
            this.pFY = str;
        }
    }

    private bwT pFY(String str, pFY pfy) {
        return this.id ? bwT.PRIVATE : this.pFY.gb(this.Ofk, str, pfy);
    }

    public gb gb(YM ym, cHk chk) throws Exception {
        pFY pfy = this.ax.get(ym.gq);
        if (pfy != null) {
            try {
                bwT bwtPFY = pFY(chk.pFY, pfy);
                chk.gq = bwtPFY;
                if (bwtPFY == null) {
                    ym.toString();
                    throw new fw(-1);
                }
                if (pfy instanceof jK) {
                    ym.toString();
                    return gb(ym, (jK) pfy, chk);
                }
                if (pfy instanceof ax) {
                    ym.toString();
                    return gb(ym, (ax) pfy, bwtPFY);
                }
            } catch (eo.gb unused) {
                ym.toString();
                this.jK.add(ym);
                return new gb(false, Wm.gb());
            }
        }
        gq.pFY pfy2 = this.gq.get(ym.gq);
        if (pfy2 == null) {
            ym.toString();
            return null;
        }
        gq gqVarGb = pfy2.gb();
        gqVarGb.gb(ym.gq);
        bwT bwtPFY2 = pFY(chk.pFY, gqVarGb);
        chk.gq = bwtPFY2;
        if (bwtPFY2 != null) {
            ym.toString();
            return gb(ym, gqVarGb, chk);
        }
        ym.toString();
        gqVarGb.gq();
        throw new fw(-1);
    }

    public Czi(LQ lq, com.bytedance.sdk.component.gb.gb gbVar, eo eoVar) {
        this.LQ = gbVar;
        this.gb = lq.gq;
        CJb cJb = new CJb(eoVar, lq.Rct, lq.Db);
        this.pFY = cJb;
        cJb.gb(this);
        cJb.gb(lq.YM);
        this.Czi = lq.id;
        this.Ofk = lq.Ofk;
        this.id = lq.kf;
    }

    public void gb(String str, jK<?, ?> jKVar) {
        jKVar.gb(str);
        this.ax.put(str, jKVar);
    }

    public void gb(String str, gq.pFY pfy) {
        this.gq.put(str, pfy);
    }

    public void gb() {
        Iterator<gq> it = this.cHk.iterator();
        while (it.hasNext()) {
            it.next().jK();
        }
        this.cHk.clear();
        this.ax.clear();
        this.gq.clear();
        this.pFY.pFY(this);
    }

    private gb gb(YM ym, jK jKVar, cHk chk) throws Exception {
        return new gb(true, Wm.gb(this.gb.gb(jKVar.gb(gb(ym.jK, (pFY) jKVar), chk))));
    }

    private gb gb(final YM ym, final gq gqVar, cHk chk) throws Exception {
        this.cHk.add(gqVar);
        gqVar.gb(gb(ym.jK, gqVar), chk, new gq.gb() { // from class: com.bytedance.sdk.component.gb.Czi.1
            @Override // com.bytedance.sdk.component.gb.gq.gb
            public void gb(Object obj) {
                if (Czi.this.LQ == null) {
                    return;
                }
                Czi.this.LQ.pFY(Wm.gb(Czi.this.gb.gb(obj)), ym);
                Czi.this.cHk.remove(gqVar);
            }

            @Override // com.bytedance.sdk.component.gb.gq.gb
            public void gb(Throwable th) {
                if (Czi.this.LQ == null) {
                    return;
                }
                Czi.this.LQ.pFY(Wm.gb(th), ym);
                Czi.this.cHk.remove(gqVar);
            }
        });
        return new gb(false, Wm.gb());
    }

    private gb gb(final YM ym, ax axVar, bwT bwt) throws Exception {
        new BPf(ym.gq, bwt, new BPf.gb() { // from class: com.bytedance.sdk.component.gb.Czi.2
        });
        return new gb(false, Wm.gb());
    }

    private Object gb(String str, pFY pfy) throws JSONException {
        return this.gb.gb(str, gb(pfy)[0]);
    }

    private static Type[] gb(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
