package ll;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class llliI extends l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Object f31433IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object f31434ILil;

    @Override // ll.l
    public l[] ILil() {
        return null;
    }

    @Override // ll.l
    public boolean Ilil() {
        return false;
    }

    @Override // ll.l
    public Object I1I() {
        return this.f31434ILil;
    }

    @Override // ll.l
    public int IL1Iii() {
        Object obj = this.f31433IL1Iii;
        Object obj2 = this.f31434ILil;
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return 1;
        }
        if (obj2 == null) {
            return 2;
        }
        return obj.equals(obj2) ? 0 : 4;
    }

    @Override // ll.l
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object mo13324IL() {
        return this.f31433IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13325lLi1LL(Object obj) {
        this.f31434ILil = obj;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int iIL1Iii = IL1Iii();
        if (iIL1Iii == 1) {
            stringBuffer.append(" [inserted: ");
            stringBuffer.append(I1I());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        } else if (iIL1Iii == 2) {
            stringBuffer.append(" [removed: ");
            stringBuffer.append(mo13324IL());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        } else if (iIL1Iii != 4) {
            stringBuffer.append(" [unchanged]");
        } else {
            stringBuffer.append(" [replaced: ");
            stringBuffer.append(mo13324IL());
            stringBuffer.append(" -> ");
            stringBuffer.append(I1I());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        return stringBuffer.toString();
    }

    public llliI(Object obj, Object obj2) {
        this.f31433IL1Iii = obj;
        this.f31434ILil = obj2;
    }
}
