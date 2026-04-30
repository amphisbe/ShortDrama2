package com.example.mvvm.utils;

import android.content.Context;
import android.hardware.SensorManager;
import android.text.TextUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/example/mvvm/utils/MyEmulatorCheckUtil;", "", "<init>", "()V", "Companion", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyEmulatorCheckUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/example/mvvm/utils/MyEmulatorCheckUtil$Companion;", "", "<init>", "()V", "", "userApps", "", "getUserAppNum", "(Ljava/lang/String;)I", "propName", "getProperty", "(Ljava/lang/String;)Ljava/lang/String;", "Li11LI/IL1Iii;", "checkFeaturesByHardware", "()Li11LI/IL1Iii;", "checkFeaturesByFlavor", "checkFeaturesByModel", "checkFeaturesByManufacturer", "checkFeaturesByBoard", "checkFeaturesByPlatform", "checkFeaturesByBaseBand", "Landroid/content/Context;", AdminPermission.CONTEXT, "getSensorNumber", "(Landroid/content/Context;)I", "", "supportCamera", "(Landroid/content/Context;)Z", "supportCameraFlash", "supportBluetooth", "hasLightSensor", "checkFeaturesByCgroup", "ifNeedTag", "Lcom/example/mvvm/utils/CheckResultBean;", "readSysProperty", "(ZLandroid/content/Context;)Lcom/example/mvvm/utils/CheckResultBean;", "getUserAppNumber", "()I", "userAppNumber", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMyEmulatorCheckUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyEmulatorCheckUtil.kt\ncom/example/mvvm/utils/MyEmulatorCheckUtil$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,322:1\n1#2:323\n37#3:324\n36#3,3:325\n*S KotlinDebug\n*F\n+ 1 MyEmulatorCheckUtil.kt\ncom/example/mvvm/utils/MyEmulatorCheckUtil$Companion\n*L\n151#1:324\n151#1:325,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final i11LI.IL1Iii checkFeaturesByBaseBand() {
            String property = getProperty("gsm.version.baseband");
            if (property == null) {
                return new i11LI.IL1Iii(0, null);
            }
            return new i11LI.IL1Iii(StringsKt.contains$default((CharSequence) property, (CharSequence) "1.0.0.0", false, 2, (Object) null) ? 1 : 2, property);
        }

        private final i11LI.IL1Iii checkFeaturesByBoard() {
            String property = getProperty("ro.product.board");
            if (property == null) {
                return new i11LI.IL1Iii(0, null);
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = property.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new i11LI.IL1Iii((StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "android", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "goldfish", false, 2, (Object) null)) ? 1 : 2, property);
        }

        private final i11LI.IL1Iii checkFeaturesByFlavor() {
            String property = getProperty("ro.build.flavor");
            if (property == null) {
                return new i11LI.IL1Iii(0, null);
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = property.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new i11LI.IL1Iii((StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "vbox", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "sdk_gphone", false, 2, (Object) null)) ? 1 : 2, property);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final i11LI.IL1Iii checkFeaturesByHardware() {
            /*
                r3 = this;
                java.lang.String r0 = "ro.hardware"
                java.lang.String r0 = r3.getProperty(r0)
                if (r0 != 0) goto L10
                i11LI.IL1Iii r0 = new i11LI.IL1Iii
                r1 = 0
                r2 = 0
                r0.<init>(r1, r2)
                return r0
            L10:
                java.util.Locale r1 = java.util.Locale.getDefault()
                java.lang.String r2 = "getDefault(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                java.lang.String r1 = r0.toLowerCase(r1)
                java.lang.String r2 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                int r2 = r1.hashCode()
                switch(r2) {
                    case -1367724016: goto L60;
                    case -822798509: goto L57;
                    case 109271: goto L4e;
                    case 3570999: goto L45;
                    case 3613077: goto L3c;
                    case 100361430: goto L33;
                    case 937844646: goto L2a;
                    default: goto L29;
                }
            L29:
                goto L68
            L2a:
                java.lang.String r2 = "android_x86"
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L6a
                goto L68
            L33:
                java.lang.String r2 = "intel"
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L68
                goto L6a
            L3c:
                java.lang.String r2 = "vbox"
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L6a
                goto L68
            L45:
                java.lang.String r2 = "ttvm"
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L6a
                goto L68
            L4e:
                java.lang.String r2 = "nox"
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L6a
                goto L68
            L57:
                java.lang.String r2 = "vbox86"
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L6a
                goto L68
            L60:
                java.lang.String r2 = "cancro"
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L6a
            L68:
                r1 = 2
                goto L6b
            L6a:
                r1 = 1
            L6b:
                i11LI.IL1Iii r2 = new i11LI.IL1Iii
                r2.<init>(r1, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.mvvm.utils.MyEmulatorCheckUtil.Companion.checkFeaturesByHardware():i11LI.IL1Iii");
        }

        private final i11LI.IL1Iii checkFeaturesByManufacturer() {
            String property = getProperty("ro.product.manufacturer");
            if (property == null) {
                return new i11LI.IL1Iii(0, null);
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = property.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new i11LI.IL1Iii((StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "genymotion", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "netease", false, 2, (Object) null)) ? 1 : 2, property);
        }

        private final i11LI.IL1Iii checkFeaturesByModel() {
            String property = getProperty("ro.product.model");
            if (property == null) {
                return new i11LI.IL1Iii(0, null);
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = property.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new i11LI.IL1Iii((StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "google_sdk", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "emulator", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "android sdk built for x86", false, 2, (Object) null)) ? 1 : 2, property);
        }

        private final i11LI.IL1Iii checkFeaturesByPlatform() {
            String property = getProperty("ro.board.platform");
            if (property == null) {
                return new i11LI.IL1Iii(0, null);
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = property.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new i11LI.IL1Iii(StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "android", false, 2, (Object) null) ? 1 : 2, property);
        }

        private final int getSensorNumber(Context context) {
            Object systemService = context.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            return ((SensorManager) systemService).getSensorList(-1).size();
        }

        private final boolean hasLightSensor(Context context) {
            Object systemService = context.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            return ((SensorManager) systemService).getDefaultSensor(5) != null;
        }

        @NotNull
        public final CheckResultBean readSysProperty(boolean ifNeedTag, @Nullable Context context) throws Throwable {
            StringBuilder sb = new StringBuilder();
            CheckInfoBean checkInfoBean = new CheckInfoBean();
            if (context == null) {
                throw new IllegalArgumentException("context must not be null");
            }
            i11LI.IL1Iii iL1IiiCheckFeaturesByHardware = checkFeaturesByHardware();
            int i = iL1IiiCheckFeaturesByHardware.f29828IL1Iii;
            int i2 = i != 0 ? i != 1 ? 0 : 10 : 1;
            i11LI.IL1Iii iL1IiiCheckFeaturesByFlavor = checkFeaturesByFlavor();
            int i3 = iL1IiiCheckFeaturesByFlavor.f29828IL1Iii;
            if (i3 == 0) {
                i2++;
            } else if (i3 == 1) {
                i2 += 10;
            }
            i11LI.IL1Iii iL1IiiCheckFeaturesByModel = checkFeaturesByModel();
            int i4 = iL1IiiCheckFeaturesByModel.f29828IL1Iii;
            if (i4 == 0) {
                i2++;
            } else if (i4 == 1) {
                i2 += 10;
            }
            i11LI.IL1Iii iL1IiiCheckFeaturesByManufacturer = checkFeaturesByManufacturer();
            int i5 = iL1IiiCheckFeaturesByManufacturer.f29828IL1Iii;
            if (i5 == 0) {
                i2++;
            } else if (i5 == 1) {
                i2 += 10;
            }
            i11LI.IL1Iii iL1IiiCheckFeaturesByBoard = checkFeaturesByBoard();
            int i6 = iL1IiiCheckFeaturesByBoard.f29828IL1Iii;
            if (i6 == 0) {
                i2++;
            } else if (i6 == 1) {
                i2 += 10;
            }
            i11LI.IL1Iii iL1IiiCheckFeaturesByPlatform = checkFeaturesByPlatform();
            int i7 = iL1IiiCheckFeaturesByPlatform.f29828IL1Iii;
            if (i7 == 0) {
                i2++;
            } else if (i7 == 1) {
                i2 += 10;
            }
            i11LI.IL1Iii iL1IiiCheckFeaturesByBaseBand = checkFeaturesByBaseBand();
            int i8 = iL1IiiCheckFeaturesByBaseBand.f29828IL1Iii;
            if (i8 == 0) {
                i2 += 2;
            } else if (i8 == 1) {
                i2 += 10;
            }
            int sensorNumber = getSensorNumber(context);
            if (sensorNumber <= 7) {
                i2++;
            }
            int userAppNumber = getUserAppNumber();
            if (userAppNumber <= 5) {
                i2++;
            }
            boolean zSupportCameraFlash = supportCameraFlash(context);
            if (!zSupportCameraFlash) {
                i2++;
            }
            boolean zSupportCamera = supportCamera(context);
            if (!zSupportCamera) {
                i2++;
            }
            boolean zSupportBluetooth = supportBluetooth(context);
            if (!zSupportBluetooth) {
                i2++;
            }
            boolean zHasLightSensor = hasLightSensor(context);
            if (!zHasLightSensor) {
                i2++;
            }
            i11LI.IL1Iii iL1IiiCheckFeaturesByCgroup = checkFeaturesByCgroup();
            if (iL1IiiCheckFeaturesByCgroup.f29828IL1Iii == 0) {
                i2++;
            }
            if (ifNeedTag) {
                String str = iL1IiiCheckFeaturesByHardware.f29829ILil;
                if (str == null) {
                    str = "";
                }
                checkInfoBean.setHardware(str);
                String str2 = iL1IiiCheckFeaturesByFlavor.f29829ILil;
                if (str2 == null) {
                    str2 = "";
                }
                checkInfoBean.setFlavor(str2);
                String str3 = iL1IiiCheckFeaturesByModel.f29829ILil;
                if (str3 == null) {
                    str3 = "";
                }
                checkInfoBean.setModel(str3);
                String str4 = iL1IiiCheckFeaturesByManufacturer.f29829ILil;
                if (str4 == null) {
                    str4 = "";
                }
                checkInfoBean.setManufacturer(str4);
                String str5 = iL1IiiCheckFeaturesByBoard.f29829ILil;
                if (str5 == null) {
                    str5 = "";
                }
                checkInfoBean.setBoard(str5);
                String str6 = iL1IiiCheckFeaturesByPlatform.f29829ILil;
                if (str6 == null) {
                    str6 = "";
                }
                checkInfoBean.setPlatform(str6);
                String str7 = iL1IiiCheckFeaturesByBaseBand.f29829ILil;
                if (str7 == null) {
                    str7 = "";
                }
                checkInfoBean.setBaseBand(str7);
                checkInfoBean.setSensorNumber(String.valueOf(sensorNumber));
                checkInfoBean.setUserAppNumber(String.valueOf(userAppNumber));
                checkInfoBean.setSupportCamera(zSupportCamera ? "1" : "0");
                checkInfoBean.setSupportCameraFlash(zSupportCameraFlash ? "1" : "0");
                checkInfoBean.setSupportBluetooth(zSupportBluetooth ? "1" : "0");
                checkInfoBean.setHasLightSensor(zHasLightSensor ? "1" : "0");
                String str8 = iL1IiiCheckFeaturesByCgroup.f29829ILil;
                checkInfoBean.setCgroupResult(str8 != null ? str8 : "");
                checkInfoBean.setSuspectCount(String.valueOf(i2));
            }
            try {
                sb.append(new com.google.gson.I1I().I11li1(checkInfoBean));
            } catch (Exception unused) {
            }
            boolean z = i2 > 3;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new CheckResultBean(z, string);
        }

        private final i11LI.IL1Iii checkFeaturesByCgroup() throws Throwable {
            String strIL1Iii = i11LI.ILil.I1I().IL1Iii("cat /proc/self/cgroup");
            if (strIL1Iii == null) {
                return new i11LI.IL1Iii(0, null);
            }
            return new i11LI.IL1Iii(2, strIL1Iii);
        }

        private final String getProperty(String propName) {
            String strILil = i11LI.ILil.I1I().ILil(propName);
            if (TextUtils.isEmpty(strILil)) {
                return null;
            }
            return strILil;
        }

        private final int getUserAppNum(String userApps) {
            if (TextUtils.isEmpty(userApps)) {
                return 0;
            }
            return ((String[]) StringsKt.split$default((CharSequence) userApps, new String[]{"package:"}, false, 0, 6, (Object) null).toArray(new String[0])).length;
        }

        private final int getUserAppNumber() throws Throwable {
            String strIL1Iii = i11LI.ILil.I1I().IL1Iii("pm list package -3");
            Intrinsics.checkNotNull(strIL1Iii);
            return getUserAppNum(strIL1Iii);
        }

        private final boolean supportBluetooth(Context context) {
            return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
        }

        private final boolean supportCamera(Context context) {
            return context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
        }

        private final boolean supportCameraFlash(Context context) {
            return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        }
    }
}
