package com.novelah.net.response;

import androidx.core.app.FrameMetricsAggregator;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tapjoy.TJDeviceNetworkKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00063"}, d2 = {"Lcom/novelah/net/response/Data;", "Ljava/io/Serializable;", "type", "", TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE, "Infversion", "smsContent", "smsType", "smsStatus", "returnCode", "vid", "failmsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getMobile", "setMobile", "getInfversion", "setInfversion", "getSmsContent", "setSmsContent", "getSmsType", "setSmsType", "getSmsStatus", "setSmsStatus", "getReturnCode", "setReturnCode", "getVid", "setVid", "getFailmsg", "setFailmsg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Data implements Serializable {

    @Nullable
    private String Infversion;

    @Nullable
    private String failmsg;

    @Nullable
    private String mobile;

    @Nullable
    private String returnCode;

    @Nullable
    private String smsContent;

    @Nullable
    private String smsStatus;

    @Nullable
    private String smsType;

    @Nullable
    private String type;

    @Nullable
    private String vid;

    public Data() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = data.type;
        }
        if ((i & 2) != 0) {
            str2 = data.mobile;
        }
        if ((i & 4) != 0) {
            str3 = data.Infversion;
        }
        if ((i & 8) != 0) {
            str4 = data.smsContent;
        }
        if ((i & 16) != 0) {
            str5 = data.smsType;
        }
        if ((i & 32) != 0) {
            str6 = data.smsStatus;
        }
        if ((i & 64) != 0) {
            str7 = data.returnCode;
        }
        if ((i & 128) != 0) {
            str8 = data.vid;
        }
        if ((i & 256) != 0) {
            str9 = data.failmsg;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return data.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInfversion() {
        return this.Infversion;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSmsContent() {
        return this.smsContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSmsType() {
        return this.smsType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSmsStatus() {
        return this.smsStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReturnCode() {
        return this.returnCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFailmsg() {
        return this.failmsg;
    }

    @NotNull
    public final Data copy(@Nullable String type, @Nullable String mobile, @Nullable String Infversion, @Nullable String smsContent, @Nullable String smsType, @Nullable String smsStatus, @Nullable String returnCode, @Nullable String vid, @Nullable String failmsg) {
        return new Data(type, mobile, Infversion, smsContent, smsType, smsStatus, returnCode, vid, failmsg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Data)) {
            return false;
        }
        Data data = (Data) other;
        return Intrinsics.areEqual(this.type, data.type) && Intrinsics.areEqual(this.mobile, data.mobile) && Intrinsics.areEqual(this.Infversion, data.Infversion) && Intrinsics.areEqual(this.smsContent, data.smsContent) && Intrinsics.areEqual(this.smsType, data.smsType) && Intrinsics.areEqual(this.smsStatus, data.smsStatus) && Intrinsics.areEqual(this.returnCode, data.returnCode) && Intrinsics.areEqual(this.vid, data.vid) && Intrinsics.areEqual(this.failmsg, data.failmsg);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mobile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Infversion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.smsContent;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.smsType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.smsStatus;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.returnCode;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vid;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.failmsg;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Data(type=" + this.type + ", mobile=" + this.mobile + ", Infversion=" + this.Infversion + ", smsContent=" + this.smsContent + ", smsType=" + this.smsType + ", smsStatus=" + this.smsStatus + ", returnCode=" + this.returnCode + ", vid=" + this.vid + ", failmsg=" + this.failmsg + ")";
    }

    public Data(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.type = str;
        this.mobile = str2;
        this.Infversion = str3;
        this.smsContent = str4;
        this.smsType = str5;
        this.smsStatus = str6;
        this.returnCode = str7;
        this.vid = str8;
        this.failmsg = str9;
    }

    @Nullable
    public final String getFailmsg() {
        return this.failmsg;
    }

    @Nullable
    public final String getInfversion() {
        return this.Infversion;
    }

    @Nullable
    public final String getMobile() {
        return this.mobile;
    }

    @Nullable
    public final String getReturnCode() {
        return this.returnCode;
    }

    @Nullable
    public final String getSmsContent() {
        return this.smsContent;
    }

    @Nullable
    public final String getSmsStatus() {
        return this.smsStatus;
    }

    @Nullable
    public final String getSmsType() {
        return this.smsType;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getVid() {
        return this.vid;
    }

    public final void setFailmsg(@Nullable String str) {
        this.failmsg = str;
    }

    public final void setInfversion(@Nullable String str) {
        this.Infversion = str;
    }

    public final void setMobile(@Nullable String str) {
        this.mobile = str;
    }

    public final void setReturnCode(@Nullable String str) {
        this.returnCode = str;
    }

    public final void setSmsContent(@Nullable String str) {
        this.smsContent = str;
    }

    public final void setSmsStatus(@Nullable String str) {
        this.smsStatus = str;
    }

    public final void setSmsType(@Nullable String str) {
        this.smsType = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setVid(@Nullable String str) {
        this.vid = str;
    }

    public /* synthetic */ Data(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
    }
}
