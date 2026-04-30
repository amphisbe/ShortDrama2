package p2841;

import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC3823ILl extends LllL {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20492il;

    public abstract L1l l1Lll();

    public static final L1l I1IILIIL(Class cls) {
        return new L1l(cls, "annotations", AbstractC3826Lil.class, true);
    }

    public List L1iI1() {
        if (this.f20492il == null) {
            m17314ili11();
        }
        return this.f20492il;
    }

    public AbstractC3823ILl(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20492il = null;
        if (iL1Iii.f34137IL1Iii >= 8) {
            this.f20492il = new AbstractC3824IiL.IL1Iii(lL());
        }
    }

    public final L1l lL() {
        return l1Lll();
    }
}
