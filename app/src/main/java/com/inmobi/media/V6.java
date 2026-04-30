package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class V6 extends AbstractC2410se {
    public final byte[] d;
    public final InterfaceC2513z5 e;
    public final WeakReference f;
    public short g;
    public String h;

    @Override // com.inmobi.media.AbstractC2410se
    public final void a(Object obj) {
        C2492y0 c2492y0 = (C2492y0) obj;
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("LoadWithResponseWorker", "onComplete");
        }
        C2149ca c2149ca = (C2149ca) this.f.get();
        if (c2149ca == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.e;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("LoadWithResponseWorker", "oAManager is null");
                return;
            }
            return;
        }
        if (c2492y0 != null) {
            InterfaceC2513z5 interfaceC2513z53 = this.e;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).c("LoadWithResponseWorker", "loading response");
            }
            c2149ca.a.b(c2492y0);
            return;
        }
        short s = this.g;
        if (s != 0) {
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("errorCode", Short.valueOf(s)));
            String str = this.h;
            if (str != null) {
                mapHashMapOf.put("reason", str);
            }
            c2149ca.a.b((Map<String, Object>) mapHashMapOf);
        }
        c2149ca.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        InterfaceC2513z5 interfaceC2513z54 = this.e;
        if (interfaceC2513z54 != null) {
            ((A5) interfaceC2513z54).b("LoadWithResponseWorker", "adSet null. fail with error code - " + ((int) this.g));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V6(S0 adUnit, C2149ca oAManager, byte[] response, InterfaceC2513z5 interfaceC2513z5) {
        super(adUnit, (byte) 3);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(oAManager, "oAManager");
        Intrinsics.checkNotNullParameter(response, "response");
        this.d = response;
        this.e = interfaceC2513z5;
        this.f = new WeakReference(oAManager);
    }

    @Override // com.inmobi.media.G1
    public final void c() {
        S0 s0;
        super.c();
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).b("LoadWithResponseWorker", "Encountered OOM");
        }
        C2149ca c2149ca = (C2149ca) this.f.get();
        if (c2149ca != null && (s0 = c2149ca.a) != null) {
            s0.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2146);
        }
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("LoadWithResponseWorker", "execute task start");
        }
        C2149ca c2149ca = (C2149ca) this.f.get();
        if (c2149ca == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.e;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("LoadWithResponseWorker", "OAManager null. failing.");
            }
            this.g = (short) 2142;
            b(null);
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.e;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).a("LoadWithResponseWorker", "getting network response from byte array");
        }
        byte[] value = this.d;
        Intrinsics.checkNotNullParameter(value, "response");
        P9 mResponse = new P9();
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.length == 0) {
            mResponse.b = new byte[0];
        } else {
            byte[] bArr = new byte[value.length];
            mResponse.b = bArr;
            System.arraycopy(value, 0, bArr, 0, value.length);
        }
        Intrinsics.checkNotNullParameter(mResponse, "mResponse");
        I9 i9 = mResponse.d;
        if (i9 != null) {
            switch (U.a[i9.a.ordinal()]) {
                case 1:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    break;
                case 2:
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    I9 i92 = mResponse.d;
                    String str = i92 != null ? i92.b : null;
                    if (str != null) {
                        inMobiAdRequestStatus.setCustomMessage(str);
                    }
                    break;
                case 3:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    break;
                case 9:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    break;
                default:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    break;
            }
        }
        try {
            InterfaceC2513z5 interfaceC2513z54 = this.e;
            if (interfaceC2513z54 != null) {
                ((A5) interfaceC2513z54).a("LoadWithResponseWorker", "start parsing response");
            }
            JSONObject jsonResponse = new JSONObject(mResponse.a());
            long j = jsonResponse.getLong(com.smartdigimkt.f3.b.v);
            InterfaceC2513z5 interfaceC2513z55 = this.e;
            if (interfaceC2513z55 != null) {
                ((A5) interfaceC2513z55).e("placementID", String.valueOf(j));
            }
            InterfaceC2513z5 interfaceC2513z56 = this.e;
            if (interfaceC2513z56 != null) {
                ((A5) interfaceC2513z56).a("LoadWithResponseWorker", "placement id: " + j);
            }
            B0 b0P = c2149ca.a.p();
            b0P.getClass();
            Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
            b(b0P.a(jsonResponse));
        } catch (K e) {
            this.g = e.b;
            InterfaceC2513z5 interfaceC2513z57 = this.e;
            if (interfaceC2513z57 != null) {
                String strE = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                ((A5) interfaceC2513z57).a(strE, "Exception while parsing OAResponse", e);
            }
            b(null);
        } catch (JSONException e2) {
            this.g = (short) 2145;
            this.h = e2.getMessage();
            InterfaceC2513z5 interfaceC2513z58 = this.e;
            if (interfaceC2513z58 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z58).a(strE2, "Exception while parsing OAResponse", e2);
            }
            b(null);
        }
    }
}
