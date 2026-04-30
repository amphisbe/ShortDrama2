package p139il1Li;

import io.adjoe.sdk.internal.ILil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i丨l1Li.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class iI1iI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f30831IL1Iii;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iI1iI) && Intrinsics.areEqual(this.f30831IL1Iii, ((iI1iI) obj).f30831IL1Iii);
    }

    public final int hashCode() {
        ILil iLil = this.f30831IL1Iii;
        if (iLil == null) {
            return 0;
        }
        return iLil.hashCode();
    }

    public final String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("EventConfigs(timedRewardMultiplierConfig=");
        sbIL1Iii.append(this.f30831IL1Iii);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }

    public iI1iI(ILil iLil) {
        this.f30831IL1Iii = iLil;
    }
}
