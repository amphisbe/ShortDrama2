package freemarker.template;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p042L1ll.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class SimpleSequence extends LlIl implements InterfaceC3345ill, Serializable {
    protected final List list;
    private List unwrappedList;

    public class ILil extends SimpleSequence {
        public ILil() {
        }

        @Override // freemarker.template.SimpleSequence
        public void add(Object obj) {
            synchronized (SimpleSequence.this) {
                SimpleSequence.this.add(obj);
            }
        }

        @Override // freemarker.template.SimpleSequence, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            L111 l111;
            synchronized (SimpleSequence.this) {
                l111 = SimpleSequence.this.get(i);
            }
            return l111;
        }

        @Override // freemarker.template.SimpleSequence, freemarker.template.InterfaceC3345ill
        public int size() {
            int size;
            synchronized (SimpleSequence.this) {
                size = SimpleSequence.this.size();
            }
            return size;
        }

        @Override // freemarker.template.SimpleSequence
        public List toList() {
            List list;
            synchronized (SimpleSequence.this) {
                list = SimpleSequence.this.toList();
            }
            return list;
        }
    }

    @Deprecated
    public SimpleSequence() {
        this((InterfaceC3344ILl) null);
    }

    public void add(Object obj) {
        this.list.add(obj);
        this.unwrappedList = null;
    }

    @Deprecated
    public SimpleSequence(int i) {
        this.list = new ArrayList(i);
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) throws TemplateModelException {
        try {
            Object obj = this.list.get(i);
            if (obj instanceof L111) {
                return (L111) obj;
            }
            L111 l111Wrap = wrap(obj);
            this.list.set(i, l111Wrap);
            return l111Wrap;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() {
        return this.list.size();
    }

    public SimpleSequence synchronizedWrapper() {
        return new ILil();
    }

    @Deprecated
    public List toList() throws TemplateModelException {
        if (this.unwrappedList == null) {
            Class<?> cls = this.list.getClass();
            try {
                List list = (List) cls.newInstance();
                iILLL1 iilll1LlLI1 = iILLL1.LlLI1();
                for (int i = 0; i < this.list.size(); i++) {
                    Object objI1I = this.list.get(i);
                    if (objI1I instanceof L111) {
                        objI1I = iilll1LlLI1.I1I((L111) objI1I);
                    }
                    list.add(objI1I);
                }
                this.unwrappedList = list;
            } catch (Exception e) {
                throw new TemplateModelException("Error instantiating an object of type " + cls.getName(), e);
            }
        }
        return this.unwrappedList;
    }

    public String toString() {
        return this.list.toString();
    }

    @Deprecated
    public void add(boolean z) {
        add(z ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL);
    }

    @Deprecated
    public SimpleSequence(Collection collection) {
        this(collection, (InterfaceC3344ILl) null);
    }

    public SimpleSequence(iIi1 iii1) throws TemplateModelException {
        ArrayList arrayList = new ArrayList();
        InterfaceC1030 it = iii1.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.trimToSize();
        this.list = arrayList;
    }

    public SimpleSequence(InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.list = new ArrayList();
    }

    public SimpleSequence(int i, InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.list = new ArrayList(i);
    }

    public SimpleSequence(Collection collection, InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.list = new ArrayList(collection);
    }
}
