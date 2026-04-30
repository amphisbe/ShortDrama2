package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.messaging.IL1Iii;
import java.util.Map;
import liIi.iI1iI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new iI1iI();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Bundle f7569ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Map f7570;

    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f27204IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Map f27205ILil;

        public RemoteMessage IL1Iii() {
            Bundle bundle = new Bundle();
            for (Map.Entry entry : this.f27205ILil.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            bundle.putAll(this.f27204IL1Iii);
            this.f27204IL1Iii.remove(TypedValues.TransitionType.S_FROM);
            return new RemoteMessage(bundle);
        }

        public IL1Iii(String str) {
            Bundle bundle = new Bundle();
            this.f27204IL1Iii = bundle;
            this.f27205ILil = new ArrayMap();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("google.to", str);
                return;
            }
            throw new IllegalArgumentException("Invalid to: " + str);
        }
    }

    public Map getData() {
        if (this.f7570 == null) {
            this.f7570 = IL1Iii.C0464IL1Iii.IL1Iii(this.f7569ill);
        }
        return this.f7570;
    }

    public RemoteMessage(Bundle bundle) {
        this.f7569ill = bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        iI1iI.I1I(this, parcel, i);
    }
}
