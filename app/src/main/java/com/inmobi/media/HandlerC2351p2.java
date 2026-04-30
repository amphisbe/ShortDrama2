package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class HandlerC2351p2 extends Handler {
    public InterfaceC2513z5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2351p2(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    public final void a(C2287l2 click) {
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            String strF = C2478x2.f();
            StringBuilder sbA = H6.a(strF, "access$getTAG$p(...)", "Retry attemps exhausted for click (");
            sbA.append(click.b);
            sbA.append(')');
            ((A5) interfaceC2513z5).a(strF, sbA.toString());
        }
        b(click);
        C2478x2.a.a(click, "RETRY_EXHAUSTED");
        C2303m2 c2303m2B = Nc.b();
        c2303m2B.getClass();
        Intrinsics.checkNotNullParameter(click, "click");
        c2303m2B.a("id = ?", new String[]{String.valueOf(click.a)});
        C2478x2.e.remove(click);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C2478x2.h.get()) {
            try {
                int i = msg.what;
                int i2 = 3;
                if (i == 1) {
                    if (C2478x2.a.g()) {
                        AdConfig.ImaiConfig imaiConfig = C2478x2.g;
                        C2303m2 c2303m2B = Nc.b();
                        if (imaiConfig == null) {
                            InterfaceC2513z5 interfaceC2513z5 = this.a;
                            if (interfaceC2513z5 != null) {
                                String strF = C2478x2.f();
                                Intrinsics.checkNotNullExpressionValue(strF, "access$getTAG$p(...)");
                                ((A5) interfaceC2513z5).b(strF, "Unhandled message due to ImaiConfig Null");
                                return;
                            }
                            return;
                        }
                        C2478x2.e = c2303m2B.a(imaiConfig.getMaxEventBatch(), imaiConfig.getPingInterval());
                        if (C2478x2.e.isEmpty()) {
                            if (T1.a(c2303m2B, null, null, 63) == 0) {
                                C2478x2.f.set(false);
                                return;
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            sendMessageDelayed(messageObtain, imaiConfig.getPingInterval() * 1000);
                            return;
                        }
                        InterfaceC2513z5 interfaceC2513z52 = this.a;
                        if (interfaceC2513z52 != null) {
                            String strF2 = C2478x2.f();
                            Intrinsics.checkNotNullExpressionValue(strF2, "access$getTAG$p(...)");
                            ((A5) interfaceC2513z52).a(strF2, "Processing following click batch");
                        }
                        for (C2287l2 c2287l2 : C2478x2.e) {
                            Intrinsics.checkNotNullExpressionValue(C2478x2.f(), "access$getTAG$p(...)");
                            String str = c2287l2.b;
                        }
                        C2287l2 c2287l22 = (C2287l2) C2478x2.e.get(0);
                        Message messageObtain2 = Message.obtain();
                        if (!c2287l22.e) {
                            i2 = 2;
                        }
                        messageObtain2.what = i2;
                        messageObtain2.obj = c2287l22;
                        long jCurrentTimeMillis = System.currentTimeMillis() - c2287l22.g;
                        if (jCurrentTimeMillis < imaiConfig.getPingInterval() * 1000) {
                            sendMessageDelayed(messageObtain2, ((long) (imaiConfig.getPingInterval() * 1000)) - jCurrentTimeMillis);
                            return;
                        } else {
                            sendMessage(messageObtain2);
                            return;
                        }
                    }
                    return;
                }
                if (i == 2) {
                    if (T9.a(false) != null) {
                        C2478x2.f.set(false);
                        C2478x2.a(C2478x2.a);
                        return;
                    }
                    Object obj = msg.obj;
                    AdConfig.ImaiConfig imaiConfig2 = C2478x2.g;
                    if ((obj instanceof C2287l2) && imaiConfig2 != null) {
                        if (((C2287l2) obj).f != 0) {
                            C2287l2 c2287l23 = (C2287l2) obj;
                            long pingCacheExpiry = imaiConfig2.getPingCacheExpiry();
                            c2287l23.getClass();
                            if (System.currentTimeMillis() - c2287l23.h <= pingCacheExpiry * ((long) 1000)) {
                                int maxRetries = (imaiConfig2.getMaxRetries() - ((C2287l2) obj).f) + 1;
                                if (maxRetries == 0) {
                                    InterfaceC2513z5 interfaceC2513z53 = this.a;
                                    if (interfaceC2513z53 != null) {
                                        String strF3 = C2478x2.f();
                                        Intrinsics.checkNotNullExpressionValue(strF3, "access$getTAG$p(...)");
                                        ((A5) interfaceC2513z53).a(strF3, "Pinging click (" + ((C2287l2) obj).b + ") over HTTP");
                                    }
                                } else {
                                    InterfaceC2513z5 interfaceC2513z54 = this.a;
                                    if (interfaceC2513z54 != null) {
                                        String strF4 = C2478x2.f();
                                        Intrinsics.checkNotNullExpressionValue(strF4, "access$getTAG$p(...)");
                                        ((A5) interfaceC2513z54).a(strF4, "Retry attempt #" + maxRetries + " for click (" + ((C2287l2) obj).b + ") over HTTP");
                                    }
                                }
                                new C2398s2(new C2319n2(this), this.a).a((C2287l2) obj);
                                return;
                            }
                        }
                        a((C2287l2) obj);
                        return;
                    }
                    InterfaceC2513z5 interfaceC2513z55 = this.a;
                    if (interfaceC2513z55 != null) {
                        String strF5 = C2478x2.f();
                        Intrinsics.checkNotNullExpressionValue(strF5, "access$getTAG$p(...)");
                        ((A5) interfaceC2513z55).b(strF5, "Unhandled message due to ImaiConfig Null");
                        return;
                    }
                    return;
                }
                if (i == 3) {
                    if (T9.a(false) != null) {
                        C2478x2.f.set(false);
                        C2478x2.a(C2478x2.a);
                        return;
                    }
                    Object obj2 = msg.obj;
                    AdConfig.ImaiConfig imaiConfig3 = C2478x2.g;
                    if ((obj2 instanceof C2287l2) && imaiConfig3 != null) {
                        if (((C2287l2) obj2).f != 0) {
                            C2287l2 c2287l24 = (C2287l2) obj2;
                            long pingCacheExpiry2 = imaiConfig3.getPingCacheExpiry();
                            c2287l24.getClass();
                            if (System.currentTimeMillis() - c2287l24.h <= pingCacheExpiry2 * ((long) 1000)) {
                                int maxRetries2 = (imaiConfig3.getMaxRetries() - ((C2287l2) obj2).f) + 1;
                                if (maxRetries2 == 0) {
                                    InterfaceC2513z5 interfaceC2513z56 = this.a;
                                    if (interfaceC2513z56 != null) {
                                        String strF6 = C2478x2.f();
                                        Intrinsics.checkNotNullExpressionValue(strF6, "access$getTAG$p(...)");
                                        ((A5) interfaceC2513z56).a(strF6, "Pinging click (" + ((C2287l2) obj2).b + ") in WebView");
                                    }
                                } else {
                                    InterfaceC2513z5 interfaceC2513z57 = this.a;
                                    if (interfaceC2513z57 != null) {
                                        String strF7 = C2478x2.f();
                                        Intrinsics.checkNotNullExpressionValue(strF7, "access$getTAG$p(...)");
                                        ((A5) interfaceC2513z57).b(strF7, "Retry attempt #" + maxRetries2 + " for click (" + ((C2287l2) obj2).b + ") using WebView");
                                    }
                                }
                                new C2382r2(new C2335o2(this), this.a).a((C2287l2) obj2);
                                return;
                            }
                        }
                        a((C2287l2) obj2);
                        return;
                    }
                    InterfaceC2513z5 interfaceC2513z58 = this.a;
                    if (interfaceC2513z58 != null) {
                        String strF8 = C2478x2.f();
                        Intrinsics.checkNotNullExpressionValue(strF8, "access$getTAG$p(...)");
                        ((A5) interfaceC2513z58).b(strF8, "Unhandled message due to ImaiConfig Null");
                        return;
                    }
                    return;
                }
                if (i != 4) {
                    InterfaceC2513z5 interfaceC2513z59 = this.a;
                    if (interfaceC2513z59 != null) {
                        String strF9 = C2478x2.f();
                        Intrinsics.checkNotNullExpressionValue(strF9, "access$getTAG$p(...)");
                        ((A5) interfaceC2513z59).b(strF9, "Unhandled message ( " + msg.what + " ) in pingHandler");
                        return;
                    }
                    return;
                }
                Object obj3 = msg.obj;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.inmobi.ads.core.Click");
                C2287l2 click = (C2287l2) obj3;
                InterfaceC2513z5 interfaceC2513z510 = this.a;
                if (interfaceC2513z510 != null) {
                    String strF10 = C2478x2.f();
                    Intrinsics.checkNotNullExpressionValue(strF10, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z510).a(strF10, "Processing click (" + click.b + ") completed");
                }
                C2478x2.b(C2478x2.a, click);
                C2303m2 c2303m2B2 = Nc.b();
                c2303m2B2.getClass();
                Intrinsics.checkNotNullParameter(click, "click");
                c2303m2B2.a("id = ?", new String[]{String.valueOf(click.a)});
                C2478x2.e.remove(click);
                if (!C2478x2.e.isEmpty()) {
                    C2287l2 c2287l25 = (C2287l2) C2478x2.e.get(0);
                    Message messageObtain3 = Message.obtain();
                    if (c2287l25 == null || !c2287l25.e) {
                        i2 = 2;
                    }
                    messageObtain3.what = i2;
                    messageObtain3.obj = c2287l25;
                    sendMessage(messageObtain3);
                    return;
                }
                C2303m2 c2303m2B3 = Nc.b();
                c2303m2B3.getClass();
                if (T1.a(c2303m2B3, null, null, 63) != 0) {
                    Message messageObtain4 = Message.obtain();
                    messageObtain4.what = 1;
                    sendMessage(messageObtain4);
                } else {
                    InterfaceC2513z5 interfaceC2513z511 = this.a;
                    if (interfaceC2513z511 != null) {
                        String strF11 = C2478x2.f();
                        Intrinsics.checkNotNullExpressionValue(strF11, "access$getTAG$p(...)");
                        ((A5) interfaceC2513z511).a(strF11, "Done processing all clicks!");
                    }
                    C2478x2.f.set(false);
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z512 = this.a;
                if (interfaceC2513z512 != null) {
                    String strF12 = C2478x2.f();
                    ((A5) interfaceC2513z512).b(strF12, rf.a(e, H6.a(strF12, "access$getTAG$p(...)", "SDK encountered unexpected error in processing ping; ")));
                }
            }
        }
    }

    public final void b(C2287l2 c2287l2) {
        int i;
        int i2;
        int iIndexOf = CollectionsKt.indexOf((List<? extends C2287l2>) C2478x2.e, c2287l2);
        if (-1 != iIndexOf) {
            int pingInterval = 0;
            if (iIndexOf == C2478x2.e.size() - 1) {
                i = 0;
            } else {
                i = iIndexOf + 1;
            }
            C2287l2 c2287l22 = (C2287l2) C2478x2.e.get(i);
            Message messageObtain = Message.obtain();
            if (c2287l22.e) {
                i2 = 3;
            } else {
                i2 = 2;
            }
            messageObtain.what = i2;
            messageObtain.obj = c2287l22;
            AdConfig.ImaiConfig imaiConfig = C2478x2.g;
            if (imaiConfig != null) {
                pingInterval = imaiConfig.getPingInterval();
            }
            long j = pingInterval * 1000;
            if (System.currentTimeMillis() - c2287l22.g < j) {
                sendMessageDelayed(messageObtain, j);
            } else {
                sendMessage(messageObtain);
            }
        }
    }
}
