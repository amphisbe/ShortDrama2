package iiiL;

import org.greenrobot.eclipse.jdt.core.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class i1 implements L111 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f30234I1I = 14;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30235IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object f30236ILil;

    public boolean equals(Object obj) {
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        if (this.f30234I1I == i1Var.f30234I1I && this.f30235IL1Iii.equals(i1Var.f30235IL1Iii)) {
            Object obj2 = this.f30236ILil;
            Object obj3 = i1Var.f30236ILil;
            if (obj2 == obj3) {
                return true;
            }
            if (obj2 != null && obj2.equals(obj3)) {
                return true;
            }
            Object obj4 = this.f30236ILil;
            if (obj4 instanceof Object[]) {
                Object obj5 = i1Var.f30236ILil;
                if ((obj5 instanceof Object[]) && p172ll1lLI.LlLI1.m13634IiL((Object[]) obj4, (Object[]) obj5)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f30235IL1Iii;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        Object obj = this.f30236ILil;
        return ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.f30234I1I;
    }

    public i1(String str) {
        this.f30235IL1Iii = str;
    }
}
