package p228LillIL;

import com.google.android.gms.common.internal.Objects;
import com.mbridge.msdk.mbbid.out.BidResponsed;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f33426IL1Iii;

    public boolean equals(Object obj) {
        if (obj instanceof ILil) {
            return Objects.equal(this.f33426IL1Iii, ((ILil) obj).f33426IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f33426IL1Iii);
    }

    public ILil(String str) {
        this.f33426IL1Iii = str;
    }

    public String toString() {
        return Objects.toStringHelper(this).add(BidResponsed.KEY_TOKEN, this.f33426IL1Iii).toString();
    }
}
