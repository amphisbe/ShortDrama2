package p146l1ilL;

import java.util.HashMap;
import java.util.List;
import org.jaxen.NamespaceContext;
import org.jdom2.Namespace;
import org.jdom2.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILil extends IL1Iii implements NamespaceContext {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final HashMap f31009ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final HashMap f31008I1I = new HashMap();

    public void I1I(Object obj) {
        this.f31009ILil.clear();
        List<Namespace> namespacesInScope = obj instanceof iILLL1 ? ((iILLL1) obj).getNamespacesInScope() : null;
        if (namespacesInScope != null) {
            for (Namespace namespace : namespacesInScope) {
                this.f31009ILil.put(namespace.getPrefix(), namespace.getURI());
            }
        }
    }

    public void ILil(Namespace namespace) {
        this.f31008I1I.put(namespace.getPrefix(), namespace.getURI());
    }

    @Override // p146l1ilL.IL1Iii
    public void IL1Iii() {
        super.IL1Iii();
        this.f31009ILil.clear();
    }
}
