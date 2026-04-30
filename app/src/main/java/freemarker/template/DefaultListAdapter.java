package freemarker.template;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import li1.InterfaceC1093;
import li1.l1IIi1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class DefaultListAdapter extends LlIl implements InterfaceC3345ill, freemarker.template.IL1Iii, p082LlllL.I1I, l1IIi1, Serializable {
    protected final List list;

    public static class ILil extends DefaultListAdapter implements iIi1 {
        public ILil(List list, l1IIi1 l1iii1) {
            super(list, l1iii1);
        }

        @Override // freemarker.template.iIi1
        public InterfaceC1030 iterator() {
            return new ILL(this.list.iterator(), getObjectWrapper());
        }
    }

    private DefaultListAdapter(List list, l1IIi1 l1iii1) {
        super(l1iii1);
        this.list = list;
    }

    public static DefaultListAdapter adapt(List list, l1IIi1 l1iii1) {
        return list instanceof AbstractSequentialList ? new ILil(list, l1iii1) : new DefaultListAdapter(list, l1iii1);
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) throws TemplateModelException {
        if (i < 0 || i >= this.list.size()) {
            return null;
        }
        return wrap(this.list.get(i));
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.list;
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() throws TemplateModelException {
        return this.list.size();
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() throws TemplateModelException {
        return ((InterfaceC1093) getObjectWrapper()).IL1Iii(this.list);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }
}
