package freemarker.template;

import freemarker.core.IllIli1;
import freemarker.core._TemplateModelException;
import freemarker.template.C1;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.SortedMap;
import li1.InterfaceC1093;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class DefaultMapAdapter extends LlIl implements C1, IL1Iii, p082LlllL.I1I, l1IIi1, Serializable {
    private final Map map;

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        try {
            Object obj = this.map.get(str);
            if (obj == null) {
                if (str.length() != 1 || (this.map instanceof SortedMap)) {
                    L111 l111Wrap = wrap(null);
                    if (l111Wrap == null || !this.map.containsKey(str)) {
                        return null;
                    }
                    return l111Wrap;
                }
                Character chValueOf = Character.valueOf(str.charAt(0));
                try {
                    Object obj2 = this.map.get(chValueOf);
                    if (obj2 == null) {
                        L111 l111Wrap2 = wrap(null);
                        if (l111Wrap2 != null) {
                            if (!this.map.containsKey(str)) {
                                if (!this.map.containsKey(chValueOf)) {
                                }
                            }
                            return l111Wrap2;
                        }
                        return null;
                    }
                    obj = obj2;
                } catch (ClassCastException e) {
                    throw new _TemplateModelException(e, "Class casting exception while getting Map entry with Character key ", new IllIli1(chValueOf));
                } catch (NullPointerException e2) {
                    throw new _TemplateModelException(e2, "NullPointerException while getting Map entry with Character key ", new IllIli1(chValueOf));
                }
            }
            return wrap(obj);
        } catch (ClassCastException e3) {
            throw new _TemplateModelException(e3, "ClassCastException while getting Map entry with String key ", new IllIli1(str));
        } catch (NullPointerException e4) {
            throw new _TemplateModelException(e4, "NullPointerException while getting Map entry with String key ", new IllIli1(str));
        }
    }

    public static DefaultMapAdapter adapt(Map map, InterfaceC1093 interfaceC1093) {
        return new DefaultMapAdapter(map, interfaceC1093);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return this.map;
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.map;
    }

    @Override // freemarker.template.l
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // freemarker.template.C1
    public C1.ILil keyValuePairIterator() {
        return new lIiI(this.map, getObjectWrapper());
    }

    @Override // freemarker.template.LlLLL
    public iIi1 keys() {
        return new SimpleCollection((Collection) this.map.keySet(), getObjectWrapper());
    }

    @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return this.map.size();
    }

    @Override // freemarker.template.LlLLL
    public iIi1 values() {
        return new SimpleCollection(this.map.values(), getObjectWrapper());
    }

    private DefaultMapAdapter(Map map, InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.map = map;
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() throws TemplateModelException {
        return ((InterfaceC1093) getObjectWrapper()).IL1Iii(this.map);
    }
}
