package p139il1Li;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Lazy f30837I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final iIlLiL f30838IL1Iii = new iIlLiL();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Lazy f30839ILil;

    public static final class I1I extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final I1I f16607ill = new I1I();

        public I1I() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new C3511lIII();
        }
    }

    public static final class IL1Iii extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final IL1Iii f16608ill = new IL1Iii();

        public IL1Iii() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new L11I(0, 3);
        }
    }

    public static final class ILil extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final ILil f16609ill = new ILil();

        public ILil() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new L11I(Runtime.getRuntime().availableProcessors(), 2);
        }
    }

    static {
        LazyKt.lazy(IL1Iii.f16608ill);
        f30839ILil = LazyKt.lazy(ILil.f16609ill);
        f30837I1I = LazyKt.lazy(I1I.f16607ill);
    }

    public final L11I IL1Iii() {
        return (L11I) f30839ILil.getValue();
    }

    public final L11I ILil() {
        return (L11I) f30837I1I.getValue();
    }
}
