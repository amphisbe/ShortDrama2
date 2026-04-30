package androidx.core.flagging;

import android.os.Build;
import android.os.flagging.AconfigPackage;
import android.os.flagging.AconfigStorageReadException;
import androidx.annotation.RestrictTo;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/core/flagging/Flags;", "", "<init>", "()V", "Companion", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class Flags {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0 == true ? 1 : 0);

    @Nullable
    private static final Map<String, AconfigPackage> aconfigCache;

    @Nullable
    private static final Set<String> missingPackageCache;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000bH\u0007R\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8CX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/core/flagging/Flags$Companion;", "", "<init>", "()V", "aconfigCache", "", "", "Landroid/os/flagging/AconfigPackage;", "missingPackageCache", "", "getBooleanFlagValue", "", "packageName", "flagName", "defaultValue", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final boolean getBooleanFlagValue(@NotNull String packageName, @NotNull String flagName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(flagName, "flagName");
            return getBooleanFlagValue$default(this, packageName, flagName, false, 4, null);
        }

        private Companion() {
        }

        public static /* synthetic */ boolean getBooleanFlagValue$default(Companion companion, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.getBooleanFlagValue(str, str2, z);
        }

        @JvmStatic
        @JvmOverloads
        public final boolean getBooleanFlagValue(@NotNull String packageName, @NotNull String flagName, boolean defaultValue) {
            AconfigPackage aconfigPackageIL1Iii;
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(flagName, "flagName");
            if (Build.VERSION.SDK_INT < 36) {
                return defaultValue;
            }
            Map map = Flags.aconfigCache;
            Intrinsics.checkNotNull(map);
            Set set = Flags.missingPackageCache;
            Intrinsics.checkNotNull(set);
            if (map.containsKey(packageName)) {
                aconfigPackageIL1Iii = IL.IL1Iii(map.get(packageName));
            } else if (set.contains(packageName)) {
                aconfigPackageIL1Iii = null;
            } else {
                try {
                    AconfigPackage aconfigPackageLoad = AconfigPackage.load(packageName);
                    map.put(packageName, aconfigPackageLoad);
                    Unit unit = Unit.INSTANCE;
                    aconfigPackageIL1Iii = aconfigPackageLoad;
                } catch (AconfigStorageReadException unused) {
                    set.add(packageName);
                    aconfigPackageIL1Iii = null;
                }
            }
            return aconfigPackageIL1Iii != null ? aconfigPackageIL1Iii.getBooleanFlagValue(flagName, defaultValue) : defaultValue;
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean getBooleanFlagValue(@NotNull String str, @NotNull String str2) {
        return INSTANCE.getBooleanFlagValue(str, str2);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        aconfigCache = i >= 36 ? new ConcurrentHashMap() : null;
        missingPackageCache = i >= 36 ? new CopyOnWriteArraySet() : null;
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean getBooleanFlagValue(@NotNull String str, @NotNull String str2, boolean z) {
        return INSTANCE.getBooleanFlagValue(str, str2, z);
    }
}
