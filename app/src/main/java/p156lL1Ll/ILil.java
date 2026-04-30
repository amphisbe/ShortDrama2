package p156lL1Ll;

import java.util.function.Supplier;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil implements Supplier {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f31101I1I = -1;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f31102IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public L11I f31103ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Supplier f16930IL;

    public IL I1I() {
        return this.f31102IL1Iii.IL1Iii();
    }

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public L11I get() {
        long jILL = this.f31102IL1Iii.ILL();
        if (this.f31101I1I == jILL) {
            return this.f31103ILil;
        }
        L11I l11i = (L11I) this.f16930IL.get();
        this.f31101I1I = jILL;
        this.f31103ILil = l11i;
        return l11i;
    }

    public IiL ILil() {
        return this.f31102IL1Iii;
    }

    public ILil(IiL iiL, Supplier supplier) {
        this.f31102IL1Iii = iiL;
        this.f16930IL = supplier;
    }
}
