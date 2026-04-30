package p139il1Li;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class iIi1 implements i11i {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final I11li1 f30832I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ExecutorService f30833IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ExecutorService f30834ILil;

    public final ExecutorService I1I() {
        return f30833IL1Iii;
    }

    public final ExecutorService IL1Iii() {
        return f30834ILil;
    }

    public final ExecutorService ILil() {
        return f30832I1I;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f30833IL1Iii = Executors.newFixedThreadPool(iAvailableProcessors, new l1IIi1("io"));
        f30834ILil = Executors.newSingleThreadExecutor(new l1IIi1("diskIO"));
        Executors.newScheduledThreadPool(iAvailableProcessors, new l1IIi1("scheduled"));
        f30832I1I = new I11li1();
    }
}
