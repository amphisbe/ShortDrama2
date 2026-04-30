package p075L11I;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.content.ShapeStroke;
import iIlLiL.I1I;
import p247il.IL1Iii;
import p247il.ILil;
import p247il.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I11li1 extends IL1Iii {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final IL1Iii f23363I11li1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final String f23364iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final boolean f23365iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final com.airbnb.lottie.model.layer.IL1Iii f2282lIlii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public IL1Iii f2283lL;

    @Override // p075L11I.IL1Iii, p075L11I.lLi1LL
    public void I1I(Canvas canvas, Matrix matrix, int i) {
        if (this.f23365iIlLiL) {
            return;
        }
        this.f2288L11I.setColor(((ILil) this.f23363I11li1).LlLI1());
        IL1Iii iL1Iii = this.f2283lL;
        if (iL1Iii != null) {
            this.f2288L11I.setColorFilter((ColorFilter) iL1Iii.mo16391IiL());
        }
        super.I1I(canvas, matrix, i);
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f23364iIi1;
    }

    public I11li1(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, ShapeStroke shapeStroke) {
        super(c1750LLlI1, iL1Iii, shapeStroke.ILil().toPaintCap(), shapeStroke.Ilil().toPaintJoin(), shapeStroke.m3701iILLL1(), shapeStroke.m3700L11I(), shapeStroke.m3703il(), shapeStroke.m3702lLi1LL(), shapeStroke.m3698IL());
        this.f2282lIlii = iL1Iii;
        this.f23364iIi1 = shapeStroke.m3699IiL();
        this.f23365iIlLiL = shapeStroke.ILL();
        IL1Iii IL1Iii2 = shapeStroke.I1I().IL1Iii();
        this.f23363I11li1 = IL1Iii2;
        IL1Iii2.IL1Iii(this);
        iL1Iii.m3713L11I(IL1Iii2);
    }

    @Override // p075L11I.IL1Iii, p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        super.mo2379lLi1LL(obj, i1i);
        if (obj == L1l.f24575ILil) {
            this.f23363I11li1.m16389ILl(i1i);
            return;
        }
        if (obj == L1l.f3586IIi) {
            IL1Iii iL1Iii = this.f2283lL;
            if (iL1Iii != null) {
                this.f2282lIlii.m3724(iL1Iii);
            }
            if (i1i == null) {
                this.f2283lL = null;
                return;
            }
            lIlii lilii = new lIlii(i1i);
            this.f2283lL = lilii;
            lilii.IL1Iii(this);
            this.f2282lIlii.m3713L11I(this.f23363I11li1);
        }
    }
}
