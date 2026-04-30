package org.greenrobot.eclipse.jdt.internal.compiler.problem;

import Il1iLLi.InterfaceC1178LlIl;
import L1IIlli.IL;
import LlIII.llI;
import p046LIIi.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class AbortCompilation extends RuntimeException {
    private static final long serialVersionUID = -2047226595083244852L;
    public IL compilationResult;
    public Throwable exception;
    public boolean isSilent;
    public IL1Iii problem;
    public RuntimeException silentException;

    public AbortCompilation() {
    }

    public void updateContext(InterfaceC1178LlIl interfaceC1178LlIl, IL il2) {
        IL1Iii iL1Iii = this.problem;
        if (iL1Iii != null && iL1Iii.mo1982iILLL1() == 0 && this.problem.mo1980IL() == 0) {
            this.problem.IL1Iii(interfaceC1178LlIl.I1I());
            this.problem.I1I(interfaceC1178LlIl.mo7031());
            this.problem.mo1983lLi1LL(llI.Lil(interfaceC1178LlIl.I1I(), il2.m1563IiL(), 0, r0.length - 1));
            this.compilationResult = il2;
        }
    }

    public AbortCompilation(IL il2, IL1Iii iL1Iii) {
        this();
        this.compilationResult = il2;
        this.problem = iL1Iii;
    }

    public String getKey() {
        StringBuffer stringBuffer = new StringBuffer();
        IL1Iii iL1Iii = this.problem;
        if (iL1Iii != null) {
            stringBuffer.append(iL1Iii);
        }
        return String.valueOf(stringBuffer);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = llI.f2057;
        }
        StringBuffer stringBuffer = new StringBuffer(message);
        IL1Iii iL1Iii = this.problem;
        if (iL1Iii != null) {
            stringBuffer.append(iL1Iii);
        } else {
            Throwable th = this.exception;
            if (th != null) {
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = llI.f2057;
                }
                stringBuffer.append(message2);
            } else {
                RuntimeException runtimeException = this.silentException;
                if (runtimeException != null) {
                    String message3 = runtimeException.getMessage();
                    if (message3 == null) {
                        message3 = llI.f2057;
                    }
                    stringBuffer.append(message3);
                }
            }
        }
        return String.valueOf(stringBuffer);
    }

    public AbortCompilation(IL il2, Throwable th) {
        this();
        this.compilationResult = il2;
        this.exception = th;
    }

    public AbortCompilation(boolean z, RuntimeException runtimeException) {
        this();
        this.isSilent = z;
        this.silentException = runtimeException;
    }

    public void updateContext(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, IL il2) {
        IL1Iii iL1Iii2 = this.problem;
        if (iL1Iii2 != null && iL1Iii2.mo1982iILLL1() == 0 && this.problem.mo1980IL() == 0) {
            this.problem.IL1Iii(iL1Iii.I1I());
            this.problem.I1I(iL1Iii.m145241());
            this.problem.mo1983lLi1LL(llI.Lil(iL1Iii.I1I(), il2.m1563IiL(), 0, r0.length - 1));
            this.compilationResult = il2;
        }
    }
}
