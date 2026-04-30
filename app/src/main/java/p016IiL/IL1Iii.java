package p016IiL;

import com.google.common.base.Optional;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii extends Optional {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final IL1Iii f296ill = new IL1Iii();
    private static final long serialVersionUID = 0;

    @Override // com.google.common.base.Optional
    public boolean isPresent() {
        return false;
    }

    @Override // com.google.common.base.Optional
    public Object or(Object obj) {
        return LlLI1.m415lIlii(obj, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.google.common.base.Optional
    public Object orNull() {
        return null;
    }

    public static Optional IL1Iii() {
        return f296ill;
    }

    private Object readResolve() {
        return f296ill;
    }

    @Override // com.google.common.base.Optional
    public Set asSet() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.base.Optional
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.Optional
    public Object get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.Optional
    public Optional or(Optional optional) {
        return (Optional) LlLI1.m416llL1ii(optional);
    }

    @Override // com.google.common.base.Optional
    public String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.Optional
    public Object or(lL lLVar) {
        return LlLI1.m415lIlii(lLVar.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    @Override // com.google.common.base.Optional
    public Optional transform(L11I l11i) {
        LlLI1.m416llL1ii(l11i);
        return Optional.absent();
    }
}
