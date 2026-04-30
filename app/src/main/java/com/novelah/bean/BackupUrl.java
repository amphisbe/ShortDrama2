package com.novelah.bean;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.smartdigimkt.b0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/novelah/bean/BackupUrl;", "", a.O, "", "st", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDm", "()Ljava/lang/String;", "setDm", "(Ljava/lang/String;)V", "getSt", "setSt", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BackupUrl {

    @NotNull
    private String dm;

    @NotNull
    private String st;

    public static /* synthetic */ BackupUrl copy$default(BackupUrl backupUrl, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backupUrl.dm;
        }
        if ((i & 2) != 0) {
            str2 = backupUrl.st;
        }
        return backupUrl.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDm() {
        return this.dm;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSt() {
        return this.st;
    }

    @NotNull
    public final BackupUrl copy(@NotNull String dm, @NotNull String st) {
        Intrinsics.checkNotNullParameter(dm, "dm");
        Intrinsics.checkNotNullParameter(st, "st");
        return new BackupUrl(dm, st);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupUrl)) {
            return false;
        }
        BackupUrl backupUrl = (BackupUrl) other;
        return Intrinsics.areEqual(this.dm, backupUrl.dm) && Intrinsics.areEqual(this.st, backupUrl.st);
    }

    public int hashCode() {
        return (this.dm.hashCode() * 31) + this.st.hashCode();
    }

    @NotNull
    public String toString() {
        return "BackupUrl(dm=" + this.dm + ", st=" + this.st + ")";
    }

    public BackupUrl(@NotNull String dm, @NotNull String st) {
        Intrinsics.checkNotNullParameter(dm, "dm");
        Intrinsics.checkNotNullParameter(st, "st");
        this.dm = dm;
        this.st = st;
    }

    @NotNull
    public final String getDm() {
        return this.dm;
    }

    @NotNull
    public final String getSt() {
        return this.st;
    }

    public final void setDm(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dm = str;
    }

    public final void setSt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.st = str;
    }
}
