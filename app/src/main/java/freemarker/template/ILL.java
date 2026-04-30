package freemarker.template;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILL implements InterfaceC1030 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Iterator f15072ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final InterfaceC3344ILl f15073;

    @Override // freemarker.template.InterfaceC1030
    public boolean hasNext() {
        return this.f15072ill.hasNext();
    }

    @Override // freemarker.template.InterfaceC1030
    public L111 next() throws TemplateModelException {
        try {
            return this.f15073.ILil(this.f15072ill.next());
        } catch (NoSuchElementException e) {
            throw new TemplateModelException("The collection has no more items.", (Exception) e);
        }
    }

    public ILL(Iterator it, InterfaceC3344ILl interfaceC3344ILl) {
        this.f15072ill = it;
        this.f15073 = interfaceC3344ILl;
    }
}
