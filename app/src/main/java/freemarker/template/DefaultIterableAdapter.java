package freemarker.template;

import java.io.Serializable;
import li1.InterfaceC1093;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class DefaultIterableAdapter extends LlIl implements iIi1, IL1Iii, p082LlllL.I1I, l1IIi1, Serializable {
    private final Iterable<?> iterable;

    public static DefaultIterableAdapter adapt(Iterable<?> iterable, InterfaceC1093 interfaceC1093) {
        return new DefaultIterableAdapter(iterable, interfaceC1093);
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.iterable;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() throws TemplateModelException {
        return new ILL(this.iterable.iterator(), getObjectWrapper());
    }

    private DefaultIterableAdapter(Iterable<?> iterable, InterfaceC1093 interfaceC1093) {
        super(interfaceC1093);
        this.iterable = iterable;
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() throws TemplateModelException {
        return ((InterfaceC1093) getObjectWrapper()).IL1Iii(this.iterable);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }
}
