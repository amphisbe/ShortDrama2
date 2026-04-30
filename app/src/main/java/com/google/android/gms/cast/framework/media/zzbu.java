package com.google.android.gms.cast.framework.media;

import android.content.Context;
import android.view.View;
import android.widget.ArrayAdapter;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzbu extends ArrayAdapter implements View.OnClickListener {
    private final Context zza;
    private int zzb;

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View getView(int r7, @androidx.annotation.Nullable android.view.View r8, android.view.ViewGroup r9) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            if (r8 != 0) goto L34
            android.content.Context r8 = r6.zza
            java.lang.String r2 = "layout_inflater"
            java.lang.Object r8 = r8.getSystemService(r2)
            android.view.LayoutInflater r8 = (android.view.LayoutInflater) r8
            java.lang.Object r8 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            android.view.LayoutInflater r8 = (android.view.LayoutInflater) r8
            int r2 = com.google.android.gms.cast.framework.R.layout.cast_tracks_chooser_dialog_row_layout
            android.view.View r8 = r8.inflate(r2, r9, r1)
            com.google.android.gms.cast.framework.media.zzbt r9 = new com.google.android.gms.cast.framework.media.zzbt
            int r2 = com.google.android.gms.cast.framework.R.id.text
            android.view.View r2 = r8.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            int r3 = com.google.android.gms.cast.framework.R.id.radio
            android.view.View r3 = r8.findViewById(r3)
            android.widget.RadioButton r3 = (android.widget.RadioButton) r3
            r4 = 0
            r9.<init>(r6, r2, r3, r4)
            r8.setTag(r9)
            goto L40
        L34:
            java.lang.Object r9 = r8.getTag()
            com.google.android.gms.cast.framework.media.zzbt r9 = (com.google.android.gms.cast.framework.media.zzbt) r9
            java.lang.Object r9 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r9)
            com.google.android.gms.cast.framework.media.zzbt r9 = (com.google.android.gms.cast.framework.media.zzbt) r9
        L40:
            android.widget.RadioButton r2 = r9.zzb
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            r2.setTag(r3)
            android.widget.RadioButton r2 = r9.zzb
            int r3 = r6.zzb
            if (r3 != r7) goto L51
            r3 = r0
            goto L52
        L51:
            r3 = r1
        L52:
            r2.setChecked(r3)
            r8.setOnClickListener(r6)
            java.lang.Object r2 = r6.getItem(r7)
            com.google.android.gms.cast.MediaTrack r2 = (com.google.android.gms.cast.MediaTrack) r2
            java.lang.Object r2 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            com.google.android.gms.cast.MediaTrack r2 = (com.google.android.gms.cast.MediaTrack) r2
            java.lang.String r3 = r2.getName()
            java.util.Locale r4 = r2.getLanguageLocale()
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 == 0) goto La0
            int r2 = r2.getSubtype()
            r3 = 2
            if (r2 != r3) goto L82
            android.content.Context r7 = r6.zza
            int r0 = com.google.android.gms.cast.framework.R.string.cast_tracks_chooser_dialog_closed_captions
            java.lang.String r3 = r7.getString(r0)
            goto La0
        L82:
            if (r4 == 0) goto L8f
            java.lang.String r3 = r4.getDisplayLanguage()
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L8f
            goto La0
        L8f:
            android.content.Context r2 = r6.zza
            int r3 = com.google.android.gms.cast.framework.R.string.cast_tracks_chooser_dialog_default_track_name
            int r7 = r7 + r0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r7
            java.lang.String r3 = r2.getString(r3, r0)
        La0:
            android.widget.TextView r7 = r9.zza
            r7.setText(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.framework.media.zzbu.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public zzbu(Context context, List list, int i) {
        super(context, R.layout.cast_tracks_chooser_dialog_row_layout, list == null ? new ArrayList() : list);
        this.zza = context;
        this.zzb = i;
    }

    @Nullable
    public final MediaTrack zza() {
        int i = this.zzb;
        if (i < 0 || i >= getCount()) {
            return null;
        }
        return (MediaTrack) getItem(this.zzb);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.zzb = ((Integer) Preconditions.checkNotNull(((zzbt) Preconditions.checkNotNull((zzbt) view.getTag())).zzb.getTag())).intValue();
        notifyDataSetChanged();
    }
}
