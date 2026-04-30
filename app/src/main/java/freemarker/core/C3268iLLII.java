package freemarker.core;

import freemarker.template.utility.DateUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: renamed from: freemarker.core.iLLI丨I, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class C3268iLLII extends AbstractC3302llIl {
    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo9455Ll1() {
        return true;
    }

    @Override // freemarker.core.AbstractC3302llIl
    public String ILL() {
        return "W3C XML Schema time";
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public String mo9456L11I() {
        return "W3C XML Schema date";
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: 丨il */
    public String mo9457il() {
        return "W3C XML Schema dateTime";
    }

    public C3268iLLII(String str, int i, int i2, boolean z, TimeZone timeZone, AbstractC3297li abstractC3297li, Environment environment) {
        super(str, i, i2, z, timeZone, abstractC3297li, environment);
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: IL丨丨l */
    public Date mo9453ILl(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii) {
        return DateUtil.LlLI1(str, timeZone, iL1Iii);
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: I丨iL */
    public String mo9454IiL(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, DateUtil.ILil iLil) {
        return DateUtil.m9960IL(date, z, z2, z3, i, timeZone, iLil);
    }

    @Override // freemarker.core.AbstractC3302llIl
    public Date Lil(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii) {
        return DateUtil.m9967llL1ii(str, timeZone, iL1Iii);
    }

    @Override // freemarker.core.AbstractC3302llIl
    public Date LlLI1(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii) {
        return DateUtil.m9966lIlii(str, timeZone, iL1Iii);
    }
}
