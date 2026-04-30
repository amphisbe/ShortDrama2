package p016IiL;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: IiL丨丨.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class lIlii {

    /* JADX INFO: renamed from: IiL丨丨.lI丨lii$I1I */
    public static class I1I implements llL1ii, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final llL1ii f314ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final L11I f315;

        public I1I(llL1ii lll1ii, L11I l11i) {
            this.f314ill = (llL1ii) LlLI1.m416llL1ii(lll1ii);
            this.f315 = (L11I) LlLI1.m416llL1ii(l11i);
        }

        @Override // p016IiL.llL1ii
        public boolean apply(Object obj) {
            return this.f314ill.apply(this.f315.apply(obj));
        }

        @Override // p016IiL.llL1ii
        public boolean equals(Object obj) {
            if (obj instanceof I1I) {
                I1I i1i = (I1I) obj;
                if (this.f315.equals(i1i.f315) && this.f314ill.equals(i1i.f314ill)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f315.hashCode() ^ this.f314ill.hashCode();
        }

        public String toString() {
            return this.f314ill + "(" + this.f315 + ")";
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.lI丨lii$ILil */
    public static class ILil implements llL1ii, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final List f316ill;

        @Override // p016IiL.llL1ii
        public boolean apply(Object obj) {
            for (int i = 0; i < this.f316ill.size(); i++) {
                if (!((llL1ii) this.f316ill.get(i)).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        public ILil(List list) {
            this.f316ill = list;
        }

        @Override // p016IiL.llL1ii
        public boolean equals(Object obj) {
            if (obj instanceof ILil) {
                return this.f316ill.equals(((ILil) obj).f316ill);
            }
            return false;
        }

        public int hashCode() {
            return this.f316ill.hashCode() + 306654252;
        }

        public String toString() {
            return lIlii.m432il("and", this.f316ill);
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.lI丨lii$I丨L, reason: invalid class name */
    public static class IL implements llL1ii, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Collection f317ill;

        public IL(Collection collection) {
            this.f317ill = (Collection) LlLI1.m416llL1ii(collection);
        }

        @Override // p016IiL.llL1ii
        public boolean apply(Object obj) {
            try {
                return this.f317ill.contains(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // p016IiL.llL1ii
        public boolean equals(Object obj) {
            if (obj instanceof IL) {
                return this.f317ill.equals(((IL) obj).f317ill);
            }
            return false;
        }

        public int hashCode() {
            return this.f317ill.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.f317ill + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: IiL丨丨.lI丨lii$I丨iL, reason: invalid class name */
    public static abstract class IiL implements llL1ii {
        public static final IiL ALWAYS_TRUE = new IL1Iii("ALWAYS_TRUE", 0);
        public static final IiL ALWAYS_FALSE = new ILil("ALWAYS_FALSE", 1);
        public static final IiL IS_NULL = new I1I("IS_NULL", 2);
        public static final IiL NOT_NULL = new IL("NOT_NULL", 3);
        private static final /* synthetic */ IiL[] $VALUES = IL1Iii();

        /* JADX INFO: renamed from: IiL丨丨.lI丨lii$I丨iL$I1I */
        public enum I1I extends IiL {
            public I1I(String str, int i) {
                super(str, i);
            }

            @Override // p016IiL.lIlii.IiL, p016IiL.llL1ii
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        /* JADX INFO: renamed from: IiL丨丨.lI丨lii$I丨iL$IL1Iii */
        public enum IL1Iii extends IiL {
            public IL1Iii(String str, int i) {
                super(str, i);
            }

            @Override // p016IiL.lIlii.IiL, p016IiL.llL1ii
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        /* JADX INFO: renamed from: IiL丨丨.lI丨lii$I丨iL$ILil */
        public enum ILil extends IiL {
            public ILil(String str, int i) {
                super(str, i);
            }

            @Override // p016IiL.lIlii.IiL, p016IiL.llL1ii
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        /* JADX INFO: renamed from: IiL丨丨.lI丨lii$I丨iL$I丨L, reason: invalid class name */
        public enum IL extends IiL {
            public IL(String str, int i) {
                super(str, i);
            }

            @Override // p016IiL.lIlii.IiL, p016IiL.llL1ii
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        public IiL(String str, int i) {
        }

        public static /* synthetic */ IiL[] IL1Iii() {
            return new IiL[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
        }

        public llL1ii ILil() {
            return this;
        }

        @Override // p016IiL.llL1ii
        public abstract /* synthetic */ boolean apply(Object obj);

        public static IiL valueOf(String str) {
            return (IiL) Enum.valueOf(IiL.class, str);
        }

        public static IiL[] values() {
            return (IiL[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.lI丨lii$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 implements llL1ii, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final llL1ii f318ill;

        @Override // p016IiL.llL1ii
        public boolean apply(Object obj) {
            return !this.f318ill.apply(obj);
        }

        @Override // p016IiL.llL1ii
        public boolean equals(Object obj) {
            if (obj instanceof iILLL1) {
                return this.f318ill.equals(((iILLL1) obj).f318ill);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f318ill.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.f318ill + ")";
        }

        public iILLL1(llL1ii lll1ii) {
            this.f318ill = (llL1ii) LlLI1.m416llL1ii(lll1ii);
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.lI丨lii$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements llL1ii, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f319ill;

        public llL1ii IL1Iii() {
            return this;
        }

        public lLi1LL(Object obj) {
            this.f319ill = obj;
        }

        @Override // p016IiL.llL1ii
        public boolean apply(Object obj) {
            return this.f319ill.equals(obj);
        }

        @Override // p016IiL.llL1ii
        public boolean equals(Object obj) {
            if (obj instanceof lLi1LL) {
                return this.f319ill.equals(((lLi1LL) obj).f319ill);
            }
            return false;
        }

        public int hashCode() {
            return this.f319ill.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.f319ill + ")";
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static List m427IL(llL1ii lll1ii, llL1ii lll1ii2) {
        return Arrays.asList(lll1ii, lll1ii2);
    }

    public static llL1ii I1I(llL1ii lll1ii, llL1ii lll1ii2) {
        return new ILil(m427IL((llL1ii) LlLI1.m416llL1ii(lll1ii), (llL1ii) LlLI1.m416llL1ii(lll1ii2)));
    }

    public static llL1ii ILil() {
        return IiL.ALWAYS_TRUE.ILil();
    }

    public static llL1ii Ilil(llL1ii lll1ii, L11I l11i) {
        return new I1I(lll1ii, l11i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static llL1ii m428IiL() {
        return IiL.IS_NULL.ILil();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static llL1ii m429L11I(llL1ii lll1ii) {
        return new iILLL1(lll1ii);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static llL1ii m430iILLL1(Collection collection) {
        return new IL(collection);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static llL1ii m431lLi1LL(Object obj) {
        return obj == null ? m428IiL() : new lLi1LL(obj).IL1Iii();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m432il(String str, Iterable iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
