package p235i;

import java.util.List;

/* JADX INFO: renamed from: 丨i.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class L11I extends LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f33492IL1Iii;

    @Override // p235i.LlLI1
    public List I1I() {
        return this.f33492IL1Iii;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LlLI1) {
            return this.f33492IL1Iii.equals(((LlLI1) obj).I1I());
        }
        return false;
    }

    public int hashCode() {
        return this.f33492IL1Iii.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f33492IL1Iii + "}";
    }

    public L11I(List list) {
        if (list != null) {
            this.f33492IL1Iii = list;
            return;
        }
        throw new NullPointerException("Null logRequests");
    }
}
