package p048LIl;

/* JADX INFO: renamed from: LI丨l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: LI丨l.l丨Li1LL$IL1Iii */
    public class IL1Iii implements ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public volatile Object f22568IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ILil f22569ILil;

        public IL1Iii(ILil iLil) {
            this.f22569ILil = iLil;
        }

        @Override // p048LIl.lLi1LL.ILil
        public Object get() {
            if (this.f22568IL1Iii == null) {
                synchronized (this) {
                    try {
                        if (this.f22568IL1Iii == null) {
                            this.f22568IL1Iii = ILL.m2054IL(this.f22569ILil.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f22568IL1Iii;
        }
    }

    /* JADX INFO: renamed from: LI丨l.l丨Li1LL$ILil */
    public interface ILil {
        Object get();
    }

    public static ILil IL1Iii(ILil iLil) {
        return new IL1Iii(iLil);
    }
}
