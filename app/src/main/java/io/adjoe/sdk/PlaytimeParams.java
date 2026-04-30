package io.adjoe.sdk;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class PlaytimeParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public static final PlaytimeParams EMPTY = new PlaytimeParams(new Builder());

    @JvmField
    @Nullable
    public final String placement;

    @JvmField
    @Nullable
    public final String uaChannel;

    @JvmField
    @Nullable
    public final String uaNetwork;

    @JvmField
    @Nullable
    public final String uaSubPublisherCleartext;

    @JvmField
    @Nullable
    public final String uaSubPublisherEncrypted;

    public static final class Builder {

        @JvmField
        @Nullable
        public String placement;

        @JvmField
        @Nullable
        public String uaChannel;

        @JvmField
        @Nullable
        public String uaNetwork;

        @JvmField
        @Nullable
        public String uaSubPublisherCleartext;

        @JvmField
        @Nullable
        public String uaSubPublisherEncrypted;

        @NotNull
        public final PlaytimeParams build() {
            return new PlaytimeParams(this, null);
        }

        @NotNull
        public final Builder setPlacement(@Nullable String str) {
            if (str == null) {
                str = "";
            }
            this.placement = str;
            return this;
        }

        @NotNull
        public final Builder setUaChannel(@Nullable String str) {
            if (str == null) {
                str = "";
            }
            this.uaChannel = str;
            return this;
        }

        @NotNull
        public final Builder setUaNetwork(@Nullable String str) {
            if (str == null) {
                str = "";
            }
            this.uaNetwork = str;
            return this;
        }

        @NotNull
        public final Builder setUaSubPublisherCleartext(@Nullable String str) {
            if (str == null) {
                str = "";
            }
            this.uaSubPublisherCleartext = str;
            return this;
        }

        @NotNull
        public final Builder setUaSubPublisherEncrypted(@Nullable String str) {
            if (str == null) {
                str = "";
            }
            this.uaSubPublisherEncrypted = str;
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PlaytimeParams(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public PlaytimeParams(Builder builder) {
        this.placement = builder.placement;
        this.uaNetwork = builder.uaNetwork;
        this.uaChannel = builder.uaChannel;
        this.uaSubPublisherEncrypted = builder.uaSubPublisherEncrypted;
        this.uaSubPublisherCleartext = builder.uaSubPublisherCleartext;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof PlaytimeParams)) {
            return false;
        }
        PlaytimeParams playtimeParams = (PlaytimeParams) obj;
        return Intrinsics.areEqual(this.uaNetwork, playtimeParams.uaNetwork) && Intrinsics.areEqual(this.uaChannel, playtimeParams.uaChannel) && Intrinsics.areEqual(this.uaSubPublisherEncrypted, playtimeParams.uaSubPublisherEncrypted) && Intrinsics.areEqual(this.uaSubPublisherCleartext, playtimeParams.uaSubPublisherCleartext) && Intrinsics.areEqual(this.placement, playtimeParams.placement);
    }

    public int hashCode() {
        String str = this.uaNetwork;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.uaChannel;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.uaSubPublisherEncrypted;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.uaSubPublisherCleartext;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.placement;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isEmpty() {
        String str = this.uaNetwork;
        if (str != null && str.length() != 0) {
            return false;
        }
        String str2 = this.uaChannel;
        if (str2 != null && str2.length() != 0) {
            return false;
        }
        String str3 = this.uaSubPublisherCleartext;
        if (str3 != null && str3.length() != 0) {
            return false;
        }
        String str4 = this.uaSubPublisherEncrypted;
        if (str4 != null && str4.length() != 0) {
            return false;
        }
        String str5 = this.placement;
        return str5 == null || str5.length() == 0;
    }
}
