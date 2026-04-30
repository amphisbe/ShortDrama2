package p185lil;

import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;

/* JADX INFO: renamed from: l丨丨il.LL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class LL extends l1Lll {

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public TypeReference f32046LlIILI;

    public LL(TypeReference typeReference) {
        this.f32046LlIILI = typeReference;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBuffer.append("uses ");
        this.f32046LlIILI.LLL(0, stringBuffer);
        stringBuffer.append(";");
        return stringBuffer;
    }
}
