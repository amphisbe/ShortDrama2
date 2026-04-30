package p009IL11L;

import android.content.Context;
import p133iLI.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ILil extends iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f21255I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f21256IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f21257ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f194IL;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iILLL1) {
            iILLL1 iilll1 = (iILLL1) obj;
            if (this.f21256IL1Iii.equals(iilll1.ILil()) && this.f21257ILil.equals(iilll1.Ilil()) && this.f21255I1I.equals(iilll1.mo276IL()) && this.f194IL.equals(iilll1.I1I())) {
                return true;
            }
        }
        return false;
    }

    @Override // p009IL11L.iILLL1
    public String I1I() {
        return this.f194IL;
    }

    @Override // p009IL11L.iILLL1
    public Context ILil() {
        return this.f21256IL1Iii;
    }

    @Override // p009IL11L.iILLL1
    public IL1Iii Ilil() {
        return this.f21257ILil;
    }

    @Override // p009IL11L.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii mo276IL() {
        return this.f21255I1I;
    }

    public int hashCode() {
        return ((((((this.f21256IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f21257ILil.hashCode()) * 1000003) ^ this.f21255I1I.hashCode()) * 1000003) ^ this.f194IL.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f21256IL1Iii + ", wallClock=" + this.f21257ILil + ", monotonicClock=" + this.f21255I1I + ", backendName=" + this.f194IL + "}";
    }

    public ILil(Context context, IL1Iii iL1Iii, IL1Iii iL1Iii2, String str) {
        if (context != null) {
            this.f21256IL1Iii = context;
            if (iL1Iii != null) {
                this.f21257ILil = iL1Iii;
                if (iL1Iii2 != null) {
                    this.f21255I1I = iL1Iii2;
                    if (str != null) {
                        this.f194IL = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }
}
