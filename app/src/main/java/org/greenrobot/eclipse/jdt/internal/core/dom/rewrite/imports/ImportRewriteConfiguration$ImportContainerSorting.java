package org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports;

import java.util.Comparator;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import p021IlilIi.IL;
import p021IlilIi.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public enum ImportRewriteConfiguration$ImportContainerSorting {
    BY_PACKAGE_AND_CONTAINING_TYPE { // from class: org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImportContainerSorting.IL1Iii
        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImportContainerSorting
        public Comparator createContainerComparator(lIlii lilii) {
            return new IL();
        }
    },
    BY_PACKAGE { // from class: org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImportContainerSorting.ILil
        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImportContainerSorting
        public Comparator createContainerComparator(lIlii lilii) {
            return new lLi1LL(lilii);
        }
    };

    public abstract Comparator<p021IlilIi.ILil> createContainerComparator(lIlii lilii);

    /* synthetic */ ImportRewriteConfiguration$ImportContainerSorting(ImportRewriteConfiguration$ImportContainerSorting importRewriteConfiguration$ImportContainerSorting) {
        this();
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ImportRewriteConfiguration$ImportContainerSorting[] valuesCustom() {
        ImportRewriteConfiguration$ImportContainerSorting[] importRewriteConfiguration$ImportContainerSortingArrValuesCustom = values();
        int length = importRewriteConfiguration$ImportContainerSortingArrValuesCustom.length;
        ImportRewriteConfiguration$ImportContainerSorting[] importRewriteConfiguration$ImportContainerSortingArr = new ImportRewriteConfiguration$ImportContainerSorting[length];
        System.arraycopy(importRewriteConfiguration$ImportContainerSortingArrValuesCustom, 0, importRewriteConfiguration$ImportContainerSortingArr, 0, length);
        return importRewriteConfiguration$ImportContainerSortingArr;
    }
}
