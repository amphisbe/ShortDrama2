package com.bytedance.sdk.component.adexpress.dynamic.gq;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class id {
    public float gb;
    public float pFY;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            id idVar = (id) obj;
            if (Float.compare(idVar.gb, this.gb) == 0 && Float.compare(idVar.pFY, this.pFY) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.gb), Float.valueOf(this.pFY)});
    }

    public id(float f, float f2) {
        this.gb = f;
        this.pFY = f2;
    }
}
