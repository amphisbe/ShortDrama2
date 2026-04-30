package p18811;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL1Iii extends iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f32951I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final IL1Iii f19089IL = new IL1Iii(true);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final IL1Iii f32950Ilil = new IL1Iii(false);

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨 */
    public int mo15564() {
        return 5;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static iILLL1 m15567l1IIi1(boolean z) {
        return z ? f19089IL : f32950Ilil;
    }

    @Override // p18811.iILLL1
    public boolean IL1Iii() {
        return this.f32951I1I;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return this.f32951I1I ? 1231 : 1237;
    }

    public String toString() {
        return "(boolean)" + this.f32951I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public String mo15565LLlI1() {
        return String.valueOf(this.f32951I1I);
    }

    public IL1Iii(boolean z) {
        this.f32951I1I = z;
    }
}
