package freemarker.core;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: freemarker.core.丨1ILLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1ILLL1 extends LLi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final DateFormat f29690IL1Iii;

    @Override // freemarker.core.LLi1
    public boolean Ilil() {
        return true;
    }

    @Override // freemarker.core.LLi1
    /* JADX INFO: renamed from: I丨L */
    public boolean mo9787IL() {
        return true;
    }

    @Override // freemarker.core.LLi1
    public String I1I(freemarker.template.I11li1 i11li1) {
        return this.f29690IL1Iii.format(LIii1II.IL1Iii(i11li1));
    }

    @Override // freemarker.core.AbstractC3295lii1
    public String IL1Iii() {
        DateFormat dateFormat = this.f29690IL1Iii;
        return dateFormat instanceof SimpleDateFormat ? ((SimpleDateFormat) dateFormat).toPattern() : dateFormat.toString();
    }

    @Override // freemarker.core.LLi1
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Date mo9790lLi1LL(String str, int i) throws UnparsableValueException {
        try {
            return this.f29690IL1Iii.parse(str);
        } catch (java.text.ParseException e) {
            throw new UnparsableValueException(e.getMessage(), e);
        }
    }

    public C1ILLL1(DateFormat dateFormat) {
        this.f29690IL1Iii = dateFormat;
    }
}
