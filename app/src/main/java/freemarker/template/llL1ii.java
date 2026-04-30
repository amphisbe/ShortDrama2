package freemarker.template;

/* JADX INFO: renamed from: freemarker.template.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class llL1ii extends IL {

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static final llL1ii f15115l1IIi1 = new llL1ii();

    @Override // p042L1ll.iILLL1, li1.InterfaceC1093
    public l IL1Iii(Object obj) throws TemplateModelException {
        throw new TemplateModelException("SimpleObjectWrapper deliberately doesn't allow ?api.");
    }

    @Override // freemarker.template.IL
    /* JADX INFO: renamed from: iI1i丨I */
    public L111 mo9936iI1iI(Object obj) throws TemplateModelException {
        throw new TemplateModelException("SimpleObjectWrapper deliberately won't wrap this type: " + obj.getClass().getName());
    }
}
