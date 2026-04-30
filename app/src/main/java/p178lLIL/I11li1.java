package p178lLIL;

import Il1iLLi.AbstractC1188ili;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I11li1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Lil f31734I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31735IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31736ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public List f31737Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17528IL;

    public I11li1(int i, Lil lil) {
        this(lil);
        this.f31735IL1Iii = i;
    }

    public int I1I() {
        return this.f31736ILil;
    }

    public char[] IL1Iii() {
        return this.f31734I1I.mo549IIi();
    }

    public I11li1 ILil() {
        I11li1 i11li1 = new I11li1(this.f31735IL1Iii, this.f31734I1I);
        i11li1.f17528IL = this.f17528IL;
        return i11li1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public I11li1 m13692IL(I11li1 i11li1, AbstractC1188ili abstractC1188ili) {
        if ((!this.f31734I1I.ill1LI1l() || !i11li1.f31734I1I.ill1LI1l()) && !this.f31734I1I.equals(i11li1.f31734I1I)) {
            if (this.f31737Ilil == null) {
                ArrayList arrayList = new ArrayList();
                this.f31737Ilil = arrayList;
                arrayList.add(this.f31734I1I);
            }
            this.f31737Ilil.add(i11li1.f31734I1I);
            List list = this.f31737Ilil;
            Lil lilL1ii1 = abstractC1188ili.L1ii1((Lil[]) list.toArray(new Lil[list.size()]));
            this.f31734I1I = lilL1ii1;
            if (lilL1ii1 != null) {
                int i = lilL1ii1.f18423lilIL;
                this.f31736ILil = i;
                if (i != 12) {
                    this.f31735IL1Iii = 7;
                    return this;
                }
                this.f31735IL1Iii = 5;
                return this;
            }
            this.f31734I1I = abstractC1188ili.lL();
            this.f31735IL1Iii = 7;
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof I11li1) {
            I11li1 i11li1 = (I11li1) obj;
            if (i11li1.f31735IL1Iii == this.f31735IL1Iii && ILil.I11li1(i11li1.IL1Iii(), IL1Iii())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f31735IL1Iii + this.f31736ILil + this.f31734I1I.mo549IIi().length;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13693lLi1LL() {
        Lil lilM14732IlLLl = ((IL1Iii) this.f31734I1I).m14732IlLLl();
        this.f31734I1I = lilM14732IlLLl;
        this.f31736ILil = lilM14732IlLLl.f18423lilIL;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        switch (this.f31735IL1Iii) {
            case 0:
                stringBuffer.append(ViewHierarchyConstants.DIMENSION_TOP_KEY);
                break;
            case 1:
                stringBuffer.append('I');
                break;
            case 2:
                stringBuffer.append('F');
                break;
            case 3:
                stringBuffer.append('D');
                break;
            case 4:
                stringBuffer.append('J');
                break;
            case 5:
                stringBuffer.append(AbstractJsonLexerKt.NULL);
                break;
            case 6:
                stringBuffer.append("uninitialized_this(");
                stringBuffer.append(Ilil());
                stringBuffer.append(")");
                break;
            case 7:
                stringBuffer.append(Ilil());
                break;
            case 8:
                stringBuffer.append("uninitialized(");
                stringBuffer.append(Ilil());
                stringBuffer.append(")");
                break;
        }
        return String.valueOf(stringBuffer);
    }

    public I11li1(Lil lil) {
        if (lil == null) {
        }
        int i = lil.f18423lilIL;
        this.f31736ILil = i;
        this.f31734I1I = lil;
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
                this.f31735IL1Iii = 1;
                break;
            case 6:
            case 11:
            default:
                this.f31735IL1Iii = 7;
                break;
            case 7:
                this.f31735IL1Iii = 4;
                break;
            case 8:
                this.f31735IL1Iii = 3;
                break;
            case 9:
                this.f31735IL1Iii = 2;
                break;
            case 12:
                this.f31735IL1Iii = 5;
                break;
        }
    }

    public char[] Ilil() {
        return IL1Iii();
    }
}
