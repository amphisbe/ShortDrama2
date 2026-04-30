package iiiL;

import iI1Lll.IiL;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import p165lil.InterfaceC1101;
import p165lil.lliiI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I11L {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final boolean f30188I1I = System.getProperty("os.name").toLowerCase().contains("windows");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static I11L f15541IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f30189IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final AtomicInteger f30190ILil = new AtomicInteger(0);

    public class IL1Iii extends iI1Lll.LlLI1 {
        public IL1Iii() {
            super("Initialize external folders");
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m10325iILLL1(InterfaceC1101 interfaceC1101) {
        if (interfaceC1101 != null && !interfaceC1101.isEmpty()) {
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            if (!javaModelManagerM15021.m15056lIIiIlL(interfaceC1101) && !javaModelManagerM15021.l1Lll(interfaceC1101) && interfaceC1101.ILL() && (!f30188I1I || interfaceC1101.mo13222Ll1() != null || interfaceC1101.mo13219LIl())) {
                File fileL1iI1 = interfaceC1101.L1iI1();
                if (Files.isRegularFile(fileL1iI1.toPath(), new LinkOption[0])) {
                    javaModelManagerM15021.m15030IL(interfaceC1101);
                    return false;
                }
                if (Files.isDirectory(fileL1iI1.toPath(), new LinkOption[0])) {
                    return true;
                }
                if (m10324L11I(interfaceC1101) || m10323IiL(interfaceC1101)) {
                    return false;
                }
                if (interfaceC1101.mo13231li11() == null) {
                    return true;
                }
                javaModelManagerM15021.ILil(interfaceC1101);
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m10326il(InterfaceC1101 interfaceC1101) {
        return ".org.greenrobot.eclipse.jdt.core.external.folders".equals(interfaceC1101.mo13227lIII(0));
    }

    public static synchronized I11L I1I() {
        try {
            if (f15541IL == null) {
                f15541IL = new I11L();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f15541IL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Map m10328lLi1LL() {
        Map map = this.f30189IL1Iii;
        if (map != null) {
            return map;
        }
        new LinkedHashMap();
        m10327IL();
        throw null;
    }

    public I11L() {
        if (lliiI1.m13251IL()) {
            IL1Iii iL1Iii = new IL1Iii();
            m10327IL();
            iL1Iii.mo10693i1lL1l(null);
            iL1Iii.IliI();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m10323IiL(InterfaceC1101 interfaceC1101) {
        iI1Lll.Lil.I1I();
        throw null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m10324L11I(InterfaceC1101 interfaceC1101) {
        iI1Lll.Lil.I1I();
        throw null;
    }

    public final iI1Lll.I1I IL1Iii(InterfaceC1101 interfaceC1101, IiL iiL, boolean z) {
        Map mapM10328lLi1LL = m10328lLi1LL();
        synchronized (this) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(mapM10328lLi1LL.get(interfaceC1101));
        }
        iiL.ILil(".link" + this.f30190ILil.incrementAndGet());
        throw null;
    }

    public iI1Lll.I1I ILil(InterfaceC1101 interfaceC1101, boolean z) {
        m10327IL();
        IL1Iii(interfaceC1101, null, z);
        return null;
    }

    public iI1Lll.I1I Ilil(InterfaceC1101 interfaceC1101) {
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(m10328lLi1LL().get(interfaceC1101));
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IiL m10327IL() {
        iI1Lll.Lil.I1I();
        throw null;
    }
}
