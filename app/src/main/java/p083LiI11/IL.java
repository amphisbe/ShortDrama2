package p083LiI11;

import java.util.List;

/* JADX INFO: renamed from: L丨丨iI11.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL extends I1I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ILil f2433IiL;

    /* JADX INFO: renamed from: L丨丨iI11.I丨L$ILil */
    public static final class ILil extends p083LiI11.ILil {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f23526Ilil;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int f2434lLi1LL;

        @Override // p083LiI11.ILil
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL IL1Iii() {
            return new IL(this, this.f23525ILil, this.f23524IL1Iii, (String[]) this.f23523I1I.clone(), this.f23526Ilil, this.f2434lLi1LL);
        }

        public ILil(org.greenrobot.greendao.IL1Iii iL1Iii, String str, String[] strArr, int i, int i2) {
            super(iL1Iii, str, strArr);
            this.f23526Ilil = i;
            this.f2434lLi1LL = i2;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL m2868IL(org.greenrobot.greendao.IL1Iii iL1Iii, String str, Object[] objArr) {
        return I1I(iL1Iii, str, objArr, -1, -1);
    }

    public IL(ILil iLil, org.greenrobot.greendao.IL1Iii iL1Iii, String str, String[] strArr, int i, int i2) {
        super(iL1Iii, str, strArr, i, i2);
        this.f2433IiL = iLil;
    }

    public static IL I1I(org.greenrobot.greendao.IL1Iii iL1Iii, String str, Object[] objArr, int i, int i2) {
        return (IL) new ILil(iL1Iii, str, p083LiI11.IL1Iii.ILil(objArr), i, i2).ILil();
    }

    public List Ilil() {
        IL1Iii();
        return this.f23521ILil.IL1Iii(this.f23520IL1Iii.getDatabase().rawQuery(this.f23519I1I, this.f2431IL));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object m2869lLi1LL() {
        IL1Iii();
        return this.f23521ILil.ILil(this.f23520IL1Iii.getDatabase().rawQuery(this.f23519I1I, this.f2431IL));
    }
}
