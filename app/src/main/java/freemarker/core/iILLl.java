package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.utility.DateUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: renamed from: freemarker.core.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iILLl extends AbstractC3301llI {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final boolean f14951ili11;

    public iILLl(Boolean bool, int i, boolean z) {
        super(bool, i);
        this.f14951ili11 = z;
    }

    @Override // freemarker.core.I11li1
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9436iliiL(Date date, int i, Environment environment) throws _MiscTemplateException {
        boolean z;
        boolean z2;
        TimeZone timeZoneLL;
        m9786i(i);
        if (i != 1) {
            z = true;
        } else {
            z = false;
        }
        if (i != 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zL1li1 = L1li1(date, i, environment);
        int i2 = this.f29675i1;
        if (this.f14951ili11) {
            timeZoneLL = DateUtil.f29818IL1Iii;
        } else if (environment.m9380iiIiiL(date.getClass())) {
            timeZoneLL = environment.m9321lIIiIlL();
        } else {
            timeZoneLL = environment.LL();
        }
        return new SimpleScalar(DateUtil.ILil(date, z, z2, zL1li1, i2, timeZoneLL, environment.Li1iLi()));
    }
}
