package Liil;

/* JADX INFO: renamed from: Liil.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IL implements I11L {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f23003IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f23004ILil;

    @Override // Liil.I11L
    public /* synthetic */ int getAlignment() {
        return lL.IL1Iii(this);
    }

    @Override // Liil.I11L
    public final void I1I(int i) {
        this.f23003IL1Iii = i;
    }

    @Override // Liil.I11L
    public final String ILil() {
        return this.f23004ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m2367IL(String str) {
        this.f23004ILil = str;
    }

    @Override // Liil.I11L
    public final int getOffset() {
        return this.f23003IL1Iii;
    }
}
