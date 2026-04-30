package p2841;

/* JADX INFO: renamed from: 丨丨丨1.I11II丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class I11IIi extends I implements ill1LI1l {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20441il;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public abstract void mo17198LlLiLL(StringBuffer stringBuffer);

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final boolean m17199iILilI() {
        return this instanceof iL11ll;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final boolean m17200iiIIi11() {
        return this instanceof C3842L;
    }

    public I11IIi(IL1Iii iL1Iii) {
        super(iL1Iii);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final String m17197I() {
        if (m17199iILilI()) {
            return ((iL11ll) this).I1();
        }
        StringBuffer stringBuffer = new StringBuffer(50);
        mo17198LlLiLL(stringBuffer);
        return new String(stringBuffer);
    }
}
