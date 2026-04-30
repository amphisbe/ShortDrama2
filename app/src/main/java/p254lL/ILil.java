package p254lL;

import I11li1.C1153il;
import android.app.Activity;
import android.content.Context;
import com.android.billingclient.api.ProductDetails;
import com.anjlab.android.iab.v3.PurchaseInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ILil {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ILil f19917lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public C1153il f33661IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Context f33662ILil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public HashMap f33660I1I = new HashMap();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f19918IL = "";

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f33663Ilil = "";

    public class IL1Iii implements C1153il.iIi1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ C1153il.iIi1 f33665IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f33666ILil;

        public IL1Iii(C1153il.iIi1 iii1, String str) {
            this.f33665IL1Iii = iii1;
            this.f33666ILil = str;
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsError(String str) {
            C1153il.iIi1 iii1 = this.f33665IL1Iii;
            if (iii1 != null) {
                iii1.onSkuDetailsError(str);
            }
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsResponse(List list) {
            if (list == null || list.size() == 0) {
                C1153il.iIi1 iii1 = this.f33665IL1Iii;
                if (iii1 != null) {
                    iii1.onSkuDetailsError("error");
                    return;
                }
                return;
            }
            if (list.get(0) != null) {
                ILil.this.f33660I1I.put(this.f33666ILil, (ProductDetails) list.get(0));
            }
            C1153il.iIi1 iii12 = this.f33665IL1Iii;
            if (iii12 != null) {
                iii12.onSkuDetailsResponse(list);
            }
        }
    }

    /* JADX INFO: renamed from: 丨lL.ILil$ILil, reason: collision with other inner class name */
    public class C1141ILil implements C1153il.iIi1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ C1153il.iIi1 f33668IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f33669ILil;

        public C1141ILil(C1153il.iIi1 iii1, ArrayList arrayList) {
            this.f33668IL1Iii = iii1;
            this.f33669ILil = arrayList;
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsError(String str) {
            C1153il.iIi1 iii1 = this.f33668IL1Iii;
            if (iii1 != null) {
                iii1.onSkuDetailsError(str);
            }
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsResponse(List list) {
            if (list == null || list.size() == 0) {
                C1153il.iIi1 iii1 = this.f33668IL1Iii;
                if (iii1 != null) {
                    iii1.onSkuDetailsError("error");
                    return;
                }
                return;
            }
            for (String str : this.f33669ILil) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ProductDetails productDetails = (ProductDetails) it.next();
                    if (str.equals(productDetails.getProductId())) {
                        ILil.this.f33660I1I.put(str, productDetails);
                    }
                }
            }
            C1153il.iIi1 iii12 = this.f33668IL1Iii;
            if (iii12 != null) {
                iii12.onSkuDetailsResponse(list);
            }
        }
    }

    public static ILil Ilil() {
        if (f19917lLi1LL == null) {
            synchronized (ILil.class) {
                try {
                    if (f19917lLi1LL == null) {
                        f19917lLi1LL = new ILil();
                    }
                } finally {
                }
            }
        }
        return f19917lLi1LL;
    }

    public void I1I(String str, C1153il.lIlii lilii) {
        C1153il c1153il = this.f33661IL1Iii;
        if (c1153il == null) {
            return;
        }
        c1153il.m39LIll(str, lilii);
    }

    public void ILL(ArrayList arrayList, C1153il.iIi1 iii1) {
        C1153il c1153il = this.f33661IL1Iii;
        if (c1153il == null) {
            return;
        }
        c1153il.m34ILLIi(arrayList, new C1141ILil(iii1, arrayList));
    }

    public boolean ILil() {
        return this.f33661IL1Iii != null && C1153il.m14LlLiLL(this.f33662ILil) && this.f33661IL1Iii.m35I() && this.f33661IL1Iii.iI();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m16437ILl(C1153il.lIlii lilii) {
        C1153il c1153il = this.f33661IL1Iii;
        if (c1153il == null) {
            return;
        }
        c1153il.L1iI1(lilii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m16438IL() {
        C1153il c1153il = this.f33661IL1Iii;
        if (c1153il != null) {
            c1153il.m50lIIiIlL();
            this.f33661IL1Iii = null;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ProductDetails m16439IiL(String str) {
        return (ProductDetails) this.f33660I1I.get(str);
    }

    public void Lil(Activity activity, String str) {
        C1153il c1153il = this.f33661IL1Iii;
        if (c1153il == null) {
            return;
        }
        this.f33663Ilil = "subs";
        this.f19918IL = str;
        c1153il.ILI1Ll(activity, str);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m16441L11I(String str, C1153il.iIi1 iii1) {
        C1153il c1153il = this.f33661IL1Iii;
        if (c1153il == null) {
            return;
        }
        c1153il.m41iI1iI(str, new IL1Iii(iii1, str));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m16442iILLL1() {
        return new ArrayList(this.f33660I1I.values());
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public List m16443lIiI() {
        C1153il c1153il = this.f33661IL1Iii;
        return c1153il == null ? new ArrayList() : c1153il.m56i11i();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m16444lLi1LL() {
        return this.f19918IL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public PurchaseInfo m16445il(String str) {
        C1153il c1153il = this.f33661IL1Iii;
        if (c1153il == null) {
            return null;
        }
        return c1153il.m32I1L11L(str);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m16440Ll1(Context context, C1153il.llL1ii lll1ii) {
        Context applicationContext = context.getApplicationContext();
        this.f33662ILil = applicationContext;
        if (this.f33661IL1Iii == null) {
            this.f33661IL1Iii = C1153il.l1Lll(applicationContext, "", lll1ii);
        }
        this.f33661IL1Iii.m38LIl();
    }
}
