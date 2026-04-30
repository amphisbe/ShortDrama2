package p116il1L;

import I1i.Ll1;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p170llL1.IL;
import p170llL1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LL1IL {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final String f15701IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Map f15702iILLL1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f30345I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f30346IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLl f30347ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Ll1 f30348Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL f15703IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ProcessDetailsProvider f15704lLi1LL = ProcessDetailsProvider.INSTANCE;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I m10565lIiI(lLi1LL lli1ll, int i, int i2) {
        return m10559ILl(lli1ll, i, i2, 0);
    }

    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL llliI(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return m10570l(thread, stackTraceElementArr, 0);
    }

    static {
        HashMap map = new HashMap();
        f15702iILLL1 = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f15701IiL = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.3.0");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m10557iILLL1() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f15702iILLL1.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long m10558lLi1LL(long j) {
        if (j > 0) {
            return j;
        }
        return 0L;
    }

    public final CrashlyticsReport.lLi1LL.I1I I11li1() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iM10557iILLL1 = m10557iILLL1();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jILil = AbstractC3393il.ILil(this.f30346IL1Iii);
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zI11L = AbstractC3393il.I11L();
        int iM10656Ll1 = AbstractC3393il.m10656Ll1();
        String str = Build.MANUFACTURER;
        return CrashlyticsReport.lLi1LL.I1I.IL1Iii().ILil(iM10557iILLL1).mo6597lLi1LL(Build.MODEL).I1I(iAvailableProcessors).mo6594IiL(jILil).mo6593IL(blockCount).mo6595L11I(zI11L).mo6598il(iM10656Ll1).Ilil(str).mo6596iILLL1(Build.PRODUCT).IL1Iii();
    }

    public CrashlyticsReport.lLi1LL.IL I1I(CrashlyticsReport.IL1Iii iL1Iii) {
        int i = this.f30346IL1Iii.getResources().getConfiguration().orientation;
        return CrashlyticsReport.lLi1LL.IL.IL1Iii().mo6657iILLL1("anr").mo6658lLi1LL(iL1Iii.mo6556L11I()).ILil(m10568il(i, IL1Iii(iL1Iii))).I1I(m10562Ll1(i)).IL1Iii();
    }

    public final CrashlyticsReport.IL1Iii IL1Iii(CrashlyticsReport.IL1Iii iL1Iii) {
        List listUnmodifiableList;
        if (!this.f30348Ilil.IL1Iii().f21164ILil.f21166I1I || this.f30345I1I.f30329I1I.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (iILLL1 iilll1 : this.f30345I1I.f30329I1I) {
                arrayList.add(CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.IL1Iii().mo6561IL(iilll1.I1I()).ILil(iilll1.IL1Iii()).I1I(iilll1.ILil()).IL1Iii());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return CrashlyticsReport.IL1Iii.IL1Iii().I1I(iL1Iii.I1I()).Ilil(iL1Iii.Ilil()).mo6565iILLL1(iL1Iii.mo6557iILLL1()).mo6564L11I(iL1Iii.mo6556L11I()).mo6562IL(iL1Iii.mo6554IL()).mo6566lLi1LL(iL1Iii.mo6558lLi1LL()).mo6563IiL(iL1Iii.mo6555IiL()).mo6567il(iL1Iii.mo6559il()).ILil(listUnmodifiableList).IL1Iii();
    }

    public final CrashlyticsReport.lLi1LL.IL.IL1Iii ILL(int i, lLi1LL lli1ll, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I currentProcessDetails = this.f15704lLi1LL.getCurrentProcessDetails(this.f30346IL1Iii);
        if (currentProcessDetails.ILil() > 0) {
            boolValueOf = Boolean.valueOf(currentProcessDetails.ILil() != 100);
        } else {
            boolValueOf = null;
        }
        return CrashlyticsReport.lLi1LL.IL.IL1Iii.IL1Iii().I1I(boolValueOf).mo6632IL(currentProcessDetails).ILil(this.f15704lLi1LL.getAppProcessDetails(this.f30346IL1Iii)).mo6633IiL(i).mo6635lLi1LL(LlLI1(lli1ll, thread, i2, i3, z)).IL1Iii();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I m10559ILl(lLi1LL lli1ll, int i, int i2, int i3) {
        String str = lli1ll.f31501ILil;
        String str2 = lli1ll.f31500IL1Iii;
        StackTraceElement[] stackTraceElementArr = lli1ll.f31499I1I;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        lLi1LL lli1ll2 = lli1ll.f17337IL;
        if (i3 >= i2) {
            lLi1LL lli1ll3 = lli1ll2;
            while (lli1ll3 != null) {
                lli1ll3 = lli1ll3.f17337IL;
                i4++;
            }
        }
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii abstractC0434IL1IiiMo6640IL = CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.IL1Iii().mo6641lLi1LL(str).Ilil(str2).I1I(m10566lIlii(stackTraceElementArr, i)).mo6640IL(i4);
        if (lli1ll2 != null && i4 == 0) {
            abstractC0434IL1IiiMo6640IL.ILil(m10559ILl(lli1ll2, i, i2, i3 + 1));
        }
        return abstractC0434IL1IiiMo6640IL.IL1Iii();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public CrashlyticsReport.lLi1LL.IL m10560IL(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.f30346IL1Iii.getResources().getConfiguration().orientation;
        return CrashlyticsReport.lLi1LL.IL.IL1Iii().mo6657iILLL1(str).mo6658lLi1LL(j).ILil(ILL(i3, lLi1LL.IL1Iii(th, this.f15703IL), thread, i, i2, z)).I1I(m10562Ll1(i3)).IL1Iii();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.I1I m10562Ll1(int i) {
        lLi1LL lli1llIL1Iii = lLi1LL.IL1Iii(this.f30346IL1Iii);
        Float fILil = lli1llIL1Iii.ILil();
        Double dValueOf = fILil != null ? Double.valueOf(fILil.doubleValue()) : null;
        int iI1I = lli1llIL1Iii.I1I();
        boolean zM10653ILl = AbstractC3393il.m10653ILl(this.f30346IL1Iii);
        return CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii().ILil(dValueOf).I1I(iI1I).mo6624lLi1LL(zM10653ILl).Ilil(i).mo6623iILLL1(m10558lLi1LL(AbstractC3393il.ILil(this.f30346IL1Iii) - AbstractC3393il.IL1Iii(this.f30346IL1Iii))).mo6622IL(AbstractC3393il.I1I(Environment.getDataDirectory().getPath())).IL1Iii();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I m10564LlLLL(CrashlyticsReport.IL1Iii iL1Iii) {
        return this.f15704lLi1LL.buildProcessDetails(iL1Iii.Ilil(), iL1Iii.mo6554IL(), iL1Iii.I1I());
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final List m10566lIlii(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(m10567llL1ii(stackTraceElement, CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.IL1Iii().I1I(i)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final List m105711(lLi1LL lli1ll, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m10570l(thread, lli1ll.f31499I1I, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(llliI(key, this.f15703IL.IL1Iii(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public LL1IL(Context context, iILLl iilll, IL1Iii iL1Iii, IL il2, Ll1 ll1) {
        this.f30346IL1Iii = context;
        this.f30347ILil = iilll;
        this.f30345I1I = iL1Iii;
        this.f15703IL = il2;
        this.f30348Ilil = ll1;
    }

    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL I11L() {
        return CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.IL1Iii().mo6649IL("0").I1I("0").ILil(0L).IL1Iii();
    }

    public final CrashlyticsReport.ILil ILil() {
        return CrashlyticsReport.ILil().mo6570Ll1("19.3.0").mo6569IiL(this.f30345I1I.f30330IL1Iii).mo6571L11I(this.f30347ILil.IL1Iii().I1I()).mo6572iILLL1(this.f30347ILil.IL1Iii().Ilil()).mo6574lLi1LL(this.f30347ILil.IL1Iii().mo10554IL()).mo6568IL(this.f30345I1I.f15700lLi1LL).Ilil(this.f30345I1I.f15699iILLL1).ILL(4);
    }

    public CrashlyticsReport Ilil(String str, long j) {
        return ILil().mo6573lIiI(iIlLiL(str, j)).IL1Iii();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii m10561IiL() {
        return CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.IL1Iii().ILil(0L).mo6644IL(0L).I1I(this.f30345I1I.f30332Ilil).Ilil(this.f30345I1I.f30331ILil).IL1Iii();
    }

    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil Lil(CrashlyticsReport.IL1Iii iL1Iii) {
        return CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.IL1Iii().ILil(iL1Iii).Ilil(I11L()).I1I(m10563L11I()).IL1Iii();
    }

    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil LlLI1(lLi1LL lli1ll, Thread thread, int i, int i2, boolean z) {
        return CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.IL1Iii().mo6647lLi1LL(m105711(lli1ll, thread, i, z)).mo6646IL(m10565lIiI(lli1ll, i, i2)).Ilil(I11L()).I1I(m10563L11I()).IL1Iii();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List m10563L11I() {
        return Collections.singletonList(m10561IiL());
    }

    public final CrashlyticsReport.lLi1LL.IL1Iii iIi1() {
        return CrashlyticsReport.lLi1LL.IL1Iii.IL1Iii().Ilil(this.f30347ILil.m10651lLi1LL()).mo6604iILLL1(this.f30345I1I.f15700lLi1LL).mo6603IL(this.f30345I1I.f15699iILLL1).mo6605lLi1LL(this.f30347ILil.IL1Iii().I1I()).ILil(this.f30345I1I.f15698IiL.m12892IL()).I1I(this.f30345I1I.f15698IiL.Ilil()).IL1Iii();
    }

    public final CrashlyticsReport.lLi1LL iIlLiL(String str, long j) {
        return CrashlyticsReport.lLi1LL.IL1Iii().mo6612lIiI(j).mo6614il(str).mo6608IiL(f15701IiL).ILil(iIi1()).mo6609Ll1(m10569lL()).Ilil(I11li1()).mo6610L11I(3).IL1Iii();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil m10567llL1ii(StackTraceElement stackTraceElement, CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii abstractC0443IL1Iii) {
        long jMax;
        long lineNumber = 0;
        if (stackTraceElement.isNativeMethod()) {
            jMax = Math.max(stackTraceElement.getLineNumber(), 0L);
        } else {
            jMax = 0;
        }
        String str = stackTraceElement.getClassName() + mo.ono + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0443IL1Iii.Ilil(jMax).mo6655lLi1LL(str).ILil(fileName).mo6654IL(lineNumber).IL1Iii();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii m10568il(int i, CrashlyticsReport.IL1Iii iL1Iii) {
        boolean z;
        if (iL1Iii.I1I() != 100) {
            z = true;
        } else {
            z = false;
        }
        return CrashlyticsReport.lLi1LL.IL.IL1Iii.IL1Iii().I1I(Boolean.valueOf(z)).mo6632IL(m10564LlLLL(iL1Iii)).mo6633IiL(i).mo6635lLi1LL(Lil(iL1Iii)).IL1Iii();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL m10569lL() {
        return CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii().mo6662IL(3).Ilil(Build.VERSION.RELEASE).ILil(Build.VERSION.CODENAME).I1I(AbstractC3393il.llliI()).IL1Iii();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL m10570l(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.IL1Iii().mo6651IL(thread.getName()).I1I(i).ILil(m10566lIlii(stackTraceElementArr, i)).IL1Iii();
    }
}
