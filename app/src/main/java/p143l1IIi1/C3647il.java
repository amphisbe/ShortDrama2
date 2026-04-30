package p143l1IIi1;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;
import p090iI1iI.lLi1LL;
import p266.iILLL1;

/* JADX INFO: renamed from: l1IIi1丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3647il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lLi1LL f30998I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Class f30999IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f31000ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f31001Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Pools.Pool f16850IL;

    /* JADX INFO: renamed from: l1IIi1丨.丨il$IL1Iii */
    public interface IL1Iii {
        @NonNull
        lL IL1Iii(@NonNull lL lLVar);
    }

    public final lL I1I(com.bumptech.glide.load.data.lLi1LL lli1ll, int i, int i2, p266.lLi1LL lli1ll2, List list) throws GlideException {
        int size = this.f31000ILil.size();
        lL lLVarIL1Iii = null;
        for (int i3 = 0; i3 < size; i3++) {
            iILLL1 iilll1 = (iILLL1) this.f31000ILil.get(i3);
            try {
                if (iilll1.ILil(lli1ll.IL1Iii(), lli1ll2)) {
                    lLVarIL1Iii = iilll1.IL1Iii(lli1ll.IL1Iii(), i, i2, lli1ll2);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(iilll1);
                }
                list.add(e);
            }
            if (lLVarIL1Iii != null) {
                break;
            }
        }
        if (lLVarIL1Iii != null) {
            return lLVarIL1Iii;
        }
        throw new GlideException(this.f31001Ilil, new ArrayList(list));
    }

    public final lL ILil(com.bumptech.glide.load.data.lLi1LL lli1ll, int i, int i2, p266.lLi1LL lli1ll2) {
        List list = (List) ILL.m2054IL(this.f16850IL.acquire());
        try {
            return I1I(lli1ll, i, i2, lli1ll2, list);
        } finally {
            this.f16850IL.release(list);
        }
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f30999IL1Iii + ", decoders=" + this.f31000ILil + ", transcoder=" + this.f30998I1I + AbstractJsonLexerKt.END_OBJ;
    }

    public C3647il(Class cls, Class cls2, Class cls3, List list, lLi1LL lli1ll, Pools.Pool pool) {
        this.f30999IL1Iii = cls;
        this.f31000ILil = list;
        this.f30998I1I = lli1ll;
        this.f16850IL = pool;
        this.f31001Ilil = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public lL IL1Iii(com.bumptech.glide.load.data.lLi1LL lli1ll, int i, int i2, p266.lLi1LL lli1ll2, IL1Iii iL1Iii) {
        return this.f30998I1I.IL1Iii(iL1Iii.IL1Iii(ILil(lli1ll, i, i2, lli1ll2)), lli1ll2);
    }
}
