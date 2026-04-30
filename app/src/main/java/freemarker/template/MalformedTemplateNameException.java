package freemarker.template;

import java.io.IOException;
import li1.IIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class MalformedTemplateNameException extends IOException {
    private final String malformednessDescription;
    private final String templateName;

    public MalformedTemplateNameException(String str, String str2) {
        super("Malformed template name, " + IIi.llI(str) + ": " + str2);
        this.templateName = str;
        this.malformednessDescription = str2;
    }

    public String getMalformednessDescription() {
        return this.malformednessDescription;
    }

    public String getTemplateName() {
        return this.templateName;
    }
}
