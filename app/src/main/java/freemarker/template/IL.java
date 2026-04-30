package freemarker.template;

import java.lang.reflect.Array;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ll11IIi.lLi1LL;
import org.w3c.dom.Node;
import p042L1ll.IiL;
import p042L1ll.iILLL1;

/* JADX INFO: renamed from: freemarker.template.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL extends iILLL1 {

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public static final InterfaceC3344ILl f29794llI;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static final Class f15074;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static final IL f15075LLlI1 = new IL();

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean f15076L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public boolean f29795LL1IL;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f15077LlLLL;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean f15078lIII;

    /* JADX INFO: renamed from: freemarker.template.I丨L$ILil */
    public class ILil extends iILLL1 {
        public ILil(Version version) {
            super(version);
        }
    }

    public IL() {
        this(I1I.f15043L);
    }

    /* JADX INFO: renamed from: freemarker.template.I丨L$IL1Iii */
    public class IL1Iii extends iILLL1 {
        public IL1Iii(Version version) {
            super(version);
        }
    }

    static {
        InterfaceC3344ILl interfaceC3344ILl;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("org.python.core.PyObject");
            Class cls3 = lLi1LL.f17316iILLL1;
            interfaceC3344ILl = (InterfaceC3344ILl) lLi1LL.class.getField("INSTANCE").get(null);
            cls = cls2;
        } catch (Throwable th) {
            if (!(th instanceof ClassNotFoundException)) {
                try {
                    iL.I1I.m10239il("freemarker.template.DefaultObjectWrapper").mo10243iILLL1("Failed to init Jython support, so it was disabled.", th);
                } catch (Throwable unused) {
                }
            }
            interfaceC3344ILl = null;
        }
        f15074 = cls;
        f29794llI = interfaceC3344ILl;
    }

    public IL(Version version) {
        this((iILLL1) new IL1Iii(version), false);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public L111 m9934I1L11L(Object obj) {
        return p180ll.ILL.LlLI1((Node) obj);
    }

    @Override // p042L1ll.iILLL1, freemarker.template.InterfaceC3344ILl
    public L111 ILil(Object obj) {
        if (obj == null) {
            return super.ILil(null);
        }
        if (obj instanceof L111) {
            return (L111) obj;
        }
        if (obj instanceof String) {
            return new SimpleScalar((String) obj);
        }
        if (obj instanceof Number) {
            return new SimpleNumber((Number) obj);
        }
        if (obj instanceof Date) {
            return obj instanceof java.sql.Date ? new LlLI1((java.sql.Date) obj) : obj instanceof Time ? new LlLI1((Time) obj) : obj instanceof Timestamp ? new LlLI1((Timestamp) obj) : new LlLI1((Date) obj, Lil());
        }
        if (obj.getClass().isArray()) {
            if (this.f15077LlLLL) {
                return DefaultArrayAdapter.adapt(obj, this);
            }
            obj = m9935IIiI(obj);
        }
        return obj instanceof Collection ? this.f15077LlLLL ? obj instanceof List ? DefaultListAdapter.adapt((List) obj, this) : this.f15078lIII ? new SimpleSequence((Collection) obj, this) : DefaultNonListCollectionAdapter.adapt((Collection) obj, this) : new SimpleSequence((Collection) obj, this) : obj instanceof Map ? this.f15077LlLLL ? DefaultMapAdapter.adapt((Map) obj, this) : new SimpleHash((Map) obj, this) : obj instanceof Boolean ? obj.equals(Boolean.TRUE) ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL : obj instanceof Iterator ? this.f15077LlLLL ? DefaultIteratorAdapter.adapt((Iterator) obj, this) : new SimpleCollection((Iterator) obj, this) : (this.f15076L111 && (obj instanceof Enumeration)) ? DefaultEnumerationAdapter.adapt((Enumeration) obj, this) : (this.f29795LL1IL && (obj instanceof Iterable)) ? DefaultIterableAdapter.adapt((Iterable) obj, this) : mo9936iI1iI(obj);
    }

    public boolean LLL() {
        return this.f15077LlLLL;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public L111 mo9936iI1iI(Object obj) {
        if (obj instanceof Node) {
            return m9934I1L11L(obj);
        }
        InterfaceC3344ILl interfaceC3344ILl = f29794llI;
        return (interfaceC3344ILl == null || !f15074.isInstance(obj)) ? super.ILil(obj) : interfaceC3344ILl.ILil(obj);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean m9937lliiI1() {
        return this.f15078lIII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IL(IiL iiL, boolean z) {
        super(iiL, z, false);
        boolean z2 = false;
        iILLL1 iLil = iiL instanceof iILLL1 ? (iILLL1) iiL : new ILil(iiL.m1715IL());
        boolean zM9958lL = iLil.m9958lL();
        this.f15077LlLLL = zM9958lL;
        if (zM9958lL && m1779lIlii().intValue() >= IIiI.f15067L11I) {
            z2 = true;
        }
        this.f15076L111 = z2;
        this.f15078lIII = iLil.iIi1();
        this.f29795LL1IL = iLil.I11li1();
        ILL(z);
    }

    public static Version llI(Version version) {
        IIiI.IL1Iii(version);
        Version versionLlI = iILLL1.llI(version);
        int iIntValue = version.intValue();
        int i = IIiI.f29788Ilil;
        if (iIntValue >= i && versionLlI.intValue() < i) {
            return I1I.f15046l1L;
        }
        return versionLlI;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Object m9935IIiI(Object obj) {
        int length = Array.getLength(obj);
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(Array.get(obj, i));
        }
        return arrayList;
    }

    @Override // p042L1ll.iILLL1
    /* JADX INFO: renamed from: I丨Ii */
    public String mo1766IIi() {
        int iIndexOf;
        String strMo1766IIi = super.mo1766IIi();
        if (strMo1766IIi.startsWith("simpleMapWrapper") && (iIndexOf = strMo1766IIi.indexOf(44)) != -1) {
            strMo1766IIi = strMo1766IIi.substring(iIndexOf + 1).trim();
        }
        return "useAdaptersForContainers=" + this.f15077LlLLL + ", forceLegacyNonListCollections=" + this.f15078lIII + ", iterableSupport=" + this.f29795LL1IL + strMo1766IIi;
    }

    public IL(iILLL1 iilll1, boolean z) {
        this((IiL) iilll1, z);
    }
}
