package p263lL1;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL1Iii extends LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33962IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f33963ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LlLI1) {
            LlLI1 llLI1 = (LlLI1) obj;
            if (this.f33962IL1Iii.equals(llLI1.I1I()) && this.f33963ILil.equals(llLI1.ILil())) {
                return true;
            }
        }
        return false;
    }

    @Override // p263lL1.LlLI1
    public String I1I() {
        return this.f33962IL1Iii;
    }

    @Override // p263lL1.LlLI1
    public List ILil() {
        return this.f33963ILil;
    }

    public int hashCode() {
        return ((this.f33962IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f33963ILil.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f33962IL1Iii + ", usedDates=" + this.f33963ILil + "}";
    }

    public IL1Iii(String str, List list) {
        if (str != null) {
            this.f33962IL1Iii = str;
            if (list != null) {
                this.f33963ILil = list;
                return;
            }
            throw new NullPointerException("Null usedDates");
        }
        throw new NullPointerException("Null userAgent");
    }
}
