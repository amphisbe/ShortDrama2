package com.osbcp.cssparser;

import I1I1LL1.I1I;
import I1I1LL1.IL;
import I1I1LL1.ILil;
import I1I1LL1.lLi1LL;
import com.osbcp.cssparser.IncorrectFormatException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int f13859L11I = 1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f29109I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f29110IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f29111ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f29112Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f13860IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lLi1LL f13861IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Character f13862iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public lLi1LL f13863lLi1LL;

    /* JADX INFO: renamed from: com.osbcp.cssparser.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static /* synthetic */ class C0682IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f29113IL1Iii;

        static {
            int[] iArr = new int[lLi1LL.values().length];
            f29113IL1Iii = iArr;
            try {
                iArr[lLi1LL.INSIDE_SELECTOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29113IL1Iii[lLi1LL.INSIDE_COMMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29113IL1Iii[lLi1LL.INSIDE_PROPERTY_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29113IL1Iii[lLi1LL.INSIDE_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29113IL1Iii[lLi1LL.INSIDE_VALUE_ROUND_BRACKET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static List IL1Iii(String str) throws IncorrectFormatException {
        IL1Iii iL1Iii = new IL1Iii();
        ArrayList arrayList = new ArrayList();
        if (str != null && str.trim().length() != 0) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (i < str.length() - 1) {
                    iL1Iii.ILil(arrayList, Character.valueOf(cCharAt), Character.valueOf(str.charAt(i + 1)));
                } else {
                    iL1Iii.ILil(arrayList, Character.valueOf(cCharAt), null);
                }
            }
        }
        return arrayList;
    }

    public final void I1I(Character ch) {
        if (I1I1LL1.IL1Iii.f21034IL1Iii.equals(this.f13862iILLL1) && I1I1LL1.IL1Iii.f21035ILil.equals(ch)) {
            this.f13863lLi1LL = this.f13861IiL;
        }
    }

    public final void Ilil(Character ch) throws IncorrectFormatException {
        if (I1I1LL1.IL1Iii.f36IL.equals(ch)) {
            this.f13863lLi1LL = lLi1LL.INSIDE_PROPERTY_NAME;
            return;
        }
        if (I1I1LL1.IL1Iii.f21033I1I.equals(ch)) {
            if (this.f29111ILil.trim().length() == 0) {
                throw new IncorrectFormatException(IncorrectFormatException.ErrorCode.FOUND_COLON_WHEN_READING_SELECTOR_NAME, "Found an ',' in a selector name without any actual name before it.");
            }
            this.f29110IL1Iii.add(this.f29111ILil.trim());
            this.f29111ILil = "";
            return;
        }
        this.f29111ILil += ch;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m8891IL(List list, Character ch) throws IncorrectFormatException {
        if (I1I1LL1.IL1Iii.f40lLi1LL.equals(ch)) {
            this.f13863lLi1LL = lLi1LL.INSIDE_VALUE;
            return;
        }
        if (I1I1LL1.IL1Iii.f39iILLL1.equals(ch)) {
            throw new IncorrectFormatException(IncorrectFormatException.ErrorCode.FOUND_SEMICOLON_WHEN_READING_PROPERTY_NAME, "Unexpected character '" + ch + "' for property '" + this.f29109I1I.trim() + "' in the selector '" + this.f29111ILil.trim() + "' should end with an ';', not with '}'.");
        }
        if (!I1I1LL1.IL1Iii.f21036Ilil.equals(ch)) {
            this.f29109I1I += ch;
            return;
        }
        I1I i1i = new I1I();
        Iterator it = this.f29110IL1Iii.iterator();
        while (it.hasNext()) {
            i1i.ILil(new IL(((String) it.next()).trim()));
        }
        this.f29110IL1Iii.clear();
        IL il2 = new IL(this.f29111ILil.trim());
        this.f29111ILil = "";
        i1i.ILil(il2);
        Iterator it2 = this.f29112Ilil.iterator();
        while (it2.hasNext()) {
            i1i.IL1Iii((ILil) it2.next());
        }
        this.f29112Ilil.clear();
        if (!i1i.I1I().isEmpty()) {
            list.add(i1i);
        }
        this.f13863lLi1LL = lLi1LL.INSIDE_SELECTOR;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m8892iILLL1(Character ch) {
        Character ch2 = I1I1LL1.IL1Iii.f38L11I;
        if (!ch2.equals(ch)) {
            this.f13860IL += ch;
            return;
        }
        this.f13860IL += ch2;
        this.f13863lLi1LL = lLi1LL.INSIDE_VALUE;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m8893lLi1LL(Character ch) {
        if (I1I1LL1.IL1Iii.f39iILLL1.equals(ch) || I1I1LL1.IL1Iii.f21036Ilil.equals(ch)) {
            this.f29112Ilil.add(new ILil(this.f29109I1I.trim(), this.f13860IL.trim()));
            this.f29109I1I = "";
            this.f13860IL = "";
            this.f13863lLi1LL = lLi1LL.INSIDE_PROPERTY_NAME;
            return;
        }
        Character ch2 = I1I1LL1.IL1Iii.f37IiL;
        if (ch2.equals(ch)) {
            this.f13860IL += ch2;
            this.f13863lLi1LL = lLi1LL.INSIDE_VALUE_ROUND_BRACKET;
            return;
        }
        if (I1I1LL1.IL1Iii.f40lLi1LL.equals(ch)) {
            this.f13860IL += ch;
            return;
        }
        this.f13860IL += ch;
    }

    public IL1Iii() {
        f13859L11I = 1;
        this.f29111ILil = "";
        this.f29109I1I = "";
        this.f13860IL = "";
        this.f29112Ilil = new ArrayList();
        this.f13863lLi1LL = lLi1LL.INSIDE_SELECTOR;
        this.f13862iILLL1 = null;
        this.f13861IiL = null;
        this.f29110IL1Iii = new ArrayList();
    }

    public final void ILil(List list, Character ch, Character ch2) throws IncorrectFormatException {
        if (ch.charValue() == '\n') {
            f13859L11I++;
        }
        if (I1I1LL1.IL1Iii.f21035ILil.equals(ch) && I1I1LL1.IL1Iii.f21034IL1Iii.equals(ch2)) {
            lLi1LL lli1ll = this.f13863lLi1LL;
            lLi1LL lli1ll2 = lLi1LL.INSIDE_COMMENT;
            if (lli1ll != lli1ll2) {
                this.f13861IiL = lli1ll;
            }
            this.f13863lLi1LL = lli1ll2;
        }
        int i = C0682IL1Iii.f29113IL1Iii[this.f13863lLi1LL.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            m8892iILLL1(ch);
                        }
                    } else {
                        m8893lLi1LL(ch);
                        if (ch == I1I1LL1.IL1Iii.f21036Ilil) {
                            m8891IL(list, ch);
                        }
                    }
                } else {
                    m8891IL(list, ch);
                }
            } else {
                I1I(ch);
            }
        } else {
            Ilil(ch);
        }
        this.f13862iILLL1 = ch;
    }
}
