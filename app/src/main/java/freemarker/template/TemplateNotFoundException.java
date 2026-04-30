package freemarker.template;

import java.io.FileNotFoundException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class TemplateNotFoundException extends FileNotFoundException {
    private final Object customLookupCondition;
    private final String templateName;

    public Object getCustomLookupCondition() {
        return this.customLookupCondition;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public TemplateNotFoundException(String str, Object obj, String str2) {
        super(str2);
        this.templateName = str;
        this.customLookupCondition = obj;
    }
}
