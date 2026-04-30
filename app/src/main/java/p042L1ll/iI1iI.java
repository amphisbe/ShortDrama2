package p042L1ll;

import freemarker.core.CollectionAndSequence;
import freemarker.template.C1;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.LL1IL;
import freemarker.template.LlIl;
import freemarker.template.SimpleSequence;
import freemarker.template.iIi1;
import freemarker.template.l1IIi1;
import freemarker.template.lIiI;
import java.util.List;
import java.util.Map;
import p082LlllL.I1I;
import p082LlllL.ILil;

/* JADX INFO: renamed from: L1丨ll.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iI1iI extends LlIl implements C1, LL1IL, freemarker.template.IL1Iii, I1I, l1IIi1 {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final ILil f1174 = new IL1Iii();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Map f1175ill;

    /* JADX INFO: renamed from: L1丨ll.iI1i丨I$IL1Iii */
    public static class IL1Iii implements ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new iI1iI((Map) obj, (iILLL1) interfaceC3344ILl);
        }
    }

    @Override // freemarker.template.l
    public L111 get(String str) {
        Object obj = this.f1175ill.get(str);
        if (obj == null) {
            if (str.length() == 1) {
                Character chValueOf = Character.valueOf(str.charAt(0));
                Object obj2 = this.f1175ill.get(chValueOf);
                if (obj2 == null && !this.f1175ill.containsKey(str) && !this.f1175ill.containsKey(chValueOf)) {
                    return null;
                }
                obj = obj2;
            } else if (!this.f1175ill.containsKey(str)) {
                return null;
            }
        }
        return wrap(obj);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return this.f1175ill;
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.f1175ill;
    }

    @Override // freemarker.template.l
    public boolean isEmpty() {
        return this.f1175ill.isEmpty();
    }

    @Override // freemarker.template.C1
    public C1.ILil keyValuePairIterator() {
        return new lIiI(this.f1175ill, getObjectWrapper());
    }

    @Override // freemarker.template.LlLLL
    public iIi1 keys() {
        return new CollectionAndSequence(new SimpleSequence(this.f1175ill.keySet(), getObjectWrapper()));
    }

    @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return this.f1175ill.size();
    }

    @Override // freemarker.template.LlLLL
    public iIi1 values() {
        return new CollectionAndSequence(new SimpleSequence(this.f1175ill.values(), getObjectWrapper()));
    }

    public iI1iI(Map map, iILLL1 iilll1) {
        super(iilll1);
        this.f1175ill = map;
    }

    @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) {
        Object objI1I = ((iILLL1) getObjectWrapper()).I1I((L111) list.get(0));
        Object obj = this.f1175ill.get(objI1I);
        if (obj == null && !this.f1175ill.containsKey(objI1I)) {
            return null;
        }
        return wrap(obj);
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() {
        return ((li1.l1IIi1) getObjectWrapper()).IL1Iii(this.f1175ill);
    }
}
