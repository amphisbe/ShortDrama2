package org.htmlcleaner;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I11li1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f32849IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ContentType f32851ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f18918ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f32853Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public CloseTag f32854LlLI1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public BelongsTo f18922L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f18924lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Display f18925llL1ii;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Set f32848I1I = new HashSet();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Set f18919IL = new HashSet();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Set f32852Ilil = new HashSet();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Set f18926lLi1LL = new HashSet();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Set f18923iILLL1 = new HashSet();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Set f18920IiL = new HashSet();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Set f18927il = new HashSet();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public Set f32850ILL = new HashSet();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String f18921Ll1 = null;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m15333LlLLL(I11li1 i11li1) {
        if (i11li1 != null) {
            return this.f32848I1I.contains(i11li1.m15335lIiI()) || i11li1.f32851ILil == ContentType.text;
        }
        return false;
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f32855IL1Iii;

        static {
            int[] iArr = new int[ContentType.values().length];
            f32855IL1Iii = iArr;
            try {
                iArr[ContentType.all.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32855IL1Iii[ContentType.text.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32855IL1Iii[ContentType.none.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean I11L() {
        BelongsTo belongsTo = this.f18922L11I;
        return belongsTo == BelongsTo.HEAD || belongsTo == BelongsTo.HEAD_AND_BODY;
    }

    public boolean I11li1() {
        return this.f18924lIiI;
    }

    public boolean I1I(org.htmlcleaner.IL1Iii iL1Iii) {
        if (this.f32851ILil != ContentType.none && (iL1Iii instanceof I11L) && "script".equals(((I11L) iL1Iii).mo15327IL())) {
            return true;
        }
        int i = IL1Iii.f32855IL1Iii[this.f32851ILil.ordinal()];
        if (i == 1) {
            if (this.f32852Ilil.isEmpty()) {
                if (!this.f18926lLi1LL.isEmpty() && (iL1Iii instanceof I11L)) {
                    return !this.f18926lLi1LL.contains(((I11L) iL1Iii).mo15327IL());
                }
            } else if (iL1Iii instanceof I11L) {
                return this.f32852Ilil.contains(((I11L) iL1Iii).mo15327IL());
            }
            return true;
        }
        if (i == 2) {
            return !(iL1Iii instanceof I11L);
        }
        if (i == 3) {
            if (iL1Iii instanceof L11I) {
                return ((L11I) iL1Iii).m15409IL();
            }
            if (!(iL1Iii instanceof I11L)) {
                return true;
            }
        }
        return false;
    }

    public boolean IL1Iii() {
        return ContentType.all == this.f32851ILil && this.f32852Ilil.isEmpty();
    }

    public void ILL(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            this.f18927il.add(strNextToken);
            this.f18919IL.add(strNextToken);
        }
    }

    public boolean ILil() {
        return ContentType.none != this.f32851ILil;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public Set m15328ILl() {
        return this.f18926lLi1LL;
    }

    public void Ilil(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            this.f18923iILLL1.add(strNextToken);
            this.f32848I1I.add(strNextToken);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15329IL(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            this.f32852Ilil.add(stringTokenizer.nextToken());
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m15330IiL(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            this.f32850ILL.add(strNextToken);
            this.f18919IL.add(strNextToken);
        }
    }

    public void LL1IL(String str) {
        this.f18921Ll1 = str;
    }

    public String Lil() {
        return this.f18921Ll1;
    }

    public Set LlLI1() {
        return this.f18927il;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Set m15331Ll1() {
        return this.f32850ILL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15332L11I(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            this.f18926lLi1LL.add(stringTokenizer.nextToken());
        }
    }

    public boolean iIi1(String str) {
        return this.f18920IiL.contains(str);
    }

    public boolean iIlLiL(String str) {
        return this.f18923iILLL1.contains(str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15334iILLL1(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            this.f18920IiL.add(stringTokenizer.nextToken());
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m15335lIiI() {
        return this.f32849IL1Iii;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean m15336lIII() {
        return this.f18918ILl;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m15337lIlii() {
        return !this.f18926lLi1LL.isEmpty();
    }

    public boolean llliI() {
        return this.f18922L11I == BelongsTo.HEAD;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m15338llL1ii() {
        return !this.f18923iILLL1.isEmpty();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15339lLi1LL(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            this.f32848I1I.add(stringTokenizer.nextToken());
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15340il(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str.toLowerCase(), ",");
        while (stringTokenizer.hasMoreTokens()) {
            this.f18919IL.add(stringTokenizer.nextToken());
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m15341lL(String str) {
        Iterator it = this.f32850ILL.iterator();
        while (it.hasNext()) {
            if (str.equals((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m15342l(String str) {
        return this.f18919IL.contains(str);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m153431() {
        return this.f32853Lil;
    }

    public I11li1(String str, ContentType contentType, BelongsTo belongsTo, boolean z, boolean z2, boolean z3, CloseTag closeTag, Display display) {
        this.f18922L11I = BelongsTo.BODY;
        this.f32849IL1Iii = str;
        this.f32851ILil = contentType;
        this.f18922L11I = belongsTo;
        this.f18924lIiI = z;
        this.f18918ILl = z2;
        this.f32853Lil = z3;
        this.f32854LlLI1 = closeTag;
        this.f18925llL1ii = display;
    }
}
