package freemarker.core;

import com.safedk.android.analytics.brandsafety.m;
import freemarker.core.ii111i;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.SimpleSequence;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: freemarker.core.i丨iIiiL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class iiIiiL extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ArrayList f29634LLL;

    public InterfaceC3345ill lI1I1(Environment environment) throws _MiscTemplateException {
        InterfaceC3345ill interfaceC3345ill = (InterfaceC3345ill) m9833i11LL(environment);
        SimpleSequence simpleSequence = new SimpleSequence(interfaceC3345ill.size());
        for (int i = 0; i < this.f29634LLL.size(); i++) {
            Object obj = this.f29634LLL.get(i);
            if (obj instanceof LLLlI11) {
                LLLlI11 lLLlI11 = (LLLlI11) obj;
                String asString = lLLlI11.getAsString();
                try {
                    simpleSequence.add(environment.m9373L(asString, null));
                } catch (IOException e) {
                    throw new _MiscTemplateException(lLLlI11, "Couldn't import library ", new IllIli1(asString), ": ", new Li(e));
                }
            } else {
                simpleSequence.add(interfaceC3345ill.get(i));
            }
        }
        return simpleSequence;
    }

    private void LIlLi(int i) {
        ArrayList arrayList = this.f29634LLL;
        if (arrayList == null || i >= arrayList.size()) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws InvalidReferenceException {
        SimpleSequence simpleSequence = new SimpleSequence(this.f29634LLL.size());
        for (ii111i ii111iVar : this.f29634LLL) {
            L111 l111M9833i11LL = ii111iVar.m9833i11LL(environment);
            if (environment == null || !environment.lI1I1()) {
                ii111iVar.lL(l111M9833i11LL, environment);
            }
            simpleSequence.add(l111M9833i11LL);
        }
        return simpleSequence;
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 != null) {
            return true;
        }
        for (int i = 0; i < this.f29634LLL.size(); i++) {
            if (!((ii111i) this.f29634LLL.get(i)).ILI1Ll()) {
                return false;
            }
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        StringBuilder sb = new StringBuilder("[");
        int size = this.f29634LLL.size();
        for (int i = 0; i < size; i++) {
            sb.append(((ii111i) this.f29634LLL.get(i)).mo9438L111());
            if (i != size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return m.af;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        ArrayList arrayList = (ArrayList) this.f29634LLL.clone();
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            listIterator.set(((ii111i) listIterator.next()).I1IILIIL(str, ii111iVar, iL1Iii));
        }
        return new iiIiiL(arrayList);
    }

    public List li(Environment environment) {
        int size = this.f29634LLL.size();
        if (size == 0) {
            return Collections.EMPTY_LIST;
        }
        if (size == 1) {
            return Collections.singletonList(((ii111i) this.f29634LLL.get(0)).m9833i11LL(environment));
        }
        ArrayList arrayList = new ArrayList(this.f29634LLL.size());
        ListIterator listIterator = this.f29634LLL.listIterator();
        while (listIterator.hasNext()) {
            arrayList.add(((ii111i) listIterator.next()).m9833i11LL(environment));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public List m9768IillIi(Environment environment) {
        int size = this.f29634LLL.size();
        if (size == 0) {
            return Collections.EMPTY_LIST;
        }
        if (size == 1) {
            return Collections.singletonList(((ii111i) this.f29634LLL.get(0)).mo9769iIl1il(environment));
        }
        ArrayList arrayList = new ArrayList(this.f29634LLL.size());
        ListIterator listIterator = this.f29634LLL.listIterator();
        while (listIterator.hasNext()) {
            arrayList.add(((ii111i) listIterator.next()).mo9769iIl1il(environment));
        }
        return arrayList;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        ArrayList arrayList = this.f29634LLL;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public iiIiiL(ArrayList arrayList) {
        this.f29634LLL = arrayList;
        arrayList.trimToSize();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        LIlLi(i);
        return C3310ILlLl.f14920lLi1LL;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        LIlLi(i);
        return this.f29634LLL.get(i);
    }
}
