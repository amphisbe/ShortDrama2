package p079LilIi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: L丨ilI丨i.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f23489IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f23490ILil = new HashMap();

    /* JADX INFO: renamed from: L丨ilI丨i.iI丨LLL1$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public IL1Iii f23491I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f23492IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public List f23493ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii f2423IL;

        public IL1Iii() {
            this(null);
        }

        public IL1Iii(Object obj) {
            this.f2423IL = this;
            this.f23491I1I = this;
            this.f23492IL1Iii = obj;
        }

        public int I1I() {
            List list = this.f23493ILil;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public void IL1Iii(Object obj) {
            if (this.f23493ILil == null) {
                this.f23493ILil = new ArrayList();
            }
            this.f23493ILil.add(obj);
        }

        public Object ILil() {
            int iI1I = I1I();
            if (iI1I > 0) {
                return this.f23493ILil.remove(iI1I - 1);
            }
            return null;
        }
    }

    public static void Ilil(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f2423IL;
        iL1Iii2.f23491I1I = iL1Iii.f23491I1I;
        iL1Iii.f23491I1I.f2423IL = iL1Iii2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m2845iILLL1(IL1Iii iL1Iii) {
        iL1Iii.f23491I1I.f2423IL = iL1Iii;
        iL1Iii.f2423IL.f23491I1I = iL1Iii;
    }

    public Object IL1Iii(InterfaceC1311il interfaceC1311il) {
        IL1Iii iL1Iii = (IL1Iii) this.f23490ILil.get(interfaceC1311il);
        if (iL1Iii == null) {
            iL1Iii = new IL1Iii(interfaceC1311il);
            this.f23490ILil.put(interfaceC1311il, iL1Iii);
        } else {
            interfaceC1311il.IL1Iii();
        }
        ILil(iL1Iii);
        return iL1Iii.ILil();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2846IL(InterfaceC1311il interfaceC1311il, Object obj) {
        IL1Iii iL1Iii = (IL1Iii) this.f23490ILil.get(interfaceC1311il);
        if (iL1Iii == null) {
            iL1Iii = new IL1Iii(interfaceC1311il);
            I1I(iL1Iii);
            this.f23490ILil.put(interfaceC1311il, iL1Iii);
        } else {
            interfaceC1311il.IL1Iii();
        }
        iL1Iii.IL1Iii(obj);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object m2847lLi1LL() {
        for (IL1Iii iL1Iii = this.f23489IL1Iii.f2423IL; !iL1Iii.equals(this.f23489IL1Iii); iL1Iii = iL1Iii.f2423IL) {
            Object objILil = iL1Iii.ILil();
            if (objILil != null) {
                return objILil;
            }
            Ilil(iL1Iii);
            this.f23490ILil.remove(iL1Iii.f23492IL1Iii);
            ((InterfaceC1311il) iL1Iii.f23492IL1Iii).IL1Iii();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        IL1Iii iL1Iii = this.f23489IL1Iii.f23491I1I;
        boolean z = false;
        while (!iL1Iii.equals(this.f23489IL1Iii)) {
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
            sb.append(iL1Iii.f23492IL1Iii);
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(iL1Iii.I1I());
            sb.append("}, ");
            iL1Iii = iL1Iii.f23491I1I;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    public final void I1I(IL1Iii iL1Iii) {
        Ilil(iL1Iii);
        IL1Iii iL1Iii2 = this.f23489IL1Iii;
        iL1Iii.f2423IL = iL1Iii2.f2423IL;
        iL1Iii.f23491I1I = iL1Iii2;
        m2845iILLL1(iL1Iii);
    }

    public final void ILil(IL1Iii iL1Iii) {
        Ilil(iL1Iii);
        IL1Iii iL1Iii2 = this.f23489IL1Iii;
        iL1Iii.f2423IL = iL1Iii2;
        iL1Iii.f23491I1I = iL1Iii2.f23491I1I;
        m2845iILLL1(iL1Iii);
    }
}
