package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LiI1III extends AbstractC3322iLL {
    @Override // freemarker.core.AbstractC3322iLL
    public String IL1Iii(Object obj) {
        return ((TemplateException) obj).getMessageWithoutStackTop();
    }

    public LiI1III(TemplateException templateException) {
        super(templateException);
    }
}
