package p208IiLL;

import org.jdom2.filter.AbstractFilter;
import org.jdom2.filter.Filter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii extends AbstractFilter {
    private static final long serialVersionUID = 200;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Filter f19274ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Filter f19275;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IL1Iii) {
            IL1Iii iL1Iii = (IL1Iii) obj;
            if ((this.f19274ill.equals(iL1Iii.f19274ill) && this.f19275.equals(iL1Iii.f19275)) || (this.f19275.equals(iL1Iii.f19274ill) && this.f19274ill.equals(iL1Iii.f19275))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jdom2.filter.Filter
    public Object filter(Object obj) {
        if (this.f19274ill.filter(obj) != null) {
            return this.f19275.filter(obj);
        }
        return null;
    }

    public int hashCode() {
        return this.f19274ill.hashCode() ^ this.f19275.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("[AndFilter: ");
        sb.append(this.f19274ill.toString());
        sb.append(",\n");
        sb.append("            ");
        sb.append(this.f19275.toString());
        sb.append("]");
        return sb.toString();
    }

    public IL1Iii(Filter filter, Filter filter2) {
        if (filter != null && filter2 != null) {
            this.f19274ill = filter;
            this.f19275 = filter2;
            return;
        }
        throw new NullPointerException("Cannot have a null base or refiner filter");
    }
}
