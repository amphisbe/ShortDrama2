package com.example.mvvm.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b/\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\t¨\u00064"}, d2 = {"Lcom/example/mvvm/utils/CheckInfoBean;", "", "<init>", "()V", "hardware", "", "getHardware", "()Ljava/lang/String;", "setHardware", "(Ljava/lang/String;)V", "flavor", "getFlavor", "setFlavor", "model", "getModel", "setModel", "manufacturer", "getManufacturer", "setManufacturer", "board", "getBoard", "setBoard", "platform", "getPlatform", "setPlatform", "baseBand", "getBaseBand", "setBaseBand", "sensorNumber", "getSensorNumber", "setSensorNumber", "userAppNumber", "getUserAppNumber", "setUserAppNumber", "supportCamera", "getSupportCamera", "setSupportCamera", "supportCameraFlash", "getSupportCameraFlash", "setSupportCameraFlash", "supportBluetooth", "getSupportBluetooth", "setSupportBluetooth", "hasLightSensor", "getHasLightSensor", "setHasLightSensor", "cgroupResult", "getCgroupResult", "setCgroupResult", "suspectCount", "getSuspectCount", "setSuspectCount", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckInfoBean {

    @NotNull
    private String hardware = "";

    @NotNull
    private String flavor = "";

    @NotNull
    private String model = "";

    @NotNull
    private String manufacturer = "";

    @NotNull
    private String board = "";

    @NotNull
    private String platform = "";

    @NotNull
    private String baseBand = "";

    @NotNull
    private String sensorNumber = "";

    @NotNull
    private String userAppNumber = "";

    @NotNull
    private String supportCamera = "";

    @NotNull
    private String supportCameraFlash = "";

    @NotNull
    private String supportBluetooth = "";

    @NotNull
    private String hasLightSensor = "";

    @NotNull
    private String cgroupResult = "";

    @NotNull
    private String suspectCount = "";

    @NotNull
    public final String getBaseBand() {
        return this.baseBand;
    }

    @NotNull
    public final String getBoard() {
        return this.board;
    }

    @NotNull
    public final String getCgroupResult() {
        return this.cgroupResult;
    }

    @NotNull
    public final String getFlavor() {
        return this.flavor;
    }

    @NotNull
    public final String getHardware() {
        return this.hardware;
    }

    @NotNull
    public final String getHasLightSensor() {
        return this.hasLightSensor;
    }

    @NotNull
    public final String getManufacturer() {
        return this.manufacturer;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    public final String getSensorNumber() {
        return this.sensorNumber;
    }

    @NotNull
    public final String getSupportBluetooth() {
        return this.supportBluetooth;
    }

    @NotNull
    public final String getSupportCamera() {
        return this.supportCamera;
    }

    @NotNull
    public final String getSupportCameraFlash() {
        return this.supportCameraFlash;
    }

    @NotNull
    public final String getSuspectCount() {
        return this.suspectCount;
    }

    @NotNull
    public final String getUserAppNumber() {
        return this.userAppNumber;
    }

    public final void setBaseBand(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseBand = str;
    }

    public final void setBoard(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.board = str;
    }

    public final void setCgroupResult(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cgroupResult = str;
    }

    public final void setFlavor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flavor = str;
    }

    public final void setHardware(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hardware = str;
    }

    public final void setHasLightSensor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hasLightSensor = str;
    }

    public final void setManufacturer(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.manufacturer = str;
    }

    public final void setModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.model = str;
    }

    public final void setPlatform(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platform = str;
    }

    public final void setSensorNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sensorNumber = str;
    }

    public final void setSupportBluetooth(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.supportBluetooth = str;
    }

    public final void setSupportCamera(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.supportCamera = str;
    }

    public final void setSupportCameraFlash(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.supportCameraFlash = str;
    }

    public final void setSuspectCount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.suspectCount = str;
    }

    public final void setUserAppNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userAppNumber = str;
    }
}
