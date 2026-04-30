package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.丨iIli1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iIli1 implements Serializable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final boolean f7056IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Object f7057L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final BoundType f26611LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final BoundType f7058LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Comparator f7059ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final Object f7060lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean f7061;

    public static iIli1 IL1Iii(Comparator comparator) {
        BoundType boundType = BoundType.OPEN;
        return new iIli1(comparator, false, null, boundType, false, null, boundType);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static iIli1 m6276ILl(Comparator comparator, Object obj, BoundType boundType) {
        return new iIli1(comparator, false, null, BoundType.OPEN, true, obj, boundType);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static iIli1 m6277IL(Comparator comparator, Object obj, BoundType boundType) {
        return new iIli1(comparator, true, obj, boundType, false, null, BoundType.OPEN);
    }

    public Comparator ILil() {
        return this.f7059ill;
    }

    public BoundType Ilil() {
        return this.f7058LlIl;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object m6278IiL() {
        return this.f7060lliiI1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m6280L11I() {
        return this.f7061;
    }

    public boolean equals(Object obj) {
        if (obj instanceof iIli1) {
            iIli1 iili1 = (iIli1) obj;
            if (this.f7059ill.equals(iili1.f7059ill) && this.f7061 == iili1.f7061 && this.f7056IIiI == iili1.f7056IIiI && Ilil().equals(iili1.Ilil()) && m6281iILLL1().equals(iili1.m6281iILLL1()) && lIiI.IL1Iii(m6283lLi1LL(), iili1.m6283lLi1LL()) && lIiI.IL1Iii(m6278IiL(), iili1.m6278IiL())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return lIiI.ILil(this.f7059ill, m6283lLi1LL(), Ilil(), m6278IiL(), m6281iILLL1());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public BoundType m6281iILLL1() {
        return this.f26611LLL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object m6283lLi1LL() {
        return this.f7057L11;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7059ill);
        sb.append(":");
        BoundType boundType = this.f7058LlIl;
        BoundType boundType2 = BoundType.CLOSED;
        sb.append(boundType == boundType2 ? AbstractJsonLexerKt.BEGIN_LIST : '(');
        sb.append(this.f7061 ? this.f7057L11 : "-∞");
        sb.append(AbstractJsonLexerKt.COMMA);
        sb.append(this.f7056IIiI ? this.f7060lliiI1 : "∞");
        sb.append(this.f26611LLL == boundType2 ? AbstractJsonLexerKt.END_LIST : ')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m6284il() {
        return this.f7056IIiI;
    }

    public iIli1(Comparator comparator, boolean z, Object obj, BoundType boundType, boolean z2, Object obj2, BoundType boundType2) {
        boolean z3;
        this.f7059ill = (Comparator) p016IiL.LlLI1.m416llL1ii(comparator);
        this.f7061 = z;
        this.f7056IIiI = z2;
        this.f7057L11 = obj;
        this.f7058LlIl = (BoundType) p016IiL.LlLI1.m416llL1ii(boundType);
        this.f7060lliiI1 = obj2;
        this.f26611LLL = (BoundType) p016IiL.LlLI1.m416llL1ii(boundType2);
        if (z) {
            comparator.compare(AbstractC2033L1l.IL1Iii(obj), AbstractC2033L1l.IL1Iii(obj));
        }
        if (z2) {
            comparator.compare(AbstractC2033L1l.IL1Iii(obj2), AbstractC2033L1l.IL1Iii(obj2));
        }
        if (z && z2) {
            int iCompare = comparator.compare(AbstractC2033L1l.IL1Iii(obj), AbstractC2033L1l.IL1Iii(obj2));
            if (iCompare <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            p016IiL.LlLI1.m414lIiI(z3, "lowerEndpoint (%s) > upperEndpoint (%s)", obj, obj2);
            if (iCompare == 0) {
                BoundType boundType3 = BoundType.OPEN;
                p016IiL.LlLI1.m409IL((boundType == boundType3 && boundType2 == boundType3) ? false : true);
            }
        }
    }

    public boolean I1I(Object obj) {
        if (!m6282lIiI(obj) && !m6279Ll1(obj)) {
            return true;
        }
        return false;
    }

    public iIli1 ILL(iIli1 iili1) {
        int iCompare;
        int iCompare2;
        Object obj;
        int iCompare3;
        BoundType boundType;
        p016IiL.LlLI1.m416llL1ii(iili1);
        p016IiL.LlLI1.m409IL(this.f7059ill.equals(iili1.f7059ill));
        boolean z = this.f7061;
        Object objM6283lLi1LL = m6283lLi1LL();
        BoundType boundTypeIlil = Ilil();
        if (!m6280L11I()) {
            z = iili1.f7061;
            objM6283lLi1LL = iili1.m6283lLi1LL();
            boundTypeIlil = iili1.Ilil();
        } else if (iili1.m6280L11I() && ((iCompare = this.f7059ill.compare(m6283lLi1LL(), iili1.m6283lLi1LL())) < 0 || (iCompare == 0 && iili1.Ilil() == BoundType.OPEN))) {
            objM6283lLi1LL = iili1.m6283lLi1LL();
            boundTypeIlil = iili1.Ilil();
        }
        boolean z2 = z;
        boolean z3 = this.f7056IIiI;
        Object objM6278IiL = m6278IiL();
        BoundType boundTypeM6281iILLL1 = m6281iILLL1();
        if (!m6284il()) {
            z3 = iili1.f7056IIiI;
            objM6278IiL = iili1.m6278IiL();
            boundTypeM6281iILLL1 = iili1.m6281iILLL1();
        } else if (iili1.m6284il() && ((iCompare2 = this.f7059ill.compare(m6278IiL(), iili1.m6278IiL())) > 0 || (iCompare2 == 0 && iili1.m6281iILLL1() == BoundType.OPEN))) {
            objM6278IiL = iili1.m6278IiL();
            boundTypeM6281iILLL1 = iili1.m6281iILLL1();
        }
        boolean z4 = z3;
        Object obj2 = objM6278IiL;
        if (z2 && z4 && ((iCompare3 = this.f7059ill.compare(objM6283lLi1LL, obj2)) > 0 || (iCompare3 == 0 && boundTypeIlil == (boundType = BoundType.OPEN) && boundTypeM6281iILLL1 == boundType))) {
            boundTypeIlil = BoundType.OPEN;
            boundTypeM6281iILLL1 = BoundType.CLOSED;
            obj = obj2;
        } else {
            obj = objM6283lLi1LL;
        }
        return new iIli1(this.f7059ill, z2, obj, boundTypeIlil, z4, obj2, boundTypeM6281iILLL1);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m6279Ll1(Object obj) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!m6284il()) {
            return false;
        }
        int iCompare = this.f7059ill.compare(obj, AbstractC2033L1l.IL1Iii(m6278IiL()));
        if (iCompare > 0) {
            z = true;
        } else {
            z = false;
        }
        if (iCompare == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (m6281iILLL1() == BoundType.OPEN) {
            z3 = true;
        }
        return (z2 & z3) | z;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m6282lIiI(Object obj) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!m6280L11I()) {
            return false;
        }
        int iCompare = this.f7059ill.compare(obj, AbstractC2033L1l.IL1Iii(m6283lLi1LL()));
        if (iCompare < 0) {
            z = true;
        } else {
            z = false;
        }
        if (iCompare == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (Ilil() == BoundType.OPEN) {
            z3 = true;
        }
        return (z2 & z3) | z;
    }
}
