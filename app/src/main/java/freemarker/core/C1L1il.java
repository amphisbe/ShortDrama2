package freemarker.core;

import freemarker.template.IiL;
import freemarker.template.InterfaceC1031;
import freemarker.template.TemplateException;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.丨1L1il, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C1L1il extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii111i f14898ILLIi;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public volatile transient SoftReference f29692iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Map f14899li11;

    @Override // freemarker.core.LLil1iI
    public boolean li() {
        return true;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws TemplateException, IOException {
        Map map;
        InterfaceC1031 interfaceC1031LlIl = environment.llIl(this.f14898ILLIi);
        if (interfaceC1031LlIl == null) {
            throw new UnexpectedTypeException(this.f14898ILLIi, this.f14898ILLIi.m9833i11LL(environment), "transform", new Class[]{InterfaceC1031.class}, environment);
        }
        Map map2 = this.f14899li11;
        if (map2 == null || map2.isEmpty()) {
            map = IiL.f15079ill;
        } else {
            map = new HashMap();
            for (Map.Entry entry : this.f14899li11.entrySet()) {
                map.put((String) entry.getKey(), ((ii111i) entry.getValue()).m9833i11LL(environment));
            }
        }
        environment.ilIlIiI(m9523iIl1il(), interfaceC1031LlIl, map);
        return null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14905IIi;
        }
        int i2 = i - 1;
        if (i2 < this.f14899li11.size() * 2) {
            return i2 % 2 == 0 ? C3310ILlLl.f29699LL1IL : C3310ILlLl.f14908L111;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#transform";
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public final List m9803iliiL() {
        List list;
        SoftReference softReference = this.f29692iIilII1;
        if (softReference != null && (list = (List) softReference.get()) != null) {
            return list;
        }
        List listILil = I1LI11.ILil(this.f14899li11);
        this.f29692iIilII1 = new SoftReference(listILil);
        return listILil;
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
        sb.append(this.f14898ILLIi);
        if (this.f14899li11 != null) {
            for (Map.Entry entry : m9803iliiL()) {
                sb.append(' ');
                sb.append(entry.getKey());
                sb.append('=');
                AbstractC3317LI.IL1Iii(sb, (ii111i) entry.getValue());
            }
        }
        if (z) {
            sb.append(">");
            sb.append(LiL1());
            sb.append("</");
            sb.append(mo9439L1l());
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        Map map = this.f14899li11;
        return (map != null ? map.size() * 2 : 0) + 1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        int i2;
        if (i == 0) {
            return this.f14898ILLIi;
        }
        Map map = this.f14899li11;
        if (map == null || i - 1 >= map.size() * 2) {
            throw new IndexOutOfBoundsException();
        }
        Map.Entry entry = (Map.Entry) m9803iliiL().get(i2 / 2);
        return i2 % 2 == 0 ? entry.getKey() : entry.getValue();
    }

    public C1L1il(ii111i ii111iVar, Map map, C3330lilli c3330lilli) {
        this.f14898ILLIi = ii111iVar;
        this.f14899li11 = map;
        m9535ili(c3330lilli);
    }
}
