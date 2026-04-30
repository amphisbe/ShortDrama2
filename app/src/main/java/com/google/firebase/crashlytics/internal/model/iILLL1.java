package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class iILLL1 extends CrashlyticsReport.IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f27013IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27014ILil;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.iI丨LLL1$ILil */
    public static final class ILil extends CrashlyticsReport.IL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f27015IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27016ILil;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.IL1Iii
        public CrashlyticsReport.IL.IL1Iii I1I(String str) {
            this.f27016ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.IL1Iii
        public CrashlyticsReport.IL IL1Iii() {
            List list = this.f27015IL1Iii;
            if (list != null) {
                return new iILLL1(list, this.f27016ILil);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.IL1Iii
        public CrashlyticsReport.IL.IL1Iii ILil(List list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f27015IL1Iii = list;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.IL) {
            CrashlyticsReport.IL il2 = (CrashlyticsReport.IL) obj;
            if (this.f27013IL1Iii.equals(il2.ILil()) && ((str = this.f27014ILil) != null ? str.equals(il2.I1I()) : il2.I1I() == null)) {
                return true;
            }
        }
        return false;
    }

    public iILLL1(List list, String str) {
        this.f27013IL1Iii = list;
        this.f27014ILil = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL
    public String I1I() {
        return this.f27014ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL
    public List ILil() {
        return this.f27013IL1Iii;
    }

    public int hashCode() {
        int iHashCode = (this.f27013IL1Iii.hashCode() ^ 1000003) * 1000003;
        String str = this.f27014ILil;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.f27013IL1Iii + ", orgId=" + this.f27014ILil + "}";
    }
}
