package p016IiL;

import com.google.common.base.Optional;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class iIi1 extends Optional {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f306ill;

    @Override // com.google.common.base.Optional
    public boolean isPresent() {
        return true;
    }

    @Override // com.google.common.base.Optional
    public Object or(Object obj) {
        LlLI1.m415lIlii(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.f306ill;
    }

    @Override // com.google.common.base.Optional
    public Set asSet() {
        return Collections.singleton(this.f306ill);
    }

    @Override // com.google.common.base.Optional
    public boolean equals(Object obj) {
        if (obj instanceof iIi1) {
            return this.f306ill.equals(((iIi1) obj).f306ill);
        }
        return false;
    }

    @Override // com.google.common.base.Optional
    public Object get() {
        return this.f306ill;
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        return this.f306ill.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.Optional
    public Object orNull() {
        return this.f306ill;
    }

    @Override // com.google.common.base.Optional
    public String toString() {
        return "Optional.of(" + this.f306ill + ")";
    }

    @Override // com.google.common.base.Optional
    public Optional transform(L11I l11i) {
        return new iIi1(LlLI1.m415lIlii(l11i.apply(this.f306ill), "the Function passed to Optional.transform() must not return null."));
    }

    public iIi1(Object obj) {
        this.f306ill = obj;
    }

    @Override // com.google.common.base.Optional
    public Optional or(Optional optional) {
        LlLI1.m416llL1ii(optional);
        return this;
    }

    @Override // com.google.common.base.Optional
    public Object or(lL lLVar) {
        LlLI1.m416llL1ii(lLVar);
        return this.f306ill;
    }
}
