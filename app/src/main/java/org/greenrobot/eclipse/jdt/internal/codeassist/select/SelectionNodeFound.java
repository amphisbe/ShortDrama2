package org.greenrobot.eclipse.jdt.internal.codeassist.select;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class SelectionNodeFound extends RuntimeException {
    private static final long serialVersionUID = -7335444736618092295L;
    public I1I binding;
    public boolean isDeclaration;

    public SelectionNodeFound() {
        this(null, false);
    }

    public SelectionNodeFound(I1I i1i) {
        this(i1i, false);
    }

    public SelectionNodeFound(I1I i1i, boolean z) {
        this.binding = i1i;
        this.isDeclaration = z;
    }
}
