package com.smartdigimkt.q8;

import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo;
import com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class h implements SDMAd {
    private final com.smartdigimkt.y4.c a;

    public static class b implements SDMAdEcpmInfo {
        private final com.smartdigimkt.y6.b a;

        private b(com.smartdigimkt.y4.c cVar) {
            this.a = cVar != null ? cVar.i() : null;
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo
        public double getEcpm(SDMAdConst.CURRENCY currency) {
            com.smartdigimkt.y6.b bVar;
            if (currency == null || (bVar = this.a) == null) {
                return 0.0d;
            }
            return com.smartdigimkt.n8.j.a(bVar.f(), SDMAdConst.CURRENCY.USD, currency);
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo
        public String getEncEcpmInfo(SDMAdConst.CURRENCY currency) {
            String strT;
            com.smartdigimkt.y6.b bVar = this.a;
            if (bVar == null) {
                strT = "";
            } else if (currency == SDMAdConst.CURRENCY.USD) {
                strT = bVar.m();
            } else if (currency == SDMAdConst.CURRENCY.RMB) {
                strT = bVar.t();
            } else {
                strT = "The currency(" + currency + ") is not supported.";
            }
            return strT != null ? strT : "";
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo
        public int getSecretId() {
            com.smartdigimkt.y6.b bVar = this.a;
            if (bVar != null) {
                return bVar.n();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("SDMAdEcpmInfo{ecpm(USD)=");
            SDMAdConst.CURRENCY currency = SDMAdConst.CURRENCY.USD;
            sb.append(getEcpm(currency));
            sb.append(", ecpmEncInfo(USD)=");
            sb.append(getEncEcpmInfo(currency));
            sb.append(", ecpm(RMB)=");
            SDMAdConst.CURRENCY currency2 = SDMAdConst.CURRENCY.RMB;
            sb.append(getEcpm(currency2));
            sb.append(", ecpmEncInfo(RMB)=");
            sb.append(getEncEcpmInfo(currency2));
            sb.append(", secretId=");
            sb.append(getSecretId());
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return sb.toString();
        }
    }

    public static class c implements SDMAdPlaceInfo {
        private final com.smartdigimkt.v6.a a;

        private c(com.smartdigimkt.y4.c cVar) {
            this.a = cVar != null ? cVar.h() : null;
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo
        public int getFormat() {
            com.smartdigimkt.v6.a aVar = this.a;
            if (aVar != null) {
                return aVar.b;
            }
            return 0;
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo
        public String getPlacementId() {
            com.smartdigimkt.v6.a aVar = this.a;
            return aVar != null ? aVar.a : "";
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo
        public String getRequestId() {
            com.smartdigimkt.v6.a aVar = this.a;
            return aVar != null ? aVar.f : "";
        }

        public String toString() {
            return "SDMAdPlaceInfo{placementId=" + getPlacementId() + ", requestId=" + getRequestId() + ", format=" + getFormat() + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static SDMAd a(com.smartdigimkt.y4.c cVar) {
        return new h(cVar);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAd
    public SDMAdEcpmInfo getEcpmInfo() {
        return new b(this.a);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAd
    public Map<String, Object> getExtraInfo() {
        return com.smartdigimkt.m3.c.a(this.a);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAd
    public SDMAdPlaceInfo getPlaceInfo() {
        return new c(this.a);
    }

    public h(com.smartdigimkt.y4.c cVar) {
        this.a = cVar;
    }
}
