package I11li1;

import android.content.Context;
import android.text.TextUtils;
import com.anjlab.android.iab.v3.PurchaseInfo;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil extends IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f20997I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public HashMap f20998ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f12IL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final String m3ILl() {
        return m7lIiI() + ".version";
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m6L11I() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f20998ILil.keySet()) {
            PurchaseInfo purchaseInfo = (PurchaseInfo) this.f20998ILil.get(str);
            arrayList.add(str + ">>>>>" + purchaseInfo.f3743ill + ">>>>>" + purchaseInfo.f3744);
        }
        m1iILLL1(m7lIiI(), TextUtils.join("#####", arrayList));
        this.f12IL = Long.toString(new Date().getTime());
        m1iILLL1(m3ILl(), this.f12IL);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final String m7lIiI() {
        return I1I() + this.f20997I1I;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m8lIlii() {
        if (this.f12IL.equalsIgnoreCase(ILL())) {
            return;
        }
        this.f20998ILil.clear();
        LlLI1();
    }

    public String toString() {
        return TextUtils.join(", ", this.f20998ILil.keySet());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m10il() {
        return new ArrayList(this.f20998ILil.keySet());
    }

    public ILil(Context context, String str) {
        super(context);
        this.f20998ILil = new HashMap();
        this.f20997I1I = str;
        LlLI1();
    }

    public final String ILL() {
        return Ilil(m3ILl(), "0");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m4IiL() {
        m8lIlii();
        this.f20998ILil.clear();
        m6L11I();
    }

    public boolean Lil(String str) {
        m8lIlii();
        return this.f20998ILil.containsKey(str);
    }

    public final void LlLI1() {
        for (String str : Ilil(m7lIiI(), "").split(Pattern.quote("#####"))) {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(Pattern.quote(">>>>>"));
                if (strArrSplit.length > 2) {
                    this.f20998ILil.put(strArrSplit[0], new PurchaseInfo(strArrSplit[1], strArrSplit[2]));
                } else if (strArrSplit.length > 1) {
                    this.f20998ILil.put(strArrSplit[0], new PurchaseInfo(strArrSplit[1], null));
                }
            }
        }
        this.f12IL = ILL();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public PurchaseInfo m5Ll1(String str) {
        m8lIlii();
        if (this.f20998ILil.containsKey(str)) {
            return (PurchaseInfo) this.f20998ILil.get(str);
        }
        return null;
    }

    public void iIi1(String str) {
        m8lIlii();
        if (this.f20998ILil.containsKey(str)) {
            this.f20998ILil.remove(str);
            m6L11I();
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m9llL1ii(String str, String str2, String str3) {
        m8lIlii();
        if (!this.f20998ILil.containsKey(str)) {
            this.f20998ILil.put(str, new PurchaseInfo(str2, str3));
            m6L11I();
        }
    }
}
