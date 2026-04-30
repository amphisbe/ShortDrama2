package p042L1ll;

import freemarker.template.I11li1;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import p082LlllL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIi1 extends IL implements I11li1 {

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ILil f1176iI1iI = new IL1Iii();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final int f22286LLL;

    public static class IL1Iii implements ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new iIi1((Date) obj, (iILLL1) interfaceC3344ILl);
        }
    }

    @Override // freemarker.template.I11li1
    public int I11li1() {
        return this.f22286LLL;
    }

    @Override // freemarker.template.I11li1
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Date mo1758il() {
        return (Date) this.f1142ill;
    }

    public iIi1(Date date, iILLL1 iilll1) {
        super(date, iilll1);
        if (date instanceof java.sql.Date) {
            this.f22286LLL = 2;
            return;
        }
        if (date instanceof Time) {
            this.f22286LLL = 1;
        } else if (date instanceof Timestamp) {
            this.f22286LLL = 3;
        } else {
            this.f22286LLL = iilll1.Lil();
        }
    }
}
