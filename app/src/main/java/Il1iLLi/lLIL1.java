package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lLIL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AbstractC3741ILl f21652IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f21653ILil;

    public static boolean IL1Iii(Object obj, Object obj2) {
        return obj == obj2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lLIL1) {
            return IL1Iii(this.f21652IL1Iii, ((lLIL1) obj).f21652IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return this.f21653ILil;
    }

    public String toString() {
        return this.f21652IL1Iii.toString();
    }

    public lLIL1(AbstractC3741ILl abstractC3741ILl) {
        this.f21652IL1Iii = abstractC3741ILl;
        this.f21653ILil = abstractC3741ILl.m14784llL1();
    }
}
