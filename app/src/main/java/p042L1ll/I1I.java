package p042L1ll;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.iIi1;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class I1I extends IL implements iIi1, InterfaceC3345ill {

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final p082LlllL.ILil f1127iI1iI = new IL1Iii();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final int f22253LLL;

    public static class IL1Iii implements p082LlllL.ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new I1I(obj, (iILLL1) interfaceC3344ILl);
        }
    }

    public class ILil implements InterfaceC3345ill, InterfaceC1030 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f1128ill;

        public ILil() {
            this.f1128ill = 0;
        }

        @Override // freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            return I1I.this.get(i);
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() {
            return this.f1128ill < I1I.this.f22253LLL;
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() {
            if (this.f1128ill >= I1I.this.f22253LLL) {
                return null;
            }
            int i = this.f1128ill;
            this.f1128ill = i + 1;
            return get(i);
        }

        @Override // freemarker.template.InterfaceC3345ill
        public int size() {
            return I1I.this.size();
        }

        public /* synthetic */ ILil(I1I i1i, IL1Iii iL1Iii) {
            this();
        }
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) {
        try {
            return m1712ILl(Array.get(this.f1142ill, i));
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Override // p042L1ll.IL, freemarker.template.l
    public boolean isEmpty() {
        return this.f22253LLL == 0;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        return new ILil(this, null);
    }

    @Override // p042L1ll.IL, freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return this.f22253LLL;
    }

    public I1I(Object obj, iILLL1 iilll1) {
        super(obj, iilll1);
        if (obj.getClass().isArray()) {
            this.f22253LLL = Array.getLength(obj);
            return;
        }
        throw new IllegalArgumentException("Object is not an array, it's " + obj.getClass().getName());
    }
}
