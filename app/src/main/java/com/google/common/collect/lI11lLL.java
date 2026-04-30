package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lI11lLL extends AbstractC2026llL1 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Comparator[] f6961ill;

    @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.f6961ill;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lI11lLL) {
            return Arrays.equals(this.f6961ill, ((lI11lLL) obj).f6961ill);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f6961ill);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f6961ill) + ")";
    }

    public lI11lLL(Comparator comparator, Comparator comparator2) {
        this.f6961ill = new Comparator[]{comparator, comparator2};
    }
}
