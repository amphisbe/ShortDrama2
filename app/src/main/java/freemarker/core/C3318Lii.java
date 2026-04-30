package freemarker.core;

import java.io.IOException;
import java.io.Writer;
import java.text.NumberFormat;
import java.util.Locale;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.丨Lii, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C3318Lii extends IIllLll1 {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ii111i f14944ILLIi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public volatile IL1Iii f14945LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final int f29718i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final int f29719iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final i1IlIiLI f14946ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final boolean f14947li11;

    public C3318Lii(ii111i ii111iVar, i1IlIiLI i1iliili) {
        this.f14944ILLIi = ii111iVar;
        this.f14947li11 = false;
        this.f29719iIilII1 = 0;
        this.f29718i1 = 0;
        this.f14946ili11 = i1iliili;
    }

    @Override // freemarker.core.LLil1iI
    public boolean LII() {
        return true;
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: 丨1丨iIl */
    public boolean mo95311iIl() {
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 3;
    }

    /* JADX INFO: renamed from: freemarker.core.丨Lii$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final NumberFormat f29720IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Locale f29721ILil;

        public IL1Iii(NumberFormat numberFormat, Locale locale) {
            this.f29720IL1Iii = numberFormat;
            this.f29721ILil = locale;
        }
    }

    @Override // freemarker.core.IIllLll1
    public String IIi1II(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder("#{");
        String strMo9438L111 = this.f14944ILLIi.mo9438L111();
        if (z2) {
            strMo9438L111 = IIi.ILil(strMo9438L111, '\"');
        }
        sb.append(strMo9438L111);
        if (this.f14947li11) {
            sb.append(" ; ");
            sb.append("m");
            sb.append(this.f29719iIilII1);
            sb.append("M");
            sb.append(this.f29718i1);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14926LLlI1;
        }
        if (i == 1) {
            return C3310ILlLl.f14915l1IIi1;
        }
        if (i == 2) {
            return C3310ILlLl.f14911L1l;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.IIllLll1
    /* JADX INFO: renamed from: L1li1, reason: merged with bridge method [inline-methods] */
    public String mo9471iliiL(Environment environment) {
        Number numberM98311 = this.f14944ILLIi.m98311(environment);
        IL1Iii iL1Iii = this.f14945LIl;
        if (iL1Iii == null || !iL1Iii.f29721ILil.equals(environment.iI())) {
            synchronized (this) {
                try {
                    iL1Iii = this.f14945LIl;
                    if (iL1Iii == null || !iL1Iii.f29721ILil.equals(environment.iI())) {
                        NumberFormat numberInstance = NumberFormat.getNumberInstance(environment.iI());
                        if (this.f14947li11) {
                            numberInstance.setMinimumFractionDigits(this.f29719iIilII1);
                            numberInstance.setMaximumFractionDigits(this.f29718i1);
                        } else {
                            numberInstance.setMinimumFractionDigits(0);
                            numberInstance.setMaximumFractionDigits(50);
                        }
                        numberInstance.setGroupingUsed(false);
                        this.f14945LIl = new IL1Iii(numberInstance, environment.iI());
                        iL1Iii = this.f14945LIl;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return iL1Iii.f29720IL1Iii.format(numberM98311);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#{...}";
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14944ILLIi;
        }
        if (i == 1) {
            if (this.f14947li11) {
                return Integer.valueOf(this.f29719iIilII1);
            }
            return null;
        }
        if (i != 2) {
            throw new IndexOutOfBoundsException();
        }
        if (this.f14947li11) {
            return Integer.valueOf(this.f29718i1);
        }
        return null;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws IOException {
        String strMo9471iliiL = mo9471iliiL(environment);
        Writer writerM9359II1LL = environment.m9359II1LL();
        i1IlIiLI i1iliili = this.f14946ili11;
        if (i1iliili != null) {
            i1iliili.Lil(strMo9471iliiL, writerM9359II1LL);
            return null;
        }
        writerM9359II1LL.write(strMo9471iliiL);
        return null;
    }

    public C3318Lii(ii111i ii111iVar, int i, int i2, i1IlIiLI i1iliili) {
        this.f14944ILLIi = ii111iVar;
        this.f14947li11 = true;
        this.f29719iIilII1 = i;
        this.f29718i1 = i2;
        this.f14946ili11 = i1iliili;
    }
}
