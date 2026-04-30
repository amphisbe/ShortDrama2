package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzbx implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MediaError[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int header;
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        long j = 0;
        String strCreateString2 = null;
        Integer integerObject = null;
        String strCreateString3 = null;
        while (true) {
            long j2 = j;
            while (parcel.dataPosition() < iValidateObjectHeader) {
                header = SafeParcelReader.readHeader(parcel);
                int fieldId = SafeParcelReader.getFieldId(header);
                if (fieldId != 2) {
                    if (fieldId != 3) {
                        if (fieldId != 4) {
                            if (fieldId != 5) {
                                if (fieldId != 6) {
                                    SafeParcelReader.skipUnknownField(parcel, header);
                                } else {
                                    strCreateString = SafeParcelReader.createString(parcel, header);
                                }
                            } else {
                                strCreateString3 = SafeParcelReader.createString(parcel, header);
                            }
                        } else {
                            integerObject = SafeParcelReader.readIntegerObject(parcel, header);
                        }
                    }
                } else {
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                }
            }
            SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
            return new MediaError(strCreateString2, j2, integerObject, strCreateString3, CastUtils.jsonStringToJsonObject(strCreateString));
            j = SafeParcelReader.readLong(parcel, header);
        }
    }
}
