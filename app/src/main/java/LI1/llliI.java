package li1;

import freemarker.template.C1;
import freemarker.template.IIi;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import freemarker.template.lIlii;
import java.io.Serializable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class llliI {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final C1.ILil f31199ILL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final iIi1 f17020IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final InterfaceC3345ill f17021L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final InterfaceC1030 f17022iILLL1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final LlLLL f17024il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final lIlii f31198IL1Iii = lIlii.f15111iILLL1;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final lIlii f31200ILil = lIlii.f15112lLi1LL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final LIll f31197I1I = (LIll) LIll.f15081il;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final IIi f17019IL = new SimpleNumber(0);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final IIi f31201Ilil = new SimpleNumber(1);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final IIi f17023lLi1LL = new SimpleNumber(-1);

    public static class I1I implements C1, Serializable {
        public I1I() {
        }

        @Override // freemarker.template.l
        public L111 get(String str) {
            return null;
        }

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return true;
        }

        @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
        public int size() {
            return 0;
        }

        @Override // freemarker.template.C1
        public C1.ILil keyValuePairIterator() {
            return llliI.f31199ILL;
        }

        @Override // freemarker.template.LlLLL
        public iIi1 keys() {
            return llliI.f17020IiL;
        }

        @Override // freemarker.template.LlLLL
        public iIi1 values() {
            return llliI.f17020IiL;
        }
    }

    public static class ILil implements iIi1, Serializable {
        public ILil() {
        }

        @Override // freemarker.template.iIi1
        public InterfaceC1030 iterator() {
            return llliI.f17022iILLL1;
        }
    }

    /* JADX INFO: renamed from: li1.llliI$I丨L, reason: invalid class name */
    public static class IL implements InterfaceC1030, Serializable {
        public IL() {
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() {
            return false;
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() throws TemplateModelException {
            throw new TemplateModelException("The collection has no more elements.");
        }
    }

    /* JADX INFO: renamed from: li1.llliI$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 implements InterfaceC3345ill, Serializable {
        public iILLL1() {
        }

        @Override // freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            return null;
        }

        @Override // freemarker.template.InterfaceC3345ill
        public int size() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: li1.llliI$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements C1.ILil {
        @Override // freemarker.template.C1.ILil
        public boolean hasNext() {
            return false;
        }

        public lLi1LL() {
        }

        @Override // freemarker.template.C1.ILil
        public C1.IL1Iii next() {
            throw new NoSuchElementException("Can't retrieve element from empty key-value pair iterator.");
        }
    }

    static {
        f17022iILLL1 = new IL();
        f17020IiL = new ILil();
        f17021L11I = new iILLL1();
        f17024il = new I1I();
        f31199ILL = new lLi1LL();
    }
}
