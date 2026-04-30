package com.bytedance.sdk.component.gb;

import android.net.Uri;
import com.bytedance.sdk.component.gb.ED;
import com.bytedance.sdk.component.gb.Is;
import com.bytedance.sdk.component.gb.eo;
import com.thinkup.core.common.n.mo;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class CJb {
    private final ED ax = ZMn.gb;
    private final Set<String> gb;
    private final eo gq;
    private Is.gb jK;
    private final Set<String> pFY;

    public final synchronized bwT gb(boolean z, String str, pFY pfy) throws eo.gb {
        Is.gb gbVar;
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            if (host == null) {
                return null;
            }
            bwT bwt = this.pFY.contains(pfy.gb()) ? bwT.PUBLIC : null;
            for (String str2 : this.gb) {
                if (uri.getHost().equals(str2) || host.endsWith(mo.ono.concat(String.valueOf(str2)))) {
                    bwt = bwT.PRIVATE;
                    break;
                }
            }
            if (bwt == null && (gbVar = this.jK) != null && gbVar.gb(str)) {
                if (this.jK.gb(str, pfy.gb())) {
                    return null;
                }
                bwt = bwT.PRIVATE;
            }
            bwT bwtGb = z ? gb(str, pfy) : pFY(str, pfy);
            return bwtGb != null ? bwtGb : bwt;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized bwT pFY(String str, pFY pfy) {
        return gb(str, pfy, false);
    }

    public void pFY(ED.gb gbVar) {
        if (this.ax != null) {
            throw null;
        }
    }

    public CJb(eo eoVar, Set<String> set, Set<String> set2) {
        this.gq = eoVar;
        if (set != null && !set.isEmpty()) {
            this.gb = new LinkedHashSet(set);
        } else {
            this.gb = new LinkedHashSet();
        }
        if (set2 != null && !set2.isEmpty()) {
            this.pFY = new LinkedHashSet(set2);
        } else {
            this.pFY = new LinkedHashSet();
        }
    }

    public final synchronized bwT gb(String str, pFY pfy) throws eo.gb {
        return gb(str, pfy, true);
    }

    public void gb(Is.gb gbVar) {
        this.jK = gbVar;
    }

    public void gb(ED.gb gbVar) {
        if (this.ax != null) {
            throw null;
        }
    }

    private bwT gb(String str, pFY pfy, boolean z) {
        if (!z || this.gq == null) {
            return null;
        }
        throw null;
    }
}
