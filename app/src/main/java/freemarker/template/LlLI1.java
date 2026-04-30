package freemarker.template;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LlLI1 implements I11li1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Date f15083ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f15084;

    public LlLI1(java.sql.Date date) {
        this(date, 2);
    }

    public LlLI1(Time time) {
        this(time, 1);
    }

    @Override // freemarker.template.I11li1
    public int I11li1() {
        return this.f15084;
    }

    public String toString() {
        return this.f15083ill.toString();
    }

    @Override // freemarker.template.I11li1
    /* JADX INFO: renamed from: 丨il */
    public Date mo1758il() {
        return this.f15083ill;
    }

    public LlLI1(Timestamp timestamp) {
        this(timestamp, 3);
    }

    public LlLI1(Date date, int i) {
        if (date != null) {
            this.f15083ill = date;
            this.f15084 = i;
            return;
        }
        throw new IllegalArgumentException("date == null");
    }
}
