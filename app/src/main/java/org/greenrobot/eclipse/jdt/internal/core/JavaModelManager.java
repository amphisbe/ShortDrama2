package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.llI;
import com.tapjoy.TJAdUnitConstants;
import iiiL.iI;
import iiiL.iI1iI;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.EventListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.InterfaceC1116;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.i1;
import org.greenrobot.eclipse.jdt.internal.core.ClasspathEntry;
import org.greenrobot.osgi.service.prefs.BackingStoreException;
import p135ii1LI1.C3408il;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p165lil.li11;
import p165lil.lliiI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class JavaModelManager implements EventListener {

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static /* synthetic */ int[] f32655ill1LI1l;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public boolean f32659I11li1;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Set f18681IIiI;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public llI f18683IIi;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public iI f18688LIll;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Set f18689LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Set f18696ill;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public Hashtable f32672llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public p055LLiII.ILL f18701llL1ii;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public C3408il f18708;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final InterfaceC1101 f18671I1L11L = new LlIl("##<cp entry ignore>##");

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final InterfaceC1101 f18672ILLIi = new LlIl("Variable Initialization In Progress");

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.lIiI f18679li11 = new lLi1LL();

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static boolean f32654iIilII1 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static boolean f32652i1 = false;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.LlLI1[] f18678ili11 = new org.greenrobot.eclipse.jdt.core.LlLI1[0];

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final Object[][] f18674LIl = new Object[0][];

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static JavaModelManager f32653iI = new JavaModelManager();

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static boolean f18675LlLiLL = false;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static boolean f18673I = false;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static boolean f18677iiIIi11 = false;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static boolean f18676iILilI = false;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static boolean f32649I1 = false;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static boolean f18680i11i = false;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public static boolean f32651L1iI1 = false;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public static boolean f32657lL = false;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public static long f32656l1Lll = 120000;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static boolean f32650I1IILIIL = false;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iiiL.LlIl f32661IL1Iii = new iiiL.LlIl();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public HashMap f32663ILil = new HashMap(5);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public HashSet f32660I1I = new HashSet(5);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public HashMap f18684IL = new HashMap(5);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public HashSet f32664Ilil = new HashSet(5);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public HashMap f18702lLi1LL = new HashMap(5);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ThreadLocal f18695iILLL1 = new ThreadLocal();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public HashMap f18685IiL = new HashMap(5);

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public HashMap f18692L11I = new HashMap(5);

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ThreadLocal f18705il = new ThreadLocal();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public ThreadLocal f32662ILL = new ThreadLocal();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f18690Ll1 = 0;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Object f18698lIiI = new Object();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public iiiL.lLi1LL f18682ILl = new iiiL.lLi1LL();

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Hashtable f32667Lil = new Hashtable(5);

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public ThreadLocal f32668LlLI1 = new ThreadLocal();

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public p172ll1lLI.llL1ii f18700lIlii = new p172ll1lLI.llL1ii(5);

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public p172ll1lLI.lIlii f32669iIi1 = new p172ll1lLI.lIlii(5);

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public Map f32670iIlLiL = new Hashtable();

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public HashSet f18706lL = new HashSet(20);

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public Map f32658I11L = new HashMap();

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final IEclipsePreferences[] f18707l = new IEclipsePreferences[2];

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final lIiI f187101 = new lIiI();

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public ThreadLocal f18693LlLLL = new ThreadLocal();

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public iiiL.I11L f18699lIII = iiiL.I11L.I1I();

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public ThreadLocal f32665LL1IL = new ThreadLocal();

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public HashSet f18687L111 = new HashSet(11);

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.core.lIiI f18709LLlI1 = new org.greenrobot.eclipse.jdt.internal.core.lIiI();

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public Map f32671llI = new HashMap(5);

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public HashMap f18697l1IIi1 = new HashMap(5);

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public WeakHashMap f18691L1l = new WeakHashMap();

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public ThreadLocal f18704iILLl = new ThreadLocal();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Map f18711 = new HashMap();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Object f18686L11 = new Object();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public C3744ILl f18703lliiI1 = new C3744ILl();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public IEclipsePreferences.IL1Iii f32666LLL = new iILLL1();

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IEclipsePreferences.IL1Iii f18694iI1iI = new IiL();

    public enum ArchiveValidity {
        BAD_FORMAT,
        UNABLE_TO_READ,
        FILE_NOT_FOUND,
        VALID;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static ArchiveValidity[] valuesCustom() {
            ArchiveValidity[] archiveValidityArrValuesCustom = values();
            int length = archiveValidityArrValuesCustom.length;
            ArchiveValidity[] archiveValidityArr = new ArchiveValidity[length];
            System.arraycopy(archiveValidityArrValuesCustom, 0, archiveValidityArr, 0, length);
            return archiveValidityArr;
        }

        public boolean isValid() {
            return this == VALID;
        }
    }

    public class I1I implements liLi.ILil {
        @Override // liLi.ILil
        public boolean IL1Iii(String str) {
            return true;
        }

        @Override // liLi.ILil
        public void ILil() {
        }

        @Override // liLi.ILil
        /* JADX INFO: renamed from: I丨L */
        public /* synthetic */ boolean mo2227IL() {
            return liLi.IL1Iii.IL1Iii(this);
        }

        @Override // liLi.ILil
        public void cancel() {
        }

        public I1I() {
        }

        @Override // liLi.ILil
        public boolean I1I(p165lil.llI lli2) {
            return lli2 == null || !lli2.isCanceled();
        }

        @Override // liLi.ILil
        public String Ilil() {
            return "";
        }
    }

    public class IL1Iii extends org.greenrobot.eclipse.jdt.core.IL1Iii {
        @Override // org.greenrobot.eclipse.jdt.core.IL1Iii
        public void I1I(InterfaceC1101 interfaceC1101, LlLLL llLLL) {
        }

        public IL1Iii() {
        }
    }

    public class ILL implements llI.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.core.Lil[] f32675I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.core.lIiI f32677ILil;

        public ILL(org.greenrobot.eclipse.jdt.core.lIiI liii, org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
            this.f32677ILil = liii;
            this.f32675I1I = lilArr;
        }

        @Override // LlIII.llI.ILil
        public String IL1Iii(Object obj) {
            StringBuffer stringBuffer = new StringBuffer("\t\t");
            if (obj == null) {
                stringBuffer.append("<null>");
                return stringBuffer.toString();
            }
            stringBuffer.append(this.f32677ILil.getDescription());
            stringBuffer.append(" {\n");
            for (int i = 0; i < this.f32675I1I.length; i++) {
                stringBuffer.append(" \t\t\t");
                stringBuffer.append(this.f32675I1I[i]);
                stringBuffer.append('\n');
            }
            stringBuffer.append(" \t\t}");
            return stringBuffer.toString();
        }
    }

    public class ILil extends iI1Lll.LlLI1 {

        /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
        public final /* synthetic */ iI1Lll.IiL[] f18712iILilI;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(String str, iI1Lll.IiL[] iiLArr) {
            super(str);
            this.f18712iILilI = iiLArr;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static class C3744ILl implements IEclipsePreferences.ILil {
        /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.ILil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void IL1Iii(org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.PreferenceChangeEvent r10) {
            /*
                Method dump skipped, instruction units count: 355
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.C3744ILl.IL1Iii(org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences$PreferenceChangeEvent):void");
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$I丨L, reason: invalid class name */
    public class IL implements p055LLiII.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Hashtable f32678IL1Iii;

        public IL(Hashtable hashtable) {
            this.f32678IL1Iii = hashtable;
        }

        @Override // p055LLiII.IL
        public void IL1Iii(int i, char[] cArr, char[] cArr2, char[][] cArr3, String str, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
            String str2 = cArr == null ? "" : new String(cArr);
            Map map = (Map) this.f32678IL1Iii.get(str2);
            if (map == null) {
                map = new HashMap(3);
            }
            map.put(new String(cArr2), str);
            this.f32678IL1Iii.put(str2, map);
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$I丨iL, reason: invalid class name */
    public class IiL implements IEclipsePreferences.IL1Iii {
        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.IL1Iii
        public void ILil(IEclipsePreferences.NodeChangeEvent nodeChangeEvent) {
        }

        public IiL() {
        }

        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.IL1Iii
        public void IL1Iii(IEclipsePreferences.NodeChangeEvent nodeChangeEvent) {
            org.greenrobot.osgi.service.prefs.IL1Iii child = nodeChangeEvent.getChild();
            IEclipsePreferences[] iEclipsePreferencesArr = JavaModelManager.this.f18707l;
            if (child == iEclipsePreferencesArr[1]) {
                iEclipsePreferencesArr[1] = p074L1lI.IL1Iii.f23361IL1Iii.IL1Iii("org.greenrobot.eclipse.jdt.core");
            }
        }
    }

    public static class LlLI1 {

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public static final C1 f18714lIlii = new iI1iI();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public org.greenrobot.eclipse.jdt.core.Lil[] f32682I1I;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public Map f32684ILL;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public Hashtable f18715ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public C1 f32686Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public org.greenrobot.eclipse.jdt.core.Lil[] f18716IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public org.greenrobot.eclipse.jdt.core.Lil[] f18717IiL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public Hashtable f32687Lil;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public volatile Map f32688LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public InterfaceC1101 f18718Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public C1 f18719L11I;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public IEclipsePreferences f18721lIiI;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public Map f18724il;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f18723lLi1LL = 0;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f18720iILLL1 = false;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f32685ILil = false;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f32683IL1Iii = null;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public p172ll1lLI.IiL f18722llL1ii = new p172ll1lLI.IiL(10);

        public synchronized org.greenrobot.eclipse.jdt.core.Lil[] I1I() {
            if (this.f18719L11I == f18714lIlii) {
                return null;
            }
            return this.f18717IiL;
        }

        public synchronized org.greenrobot.eclipse.jdt.internal.core.L11I Ilil() throws Throwable {
            try {
                try {
                    JavaModelManager.m15021().m150651iIl();
                    return m15080IiL(null, null, null, null, this.f18723lLi1LL, true);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public synchronized org.greenrobot.eclipse.jdt.core.Lil[][] m15079IL(org.greenrobot.eclipse.jdt.internal.core.lIlii lilii) {
            org.greenrobot.eclipse.jdt.core.Lil[][] lilArrM15148L1l;
            C1 ii1ii;
            InterfaceC1101 path = null;
            try {
                lilArrM15148L1l = lilii.m15148L1l(null);
                ii1ii = iI1iI.f15617ILl;
            } catch (IOException e) {
                org.greenrobot.eclipse.jdt.core.Lil[][] lilArr = {org.greenrobot.eclipse.jdt.internal.core.lIlii.f18782ili11, ClasspathEntry.f32612iIi1};
                ii1ii = p172ll1lLI.L11I.f17502i11LL.equals(e.getMessage()) ? new iI1iI(1000, p172ll1lLI.L11I.m13661IiL(p172ll1lLI.L11I.f31633I1, lilii.IL1Iii(), p172ll1lLI.L11I.f17502i11LL)) : new iI1iI(1000, p172ll1lLI.L11I.IL1Iii(p172ll1lLI.L11I.f17462ILLIi, lilii.IL1Iii()));
                lilArrM15148L1l = lilArr;
            } catch (CoreException unused) {
                lilArrM15148L1l = new org.greenrobot.eclipse.jdt.core.Lil[][]{org.greenrobot.eclipse.jdt.internal.core.lIlii.f18782ili11, ClasspathEntry.f32612iIi1};
                ii1ii = new iI1iI(1000, p172ll1lLI.L11I.IL1Iii(p172ll1lLI.L11I.f17462ILLIi, lilii.IL1Iii()));
            } catch (ClasspathEntry.AssertionFailedException e2) {
                org.greenrobot.eclipse.jdt.core.Lil[][] lilArr2 = {org.greenrobot.eclipse.jdt.internal.core.lIlii.f18782ili11, ClasspathEntry.f32612iIi1};
                iI1iI ii1ii2 = new iI1iI(1000, p172ll1lLI.L11I.m13662L11I(p172ll1lLI.L11I.f17484ili11, new String[]{lilii.IL1Iii(), e2.getMessage()}));
                lilArrM15148L1l = lilArr2;
                ii1ii = ii1ii2;
            }
            org.greenrobot.eclipse.jdt.core.Lil[] lilArr3 = lilArrM15148L1l[0];
            int length = lilArr3.length;
            if (length > 0) {
                int i = length - 1;
                org.greenrobot.eclipse.jdt.core.Lil lil = lilArr3[i];
                if (lil.IL1Iii() == 10) {
                    path = lil.getPath();
                    org.greenrobot.eclipse.jdt.core.Lil[] lilArr4 = new org.greenrobot.eclipse.jdt.core.Lil[i];
                    System.arraycopy(lilArrM15148L1l[0], 0, lilArr4, 0, i);
                    lilArrM15148L1l[0] = lilArr4;
                }
            }
            m15082iILLL1(lilArrM15148L1l[0], lilArrM15148L1l[1], path, ii1ii);
            return lilArrM15148L1l;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public org.greenrobot.eclipse.jdt.internal.core.L11I m15080IiL(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, Map map, Map map2, C1 c1, int i, boolean z) {
            return m15081L11I(lilArr, null, map, map2, c1, i, z);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public synchronized org.greenrobot.eclipse.jdt.internal.core.L11I m15081L11I(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, org.greenrobot.eclipse.jdt.core.Lil[] lilArr2, Map map, Map map2, C1 c1, int i, boolean z) {
            if (this.f18723lLi1LL != i) {
                return null;
            }
            return m15083lLi1LL(this.f32682I1I, lilArr2, this.f18718Ll1, this.f32686Ilil, lilArr, map, map2, c1, z);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public synchronized org.greenrobot.eclipse.jdt.internal.core.L11I m15082iILLL1(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, org.greenrobot.eclipse.jdt.core.Lil[] lilArr2, InterfaceC1101 interfaceC1101, C1 c1) throws Throwable {
            try {
                try {
                    this.f18723lLi1LL++;
                    return m15083lLi1LL(lilArr, lilArr2, interfaceC1101, c1, null, null, null, null, true);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }

        public void ILil() {
            org.greenrobot.eclipse.jdt.core.Lil[] lilArr = this.f18717IiL;
            if (lilArr == null) {
                return;
            }
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            C3408il c3408il = javaModelManagerM15021.f18708;
            Hashtable hashtableM15127iILLL1 = javaModelManagerM15021.f18709LLlI1.m15127iILLL1();
            Map map = JavaModelManager.m15020LLlI1().f18767L11I;
            for (org.greenrobot.eclipse.jdt.core.Lil lil : lilArr) {
                if (lil.mo14468lLi1LL() == 1) {
                    InterfaceC1101 path = lil.getPath();
                    if (map.get(path) == null) {
                        hashtableM15127iILLL1.remove(path);
                        c3408il.LLL(path);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final org.greenrobot.eclipse.jdt.internal.core.L11I m15083lLi1LL(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, org.greenrobot.eclipse.jdt.core.Lil[] lilArr2, InterfaceC1101 interfaceC1101, C1 c1, org.greenrobot.eclipse.jdt.core.Lil[] lilArr3, Map map, Map map2, C1 c12, boolean z) {
            if (JavaModelManager.f18673I) {
                throw null;
            }
            org.greenrobot.eclipse.jdt.internal.core.L11I l11iIL1Iii = z ? IL1Iii() : null;
            if (lilArr2 != null) {
                this.f18716IL = lilArr2;
            }
            if (this.f18716IL == null) {
                this.f18716IL = ClasspathEntry.f32612iIi1;
            }
            this.f32682I1I = lilArr;
            this.f18718Ll1 = interfaceC1101;
            this.f32686Ilil = c1;
            this.f18717IiL = lilArr3;
            this.f18724il = map;
            this.f32684ILL = map2;
            this.f18719L11I = c12;
            this.f18722llL1ii = new p172ll1lLI.IiL(10);
            return l11iIL1Iii;
        }

        public String toString() {
            new StringBuffer().append("Info for ");
            throw null;
        }

        public LlLI1(iI1Lll.IiL iiL) {
        }

        public org.greenrobot.eclipse.jdt.internal.core.L11I IL1Iii() {
            return JavaModelManager.m15021().f18709LLlI1.IL1Iii(null, this.f32682I1I, this.f18718Ll1, this.f18717IiL);
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$Ll丨1, reason: invalid class name */
    public class Ll1 implements llI.ILil {
        public Ll1() {
        }

        @Override // LlIII.llI.ILil
        public String IL1Iii(Object obj) {
            StringBuffer stringBuffer = new StringBuffer("\t\t");
            if (obj == null) {
                stringBuffer.append("<null>");
                return stringBuffer.toString();
            }
            stringBuffer.append(obj);
            return stringBuffer.toString();
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements llI.ILil {
        public L11I() {
        }

        @Override // LlIII.llI.ILil
        public String IL1Iii(Object obj) {
            return ((LlLLL) obj).IL1Iii();
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements IEclipsePreferences.IL1Iii {
        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.IL1Iii
        public void ILil(IEclipsePreferences.NodeChangeEvent nodeChangeEvent) {
        }

        public iILLL1() {
        }

        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.IL1Iii
        public void IL1Iii(IEclipsePreferences.NodeChangeEvent nodeChangeEvent) {
            org.greenrobot.osgi.service.prefs.IL1Iii child = nodeChangeEvent.getChild();
            IEclipsePreferences[] iEclipsePreferencesArr = JavaModelManager.this.f18707l;
            if (child == iEclipsePreferencesArr[0]) {
                iEclipsePreferencesArr[0] = p074L1lI.IiL.f23362IL1Iii.IL1Iii("org.greenrobot.eclipse.jdt.core");
                JavaModelManager.this.f18707l[0].mo10195L11I(new C3744ILl());
            }
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$lIi丨I, reason: invalid class name */
    public static class lIiI {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final int f32692ILil = I1L11L.I1I().size() - 1;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object[][] f32693IL1Iii = null;
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$lI丨lii, reason: invalid class name */
    public static class lIlii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Map f32694IL1Iii = new HashMap();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Object f32695ILil;

        public void I1I(InterfaceC1101 interfaceC1101, ZipFile zipFile) {
            ZipFile zipFile2 = (ZipFile) this.f32694IL1Iii.put(interfaceC1101, zipFile);
            if (zipFile2 == null || !JavaModelManager.f32651L1iI1) {
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            System.out.println("(" + threadCurrentThread + ") [ZipCache[" + this.f32695ILil + "].setCache()] leaked ZipFile on " + zipFile2.getName() + " for path: " + interfaceC1101);
        }

        public ZipFile ILil(InterfaceC1101 interfaceC1101) {
            return (ZipFile) this.f32694IL1Iii.get(interfaceC1101);
        }

        public lIlii(Object obj) {
            this.f32695ILil = obj;
        }

        public void IL1Iii() {
            Thread threadCurrentThread = Thread.currentThread();
            for (ZipFile zipFile : this.f32694IL1Iii.values()) {
                try {
                    if (JavaModelManager.f32651L1iI1) {
                        System.out.println("(" + threadCurrentThread + ") [ZipCache[" + this.f32695ILil + "].flush()] Closing ZipFile on " + zipFile.getName());
                    }
                    zipFile.close();
                } catch (IOException unused) {
                    I1L11L.m14424Ll1();
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$ll丨L1ii, reason: invalid class name */
    public static class llL1ii implements InterfaceC1116 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public org.greenrobot.eclipse.jdt.internal.core.ILL f32696I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f32697IL1Iii = 0;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public InterfaceC1116 f32698ILil;

        public org.greenrobot.eclipse.jdt.core.LlLI1 Ilil() {
            return this.f32696I1I;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public InterfaceC1116 m15084IL() {
            org.greenrobot.eclipse.jdt.internal.core.ILL ill;
            i1 i1Var;
            InterfaceC1116 interfaceC1116 = this.f32698ILil;
            return (interfaceC1116 != null || (i1Var = (ill = this.f32696I1I).f32633i1) == null) ? interfaceC1116 : i1Var.I1I(ill);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Info for ");
            stringBuffer.append(this.f32696I1I.m15093LLil());
            stringBuffer.append("\nUse count = ");
            stringBuffer.append(this.f32697IL1Iii);
            stringBuffer.append("\nProblem requestor:\n  ");
            stringBuffer.append(this.f32698ILil);
            if (this.f32698ILil == null) {
                InterfaceC1116 interfaceC1116M15084IL = m15084IL();
                stringBuffer.append("\nOwner problem requestor:\n  ");
                stringBuffer.append(interfaceC1116M15084IL);
            }
            return stringBuffer.toString();
        }

        public llL1ii(org.greenrobot.eclipse.jdt.internal.core.ILL ill, InterfaceC1116 interfaceC1116) {
            this.f32696I1I = ill;
            this.f32698ILil = interfaceC1116;
        }

        @Override // org.greenrobot.eclipse.jdt.core.InterfaceC1116
        public void I1I() {
            InterfaceC1116 interfaceC1116M15084IL = m15084IL();
            if (interfaceC1116M15084IL == null) {
                return;
            }
            interfaceC1116M15084IL.I1I();
        }

        @Override // org.greenrobot.eclipse.jdt.core.InterfaceC1116
        public void IL1Iii(p046LIIi.IL il2) {
            InterfaceC1116 interfaceC1116M15084IL = m15084IL();
            if (interfaceC1116M15084IL == null) {
                return;
            }
            interfaceC1116M15084IL.IL1Iii(il2);
        }

        @Override // org.greenrobot.eclipse.jdt.core.InterfaceC1116
        public void ILil() {
            InterfaceC1116 interfaceC1116M15084IL = m15084IL();
            if (interfaceC1116M15084IL == null) {
                return;
            }
            interfaceC1116M15084IL.ILil();
        }

        @Override // org.greenrobot.eclipse.jdt.core.InterfaceC1116
        public boolean isActive() {
            InterfaceC1116 interfaceC1116M15084IL = m15084IL();
            if (interfaceC1116M15084IL != null && interfaceC1116M15084IL.isActive()) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements org.greenrobot.eclipse.jdt.core.lIiI {
        @Override // org.greenrobot.eclipse.jdt.core.lIiI
        public org.greenrobot.eclipse.jdt.core.Lil[] IL1Iii() {
            return null;
        }

        @Override // org.greenrobot.eclipse.jdt.core.lIiI
        public String getDescription() {
            return "Container Initialization In Progress";
        }

        public String toString() {
            return getDescription();
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$丨il, reason: invalid class name and case insensitive filesystem */
    public class C3745il implements llI.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.core.Lil[] f32699I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.core.lIiI f32701ILil;

        public C3745il(org.greenrobot.eclipse.jdt.core.lIiI liii, org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
            this.f32701ILil = liii;
            this.f32699I1I = lilArr;
        }

        @Override // LlIII.llI.ILil
        public String IL1Iii(Object obj) {
            StringBuffer stringBuffer = new StringBuffer("\t\t");
            if (obj == null) {
                stringBuffer.append("<null>");
                return stringBuffer.toString();
            }
            stringBuffer.append(this.f32701ILil.getDescription());
            stringBuffer.append(" {\n");
            if (this.f32699I1I == null) {
                stringBuffer.append(" \t\t\t");
                stringBuffer.append("<null>\n");
            } else {
                for (int i = 0; i < this.f32699I1I.length; i++) {
                    stringBuffer.append(" \t\t\t");
                    stringBuffer.append(this.f32699I1I[i]);
                    stringBuffer.append('\n');
                }
            }
            stringBuffer.append(" \t\t}");
            return stringBuffer.toString();
        }
    }

    public synchronized boolean I11L(boolean z) {
        int i = this.f18690Ll1;
        if (i == 0) {
            this.f18690Ll1 = 1;
            return true;
        }
        if (i != 3) {
            return false;
        }
        if (z) {
            return false;
        }
        this.f18690Ll1 = 1;
        return true;
    }

    public final synchronized InterfaceC1101 IIi1II(String str) {
        InterfaceC1101 interfaceC1101 = (InterfaceC1101) this.f32663ILil.get(str);
        if (interfaceC1101 != null) {
            return interfaceC1101;
        }
        return i1(str);
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public synchronized void m15025IL11L(String str, InterfaceC1101 interfaceC1101) {
        Set setM15069i = m15069i();
        if (interfaceC1101 == f18672ILLIi) {
            setM15069i.add(str);
            return;
        }
        setM15069i.remove(str);
        if (interfaceC1101 == null) {
            this.f32663ILil.put(str, f18671I1L11L);
            this.f32660I1I.remove(str);
            this.f18684IL.remove(str);
        } else {
            this.f32663ILil.put(str, interfaceC1101);
        }
        this.f18702lLi1LL.remove(str);
    }

    public synchronized Object ILI1Ll(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1) {
        throw null;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public LlLI1 m15026ILLIi(iI1Lll.IiL iiL) throws JavaModelException {
        LlLI1 llLI1M15023I1L11L = m15023I1L11L(iiL, false);
        if (llLI1M15023I1L11L != null) {
            return llLI1M15023I1L11L;
        }
        if (org.greenrobot.eclipse.jdt.internal.core.lIlii.m15134lIiILl1(iiL)) {
            return m15023I1L11L(iiL, true);
        }
        throw ((org.greenrobot.eclipse.jdt.internal.core.lIlii) I1L11L.ILil(iiL)).m15100IL1iLI();
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public ZipFile m15028I(InterfaceC1101 interfaceC1101) {
        return m15048iiIIi11(interfaceC1101, true);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public synchronized Object m15029IIi(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        Object obj;
        HashMap map = (HashMap) this.f32665LL1IL.get();
        if (map == null || (obj = map.get(i11l)) == null) {
            throw null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final synchronized void m15031IiL() {
        this.f18690Ll1 = 3;
    }

    public synchronized String L1iI1(String str) {
        return (String) this.f18700lIlii.IL1Iii(str);
    }

    public boolean L1ii1(String[] strArr, InterfaceC1101[] interfaceC1101Arr) {
        String str;
        InterfaceC1101 interfaceC1101IIi1II;
        if (strArr.length != 1 || (interfaceC1101IIi1II = IIi1II((str = strArr[0]))) == null) {
            return false;
        }
        InterfaceC1101 interfaceC1101 = interfaceC1101Arr[0];
        if (!interfaceC1101IIi1II.equals(interfaceC1101)) {
            return false;
        }
        m15025IL11L(str, interfaceC1101);
        return true;
    }

    public synchronized void LII() {
        throw null;
    }

    public synchronized Object LL(org.greenrobot.eclipse.jdt.core.I11L i11l, Object obj, boolean z, Map map) {
        throw null;
    }

    public synchronized Object Liil1L1l(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        Object obj;
        HashMap map = (HashMap) this.f32665LL1IL.get();
        if (map == null || (obj = map.get(i11l)) == null) {
            throw null;
        }
        return obj;
    }

    public synchronized org.greenrobot.eclipse.jdt.core.lIiI Lil(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        if (m15060llL1ii(llLLL, interfaceC1101)) {
            return f18679li11;
        }
        Map map = (Map) this.f18685IiL.get(llLLL);
        if (map == null) {
            return null;
        }
        return (org.greenrobot.eclipse.jdt.core.lIiI) map.get(interfaceC1101);
    }

    public synchronized org.greenrobot.eclipse.jdt.core.lIiI LlLI1(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        Map map = (Map) this.f18685IiL.get(llLLL);
        if (map == null) {
            return iIilII1(interfaceC1101, llLLL);
        }
        org.greenrobot.eclipse.jdt.core.lIiI liii = (org.greenrobot.eclipse.jdt.core.lIiI) map.get(interfaceC1101);
        if (liii != null) {
            return liii;
        }
        return iIilII1(interfaceC1101, llLLL);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final iiiL.LlLI1 m15040L1l(iiiL.LlLI1 llLI1) {
        throw null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized String m15041L11I(String str) {
        throw null;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.lIiI m15042LlLLL(InterfaceC1101 interfaceC1101, LlLLL llLLL) {
        org.greenrobot.eclipse.jdt.core.lIiI liiiLil = Lil(llLLL, interfaceC1101);
        if (liiiLil != null) {
            return liiiLil;
        }
        if (m15045iILLL1()) {
            try {
                return I1(llLLL, interfaceC1101);
            } finally {
                m15031IiL();
            }
        }
        org.greenrobot.eclipse.jdt.core.lIiI liiiM15070i11i = m15070i11i(llLLL, interfaceC1101);
        m15027ILl(llLLL, interfaceC1101);
        new C3746lIII(interfaceC1101, new LlLLL[]{llLLL}, new org.greenrobot.eclipse.jdt.core.lIiI[]{liiiM15070i11i}).I11li1(null);
        return liiiM15070i11i;
    }

    public boolean iIi1(InterfaceC1101 interfaceC1101, LlLLL[] llLLLArr, org.greenrobot.eclipse.jdt.core.lIiI[] liiiArr) {
        if (llLLLArr.length != 1) {
            return false;
        }
        org.greenrobot.eclipse.jdt.core.lIiI liii = liiiArr[0];
        LlLLL llLLL = llLLLArr[0];
        if (!m15060llL1ii(llLLL, interfaceC1101)) {
            return false;
        }
        org.greenrobot.eclipse.jdt.core.lIiI liiiLlLI1 = LlLI1(llLLL, interfaceC1101);
        if (liii == null) {
            if (liiiLlLI1 != null) {
                return false;
            }
            m15059lIlii(llLLL, interfaceC1101, null);
            return true;
        }
        org.greenrobot.eclipse.jdt.core.Lil[] lilArrIL1Iii = liii.IL1Iii();
        if (liiiLlLI1 == null) {
            if (lilArrIL1Iii.length == 0) {
                m15059lIlii(llLLL, interfaceC1101, liii);
                return true;
            }
            if (f18676iILilI || f18680i11i) {
                m15074li1Ii1i(interfaceC1101, llLLLArr, liiiArr, liii, lilArrIL1Iii, null);
            }
            return false;
        }
        org.greenrobot.eclipse.jdt.core.Lil[] lilArrIL1Iii2 = liiiLlLI1.IL1Iii();
        if (lilArrIL1Iii2.length != lilArrIL1Iii.length) {
            if (f18676iILilI || f18680i11i) {
                m15074li1Ii1i(interfaceC1101, llLLLArr, liiiArr, liii, lilArrIL1Iii, lilArrIL1Iii2);
            }
            return false;
        }
        JavaModelManager javaModelManager = this;
        int length = lilArrIL1Iii.length;
        int i = 0;
        while (i < length) {
            org.greenrobot.eclipse.jdt.core.Lil lil = lilArrIL1Iii[i];
            if (lil == null) {
                if (f18676iILilI || f18680i11i) {
                    lI11lLL(llLLL, interfaceC1101, lilArrIL1Iii);
                }
                return false;
            }
            if (!lil.equals(lilArrIL1Iii2[i])) {
                if (f18676iILilI || f18680i11i) {
                    javaModelManager.m15074li1Ii1i(interfaceC1101, llLLLArr, liiiArr, liii, lilArrIL1Iii, lilArrIL1Iii2);
                }
                return false;
            }
            i++;
            javaModelManager = this;
        }
        m15059lIlii(llLLL, interfaceC1101, liii);
        return true;
    }

    public synchronized void iIlLiL(LlLLL llLLL) {
        try {
            Map map = (Map) this.f18705il.get();
            if (map != null) {
                map.remove(llLLL);
            }
            this.f18685IiL.remove(llLLL);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final synchronized boolean m15045iILLL1() {
        int i = this.f18690Ll1;
        if (i != 1) {
            return i == 2;
        }
        this.f18690Ll1 = 2;
        return true;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public InterfaceC1101 m15050ili11(InterfaceC1101 interfaceC1101, boolean z) {
        int iI1;
        if (interfaceC1101 == null || (iI1 = interfaceC1101.i1()) == 0) {
            return null;
        }
        String strMo13227lIII = interfaceC1101.mo13227lIII(0);
        InterfaceC1101 interfaceC1101I1 = z ? i1(strMo13227lIII) : I1L11L.m14429lLi1LL(strMo13227lIII);
        if (interfaceC1101I1 == null) {
            return null;
        }
        return iI1 > 1 ? interfaceC1101I1.llI(interfaceC1101.mo13232i11i(1)) : interfaceC1101I1;
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public synchronized InterfaceC1101 m15051iliiL(String str) {
        if (m15069i().contains(str)) {
            return f18672ILLIi;
        }
        return (InterfaceC1101) this.f32663ILil.get(str);
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public synchronized void m15053i1I1I1l(org.greenrobot.eclipse.jdt.core.I11L i11l, Object obj) {
        throw null;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public synchronized void m15059lIlii(LlLLL llLLL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.lIiI liii) {
        if (liii == f18679li11) {
            m15039Ll1(llLLL, interfaceC1101);
            return;
        }
        I11li1(llLLL, interfaceC1101);
        Map map = (Map) this.f18685IiL.get(llLLL);
        if (map == null) {
            map = new HashMap(1);
            this.f18685IiL.put(llLLL, map);
        }
        if (liii == null) {
            map.remove(interfaceC1101);
        } else {
            map.put(interfaceC1101, liii);
        }
        Map map2 = (Map) this.f18692L11I.get(llLLL);
        if (map2 != null) {
            map2.remove(interfaceC1101);
        }
    }

    public synchronized char[] lL(char[] cArr) {
        return this.f32669iIi1.IL1Iii(cArr);
    }

    public synchronized org.greenrobot.eclipse.jdt.core.I11L llI(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        throw null;
    }

    public static class Lil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f32680IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ArchiveValidity f32681ILil;

        public Lil(long j, ArchiveValidity archiveValidity) {
            this.f32680IL1Iii = j;
            this.f32681ILil = archiveValidity;
        }
    }

    public static /* synthetic */ int[] IL1Iii() {
        int[] iArr = f32655ill1LI1l;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[ArchiveValidity.valuesCustom().length];
        try {
            iArr2[ArchiveValidity.BAD_FORMAT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[ArchiveValidity.FILE_NOT_FOUND.ordinal()] = 3;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[ArchiveValidity.UNABLE_TO_READ.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ArchiveValidity.VALID.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f32655ill1LI1l = iArr2;
        return iArr2;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static iI m15013LlIl() {
        if (f32653iI.f18688LIll == null) {
            iI iIVar = new iI();
            synchronized (f32653iI) {
                try {
                    JavaModelManager javaModelManager = f32653iI;
                    if (javaModelManager.f18688LIll == null) {
                        javaModelManager.f18688LIll = iIVar;
                    }
                } finally {
                }
            }
        }
        return f32653iI.f18688LIll;
    }

    public static llI iI() {
        if (f32653iI.f18683IIi == null) {
            llI lli2 = new llI();
            synchronized (f32653iI) {
                try {
                    JavaModelManager javaModelManager = f32653iI;
                    if (javaModelManager.f18683IIi == null) {
                        javaModelManager.f18683IIi = lli2;
                    }
                } finally {
                }
            }
        }
        return f32653iI.f18683IIi;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public static Map m15014iI1L1Ll(LlLLL llLLL, boolean z, p165lil.llI lli2, LlLI1 llLI1) throws JavaModelException {
        if (f18675LlLiLL || p055LLiII.I1I.f22726I1I) {
            StringBuffer stringBuffer = new StringBuffer("JavaModelManager.secondaryTypesSearch(");
            stringBuffer.append(llLLL.IL1Iii());
            stringBuffer.append(AbstractJsonLexerKt.COMMA);
            stringBuffer.append(z);
            stringBuffer.append(')');
            p172ll1lLI.LlLI1.LLL(stringBuffer.toString());
        }
        Hashtable hashtable = new Hashtable(3);
        IL il2 = new IL(hashtable);
        LIll[] lIllArrMo14482 = llLLL.mo14482();
        int length = lIllArrMo14482.length;
        LIll[] lIllArr = new LIll[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (lIllArrMo14482[i2].getKind() == 1) {
                lIllArr[i] = lIllArrMo14482[i2];
                i++;
            }
        }
        if (i < length) {
            LIll[] lIllArr2 = new LIll[i];
            System.arraycopy(lIllArr, 0, lIllArr2, 0, i);
            lIllArr = lIllArr2;
        }
        new p055LLiII.I1I().m2225lLi1LL(lIllArr, il2, z, lli2);
        Hashtable hashtable2 = new Hashtable(hashtable.size());
        for (Map.Entry entry : hashtable.entrySet()) {
            String str = (String) entry.getKey();
            Map map = (Map) entry.getValue();
            HashMap map2 = new HashMap(map.size());
            for (Map.Entry entry2 : map.entrySet()) {
                if (p172ll1lLI.LlLI1.m13642LlLLL((String) entry2.getValue())) {
                    iI1Lll.Lil.I1I();
                    throw null;
                }
            }
            hashtable2.put(str, map2);
        }
        if (llLI1.f32687Lil == null || llLI1.f32688LlLI1 != null) {
            llLI1.f32687Lil = hashtable2;
            if (f18675LlLiLL || p055LLiII.I1I.f22726I1I) {
                System.out.print(Thread.currentThread() + "\t-> secondary paths stored in cache: ");
                System.out.println();
                for (Map.Entry entry3 : hashtable2.entrySet()) {
                    p172ll1lLI.LlLI1.LLL("\t\t- " + ((String) entry3.getKey()) + '-' + entry3.getValue());
                }
            }
        }
        return llLI1.f32687Lil;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static void m15015iI1LI(String str, String str2, boolean z) {
        int iIndexOf = str.indexOf(124, 51);
        if (str2 != null) {
            str2 = str2.trim();
        }
        if (iIndexOf > 0) {
            m150171(m15021().m15052ill().I11L(str.substring(51, iIndexOf).trim()), new LlIl(str.substring(iIndexOf + 1).trim()), str2, z);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static iiiL.I11L m15016l1IIi1() {
        return f32653iI.f18699lIII;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static C3408il m15019iILLl() {
        return f32653iI.f18708;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.core.lIiI m15020LLlI1() {
        return f32653iI.f18709LLlI1;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final JavaModelManager m15021() {
        return f32653iI;
    }

    public final org.greenrobot.eclipse.jdt.core.lIiI I1(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        if (f32649I1) {
            Li1l(llLLL, interfaceC1101);
        }
        new HashMap();
        iI1Lll.Lil.I1I();
        throw null;
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final void m15022I11IIi(LlLLL llLLL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.IL1Iii iL1Iii) {
        p172ll1lLI.LlLI1.LLL("CPContainer INIT - FAILED (and failure container is null)\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101 + "\n\tinitializer: " + iL1Iii);
    }

    public void I11li1(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        Set set;
        Map map = (Map) this.f18705il.get();
        if (map == null || (set = (Set) map.get(llLLL)) == null) {
            return;
        }
        set.remove(interfaceC1101);
        if (set.size() == 0) {
            map.remove(llLLL);
        }
        if (map.size() == 0) {
            this.f18705il.set(null);
        }
    }

    public final void I1I(Hashtable hashtable) {
        hashtable.put("org.greenrobot.eclipse.jdt.core.compiler.problem.invalidImport", "error");
        hashtable.put("org.greenrobot.eclipse.jdt.core.compiler.problem.unreachableCode", "error");
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public LlLI1 m15023I1L11L(iI1Lll.IiL iiL, boolean z) {
        LlLI1 llLI1;
        synchronized (this.f32671llI) {
            try {
                llLI1 = (LlLI1) this.f32671llI.get(iiL);
                if (llLI1 == null && z) {
                    llLI1 = new LlLI1(iiL);
                    this.f32671llI.put(iiL, llLI1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return llLI1;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String m15024IIiI(String str) {
        if ("org.greenrobot.eclipse.jdt.core.encoding".equals(str)) {
            return I1L11L.m14425L11I();
        }
        if (ill1LI1l(str)) {
            return "error";
        }
        int iLLL = LLL(str);
        if (iLLL == 0) {
            return null;
        }
        p074L1lI.IL ilI1I = lliiI1.I1I();
        String strILil = ilI1I.ILil(str, null, this.f18707l);
        if (strILil == null && iLLL == 1) {
            strILil = ilI1I.ILil(((String[]) this.f32658I11L.get(str))[0], null, this.f18707l);
        }
        if (strILil == null) {
            return null;
        }
        return strILil.trim();
    }

    public final void IL1(InterfaceC1101 interfaceC1101, LlLLL llLLL, org.greenrobot.eclipse.jdt.core.lIiI liii) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("CPContainer INIT - reentering access to project container during its initialization, will see previous value\n");
        stringBuffer.append("\tproject: " + llLLL.IL1Iii() + '\n');
        stringBuffer.append("\tcontainer path: " + interfaceC1101 + '\n');
        stringBuffer.append("\tprevious value: ");
        stringBuffer.append(liii.getDescription());
        stringBuffer.append(" {\n");
        org.greenrobot.eclipse.jdt.core.Lil[] lilArrIL1Iii = liii.IL1Iii();
        if (lilArrIL1Iii != null) {
            for (org.greenrobot.eclipse.jdt.core.Lil lil : lilArrIL1Iii) {
                stringBuffer.append(" \t\t");
                stringBuffer.append(lil);
                stringBuffer.append('\n');
            }
        }
        stringBuffer.append(" \t}");
        p172ll1lLI.LlLI1.LLL(stringBuffer.toString());
        new Exception("<Fake exception>").printStackTrace(System.out);
    }

    public void ILL(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        if (this.f18704iILLl.get() != null) {
            if (f32651L1iI1) {
                System.out.println("(" + Thread.currentThread() + ") [JavaModelManager.closeZipFile(ZipFile)] NOT closed ZipFile (cache exist!) on " + zipFile.getName());
                return;
            }
            return;
        }
        try {
            if (f32651L1iI1) {
                System.out.println("(" + Thread.currentThread() + ") [JavaModelManager.closeZipFile(ZipFile)] Closing ZipFile on " + zipFile.getName());
            }
            zipFile.close();
        } catch (IOException unused) {
            I1L11L.m14424Ll1();
            throw null;
        }
    }

    public void ILil(InterfaceC1101 interfaceC1101) {
        this.f18681IIiI.add(interfaceC1101);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.lIiI m15027ILl(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        Map map;
        Map map2 = (Map) this.f32662ILL.get();
        if (map2 == null || (map = (Map) map2.get(llLLL)) == null) {
            return null;
        }
        org.greenrobot.eclipse.jdt.core.lIiI liii = (org.greenrobot.eclipse.jdt.core.lIiI) map.remove(interfaceC1101);
        if (map.size() == 0) {
            map2.remove(llLLL);
        }
        if (map2.size() == 0) {
            this.f32662ILL.set(null);
        }
        return liii;
    }

    public void Ilil(InterfaceC1101 interfaceC1101, ArchiveValidity archiveValidity) {
        if (f18677iiIIi11) {
            System.out.println("Invalid JAR cache: adding " + interfaceC1101 + ", reason: " + archiveValidity);
        }
        synchronized (this.f18686L11) {
            this.f18711.put(interfaceC1101, new Lil(System.currentTimeMillis() + f32656l1Lll, archiveValidity));
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15030IL(InterfaceC1101 interfaceC1101) {
        if (this.f18689LlIl == null) {
            this.f18689LlIl = Collections.synchronizedSet(new HashSet());
        }
        Set set = this.f18689LlIl;
        if (set != null) {
            set.add(interfaceC1101);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public C3743ILl m15032L111() {
        return this.f18709LLlI1.m15128lLi1LL();
    }

    public void L1li1(String str, InterfaceC1101 interfaceC1101) {
        String str2 = "org.greenrobot.eclipse.jdt.core.classpathVariable." + str;
        if (interfaceC1101 == null) {
            m15034LIll().remove(str2);
        } else {
            m15034LIll().I1I(str2, interfaceC1101.toString());
        }
        try {
            m15034LIll().flush();
        } catch (BackingStoreException unused) {
        }
    }

    public boolean LI11(String str) {
        boolean zContains = this.f18706lL.contains(str);
        return !zContains ? this.f32658I11L.get(str) != null : zContains;
    }

    public final void LIiiILi(LlLLL llLLL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.IL1Iii iL1Iii) {
        p172ll1lLI.LlLI1.LLL("CPContainer INIT - triggering initialization\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101 + "\n\tinitializer: " + iL1Iii);
    }

    public void LIlLi(org.greenrobot.eclipse.jdt.internal.core.lIlii lilii) {
        synchronized (this.f32671llI) {
            try {
                lilii.L1iI1();
                LlLI1 llLI1 = (LlLI1) this.f32671llI.get(null);
                if (llLI1 != null) {
                    llLI1.f18715ILl = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public HashMap m15033LIl() {
        HashMap map = (HashMap) this.f32665LL1IL.get();
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        this.f32665LL1IL.set(map2);
        return map2;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public IEclipsePreferences m15034LIll() {
        return this.f18707l[0];
    }

    public final Hashtable LL1IL() {
        Map mapI1I = new p18811.IL().I1I();
        mapI1I.put("org.greenrobot.eclipse.jdt.core.compiler.debug.localVariable", "generate");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.compiler.codegen.unusedLocal", "preserve");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.compiler.taskTags", "TODO,FIXME,XXX");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.compiler.taskPriorities", "NORMAL,HIGH,NORMAL");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.compiler.taskCaseSensitive", TJAdUnitConstants.String.ENABLED);
        mapI1I.put("org.greenrobot.eclipse.jdt.core.compiler.doc.comment.support", TJAdUnitConstants.String.ENABLED);
        mapI1I.put("org.greenrobot.eclipse.jdt.core.compiler.problem.forbiddenReference", "error");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.builder.resourceCopyExclusionFilter", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.builder.invalidClasspath", "abort");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.builder.duplicateResourceTask", "warning");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.builder.cleanOutputFolder", "clean");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.computeJavaBuildOrder", "ignore");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.incompleteClasspath", "error");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.circularClasspath", "error");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.incompatibleJDKLevel", "ignore");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.classpath.mainOnlyProjectHasTestOnlyDependency", "error");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.classpath.outputOverlappingAnotherSource", "error");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.classpath.exclusionPatterns", TJAdUnitConstants.String.ENABLED);
        mapI1I.put("org.greenrobot.eclipse.jdt.core.classpath.multipleOutputLocations", TJAdUnitConstants.String.ENABLED);
        mapI1I.putAll(p186ll.ILil.ILil());
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.visibilityCheck", "disabled");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.deprecationCheck", "disabled");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.forceImplicitQualification", "disabled");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.fieldPrefixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.staticFieldPrefixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.staticFinalFieldPrefixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.localPrefixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.argumentPrefixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.fieldSuffixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.staticFieldSuffixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.staticFinalFieldSuffixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.localSuffixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.argumentSuffixes", "");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.forbiddenReferenceCheck", TJAdUnitConstants.String.ENABLED);
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.discouragedReferenceCheck", "disabled");
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.camelCaseMatch", TJAdUnitConstants.String.ENABLED);
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.substringMatch", TJAdUnitConstants.String.ENABLED);
        mapI1I.put("org.greenrobot.eclipse.jdt.core.codeComplete.suggestStaticImports", TJAdUnitConstants.String.ENABLED);
        mapI1I.put("org.greenrobot.eclipse.jdt.core.timeoutForParameterNameFromAttachedJavadoc", "50");
        return new Hashtable(mapI1I);
    }

    public int LLL(String str) {
        if (this.f18706lL.contains(str)) {
            return 2;
        }
        return this.f32658I11L.get(str) != null ? 1 : 0;
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public final void m15035LL(LlLLL llLLL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.IL1Iii iL1Iii) {
        p172ll1lLI.LlLI1.LLL("CPContainer INIT - FAILED (using failure container)\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101 + "\n\tinitializer: " + iL1Iii);
    }

    public final void Li1l(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        StringBuilder sb = new StringBuilder("CPContainer INIT - batching containers initialization\n\tproject to init: ");
        sb.append(llLLL == null ? AbstractJsonLexerKt.NULL : llLLL.IL1Iii());
        sb.append('\n');
        sb.append("\tcontainer path to init: ");
        sb.append(interfaceC1101);
        p172ll1lLI.LlLI1.LLL(sb.toString());
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public void m15036Li1IL1(iI1Lll.IiL[] iiLArr, p165lil.llI lli2) {
        new ILil(p172ll1lLI.L11I.f31641LI11, iiLArr).IliI();
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0033: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:52), block:B:12:0x0033 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Set LiL1(java.lang.String r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.io.File r1 = r7.m15058lIII(r8)
            r2 = 0
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.io.BufferedInputStream r4 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39
            int r2 = r3.readInt()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
        L1d:
            int r4 = r2 + (-1)
            if (r2 > 0) goto L25
        L21:
            r3.close()     // Catch: java.io.IOException -> L5c
            goto L5c
        L25:
            java.lang.String r2 = r3.readUTF()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            li丨l.丨丨 r2 = p165lil.LlIl.Lil(r2)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r0.add(r2)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            r2 = r4
            goto L1d
        L32:
            r8 = move-exception
            r2 = r3
            goto L61
        L35:
            r2 = move-exception
            goto L3d
        L37:
            r8 = move-exception
            goto L61
        L39:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
        L3d:
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L59
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = "Unable to read JavaModelManager "
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L32
            r1.append(r8)     // Catch: java.lang.Throwable -> L32
            java.lang.String r8 = " file"
            r1.append(r8)     // Catch: java.lang.Throwable -> L32
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Throwable -> L32
            p172ll1lLI.LlLI1.m13657(r2, r8)     // Catch: java.lang.Throwable -> L32
        L59:
            if (r3 == 0) goto L5c
            goto L21
        L5c:
            java.util.Set r8 = java.util.Collections.synchronizedSet(r0)
            return r8
        L61:
            if (r2 == 0) goto L66
            r2.close()     // Catch: java.io.IOException -> L66
        L66:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.LiL1(java.lang.String):java.util.Set");
    }

    public final void Ll1(String str, InterfaceC1101 interfaceC1101) {
        p172ll1lLI.LlLI1.LLL("CPVariable INIT - reentering access to variable during its initialization, will see previous value\n\tvariable: " + str + "\n\tprevious value: " + interfaceC1101);
        new Exception("<Fake exception>").printStackTrace(System.out);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.core.LlLI1[] m15037LlLiLL(org.greenrobot.eclipse.jdt.core.i1 r13, boolean r14) {
        /*
            r12 = this;
            java.util.HashMap r0 = r12.f18697l1IIi1
            monitor-enter(r0)
            r1 = 0
            if (r14 == 0) goto L12
            iiiL.iIlLiL r14 = iiiL.iIlLiL.f30261ILil     // Catch: java.lang.Throwable -> Lf
            if (r13 == r14) goto L12
            org.greenrobot.eclipse.jdt.core.LlLI1[] r14 = r12.m15037LlLiLL(r14, r1)     // Catch: java.lang.Throwable -> Lf
            goto L13
        Lf:
            r13 = move-exception
            goto L7c
        L12:
            r14 = 0
        L13:
            java.util.HashMap r2 = r12.f18697l1IIi1     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r2 = r2.get(r13)     // Catch: java.lang.Throwable -> Lf
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> Lf
            if (r2 != 0) goto L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r14
        L1f:
            if (r14 != 0) goto L23
            r3 = r1
            goto L24
        L23:
            int r3 = r14.length     // Catch: java.lang.Throwable -> Lf
        L24:
            int r4 = r2.size()     // Catch: java.lang.Throwable -> Lf
            int r5 = r3 + r4
            org.greenrobot.eclipse.jdt.core.LlLI1[] r5 = new org.greenrobot.eclipse.jdt.core.LlLI1[r5]     // Catch: java.lang.Throwable -> Lf
            if (r14 == 0) goto L5c
            r6 = r1
            r7 = r6
        L30:
            if (r6 < r3) goto L3d
            if (r7 == r3) goto L3b
            int r4 = r4 + r7
            org.greenrobot.eclipse.jdt.core.LlLI1[] r13 = new org.greenrobot.eclipse.jdt.core.LlLI1[r4]     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r5, r1, r13, r1, r7)     // Catch: java.lang.Throwable -> Lf
            r5 = r13
        L3b:
            r1 = r7
            goto L5c
        L3d:
            r8 = r14[r6]     // Catch: java.lang.Throwable -> Lf
            org.greenrobot.eclipse.jdt.internal.core.ILL r9 = new org.greenrobot.eclipse.jdt.internal.core.ILL     // Catch: java.lang.Throwable -> Lf
            org.greenrobot.eclipse.jdt.core.I11L r10 = r8.getParent()     // Catch: java.lang.Throwable -> Lf
            org.greenrobot.eclipse.jdt.internal.core.丨l丨 r10 = (org.greenrobot.eclipse.jdt.internal.core.l) r10     // Catch: java.lang.Throwable -> Lf
            java.lang.String r11 = r8.IL1Iii()     // Catch: java.lang.Throwable -> Lf
            r9.<init>(r10, r11, r13)     // Catch: java.lang.Throwable -> Lf
            boolean r9 = r2.containsKey(r9)     // Catch: java.lang.Throwable -> Lf
            if (r9 != 0) goto L59
            int r9 = r7 + 1
            r5[r7] = r8     // Catch: java.lang.Throwable -> Lf
            r7 = r9
        L59:
            int r6 = r6 + 1
            goto L30
        L5c:
            java.util.Collection r13 = r2.values()     // Catch: java.lang.Throwable -> Lf
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Throwable -> Lf
        L64:
            boolean r14 = r13.hasNext()     // Catch: java.lang.Throwable -> Lf
            if (r14 != 0) goto L6c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r5
        L6c:
            int r14 = r1 + 1
            java.lang.Object r2 = r13.next()     // Catch: java.lang.Throwable -> Lf
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$ll丨L1ii r2 = (org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.llL1ii) r2     // Catch: java.lang.Throwable -> Lf
            org.greenrobot.eclipse.jdt.core.LlLI1 r2 = r2.Ilil()     // Catch: java.lang.Throwable -> Lf
            r5[r1] = r2     // Catch: java.lang.Throwable -> Lf
            r1 = r14
            goto L64
        L7c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15037LlLiLL(org.greenrobot.eclipse.jdt.core.i1, boolean):org.greenrobot.eclipse.jdt.core.LlLI1[]");
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public final void m15038LllI11(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        p172ll1lLI.LlLI1.LLL("CPContainer INIT - no initializer found\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m15039Ll1(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        Map map = (Map) this.f18705il.get();
        if (map == null) {
            ThreadLocal threadLocal = this.f18705il;
            HashMap map2 = new HashMap();
            threadLocal.set(map2);
            map = map2;
        }
        Set hashSet = (Set) map.get(llLLL);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(llLLL, hashSet);
        }
        hashSet.add(interfaceC1101);
    }

    public InterfaceC1101 i1(String str) {
        InterfaceC1101 interfaceC1101 = (InterfaceC1101) this.f18702lLi1LL.get(str);
        if (interfaceC1101 == null) {
            return null;
        }
        if (f32649I1) {
            Ll1(str, interfaceC1101);
        }
        return interfaceC1101;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Hashtable m15043iI1iI() {
        Hashtable hashtable = this.f32672llliI;
        if (hashtable != null) {
            return new Hashtable(hashtable);
        }
        if (!lliiI1.m13251IL()) {
            this.f32672llliI = LL1IL();
            return new Hashtable(this.f32672llliI);
        }
        Hashtable hashtable2 = new Hashtable(10);
        p074L1lI.IL ilI1I = lliiI1.I1I();
        for (String str : this.f18706lL) {
            String strILil = ilI1I.ILil(str, null, this.f18707l);
            if (strILil != null) {
                hashtable2.put(str, strILil);
            }
        }
        for (Map.Entry entry : this.f32658I11L.entrySet()) {
            String str2 = (String) entry.getKey();
            String strILil2 = ilI1I.ILil(str2, null, this.f18707l);
            if (strILil2 != null) {
                hashtable2.put(str2, strILil2);
                for (String str3 : (String[]) entry.getValue()) {
                    if (!hashtable2.containsKey(str3)) {
                        hashtable2.put(str3, strILil2);
                    }
                }
            }
        }
        hashtable2.put("org.greenrobot.eclipse.jdt.core.encoding", I1L11L.m14425L11I());
        I1I(hashtable2);
        p172ll1lLI.LlLI1.m13654il(hashtable2);
        this.f32672llliI = new Hashtable(hashtable2);
        return hashtable2;
    }

    public org.greenrobot.eclipse.jdt.core.lIiI iIilII1(InterfaceC1101 interfaceC1101, LlLLL llLLL) {
        org.greenrobot.eclipse.jdt.core.lIiI liii;
        Map map = (Map) this.f18692L11I.get(llLLL);
        if (map == null || (liii = (org.greenrobot.eclipse.jdt.core.lIiI) map.get(interfaceC1101)) == null) {
            return null;
        }
        if (f32649I1) {
            IL1(interfaceC1101, llLLL, liii);
        }
        return liii;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean m15044iIl1il(InterfaceC1101 interfaceC1101) {
        Set set = this.f18696ill;
        return set != null && set.contains(interfaceC1101);
    }

    public Map iIlL1(LlLLL llLLL, boolean z, p165lil.llI lli2) throws JavaModelException {
        if (f18675LlLiLL) {
            StringBuffer stringBuffer = new StringBuffer("JavaModelManager.secondaryTypes(");
            stringBuffer.append(llLLL.IL1Iii());
            stringBuffer.append(AbstractJsonLexerKt.COMMA);
            stringBuffer.append(z);
            stringBuffer.append(')');
            p172ll1lLI.LlLI1.LLL(stringBuffer.toString());
        }
        llLLL.L1iI1();
        LlLI1 llLI1M15026ILLIi = m15026ILLIi(null);
        Map map = llLI1M15026ILLIi.f32687Lil != null ? llLI1M15026ILLIi.f32688LlLI1 : null;
        Hashtable hashtable = llLI1M15026ILLIi.f32687Lil;
        if (hashtable != null && map == null) {
            return hashtable;
        }
        if (hashtable == null) {
            return m15014iI1L1Ll(llLLL, z, lli2, llLI1M15026ILLIi);
        }
        if (this.f18708.ILil() > 0) {
            if (!z) {
                return llLI1M15026ILLIi.f32687Lil;
            }
            try {
                this.f18708.m13159il(new I1I(), 3, lli2);
            } catch (OperationCanceledException unused) {
                return llLI1M15026ILLIi.f32687Lil;
            }
        }
        return m15067ILI(llLI1M15026ILLIi);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean m15046iILilI() {
        return this.f32665LL1IL.get() != null;
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public void m15047iLiLI(LlLLL llLLL, boolean z) {
        if (z) {
            m150781().add(llLLL);
        } else {
            m150781().remove(llLLL);
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public ZipFile m15048iiIIi11(InterfaceC1101 interfaceC1101, boolean z) throws CoreException {
        ZipFile zipFileILil;
        if (z) {
            m15072ili(interfaceC1101);
        }
        lIlii lilii = (lIlii) this.f18704iILLl.get();
        if (lilii != null && (zipFileILil = lilii.ILil(interfaceC1101)) != null) {
            return zipFileILil;
        }
        File fileM15012L11 = m15012L11(interfaceC1101);
        try {
            if (f32651L1iI1) {
                System.out.println("(" + Thread.currentThread() + ") [JavaModelManager.getZipFile(IPath)] Creating ZipFile on " + fileM15012L11);
            }
            if (f32650I1IILIIL) {
                throw new IOException();
            }
            ZipFile zipFile = new ZipFile(fileM15012L11);
            if (lilii != null) {
                lilii.I1I(interfaceC1101, zipFile);
            }
            return zipFile;
        } catch (IOException e) {
            Ilil(interfaceC1101, !(e instanceof ZipException) ? e instanceof FileNotFoundException ? ArchiveValidity.FILE_NOT_FOUND : ArchiveValidity.UNABLE_TO_READ : ArchiveValidity.BAD_FORMAT);
            throw new CoreException(new li11(4, "org.greenrobot.eclipse.jdt.core", -1, p172ll1lLI.L11I.f17468L111, e));
        }
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m15049iil1(String str, char[] cArr, char[] cArr2) {
        if (f18675LlLiLL) {
            StringBuffer stringBuffer = new StringBuffer("JavaModelManager.addSecondaryType(");
            stringBuffer.append(str);
            stringBuffer.append(AbstractJsonLexerKt.COMMA);
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
            stringBuffer.append(new String(cArr2));
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            stringBuffer.append(new String(cArr));
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
            stringBuffer.append(')');
            p172ll1lLI.LlLI1.LLL(stringBuffer.toString());
        }
        iI1Lll.Lil.I1I();
        throw null;
    }

    public final boolean ill1LI1l(String str) {
        return "org.greenrobot.eclipse.jdt.core.compiler.problem.invalidImport".equals(str) || "org.greenrobot.eclipse.jdt.core.compiler.problem.unreachableCode".equals(str);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final iiiL.LlIl m15052ill() {
        return this.f32661IL1Iii;
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void m15054iILiiLl(InterfaceC1101 interfaceC1101) {
        synchronized (this.f18686L11) {
            if (this.f18711.remove(interfaceC1101) != null) {
                if (f18677iiIIi11) {
                    System.out.println("Invalid JAR cache: removed " + interfaceC1101);
                }
                try {
                    for (LlLLL llLLL : m15052ill().mo10399iI1LI()) {
                        if (llLLL.LII(interfaceC1101) != null) {
                            ((org.greenrobot.eclipse.jdt.internal.core.lIlii) llLLL).ii1();
                        }
                    }
                } catch (JavaModelException e) {
                    p172ll1lLI.LlLI1.m13657(e, "Unable to retrieve the Java model.");
                }
            }
        }
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public void m15055iLI(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        p172ll1lLI.LlLI1.LLL("CPContainer GET - missbehaving container (returning null as classpath entries)\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101 + "\n\tclasspath entries: <null>");
    }

    public boolean l1Lll(InterfaceC1101 interfaceC1101) {
        Set set = this.f18681IIiI;
        if (set == null) {
            return false;
        }
        return set.contains(interfaceC1101);
    }

    public void lI11lLL(LlLLL llLLL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
        p172ll1lLI.LlLI1.LLL("CPContainer GET - missbehaving container (returning null classpath entry)\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101 + "\n\tclasspath entries: {\n" + LlIII.llI.m2507LIll(lilArr, new Ll1()) + "\n\t}");
    }

    public void lI1I1(org.greenrobot.eclipse.jdt.internal.core.lIlii lilii) {
        synchronized (this.f32671llI) {
            try {
                lilii.L1iI1();
                LlLI1 llLI1 = (LlLI1) this.f32671llI.get(null);
                if (llLI1 != null) {
                    llLI1.f18721lIiI = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean m15056lIIiIlL(InterfaceC1101 interfaceC1101) {
        Set set = this.f18689LlIl;
        return set != null && set.contains(interfaceC1101);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.lIiI m15057lIiI(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        Map map;
        Map map2 = (Map) this.f32662ILL.get();
        if (map2 == null || (map = (Map) map2.get(llLLL)) == null) {
            return null;
        }
        return (org.greenrobot.eclipse.jdt.core.lIiI) map.get(interfaceC1101);
    }

    public final void lIlIl() {
        p172ll1lLI.LlLI1.LLL("CPContainer INIT - triggering initialization\n\tinvocation trace:");
        new Exception("<Fake exception>").printStackTrace(System.out);
    }

    public final void lLIL1(Map map, iI1Lll.ILil iLil) {
        if (f18675LlLiLL) {
            StringBuffer stringBuffer = new StringBuffer("JavaModelManager.removeSecondaryTypesFromMap(");
            for (Map.Entry entry : map.entrySet()) {
                stringBuffer.append(String.valueOf((String) entry.getKey()) + AbstractJsonLexerKt.COLON + entry.getValue());
            }
            stringBuffer.append(AbstractJsonLexerKt.COMMA);
            stringBuffer.append(iLil.IL1Iii());
            stringBuffer.append(')');
            p172ll1lLI.LlLI1.LLL(stringBuffer.toString());
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        int size = setEntrySet.size();
        String[] strArr = null;
        int i = 0;
        for (Map.Entry entry2 : setEntrySet) {
            String str = (String) entry2.getKey();
            Map map2 = (Map) entry2.getValue();
            Set<Map.Entry> setEntrySet2 = map2.entrySet();
            int size2 = setEntrySet2.size();
            String[] strArr2 = null;
            int i2 = 0;
            for (Map.Entry entry3 : setEntrySet2) {
                String str2 = (String) entry3.getKey();
                ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) entry3.getValue()).lI11lLL();
                if (iLil.equals(null)) {
                    if (strArr2 == null) {
                        strArr2 = new String[size2];
                    }
                    size2--;
                    strArr2[i2] = str2;
                    i2++;
                }
            }
            if (strArr2 != null) {
                for (int i3 = 0; i3 < i2; i3++) {
                    map2.remove(strArr2[i3]);
                }
            }
            if (map2.size() == 0) {
                if (strArr == null) {
                    strArr = new String[size];
                }
                size--;
                strArr[i] = str;
                i++;
            }
        }
        if (strArr != null) {
            for (int i4 = 0; i4 < i; i4++) {
                map.remove(strArr[i4]);
            }
        }
        if (f18675LlLiLL) {
            p172ll1lLI.LlLI1.LLL("\t- new secondary types map:");
            for (Map.Entry entry4 : map.entrySet()) {
                p172ll1lLI.LlLI1.LLL("\t\t+ " + ((String) entry4.getKey()) + AbstractJsonLexerKt.COLON + entry4.getValue());
            }
        }
    }

    public void li() {
        this.f32665LL1IL.set(null);
    }

    public org.greenrobot.eclipse.jdt.core.IL llliI(InterfaceC1101 interfaceC1101, int i) {
        return m15040L1l(new iiiL.LlLI1(interfaceC1101, i));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m15060llL1ii(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        Set set;
        Map map = (Map) this.f18705il.get();
        if (map == null || (set = (Set) map.get(llLLL)) == null) {
            return false;
        }
        return set.contains(interfaceC1101);
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void m15061l(org.greenrobot.eclipse.jdt.internal.core.lIlii lilii, boolean z) {
        synchronized (this.f32671llI) {
            try {
                lilii.L1iI1();
                LlLI1 llLI1 = (LlLI1) this.f32671llI.get(null);
                if (llLI1 != null) {
                    this.f32671llI.remove(null);
                    if (z) {
                        llLI1.ILil();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m150651iIl();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15062lLi1LL(InterfaceC1101 interfaceC1101) {
        Set set = this.f18696ill;
        if (set != null) {
            set.add(interfaceC1101);
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public llL1ii m15064li11(org.greenrobot.eclipse.jdt.internal.core.ILL ill, boolean z, boolean z2, InterfaceC1116 interfaceC1116) {
        llL1ii lll1ii;
        synchronized (this.f18697l1IIi1) {
            try {
                i1 i1Var = ill.f32633i1;
                Map map = (Map) this.f18697l1IIi1.get(i1Var);
                if (map == null && z) {
                    map = new HashMap();
                    this.f18697l1IIi1.put(i1Var, map);
                }
                lll1ii = map == null ? null : (llL1ii) map.get(ill);
                if (lll1ii == null && z) {
                    lll1ii = new llL1ii(ill, interfaceC1116);
                    map.put(ill, lll1ii);
                }
                if (lll1ii != null && z2) {
                    lll1ii.f32697IL1Iii++;
                }
            } finally {
            }
        }
        return lll1ii;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m150651iIl() {
        Set set = this.f18696ill;
        if (set != null) {
            set.clear();
        }
        if (f18677iiIIi11) {
            synchronized (this.f18686L11) {
                try {
                    if (!this.f18711.isEmpty()) {
                        System.out.println("Invalid JAR cache: clearing cache");
                    }
                } finally {
                }
            }
        }
        synchronized (this.f18686L11) {
            this.f18711.clear();
        }
        Set set2 = this.f18689LlIl;
        if (set2 != null) {
            set2.clear();
        }
        Set set3 = this.f18681IIiI;
        if (set3 != null) {
            set3.clear();
        }
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public final void m15066IL1iLI(LlLLL llLLL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.lIiI liii) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("CPContainer INIT - after resolution\n");
        stringBuffer.append("\tproject: " + llLLL.IL1Iii() + '\n');
        stringBuffer.append("\tcontainer path: " + interfaceC1101 + '\n');
        if (liii != null) {
            stringBuffer.append("\tcontainer: " + liii.getDescription() + " {\n");
            org.greenrobot.eclipse.jdt.core.Lil[] lilArrIL1Iii = liii.IL1Iii();
            if (lilArrIL1Iii != null) {
                for (org.greenrobot.eclipse.jdt.core.Lil lil : lilArrIL1Iii) {
                    stringBuffer.append("\t\t" + lil + '\n');
                }
            }
            stringBuffer.append("\t}");
        } else {
            stringBuffer.append("\tcontainer: {unbound}");
        }
        p172ll1lLI.LlLI1.LLL(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final Map m15067ILI(LlLI1 llLI1) {
        Hashtable hashtable = llLI1.f32687Lil;
        if (f18675LlLiLL) {
            p172ll1lLI.LlLI1.LLL("JavaModelManager.getSecondaryTypesMerged()");
            p172ll1lLI.LlLI1.LLL("\t- current cache to merge:");
            for (Map.Entry entry : hashtable.entrySet()) {
                p172ll1lLI.LlLI1.LLL("\t\t+ " + ((String) entry.getKey()) + AbstractJsonLexerKt.COLON + entry.getValue());
            }
        }
        Map map = llLI1.f32688LlLI1;
        llLI1.f32688LlLI1 = null;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(entry2.getKey());
                lLIL1(hashtable, null);
                for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                    String str = (String) entry3.getKey();
                    Map map2 = (Map) hashtable.get(str);
                    if (map2 == null) {
                        hashtable.put(str, (Map) entry3.getValue());
                    } else {
                        for (Map.Entry entry4 : ((Map) entry3.getValue()).entrySet()) {
                            map2.put((String) entry4.getKey(), (IIiI) entry4.getValue());
                        }
                    }
                }
            }
            if (f18675LlLiLL) {
                p172ll1lLI.LlLI1.LLL("\t- secondary types cache merged:");
                Iterator it2 = hashtable.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it2.next();
                    p172ll1lLI.LlLI1.LLL("\t\t+ " + ((String) entry5.getKey()) + AbstractJsonLexerKt.COLON + entry5.getValue());
                }
            }
        }
        return hashtable;
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final Set m15069i() {
        Set set = (Set) this.f18695iILLL1.get();
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.f18695iILLL1.set(hashSet);
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3 A[Catch: all -> 0x0067, TryCatch #5 {all -> 0x0067, blocks: (B:23:0x0059, B:32:0x0073, B:34:0x0078, B:35:0x007d, B:77:0x00df, B:79:0x00e3, B:82:0x00ea, B:81:0x00e7, B:83:0x00eb, B:85:0x00ef, B:86:0x00f1, B:87:0x00f2, B:88:0x00f7), top: B:106:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7 A[Catch: all -> 0x0067, TryCatch #5 {all -> 0x0067, blocks: (B:23:0x0059, B:32:0x0073, B:34:0x0078, B:35:0x007d, B:77:0x00df, B:79:0x00e3, B:82:0x00ea, B:81:0x00e7, B:83:0x00eb, B:85:0x00ef, B:86:0x00f1, B:87:0x00f2, B:88:0x00f7), top: B:106:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef A[Catch: all -> 0x0067, TryCatch #5 {all -> 0x0067, blocks: (B:23:0x0059, B:32:0x0073, B:34:0x0078, B:35:0x007d, B:77:0x00df, B:79:0x00e3, B:82:0x00ea, B:81:0x00e7, B:83:0x00eb, B:85:0x00ef, B:86:0x00f1, B:87:0x00f2, B:88:0x00f7), top: B:106:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2 A[Catch: all -> 0x0067, TryCatch #5 {all -> 0x0067, blocks: (B:23:0x0059, B:32:0x0073, B:34:0x0078, B:35:0x007d, B:77:0x00df, B:79:0x00e3, B:82:0x00ea, B:81:0x00e7, B:83:0x00eb, B:85:0x00ef, B:86:0x00f1, B:87:0x00f2, B:88:0x00f7), top: B:106:0x0057 }] */
    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.core.lIiI m15070i11i(org.greenrobot.eclipse.jdt.core.LlLLL r9, p165lil.InterfaceC1101 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15070i11i(org.greenrobot.eclipse.jdt.core.L丨lLLL, li丨l.丨丨):org.greenrobot.eclipse.jdt.core.lIi丨I");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15071il(Object obj) {
        if (((lIlii) this.f18704iILLl.get()) != null) {
            return;
        }
        this.f18704iILLl.set(new lIlii(obj));
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m15073lL(Object obj) {
        lIlii lilii = (lIlii) this.f18704iILLl.get();
        if (lilii == null) {
            if (f32651L1iI1) {
                System.out.println("(" + Thread.currentThread() + ") [JavaModelManager.flushZipFiles(String)] NOT found cache for " + obj);
                return;
            }
            return;
        }
        if (lilii.f32695ILil == obj) {
            this.f18704iILLl.set(null);
            lilii.IL1Iii();
        } else if (f32651L1iI1) {
            System.out.println("(" + Thread.currentThread() + ") [JavaModelManager.flushZipFiles(String)] NOT closed cache, wrong owner, expected: " + lilii.f32695ILil + ", got: " + obj);
        }
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public final void m15074li1Ii1i(InterfaceC1101 interfaceC1101, LlLLL[] llLLLArr, org.greenrobot.eclipse.jdt.core.lIiI[] liiiArr, org.greenrobot.eclipse.jdt.core.lIiI liii, org.greenrobot.eclipse.jdt.core.Lil[] lilArr, org.greenrobot.eclipse.jdt.core.Lil[] lilArr2) {
        p172ll1lLI.LlLI1.LLL("CPContainer SET  - missbehaving container\n\tcontainer path: " + interfaceC1101 + "\n\tprojects: {" + LlIII.llI.m2507LIll(llLLLArr, new L11I()) + "}\n\tvalues on previous session: {\n" + LlIII.llI.m2507LIll(liiiArr, new C3745il(liii, lilArr2)) + "}\n\tnew values: {\n" + LlIII.llI.m2507LIll(liiiArr, new ILL(liii, lilArr)) + "\n\t}");
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final void m15075llI11I(LlLLL llLLL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.lIiI liii, org.greenrobot.eclipse.jdt.core.IL1Iii iL1Iii) {
        if (liii == f18679li11) {
            p172ll1lLI.LlLI1.LLL("CPContainer INIT - FAILED (initializer did not initialize container)\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101 + "\n\tinitializer: " + iL1Iii);
            return;
        }
        p172ll1lLI.LlLI1.LLL("CPContainer INIT - FAILED (see exception above)\n\tproject: " + llLLL.IL1Iii() + "\n\tcontainer path: " + interfaceC1101 + "\n\tinitializer: " + iL1Iii);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public ArchiveValidity m15076l(InterfaceC1101 interfaceC1101) {
        Lil lil;
        synchronized (this.f18686L11) {
            lil = (Lil) this.f18711.get(interfaceC1101);
        }
        if (lil == null) {
            return ArchiveValidity.VALID;
        }
        if (System.currentTimeMillis() <= lil.f32680IL1Iii) {
            return lil.f32681ILil;
        }
        try {
            m15048iiIIi11(interfaceC1101, false);
            m15054iILiiLl(interfaceC1101);
        } catch (CoreException unused) {
        }
        return m15076l(interfaceC1101);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public HashSet m15077() {
        return this.f18687L111;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final Set m150781() {
        Set set = (Set) this.f32668LlLI1.get();
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.f32668LlLI1.set(hashSet);
        return hashSet;
    }

    public JavaModelManager() {
        this.f32659I11li1 = false;
        this.f18708 = null;
        if (lliiI1.m13251IL()) {
            this.f18708 = new C3408il();
            this.f18696ill = LiL1("nonChainingJarsCache");
            this.f18689LlIl = LiL1("externalFilesCache");
            this.f18681IIiI = LiL1("assumedExternalFilesCache");
            this.f32659I11li1 = "true".equalsIgnoreCase(System.getProperty("resolveReferencedLibrariesForContainers"));
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static File m15012L11(InterfaceC1101 interfaceC1101) {
        iI1Lll.Lil.I1I();
        throw null;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static void m150171(LlLLL llLLL, InterfaceC1101 interfaceC1101, String str, boolean z) {
        llLLL.L1iI1();
        throw null;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static boolean m15018i11LL(InterfaceC1101 interfaceC1101) {
        return interfaceC1101.toString().endsWith("jrt-fs.jar");
    }

    public boolean I1IILIIL(LlLLL llLLL) {
        return m150781().contains(llLLL);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final File m15058lIII(String str) {
        I1L11L.m14424Ll1();
        throw null;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String m15063lliiI1(String str, boolean z, IEclipsePreferences iEclipsePreferences) {
        String strM14430il;
        String strM14430il2;
        int iLLL = LLL(str);
        if (iLLL != 1) {
            if (iLLL != 2) {
                return null;
            }
            if (z) {
                strM14430il2 = I1L11L.m14430il(str);
            } else {
                strM14430il2 = null;
            }
            if (iEclipsePreferences == null) {
                return strM14430il2;
            }
            String str2 = iEclipsePreferences.get(str, strM14430il2);
            if (str2 == null) {
                return null;
            }
            return str2.trim();
        }
        String str3 = iEclipsePreferences.get(str, null);
        if (str3 != null) {
            return str3.trim();
        }
        String[] strArr = (String[]) this.f32658I11L.get(str);
        if (z) {
            strM14430il = I1L11L.m14430il(strArr[0]);
        } else {
            strM14430il = null;
        }
        String str4 = iEclipsePreferences.get(strArr[0], strM14430il);
        if (str4 == null) {
            return null;
        }
        return str4.trim();
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.Lil m15068IillIi(org.greenrobot.eclipse.jdt.core.Lil lil, boolean z) {
        InterfaceC1101 interfaceC1101M14967L1l;
        Object objM10397IlLLl;
        if (lil.mo14468lLi1LL() != 4) {
            return lil;
        }
        InterfaceC1101 interfaceC1101M15050ili11 = m15050ili11(lil.getPath(), z);
        if (interfaceC1101M15050ili11 != null && (objM10397IlLLl = iiiL.LlIl.m10397IlLLl((interfaceC1101M14967L1l = ClasspathEntry.m14967L1l(null, interfaceC1101M15050ili11)), false)) != null && (objM10397IlLLl instanceof File)) {
            if (iiiL.LlIl.IlILI(objM10397IlLLl) != null) {
                return I1L11L.LlLI1(interfaceC1101M14967L1l, m15050ili11(lil.mo14466L11I(), z), m15050ili11(lil.mo14467iILLL1(), z), lil.I1I(), lil.mo14465IiL(), lil.mo14469il());
            }
            if (interfaceC1101M14967L1l.ILL()) {
                return I1L11L.LlLI1(interfaceC1101M14967L1l, m15050ili11(lil.mo14466L11I(), z), m15050ili11(lil.mo14467iILLL1(), z), lil.I1I(), lil.mo14465IiL(), lil.mo14469il());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15072ili(p165lil.InterfaceC1101 r8) throws org.greenrobot.eclipse.core.runtime.CoreException {
        /*
            r7 = this;
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager$ArchiveValidity r0 = r7.m15076l(r8)
            int[] r1 = IL1Iii()
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L43
            r1 = 2
            if (r0 == r1) goto L2f
            r1 = 3
            if (r0 == r1) goto L1a
            r8 = 0
            r6 = r8
            goto L57
        L1a:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Archive not found for path: "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
        L2d:
            r6 = r0
            goto L57
        L2f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to read archive: "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            goto L2d
        L43:
            java.util.zip.ZipException r0 = new java.util.zip.ZipException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Bad format in archive: "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            goto L2d
        L57:
            if (r6 != 0) goto L5a
            return
        L5a:
            org.greenrobot.eclipse.core.runtime.CoreException r8 = new org.greenrobot.eclipse.core.runtime.CoreException
            li丨l.l丨丨i11 r1 = new li丨l.l丨丨i11
            r4 = -1
            java.lang.String r5 = p172ll1lLI.L11I.f17468L111
            r2 = 4
            java.lang.String r3 = "org.greenrobot.eclipse.jdt.core"
            r1.<init>(r2, r3, r4, r5, r6)
            r8.<init>(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15072ili(li丨l.丨丨):void");
    }
}
