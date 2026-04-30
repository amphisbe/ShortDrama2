package iI11;

import p165lil.LlLLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f29900I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f29901IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29902ILil;

    public iIlLiL(int i, int i2) {
        LlLLL.Ilil(i >= 0);
        LlLLL.Ilil(i2 >= 0);
        this.f29901IL1Iii = i;
        this.f29902ILil = i2;
    }

    public void IL1Iii() {
        this.f29900I1I = true;
    }

    public int I1I() {
        return this.f29901IL1Iii;
    }

    public int ILil() {
        return this.f29902ILil;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof iIlLiL)) {
            return super.equals(obj);
        }
        iIlLiL iillil = (iIlLiL) obj;
        return iillil.f29901IL1Iii == this.f29901IL1Iii && iillil.f29902ILil == this.f29902ILil;
    }

    public int hashCode() {
        return (!this.f29900I1I ? 1 : 0) | (this.f29901IL1Iii << 24) | (this.f29902ILil << 16);
    }

    public String toString() {
        String str = "offset: " + this.f29901IL1Iii + ", length: " + this.f29902ILil;
        if (!this.f29900I1I) {
            return str;
        }
        return String.valueOf(str) + " (deleted)";
    }

    public iIlLiL() {
    }
}
