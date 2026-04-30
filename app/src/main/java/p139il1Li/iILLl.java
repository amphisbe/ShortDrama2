package p139il1Li;

import android.graphics.Point;
import androidx.collection.IL1Iii;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i丨l1Li.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class iILLl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30853I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Point f30854IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f30855ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f30856Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f16617IL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iILLl)) {
            return false;
        }
        iILLl iilll = (iILLl) obj;
        return Intrinsics.areEqual(this.f30854IL1Iii, iilll.f30854IL1Iii) && this.f30855ILil == iilll.f30855ILil && Intrinsics.areEqual(this.f30853I1I, iilll.f30853I1I) && Intrinsics.areEqual(this.f16617IL, iilll.f16617IL) && this.f30856Ilil == iilll.f30856Ilil;
    }

    public iILLl(Point screenSize, long j, String appId, String deviceType, int i) {
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        this.f30854IL1Iii = screenSize;
        this.f30855ILil = j;
        this.f30853I1I = appId;
        this.f16617IL = deviceType;
        this.f30856Ilil = i;
    }

    public final String I1I() {
        return this.f16617IL;
    }

    public final String IL1Iii() {
        return this.f30853I1I;
    }

    public final long ILil() {
        return this.f30855ILil;
    }

    public final int Ilil() {
        return this.f30856Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Point m11103IL() {
        return this.f30854IL1Iii;
    }

    public final int hashCode() {
        return this.f30856Ilil + ((this.f16617IL.hashCode() + ((this.f30853I1I.hashCode() + ((IL1Iii.IL1Iii(this.f30855ILil) + (this.f30854IL1Iii.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("BackendSetupInfo(screenSize=");
        sbIL1Iii.append(this.f30854IL1Iii);
        sbIL1Iii.append(", appVersion=");
        sbIL1Iii.append(this.f30855ILil);
        sbIL1Iii.append(", appId=");
        sbIL1Iii.append(this.f30853I1I);
        sbIL1Iii.append(", deviceType=");
        sbIL1Iii.append(this.f16617IL);
        sbIL1Iii.append(", targetSDKVersion=");
        sbIL1Iii.append(this.f30856Ilil);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }
}
