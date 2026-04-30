package iI11;

import p165lil.LlLLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1I implements llL1ii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public llL1ii f29866IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final llL1ii f29867ILil;

    public static class IL1Iii implements llL1ii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f29868IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f29869ILil;

        public /* synthetic */ IL1Iii(IL1Iii iL1Iii) {
            this();
        }

        public IL1Iii() {
            this("");
        }

        @Override // iI11.llL1ii
        public void IL1Iii(int i, int i2, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // iI11.llL1ii
        public String ILil(int i, int i2) {
            return i2 < this.f29869ILil ? new String(this.f29868IL1Iii.substring(i, i2 + i).toCharArray()) : this.f29868IL1Iii.substring(i, i2 + i);
        }

        @Override // iI11.llL1ii
        public void Ilil(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // iI11.llL1ii
        public int getLength() {
            return this.f29868IL1Iii.length();
        }

        public /* synthetic */ IL1Iii(String str, IL1Iii iL1Iii) {
            this(str);
        }

        public IL1Iii(String str) {
            str = str == null ? "" : str;
            this.f29868IL1Iii = str;
            this.f29869ILil = str.length() > 1048576 ? str.length() / 2 : 0;
        }
    }

    @Override // iI11.llL1ii
    public void IL1Iii(int i, int i2, String str) {
        llL1ii lll1ii = this.f29866IL1Iii;
        if (lll1ii != this.f29867ILil) {
            String strILil = lll1ii.ILil(0, lll1ii.getLength());
            llL1ii lll1ii2 = this.f29867ILil;
            this.f29866IL1Iii = lll1ii2;
            lll1ii2.Ilil(strILil);
        }
        this.f29866IL1Iii.IL1Iii(i, i2, str);
    }

    @Override // iI11.llL1ii
    public String ILil(int i, int i2) {
        return this.f29866IL1Iii.ILil(i, i2);
    }

    @Override // iI11.llL1ii
    public void Ilil(String str) {
        this.f29866IL1Iii = new IL1Iii(str, null);
        this.f29867ILil.Ilil("");
    }

    @Override // iI11.llL1ii
    public int getLength() {
        return this.f29866IL1Iii.getLength();
    }

    public I1I(llL1ii lll1ii) {
        IL1Iii iL1Iii = null;
        this.f29866IL1Iii = new IL1Iii(iL1Iii);
        LlLLL.I1I(lll1ii);
        this.f29866IL1Iii = new IL1Iii(iL1Iii);
        this.f29867ILil = lll1ii;
    }
}
