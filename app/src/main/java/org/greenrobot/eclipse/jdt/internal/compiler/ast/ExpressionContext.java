package org.greenrobot.eclipse.jdt.internal.compiler.ast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public enum ExpressionContext {
    ASSIGNMENT_CONTEXT { // from class: org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext.IL1Iii
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext
        public boolean definesTargetType() {
            return true;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "assignment context";
        }
    },
    INVOCATION_CONTEXT { // from class: org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext.ILil
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext
        public boolean definesTargetType() {
            return true;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "invocation context";
        }
    },
    CASTING_CONTEXT { // from class: org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext.I1I
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext
        public boolean definesTargetType() {
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "casting context";
        }
    },
    VANILLA_CONTEXT { // from class: org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext.I丨L
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext
        public boolean definesTargetType() {
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "vanilla context";
        }
    };

    public abstract boolean definesTargetType();

    /* synthetic */ ExpressionContext(ExpressionContext expressionContext) {
        this();
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ExpressionContext[] valuesCustom() {
        ExpressionContext[] expressionContextArrValuesCustom = values();
        int length = expressionContextArrValuesCustom.length;
        ExpressionContext[] expressionContextArr = new ExpressionContext[length];
        System.arraycopy(expressionContextArrValuesCustom, 0, expressionContextArr, 0, length);
        return expressionContextArr;
    }
}
