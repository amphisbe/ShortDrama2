package p070Ll1;

import androidx.core.util.Pair;

/* JADX INFO: renamed from: Ll丨1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Object f23330IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object f23331ILil;

    public static boolean IL1Iii(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void ILil(Object obj, Object obj2) {
        this.f23330IL1Iii = obj;
        this.f23331ILil = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return IL1Iii(pair.first, this.f23330IL1Iii) && IL1Iii(pair.second, this.f23331ILil);
    }

    public int hashCode() {
        Object obj = this.f23330IL1Iii;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f23331ILil;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f23330IL1Iii + " " + this.f23331ILil + "}";
    }
}
