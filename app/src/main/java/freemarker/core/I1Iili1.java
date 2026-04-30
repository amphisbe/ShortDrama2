package freemarker.core;

import freemarker.template.utility.DateUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class I1Iili1 extends AbstractC3302llIl {
    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean mo9455Ll1() {
        return false;
    }

    @Override // freemarker.core.AbstractC3302llIl
    public String ILL() {
        return "ISO 8601 (subset) time";
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String mo9454IiL(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, DateUtil.ILil iLil) {
        return DateUtil.ILil(date, z, z2, z2 && z3, i, timeZone, iLil);
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String mo9456L11I() {
        return "ISO 8601 (subset) date";
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String mo9457il() {
        return "ISO 8601 (subset) date-time";
    }

    public I1Iili1(String str, int i, int i2, boolean z, TimeZone timeZone, AbstractC3297li abstractC3297li, Environment environment) {
        super(str, i, i2, z, timeZone, abstractC3297li, environment);
    }

    @Override // freemarker.core.AbstractC3302llIl
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public Date mo9453ILl(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii) {
        return DateUtil.ILL(str, timeZone, iL1Iii);
    }

    @Override // freemarker.core.AbstractC3302llIl
    public Date Lil(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii) {
        return DateUtil.m9962Ll1(str, timeZone, iL1Iii);
    }

    @Override // freemarker.core.AbstractC3302llIl
    public Date LlLI1(String str, TimeZone timeZone, DateUtil.IL1Iii iL1Iii) {
        return DateUtil.m9965lIiI(str, timeZone, iL1Iii);
    }
}
