package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class CollectionAndSequence implements freemarker.template.iIi1, InterfaceC3345ill, Serializable {
    private freemarker.template.iIi1 collection;
    private ArrayList<L111> data;
    private InterfaceC3345ill sequence;

    public CollectionAndSequence(freemarker.template.iIi1 iii1) {
        this.collection = iii1;
    }

    private void initSequence() throws TemplateModelException {
        if (this.data == null) {
            this.data = new ArrayList<>();
            InterfaceC1030 it = this.collection.iterator();
            while (it.hasNext()) {
                this.data.add(it.next());
            }
        }
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) throws TemplateModelException {
        InterfaceC3345ill interfaceC3345ill = this.sequence;
        if (interfaceC3345ill != null) {
            return interfaceC3345ill.get(i);
        }
        initSequence();
        return this.data.get(i);
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() throws TemplateModelException {
        freemarker.template.iIi1 iii1 = this.collection;
        return iii1 != null ? iii1.iterator() : new C3248IIiI(this.sequence);
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() throws TemplateModelException {
        InterfaceC3345ill interfaceC3345ill = this.sequence;
        if (interfaceC3345ill != null) {
            return interfaceC3345ill.size();
        }
        freemarker.template.iIi1 iii1 = this.collection;
        if (iii1 instanceof freemarker.template.iIlLiL) {
            return ((freemarker.template.iIlLiL) iii1).size();
        }
        initSequence();
        return this.data.size();
    }

    public CollectionAndSequence(InterfaceC3345ill interfaceC3345ill) {
        this.sequence = interfaceC3345ill;
    }
}
