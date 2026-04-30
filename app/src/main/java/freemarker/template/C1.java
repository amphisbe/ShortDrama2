package freemarker.template;

/* JADX INFO: renamed from: freemarker.template.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface C1 extends LlLLL {

    /* JADX INFO: renamed from: freemarker.template.丨丨丨1丨$IL1Iii */
    public interface IL1Iii {
        L111 getKey() throws TemplateModelException;

        L111 getValue() throws TemplateModelException;
    }

    /* JADX INFO: renamed from: freemarker.template.丨丨丨1丨$ILil */
    public interface ILil {
        boolean hasNext() throws TemplateModelException;

        IL1Iii next() throws TemplateModelException;
    }

    ILil keyValuePairIterator() throws TemplateModelException;
}
