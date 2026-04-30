package org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports;

import java.util.Comparator;
import p021IlilIi.I1I;
import p021IlilIi.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public enum ImportRewriteConfiguration$OriginalImportHandling {
    DISCARD { // from class: org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling.IL1Iii
        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling
        public boolean shouldFixAllLineDelimiters() {
            return true;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling
        public boolean shouldRemoveOriginalImports() {
            return true;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling
        public p021IlilIi.IL1Iii createImportAdder(Comparator comparator) {
            return new iILLL1(comparator);
        }
    },
    PRESERVE_IN_ORDER { // from class: org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling.ILil
        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling
        public boolean shouldFixAllLineDelimiters() {
            return false;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling
        public boolean shouldRemoveOriginalImports() {
            return false;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$OriginalImportHandling
        public p021IlilIi.IL1Iii createImportAdder(Comparator comparator) {
            return new I1I(comparator);
        }
    };

    public abstract p021IlilIi.IL1Iii createImportAdder(Comparator<p021IlilIi.ILil> comparator);

    public abstract boolean shouldFixAllLineDelimiters();

    public abstract boolean shouldRemoveOriginalImports();

    /* synthetic */ ImportRewriteConfiguration$OriginalImportHandling(ImportRewriteConfiguration$OriginalImportHandling importRewriteConfiguration$OriginalImportHandling) {
        this();
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ImportRewriteConfiguration$OriginalImportHandling[] valuesCustom() {
        ImportRewriteConfiguration$OriginalImportHandling[] importRewriteConfiguration$OriginalImportHandlingArrValuesCustom = values();
        int length = importRewriteConfiguration$OriginalImportHandlingArrValuesCustom.length;
        ImportRewriteConfiguration$OriginalImportHandling[] importRewriteConfiguration$OriginalImportHandlingArr = new ImportRewriteConfiguration$OriginalImportHandling[length];
        System.arraycopy(importRewriteConfiguration$OriginalImportHandlingArrValuesCustom, 0, importRewriteConfiguration$OriginalImportHandlingArr, 0, length);
        return importRewriteConfiguration$OriginalImportHandlingArr;
    }
}
