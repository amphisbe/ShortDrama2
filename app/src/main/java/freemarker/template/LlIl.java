package freemarker.template;

/* JADX INFO: renamed from: freemarker.template.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class LlIl {

    @Deprecated
    private static InterfaceC3344ILl defaultObjectWrapper = IL.f15075LLlI1;
    private InterfaceC3344ILl objectWrapper;

    public LlIl() {
        this(defaultObjectWrapper);
    }

    public LlIl(InterfaceC3344ILl interfaceC3344ILl) {
        interfaceC3344ILl = interfaceC3344ILl == null ? defaultObjectWrapper : interfaceC3344ILl;
        this.objectWrapper = interfaceC3344ILl;
        if (interfaceC3344ILl == null) {
            IL il2 = new IL();
            defaultObjectWrapper = il2;
            this.objectWrapper = il2;
        }
    }

    @Deprecated
    public static InterfaceC3344ILl getDefaultObjectWrapper() {
        return defaultObjectWrapper;
    }

    @Deprecated
    public static void setDefaultObjectWrapper(InterfaceC3344ILl interfaceC3344ILl) {
        defaultObjectWrapper = interfaceC3344ILl;
    }

    public InterfaceC3344ILl getObjectWrapper() {
        return this.objectWrapper;
    }

    public void setObjectWrapper(InterfaceC3344ILl interfaceC3344ILl) {
        this.objectWrapper = interfaceC3344ILl;
    }

    public final L111 wrap(Object obj) throws TemplateModelException {
        return this.objectWrapper.ILil(obj);
    }
}
