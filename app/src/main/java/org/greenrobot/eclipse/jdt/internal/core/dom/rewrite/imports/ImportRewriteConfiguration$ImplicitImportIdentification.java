package org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.jdt.core.I11L;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLI1;
import org.greenrobot.eclipse.jdt.core.iILLl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public enum ImportRewriteConfiguration$ImplicitImportIdentification {
    JAVA_LANG_AND_CU_PACKAGE { // from class: org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImplicitImportIdentification.IL1Iii
        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImplicitImportIdentification
        public Set determineImplicitImportContainers(LlLI1 llLI1) {
            HashSet hashSet = new HashSet();
            hashSet.add("java.lang");
            I11L parent = llLI1.getParent();
            String strIL1Iii = parent.IL1Iii();
            if (strIL1Iii.isEmpty() && !parent.exists() && llLI1.exists()) {
                try {
                    iILLl[] iilllArrMo14471L111 = llLI1.mo14471L111();
                    if (iilllArrMo14471L111.length > 0) {
                        hashSet.add(iilllArrMo14471L111[0].IL1Iii());
                        return hashSet;
                    }
                } catch (JavaModelException unused) {
                }
            }
            hashSet.add(strIL1Iii);
            return hashSet;
        }
    },
    NONE { // from class: org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImplicitImportIdentification.ILil
        @Override // org.greenrobot.eclipse.jdt.internal.core.dom.rewrite.imports.ImportRewriteConfiguration$ImplicitImportIdentification
        public Set determineImplicitImportContainers(LlLI1 llLI1) {
            return Collections.EMPTY_SET;
        }
    };

    public abstract Set<String> determineImplicitImportContainers(LlLI1 llLI1);

    /* synthetic */ ImportRewriteConfiguration$ImplicitImportIdentification(ImportRewriteConfiguration$ImplicitImportIdentification importRewriteConfiguration$ImplicitImportIdentification) {
        this();
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ImportRewriteConfiguration$ImplicitImportIdentification[] valuesCustom() {
        ImportRewriteConfiguration$ImplicitImportIdentification[] importRewriteConfiguration$ImplicitImportIdentificationArrValuesCustom = values();
        int length = importRewriteConfiguration$ImplicitImportIdentificationArrValuesCustom.length;
        ImportRewriteConfiguration$ImplicitImportIdentification[] importRewriteConfiguration$ImplicitImportIdentificationArr = new ImportRewriteConfiguration$ImplicitImportIdentification[length];
        System.arraycopy(importRewriteConfiguration$ImplicitImportIdentificationArrValuesCustom, 0, importRewriteConfiguration$ImplicitImportIdentificationArr, 0, length);
        return importRewriteConfiguration$ImplicitImportIdentificationArr;
    }
}
