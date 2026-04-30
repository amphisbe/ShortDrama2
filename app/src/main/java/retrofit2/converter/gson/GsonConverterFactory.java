package retrofit2.converter.gson;

import com.google.gson.I1I;
import iiLIL.IL1Iii;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final I1I gson;

    public static GsonConverterFactory create() {
        return create(new I1I());
    }

    public static GsonConverterFactory create(I1I i1i) {
        if (i1i != null) {
            return new GsonConverterFactory(i1i);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.gson, this.gson.m6851ILl(IL1Iii.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.gson, this.gson.m6851ILl(IL1Iii.get(type)));
    }

    private GsonConverterFactory(I1I i1i) {
        this.gson = i1i;
    }
}
