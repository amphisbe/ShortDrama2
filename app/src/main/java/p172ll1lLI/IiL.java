package p172ll1lLI;

import java.text.NumberFormat;
import java.util.Hashtable;
import java.util.function.Function;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.core.LlLI1;
import p172ll1lLI.Lil;

/* JADX INFO: renamed from: ll丨1lL丨I.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IiL implements Cloneable {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Hashtable f17445LlIl;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f17448;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f17446ill = 0;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f17444L11 = 0;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public IL1Iii f17447lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public IL1Iii f17443IIiI = null;

    /* JADX INFO: renamed from: ll丨1lL丨I.I丨iL$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f31620I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f31621IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Object f31622ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public IL1Iii f31623Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f17449IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii f17450lLi1LL;

        public String toString() {
            return "LRUCacheEntry [" + this.f31621IL1Iii + "-->" + this.f31622ILil + "]";
        }

        public IL1Iii(Object obj, Object obj2, int i) {
            this.f31621IL1Iii = obj;
            this.f31622ILil = obj2;
            this.f17449IL = i;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m13627llL1ii(Object obj) {
        return 1;
    }

    public static /* synthetic */ String IL1Iii(Object obj) {
        return obj instanceof LlLI1 ? ((LlLI1) obj).IL1Iii() : obj.toString();
    }

    public String I11li1(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
        stringBuffer.append(Ilil());
        stringBuffer.append("]: ");
        stringBuffer.append(NumberFormat.getInstance().format(I1I()));
        stringBuffer.append("% full");
        return stringBuffer.toString();
    }

    public double I1I() {
        return (((double) this.f17446ill) * 100.0d) / ((double) this.f17448);
    }

    @Override // 
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public IiL clone() {
        IiL iiLM13628lLi1LL = m13628lLi1LL(this.f17448);
        for (IL1Iii iL1Iii = this.f17447lliiI1; iL1Iii != null; iL1Iii = iL1Iii.f31623Ilil) {
            iiLM13628lLi1LL.m13626L11I(iL1Iii.f31621IL1Iii, iL1Iii.f31622ILil, iL1Iii.f17449IL);
        }
        return iiLM13628lLi1LL;
    }

    public int Ilil() {
        return this.f17448;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object m13625IL(Object obj) {
        IL1Iii iL1Iii = (IL1Iii) this.f17445LlIl.get(obj);
        if (iL1Iii == null) {
            return null;
        }
        mo10387lL(iL1Iii);
        return iL1Iii.f31622ILil;
    }

    public Object Lil(Object obj) {
        IL1Iii iL1Iii = (IL1Iii) this.f17445LlIl.get(obj);
        if (iL1Iii == null) {
            return null;
        }
        Object obj2 = iL1Iii.f31622ILil;
        mo10385lIiI(iL1Iii, false);
        return obj2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m13626L11I(Object obj, Object obj2, int i) {
        m13629il(new IL1Iii(obj, obj2, i), false);
    }

    public String iIi1() {
        StringBuffer stringBuffer = new StringBuffer();
        for (Lil.IL1Iii iL1Iii : new Lil(new Function() { // from class: ll丨1lL丨I.iI丨LLL1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IiL.IL1Iii(obj);
            }
        }).ILil(this.f17445LlIl.keySet())) {
            String str = iL1Iii.f17452;
            Object objM13625IL = m13625IL(iL1Iii.f17451ill);
            stringBuffer.append(str);
            stringBuffer.append(" -> ");
            stringBuffer.append(objM13625IL);
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: lIi丨I */
    public void mo10385lIiI(IL1Iii iL1Iii, boolean z) {
        IL1Iii iL1Iii2 = iL1Iii.f31623Ilil;
        IL1Iii iL1Iii3 = iL1Iii.f17450lLi1LL;
        if (!z) {
            this.f17445LlIl.remove(iL1Iii.f31621IL1Iii);
            this.f17446ill -= iL1Iii.f17449IL;
        }
        if (iL1Iii2 == null) {
            this.f17443IIiI = iL1Iii3;
        } else {
            iL1Iii2.f17450lLi1LL = iL1Iii3;
        }
        if (iL1Iii3 == null) {
            this.f17447lliiI1 = iL1Iii2;
        } else {
            iL1Iii3.f31623Ilil = iL1Iii2;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IiL m13628lLi1LL(int i) {
        return new IiL(i);
    }

    public String toString() {
        return String.valueOf(I11li1("LRUCache")) + iIi1();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m13629il(IL1Iii iL1Iii, boolean z) {
        if (!z) {
            this.f17445LlIl.put(iL1Iii.f31621IL1Iii, iL1Iii);
            this.f17446ill += iL1Iii.f17449IL;
        }
        int i = this.f17444L11;
        this.f17444L11 = i + 1;
        iL1Iii.f31620I1I = i;
        IL1Iii iL1Iii2 = this.f17443IIiI;
        iL1Iii.f17450lLi1LL = iL1Iii2;
        iL1Iii.f31623Ilil = null;
        if (iL1Iii2 == null) {
            this.f17447lliiI1 = iL1Iii;
        } else {
            iL1Iii2.f31623Ilil = iL1Iii;
        }
        this.f17443IIiI = iL1Iii;
    }

    /* JADX INFO: renamed from: 丨lL */
    public void mo10387lL(IL1Iii iL1Iii) {
        int i = this.f17444L11;
        this.f17444L11 = i + 1;
        iL1Iii.f31620I1I = i;
        if (this.f17443IIiI != iL1Iii) {
            mo10385lIiI(iL1Iii, true);
            m13629il(iL1Iii, true);
        }
    }

    public IiL(int i) {
        this.f17445LlIl = new Hashtable(i);
        this.f17448 = i;
    }
}
