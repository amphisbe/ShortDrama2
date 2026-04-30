package p042L1ll;

import freemarker.template.IIiI;
import freemarker.template.Version;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LlLI1 implements Cloneable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public InterfaceC1243LLlI1 f1168IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f1169L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f1170LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean f1171ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f1172 = 1;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final Map f1167lliiI1 = new HashMap();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final ReferenceQueue f22282LLL = new ReferenceQueue();

    public InterfaceC0041 Ilil() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LlLI1.class != obj.getClass()) {
            return false;
        }
        LlLI1 llLI1 = (LlLI1) obj;
        return this.f1171ill == llLI1.f1171ill && this.f1169L11 == llLI1.f1169L11 && this.f1170LlIl == llLI1.f1170LlIl && this.f1172 == llLI1.f1172 && this.f1168IIiI == llLI1.f1168IIiI;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m1751il() {
        while (true) {
            Reference referencePoll = f22282LLL.poll();
            if (referencePoll == null) {
                return;
            }
            Map map = f1167lliiI1;
            synchronized (map) {
                try {
                    Iterator it = map.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (it.next() == referencePoll) {
                            it.remove();
                            break;
                        }
                    }
                } finally {
                }
            }
        }
    }

    public int I1I() {
        return this.f1172;
    }

    public C1236Lil IL1Iii() {
        C1236Lil c1236Lil;
        if (this.f1168IIiI != null) {
            return new C1236Lil(this, new Object(), true, false);
        }
        Map map = f1167lliiI1;
        synchronized (map) {
            try {
                Reference reference = (Reference) map.get(this);
                c1236Lil = reference != null ? (C1236Lil) reference.get() : null;
                if (c1236Lil == null) {
                    LlLI1 llLI1 = (LlLI1) clone();
                    C1236Lil c1236Lil2 = new C1236Lil(llLI1, new Object(), true, true);
                    map.put(llLI1, new WeakReference(c1236Lil2, f22282LLL));
                    c1236Lil = c1236Lil2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m1751il();
        return c1236Lil;
    }

    public boolean ILil() {
        return this.f1169L11;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InterfaceC1243LLlI1 m1752IL() {
        return this.f1168IIiI;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m1753L11I() {
        return this.f1171ill;
    }

    public int hashCode() {
        return (((((((((((this.f1171ill ? 1231 : 1237) + 31) * 31) + (this.f1169L11 ? 1231 : 1237)) * 31) + (this.f1170LlIl ? 1231 : 1237)) * 31) + this.f1172) * 31) + System.identityHashCode(this.f1168IIiI)) * 31) + System.identityHashCode(null);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m1754lIiI(InterfaceC1243LLlI1 interfaceC1243LLlI1) {
        this.f1168IIiI = interfaceC1243LLlI1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m1755lLi1LL() {
        return this.f1170LlIl;
    }

    public LlLI1(Version version) {
        this.f1171ill = iILLL1.m1764l(version);
        this.f1170LlIl = version.intValue() >= IIiI.f15067L11I;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Failed to clone ClassIntrospectorBuilder", e);
        }
    }
}
