package LIl;

/* JADX INFO: renamed from: LIl.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class RunnableC1257ILl implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final I11li1 f1392ill = new I11li1();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LlLI1 f1393;

    @Override // java.lang.Runnable
    public void run() {
        iIlLiL iillilILil = this.f1392ill.ILil();
        if (iillilILil == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f1393.Ilil(iillilILil);
    }

    public RunnableC1257ILl(LlLI1 llLI1) {
        this.f1393 = llLI1;
    }

    public void IL1Iii(l lVar, Object obj) {
        this.f1392ill.IL1Iii(iIlLiL.IL1Iii(lVar, obj));
        this.f1393.I1I().execute(this);
    }
}
