package p081LllI;

import LI.ILil;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import net.nightwhistler.htmlspanner.style.Style;
import org.htmlcleaner.lL;

/* JADX INFO: renamed from: L丨llI.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Stack f23507IL1Iii = new Stack();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Set f23508ILil = new HashSet();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Map f23506I1I = new HashMap();

    /* JADX INFO: renamed from: L丨llI.iI丨LLL1$IL1Iii */
    public class IL1Iii implements lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f23509I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Object f23510IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f23511ILil;

        public IL1Iii(Object obj, int i, int i2) {
            this.f23510IL1Iii = obj;
            this.f23511ILil = i;
            this.f23509I1I = i2;
        }

        @Override // p081LllI.lLi1LL
        public void IL1Iii(IL il2, SpannableStringBuilder spannableStringBuilder) {
            spannableStringBuilder.setSpan(this.f23510IL1Iii, this.f23511ILil, this.f23509I1I, 33);
        }
    }

    public static String I1I(String str) {
        return str == null ? "" : str;
    }

    public void IL1Iii(IL il2, SpannableStringBuilder spannableStringBuilder) {
        while (!this.f23507IL1Iii.isEmpty()) {
            ((lLi1LL) this.f23507IL1Iii.pop()).IL1Iii(il2, spannableStringBuilder);
        }
    }

    public Style ILil(lL lLVar, Style style) {
        if (!this.f23506I1I.containsKey(lLVar)) {
            lLVar.mo15327IL();
            I1I(lLVar.ILL("id"));
            I1I(lLVar.ILL("class"));
            ArrayList arrayList = new ArrayList();
            for (ILil iLil : this.f23508ILil) {
                if (iLil.ILil(lLVar)) {
                    arrayList.add(iLil);
                }
            }
            arrayList.size();
            this.f23506I1I.put(lLVar, arrayList);
        }
        for (ILil iLil2 : (List) this.f23506I1I.get(lLVar)) {
            Objects.toString(iLil2);
            Style styleIL1Iii = iLil2.IL1Iii(style);
            Objects.toString(style);
            Objects.toString(styleIL1Iii);
            style = styleIL1Iii;
        }
        return style;
    }

    public void Ilil(Object obj, int i, int i2) {
        if (i2 <= i) {
            obj.getClass();
        } else {
            this.f23507IL1Iii.push(new IL1Iii(obj, i, i2));
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2864IL(lLi1LL lli1ll) {
        this.f23507IL1Iii.push(lli1ll);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2865lLi1LL(ILil iLil) {
        this.f23508ILil.add(iLil);
    }
}
