package freemarker.core;

import freemarker.template.TemplateModelException;
import freemarker.template.utility.DateUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: renamed from: freemarker.core.llIl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC3302llIl extends LLi1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f29677I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AbstractC3297li f29678IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Environment f29679ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final TimeZone f29680Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f14878IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f14879IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Boolean f14880iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Boolean f14881lLi1LL;

    public abstract String ILL();

    /* JADX INFO: renamed from: IL丨丨l */
    public abstract Date mo9453ILl(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii);

    @Override // freemarker.core.LLi1
    public boolean Ilil() {
        return true;
    }

    @Override // freemarker.core.LLi1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean mo9787IL() {
        return false;
    }

    /* JADX INFO: renamed from: I丨iL */
    public abstract String mo9454IiL(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, DateUtil.ILil iLil);

    public abstract Date Lil(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii);

    public abstract Date LlLI1(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii);

    /* JADX INFO: renamed from: Ll丨1 */
    public abstract boolean mo9455Ll1();

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public abstract String mo9456L11I();

    /* JADX INFO: renamed from: 丨il */
    public abstract String mo9457il();

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0151 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AbstractC3302llIl(java.lang.String r17, int r18, int r19, boolean r20, java.util.TimeZone r21, freemarker.core.AbstractC3297li r22, freemarker.core.Environment r23) throws freemarker.core.UnknownDateTypeFormattingUnsupportedException, freemarker.core.InvalidFormatParametersException {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.AbstractC3302llIl.<init>(java.lang.String, int, int, boolean, java.util.TimeZone, freemarker.core.li丨, freemarker.core.Environment):void");
    }

    @Override // freemarker.core.AbstractC3295lii1
    public final String IL1Iii() {
        int i = this.f29677I1I;
        return i != 1 ? i != 2 ? i != 3 ? "<error: wrong format dateType>" : mo9457il() : mo9456L11I() : ILL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m9788iILLL1(Boolean bool) throws InvalidFormatParametersException {
        if (bool != Boolean.FALSE) {
            throw new InvalidFormatParametersException("The UTC usage option was already set earlier.");
        }
    }

    @Override // freemarker.core.LLi1
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Date mo9790lLi1LL(String str, int i) throws UnparsableValueException {
        DateUtil.IL1Iii iL1IiiILil = this.f29678IL1Iii.ILil(this.f29679ILil);
        TimeZone timeZone = this.f14881lLi1LL != Boolean.FALSE ? DateUtil.f29818IL1Iii : this.f29680Ilil;
        try {
            if (i == 2) {
                return mo9453ILl(str, timeZone, iL1IiiILil);
            }
            if (i == 1) {
                return LlLI1(str, timeZone, iL1IiiILil);
            }
            if (i == 3) {
                return Lil(str, timeZone, iL1IiiILil);
            }
            throw new BugException("Unexpected date type: " + i);
        } catch (DateUtil.DateParseException e) {
            throw new UnparsableValueException(e.getMessage(), e);
        }
    }

    @Override // freemarker.core.LLi1
    public final String I1I(freemarker.template.I11li1 i11li1) throws TemplateModelException {
        boolean z;
        boolean z2;
        Boolean bool;
        TimeZone timeZone;
        Date dateIL1Iii = LIii1II.IL1Iii(i11li1);
        int i = this.f29677I1I;
        boolean zBooleanValue = false;
        boolean z3 = true;
        boolean z4 = true;
        if (i == 1) {
            z3 = false;
        }
        if (i != 2) {
            z = true;
        } else {
            z = true;
            z4 = false;
        }
        Boolean bool2 = this.f14880iILLL1;
        if (bool2 == null) {
            if (!this.f14878IL) {
                z2 = z;
            }
            int i2 = this.f14879IiL;
            bool = this.f14881lLi1LL;
            if (bool == null ? bool.booleanValue() : !this.f14878IL) {
                timeZone = DateUtil.f29818IL1Iii;
            }
            return mo9454IiL(dateIL1Iii, z3, z4, z2, i2, timeZone, this.f29678IL1Iii.I1I(this.f29679ILil));
        }
        zBooleanValue = bool2.booleanValue();
        z2 = zBooleanValue;
        int i22 = this.f14879IiL;
        bool = this.f14881lLi1LL;
        timeZone = bool == null ? this.f29680Ilil : this.f29680Ilil;
        return mo9454IiL(dateIL1Iii, z3, z4, z2, i22, timeZone, this.f29678IL1Iii.I1I(this.f29679ILil));
    }
}
