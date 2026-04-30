package p042L1ll;

import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.LL1IL;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p082LlllL.ILil;

/* JADX INFO: renamed from: L1丨ll.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LlLLL extends i1 implements LL1IL {

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ILil f1173iI1iI = new IL1Iii();

    /* JADX INFO: renamed from: L1丨ll.L丨lLLL$IL1Iii */
    public static class IL1Iii implements ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new LlLLL((Map) obj, (iILLL1) interfaceC3344ILl);
        }
    }

    @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) {
        return m1712ILl(((Map) this.f1142ill).get(m1713Ll1((L111) list.get(0))));
    }

    @Override // p042L1ll.IL, freemarker.template.l
    public boolean isEmpty() {
        return ((Map) this.f1142ill).isEmpty() && super.isEmpty();
    }

    @Override // p042L1ll.IL
    /* JADX INFO: renamed from: l丨Li1LL */
    public L111 mo1694lLi1LL(Map map, Class cls, String str) {
        Map map2 = (Map) this.f1142ill;
        Object obj = map2.get(str);
        if (obj == null) {
            if (str.length() == 1) {
                Character chValueOf = Character.valueOf(str.charAt(0));
                Object obj2 = map2.get(chValueOf);
                if (obj2 == null && !map2.containsKey(str) && !map2.containsKey(chValueOf)) {
                    return IL.f1138IIiI;
                }
                obj = obj2;
            } else if (!map2.containsKey(str)) {
                return IL.f1138IIiI;
            }
        }
        return m1712ILl(obj);
    }

    public LlLLL(Map map, iILLL1 iilll1) {
        super(map, iilll1);
    }

    @Override // p042L1ll.IL
    /* JADX INFO: renamed from: I丨iL */
    public Set mo1692IiL() {
        Set setMo1692IiL = super.mo1692IiL();
        setMo1692IiL.addAll(((Map) this.f1142ill).keySet());
        return setMo1692IiL;
    }

    @Override // p042L1ll.IL, freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return mo1692IiL().size();
    }
}
