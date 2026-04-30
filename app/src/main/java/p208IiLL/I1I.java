package p208IiLL;

import org.jdom2.Content;
import org.jdom2.filter.AbstractFilter;
import org.jdom2.filter.Filter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class I1I extends AbstractFilter {
    private static final long serialVersionUID = 200;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Filter f19272ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Filter f19273;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I1I)) {
            return false;
        }
        I1I i1i = (I1I) obj;
        return (this.f19272ill.equals(i1i.f19272ill) && this.f19273.equals(i1i.f19273)) || (this.f19272ill.equals(i1i.f19273) && this.f19273.equals(i1i.f19272ill));
    }

    @Override // org.jdom2.filter.Filter
    public Content filter(Object obj) {
        if (this.f19272ill.matches(obj) || this.f19273.matches(obj)) {
            return (Content) obj;
        }
        return null;
    }

    public int hashCode() {
        return (~this.f19272ill.hashCode()) ^ this.f19273.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("[OrFilter: ");
        sb.append(this.f19272ill.toString());
        sb.append(",\n");
        sb.append("           ");
        sb.append(this.f19273.toString());
        sb.append("]");
        return sb.toString();
    }

    public I1I(Filter filter, Filter filter2) {
        if (filter != null && filter2 != null) {
            this.f19272ill = filter;
            this.f19273 = filter2;
            return;
        }
        throw new IllegalArgumentException("null filter not allowed");
    }
}
