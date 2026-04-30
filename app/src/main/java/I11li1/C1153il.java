package I11li1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.work.PeriodicWorkRequest;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.anjlab.android.iab.v3.PurchaseInfo;
import com.facebook.appevents.internal.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: I11li1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class C1153il extends I11li1.IL1Iii {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Date f20999ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final Date f22Ll1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public BillingClient f21000I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f21001ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public I11li1.ILil f21002Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f23IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f24IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f25L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public llL1ii f26iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public I11li1.ILil f27lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Handler f28il;

    /* JADX INFO: renamed from: I11li1.丨il$I1I */
    public class I1I implements iIi1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ iIi1 f21003IL1Iii;

        public I1I(iIi1 iii1) {
            this.f21003IL1Iii = iii1;
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsError(String str) {
            C1153il.this.Liil1L1l(str, this.f21003IL1Iii);
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsResponse(List list) {
            iIi1 iii1;
            if (list == null || (iii1 = this.f21003IL1Iii) == null) {
                return;
            }
            C1153il.this.LL(list, iii1);
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$IL1Iii */
    public class IL1Iii implements lIlii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f21005IL1Iii;

        public IL1Iii(String str) {
            this.f21005IL1Iii = str;
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesError() {
            C1153il.this.iIilII1(this.f21005IL1Iii);
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesSuccess() {
            C1153il.this.iIilII1(this.f21005IL1Iii);
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$ILL */
    public class ILL implements lIlii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ lIlii f21007IL1Iii;

        public ILL(lIlii lilii) {
            this.f21007IL1Iii = lilii;
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesError() {
            C1153il.this.LI11(this.f21007IL1Iii);
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesSuccess() {
            C1153il.this.LiL1(this.f21007IL1Iii);
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$ILil */
    public class ILil implements ConsumeResponseListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f21010IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ lIlii f21011ILil;

        public ILil(String str, lIlii lilii) {
            this.f21010IL1Iii = str;
            this.f21011ILil = lilii;
        }

        @Override // com.android.billingclient.api.ConsumeResponseListener
        public void onConsumeResponse(BillingResult billingResult, String str) {
            if (billingResult.getResponseCode() != 0) {
                C1153il.this.m57i11LL(111, new Exception(billingResult.getDebugMessage()));
                C1153il.this.LI11(this.f21011ILil);
            } else {
                C1153il.this.f21002Ilil.iIi1(this.f21010IL1Iii);
                C1153il.this.LiL1(this.f21011ILil);
            }
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C1154ILl implements ProductDetailsResponseListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Activity f21013IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f21014ILil;

        public C1154ILl(Activity activity, String str) {
            this.f21013IL1Iii = activity;
            this.f21014ILil = str;
        }

        @Override // com.android.billingclient.api.ProductDetailsResponseListener
        public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
            if (billingResult.getResponseCode() == 0) {
                if (queryProductDetailsResult.getProductDetailsList() == null || queryProductDetailsResult.getProductDetailsList().isEmpty()) {
                    C1153il.this.m57i11LL(101, null);
                } else {
                    C1153il.this.m49iILiiLl(this.f21013IL1Iii, queryProductDetailsResult.getProductDetailsList().get(0), this.f21014ILil);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$I丨L, reason: invalid class name */
    public class IL implements ProductDetailsResponseListener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ ArrayList f21015I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ArrayList f21016IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ iIi1 f21017ILil;

        public IL(ArrayList arrayList, iIi1 iii1, ArrayList arrayList2) {
            this.f21016IL1Iii = arrayList;
            this.f21017ILil = iii1;
            this.f21015I1I = arrayList2;
        }

        @Override // com.android.billingclient.api.ProductDetailsResponseListener
        public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
            int responseCode = billingResult.getResponseCode();
            if (responseCode != 0) {
                C1153il.this.m57i11LL(responseCode, null);
                C1153il.this.Liil1L1l(String.format(Locale.US, "Failed to retrieve info for %d products, %d", Integer.valueOf(this.f21015I1I.size()), Integer.valueOf(responseCode)), this.f21017ILil);
                return;
            }
            if (queryProductDetailsResult.getProductDetailsList() != null && queryProductDetailsResult.getProductDetailsList().size() > 0) {
                Iterator<ProductDetails> it = queryProductDetailsResult.getProductDetailsList().iterator();
                while (it.hasNext()) {
                    try {
                        this.f21016IL1Iii.add(it.next());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            C1153il.this.LL(this.f21016IL1Iii, this.f21017ILil);
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$I丨iL, reason: invalid class name */
    public class IiL implements BillingClientStateListener {
        public IiL() {
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingServiceDisconnected() {
            if (C1153il.this.iI()) {
                return;
            }
            C1153il.this.m48i1I1I1l();
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingSetupFinished(BillingResult billingResult) {
            if (billingResult.getResponseCode() == 0) {
                C1153il.this.f21001ILil = 1000L;
                if (!C1153il.this.f25L11I) {
                    new LlLI1(C1153il.this, null).execute(new Void[0]);
                    return;
                }
                return;
            }
            C1153il.this.m48i1I1I1l();
            C1153il.this.m57i11LL(billingResult.getResponseCode(), new Throwable(billingResult.getDebugMessage()));
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$Lil */
    public class Lil implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Activity f31L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ String f32LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ProductDetails f33ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f34;

        @Override // java.lang.Runnable
        public void run() {
            PurchaseInfo purchaseInfoM32I1L11L;
            List<BillingFlowParams.ProductDetailsParams> listAsList = Arrays.asList(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(this.f33ill).setOfferToken(this.f33ill.getProductType().equals("inapp") ? this.f33ill.getOneTimePurchaseOfferDetails().getOfferToken() : this.f33ill.getSubscriptionOfferDetails().get(0).getOfferToken()).build());
            BillingFlowParams.Builder builderNewBuilder = BillingFlowParams.newBuilder();
            builderNewBuilder.setProductDetailsParamsList(listAsList);
            if (!TextUtils.isEmpty(this.f34) && (purchaseInfoM32I1L11L = C1153il.this.m32I1L11L(this.f34)) != null) {
                builderNewBuilder.setSubscriptionUpdateParams(BillingFlowParams.SubscriptionUpdateParams.newBuilder().setOldPurchaseToken(purchaseInfoM32I1L11L.f3742LlIl.f24699LLL).build());
            }
            if (C1153il.this.f21000I1I.launchBillingFlow(this.f31L11, builderNewBuilder.build()).getResponseCode() == 7) {
                C1153il.this.m53li11(this.f32LlIl);
            }
        }

        public Lil(ProductDetails productDetails, String str, Activity activity, String str2) {
            this.f33ill = productDetails;
            this.f34 = str;
            this.f31L11 = activity;
            this.f32LlIl = str2;
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$LlLI1 */
    public class LlLI1 extends AsyncTask {
        public LlLI1() {
        }

        public /* synthetic */ LlLI1(C1153il c1153il, iILLL1 iilll1) {
            this();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            if (C1153il.this.m45iiIIi11()) {
                return Boolean.FALSE;
            }
            C1153il.this.L1iI1(null);
            return Boolean.TRUE;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            C1153il.this.f25L11I = true;
            if (bool.booleanValue()) {
                C1153il.this.m541();
                if (C1153il.this.f26iILLL1 != null) {
                    C1153il.this.f26iILLL1.onPurchaseHistoryRestored();
                }
            }
            if (C1153il.this.f26iILLL1 != null) {
                C1153il.this.f26iILLL1.onBillingInitialized();
            }
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$Ll丨1, reason: invalid class name */
    public class Ll1 implements lIlii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ lIlii f21020IL1Iii;

        public Ll1(lIlii lilii) {
            this.f21020IL1Iii = lilii;
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesError() {
            C1153il.this.LI11(this.f21020IL1Iii);
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesSuccess() {
            C1153il.this.LI11(this.f21020IL1Iii);
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements Runnable {
        public L11I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1153il.this.m38LIl();
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$iIi1 */
    public interface iIi1 {
        void onSkuDetailsError(String str);

        void onSkuDetailsResponse(List<ProductDetails> list);
    }

    /* JADX INFO: renamed from: I11li1.丨il$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements PurchasesUpdatedListener {
        public iILLL1() {
        }

        @Override // com.android.billingclient.api.PurchasesUpdatedListener
        public void onPurchasesUpdated(BillingResult billingResult, List list) {
            int responseCode = billingResult.getResponseCode();
            if (responseCode == 0) {
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C1153il.this.i1((Purchase) it.next());
                    }
                    return;
                }
                return;
            }
            if (responseCode == 7) {
                String strM33IIiI = C1153il.this.m33IIiI();
                if (!TextUtils.isEmpty(strM33IIiI)) {
                    C1153il.this.m53li11(strM33IIiI.split(":")[1]);
                    C1153il.this.m43iI1LI(null);
                    return;
                } else {
                    C1153il.this.L1iI1(null);
                    return;
                }
            }
            C1153il.this.m57i11LL(responseCode, new Throwable("BillingClient.BillingResponseCode " + billingResult.getDebugMessage()));
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$lIi丨I, reason: invalid class name */
    public class lIiI implements lIlii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ lIlii f21024IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ lIlii f21025ILil;

        public lIiI(lIlii lilii, lIlii lilii2) {
            this.f21024IL1Iii = lilii;
            this.f21025ILil = lilii2;
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesError() {
            C1153il c1153il = C1153il.this;
            c1153il.lL("subs", c1153il.f27lLi1LL, this.f21025ILil);
        }

        @Override // I11li1.C1153il.lIlii
        public void onPurchasesSuccess() {
            C1153il c1153il = C1153il.this;
            c1153il.lL("subs", c1153il.f27lLi1LL, this.f21024IL1Iii);
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$lI丨lii, reason: invalid class name */
    public interface lIlii {
        void onPurchasesError();

        void onPurchasesSuccess();
    }

    /* JADX INFO: renamed from: I11li1.丨il$ll丨L1ii, reason: invalid class name */
    public interface llL1ii {
        void onBillingError(int i, Throwable th);

        void onBillingInitialized();

        void onProductPurchased(String str, PurchaseInfo purchaseInfo);

        void onPurchaseHistoryRestored();
    }

    /* JADX INFO: renamed from: I11li1.丨il$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements AcknowledgePurchaseResponseListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Purchase f21026IL1Iii;

        public lLi1LL(Purchase purchase) {
            this.f21026IL1Iii = purchase;
        }

        @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
        public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
            if (billingResult.getResponseCode() == 0) {
                C1153il.this.m51l(this.f21026IL1Iii);
            } else {
                C1153il.this.m57i11LL(115, null);
            }
        }
    }

    /* JADX INFO: renamed from: I11li1.丨il$丨il, reason: invalid class name and collision with other inner class name */
    public class C0000il implements PurchasesResponseListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ I11li1.ILil f21029IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ lIlii f21030ILil;

        public C0000il(I11li1.ILil iLil, lIlii lilii) {
            this.f21029IL1Iii = iLil;
            this.f21030ILil = lilii;
        }

        @Override // com.android.billingclient.api.PurchasesResponseListener
        public void onQueryPurchasesResponse(BillingResult billingResult, List list) {
            if (billingResult.getResponseCode() != 0) {
                C1153il.this.LI11(this.f21030ILil);
                return;
            }
            this.f21029IL1Iii.m4IiL();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Purchase purchase = (Purchase) it.next();
                String originalJson = purchase.getOriginalJson();
                if (!TextUtils.isEmpty(originalJson)) {
                    try {
                        this.f21029IL1Iii.m9llL1ii(new JSONObject(originalJson).getString("productId"), originalJson, purchase.getSignature());
                    } catch (Exception e) {
                        C1153il.this.m57i11LL(100, e);
                        C1153il.this.LI11(this.f21030ILil);
                    }
                }
            }
            C1153il.this.LiL1(this.f21030ILil);
        }
    }

    public static C1153il l1Lll(Context context, String str, llL1ii lll1ii) {
        return I1IILIIL(context, str, null, lll1ii);
    }

    public boolean ILI1Ll(Activity activity, String str) {
        return ill1LI1l(activity, null, str, "subs");
    }

    public final boolean ill1LI1l(Activity activity, String str, String str2, String str3) {
        if (!iI() || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            if (!iI()) {
                m48i1I1I1l();
            }
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            m57i11LL(106, null);
            return false;
        }
        try {
            String str4 = str3 + ":" + str2;
            if (!str3.equals("subs")) {
                str4 = str4 + ":" + UUID.randomUUID().toString();
            }
            m43iI1LI(str4);
            this.f21000I1I.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(Arrays.asList(QueryProductDetailsParams.Product.newBuilder().setProductId(str2).setProductType(str3).build())).build(), new C1154ILl(activity, str));
            return true;
        } catch (Exception e) {
            m57i11LL(110, e);
            return false;
        }
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final boolean m551iIl(String str, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(this.f23IL)) {
                return true;
            }
            return I11li1.ILL.I1I(str, this.f23IL, str2, str3);
        } catch (Exception unused) {
            return false;
        }
    }

    public static C1153il I1IILIIL(Context context, String str, String str2, llL1ii lll1ii) {
        return new C1153il(context, str, str2, lll1ii, false);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static Intent m31() {
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        return intent;
    }

    public boolean I1(String str) {
        return this.f27lLi1LL.Lil(str);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public PurchaseInfo m32I1L11L(String str) {
        return m40LlIl(str, this.f27lLi1LL);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String m33IIiI() {
        return Ilil(I1I() + ".purchase.last.v2_6", null);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m34ILLIi(ArrayList arrayList, iIi1 iii1) {
        LLL(arrayList, "subs", iii1);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m35I() {
        return this.f21000I1I != null;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final boolean m36IIi(PurchaseInfo purchaseInfo) {
        int iIndexOf;
        if (this.f24IiL == null || purchaseInfo.f3742LlIl.f3736LlIl.before(f20999ILL) || purchaseInfo.f3742LlIl.f3736LlIl.after(f22Ll1)) {
            return true;
        }
        String str = purchaseInfo.f3742LlIl.f3738ill;
        return str != null && str.trim().length() != 0 && (iIndexOf = purchaseInfo.f3742LlIl.f3738ill.indexOf(46)) > 0 && purchaseInfo.f3742LlIl.f3738ill.substring(0, iIndexOf).compareTo(this.f24IiL) == 0;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public PurchaseInfo m37L11(String str) {
        return m40LlIl(str, this.f21002Ilil);
    }

    public void L1iI1(lIlii lilii) {
        lL("inapp", this.f21002Ilil, new lIiI(new ILL(lilii), new Ll1(lilii)));
    }

    public final void LI11(final lIlii lilii) {
        Handler handler;
        if (lilii == null || (handler = this.f28il) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: I11li1.I丨iL
            @Override // java.lang.Runnable
            public final void run() {
                lilii.onPurchasesError();
            }
        });
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public void m38LIl() {
        BillingClient billingClient = this.f21000I1I;
        if (billingClient == null || billingClient.isReady()) {
            return;
        }
        this.f21000I1I.startConnection(new IiL());
    }

    public final void LL(final List list, final iIi1 iii1) {
        Handler handler;
        if (iii1 == null || (handler = this.f28il) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: I11li1.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                iii1.onSkuDetailsResponse(list);
            }
        });
    }

    public final void LLL(ArrayList arrayList, String str, iIi1 iii1) {
        BillingClient billingClient = this.f21000I1I;
        if (billingClient == null || !billingClient.isReady()) {
            Liil1L1l("Failed to call getSkuDetails. Service may not be connected", iii1);
            return;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            Liil1L1l("Empty products list", iii1);
            return;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(str).build());
            }
            this.f21000I1I.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(arrayList2).build(), new IL(new ArrayList(), iii1, arrayList));
        } catch (Exception e) {
            m57i11LL(112, e);
            Liil1L1l(e.getLocalizedMessage(), iii1);
        }
    }

    public final void LiL1(final lIlii lilii) {
        Handler handler;
        if (lilii == null || (handler = this.f28il) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: I11li1.l丨Li1LL
            @Override // java.lang.Runnable
            public final void run() {
                lilii.onPurchasesSuccess();
            }
        });
    }

    public final void Liil1L1l(final String str, final iIi1 iii1) {
        Handler handler;
        if (iii1 == null || (handler = this.f28il) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: I11li1.iI丨LLL1
            @Override // java.lang.Runnable
            public final void run() {
                iii1.onSkuDetailsError(str);
            }
        });
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m41iI1iI(String str, iIi1 iii1) {
        m52lliiI1(str, "subs", iii1);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final void m42iIl1il(final String str, final PurchaseInfo purchaseInfo) {
        Handler handler;
        if (this.f26iILLL1 == null || (handler = this.f28il) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: I11li1.L丨1丨1丨I
            @Override // java.lang.Runnable
            public final void run() {
                this.f17ill.f26iILLL1.onProductPurchased(str, purchaseInfo);
            }
        });
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final void m43iI1LI(String str) {
        m1iILLL1(I1I() + ".purchase.last.v2_6", str);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean m44iILilI(String str) {
        return this.f21002Ilil.Lil(str);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final boolean m45iiIIi11() {
        return m0IL(I1I() + ".products.restored.v2_6", false);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m46ili11(Context context) {
        this.f21000I1I = BillingClient.newBuilder(context).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).setListener(new iILLL1()).build();
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final void m48i1I1I1l() {
        this.f28il.postDelayed(new L11I(), this.f21001ILil);
        this.f21001ILil = Math.min(this.f21001ILil * 2, PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m52lliiI1(String str, String str2, iIi1 iii1) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        LLL(arrayList, str2, new I1I(iii1));
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final void m541() {
        m2lLi1LL(I1I() + ".products.restored.v2_6", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public List m56i11i() {
        return this.f27lLi1LL.m10il();
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final void m57i11LL(final int i, final Throwable th) {
        Handler handler;
        if (this.f26iILLL1 == null || (handler = this.f28il) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: I11li1.I1I
            @Override // java.lang.Runnable
            public final void run() {
                this.f10ill.f26iILLL1.onBillingError(i, th);
            }
        });
    }

    static {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2012, 11, 5);
        f20999ILL = calendar.getTime();
        calendar.set(2015, 6, 21);
        f22Ll1 = calendar.getTime();
    }

    public C1153il(Context context, String str, String str2, llL1ii lll1ii, boolean z) {
        super(context.getApplicationContext());
        this.f21001ILil = 1000L;
        this.f25L11I = false;
        this.f28il = new Handler(Looper.getMainLooper());
        this.f23IL = str;
        this.f26iILLL1 = lll1ii;
        this.f21002Ilil = new I11li1.ILil(IL1Iii(), ".products.cache.v2_6");
        this.f27lLi1LL = new I11li1.ILil(IL1Iii(), ".subscriptions.cache.v2_6");
        this.f24IiL = str2;
        m46ili11(context);
        if (z) {
            m38LIl();
        }
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static boolean m14LlLiLL(Context context) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(m31(), 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m39LIll(String str, lIlii lilii) {
        if (!iI()) {
            LI11(lilii);
        }
        try {
            PurchaseInfo purchaseInfoM40LlIl = m40LlIl(str, this.f21002Ilil);
            if (purchaseInfoM40LlIl != null && !TextUtils.isEmpty(purchaseInfoM40LlIl.f3742LlIl.f24699LLL)) {
                this.f21000I1I.consumeAsync(ConsumeParams.newBuilder().setPurchaseToken(purchaseInfoM40LlIl.f3742LlIl.f24699LLL).build(), new ILil(str, lilii));
            }
        } catch (Exception e) {
            m57i11LL(111, e);
            LI11(lilii);
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final PurchaseInfo m40LlIl(String str, I11li1.ILil iLil) {
        PurchaseInfo purchaseInfoM5Ll1 = iLil.m5Ll1(str);
        if (purchaseInfoM5Ll1 != null && !TextUtils.isEmpty(purchaseInfoM5Ll1.f3743ill)) {
            return purchaseInfoM5Ll1;
        }
        return null;
    }

    public final void i1(Purchase purchase) {
        if (purchase.getPurchaseState() == 1) {
            if (purchase.isAcknowledged()) {
                m51l(purchase);
            } else {
                this.f21000I1I.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build(), new lLi1LL(purchase));
            }
        }
    }

    public boolean iI() {
        if (m35I() && this.f21000I1I.isReady()) {
            return true;
        }
        return false;
    }

    public final void iIilII1(String str) {
        PurchaseInfo purchaseInfoM37L11 = m37L11(str);
        if (!m36IIi(purchaseInfoM37L11)) {
            m57i11LL(104, null);
        }
        if (this.f26iILLL1 != null) {
            if (purchaseInfoM37L11 == null) {
                purchaseInfoM37L11 = m32I1L11L(str);
            }
            m42iIl1il(str, purchaseInfoM37L11);
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String m47ill(JSONObject jSONObject) {
        String strM33IIiI = m33IIiI();
        if (!TextUtils.isEmpty(strM33IIiI) && strM33IIiI.startsWith("subs")) {
            return "subs";
        }
        if (jSONObject != null && jSONObject.has(Constants.GP_IAP_AUTORENEWING)) {
            return "subs";
        }
        return "inapp";
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final void m49iILiiLl(Activity activity, ProductDetails productDetails, String str) {
        this.f28il.post(new Lil(productDetails, str, activity, productDetails.getProductId()));
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m50lIIiIlL() {
        if (iI()) {
            this.f21000I1I.endConnection();
            this.f21000I1I = null;
        }
    }

    public final void lL(String str, I11li1.ILil iLil, lIlii lilii) {
        if (!iI()) {
            LI11(lilii);
            m48i1I1I1l();
        } else {
            this.f21000I1I.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(str).build(), new C0000il(iLil, lilii));
        }
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final void m51l(Purchase purchase) {
        I11li1.ILil iLil;
        String originalJson = purchase.getOriginalJson();
        String signature = purchase.getSignature();
        try {
            JSONObject jSONObject = new JSONObject(originalJson);
            String string = jSONObject.getString("productId");
            if (m551iIl(string, originalJson, signature)) {
                if (m47ill(jSONObject).equals("subs")) {
                    iLil = this.f27lLi1LL;
                } else {
                    iLil = this.f21002Ilil;
                }
                iLil.m9llL1ii(string, originalJson, signature);
                if (this.f26iILLL1 != null) {
                    m42iIl1il(string, new PurchaseInfo(originalJson, signature, m33IIiI()));
                }
            } else {
                m57i11LL(102, null);
            }
        } catch (Exception e) {
            m57i11LL(110, e);
        }
        m43iI1LI(null);
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m53li11(String str) {
        if (!m44iILilI(str) && !I1(str)) {
            L1iI1(new IL1Iii(str));
        } else {
            iIilII1(str);
        }
    }
}
