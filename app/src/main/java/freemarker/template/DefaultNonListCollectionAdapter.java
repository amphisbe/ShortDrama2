package freemarker.template;

import freemarker.core._TemplateModelException;
import freemarker.core.iI1ILI;
import java.io.Serializable;
import java.util.Collection;
import li1.InterfaceC1093;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class DefaultNonListCollectionAdapter extends LlIl implements iIlLiL, IL1Iii, p082LlllL.I1I, l1IIi1, Serializable {
    private final Collection collection;

    public static DefaultNonListCollectionAdapter adapt(Collection collection, InterfaceC1093 interfaceC1093) {
        return new DefaultNonListCollectionAdapter(collection, interfaceC1093);
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.collection;
    }

    @Override // freemarker.template.iIlLiL
    public boolean isEmpty() {
        return this.collection.isEmpty();
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() throws TemplateModelException {
        return new ILL(this.collection.iterator(), getObjectWrapper());
    }

    @Override // freemarker.template.iIlLiL
    public int size() {
        return this.collection.size();
    }

    private DefaultNonListCollectionAdapter(Collection collection, InterfaceC1093 interfaceC1093) {
        super(interfaceC1093);
        this.collection = collection;
    }

    public boolean contains(L111 l111) throws TemplateModelException {
        Object ii1ili;
        Object objI1I = ((Lil) getObjectWrapper()).I1I(l111);
        try {
            return this.collection.contains(objI1I);
        } catch (ClassCastException e) {
            if (objI1I != null) {
                ii1ili = new iI1ILI(objI1I.getClass());
            } else {
                ii1ili = "Null";
            }
            throw new _TemplateModelException(e, "Failed to check if the collection contains the item. Probably the item's Java type, ", ii1ili, ", doesn't match the type of (some of) the collection items; see cause exception.");
        }
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() throws TemplateModelException {
        return ((InterfaceC1093) getObjectWrapper()).IL1Iii(this.collection);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }
}
