package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.L111;
import freemarker.template.SimpleNumber;
import java.math.BigInteger;

/* JADX INFO: renamed from: freemarker.core.iIl丨I, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class C3266iIlI extends AbstractC3306lll implements freemarker.template.iIi1 {

    /* JADX INFO: renamed from: freemarker.core.iIl丨I$IL1Iii */
    public class IL1Iii implements InterfaceC1030 {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public BigInteger f14722IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f14723L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public long f14724LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public boolean f14725ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f14727 = 1;

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() {
            return true;
        }

        public IL1Iii() {
            this.f14723L11 = C3266iIlI.this.I1I();
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() {
            if (this.f14725ill) {
                int i = this.f14727;
                if (i == 1) {
                    int i2 = this.f14723L11;
                    if (i2 < Integer.MAX_VALUE) {
                        this.f14723L11 = i2 + 1;
                    } else {
                        this.f14727 = 2;
                        this.f14724LlIl = ((long) i2) + 1;
                    }
                } else if (i != 2) {
                    this.f14722IIiI = this.f14722IIiI.add(BigInteger.ONE);
                } else {
                    long j = this.f14724LlIl;
                    if (j < Long.MAX_VALUE) {
                        this.f14724LlIl = j + 1;
                    } else {
                        this.f14727 = 3;
                        BigInteger bigIntegerValueOf = BigInteger.valueOf(j);
                        this.f14722IIiI = bigIntegerValueOf;
                        this.f14722IIiI = bigIntegerValueOf.add(BigInteger.ONE);
                    }
                }
            }
            this.f14725ill = true;
            int i3 = this.f14727;
            return i3 == 1 ? new SimpleNumber(this.f14723L11) : i3 == 2 ? new SimpleNumber(this.f14724LlIl) : new SimpleNumber(this.f14722IIiI);
        }
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() {
        return Integer.MAX_VALUE;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        return new IL1Iii();
    }

    public C3266iIlI(int i) {
        super(i);
    }
}
