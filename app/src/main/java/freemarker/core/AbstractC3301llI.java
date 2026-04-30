package freemarker.core;

import freemarker.template.IIiI;
import java.sql.Time;
import java.util.Date;

/* JADX INFO: renamed from: freemarker.core.llI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC3301llI extends I11li1 {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final int f29675i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final Boolean f29676iIilII1;

    public boolean L1li1(Date date, int i, Environment environment) {
        if (i == 2) {
            return false;
        }
        Boolean bool = this.f29676iIilII1;
        return bool != null ? bool.booleanValue() : !(date instanceof Time) || IIiI.m9933il(this) < IIiI.f15064IL;
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public void m9786i(int i) throws _MiscTemplateException {
        if (i == 0) {
            throw new _MiscTemplateException(new C3305ll("The value of the following has unknown date type, but ?", this.f14705iI1iI, " needs a value where it's known if it's a date (no time part), time, or date-time value:").ILil(this.f29568LLL).m9797IiL("Use ?date, ?time, or ?datetime to tell FreeMarker the exact type."));
        }
    }

    public AbstractC3301llI(Boolean bool, int i) {
        this.f29676iIilII1 = bool;
        this.f29675i1 = i;
    }
}
