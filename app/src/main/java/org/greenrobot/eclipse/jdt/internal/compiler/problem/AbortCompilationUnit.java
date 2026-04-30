package org.greenrobot.eclipse.jdt.internal.compiler.problem;

import L1IIlli.IL;
import java.io.IOException;
import p046LIIi.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class AbortCompilationUnit extends AbortCompilation {
    private static final long serialVersionUID = -4253893529982226734L;
    public String encoding;

    public AbortCompilationUnit(IL il2, IL1Iii iL1Iii) {
        super(il2, iL1Iii);
    }

    public AbortCompilationUnit(IL il2, IOException iOException, String str) {
        super(il2, iOException);
        this.encoding = str;
    }
}
