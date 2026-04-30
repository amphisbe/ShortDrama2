package iL;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: iL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lLi1LL implements IL {

    /* JADX INFO: renamed from: iL.l丨Li1LL$IL1Iii */
    public static class IL1Iii extends I1I {

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final Logger f15327iILLL1;

        @Override // iL.I1I
        public void I1I(String str) {
            this.f15327iILLL1.log(Level.FINE, str);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: IL丨丨l */
        public void mo10241ILl(String str, Throwable th) {
            this.f15327iILLL1.log(Level.INFO, str, th);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo10242IL(String str, Throwable th) {
            this.f15327iILLL1.log(Level.FINE, str, th);
        }

        @Override // iL.I1I
        public boolean LlLI1() {
            return this.f15327iILLL1.isLoggable(Level.FINE);
        }

        @Override // iL.I1I
        public boolean iIi1() {
            return this.f15327iILLL1.isLoggable(Level.WARNING);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo10243iILLL1(String str, Throwable th) {
            this.f15327iILLL1.log(Level.SEVERE, str, th);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: lIi丨I */
        public void mo10244lIiI(String str) {
            this.f15327iILLL1.log(Level.INFO, str);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: lI丨lii */
        public boolean mo10245lIlii() {
            return this.f15327iILLL1.isLoggable(Level.INFO);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: ll丨L1ii */
        public boolean mo10246llL1ii() {
            return this.f15327iILLL1.isLoggable(Level.SEVERE);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo10247lLi1LL(String str) {
            this.f15327iILLL1.log(Level.SEVERE, str);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: 丨l丨 */
        public void mo10248l(String str) {
            this.f15327iILLL1.log(Level.WARNING, str);
        }

        @Override // iL.I1I
        /* JADX INFO: renamed from: 丨丨丨1丨 */
        public void mo102491(String str, Throwable th) {
            this.f15327iILLL1.log(Level.WARNING, str, th);
        }

        public IL1Iii(Logger logger) {
            this.f15327iILLL1 = logger;
        }
    }

    @Override // iL.IL
    public I1I IL1Iii(String str) {
        return new IL1Iii(Logger.getLogger(str));
    }
}
