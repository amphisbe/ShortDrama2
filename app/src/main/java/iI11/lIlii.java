package iI11;

/* JADX INFO: renamed from: iI11.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lIlii implements LlLI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f29903I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f29904IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29905ILil;

    public lIlii(int i, int i2, String str) {
        this.f29904IL1Iii = i;
        this.f29905ILil = (i2 - i) + 1;
        this.f29903I1I = str;
    }

    @Override // iI11.LlLI1
    public int getLength() {
        return this.f29905ILil;
    }

    @Override // iI11.LlLI1
    public int getOffset() {
        return this.f29904IL1Iii;
    }

    public String toString() {
        return "Line [offset: " + this.f29904IL1Iii + ", length: " + this.f29905ILil + ", delimiter: '" + this.f29903I1I + "']";
    }

    public lIlii(int i, int i2) {
        this.f29904IL1Iii = i;
        this.f29905ILil = i2;
        this.f29903I1I = null;
    }
}
