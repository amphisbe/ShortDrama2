package freemarker.core;

import freemarker.template.IIi;
import freemarker.template.TemplateModelException;
import java.util.Date;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LIii1II {
    public static Date IL1Iii(freemarker.template.I11li1 i11li1) throws TemplateModelException {
        Date dateMo1758il = i11li1.mo1758il();
        if (dateMo1758il != null) {
            return dateMo1758il;
        }
        throw ililL1L1.m9624lIlii(Date.class, i11li1, null);
    }

    public static Number ILil(IIi iIi) throws TemplateModelException {
        Number asNumber = iIi.getAsNumber();
        if (asNumber != null) {
            return asNumber;
        }
        throw ililL1L1.m9624lIlii(Number.class, iIi, null);
    }
}
