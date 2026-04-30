package li1;

import freemarker.core.AbstractC3317LI;
import freemarker.template.C1;
import freemarker.template.InterfaceC1030;
import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: li1.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class LIll {

    /* JADX INFO: renamed from: li1.LI丨丨l丨l$ILil */
    public static class ILil implements C1.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final LlLLL f31184IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final InterfaceC1030 f31185ILil;

        /* JADX INFO: renamed from: li1.LI丨丨l丨l$ILil$IL1Iii */
        public class IL1Iii implements C1.IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ L111 f31186IL1Iii;

            public IL1Iii(L111 l111) {
                this.f31186IL1Iii = l111;
            }

            @Override // freemarker.template.C1.IL1Iii
            public L111 getKey() {
                return this.f31186IL1Iii;
            }

            @Override // freemarker.template.C1.IL1Iii
            public L111 getValue() {
                return ILil.this.f31184IL1Iii.get(((freemarker.template.LIll) this.f31186IL1Iii).getAsString());
            }
        }

        public ILil(LlLLL llLLL) {
            this.f31184IL1Iii = llLLL;
            this.f31185ILil = llLLL.keys().iterator();
        }

        @Override // freemarker.template.C1.ILil
        public boolean hasNext() {
            return this.f31185ILil.hasNext();
        }

        @Override // freemarker.template.C1.ILil
        public C1.IL1Iii next() throws TemplateModelException {
            L111 next = this.f31185ILil.next();
            if (next instanceof freemarker.template.LIll) {
                return new IL1Iii(next);
            }
            throw AbstractC3317LI.LlLI1(next, this.f31184IL1Iii);
        }
    }

    public static final C1.ILil IL1Iii(LlLLL llLLL) {
        return llLLL instanceof C1 ? ((C1) llLLL).keyValuePairIterator() : new ILil(llLLL);
    }
}
