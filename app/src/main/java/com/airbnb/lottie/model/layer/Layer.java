package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.L11I;
import java.util.List;
import java.util.Locale;
import org.apache.commons.io.IOUtils;
import p152lIiI.Lil;
import p152lIiI.LlLI1;
import p152lIiI.iILLL1;
import p152lIiI.llL1ii;
import p173llL1ii.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Layer {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final p014ILl.IL1Iii f24657I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final MatteType f24658I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f24659I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f24660IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final int f24661ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final L11I f24662ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final float f3677ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final LayerType f24663Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f3678IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final List f3679IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final int f24664Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final int f24665LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int f3680Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final llL1ii f3681L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final iILLL1 f24666iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final List f24667iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f3682iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final float f3683lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final LlLI1 f3684lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public final ILL f24668llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final Lil f3685llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long f3686lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int f3687il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean f3688lL;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public llL1ii I11L() {
        return this.f3681L11I;
    }

    public iILLL1 I11li1() {
        return this.f24666iIi1;
    }

    public ILL I1I() {
        return this.f24668llliI;
    }

    public p014ILl.IL1Iii IL1Iii() {
        return this.f24657I11L;
    }

    public int ILL() {
        return this.f24665LlLI1;
    }

    public L11I ILil() {
        return this.f24662ILil;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public List m3728ILl() {
        return this.f24660IL1Iii;
    }

    public List Ilil() {
        return this.f24667iIlLiL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m3729IL() {
        return this.f3678IL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public MatteType m3730IiL() {
        return this.f24658I11li1;
    }

    public int Lil() {
        return this.f3680Ll1;
    }

    public int LlLI1() {
        return this.f24661ILL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m3731Ll1() {
        return this.f24664Lil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m3732L11I() {
        return this.f24659I1I;
    }

    public Lil iIi1() {
        return this.f3685llL1ii;
    }

    public LlLI1 iIlLiL() {
        return this.f3684lIlii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m3733iILLL1() {
        return this.f3679IiL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m3734lIiI() {
        return this.f3682iILLL1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public float m3735lIlii() {
        return this.f3677ILl / this.f24662ILil.Ilil();
    }

    public boolean llliI() {
        return this.f3688lL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m3736llL1ii() {
        return this.f3687il;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LayerType m3737lLi1LL() {
        return this.f24663Ilil;
    }

    public String toString() {
        return m3740l("");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long m3738il() {
        return this.f3686lLi1LL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public float m3739lL() {
        return this.f3683lIiI;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public String m3740l(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m3732L11I());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        Layer layerIIlLiL = this.f24662ILil.iIlLiL(m3738il());
        if (layerIIlLiL != null) {
            sb.append("\t\tParents: ");
            sb.append(layerIIlLiL.m3732L11I());
            Layer layerIIlLiL2 = this.f24662ILil.iIlLiL(layerIIlLiL.m3738il());
            while (layerIIlLiL2 != null) {
                sb.append("->");
                sb.append(layerIIlLiL2.m3732L11I());
                layerIIlLiL2 = this.f24662ILil.iIlLiL(layerIIlLiL2.m3738il());
            }
            sb.append(str);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (!m3733iILLL1().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m3733iILLL1().size());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (m3736llL1ii() != 0 && LlLI1() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m3736llL1ii()), Integer.valueOf(LlLI1()), Integer.valueOf(Lil())));
        }
        if (!this.f24660IL1Iii.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (Object obj : this.f24660IL1Iii) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(obj);
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return sb.toString();
    }

    public Layer(List list, L11I l11i, String str, long j, LayerType layerType, long j2, String str2, List list2, llL1ii lll1ii, int i, int i2, int i3, float f, float f2, int i4, int i5, Lil lil, LlLI1 llLI1, List list3, MatteType matteType, iILLL1 iilll1, boolean z, p014ILl.IL1Iii iL1Iii, ILL ill) {
        this.f24660IL1Iii = list;
        this.f24662ILil = l11i;
        this.f24659I1I = str;
        this.f3678IL = j;
        this.f24663Ilil = layerType;
        this.f3686lLi1LL = j2;
        this.f3682iILLL1 = str2;
        this.f3679IiL = list2;
        this.f3681L11I = lll1ii;
        this.f3687il = i;
        this.f24661ILL = i2;
        this.f3680Ll1 = i3;
        this.f3683lIiI = f;
        this.f3677ILl = f2;
        this.f24664Lil = i4;
        this.f24665LlLI1 = i5;
        this.f3685llL1ii = lil;
        this.f3684lIlii = llLI1;
        this.f24667iIlLiL = list3;
        this.f24658I11li1 = matteType;
        this.f24666iIi1 = iilll1;
        this.f3688lL = z;
        this.f24657I11L = iL1Iii;
        this.f24668llliI = ill;
    }
}
