package p096iI1;

import com.safedk.android.utils.j;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import p041L1.AbstractC1234il;
import p074L1lI.IL;
import p074L1lI.ILil;
import p074L1lI.IiL;
import p074L1lI.iILLL1;
import p074L1lI.lLi1LL;
import p165lil.ILLIi;
import p165lil.L1l;
import p165lil.l1IIi1;
import p165lil.li11;

/* JADX INFO: renamed from: iI丨1.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lIiI implements IL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static lIiI f30059Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String[] f15301IL = {"instance", j.c, "default"};

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Lil f15303lLi1LL = new Lil();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Map f15302iILLL1 = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Object f30061IL1Iii = null;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f30062ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f30060I1I = 0;

    /* JADX INFO: renamed from: iI丨1.lIi丨I$IL1Iii */
    public class IL1Iii implements l1IIi1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ iILLL1[] f30063I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public iILLL1 f30064IL1Iii;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ String f30066Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ String f15304IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ AtomicReference f15305IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f15306iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ String f15307lLi1LL;

        @Override // p165lil.l1IIi1
        public void run() {
            org.greenrobot.osgi.service.prefs.IL1Iii IL1Iii2;
            int i = 0;
            boolean z = false;
            while (true) {
                iILLL1[] iilll1Arr = this.f30063I1I;
                if (iilll1Arr == null || i >= iilll1Arr.length) {
                    break;
                }
                iILLL1 iilll1 = iilll1Arr[i];
                this.f30064IL1Iii = iilll1;
                if (iilll1 != null && iilll1.getName().equals(this.f15304IL) && (IL1Iii2 = this.f30064IL1Iii.IL1Iii(this.f30066Ilil)) != null) {
                    String str = this.f15307lLi1LL;
                    if (str != null) {
                        IL1Iii2 = IL1Iii2.IL1Iii(str);
                    }
                    this.f15306iILLL1.add(IL1Iii2);
                    z = true;
                }
                i++;
            }
            if (z) {
                return;
            }
            org.greenrobot.osgi.service.prefs.IL1Iii IL1Iii3 = lIiI.this.IL1Iii().IL1Iii(this.f15304IL).IL1Iii(this.f30066Ilil);
            String str2 = this.f15307lLi1LL;
            if (str2 != null) {
                IL1Iii3 = IL1Iii3.IL1Iii(str2);
            }
            this.f15306iILLL1.add(IL1Iii3);
        }

        public IL1Iii(iILLL1[] iilll1Arr, String str, String str2, String str3, ArrayList arrayList, AtomicReference atomicReference) {
            this.f30063I1I = iilll1Arr;
            this.f15304IL = str;
            this.f30066Ilil = str2;
            this.f15307lLi1LL = str3;
            this.f15306iILLL1 = arrayList;
            this.f15305IiL = atomicReference;
        }

        @Override // p165lil.l1IIi1
        public void handleException(Throwable th) {
            if ((this.f30064IL1Iii instanceof IiL) && (th instanceof IllegalStateException) && Boolean.getBoolean("osgi.dataAreaRequiresExplicitInit")) {
                this.f15305IiL.set((IllegalStateException) th);
            } else {
                lIiI.m10217llL1ii(new li11(4, "org.greenrobot.eclipse.equinox.preferences", AbstractC3361ILl.f30035Ilil, th));
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static L1l m10216L11I(String str, Exception exc) {
        return new li11(4, "org.greenrobot.eclipse.equinox.preferences", 4, str, exc);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static lIiI m10218il() {
        if (f30059Ilil == null) {
            f30059Ilil = new lIiI();
        }
        return f30059Ilil;
    }

    @Override // p074L1lI.IL
    public ILil I1I(InputStream inputStream) throws CoreException {
        if (inputStream == null) {
            throw new IllegalArgumentException();
        }
        if (IiL.f30041Lil) {
            AbstractC3361ILl.m10177IiL("Reading preferences from stream...");
        }
        Properties properties = new Properties();
        try {
            try {
                properties.load(inputStream);
                if (properties.isEmpty()) {
                    throw new CoreException(m10216L11I(AbstractC3361ILl.f15282IiL, null));
                }
                if (LlLI1(properties)) {
                    if (IiL.f30041Lil) {
                        AbstractC3361ILl.m10177IiL("Read legacy preferences file, converting to 3.0 format...");
                    }
                    properties = m10225lLi1LL(properties);
                } else {
                    if (IiL.f30041Lil) {
                        AbstractC3361ILl.m10177IiL("Read preferences file.");
                    }
                    properties.remove("file_export_version");
                }
                return m10222iILLL1(properties);
            } catch (IOException e) {
                throw new CoreException(m10216L11I(AbstractC3361ILl.f15284iILLL1, e));
            } catch (IllegalArgumentException e2) {
                throw new CoreException(m10216L11I(AbstractC3361ILl.f15284iILLL1, e2));
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // p074L1lI.IL
    public IEclipsePreferences IL1Iii() {
        return f15303lLi1LL;
    }

    public String[] ILL(String str, String str2) {
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(f15302iILLL1.get(m10219ILl(str, str2)));
        return null;
    }

    @Override // p074L1lI.IL
    public String ILil(String str, String str2, org.greenrobot.osgi.service.prefs.IL1Iii[] iL1IiiArr) {
        String str3;
        if (iL1IiiArr != null) {
            for (org.greenrobot.osgi.service.prefs.IL1Iii iL1Iii : iL1IiiArr) {
                if (iL1Iii != null && (str3 = iL1Iii.get(str, null)) != null) {
                    return str3;
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final String m10219ILl(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (str2 == null) {
            return str;
        }
        return str + IOUtils.DIR_SEPARATOR_UNIX + str2;
    }

    public WeakReference Ilil(String str, WeakReference weakReference) {
        Object obj = this.f30061IL1Iii;
        if (obj == null) {
            return null;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(obj);
        throw null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IEclipsePreferences m10220IiL(String str) {
        lLi1LL lli1ll = (lLi1LL) this.f30062ILil.get(str);
        if (lli1ll != null) {
            return lli1ll.mo2755iILLL1(f15303lLi1LL, str);
        }
        Object obj = this.f30061IL1Iii;
        if (obj == null) {
            return new IiL(f15303lLi1LL, str);
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(obj);
        throw null;
    }

    public final void Lil() {
        this.f30062ILil.put("bundle_defaults", new I1I());
        Lil lil = f15303lLi1LL;
        lil.m10187ILl("bundle_defaults", null);
        this.f30062ILil.put("default", new lLi1LL());
        lil.m10187ILl("default", null);
        this.f30062ILil.put("instance", new ILL());
        lil.m10187ILl("instance", null);
        this.f30062ILil.put(j.c, new IL());
        lil.m10187ILl(j.c, null);
    }

    public final boolean LlLI1(Properties properties) {
        return properties.getProperty("file_export_version") == null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Properties m10225lLi1LL(Properties properties) {
        Properties properties2 = new Properties();
        for (Map.Entry entry : properties.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                int iIndexOf = str.indexOf(47);
                if (iIndexOf == -1) {
                    properties2.put(String.valueOf('@') + str, str2);
                    properties2.put(String.valueOf('!') + "/instance/" + str, "");
                } else {
                    String strSubstring = str.substring(0, iIndexOf);
                    properties2.put(IiL.I11L("/instance/" + strSubstring, str.substring(iIndexOf + 1)), str2);
                }
            }
        }
        return properties2;
    }

    public lIiI() {
        Lil();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m10217llL1ii(L1l l1l) {
        AbstractC1234il.I1I(l1l);
    }

    @Override // p074L1lI.IL
    /* JADX INFO: renamed from: I丨L */
    public String mo2754IL(String str, String str2, String str3, iILLL1[] iilll1Arr) {
        return ILil(IiL.m10185lL(str2)[1], str3, m10223lIiI(str, str2, iilll1Arr));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String[] m10221Ll1(String str, String str2) {
        String[] strArrILL = ILL(str, str2);
        if (strArrILL == null && str2 != null) {
            strArrILL = ILL(str, null);
        }
        if (strArrILL == null) {
            return f15301IL;
        }
        return strArrILL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ILil m10222iILLL1(Properties properties) {
        ILil iLilM10213LlLiLL = L11I.m10213LlLiLL();
        for (Map.Entry entry : properties.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str.charAt(0) == '!') {
                ((L11I) iLilM10213LlLiLL.IL1Iii(str.substring(1))).m10214I();
            } else if (str.charAt(0) == '@') {
                ((L11I) iLilM10213LlLiLL.IL1Iii("instance").IL1Iii(str.substring(1))).m10215iiIIi11(str2);
            } else {
                String[] strArrM10185lL = IiL.m10185lL(str);
                String str3 = strArrM10185lL[0];
                if (str3 == null) {
                    str3 = "";
                }
                ((L11I) iLilM10213LlLiLL.IL1Iii(str3)).I1I(strArrM10185lL[1], str2);
            }
        }
        if (IiL.f30041Lil) {
            AbstractC3361ILl.m10177IiL("Converted preferences file to IExportedPreferences tree: " + ((L11I) iLilM10213LlLiLL).m10192LIl());
        }
        return iLilM10213LlLiLL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final org.greenrobot.osgi.service.prefs.IL1Iii[] m10223lIiI(String str, String str2, iILLL1[] iilll1Arr) {
        String[] strArrM10221Ll1 = m10221Ll1(str, str2);
        int i = 0;
        String strM10180I1L11L = IiL.m10180I1L11L(IiL.m10185lL(str2)[0]);
        ArrayList arrayList = new ArrayList();
        int length = strArrM10221Ll1.length;
        while (i < length) {
            String str3 = strArrM10221Ll1[i];
            AtomicReference atomicReference = new AtomicReference();
            String str4 = str;
            iILLL1[] iilll1Arr2 = iilll1Arr;
            ILLIi.Ilil(new IL1Iii(iilll1Arr2, str3, str4, strM10180I1L11L, arrayList, atomicReference));
            IllegalStateException illegalStateException = (IllegalStateException) atomicReference.get();
            if (illegalStateException == null) {
                i++;
                iilll1Arr = iilll1Arr2;
                str = str4;
            } else {
                throw illegalStateException;
            }
        }
        return (org.greenrobot.osgi.service.prefs.IL1Iii[]) arrayList.toArray(new org.greenrobot.osgi.service.prefs.IL1Iii[arrayList.size()]);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m10224lIlii() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f30060I1I < 300000) {
            return;
        }
        iIi1 iii1 = new iIi1();
        f15303lLi1LL.m10198ili11(iii1);
        if (IiL.f30041Lil) {
            System.out.println("Preference string sharing saved: " + iii1.ILil());
        }
        this.f30060I1I = jCurrentTimeMillis;
    }
}
