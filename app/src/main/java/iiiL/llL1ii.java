package iiiL;

import com.safedk.android.analytics.brandsafety.m;
import org.greenrobot.eclipse.jdt.core.Ll1;

/* JADX INFO: renamed from: iiiL.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llL1ii implements Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30275IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30276ILil;

    public boolean equals(Object obj) {
        if (!(obj instanceof llL1ii)) {
            return false;
        }
        llL1ii lll1ii = (llL1ii) obj;
        return this.f30275IL1Iii.equals(lll1ii.f30275IL1Iii) && this.f30276ILil.equals(lll1ii.f30276ILil);
    }

    @Override // org.greenrobot.eclipse.jdt.core.Ll1
    public String getName() {
        return this.f30275IL1Iii;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Ll1
    public String getValue() {
        return this.f30276ILil;
    }

    public int hashCode() {
        return p172ll1lLI.LlLI1.IL1Iii(this.f30275IL1Iii.hashCode(), this.f30276ILil.hashCode());
    }

    public String toString() {
        return String.valueOf(this.f30275IL1Iii) + m.ae + this.f30276ILil;
    }

    public llL1ii(String str, String str2) {
        this.f30275IL1Iii = str;
        this.f30276ILil = str2;
    }
}
