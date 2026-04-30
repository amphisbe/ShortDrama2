package p049LIll;

import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;
import p049LIll.Lil;
import p266.ILil;
import p266.lLi1LL;

/* JADX INFO: renamed from: LI丨丨l丨l.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lIlii implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f22624IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Pools.Pool f22625ILil;

    /* JADX INFO: renamed from: LI丨丨l丨l.lI丨lii$IL1Iii */
    public static class IL1Iii implements IL, IL.IL1Iii {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public IL.IL1Iii f1468IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f1469L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public boolean f22626LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Priority f1470LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final List f1471ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public List f1472lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Pools.Pool f1473;

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
            this.f22626LLL = true;
            Iterator it = this.f1471ill.iterator();
            while (it.hasNext()) {
                ((IL) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return ((IL) this.f1471ill.get(0)).I1I();
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return ((IL) this.f1471ill.get(0)).IL1Iii();
        }

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
            List list = this.f1472lliiI1;
            if (list != null) {
                this.f1473.release(list);
            }
            this.f1472lliiI1 = null;
            Iterator it = this.f1471ill.iterator();
            while (it.hasNext()) {
                ((IL) it.next()).ILil();
            }
        }

        @Override // com.bumptech.glide.load.data.IL.IL1Iii
        public void Ilil(Object obj) {
            if (obj != null) {
                this.f1468IIiI.Ilil(obj);
            } else {
                m2104iILLL1();
            }
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            this.f1470LlIl = priority;
            this.f1468IIiI = iL1Iii;
            this.f1472lliiI1 = (List) this.f1473.acquire();
            ((IL) this.f1471ill.get(this.f1469L11)).mo2083IL(priority, this);
            if (this.f22626LLL) {
                cancel();
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m2104iILLL1() {
            if (this.f22626LLL) {
                return;
            }
            if (this.f1469L11 < this.f1471ill.size() - 1) {
                this.f1469L11++;
                mo2083IL(this.f1470LlIl, this.f1468IIiI);
            } else {
                ILL.m2054IL(this.f1472lliiI1);
                this.f1468IIiI.mo2105lLi1LL(new GlideException("Fetch failed", new ArrayList(this.f1472lliiI1)));
            }
        }

        @Override // com.bumptech.glide.load.data.IL.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void mo2105lLi1LL(Exception exc) {
            ((List) ILL.m2054IL(this.f1472lliiI1)).add(exc);
            m2104iILLL1();
        }

        public IL1Iii(List list, Pools.Pool pool) {
            this.f1473 = pool;
            ILL.I1I(list);
            this.f1471ill = list;
            this.f1469L11 = 0;
        }
    }

    @Override // p049LIll.Lil
    public Lil.IL1Iii IL1Iii(Object obj, int i, int i2, lLi1LL lli1ll) {
        Lil.IL1Iii IL1Iii2;
        int size = this.f22624IL1Iii.size();
        ArrayList arrayList = new ArrayList(size);
        ILil iLil = null;
        for (int i3 = 0; i3 < size; i3++) {
            Lil lil = (Lil) this.f22624IL1Iii.get(i3);
            if (lil.ILil(obj) && (IL1Iii2 = lil.IL1Iii(obj, i, i2, lli1ll)) != null) {
                iLil = IL1Iii2.f22594IL1Iii;
                arrayList.add(IL1Iii2.f22593I1I);
            }
        }
        if (arrayList.isEmpty() || iLil == null) {
            return null;
        }
        return new Lil.IL1Iii(iLil, new IL1Iii(arrayList, this.f22625ILil));
    }

    @Override // p049LIll.Lil
    public boolean ILil(Object obj) {
        Iterator it = this.f22624IL1Iii.iterator();
        while (it.hasNext()) {
            if (((Lil) it.next()).ILil(obj)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f22624IL1Iii.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }

    public lIlii(List list, Pools.Pool pool) {
        this.f22624IL1Iii = list;
        this.f22625ILil = pool;
    }
}
