package p151lIiI11i;

import p2841.AbstractC3824IiL;
import p2841.C3832ill;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I {

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31070IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f31071ILil;

        public int IL1Iii() {
            return this.f31071ILil;
        }

        public int ILil() {
            return this.f31070IL1Iii;
        }

        public IL1Iii(int i, int i2) {
            this.f31070IL1Iii = i;
            this.f31071ILil = i2;
        }
    }

    public IL1Iii IL1Iii(AbstractC3824IiL abstractC3824IiL) {
        AbstractC3824IiL abstractC3824IiLIIlLiL = abstractC3824IiL.iIlLiL();
        if (abstractC3824IiLIIlLiL instanceof C3832ill) {
            C3832ill c3832ill = (C3832ill) abstractC3824IiLIIlLiL;
            return new IL1Iii(c3832ill.m17658I(abstractC3824IiL), c3832ill.m17659LlLiLL(abstractC3824IiL));
        }
        return new IL1Iii(abstractC3824IiL.I11li1(), abstractC3824IiL.m17302ILl());
    }
}
