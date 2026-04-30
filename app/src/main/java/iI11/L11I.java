package iI11;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: iI11.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILL f29896IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f29897ILil = new HashMap();

    public LlLI1 IL1Iii() {
        if (this.f29897ILil.isEmpty()) {
            return new I11li1(0, 0);
        }
        int offset = -1;
        int i = -1;
        for (LlLI1 llLI1 : this.f29897ILil.values()) {
            if (offset < 0 || llLI1.getOffset() < offset) {
                offset = llLI1.getOffset();
            }
            int length = llLI1.getLength() + llLI1.getOffset();
            if (length > i) {
                i = length;
            }
        }
        return new I11li1(offset, i - offset);
    }

    public boolean ILil() {
        return this.f29897ILil.isEmpty();
    }

    public L11I(ILL ill) {
        this.f29896IL1Iii = ill;
    }
}
