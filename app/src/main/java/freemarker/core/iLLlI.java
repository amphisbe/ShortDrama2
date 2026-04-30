package freemarker.core;

import androidx.core.app.NotificationCompat;
import com.example.mvvm.utils.MainConstant;
import com.google.android.gms.common.internal.ImagesContract;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.x.t;
import com.thinkup.core.common.n.mo;
import freemarker.template.IIiI;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.io.Writer;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import org.greenrobot.osgi.framework.PackagePermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class iLLlI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Set f29579I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Set f29580IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Set f29581ILil;

    static {
        TreeSet treeSet = new TreeSet();
        TreeSet treeSet2 = new TreeSet();
        TreeSet treeSet3 = new TreeSet();
        IL1Iii(treeSet, treeSet2, treeSet3, "assign");
        IL1Iii(treeSet, treeSet2, treeSet3, "attempt");
        ILil(treeSet, treeSet2, treeSet3, "autoesc", "autoEsc");
        IL1Iii(treeSet, treeSet2, treeSet3, "break");
        IL1Iii(treeSet, treeSet2, treeSet3, NotificationCompat.CATEGORY_CALL);
        IL1Iii(treeSet, treeSet2, treeSet3, t.O0);
        IL1Iii(treeSet, treeSet2, treeSet3, "comment");
        IL1Iii(treeSet, treeSet2, treeSet3, "compress");
        IL1Iii(treeSet, treeSet2, treeSet3, "continue");
        IL1Iii(treeSet, treeSet2, treeSet3, "default");
        IL1Iii(treeSet, treeSet2, treeSet3, "else");
        ILil(treeSet, treeSet2, treeSet3, "elseif", "elseIf");
        IL1Iii(treeSet, treeSet2, treeSet3, "escape");
        IL1Iii(treeSet, treeSet2, treeSet3, "fallback");
        IL1Iii(treeSet, treeSet2, treeSet3, "flush");
        ILil(treeSet, treeSet2, treeSet3, "foreach", "forEach");
        IL1Iii(treeSet, treeSet2, treeSet3, "ftl");
        IL1Iii(treeSet, treeSet2, treeSet3, "function");
        IL1Iii(treeSet, treeSet2, treeSet3, "global");
        IL1Iii(treeSet, treeSet2, treeSet3, "if");
        IL1Iii(treeSet, treeSet2, treeSet3, PackagePermission.IMPORT);
        IL1Iii(treeSet, treeSet2, treeSet3, "include");
        IL1Iii(treeSet, treeSet2, treeSet3, "items");
        IL1Iii(treeSet, treeSet2, treeSet3, "list");
        IL1Iii(treeSet, treeSet2, treeSet3, ImagesContract.LOCAL);
        IL1Iii(treeSet, treeSet2, treeSet3, "lt");
        IL1Iii(treeSet, treeSet2, treeSet3, "macro");
        IL1Iii(treeSet, treeSet2, treeSet3, "nested");
        ILil(treeSet, treeSet2, treeSet3, "noautoesc", "noAutoEsc");
        ILil(treeSet, treeSet2, treeSet3, "noescape", "noEscape");
        ILil(treeSet, treeSet2, treeSet3, "noparse", "noParse");
        IL1Iii(treeSet, treeSet2, treeSet3, a.W);
        ILil(treeSet, treeSet2, treeSet3, "outputformat", "outputFormat");
        IL1Iii(treeSet, treeSet2, treeSet3, "recover");
        IL1Iii(treeSet, treeSet2, treeSet3, "recurse");
        IL1Iii(treeSet, treeSet2, treeSet3, "return");
        IL1Iii(treeSet, treeSet2, treeSet3, "rt");
        IL1Iii(treeSet, treeSet2, treeSet3, "sep");
        IL1Iii(treeSet, treeSet2, treeSet3, MainConstant.FILE_NAME_SETTING);
        IL1Iii(treeSet, treeSet2, treeSet3, "stop");
        IL1Iii(treeSet, treeSet2, treeSet3, "switch");
        IL1Iii(treeSet, treeSet2, treeSet3, "t");
        IL1Iii(treeSet, treeSet2, treeSet3, "transform");
        IL1Iii(treeSet, treeSet2, treeSet3, "visit");
        f29580IL1Iii = Collections.unmodifiableSet(treeSet);
        f29581ILil = Collections.unmodifiableSet(treeSet2);
        f29579I1I = Collections.unmodifiableSet(treeSet3);
    }

    public static void I1I(String str, Class cls, Collection collection) {
        if (collection == null) {
            return;
        }
        for (Object obj : collection) {
            if (!cls.isInstance(obj)) {
                throw new IllegalArgumentException(str + " must be instances of " + li1.lL.m13074iILLL1(cls) + ", but one of them was a(n) " + li1.lL.m13073L11I(obj) + mo.ono);
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static TemplateModelException m9568IL(String str, TemplateException templateException) {
        return templateException instanceof TemplateModelException ? (TemplateModelException) templateException : new _TemplateModelException(IIiI.ILil(templateException), templateException.getCause(), templateException.getEnvironment(), str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m9571iILLL1(freemarker.template.iIi1 iii1) {
        return (iii1 instanceof C1lIii) && ((C1lIii) iii1).m9895lLi1LL();
    }

    public static void IL1Iii(Set set, Set set2, Set set3, String str) {
        set.add(str);
        set2.add(str);
        set3.add(str);
    }

    public static void ILil(Set set, Set set2, Set set3, String str, String str2) {
        set.add(str);
        set.add(str2);
        set2.add(str);
        set3.add(str2);
    }

    public static LLil1iI[] Ilil(Environment environment) {
        return environment.LLI();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m9569IiL(LLil1iI[] lLil1iIArr, boolean z, Writer writer) {
        Environment.Ll11(lLil1iIArr, z, writer);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final void m9570L11I(C3324il1 c3324il1, String str) {
        c3324il1.m9837I11IIi(str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static LLil1iI m9572lLi1LL(LLil1iI lLil1iI) {
        return lLil1iI.m9529l();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m9573il(C3285iLiiI c3285iLiiI, boolean z) {
        c3285iLiiI.m9679iIlI(z);
    }
}
