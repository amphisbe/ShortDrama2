package p208IiLL;

import org.jdom2.filter.AbstractFilter;
import org.jdom2.filter.Filter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ILil extends AbstractFilter {
    private static final long serialVersionUID = 200;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Filter f19276ill;

    public Filter IL1Iii() {
        return this.f19276ill;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILil) {
            return this.f19276ill.equals(((ILil) obj).f19276ill);
        }
        return false;
    }

    @Override // org.jdom2.filter.Filter
    public Object filter(Object obj) {
        if (this.f19276ill.matches(obj)) {
            return null;
        }
        return obj;
    }

    public int hashCode() {
        return ~this.f19276ill.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("[NegateFilter: ");
        sb.append(this.f19276ill.toString());
        sb.append("]");
        return sb.toString();
    }

    public ILil(Filter filter) {
        this.f19276ill = filter;
    }
}
