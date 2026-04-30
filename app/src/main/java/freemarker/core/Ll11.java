package freemarker.core;

import freemarker.template.IIi;
import java.text.NumberFormat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Ll11 extends ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f29559IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final NumberFormat f29560ILil;

    @Override // freemarker.core.I1ILII1
    /* JADX INFO: renamed from: I丨L */
    public boolean mo9452IL() {
        return true;
    }

    @Override // freemarker.core.AbstractC3295lii1
    public String IL1Iii() {
        return this.f29559IL1Iii;
    }

    @Override // freemarker.core.ILL
    public String Ilil(Number number) throws UnformattableValueException {
        try {
            return this.f29560ILil.format(number);
        } catch (ArithmeticException e) {
            throw new UnformattableValueException("This format can't format the " + number + " number. Reason: " + e.getMessage(), e);
        }
    }

    public Ll11(NumberFormat numberFormat, String str) {
        this.f29559IL1Iii = str;
        this.f29560ILil = numberFormat;
    }

    @Override // freemarker.core.I1ILII1
    public String I1I(IIi iIi) {
        return Ilil(LIii1II.ILil(iIi));
    }
}
