package p18811;

/* JADX INFO: renamed from: 丨11.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IiL extends iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public double f32986I1I;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Double.doubleToLongBits(this.f32986I1I) == Double.doubleToLongBits(((IiL) obj).f32986I1I);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static iILLL1 m15581l1IIi1(double d) {
        return new IiL(d);
    }

    @Override // p18811.iILLL1
    public byte ILil() {
        return (byte) this.f32986I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: I丨L */
    public char mo15560IL() {
        return (char) this.f32986I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public short mo15561L111() {
        return (short) this.f32986I1I;
    }

    @Override // p18811.iILLL1
    public long LL1IL() {
        return (long) this.f32986I1I;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f32986I1I);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: lI丨II */
    public int mo15562lIII() {
        return (int) this.f32986I1I;
    }

    public String toString() {
        if (this == iILLL1.f32995IL1Iii) {
            return "(Constant) NotAConstant";
        }
        return "(double)" + this.f32986I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨l丨 */
    public double mo15563l() {
        return this.f32986I1I;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨 */
    public int mo15564() {
        return 8;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public String mo15565LLlI1() {
        return String.valueOf(this.f32986I1I);
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public float mo155661() {
        return (float) this.f32986I1I;
    }

    public IiL(double d) {
        this.f32986I1I = d;
    }
}
