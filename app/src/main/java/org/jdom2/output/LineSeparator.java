package org.jdom2.output;

import org.apache.commons.io.IOUtils;
import p239iI.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public enum LineSeparator {
    CRNL(IOUtils.LINE_SEPARATOR_WINDOWS),
    NL(IOUtils.LINE_SEPARATOR_UNIX),
    CR("\r"),
    DOS(IOUtils.LINE_SEPARATOR_WINDOWS),
    UNIX(IOUtils.LINE_SEPARATOR_UNIX),
    SYSTEM(Ll1.IL1Iii("line.separator", IOUtils.LINE_SEPARATOR_WINDOWS)),
    NONE(null),
    DEFAULT(getDefaultLineSeparator());

    private final String value;

    private static String getDefaultLineSeparator() {
        String strIL1Iii = Ll1.IL1Iii("org.jdom2.output.LineSeparator", "DEFAULT");
        if ("DEFAULT".equals(strIL1Iii)) {
            return IOUtils.LINE_SEPARATOR_WINDOWS;
        }
        if ("SYSTEM".equals(strIL1Iii)) {
            return System.getProperty("line.separator");
        }
        if ("CRNL".equals(strIL1Iii)) {
            return IOUtils.LINE_SEPARATOR_WINDOWS;
        }
        if ("NL".equals(strIL1Iii)) {
            return IOUtils.LINE_SEPARATOR_UNIX;
        }
        if ("CR".equals(strIL1Iii)) {
            return "\r";
        }
        if ("DOS".equals(strIL1Iii)) {
            return IOUtils.LINE_SEPARATOR_WINDOWS;
        }
        if ("UNIX".equals(strIL1Iii)) {
            return IOUtils.LINE_SEPARATOR_UNIX;
        }
        if ("NONE".equals(strIL1Iii)) {
            return null;
        }
        return strIL1Iii;
    }

    public String value() {
        return this.value;
    }

    LineSeparator(String str) {
        this.value = str;
    }
}
