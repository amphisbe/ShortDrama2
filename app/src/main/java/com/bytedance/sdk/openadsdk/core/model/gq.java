package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq {

    @NonNull
    private com.bytedance.sdk.openadsdk.core.Rct.gq gb = new com.bytedance.sdk.openadsdk.core.Rct.gq();
    private Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> pFY = new HashSet();

    @NonNull
    public com.bytedance.sdk.openadsdk.core.Rct.gq gb() {
        return this.gb;
    }

    public Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> pFY() {
        return this.pFY;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Rct.gq gqVar) {
        if (gqVar == null) {
            gqVar = new com.bytedance.sdk.openadsdk.core.Rct.gq();
        }
        this.gb = gqVar;
    }

    public void pFY(Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        this.pFY.addAll(set);
    }

    public void gb(Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> set) {
        this.pFY = set;
    }

    public void gb(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.gb(bwt);
        }
    }
}
