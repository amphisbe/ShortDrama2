package org.greenrobot.greendao.codemodifier;

import freemarker.template.Template;
import java.io.StringWriter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004H\u0086\u0002¨\u0006\u0006"}, d2 = {"invoke", "", "Lfreemarker/template/Template;", "bindings", "", "", "greendao-code-modifier"}, k = 2, mv = {1, 1, 15})
public final class TemplatesKt {
    public static final String invoke(Template template, Map<String, ? extends Object> map) {
        StringWriter stringWriter = new StringWriter();
        template.Ili(map, stringWriter);
        String string = stringWriter.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "writer.toString()");
        return string;
    }

    public static /* synthetic */ String invoke$default(Template template, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        return invoke(template, map);
    }
}
