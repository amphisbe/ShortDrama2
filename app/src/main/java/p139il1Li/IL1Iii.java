package p139il1Li;

import io.adjoe.sdk.PlaytimeInitialisationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static boolean f30774I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IL1Iii f30775IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static boolean f30776ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static PlaytimeInitialisationListener f30777Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean f16552IL;

    /* JADX INFO: renamed from: i丨l1Li.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C1072IL1Iii extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Exception f16553ill;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1072IL1Iii(Exception exc) {
            super(0);
            this.f16553ill = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PlaytimeInitialisationListener playtimeInitialisationListener = IL1Iii.f30777Ilil;
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(this.f16553ill);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final void m11078L11I() {
        f30776ILil = true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m11080IiL() {
        f16552IL = false;
        f30774I1I = true;
        l.Ilil(ILil.f16554ill);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m11081iILLL1() {
        f16552IL = false;
        f30774I1I = false;
    }

    public static final class ILil extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final ILil f16554ill = new ILil();

        public ILil() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PlaytimeInitialisationListener playtimeInitialisationListener = IL1Iii.f30777Ilil;
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationFinished();
            }
            return Unit.INSTANCE;
        }
    }

    public static final boolean Ilil() {
        return f30776ILil;
    }

    public final void I1I(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        f16552IL = false;
        f30774I1I = false;
        l.Ilil(new C1072IL1Iii(exception));
    }

    public final void ILil(PlaytimeInitialisationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        f30777Ilil = listener;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m11079IL() {
        return f30774I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m11082lLi1LL() {
        return f16552IL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m11083il() {
        if (f16552IL) {
            throw new IllegalStateException("Already initializing.");
        }
        f16552IL = true;
    }
}
