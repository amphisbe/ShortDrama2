package LIIIiI;

import java.util.concurrent.atomic.AtomicLong;
import p016IiL.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final lL f22433IL1Iii;

    public static final class I1I extends AtomicLong implements InterfaceC1253il {
        public I1I() {
        }

        public /* synthetic */ I1I(IL1Iii iL1Iii) {
            this();
        }

        @Override // LIIIiI.InterfaceC1253il
        public void I1I() {
            getAndIncrement();
        }

        @Override // LIIIiI.InterfaceC1253il
        public long IL1Iii() {
            return get();
        }

        @Override // LIIIiI.InterfaceC1253il
        public void ILil(long j) {
            getAndAdd(j);
        }
    }

    public class IL1Iii implements lL {
        @Override // p016IiL.lL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public InterfaceC1253il get() {
            return new Ll1();
        }
    }

    public class ILil implements lL {
        @Override // p016IiL.lL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public InterfaceC1253il get() {
            return new I1I(null);
        }
    }

    static {
        lL iLil;
        try {
            new Ll1();
            iLil = new IL1Iii();
        } catch (Throwable unused) {
            iLil = new ILil();
        }
        f22433IL1Iii = iLil;
    }

    public static InterfaceC1253il IL1Iii() {
        return (InterfaceC1253il) f22433IL1Iii.get();
    }
}
