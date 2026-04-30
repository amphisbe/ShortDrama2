package freemarker.core;

import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.m;
import freemarker.core.Environment;
import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iILLL1 extends LLil1iI {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final Number f14728LIl = 1;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final int f14729ILLIi;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ii111i f29577i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final int f29578iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ii111i f14730ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String f14731li11;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public static String m9566iliiL(int i) {
        return i == 2 ? "#local" : i == 3 ? "#global" : i == 1 ? "#assign" : "#{unknown_assignment_type}";
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public static String m9567i(int i) {
        if (i == 1) {
            return "template namespace";
        }
        if (i == 2) {
            return "local scope";
        }
        if (i == 3) {
            return "global scope";
        }
        throw new AssertionError("Unsupported scope: " + i);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 5;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws C3283iI1II, InvalidReferenceException, TemplateModelException, NonNumericalException {
        Environment.Namespace namespaceM9360IiL;
        Environment environment2;
        L111 l111LI1I1;
        ii111i ii111iVar = this.f14730ili11;
        if (ii111iVar == null) {
            int i = this.f14729ILLIi;
            if (i == 1) {
                namespaceM9360IiL = environment.m9360IiL();
            } else if (i == 2) {
                namespaceM9360IiL = null;
            } else {
                if (i != 3) {
                    throw new BugException("Unexpected scope type: " + this.f14729ILLIi);
                }
                namespaceM9360IiL = environment.LLlIiil();
            }
        } else {
            L111 l111M9833i11LL = ii111iVar.m9833i11LL(environment);
            try {
                namespaceM9360IiL = (Environment.Namespace) l111M9833i11LL;
                if (namespaceM9360IiL == null) {
                    throw InvalidReferenceException.getInstance(this.f14730ili11, environment);
                }
            } catch (ClassCastException unused) {
                throw new C3283iI1II(this.f14730ili11, l111M9833i11LL, environment);
            }
        }
        if (this.f29578iIilII1 == 65536) {
            l111LI1I1 = this.f29577i1.m9833i11LL(environment);
            if (l111LI1I1 == null) {
                if (!environment.lI1I1()) {
                    throw InvalidReferenceException.getInstance(this.f29577i1, environment);
                }
                l111LI1I1 = LIll.f15081il;
            }
            environment2 = environment;
        } else {
            L111 l111M94041 = namespaceM9360IiL == null ? environment.m94041(this.f14731li11) : namespaceM9360IiL.get(this.f14731li11);
            if (this.f29578iIilII1 == 65537) {
                if (l111M94041 == null) {
                    if (!environment.lI1I1()) {
                        throw InvalidReferenceException.getInstance(this.f14729ILLIi, this.f14731li11, IIi1II(), environment);
                    }
                    l111M94041 = LIll.f15081il;
                }
                L111 l111 = l111M94041;
                L111 l111M9833i11LL2 = this.f29577i1.m9833i11LL(environment);
                if (l111M9833i11LL2 == null) {
                    if (!environment.lI1I1()) {
                        throw InvalidReferenceException.getInstance(this.f29577i1, environment);
                    }
                    l111M9833i11LL2 = LIll.f15081il;
                }
                environment2 = environment;
                l111LI1I1 = ILil.LIlLi(environment, this.f14730ili11, null, l111, this.f29577i1, l111M9833i11LL2);
            } else {
                environment2 = environment;
                if (!(l111M94041 instanceof IIi)) {
                    if (l111M94041 == null) {
                        throw InvalidReferenceException.getInstance(this.f14729ILLIi, this.f14731li11, IIi1II(), environment2);
                    }
                    throw new NonNumericalException(this.f14731li11, l111M94041, (String[]) null, environment2);
                }
                Number numberLlLI1 = ililL1L1.LlLI1((IIi) l111M94041, null);
                int i2 = this.f29578iIilII1;
                l111LI1I1 = i2 == 65538 ? ILil.lI1I1(environment2, m9529l(), numberLlLI1, f14728LIl) : i2 == 65539 ? lLi1LL.LIlLi(environment2, m9529l(), numberLlLI1, 0, f14728LIl) : lLi1LL.LIlLi(environment2, this, numberLlLI1, this.f29578iIilII1, this.f29577i1.m98311(environment2));
            }
        }
        if (namespaceM9360IiL == null) {
            environment2.m9387li1(this.f14731li11, l111LI1I1);
        } else {
            namespaceM9360IiL.put(this.f14731li11, l111LI1I1);
        }
        return null;
    }

    public final String IIi1II() {
        int i = this.f29578iIilII1;
        if (i == 65536) {
            return m.ae;
        }
        if (i == 65537) {
            return "+=";
        }
        if (i == 65538) {
            return "++";
        }
        if (i == 65539) {
            return "--";
        }
        return lLi1LL.lI1I1(this.f29578iIilII1) + m.ae;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14907IiL;
        }
        if (i == 1) {
            return C3310ILlLl.f14912L11I;
        }
        if (i == 2) {
            return C3310ILlLl.f14922il;
        }
        if (i == 3) {
            return C3310ILlLl.f29696ILL;
        }
        if (i == 4) {
            return C3310ILlLl.f14910Ll1;
        }
        throw new IndexOutOfBoundsException();
    }

    public void L1li1(ii111i ii111iVar) {
        if (this.f14729ILLIi != 1 && ii111iVar != null) {
            throw new BugException();
        }
        this.f14730ili11 = ii111iVar;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return m9566iliiL(this.f14729ILLIi);
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        String strMo9439L1l = m9529l() instanceof C3249IiL ? null : mo9439L1l();
        if (strMo9439L1l != null) {
            if (z) {
                sb.append("<");
            }
            sb.append(strMo9439L1l);
            sb.append(' ');
        }
        sb.append(IILLi.m9474lLi1LL(this.f14731li11));
        if (this.f29577i1 != null) {
            sb.append(' ');
        }
        sb.append(IIi1II());
        if (this.f29577i1 != null) {
            sb.append(' ');
            sb.append(this.f29577i1.mo9438L111());
        }
        if (strMo9439L1l != null) {
            if (this.f14730ili11 != null) {
                sb.append(" in ");
                sb.append(this.f14730ili11.mo9438L111());
            }
            if (z) {
                sb.append(">");
            }
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14731li11;
        }
        if (i == 1) {
            return IIi1II();
        }
        if (i == 2) {
            return this.f29577i1;
        }
        if (i == 3) {
            return Integer.valueOf(this.f14729ILLIi);
        }
        if (i == 4) {
            return this.f14730ili11;
        }
        throw new IndexOutOfBoundsException();
    }

    public iILLL1(String str, int i, ii111i ii111iVar, int i2) {
        this.f14729ILLIi = i2;
        this.f14731li11 = str;
        if (i == 105) {
            this.f29578iIilII1 = 65536;
        } else {
            switch (i) {
                case 108:
                    this.f29578iIilII1 = NativeProtocol.MESSAGE_GET_ACCESS_TOKEN_REPLY;
                    break;
                case 109:
                    this.f29578iIilII1 = 0;
                    break;
                case 110:
                    this.f29578iIilII1 = 1;
                    break;
                case 111:
                    this.f29578iIilII1 = 2;
                    break;
                case 112:
                    this.f29578iIilII1 = 3;
                    break;
                case 113:
                    this.f29578iIilII1 = NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST;
                    break;
                case 114:
                    this.f29578iIilII1 = NativeProtocol.MESSAGE_GET_PROTOCOL_VERSIONS_REPLY;
                    break;
                default:
                    throw new BugException();
            }
        }
        this.f29577i1 = ii111iVar;
    }
}
