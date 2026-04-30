package p016IiL;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final I1I f21435I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f21436IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f21437ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f307IL;

    public interface I1I {
        Iterator<String> IL1Iii(iIlLiL iillil, CharSequence charSequence);
    }

    public class IL1Iii implements I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ IL f21438IL1Iii;

        /* JADX INFO: renamed from: IiL丨丨.iIlLiL$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0013IL1Iii extends ILil {
            public C0013IL1Iii(iIlLiL iillil, CharSequence charSequence) {
                super(iillil, charSequence);
            }

            @Override // IiL丨丨.iIlLiL.ILil
            public int Ilil(int i) {
                return i + 1;
            }

            @Override // IiL丨丨.iIlLiL.ILil
            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
            public int mo424lLi1LL(int i) {
                return IL1Iii.this.f21438IL1Iii.Ilil(this.f310L11, i);
            }
        }

        public IL1Iii(IL il2) {
            this.f21438IL1Iii = il2;
        }

        @Override // IiL丨丨.iIlLiL.I1I
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public ILil IL1Iii(iIlLiL iillil, CharSequence charSequence) {
            return new C0013IL1Iii(iillil, charSequence);
        }
    }

    public static abstract class ILil extends p016IiL.ILil {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final boolean f309IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final CharSequence f310L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public int f21439LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final IL f311LlIl;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f312lliiI1 = 0;

        public abstract int Ilil(int i);

        /* JADX INFO: renamed from: l丨Li1LL */
        public abstract int mo424lLi1LL(int i);

        @Override // p016IiL.ILil
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String IL1Iii() {
            int iMo424lLi1LL;
            int i = this.f312lliiI1;
            while (true) {
                int i2 = this.f312lliiI1;
                if (i2 == -1) {
                    return (String) ILil();
                }
                iMo424lLi1LL = mo424lLi1LL(i2);
                if (iMo424lLi1LL == -1) {
                    iMo424lLi1LL = this.f310L11.length();
                    this.f312lliiI1 = -1;
                } else {
                    this.f312lliiI1 = Ilil(iMo424lLi1LL);
                }
                int i3 = this.f312lliiI1;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f312lliiI1 = i4;
                    if (i4 > this.f310L11.length()) {
                        this.f312lliiI1 = -1;
                    }
                } else {
                    while (i < iMo424lLi1LL && this.f311LlIl.mo406iILLL1(this.f310L11.charAt(i))) {
                        i++;
                    }
                    while (iMo424lLi1LL > i && this.f311LlIl.mo406iILLL1(this.f310L11.charAt(iMo424lLi1LL - 1))) {
                        iMo424lLi1LL--;
                    }
                    if (!this.f309IIiI || i != iMo424lLi1LL) {
                        break;
                    }
                    i = this.f312lliiI1;
                }
            }
            int i5 = this.f21439LLL;
            if (i5 == 1) {
                iMo424lLi1LL = this.f310L11.length();
                this.f312lliiI1 = -1;
                while (iMo424lLi1LL > i && this.f311LlIl.mo406iILLL1(this.f310L11.charAt(iMo424lLi1LL - 1))) {
                    iMo424lLi1LL--;
                }
            } else {
                this.f21439LLL = i5 - 1;
            }
            return this.f310L11.subSequence(i, iMo424lLi1LL).toString();
        }

        public ILil(iIlLiL iillil, CharSequence charSequence) {
            this.f311LlIl = iillil.f21436IL1Iii;
            this.f309IIiI = iillil.f21437ILil;
            this.f21439LLL = iillil.f307IL;
            this.f310L11 = charSequence;
        }
    }

    public iIlLiL(I1I i1i) {
        this(i1i, false, IL.m402L11I(), Integer.MAX_VALUE);
    }

    public iIlLiL(I1I i1i, boolean z, IL il2, int i) {
        this.f21435I1I = i1i;
        this.f21437ILil = z;
        this.f21436IL1Iii = il2;
        this.f307IL = i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Iterator m422iILLL1(CharSequence charSequence) {
        return this.f21435I1I.IL1Iii(this, charSequence);
    }

    public static iIlLiL Ilil(IL il2) {
        LlLI1.m416llL1ii(il2);
        return new iIlLiL(new IL1Iii(il2));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static iIlLiL m421IL(char c) {
        return Ilil(IL.m403lLi1LL(c));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List m423lLi1LL(CharSequence charSequence) {
        LlLI1.m416llL1ii(charSequence);
        Iterator itM422iILLL1 = m422iILLL1(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itM422iILLL1.hasNext()) {
            arrayList.add((String) itM422iILLL1.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
