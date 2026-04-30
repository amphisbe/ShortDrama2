package org.greenrobot.eclipse.jdt.internal.codeassist.complete;

import Il1iLLi.AbstractC1188ili;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class CompletionNodeFound extends RuntimeException {
    private static final long serialVersionUID = 6981437684184091462L;
    public IL1Iii astNode;
    public boolean insideTypeAnnotation;
    public I1I qualifiedBinding;
    public AbstractC1188ili scope;

    public CompletionNodeFound() {
        this(null, null, null, false);
    }

    public CompletionNodeFound(IL1Iii iL1Iii, I1I i1i, AbstractC1188ili abstractC1188ili) {
        this(iL1Iii, i1i, abstractC1188ili, false);
    }

    public CompletionNodeFound(IL1Iii iL1Iii, I1I i1i, AbstractC1188ili abstractC1188ili, boolean z) {
        this.astNode = iL1Iii;
        this.qualifiedBinding = i1i;
        this.scope = abstractC1188ili;
        this.insideTypeAnnotation = z;
    }

    public CompletionNodeFound(IL1Iii iL1Iii, AbstractC1188ili abstractC1188ili) {
        this(iL1Iii, null, abstractC1188ili, false);
    }

    public CompletionNodeFound(IL1Iii iL1Iii, AbstractC1188ili abstractC1188ili, boolean z) {
        this(iL1Iii, null, abstractC1188ili, z);
    }
}
