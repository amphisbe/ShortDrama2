package com.bytedance.adsdk.pFY.ax;

import android.util.Pair;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Czi<T> {
    T gb;
    T pFY;

    private static boolean pFY(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return pFY(pair.first, this.gb) && pFY(pair.second, this.pFY);
    }

    public void gb(T t, T t2) {
        this.gb = t;
        this.pFY = t2;
    }

    public int hashCode() {
        T t = this.gb;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.pFY;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.gb + " " + this.pFY + "}";
    }
}
