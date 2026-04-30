package retrofit2.converter.gson;

import com.google.gson.I1I;
import com.google.gson.JsonIOException;
import com.google.gson.Lil;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import p028IILLI.IL1Iii;
import retrofit2.Converter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private final Lil adapter;
    private final I1I gson;

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        IL1Iii iL1IiiM6857lIlii = this.gson.m6857lIlii(responseBody.charStream());
        try {
            T t = (T) this.adapter.ILil(iL1IiiM6857lIlii);
            if (iL1IiiM6857lIlii.llI() == JsonToken.END_DOCUMENT) {
                return t;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }

    public GsonResponseBodyConverter(I1I i1i, Lil lil) {
        this.gson = i1i;
        this.adapter = lil;
    }
}
