package freemarker.core;

import freemarker.template.C1;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.丨L1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class C3314L1 extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ii111i f14932ILLIi;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final boolean f29709i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final String f29710iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final boolean f14933ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String f14934li11;

    /* JADX INFO: renamed from: freemarker.core.丨L1$IL1Iii */
    public class IL1Iii implements LiiLIiIL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public L111 f29711I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f29712IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final L111 f29713ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f29714ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f29715Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public L111 f14935IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public String f14936IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public String f14938L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public Collection f14939iILLL1 = null;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f14940lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public String f14941il;

        public final boolean Ilil(Environment environment, LLil1iI[] lLil1iIArr) throws TemplateModelException, NonSequenceOrCollectionException {
            L111 l111 = this.f29713ILL;
            if (l111 instanceof freemarker.template.iIi1) {
                freemarker.template.iIi1 iii1 = (freemarker.template.iIi1) l111;
                Object obj = this.f29712IL1Iii;
                InterfaceC1030 it = obj == null ? iii1.iterator() : (InterfaceC1030) obj;
                boolean zHasNext = it.hasNext();
                if (zHasNext) {
                    if (this.f14936IiL != null) {
                        while (true) {
                            this.f29711I1I = it.next();
                            this.f29714ILil = it.hasNext();
                            try {
                                this.f14938L11I = this.f14936IiL;
                                environment.m9382iL(lLil1iIArr);
                            } catch (lIlii e) {
                                if (e == lIlii.f14841ill) {
                                    break;
                                }
                                this.f29712IL1Iii = null;
                                return zHasNext;
                            } finally {
                            }
                            this.f29715Ilil++;
                            if (!this.f29714ILil) {
                                break;
                            }
                        }
                        this.f29712IL1Iii = null;
                    } else {
                        this.f29712IL1Iii = it;
                        environment.m9382iL(lLil1iIArr);
                    }
                }
                return zHasNext;
            }
            if (!(l111 instanceof InterfaceC3345ill)) {
                if (!environment.lI1I1()) {
                    L111 l1112 = this.f29713ILL;
                    if (!(l1112 instanceof LlLLL) || NonSequenceOrCollectionException.isWrappedIterable(l1112)) {
                        throw new NonSequenceOrCollectionException(C3314L1.this.f14932ILLIi, this.f29713ILL, environment);
                    }
                    throw new NonSequenceOrCollectionException(environment, new C3305ll("The value you try to list is ", new iL1II(new C3275iilIl(this.f29713ILL)), ", thus you must specify two loop variables after the \"as\"; one for the key, and another for the value, like ", "<#... as k, v>", ")."));
                }
                String str = this.f14936IiL;
                if (str != null) {
                    this.f29711I1I = this.f29713ILL;
                    this.f29714ILil = false;
                }
                try {
                    this.f14938L11I = str;
                    environment.m9382iL(lLil1iIArr);
                } catch (lIlii unused) {
                } catch (Throwable th) {
                    throw th;
                }
                return true;
            }
            InterfaceC3345ill interfaceC3345ill = (InterfaceC3345ill) l111;
            int size = interfaceC3345ill.size();
            boolean z = size != 0;
            if (z) {
                if (this.f14936IiL != null) {
                    this.f29715Ilil = 0;
                    while (true) {
                        int i = this.f29715Ilil;
                        if (i >= size) {
                            break;
                        }
                        this.f29711I1I = interfaceC3345ill.get(i);
                        this.f29714ILil = size > this.f29715Ilil + 1;
                        try {
                            this.f14938L11I = this.f14936IiL;
                            environment.m9382iL(lLil1iIArr);
                        } catch (lIlii e2) {
                            if (e2 == lIlii.f14841ill) {
                                return z;
                            }
                        } finally {
                        }
                        this.f29715Ilil++;
                    }
                } else {
                    environment.m9382iL(lLil1iIArr);
                }
            }
            return z;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final boolean m9812lLi1LL(Environment environment, LLil1iI[] lLil1iIArr) throws NonExtendedHashException, TemplateModelException, NonSequenceOrCollectionException {
            L111 l111 = this.f29713ILL;
            if (!(l111 instanceof LlLLL)) {
                if ((l111 instanceof freemarker.template.iIi1) || (l111 instanceof InterfaceC3345ill)) {
                    throw new NonSequenceOrCollectionException(environment, new C3305ll("The value you try to list is ", new iL1II(new C3275iilIl(this.f29713ILL)), ", thus you must specify only one loop variable after the \"as\" (there's no separate key and value)."));
                }
                throw new NonExtendedHashException(C3314L1.this.f14932ILLIi, this.f29713ILL, environment);
            }
            LlLLL llLLL = (LlLLL) l111;
            if (!(llLLL instanceof C1)) {
                InterfaceC1030 it = llLLL.keys().iterator();
                boolean zHasNext = it.hasNext();
                if (zHasNext) {
                    if (this.f14936IiL != null) {
                        while (true) {
                            L111 next = it.next();
                            this.f29711I1I = next;
                            if (!(next instanceof LIll)) {
                                throw AbstractC3317LI.LlLI1(next, (LlLLL) this.f29713ILL);
                            }
                            this.f14935IL = llLLL.get(((LIll) next).getAsString());
                            this.f29714ILil = it.hasNext();
                            try {
                                this.f14938L11I = this.f14936IiL;
                                environment.m9382iL(lLil1iIArr);
                            } catch (lIlii e) {
                                if (e == lIlii.f14841ill) {
                                    break;
                                }
                                return zHasNext;
                            } finally {
                            }
                            this.f29715Ilil++;
                            if (!this.f29714ILil) {
                                break;
                            }
                        }
                    } else {
                        environment.m9382iL(lLil1iIArr);
                    }
                }
                return zHasNext;
            }
            Object obj = this.f29712IL1Iii;
            C1.ILil iLilKeyValuePairIterator = obj == null ? ((C1) llLLL).keyValuePairIterator() : (C1.ILil) obj;
            boolean zHasNext2 = iLilKeyValuePairIterator.hasNext();
            if (!zHasNext2) {
                return zHasNext2;
            }
            if (this.f14936IiL == null) {
                this.f29712IL1Iii = iLilKeyValuePairIterator;
                environment.m9382iL(lLil1iIArr);
                return zHasNext2;
            }
            while (true) {
                C1.IL1Iii next2 = iLilKeyValuePairIterator.next();
                this.f29711I1I = next2.getKey();
                this.f14935IL = next2.getValue();
                this.f29714ILil = iLilKeyValuePairIterator.hasNext();
                try {
                    this.f14938L11I = this.f14936IiL;
                    environment.m9382iL(lLil1iIArr);
                } catch (lIlii e2) {
                    if (e2 == lIlii.f14841ill) {
                        break;
                    }
                    this.f29712IL1Iii = null;
                    return zHasNext2;
                } finally {
                }
                this.f29715Ilil++;
                if (!this.f29714ILil) {
                    break;
                }
            }
            this.f29712IL1Iii = null;
            return zHasNext2;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public void m9813il(Environment environment, LLil1iI[] lLil1iIArr, String str, String str2) {
            try {
                if (this.f14940lLi1LL) {
                    throw new _MiscTemplateException(environment, "The #items directive was already entered earlier for this listing.");
                }
                this.f14940lLi1LL = true;
                this.f14936IiL = str;
                this.f14941il = str2;
                m9808IL(environment, lLil1iIArr);
            } finally {
                this.f14936IiL = null;
                this.f14941il = null;
            }
        }

        public IL1Iii(L111 l111, String str, String str2) {
            this.f29713ILL = l111;
            this.f14936IiL = str;
            this.f14941il = str2;
        }

        public boolean I1I(Environment environment) {
            return m9808IL(environment, C3314L1.this.m9523iIl1il());
        }

        @Override // freemarker.core.LiiLIiIL
        public Collection IL1Iii() {
            String str = this.f14938L11I;
            if (str == null) {
                return Collections.EMPTY_LIST;
            }
            if (this.f14939iILLL1 == null) {
                ArrayList arrayList = new ArrayList(3);
                this.f14939iILLL1 = arrayList;
                arrayList.add(str);
                this.f14939iILLL1.add(str + "_index");
                this.f14939iILLL1.add(str + "_has_next");
            }
            return this.f14939iILLL1;
        }

        @Override // freemarker.core.LiiLIiIL
        public L111 ILil(String str) {
            String str2 = this.f14938L11I;
            if (str2 == null) {
                return null;
            }
            if (str.startsWith(str2)) {
                int length = str.length() - str2.length();
                if (length == 0) {
                    L111 l111 = this.f29711I1I;
                    if (l111 != null) {
                        return l111;
                    }
                    if (C3314L1.this.m9610iI1iI().IliI().lILIlI()) {
                        return null;
                    }
                    return I1IlL.f14900ill;
                }
                if (length != 6) {
                    if (length == 9 && str.endsWith("_has_next")) {
                        return this.f29714ILil ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL;
                    }
                } else if (str.endsWith("_index")) {
                    return new SimpleNumber(this.f29715Ilil);
                }
            }
            if (!str.equals(this.f14941il)) {
                return null;
            }
            L111 l1112 = this.f14935IL;
            if (l1112 != null) {
                return l1112;
            }
            if (C3314L1.this.m9610iI1iI().IliI().lILIlI()) {
                return null;
            }
            return I1IlL.f14900ill;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean m9808IL(Environment environment, LLil1iI[] lLil1iIArr) {
            return !C3314L1.this.f29709i1 ? Ilil(environment, lLil1iIArr) : m9812lLi1LL(environment, lLil1iIArr);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public boolean m9809IiL() {
            return this.f29714ILil;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean m9810L11I(String str) {
            String str2 = this.f14938L11I;
            if (str2 == null) {
                return false;
            }
            return str.equals(str2) || str.equals(this.f14941il);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int m9811iILLL1() {
            return this.f29715Ilil;
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29703iIlLiL;
        }
        if (i == 1) {
            if (this.f14934li11 != null) {
                return C3310ILlLl.f29694I11li1;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 2) {
            throw new IndexOutOfBoundsException();
        }
        if (this.f29710iIilII1 != null) {
            return C3310ILlLl.f29694I11li1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return this.f14933ili11 ? "#foreach" : "#list";
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public boolean m9807iliiL(Environment environment) throws InvalidReferenceException {
        L111 l111M9833i11LL = this.f14932ILLIi.m9833i11LL(environment);
        if (l111M9833i11LL == null) {
            if (environment.lI1I1()) {
                l111M9833i11LL = li1.llliI.f17021L11I;
            } else {
                this.f14932ILLIi.lL(null, environment);
            }
        }
        return environment.m9401lILiL(new IL1Iii(l111M9833i11LL, this.f14934li11, this.f29710iIilII1));
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        sb.append(' ');
        if (this.f14933ili11) {
            sb.append(IILLi.Ilil(this.f14934li11));
            sb.append(" in ");
            sb.append(this.f14932ILLIi.mo9438L111());
        } else {
            sb.append(this.f14932ILLIi.mo9438L111());
            if (this.f14934li11 != null) {
                sb.append(" as ");
                sb.append(IILLi.Ilil(this.f14934li11));
                if (this.f29710iIilII1 != null) {
                    sb.append(", ");
                    sb.append(IILLi.Ilil(this.f29710iIilII1));
                }
            }
        }
        if (z) {
            sb.append(">");
            sb.append(LiL1());
            if (!(m9529l() instanceof III)) {
                sb.append("</");
                sb.append(mo9439L1l());
                sb.append(Typography.greater);
            }
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return (this.f14934li11 != null ? 1 : 0) + 1 + (this.f29710iIilII1 != null ? 1 : 0);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14932ILLIi;
        }
        if (i == 1) {
            String str = this.f14934li11;
            if (str != null) {
                return str;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 2) {
            throw new IndexOutOfBoundsException();
        }
        String str2 = this.f29710iIilII1;
        if (str2 != null) {
            return str2;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3314L1(ii111i ii111iVar, String str, String str2, C3330lilli c3330lilli, boolean z, boolean z2) {
        this.f14932ILLIi = ii111iVar;
        this.f14934li11 = str;
        this.f29710iIilII1 = str2;
        m9535ili(c3330lilli);
        this.f29709i1 = z;
        this.f14933ili11 = z2;
        ii111iVar.mo9434lIIiIlL();
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws InvalidReferenceException {
        m9807iliiL(environment);
        return null;
    }
}
