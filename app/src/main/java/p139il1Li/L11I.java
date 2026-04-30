package p139il1Li;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: i丨l1Li.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class L11I extends IIiI {

    /* JADX INFO: renamed from: i丨l1Li.L丨1丨1丨I$IL1Iii */
    public static final class IL1Iii extends Lambda implements Function1 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final IL1Iii f16605ill = new IL1Iii();

        public IL1Iii() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ L11I(int i, int i2) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0);
    }

    public L11I(int i, boolean z) {
        super(i, z, IL1Iii.f16605ill, null);
    }
}
