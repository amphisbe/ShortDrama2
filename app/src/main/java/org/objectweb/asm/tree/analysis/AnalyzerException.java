package org.objectweb.asm.tree.analysis;

import liIl.l;
import p203ILi.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class AnalyzerException extends Exception {
    private static final long serialVersionUID = 3154190448018943333L;
    public final transient l node;

    public AnalyzerException(l lVar, String str) {
        super(str);
    }

    public AnalyzerException(l lVar, String str, Throwable th) {
        super(str, th);
    }

    public AnalyzerException(l lVar, String str, Object obj, iILLL1 iilll1) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str2 = "Expected ";
        } else {
            str2 = str + ": expected ";
        }
        sb.append(str2);
        sb.append(obj);
        sb.append(", but found ");
        sb.append(iilll1);
        super(sb.toString());
    }
}
