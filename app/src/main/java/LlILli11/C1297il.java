package LlILli11;

import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;

/* JADX INFO: renamed from: LlILli11.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C1297il implements InterfaceC3739il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final C1297il[] f23219I1I = new C1297il[0];

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f23220IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object f23221ILil;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1297il c1297il = (C1297il) obj;
        if (!Arrays.equals(this.f23220IL1Iii, c1297il.f23220IL1Iii)) {
            return false;
        }
        Object obj2 = this.f23221ILil;
        if (obj2 == null) {
            if (c1297il.f23221ILil != null) {
                return false;
            }
        } else if (!obj2.equals(c1297il.f23221ILil)) {
            return false;
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il
    public char[] getName() {
        return this.f23220IL1Iii;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il
    public Object getValue() {
        return this.f23221ILil;
    }

    public int hashCode() {
        int iM1966lIII = (p046LIIi.ILil.m1966lIII(this.f23220IL1Iii) + 31) * 31;
        Object obj = this.f23221ILil;
        return iM1966lIII + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f23220IL1Iii);
        stringBuffer.append('=');
        Object obj = this.f23221ILil;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(", ");
                }
                stringBuffer.append(objArr[i]);
            }
            stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        } else {
            stringBuffer.append(obj);
        }
        return stringBuffer.toString();
    }

    public C1297il(char[] cArr, Object obj) {
        this.f23220IL1Iii = cArr;
        this.f23221ILil = obj;
    }
}
