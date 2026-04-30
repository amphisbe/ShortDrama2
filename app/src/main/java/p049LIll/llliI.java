package p049LIll;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class llliI implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final llliI f22627IL1Iii = new llliI();

    public static class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final IL1Iii f22628IL1Iii = new IL1Iii();

        public static IL1Iii IL1Iii() {
            return f22628IL1Iii;
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return llliI.I1I();
        }
    }

    public static class ILil implements IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f1474ill;

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return this.f1474ill.getClass();
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            iL1Iii.Ilil(this.f1474ill);
        }

        public ILil(Object obj) {
            this.f1474ill = obj;
        }
    }

    @Override // p049LIll.Lil
    public boolean ILil(Object obj) {
        return true;
    }

    public static llliI I1I() {
        return f22627IL1Iii;
    }

    @Override // p049LIll.Lil
    public Lil.IL1Iii IL1Iii(Object obj, int i, int i2, lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(obj), new ILil(obj));
    }
}
