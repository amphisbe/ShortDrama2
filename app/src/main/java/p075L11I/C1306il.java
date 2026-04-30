package p075L11I;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.content.GradientType;
import iIlLiL.I1I;
import p014ILl.IL;
import p247il.IL1Iii;
import p247il.lIlii;

/* JADX INFO: renamed from: L丨1丨1丨I.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C1306il extends IL1Iii {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final GradientType f23428I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final LongSparseArray f23429I11li1;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final IL1Iii f2350LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final boolean f23430iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final LongSparseArray f23431iIlLiL;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public lIlii f2351lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final String f2352lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public final int f23432llliI;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final RectF f2353lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final IL1Iii f2354l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final IL1Iii f23551;

    @Override // p075L11I.IL1Iii, p075L11I.lLi1LL
    public void I1I(Canvas canvas, Matrix matrix, int i) {
        if (this.f23430iIi1) {
            return;
        }
        IL1Iii(this.f2353lL, matrix, false);
        Shader shaderM2770Ll1 = this.f23428I11L == GradientType.LINEAR ? m2770Ll1() : m2771lIiI();
        shaderM2770Ll1.setLocalMatrix(matrix);
        this.f2288L11I.setShader(shaderM2770Ll1);
        super.I1I(canvas, matrix, i);
    }

    public final int ILL() {
        int iRound = Math.round(this.f23551.m16396lLi1LL() * this.f23432llliI);
        int iRound2 = Math.round(this.f2350LlLLL.m16396lLi1LL() * this.f23432llliI);
        int iRound3 = Math.round(this.f2354l.m16396lLi1LL() * this.f23432llliI);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f2352lIlii;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int[] m2772il(int[] iArr) {
        lIlii lilii = this.f2351lIII;
        if (lilii != null) {
            Integer[] numArr = (Integer[]) lilii.mo16391IiL();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    public C1306il(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, com.airbnb.lottie.model.content.IL1Iii iL1Iii2) {
        super(c1750LLlI1, iL1Iii, iL1Iii2.ILil().toPaintCap(), iL1Iii2.m3685iILLL1().toPaintJoin(), iL1Iii2.m3684L11I(), iL1Iii2.ILL(), iL1Iii2.m3686lIiI(), iL1Iii2.m3682IiL(), iL1Iii2.I1I());
        this.f23431iIlLiL = new LongSparseArray();
        this.f23429I11li1 = new LongSparseArray();
        this.f2353lL = new RectF();
        this.f2352lIlii = iL1Iii2.m3688il();
        this.f23428I11L = iL1Iii2.m3687lLi1LL();
        this.f23430iIi1 = iL1Iii2.m3680ILl();
        this.f23432llliI = (int) (c1750LLlI1.m3814LLlI1().m3652IL() / 32.0f);
        IL1Iii IL1Iii2 = iL1Iii2.Ilil().IL1Iii();
        this.f2354l = IL1Iii2;
        IL1Iii2.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii2);
        IL1Iii IL1Iii3 = iL1Iii2.m3683Ll1().IL1Iii();
        this.f23551 = IL1Iii3;
        IL1Iii3.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii3);
        IL1Iii IL1Iii4 = iL1Iii2.m3681IL().IL1Iii();
        this.f2350LlLLL = IL1Iii4;
        IL1Iii4.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii4);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final LinearGradient m2770Ll1() {
        long jILL = ILL();
        LinearGradient linearGradient = (LinearGradient) this.f23431iIlLiL.get(jILL);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f23551.mo16391IiL();
        PointF pointF2 = (PointF) this.f2350LlLLL.mo16391IiL();
        IL il2 = (IL) this.f2354l.mo16391IiL();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m2772il(il2.IL1Iii()), il2.ILil(), Shader.TileMode.CLAMP);
        this.f23431iIlLiL.put(jILL, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final RadialGradient m2771lIiI() {
        long jILL = ILL();
        RadialGradient radialGradient = (RadialGradient) this.f23429I11li1.get(jILL);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f23551.mo16391IiL();
        PointF pointF2 = (PointF) this.f2350LlLLL.mo16391IiL();
        IL il2 = (IL) this.f2354l.mo16391IiL();
        int[] iArrM2772il = m2772il(il2.IL1Iii());
        float[] fArrILil = il2.ILil();
        RadialGradient radialGradient2 = new RadialGradient(pointF.x, pointF.y, (float) Math.hypot(pointF2.x - r7, pointF2.y - r8), iArrM2772il, fArrILil, Shader.TileMode.CLAMP);
        this.f23429I11li1.put(jILL, radialGradient2);
        return radialGradient2;
    }

    @Override // p075L11I.IL1Iii, p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        super.mo2379lLi1LL(obj, i1i);
        if (obj == L1l.f3591LIll) {
            lIlii lilii = this.f2351lIII;
            if (lilii != null) {
                this.f2292lLi1LL.m3724(lilii);
            }
            if (i1i == null) {
                this.f2351lIII = null;
                return;
            }
            lIlii lilii2 = new lIlii(i1i);
            this.f2351lIII = lilii2;
            lilii2.IL1Iii(this);
            this.f2292lLi1LL.m3713L11I(this.f2351lIII);
        }
    }
}
