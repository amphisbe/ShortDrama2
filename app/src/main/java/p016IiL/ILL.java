package p016IiL;

import com.google.common.base.Optional;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILL {

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public C0011ILil f21427I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f21428IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final C0011ILil f21429ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f21430Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f297IL;

        public static final class IL1Iii extends C0011ILil {
            public IL1Iii() {
            }
        }

        /* JADX INFO: renamed from: IiL丨丨.ILL$ILil$ILil, reason: collision with other inner class name */
        public static class C0011ILil {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public C0011ILil f21431I1I;

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public String f21432IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public Object f21433ILil;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                r8 = this;
                r0 = 1
                boolean r1 = r8.f297IL
                boolean r2 = r8.f21430Ilil
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r4 = 32
                r3.<init>(r4)
                java.lang.String r4 = r8.f21428IL1Iii
                r3.append(r4)
                r4 = 123(0x7b, float:1.72E-43)
                r3.append(r4)
                IiL丨丨.ILL$ILil$ILil r4 = r8.f21429ILil
                IiL丨丨.ILL$ILil$ILil r4 = r4.f21431I1I
                java.lang.String r5 = ""
            L1c:
                if (r4 == 0) goto L66
                java.lang.Object r6 = r4.f21433ILil
                boolean r7 = r4 instanceof IiL丨丨.ILL.ILil.IL1Iii
                if (r7 != 0) goto L31
                if (r6 != 0) goto L29
                if (r1 != 0) goto L63
                goto L31
            L29:
                if (r2 == 0) goto L31
                boolean r7 = m394Ll1(r6)
                if (r7 != 0) goto L63
            L31:
                r3.append(r5)
                java.lang.String r5 = r4.f21432IL1Iii
                if (r5 == 0) goto L40
                r3.append(r5)
                r5 = 61
                r3.append(r5)
            L40:
                if (r6 == 0) goto L5e
                java.lang.Class r5 = r6.getClass()
                boolean r5 = r5.isArray()
                if (r5 == 0) goto L5e
                java.lang.Object[] r5 = new java.lang.Object[r0]
                r7 = 0
                r5[r7] = r6
                java.lang.String r5 = java.util.Arrays.deepToString(r5)
                int r6 = r5.length()
                int r6 = r6 - r0
                r3.append(r5, r0, r6)
                goto L61
            L5e:
                r3.append(r6)
            L61:
                java.lang.String r5 = ", "
            L63:
                IiL丨丨.ILL$ILil$ILil r4 = r4.f21431I1I
                goto L1c
            L66:
                r0 = 125(0x7d, float:1.75E-43)
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: IiL丨丨.ILL.ILil.toString():java.lang.String");
        }

        public ILil(String str) {
            C0011ILil c0011ILil = new C0011ILil();
            this.f21429ILil = c0011ILil;
            this.f21427I1I = c0011ILil;
            this.f297IL = false;
            this.f21430Ilil = false;
            this.f21428IL1Iii = (String) LlLI1.m416llL1ii(str);
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static boolean m394Ll1(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof Optional ? !((Optional) obj).isPresent() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final IL1Iii m397L11I() {
            IL1Iii iL1Iii = new IL1Iii();
            this.f21427I1I.f21431I1I = iL1Iii;
            this.f21427I1I = iL1Iii;
            return iL1Iii;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final C0011ILil m399lLi1LL() {
            C0011ILil c0011ILil = new C0011ILil();
            this.f21427I1I.f21431I1I = c0011ILil;
            this.f21427I1I = c0011ILil;
            return c0011ILil;
        }

        public ILil I1I(String str, long j) {
            return m400il(str, String.valueOf(j));
        }

        public ILil IL1Iii(String str, double d) {
            return m400il(str, String.valueOf(d));
        }

        public ILil ILL(Object obj) {
            return m398iILLL1(obj);
        }

        public ILil ILil(String str, int i) {
            return m400il(str, String.valueOf(i));
        }

        public ILil Ilil(String str, boolean z) {
            return m400il(str, String.valueOf(z));
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILil m395IL(String str, Object obj) {
            return m396IiL(str, obj);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final ILil m396IiL(String str, Object obj) {
            C0011ILil c0011ILilM399lLi1LL = m399lLi1LL();
            c0011ILilM399lLi1LL.f21433ILil = obj;
            c0011ILilM399lLi1LL.f21432IL1Iii = (String) LlLI1.m416llL1ii(str);
            return this;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final ILil m398iILLL1(Object obj) {
            m399lLi1LL().f21433ILil = obj;
            return this;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final ILil m400il(String str, Object obj) {
            IL1Iii iL1IiiM397L11I = m397L11I();
            iL1IiiM397L11I.f21433ILil = obj;
            iL1IiiM397L11I.f21432IL1Iii = (String) LlLI1.m416llL1ii(str);
            return this;
        }
    }

    public static Object IL1Iii(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static ILil ILil(Object obj) {
        return new ILil(obj.getClass().getSimpleName());
    }
}
