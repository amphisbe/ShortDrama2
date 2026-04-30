package com.novelah.util;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.net.J2KCallBack;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.GetArticleShareUrlRequest;
import com.novelah.net.request.GetAticleShareInfoReq;
import com.novelah.net.request.SaveShareInfoReq;
import com.novelah.net.response.GetArticleShareUrlResponse;
import com.novelah.net.response.GetShareInfoItemBean;
import com.novelah.net.response.GetShareInfoResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$string;
import com.novelah.widget.dialog.l1Lll;
import com.novelah.widget.dialog.lI11lLL;
import java.util.List;

/* JADX INFO: renamed from: com.novelah.util.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LIll {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static String f28873I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Activity f28874IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static String f28875ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static List f28876Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean f13083IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Handler f13084iILLL1 = new IL1Iii();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static GetArticleShareUrlResponse f13085lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m8529il(String str, GetArticleShareUrlResponse getArticleShareUrlResponse, String str2, GetShareInfoResponse getShareInfoResponse) {
        str.getClass();
        switch (str) {
            case "System":
                if (getShareInfoResponse != null) {
                    new lI11lLL(f28874IL1Iii).m8795iILLL1(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getArticleShareUrlResponse.getType(), getShareInfoResponse.getState(), "", "");
                    break;
                }
                break;
            case "Wechat":
            case "WechatMoments":
                ILLIi.I1I(f28874IL1Iii, "This sharing method is not supported at this time");
                break;
            case "Telegram":
            case "Line":
            case "Zalo":
                if (getShareInfoResponse != null) {
                    new lI11lLL(f28874IL1Iii).IL1Iii(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), "", "", str);
                    break;
                }
                break;
            case "Copy":
                ((ClipboardManager) f28874IL1Iii.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, getArticleShareUrlResponse.getShareurl()));
                ILLIi.ILil(f28874IL1Iii, R$string.copy_success);
                break;
            case "Facebook":
                if (getShareInfoResponse != null) {
                    if (getShareInfoResponse.getItme() == null || getShareInfoResponse.getItme().size() <= 0) {
                        new lI11lLL(f28874IL1Iii).IL1Iii(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), "", "", MainConstant.FACEBOOK);
                    } else {
                        GetShareInfoItemBean getShareInfoItemBean = getShareInfoResponse.getItme().get(0);
                        try {
                            String strIL1Iii = IlLlL.ILil.IL1Iii(new String(Base64.decode(getShareInfoItemBean.getTesat(), 0)), f28874IL1Iii.getResources().getString(R$string.hello_world));
                            new lI11lLL(f28874IL1Iii).ILil(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), getShareInfoItemBean.getRemark(), getShareInfoItemBean.getUrl(), MainConstant.FACEBOOK, strIL1Iii.substring(3, strIL1Iii.length() - 5), getShareInfoItemBean.getSapp());
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    break;
                }
                break;
            case "Messenger":
                if (getShareInfoResponse != null) {
                    if (getShareInfoResponse.getItme() == null || getShareInfoResponse.getItme().size() <= 0) {
                        new lI11lLL(f28874IL1Iii).IL1Iii(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), "", "", MainConstant.MESSENGER);
                    } else {
                        GetShareInfoItemBean getShareInfoItemBean2 = getShareInfoResponse.getItme().get(0);
                        try {
                            String strIL1Iii2 = IlLlL.ILil.IL1Iii(new String(Base64.decode(getShareInfoItemBean2.getTesat(), 0)), f28874IL1Iii.getResources().getString(R$string.hello_world));
                            new lI11lLL(f28874IL1Iii).ILil(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), getShareInfoItemBean2.getRemark(), getShareInfoItemBean2.getUrl(), MainConstant.MESSENGER, strIL1Iii2.substring(3, strIL1Iii2.length() - 5), getShareInfoItemBean2.getSapp());
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    break;
                }
                break;
            case "Twitter":
                if (getShareInfoResponse != null) {
                    if (getShareInfoResponse.getItme() == null || getShareInfoResponse.getItme().size() <= 0) {
                        new lI11lLL(f28874IL1Iii).IL1Iii(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), "", "", MainConstant.TWITTER);
                    } else {
                        GetShareInfoItemBean getShareInfoItemBean3 = getShareInfoResponse.getItme().get(0);
                        try {
                            String strIL1Iii3 = IlLlL.ILil.IL1Iii(new String(Base64.decode(getShareInfoItemBean3.getTesat(), 0)), f28874IL1Iii.getResources().getString(R$string.hello_world));
                            new lI11lLL(f28874IL1Iii).ILil(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), getShareInfoItemBean3.getRemark(), getShareInfoItemBean3.getUrl(), MainConstant.TWITTER, strIL1Iii3.substring(3, strIL1Iii3.length() - 5), getShareInfoItemBean3.getSapp());
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            return;
                        }
                    }
                    break;
                }
                break;
            case "Whatsapp":
                if (getShareInfoResponse != null) {
                    if (getShareInfoResponse.getItme() != null && getShareInfoResponse.getItme().size() > 0) {
                        GetShareInfoItemBean getShareInfoItemBean4 = getShareInfoResponse.getItme().get(0);
                        new lI11lLL(f28874IL1Iii).IL1Iii(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), getShareInfoItemBean4.getRemark(), getShareInfoItemBean4.getUrl(), MainConstant.WHATSAPP);
                    } else {
                        new lI11lLL(f28874IL1Iii).IL1Iii(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getShareInfoResponse.getState(), "", "", MainConstant.WHATSAPP);
                    }
                    break;
                }
                break;
            default:
                if (getShareInfoResponse != null) {
                    new lI11lLL(f28874IL1Iii).m8795iILLL1(getArticleShareUrlResponse.getTitle(), getArticleShareUrlResponse.getSummary(), getArticleShareUrlResponse.getImage(), getArticleShareUrlResponse.getShareurl(), getArticleShareUrlResponse.getType(), getShareInfoResponse.getState(), "", "");
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.novelah.util.LI丨丨l丨l$IL1Iii */
    public class IL1Iii extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                LIll.ILL(LIll.f28875ILil);
            }
        }
    }

    public static /* synthetic */ void I1I(Object obj) {
        if (obj != null) {
            obj.equals(JavaToKotlinNet.ServiceFail);
        }
    }

    public static void ILL(String str) {
        if (!com.example.mvvm.utils.ILL.IL1Iii(f28874IL1Iii)) {
            Activity activity = f28874IL1Iii;
            ILLIi.I1I(activity, activity.getResources().getString(R$string.net_no_networks_found));
            return;
        }
        GetArticleShareUrlResponse getArticleShareUrlResponse = f13085lLi1LL;
        if (getArticleShareUrlResponse != null) {
            JavaToKotlinNet.INSTANCE.saveShareInfo(new SaveShareInfoReq(getArticleShareUrlResponse.getArticleId(), str), new J2KCallBack() { // from class: com.novelah.util.丨iI丨丨LLl
                @Override // com.novelah.net.J2KCallBack
                public final void backT(Object obj) {
                    LIll.I1I(obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static GetShareInfoResponse m8525IiL(String str) {
        new GetShareInfoResponse();
        return lI11lLL.Ilil(f28876Ilil, str);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8526L11I(final String str, final String str2, Activity activity, boolean z) {
        f28874IL1Iii = activity;
        f28875ILil = str2;
        f28873I1I = str;
        f13083IL = z;
        l1Lll.I1I(activity, 2131952574);
        if (com.example.mvvm.utils.ILL.IL1Iii(f28874IL1Iii)) {
            JavaToKotlinNet.INSTANCE.getAticleShareInfo(new GetAticleShareInfoReq(str), new J2KCallBackWithT() { // from class: com.novelah.util.L丨1l
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    LIll.IL1Iii(str, str2, (List) obj);
                }
            });
            return;
        }
        Activity activity2 = f28874IL1Iii;
        ILLIi.I1I(activity2, activity2.getResources().getString(R$string.net_no_networks_found));
        l1Lll.IL1Iii();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m8527iILLL1(String str, final String str2) {
        if (!com.example.mvvm.utils.ILL.IL1Iii(f28874IL1Iii)) {
            Activity activity = f28874IL1Iii;
            ILLIi.I1I(activity, activity.getResources().getString(R$string.net_no_networks_found));
            l1Lll.IL1Iii();
            return;
        }
        final GetShareInfoResponse getShareInfoResponseM8525IiL = m8525IiL(str2);
        if (getShareInfoResponseM8525IiL == null) {
            l1Lll.IL1Iii();
            return;
        }
        String state = (getShareInfoResponseM8525IiL.getState() == null || getShareInfoResponseM8525IiL.getState().isEmpty()) ? "" : getShareInfoResponseM8525IiL.getState();
        final String sharecontenttype = getShareInfoResponseM8525IiL.getSharecontenttype() != null ? getShareInfoResponseM8525IiL.getSharecontenttype() : "";
        JavaToKotlinNet.INSTANCE.getArticleShareUrl(new GetArticleShareUrlRequest(com.example.mvvm.utils.Lil.m4426IL(), str, str.equals("-1") ? "3" : "1", AppUtils.INSTANCE.appVersionName(f28874IL1Iii), state, sharecontenttype, str2), new J2KCallBackWithT() { // from class: com.novelah.util.I丨Ii
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                LIll.ILil(str2, sharecontenttype, getShareInfoResponseM8525IiL, (GetArticleShareUrlResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m8528lLi1LL(String str, String str2, Activity activity, boolean z) {
        if (LoginUtil.INSTANCE.isLogin(App.instance)) {
            m8526L11I(str, str2, activity, z);
        }
    }

    public static /* synthetic */ void IL1Iii(String str, String str2, List list) {
        l1Lll.IL1Iii();
        if (list == null) {
            ILLIi.ILil(f28874IL1Iii, R$string.net_request_failure);
        } else {
            if (list.isEmpty()) {
                return;
            }
            f28876Ilil = list;
            m8527iILLL1(str, str2);
        }
    }

    public static /* synthetic */ void ILil(String str, String str2, GetShareInfoResponse getShareInfoResponse, GetArticleShareUrlResponse getArticleShareUrlResponse) {
        l1Lll.IL1Iii();
        if (getArticleShareUrlResponse == null) {
            ILLIi.ILil(f28874IL1Iii, R$string.net_request_failure);
            return;
        }
        f13085lLi1LL = getArticleShareUrlResponse;
        if (getArticleShareUrlResponse.getShareStatus() != null && !TextUtils.isEmpty(getArticleShareUrlResponse.getShareStatus())) {
            String shareStatus = getArticleShareUrlResponse.getShareStatus();
            shareStatus.getClass();
            if (!shareStatus.equals("1")) {
                if (shareStatus.equals("2")) {
                    m8529il(str, getArticleShareUrlResponse, str2, getShareInfoResponse);
                }
            } else if (f28874IL1Iii != null && getArticleShareUrlResponse.getAppH5ApplyForSharing() != null) {
                H5Activity.INSTANCE.open(f28874IL1Iii, getArticleShareUrlResponse.getAppH5ApplyForSharing());
            }
        }
    }
}
