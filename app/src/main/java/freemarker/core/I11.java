package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.丨丨I11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f29763IL1Iii = new Object();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29764ILil;

    public Object IL1Iii() {
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Configurable m9896IL(Environment environment) {
        int i = this.f29764ILil;
        if (i == 0) {
            return environment;
        }
        if (i == 1) {
            return environment.ill1LI1l();
        }
        if (i == 2) {
            return environment.ill1LI1l().ill1LI1l();
        }
        throw new BugException();
    }

    public I11(int i) {
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalArgumentException();
        }
        this.f29764ILil = i;
    }

    public final Environment I1I() {
        Environment environmentLLii1I = Environment.LLii1I();
        if (environmentLLii1I != null) {
            return environmentLLii1I;
        }
        throw new IllegalStateException("No current environment");
    }

    public final Object ILil() {
        return m9896IL(I1I()).m9336iILLl(this.f29763IL1Iii, this);
    }
}
