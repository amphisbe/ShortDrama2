package iI11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I11li1 implements LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f29864IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29865ILil;

    public boolean equals(Object obj) {
        if (obj instanceof LlLI1) {
            LlLI1 llLI1 = (LlLI1) obj;
            if (llLI1.getOffset() == this.f29864IL1Iii && llLI1.getLength() == this.f29865ILil) {
                return true;
            }
        }
        return false;
    }

    @Override // iI11.LlLI1
    public int getLength() {
        return this.f29865ILil;
    }

    @Override // iI11.LlLI1
    public int getOffset() {
        return this.f29864IL1Iii;
    }

    public int hashCode() {
        return (this.f29864IL1Iii << 24) | (this.f29865ILil << 16);
    }

    public String toString() {
        return "offset: " + this.f29864IL1Iii + ", length: " + this.f29865ILil;
    }

    public I11li1(int i, int i2) {
        this.f29864IL1Iii = i;
        this.f29865ILil = i2;
    }
}
