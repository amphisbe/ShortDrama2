package p18811;

/* JADX INFO: renamed from: 丨11.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class L11I extends iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public float f32994I1I;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Float.floatToIntBits(this.f32994I1I) == Float.floatToIntBits(((L11I) obj).f32994I1I);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static iILLL1 m15584l1IIi1(float f) {
        return new L11I(f);
    }

    @Override // p18811.iILLL1
    public byte ILil() {
        return (byte) this.f32994I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: I丨L */
    public char mo15560IL() {
        return (char) this.f32994I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public short mo15561L111() {
        return (short) this.f32994I1I;
    }

    @Override // p18811.iILLL1
    public long LL1IL() {
        return (long) this.f32994I1I;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f32994I1I);
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: lI丨II */
    public int mo15562lIII() {
        return (int) this.f32994I1I;
    }

    public String toString() {
        return "(float)" + this.f32994I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨l丨 */
    public double mo15563l() {
        return this.f32994I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨 */
    public int mo15564() {
        return 9;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public String mo15565LLlI1() {
        return String.valueOf(this.f32994I1I);
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public float mo155661() {
        return this.f32994I1I;
    }

    public L11I(float f) {
        this.f32994I1I = f;
    }
}
