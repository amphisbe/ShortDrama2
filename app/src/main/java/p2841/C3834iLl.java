package p2841;

/* JADX INFO: renamed from: 丨丨丨1.i丨丨Ll, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3834iLl implements Liil1L1l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public L11LlL f34334IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public C38551 f34335ILil;

    @Override // p2841.I1IILIIL
    public String getKey() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Recovered#");
        if (this.f34334IL1Iii != null) {
            stringBuffer.append("variableDeclaration");
            stringBuffer.append(this.f34334IL1Iii.getClass());
            stringBuffer.append(this.f34334IL1Iii.m17335iILilI().I1());
            stringBuffer.append(this.f34334IL1Iii.m17333LlLiLL());
        }
        return String.valueOf(stringBuffer);
    }

    @Override // p2841.Liil1L1l
    public LiL1 getType() {
        return this.f34335ILil.mo17473lLi1LL(this.f34334IL1Iii);
    }

    public C3834iLl(C38551 c38551, L11LlL l11LlL) {
        this.f34335ILil = c38551;
        this.f34334IL1Iii = l11LlL;
    }
}
