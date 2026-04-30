package LL1IL;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.R$id;
import com.bigkoo.pickerview.R$layout;
import com.bigkoo.pickerview.R$string;
import com.smartdigimkt.o1.b;
import java.text.ParseException;
import java.util.Calendar;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil extends IL1Iii implements View.OnClickListener {

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public I1I f22693iI;

    public ILil(p2851.IL1Iii iL1Iii) {
        super(iL1Iii.f20962L111);
        this.f1509IIiI = iL1Iii;
        I11L(iL1Iii.f20962L111);
    }

    @Override // LL1IL.IL1Iii
    /* JADX INFO: renamed from: IL丨丨l */
    public boolean mo2170ILl() {
        return this.f1509IIiI.f20954I1L11L;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m2180LlLLL() {
        this.f22693iI.llI(this.f1509IIiI.f34485ILL);
        this.f22693iI.I11L(this.f1509IIiI.f20966Ll1);
    }

    public final void llliI(LinearLayout linearLayout) {
        int i;
        p2851.IL1Iii iL1Iii = this.f1509IIiI;
        this.f22693iI = new I1I(linearLayout, iL1Iii.f20971iILLL1, iL1Iii.f34488LL1IL, iL1Iii.f20961L11);
        this.f1509IIiI.getClass();
        this.f22693iI.m2160lIII(this.f1509IIiI.f20957ILl);
        p2851.IL1Iii iL1Iii2 = this.f1509IIiI;
        int i2 = iL1Iii2.f34485ILL;
        if (i2 != 0 && (i = iL1Iii2.f20966Ll1) != 0 && i2 <= i) {
            m2180LlLLL();
        }
        p2851.IL1Iii iL1Iii3 = this.f1509IIiI;
        Calendar calendar = iL1Iii3.f20968L11I;
        if (calendar == null || iL1Iii3.f20983il == null) {
            if (calendar == null) {
                Calendar calendar2 = iL1Iii3.f20983il;
                if (calendar2 != null && calendar2.get(1) > 2100) {
                    throw new IllegalArgumentException("The endDate should not be later than 2100");
                }
                m21841();
            } else {
                if (calendar.get(1) < 1900) {
                    throw new IllegalArgumentException("The startDate can not as early as 1900");
                }
                m21841();
            }
        } else {
            if (calendar.getTimeInMillis() > this.f1509IIiI.f20983il.getTimeInMillis()) {
                throw new IllegalArgumentException("startDate can't be later than endDate");
            }
            m21841();
        }
        m2181lIII();
        I1I i1i = this.f22693iI;
        p2851.IL1Iii iL1Iii4 = this.f1509IIiI;
        i1i.m2165l(iL1Iii4.f34490Lil, iL1Iii4.f34491LlLI1, iL1Iii4.f20978llL1ii, iL1Iii4.f20977lIlii, iL1Iii4.f34493iIi1, iL1Iii4.f34495iIlLiL);
        I1I i1i2 = this.f22693iI;
        p2851.IL1Iii iL1Iii5 = this.f1509IIiI;
        i1i2.m2163iILLl(iL1Iii5.f34482I11li1, iL1Iii5.f20984lL, iL1Iii5.f34481I11L, iL1Iii5.f34497llliI, iL1Iii5.f20985l, iL1Iii5.f209881);
        this.f22693iI.llliI(this.f1509IIiI.f20972ili11);
        this.f22693iI.m2162llL1ii(this.f1509IIiI.f20963LIl);
        iIi1(this.f1509IIiI.f20956ILLIi);
        this.f22693iI.iIlLiL(this.f1509IIiI.f20975lIiI);
        this.f22693iI.I11li1(this.f1509IIiI.f20980lliiI1);
        this.f22693iI.m2164lL(this.f1509IIiI.f34492i1);
        this.f22693iI.m21681(this.f1509IIiI.f20970iI1iI);
        this.f22693iI.m2157L1l(this.f1509IIiI.f20965LlIl);
        this.f22693iI.m2159l1IIi1(this.f1509IIiI.f20955IIiI);
        this.f22693iI.LlLI1(this.f1509IIiI.f20981li11);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m2182lL() {
        p2851.IL1Iii iL1Iii = this.f1509IIiI;
        Calendar calendar = iL1Iii.f20968L11I;
        if (calendar == null || iL1Iii.f20983il == null) {
            if (calendar != null) {
                iL1Iii.f20960IiL = calendar;
                return;
            }
            Calendar calendar2 = iL1Iii.f20983il;
            if (calendar2 != null) {
                iL1Iii.f20960IiL = calendar2;
                return;
            }
            return;
        }
        Calendar calendar3 = iL1Iii.f20960IiL;
        if (calendar3 == null || calendar3.getTimeInMillis() < this.f1509IIiI.f20968L11I.getTimeInMillis() || this.f1509IIiI.f20960IiL.getTimeInMillis() > this.f1509IIiI.f20983il.getTimeInMillis()) {
            p2851.IL1Iii iL1Iii2 = this.f1509IIiI;
            iL1Iii2.f20960IiL = iL1Iii2.f20968L11I;
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m2183l() {
        if (this.f1509IIiI.f34484IL1Iii != null) {
            try {
                this.f1509IIiI.f34484IL1Iii.IL1Iii(I1I.f22671iIlLiL.parse(this.f22693iI.Lil()), this.f22691iIilII1);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m21841() {
        I1I i1i = this.f22693iI;
        p2851.IL1Iii iL1Iii = this.f1509IIiI;
        i1i.m2156L111(iL1Iii.f20968L11I, iL1Iii.f20983il);
        m2182lL();
    }

    public final void I11L(Context context) {
        String string;
        String string2;
        String str;
        m2177llL1ii();
        m2175lIiI();
        m2172Ll1();
        this.f1509IIiI.getClass();
        LayoutInflater.from(context).inflate(R$layout.pickerview_time, this.f1519);
        TextView textView = (TextView) m2173L11I(R$id.tvTitle);
        RelativeLayout relativeLayout = (RelativeLayout) m2173L11I(R$id.rv_topbar);
        Button button = (Button) m2173L11I(R$id.btnSubmit);
        Button button2 = (Button) m2173L11I(R$id.btnCancel);
        button.setTag(b.Q3);
        button2.setTag(b.P3);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        if (TextUtils.isEmpty(this.f1509IIiI.f20987LLlI1)) {
            string = context.getResources().getString(R$string.pickerview_submit);
        } else {
            string = this.f1509IIiI.f20987LLlI1;
        }
        button.setText(string);
        if (TextUtils.isEmpty(this.f1509IIiI.f20986)) {
            string2 = context.getResources().getString(R$string.pickerview_cancel);
        } else {
            string2 = this.f1509IIiI.f20986;
        }
        button2.setText(string2);
        if (TextUtils.isEmpty(this.f1509IIiI.f34496llI)) {
            str = "";
        } else {
            str = this.f1509IIiI.f34496llI;
        }
        textView.setText(str);
        button.setTextColor(this.f1509IIiI.f20974l1IIi1);
        button2.setTextColor(this.f1509IIiI.f20967L1l);
        textView.setTextColor(this.f1509IIiI.f20982iILLl);
        relativeLayout.setBackgroundColor(this.f1509IIiI.f20964LIll);
        button.setTextSize(this.f1509IIiI.f20973ill);
        button2.setTextSize(this.f1509IIiI.f20973ill);
        textView.setTextSize(this.f1509IIiI.f20989);
        LinearLayout linearLayout = (LinearLayout) m2173L11I(R$id.timepicker);
        linearLayout.setBackgroundColor(this.f1509IIiI.f20958IIi);
        llliI(linearLayout);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m2181lIII() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = this.f1509IIiI.f20960IiL;
        if (calendar2 == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            i = calendar.get(1);
            i2 = calendar.get(2);
            i3 = calendar.get(5);
            i4 = calendar.get(11);
            i5 = calendar.get(12);
            i6 = calendar.get(13);
        } else {
            i = calendar2.get(1);
            i2 = this.f1509IIiI.f20960IiL.get(2);
            i3 = this.f1509IIiI.f20960IiL.get(5);
            i4 = this.f1509IIiI.f20960IiL.get(11);
            i5 = this.f1509IIiI.f20960IiL.get(12);
            i6 = this.f1509IIiI.f20960IiL.get(13);
        }
        this.f22693iI.LL1IL(i, i2, i3, i4, i5, i6);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        String str = (String) view.getTag();
        if (str.equals(b.Q3)) {
            m2183l();
        } else if (str.equals(b.P3) && (onClickListener = this.f1509IIiI.f34486ILil) != null) {
            onClickListener.onClick(view);
        }
        m2178lLi1LL();
    }
}
