package p016IiL;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: IiL丨丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1168il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21444IL1Iii;

    /* JADX INFO: renamed from: IiL丨丨.丨il$IL1Iii */
    public class IL1Iii extends C1168il {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ C1168il f21445I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f21446ILil;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(C1168il c1168il, C1168il c1168il2, String str) {
            super(c1168il2, null);
            this.f21446ILil = str;
            this.f21445I1I = c1168il;
        }

        @Override // p016IiL.C1168il
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public CharSequence mo436L11I(Object obj) {
            return obj == null ? this.f21446ILil : this.f21445I1I.mo436L11I(obj);
        }

        @Override // p016IiL.C1168il
        /* JADX INFO: renamed from: 丨il */
        public C1168il mo438il(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    public /* synthetic */ C1168il(C1168il c1168il, IL1Iii iL1Iii) {
        this(c1168il);
    }

    public C1168il(String str) {
        this.f21444IL1Iii = (String) LlLI1.m416llL1ii(str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static C1168il m433IiL(String str) {
        return new C1168il(str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static C1168il m434iILLL1(char c) {
        return new C1168il(String.valueOf(c));
    }

    public final String Ilil(Iterator it) {
        return I1I(new StringBuilder(), it).toString();
    }

    public final StringBuilder I1I(StringBuilder sb, Iterator it) {
        try {
            IL1Iii(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public Appendable IL1Iii(Appendable appendable, Iterator it) throws IOException {
        LlLI1.m416llL1ii(appendable);
        if (it.hasNext()) {
            appendable.append(mo436L11I(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f21444IL1Iii);
                appendable.append(mo436L11I(it.next()));
            }
        }
        return appendable;
    }

    public final StringBuilder ILil(StringBuilder sb, Iterable iterable) {
        return I1I(sb, iterable.iterator());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m435IL(Iterable iterable) {
        return Ilil(iterable.iterator());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public CharSequence mo436L11I(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m437lLi1LL(Object[] objArr) {
        return m435IL(Arrays.asList(objArr));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C1168il mo438il(String str) {
        LlLI1.m416llL1ii(str);
        return new IL1Iii(this, this, str);
    }

    public C1168il(C1168il c1168il) {
        this.f21444IL1Iii = c1168il.f21444IL1Iii;
    }
}
