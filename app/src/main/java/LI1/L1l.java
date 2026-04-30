package li1;

import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: renamed from: li1.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class L1l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final iL.I1I f31188IL1Iii = iL.I1I.m10239il("freemarker.security");

    /* JADX INFO: renamed from: li1.L丨1l$I1I */
    public static class I1I implements PrivilegedAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f31189IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f31190ILil;

        public I1I(String str, int i) {
            this.f31189IL1Iii = str;
            this.f31190ILil = i;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return Integer.getInteger(this.f31189IL1Iii, this.f31190ILil);
        }
    }

    /* JADX INFO: renamed from: li1.L丨1l$IL1Iii */
    public static class IL1Iii implements PrivilegedAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f31191IL1Iii;

        public IL1Iii(String str) {
            this.f31191IL1Iii = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f31191IL1Iii);
        }
    }

    /* JADX INFO: renamed from: li1.L丨1l$ILil */
    public static class ILil implements PrivilegedAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f31192IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f31193ILil;

        public ILil(String str, String str2) {
            this.f31192IL1Iii = str;
            this.f31193ILil = str2;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f31192IL1Iii, this.f31193ILil);
        }
    }

    public static String I1I(String str, String str2) {
        try {
            return (String) AccessController.doPrivileged(new ILil(str, str2));
        } catch (AccessControlException unused) {
            f31188IL1Iii.mo10248l("Insufficient permissions to read system property " + IIi.m13037L1l(str) + ", using default value " + IIi.m13037L1l(str2));
            return str2;
        }
    }

    public static Integer IL1Iii(String str, int i) {
        try {
            return (Integer) AccessController.doPrivileged(new I1I(str, i));
        } catch (AccessControlException unused) {
            f31188IL1Iii.mo10248l("Insufficient permissions to read system property " + IIi.llI(str) + ", using default value " + i);
            return Integer.valueOf(i);
        }
    }

    public static String ILil(String str) {
        return (String) AccessController.doPrivileged(new IL1Iii(str));
    }
}
