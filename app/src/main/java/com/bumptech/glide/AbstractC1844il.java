package com.bumptech.glide;

import i1.IL;
import i1.iILLL1;
import p048LIl.Ll1;

/* JADX INFO: renamed from: com.bumptech.glide.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC1844il implements Cloneable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public iILLL1 f4618ill = IL.ILil();

    public final iILLL1 ILil() {
        return this.f4618ill;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC1844il) {
            return Ll1.m2063IL(this.f4618ill, ((AbstractC1844il) obj).f4618ill);
        }
        return false;
    }

    public int hashCode() {
        iILLL1 iilll1 = this.f4618ill;
        if (iilll1 != null) {
            return iilll1.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public final AbstractC1844il clone() {
        try {
            return (AbstractC1844il) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
