package freemarker.template;

import freemarker.template.C1;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: freemarker.template.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lIiI implements C1.ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Iterator f29807IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final InterfaceC3344ILl f29808ILil;

    /* JADX INFO: renamed from: freemarker.template.lIi丨I$IL1Iii */
    public class IL1Iii implements C1.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Map.Entry f29809IL1Iii;

        public IL1Iii(Map.Entry entry) {
            this.f29809IL1Iii = entry;
        }

        @Override // freemarker.template.C1.IL1Iii
        public L111 getKey() {
            return lIiI.this.ILil(this.f29809IL1Iii.getKey());
        }

        @Override // freemarker.template.C1.IL1Iii
        public L111 getValue() {
            return lIiI.this.ILil(this.f29809IL1Iii.getValue());
        }
    }

    public final L111 ILil(Object obj) {
        return obj instanceof L111 ? (L111) obj : this.f29808ILil.ILil(obj);
    }

    @Override // freemarker.template.C1.ILil
    public boolean hasNext() {
        return this.f29807IL1Iii.hasNext();
    }

    @Override // freemarker.template.C1.ILil
    public C1.IL1Iii next() {
        return new IL1Iii((Map.Entry) this.f29807IL1Iii.next());
    }

    public lIiI(Map map, InterfaceC3344ILl interfaceC3344ILl) {
        this.f29807IL1Iii = map.entrySet().iterator();
        this.f29808ILil = interfaceC3344ILl;
    }
}
