package p143l1IIi1;

import androidx.core.util.Pools;
import com.bumptech.glide.load.data.lLi1LL;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;
import p143l1IIi1.C3647il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f30977I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Class f30978IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Pools.Pool f30979ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f16815IL;

    public lL IL1Iii(lLi1LL lli1ll, p266.lLi1LL lli1ll2, int i, int i2, C3647il.IL1Iii iL1Iii) {
        List list = (List) ILL.m2054IL(this.f30979ILil.acquire());
        try {
            return ILil(lli1ll, lli1ll2, i, i2, iL1Iii, list);
        } finally {
            this.f30979ILil.release(list);
        }
    }

    public final lL ILil(lLi1LL lli1ll, p266.lLi1LL lli1ll2, int i, int i2, C3647il.IL1Iii iL1Iii, List list) throws GlideException {
        int size = this.f30977I1I.size();
        lL lLVarIL1Iii = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                lLVarIL1Iii = ((C3647il) this.f30977I1I.get(i3)).IL1Iii(lli1ll, i, i2, lli1ll2, iL1Iii);
            } catch (GlideException e) {
                list.add(e);
            }
            if (lLVarIL1Iii != null) {
                break;
            }
        }
        if (lLVarIL1Iii != null) {
            return lLVarIL1Iii;
        }
        throw new GlideException(this.f16815IL, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f30977I1I.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }

    public iIlLiL(Class cls, Class cls2, Class cls3, List list, Pools.Pool pool) {
        this.f30978IL1Iii = cls;
        this.f30979ILil = pool;
        this.f30977I1I = (List) ILL.I1I(list);
        this.f16815IL = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }
}
