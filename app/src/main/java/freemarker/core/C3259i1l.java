package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.i1l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3259i1l extends AbstractC3322iLL {
    @Override // freemarker.core.AbstractC3322iLL
    public String IL1Iii(Object obj) {
        if (!(obj instanceof Number)) {
            return "" + obj;
        }
        long jLongValue = ((Number) obj).longValue();
        long j = jLongValue % 10;
        if (j == 1 && jLongValue % 100 != 11) {
            return jLongValue + "st";
        }
        if (j == 2 && jLongValue % 100 != 12) {
            return jLongValue + "nd";
        }
        if (j != 3 || jLongValue % 100 == 13) {
            return jLongValue + "th";
        }
        return jLongValue + "rd";
    }

    public C3259i1l(Object obj) {
        super(obj);
    }
}
