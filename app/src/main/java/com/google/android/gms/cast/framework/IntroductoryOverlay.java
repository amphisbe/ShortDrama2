package com.google.android.gms.cast.framework;

import android.app.Activity;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.mediarouter.app.MediaRouteButton;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.cast.zzml;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface IntroductoryOverlay {

    public static class Builder {
        private final Activity zza;
        private final View zzb;
        private int zzc;
        private String zzd;
        private OnOverlayDismissedListener zze;
        private boolean zzf;
        private String zzg;

        public Builder(@NonNull Activity activity, @NonNull MenuItem menuItem) {
            this.zza = (Activity) Preconditions.checkNotNull(activity);
            this.zzb = ((MenuItem) Preconditions.checkNotNull(menuItem)).getActionView();
        }

        @NonNull
        public Builder setButtonText(@NonNull String str) {
            this.zzg = str;
            return this;
        }

        @NonNull
        public Builder setFocusRadius(float f) {
            return this;
        }

        @NonNull
        public Builder setOnOverlayDismissedListener(@NonNull OnOverlayDismissedListener onOverlayDismissedListener) {
            this.zze = onOverlayDismissedListener;
            return this;
        }

        @NonNull
        public Builder setSingleTime() {
            this.zzf = true;
            return this;
        }

        @NonNull
        public Builder setTitleText(@NonNull String str) {
            this.zzd = str;
            return this;
        }

        public final int zza() {
            return this.zzc;
        }

        @NonNull
        public final Activity zzb() {
            return this.zza;
        }

        @NonNull
        public final View zzc() {
            return this.zzb;
        }

        @NonNull
        public final OnOverlayDismissedListener zzd() {
            return this.zze;
        }

        @NonNull
        public final String zze() {
            return this.zzd;
        }

        public final boolean zzf() {
            return this.zzf;
        }

        @NonNull
        public IntroductoryOverlay build() {
            com.google.android.gms.internal.cast.zzo.zzd(zzml.INSTRUCTIONS_VIEW);
            return new com.google.android.gms.internal.cast.zzas(this);
        }

        @NonNull
        public Builder setButtonText(@StringRes int i) {
            this.zzg = this.zza.getResources().getString(i);
            return this;
        }

        @NonNull
        public Builder setFocusRadiusId(@DimenRes int i) {
            this.zza.getResources().getDimension(i);
            return this;
        }

        @NonNull
        public Builder setOverlayColor(@ColorRes int i) {
            this.zzc = this.zza.getResources().getColor(i);
            return this;
        }

        @NonNull
        public Builder setTitleText(@StringRes int i) {
            this.zzd = this.zza.getResources().getString(i);
            return this;
        }

        public Builder(@NonNull Activity activity, @NonNull MediaRouteButton mediaRouteButton) {
            this.zza = (Activity) Preconditions.checkNotNull(activity);
            this.zzb = (View) Preconditions.checkNotNull(mediaRouteButton);
        }
    }

    public interface OnOverlayDismissedListener {
        void onOverlayDismissed();
    }

    void remove();

    void show();
}
