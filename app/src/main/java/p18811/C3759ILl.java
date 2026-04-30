package p18811;

/* JADX INFO: renamed from: 丨11.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3759ILl extends iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f32954I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final C3759ILl f19090IL = new C3759ILl(0);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final C3759ILl f32953Ilil = new C3759ILl(Long.MIN_VALUE);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f32954I1I == ((C3759ILl) obj).f32954I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨 */
    public int mo15564() {
        return 7;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static iILLL1 m15569l1IIi1(long j) {
        return j == 0 ? f19090IL : j == Long.MIN_VALUE ? f32953Ilil : new C3759ILl(j);
    }

    @Override // p18811.iILLL1
    public byte ILil() {
        return (byte) this.f32954I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: I丨L */
    public char mo15560IL() {
        return (char) this.f32954I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public short mo15561L111() {
        return (short) this.f32954I1I;
    }

    @Override // p18811.iILLL1
    public long LL1IL() {
        return this.f32954I1I;
    }

    public int hashCode() {
        long j = this.f32954I1I;
        return (int) (j ^ (j >>> 32));
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: lI丨II */
    public int mo15562lIII() {
        return (int) this.f32954I1I;
    }

    public String toString() {
        return "(long)" + this.f32954I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨l丨 */
    public double mo15563l() {
        return this.f32954I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public String mo15565LLlI1() {
        return String.valueOf(this.f32954I1I);
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public float mo155661() {
        return this.f32954I1I;
    }

    public C3759ILl(long j) {
        this.f32954I1I = j;
    }
}
