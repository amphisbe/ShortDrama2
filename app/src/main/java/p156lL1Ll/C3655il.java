package p156lL1Ll;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;

/* JADX INFO: renamed from: lL1丨Ll.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3655il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f31123IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final BitSet f31124ILil = new BitSet();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f31122I1I = new HashMap();

    public Object IL1Iii(IiL iiL, long j, short s) {
        lLi1LL lli1ll = (lLi1LL) this.f31123IL1Iii.get(Short.valueOf(s));
        if (lli1ll != null) {
            return lli1ll.ILil(iiL, j);
        }
        throw new IndexException("Index corruption detected. Unknown node type: " + ((int) s) + " at address " + j);
    }

    public void ILil(int i, lLi1LL lli1ll) {
        if (((-65536) & i) != 0) {
            throw new IllegalArgumentException("The typeId " + i + " does not fit within a short int");
        }
        short s = (short) i;
        String name = lli1ll.I1I().getName();
        if (!this.f31123IL1Iii.containsKey(Short.valueOf(s)) && !this.f31124ILil.get(i)) {
            this.f31123IL1Iii.put(Short.valueOf(s), lli1ll);
            this.f31122I1I.put(lli1ll.I1I(), Short.valueOf(s));
            return;
        }
        throw new IllegalArgumentException("The type id " + i + " for class " + name + " is already in use.");
    }
}
