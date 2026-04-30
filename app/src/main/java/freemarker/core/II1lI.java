package freemarker.core;

import p042L1ll.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class II1lI {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ThreadLocal f29504ILil = new ThreadLocal();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public iILLL1 f29505IL1Iii;

    public static II1lI IL1Iii() {
        Object obj = f29504ILil.get();
        return obj != null ? (II1lI) obj : new II1lI();
    }

    public iILLL1 ILil() {
        if (this.f29505IL1Iii == null) {
            this.f29505IL1Iii = new iILLL1(freemarker.template.I1I.f15044iIIi1);
        }
        return this.f29505IL1Iii;
    }
}
