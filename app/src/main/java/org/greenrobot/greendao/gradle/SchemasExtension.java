package org.greenrobot.greendao.gradle;

import groovy.lang.Closure;
import groovy.lang.GroovyObjectSupport;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.gradle.api.Project;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lorg/greenrobot/greendao/gradle/SchemasExtension;", "Lgroovy/lang/GroovyObjectSupport;", "project", "Lorg/gradle/api/Project;", "(Lorg/gradle/api/Project;)V", "getProject", "()Lorg/gradle/api/Project;", "schemasMap", "", "", "Lorg/greenrobot/greendao/gradle/SchemaOptionsExtension;", "getSchemasMap", "()Ljava/util/Map;", "methodMissing", "", "name", "args", "propertyMissing", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public final class SchemasExtension extends GroovyObjectSupport {

    @NotNull
    private final Project project;

    @NotNull
    private final Map<String, SchemaOptionsExtension> schemasMap = new LinkedHashMap();

    @NotNull
    public final Project getProject() {
        return this.project;
    }

    @NotNull
    public final Map<String, SchemaOptionsExtension> getSchemasMap() {
        return this.schemasMap;
    }

    @Nullable
    public final Object methodMissing(@NotNull String name, @Nullable Object args) {
        Map<String, SchemaOptionsExtension> map = this.schemasMap;
        SchemaOptionsExtension schemaOptionsExtension = map.get(name);
        if (schemaOptionsExtension == null) {
            schemaOptionsExtension = new SchemaOptionsExtension(this.project);
            map.put(name, schemaOptionsExtension);
        }
        SchemaOptionsExtension schemaOptionsExtension2 = schemaOptionsExtension;
        if (!(args instanceof Object[])) {
            return schemaOptionsExtension2;
        }
        Object obj = ((Object[]) args)[0];
        if (!(obj instanceof Closure)) {
            obj = null;
        }
        Closure closure = (Closure) obj;
        if (closure == null) {
            throw new IllegalArgumentException("Schema definition expected");
        }
        closure.setDelegate(schemaOptionsExtension2);
        closure.setResolveStrategy(3);
        closure.call();
        return schemaOptionsExtension2;
    }

    @Nullable
    public final Object propertyMissing(@NotNull String name) {
        Map<String, SchemaOptionsExtension> map = this.schemasMap;
        SchemaOptionsExtension schemaOptionsExtension = map.get(name);
        if (schemaOptionsExtension != null) {
            return schemaOptionsExtension;
        }
        SchemaOptionsExtension schemaOptionsExtension2 = new SchemaOptionsExtension(this.project);
        map.put(name, schemaOptionsExtension2);
        return schemaOptionsExtension2;
    }

    public SchemasExtension(@NotNull Project project) {
        this.project = project;
    }
}
